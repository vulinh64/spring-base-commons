package com.vulinh.exception;

import com.vulinh.utils.validator.ApplicationError;
import java.io.Serial;
import org.apache.commons.lang3.ArrayUtils;
import org.jspecify.annotations.NonNull;

/** Represents a base class for application-specific exceptions. */
public abstract class ApplicationException extends RuntimeException {

  // LMAO
  @Serial private static final long serialVersionUID = 0L;

  /**
   * The application error associated with this exception, providing error code and localized
   * message capabilities.
   */
  protected final transient ApplicationError applicationError;

  /** Arguments for message interpolation when generating display messages. */
  protected final transient Object[] args;

  /**
   * Optional additional data exposed to clients alongside the error, for example a list of field
   * errors. May be {@code null}, meaning there is no additional data.
   *
   * <p>The reference is final, but the object itself cannot be made immutable by this class: pass
   * an immutable value (a record, {@code List.of(...)}, {@code Map.of(...)}, etc.). This value is
   * client-facing, so never pass an entity or any other internal object.
   */
  protected final transient Object data;

  /**
   * Constructs a new application exception with the specified details.
   *
   * @param message The error message for logging purposes - not to be displayed to clients
   * @param applicationError The application error object providing error code and display message
   * @param args Optional arguments for message interpolation in display messages
   */
  protected ApplicationException(
      String message, @NonNull ApplicationError applicationError, Object... args) {
    this(message, applicationError, null, args);
  }

  /**
   * Constructs a new application exception with the specified details, plus a root cause.
   *
   * @param message The error message for logging purposes - not to be displayed to clients
   * @param applicationError The application error object providing error code and display message
   * @param args Optional arguments for message interpolation in display messages. Is ensured to
   *     never be null.
   * @param throwable The root cause of this exception
   */
  protected ApplicationException(
      String message,
      @NonNull ApplicationError applicationError,
      Throwable throwable,
      Object... args) {
    this(message, applicationError, throwable, null, args);
  }

  /**
   * Constructs a new application exception with the specified details, a root cause, and additional
   * data for clients.
   *
   * <p>{@code args} is deliberately a plain array rather than varargs: a varargs parameter here
   * would make calls such as {@code (message, applicationError, throwable, "arg")} ambiguous with
   * {@link #ApplicationException(String, ApplicationError, Throwable, Object...)}.
   *
   * @param message The error message for logging purposes - not to be displayed to clients
   * @param applicationError The application error object providing error code and display message
   * @param throwable The root cause of this exception, may be {@code null}
   * @param data Additional immutable data exposed to clients, may be {@code null}
   * @param args Arguments for message interpolation in display messages. Is ensured to never be
   *     null.
   */
  protected ApplicationException(
      String message,
      @NonNull ApplicationError applicationError,
      Throwable throwable,
      Object data,
      Object[] args) {
    super(message, throwable);
    this.applicationError = applicationError;
    this.args = args == null ? ArrayUtils.EMPTY_OBJECT_ARRAY : args;
    this.data = data;
  }

  public ApplicationError getApplicationError() {
    return applicationError;
  }

  public Object[] getArgs() {
    return args;
  }

  /**
   * Returns the additional data exposed to clients.
   *
   * @return the additional data, or {@code null} if there is none
   */
  public Object getData() {
    return data;
  }
}
