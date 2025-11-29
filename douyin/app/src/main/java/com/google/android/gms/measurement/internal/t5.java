package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class t5 implements Callable<List<t9>> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ zzm f6641a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ h5 f6642b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t5(h5 h5Var, zzm zzmVar) {
        this.f6642b = h5Var;
        this.f6641a = zzmVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<t9> call() throws Exception {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.f6642b.f6501d;
        l9Var.r();
        l9Var2 = this.f6642b.f6501d;
        return l9Var2.h().a(this.f6641a.o0);
    }
}
