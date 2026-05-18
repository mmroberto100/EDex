package com.mmunoz.edex.core.domain.util

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isSameInstanceAs
import assertk.assertions.isTrue
import org.junit.jupiter.api.Test

class ResultTest {

    @Test
    fun `map transforms Success data`() {
        val original: Result<Int, DataError.Network> = Result.Success(2)
        val mapped = original.map { it * 3 }
        assertThat(mapped).isEqualTo(Result.Success(6))
    }

    @Test
    fun `map passes through Error without invoking transform`() {
        val original: Result<Int, DataError.Network> = Result.Error(DataError.Network.NO_INTERNET)
        var transformCalled = false

        val mapped = original.map {
            transformCalled = true
            it * 3
        }

        assertThat(mapped).isEqualTo(Result.Error(DataError.Network.NO_INTERNET))
        assertThat(transformCalled).isFalse()
    }

    @Test
    fun `onSuccess invokes action when Success and returns this`() {
        var captured: Int? = null
        val original: Result<Int, DataError.Network> = Result.Success(42)

        val returned = original.onSuccess { captured = it }

        assertThat(captured).isEqualTo(42)
        assertThat(returned).isSameInstanceAs(original)
    }

    @Test
    fun `onSuccess is a no-op when Error`() {
        var actionCalled = false
        val original: Result<Int, DataError.Network> = Result.Error(DataError.Network.NO_INTERNET)

        val returned = original.onSuccess { actionCalled = true }

        assertThat(actionCalled).isFalse()
        assertThat(returned).isSameInstanceAs(original)
    }

    @Test
    fun `onFailure invokes action when Error and returns this`() {
        var captured: DataError.Network? = null
        val original: Result<Int, DataError.Network> = Result.Error(DataError.Network.NO_INTERNET)

        val returned = original.onFailure { captured = it }

        assertThat(captured).isEqualTo(DataError.Network.NO_INTERNET)
        assertThat(returned).isSameInstanceAs(original)
    }

    @Test
    fun `onFailure is a no-op when Success`() {
        var actionCalled = false
        val original: Result<Int, DataError.Network> = Result.Success(1)

        val returned = original.onFailure { actionCalled = true }

        assertThat(actionCalled).isFalse()
        assertThat(returned).isSameInstanceAs(original)
    }

    @Test
    fun `asEmptyResult converts Success to Success Unit`() {
        val original: Result<Int, DataError.Network> = Result.Success(42)
        val empty: EmptyResult<DataError.Network> = original.asEmptyResult()
        assertThat(empty).isEqualTo(Result.Success(Unit))
    }

    @Test
    fun `asEmptyResult preserves Error`() {
        val original: Result<Int, DataError.Network> = Result.Error(DataError.Network.NO_INTERNET)
        val empty: EmptyResult<DataError.Network> = original.asEmptyResult()
        assertThat(empty).isEqualTo(Result.Error(DataError.Network.NO_INTERNET))
    }

    @Test
    fun `chained onSuccess and onFailure on Success only invokes onSuccess`() {
        var successCalled = false
        var failureCalled = false
        val original: Result<Int, DataError.Network> = Result.Success(7)

        original
            .onSuccess { successCalled = true }
            .onFailure { failureCalled = true }

        assertThat(successCalled).isTrue()
        assertThat(failureCalled).isFalse()
    }

    @Test
    fun `chained onSuccess and onFailure on Error only invokes onFailure`() {
        var successCalled = false
        var failureCalled = false
        val original: Result<Int, DataError.Network> = Result.Error(DataError.Network.SERVER_ERROR)

        original
            .onSuccess { successCalled = true }
            .onFailure { failureCalled = true }

        assertThat(successCalled).isFalse()
        assertThat(failureCalled).isTrue()
    }
}
