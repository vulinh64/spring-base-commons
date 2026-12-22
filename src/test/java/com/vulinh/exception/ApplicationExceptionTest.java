package com.vulinh.exception;

import static org.junit.jupiter.api.Assertions.*;

import com.vulinh.data.dto.GenericResponse;
import com.vulinh.data.type.CommonServiceCodeError;
import java.util.List;
import org.junit.jupiter.api.Test;

class ApplicationExceptionTest {

  private static final CommonServiceCodeError ERROR = CommonServiceCodeError.MESSAGE_INTERNAL_ERROR;

  @Test
  void varargsConstructorHasNoData() {
    var exception = new ApplicationValidationException("message", ERROR, "arg1", "arg2");

    assertNull(exception.getData());
    assertArrayEquals(new Object[] {"arg1", "arg2"}, exception.getArgs());
  }

  @Test
  void singleArgAfterCauseIsStillMessageArg() {
    var cause = new IllegalStateException();

    var exception = new ApplicationValidationException("message", ERROR, cause, "arg1");

    assertNull(exception.getData());
    assertArrayEquals(new Object[] {"arg1"}, exception.getArgs());
    assertSame(cause, exception.getCause());
  }

  @Test
  void dataConstructorKeepsDataAndArgs() {
    var data = List.of("field-error");
    var cause = new IllegalStateException();

    var exception =
        new ApplicationValidationException("message", ERROR, cause, data, new Object[] {"arg1"});

    assertSame(data, exception.getData());
    assertArrayEquals(new Object[] {"arg1"}, exception.getArgs());
    assertSame(cause, exception.getCause());
  }

  @Test
  void dataConstructorTurnsNullArgsIntoEmptyArray() {
    var exception = new ApplicationValidationException("message", ERROR, null, "data", null);

    assertEquals("data", exception.getData());
    assertArrayEquals(new Object[0], exception.getArgs());
  }

  @Test
  void toErrorCarriesData() {
    var data = List.of("field-error");
    var exception = new ApplicationValidationException("message", ERROR, null, data, null);

    var response = GenericResponse.toError(exception);

    assertEquals(ERROR.getErrorCode(), response.errorCode());
    assertSame(data, response.data());
  }

  @Test
  void toErrorWithoutDataHasNullPayload() {
    var response = GenericResponse.toError(new ApplicationValidationException("message", ERROR));

    assertEquals(ERROR.getErrorCode(), response.errorCode());
    assertNull(response.data());
  }
}
