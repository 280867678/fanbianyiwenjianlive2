package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class i5 implements Callable<List<t9>> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ zzm f6514a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ String f6515b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ String f6516c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ h5 f6517d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i5(h5 h5Var, zzm zzmVar, String str, String str2) {
        this.f6517d = h5Var;
        this.f6514a = zzmVar;
        this.f6515b = str;
        this.f6516c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<t9> call() throws Exception {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.f6517d.f6501d;
        l9Var.r();
        l9Var2 = this.f6517d.f6501d;
        return l9Var2.h().a(this.f6514a.o0, this.f6515b, this.f6516c);
    }
}
