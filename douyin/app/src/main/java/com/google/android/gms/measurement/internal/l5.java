package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class l5 implements Callable<List<t9>> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ String f6551a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ String f6552b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ String f6553c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ h5 f6554d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l5(h5 h5Var, String str, String str2, String str3) {
        this.f6554d = h5Var;
        this.f6551a = str;
        this.f6552b = str2;
        this.f6553c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<t9> call() throws Exception {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.f6554d.f6501d;
        l9Var.r();
        l9Var2 = this.f6554d.f6501d;
        return l9Var2.h().a(this.f6551a, this.f6552b, this.f6553c);
    }
}
