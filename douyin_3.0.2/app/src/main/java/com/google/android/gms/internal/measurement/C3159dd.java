package com.google.android.gms.internal.measurement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dd */
/* loaded from: classes.dex */
public final class C3159dd {

    /* renamed from: a */
    private final zzen f20052a;

    /* renamed from: b */
    private final byte[] f20053b;

    private C3159dd(int i) {
        this.f20053b = new byte[i];
        this.f20052a = zzen.m16682a(this.f20053b);
    }

    /* renamed from: a */
    public final zzdu m18093a() {
        this.f20052a.m16681b();
        return new C3161df(this.f20053b);
    }

    /* renamed from: b */
    public final zzen m18092b() {
        return this.f20052a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3159dd(int i, C3152cx cxVar) {
        this(i);
    }
}
