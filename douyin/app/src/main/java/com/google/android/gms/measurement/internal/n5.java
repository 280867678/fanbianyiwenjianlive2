package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class n5 implements Callable<List<zzv>> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ String f6580a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ String f6581b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ String f6582c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ h5 f6583d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n5(h5 h5Var, String str, String str2, String str3) {
        this.f6583d = h5Var;
        this.f6580a = str;
        this.f6581b = str2;
        this.f6582c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzv> call() throws Exception {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.f6583d.f6501d;
        l9Var.r();
        l9Var2 = this.f6583d.f6501d;
        return l9Var2.h().b(this.f6580a, this.f6581b, this.f6582c);
    }
}
