package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class r5 implements Callable<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ zzan f6622a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ String f6623b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ h5 f6624c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r5(h5 h5Var, zzan zzanVar, String str) {
        this.f6624c = h5Var;
        this.f6622a = zzanVar;
        this.f6623b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ byte[] call() throws Exception {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.f6624c.f6501d;
        l9Var.r();
        l9Var2 = this.f6624c.f6501d;
        return l9Var2.j().a(this.f6622a, this.f6623b);
    }
}
