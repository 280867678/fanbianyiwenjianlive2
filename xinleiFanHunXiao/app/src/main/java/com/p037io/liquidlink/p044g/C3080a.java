package com.p037io.liquidlink.p044g;

/* renamed from: com.io.liquidlink.g.a */
/* loaded from: classes6.dex */
public class C3080a implements Cloneable {

    /* renamed from: a */
    private final C3086g f1355a;

    /* renamed from: b */
    private final C3084e f1356b;

    public C3080a(C3084e eVar, C3086g gVar) {
        this.f1355a = gVar;
        this.f1356b = eVar;
    }

    public C3080a(C3086g gVar) {
        this(null, gVar);
    }

    /* renamed from: a */
    public C3086g m1493a() {
        return this.f1355a;
    }

    /* renamed from: a */
    public void m1492a(byte[] bArr) {
        C3084e eVar = this.f1356b;
        if (eVar != null) {
            eVar.m1473a(bArr);
        } else {
            this.f1355a.m1463a(bArr);
        }
    }

    /* renamed from: b */
    public C3084e m1491b() {
        return this.f1356b;
    }

    /* renamed from: c */
    public byte[] m1490c() {
        C3084e eVar = this.f1356b;
        return eVar != null ? eVar.m1469d() : this.f1355a.f1369g;
    }

    /* renamed from: d */
    public C3080a clone() {
        C3084e eVar = this.f1356b;
        return new C3080a(eVar == null ? null : eVar.clone(), this.f1355a.clone());
    }
}
