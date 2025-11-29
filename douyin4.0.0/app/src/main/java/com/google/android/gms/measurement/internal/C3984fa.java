package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C3156aa;
import java.lang.Thread;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fa */
/* loaded from: classes.dex */
public final class C3984fa implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private final String f22936a;

    /* renamed from: b */
    private final /* synthetic */ C3981ey f22937b;

    public C3984fa(C3981ey eyVar, String str) {
        this.f22937b = eyVar;
        C3156aa.m21635a(str);
        this.f22936a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f22937b.mo18276C_().m19035I_().m19013a(this.f22936a, th);
    }
}
