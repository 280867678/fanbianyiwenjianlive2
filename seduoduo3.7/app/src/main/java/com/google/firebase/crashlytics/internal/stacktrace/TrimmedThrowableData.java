package com.google.firebase.crashlytics.internal.stacktrace;

/* loaded from: classes2.dex */
public class TrimmedThrowableData {

    /* renamed from: a */
    public final String f27474a;

    /* renamed from: b */
    public final String f27475b;

    /* renamed from: c */
    public final StackTraceElement[] f27476c;

    /* renamed from: d */
    public final TrimmedThrowableData f27477d;

    public TrimmedThrowableData(Throwable th, StackTraceTrimmingStrategy stackTraceTrimmingStrategy) {
        this.f27474a = th.getLocalizedMessage();
        this.f27475b = th.getClass().getName();
        this.f27476c = stackTraceTrimmingStrategy.mo15653a(th.getStackTrace());
        Throwable cause = th.getCause();
        this.f27477d = cause != null ? new TrimmedThrowableData(cause, stackTraceTrimmingStrategy) : null;
    }
}
