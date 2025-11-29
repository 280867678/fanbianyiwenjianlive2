package com.crashlytics.android.core;

/* renamed from: com.crashlytics.android.core.av */
/* loaded from: classes2.dex */
class C4218av {

    /* renamed from: a */
    public final String f12341a;

    /* renamed from: b */
    public final String f12342b;

    /* renamed from: c */
    public final StackTraceElement[] f12343c;

    /* renamed from: d */
    public final C4218av f12344d;

    public C4218av(Throwable th, AbstractC4217au auVar) {
        this.f12341a = th.getLocalizedMessage();
        this.f12342b = th.getClass().getName();
        this.f12343c = auVar.mo56505a(th.getStackTrace());
        Throwable cause = th.getCause();
        this.f12344d = cause != null ? new C4218av(cause, auVar) : null;
    }
}
