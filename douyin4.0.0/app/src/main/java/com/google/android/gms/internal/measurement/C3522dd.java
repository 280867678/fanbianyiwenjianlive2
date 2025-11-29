package com.google.android.gms.internal.measurement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dd */
/* loaded from: classes.dex */
public final class C3522dd {

    /* renamed from: a */
    private final zzen f22078a;

    /* renamed from: b */
    private final byte[] f22079b;

    private C3522dd(int i) {
        this.f22079b = new byte[i];
        this.f22078a = zzen.m19267a(this.f22079b);
    }

    /* renamed from: a */
    public final zzdu m20678a() {
        this.f22078a.m19266b();
        return new C3524df(this.f22079b);
    }

    /* renamed from: b */
    public final zzen m20677b() {
        return this.f22078a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3522dd(int i, C3515cx cxVar) {
        this(i);
    }
}
