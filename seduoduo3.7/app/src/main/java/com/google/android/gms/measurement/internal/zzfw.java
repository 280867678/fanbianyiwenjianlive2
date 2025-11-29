package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.lang.Thread;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfw implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final String f21504a;

    /* renamed from: b */
    public final /* synthetic */ zzfu f21505b;

    public zzfw(zzfu zzfuVar, String str) {
        this.f21505b = zzfuVar;
        Preconditions.m24858a(str);
        this.f21504a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f21505b.mo22086h().m22576s().m22566a(this.f21504a, th);
    }
}
