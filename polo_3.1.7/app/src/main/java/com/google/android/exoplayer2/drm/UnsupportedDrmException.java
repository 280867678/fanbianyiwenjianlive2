package com.google.android.exoplayer2.drm;

/* loaded from: classes.dex */
public final class UnsupportedDrmException extends Exception {
    public static final int REASON_INSTANTIATION_ERROR = 2;
    public static final int REASON_UNSUPPORTED_SCHEME = 1;
    public final int reason;

    public UnsupportedDrmException(int i2) {
        this.reason = i2;
    }

    public UnsupportedDrmException(int i2, Exception exc) {
        super(exc);
        this.reason = i2;
    }
}
