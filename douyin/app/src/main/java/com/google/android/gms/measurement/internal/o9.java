package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class o9 implements Callable<String> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ zzm f6601a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ l9 f6602b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o9(l9 l9Var, zzm zzmVar) {
        this.f6602b = l9Var;
        this.f6601a = zzmVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        e5 c2 = this.f6602b.c(this.f6601a);
        if (c2 != null) {
            return c2.m();
        }
        this.f6602b.b().x().a("App info was null when attempting to get app instance id");
        return null;
    }
}
