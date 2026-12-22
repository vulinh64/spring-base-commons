package com.vulinh.exception;

import com.vulinh.utils.validator.ApplicationError;
import java.io.Serial;
import org.jspecify.annotations.NonNull;

/**
 * Represents an application-specific exception related to data validation errors.
 *
 * <p>Not to be confused with {@link jakarta.xml.bind.ValidationException}. Yes, really! Both
 * classes also share the same data types for its fields.
 *
 * @see ApplicationException
 */
public class ApplicationValidationException extends ApplicationException {

  // HAHAHA
  @Serial private static final long serialVersionUID = -1L;

  /**
   * Constructs a new application exception with the specified details.
   *
   * @param message The error message for logging purposes - not to be displayed to clients
   * @param applicationError The application error object providing error code and display message
   * @param args Optional arguments for message interpolation in display messages
   */
  public ApplicationValidationException(
      String message, @NonNull ApplicationError applicationError, Object... args) {
    this(message, applicationError, null, args);
  }

  /**
   * Constructs a new application exception with the specified details, plus a root cause.
   *
   * @param message The error message for logging purposes - not to be displayed to clients
   * @param applicationError The application error object providing error code and display message
   * @param args Optional arguments for message interpolation in display messages
   * @param throwable The root cause of this exception
   */
  public ApplicationValidationException(
      String message,
      @NonNull ApplicationError applicationError,
      Throwable throwable,
      Object... args) {
    super(message, applicationError, throwable, args);
  }

  /**
   * Constructs a new application exception with the specified details, a root cause, and additional
   * data for clients.
   *
   * <p>{@code args} is deliberately a plain array rather than varargs, to keep calls to the varargs
   * constructors unambiguous.
   *
   * @param message The error message for logging purposes - not to be displayed to clients
   * @param applicationError The application error object providing error code and display message
   * @param throwable The root cause of this exception, may be {@code null}
   * @param data Additional immutable data exposed to clients, may be {@code null}
   * @param args Arguments for message interpolation in display messages, may be {@code null}
   */
  public ApplicationValidationException(
      String message,
      @NonNull ApplicationError applicationError,
      Throwable throwable,
      Object data,
      Object[] args) {
    super(message, applicationError, throwable, data, args);
  }
}
