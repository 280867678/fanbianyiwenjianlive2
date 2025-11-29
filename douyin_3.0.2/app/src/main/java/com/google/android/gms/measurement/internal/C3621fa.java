package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2793aa;
import java.lang.Thread;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fa */
/* loaded from: classes.dex */
public final class C3621fa implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private final String f20910a;

    /* renamed from: b */
    private final /* synthetic */ C3618ey f20911b;

    public C3621fa(C3618ey eyVar, String str) {
        this.f20911b = eyVar;
        C2793aa.m19050a(str);
        this.f20910a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f20911b.mo15690D_().m16450J_().m16428a(this.f20910a, th);
    }
}
