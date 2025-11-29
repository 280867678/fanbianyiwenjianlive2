package com.amazonaws.mobileconnectors.p024s3.transfermanager;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.PauseResult */
/* loaded from: classes.dex */
public final class PauseResult<T> {
    private final T infoToResume;
    private final PauseStatus pauseStatus;

    public PauseResult(PauseStatus pauseStatus, T t) {
        if (pauseStatus != null) {
            this.pauseStatus = pauseStatus;
            this.infoToResume = t;
            return;
        }
        throw new IllegalArgumentException();
    }

    public PauseResult(PauseStatus pauseStatus) {
        this(pauseStatus, null);
    }

    public PauseStatus getPauseStatus() {
        return this.pauseStatus;
    }

    public T getInfoToResume() {
        return this.infoToResume;
    }
}
