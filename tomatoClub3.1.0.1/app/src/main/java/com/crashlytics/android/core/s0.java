package com.crashlytics.android.core;

/* compiled from: TrimmedThrowableData.java */
/* loaded from: classes.dex */
class s0 {
    public final String a;
    public final String b;
    public final StackTraceElement[] c;
    public final s0 d;

    public s0(Throwable th, r0 r0Var) {
        this.a = th.getLocalizedMessage();
        this.b = th.getClass().getName();
        this.c = r0Var.a(th.getStackTrace());
        Throwable cause = th.getCause();
        this.d = cause != null ? new s0(cause, r0Var) : null;
    }
}
