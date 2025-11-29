package com.google.android.exoplayer2.drm;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class UnsupportedDrmException extends Exception {

    /* renamed from: a */
    public final int f14999a;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Reason {
    }

    public UnsupportedDrmException(int i) {
        this.f14999a = i;
    }

    public UnsupportedDrmException(int i, Exception exc) {
        super(exc);
        this.f14999a = i;
    }
}
