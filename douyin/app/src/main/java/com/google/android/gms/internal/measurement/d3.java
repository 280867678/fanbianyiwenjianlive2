package com.google.android.gms.internal.measurement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class d3 {

    /* renamed from: a  reason: collision with root package name */
    private final zzen f6182a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f6183b;

    private d3(int i) {
        this.f6183b = new byte[i];
        this.f6182a = zzen.a(this.f6183b);
    }

    public final zzdu a() {
        this.f6182a.b();
        return new f3(this.f6183b);
    }

    public final zzen b() {
        return this.f6182a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ d3(int i, x2 x2Var) {
        this(i);
    }
}
