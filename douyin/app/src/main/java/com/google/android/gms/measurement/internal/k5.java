package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class k5 implements Callable<List<zzv>> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ zzm f6535a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ String f6536b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ String f6537c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ h5 f6538d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k5(h5 h5Var, zzm zzmVar, String str, String str2) {
        this.f6538d = h5Var;
        this.f6535a = zzmVar;
        this.f6536b = str;
        this.f6537c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzv> call() throws Exception {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.f6538d.f6501d;
        l9Var.r();
        l9Var2 = this.f6538d.f6501d;
        return l9Var2.h().b(this.f6535a.o0, this.f6536b, this.f6537c);
    }
}
