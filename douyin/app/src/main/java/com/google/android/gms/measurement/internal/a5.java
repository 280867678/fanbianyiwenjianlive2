package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.a0;
import java.lang.Thread;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class a5 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    private final String f6422a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ y4 f6423b;

    public a5(y4 y4Var, String str) {
        this.f6423b = y4Var;
        a0.a(str);
        this.f6422a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f6423b.b().u().a(this.f6422a, th);
    }
}
