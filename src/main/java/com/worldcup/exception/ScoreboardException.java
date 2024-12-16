package com.worldcup.exception;

public class ScoreboardException extends RuntimeException {
  public enum ErrorCode {
    TEAM_ALREADY_PLAYING,
    MATCH_NOT_FOUND,
    ILLEGAL_SCORE,
    ILLEGAL_TEAM_NAME
  }

  private final ErrorCode errorCode;

  public ScoreboardException(ErrorCode errorCode, String message) {
    super(message);
    this.errorCode = errorCode;
  }

  public ErrorCode getErrorCode() {
    return errorCode;
  }
}
