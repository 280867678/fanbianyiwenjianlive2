package com.io.liquidlink.p072g;

/* renamed from: com.io.liquidlink.g.a */
public class C2096a implements Cloneable {

    /* renamed from: a */
    private final C2102g f1517a;

    /* renamed from: b */
    private final C2100e f1518b;

    public C2096a(C2100e eVar, C2102g gVar) {
        this.f1517a = gVar;
        this.f1518b = eVar;
    }

    public C2096a(C2102g gVar) {
        this(null, gVar);
    }

    /* renamed from: a */
    public C2102g mo33471a() {
        return this.f1517a;
    }

    /* renamed from: a */
    public void mo33472a(byte[] bArr) {
        C2100e eVar = this.f1518b;
        if (eVar != null) {
            eVar.mo33479a(bArr);
        } else {
            this.f1517a.mo33489a(bArr);
        }
    }

    /* renamed from: b */
    public C2100e mo33473b() {
        return this.f1518b;
    }

    /* renamed from: c */
    public byte[] mo33474c() {
        C2100e eVar = this.f1518b;
        return eVar != null ? eVar.mo33483d() : this.f1517a.f1531g;
    }

    /* renamed from: d */
    public C2096a clone() {
        C2100e eVar = this.f1518b;
        return new C2096a(eVar == null ? null : eVar.clone(), this.f1517a.clone());
    }
}
