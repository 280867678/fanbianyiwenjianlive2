package com.p037io.liquidlink.p044g;

/* renamed from: com.io.liquidlink.g.a */
/* loaded from: classes7.dex */
public class C3078a implements Cloneable {

    /* renamed from: a */
    private final C3084g f1355a;

    /* renamed from: b */
    private final C3082e f1356b;

    public C3078a(C3082e eVar, C3084g gVar) {
        this.f1355a = gVar;
        this.f1356b = eVar;
    }

    public C3078a(C3084g gVar) {
        this(null, gVar);
    }

    /* renamed from: a */
    public C3084g m1366a() {
        return this.f1355a;
    }

    /* renamed from: a */
    public void m1365a(byte[] bArr) {
        C3082e eVar = this.f1356b;
        if (eVar != null) {
            eVar.m1346a(bArr);
        } else {
            this.f1355a.m1336a(bArr);
        }
    }

    /* renamed from: b */
    public C3082e m1364b() {
        return this.f1356b;
    }

    /* renamed from: c */
    public byte[] m1363c() {
        C3082e eVar = this.f1356b;
        return eVar != null ? eVar.m1342d() : this.f1355a.f1369g;
    }

    /* renamed from: d */
    public C3078a clone() {
        C3082e eVar = this.f1356b;
        return new C3078a(eVar == null ? null : eVar.clone(), this.f1355a.clone());
    }
}
