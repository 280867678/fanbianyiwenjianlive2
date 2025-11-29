package com.amazonaws.mobileconnectors.s3.transfermanager;

@Deprecated
public enum PauseStatus {
    SUCCESS,
    NOT_STARTED,
    CANCELLED_BEFORE_START,
    NO_EFFECT,
    CANCELLED;

    public boolean isPaused() {
        return this == SUCCESS;
    }

    public boolean isCancelled() {
        if (this != CANCELLED) {
            if (this != CANCELLED_BEFORE_START) {
                return false;
            }
        }
        return true;
    }

    public boolean unchanged() {
        if (this != NOT_STARTED) {
            if (this != NO_EFFECT) {
                return false;
            }
        }
        return true;
    }
}
