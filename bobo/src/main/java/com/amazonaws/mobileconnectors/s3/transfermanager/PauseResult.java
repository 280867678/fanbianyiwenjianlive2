package com.amazonaws.mobileconnectors.s3.transfermanager;

@Deprecated
public final class PauseResult<T> {
    private final T infoToResume;
    private final PauseStatus pauseStatus;

    public PauseResult(PauseStatus pauseStatus2, T t) {
        if (pauseStatus2 != null) {
            this.pauseStatus = pauseStatus2;
            this.infoToResume = t;
            return;
        }
        throw new IllegalArgumentException();
    }

    public PauseResult(PauseStatus pauseStatus2) {
        this(pauseStatus2, null);
    }

    public PauseStatus getPauseStatus() {
        return this.pauseStatus;
    }

    public T getInfoToResume() {
        return this.infoToResume;
    }
}
