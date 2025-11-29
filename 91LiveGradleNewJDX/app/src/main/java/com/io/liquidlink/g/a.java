package com.io.liquidlink.g;

/* loaded from: classes3.dex */
public class a implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private final g f525a;

    /* renamed from: b  reason: collision with root package name */
    private final e f526b;

    public a(e eVar, g gVar) {
        this.f525a = gVar;
        this.f526b = eVar;
    }

    public a(g gVar) {
        this(null, gVar);
    }

    public g a() {
        return this.f525a;
    }

    public void a(byte[] bArr) {
        e eVar = this.f526b;
        if (eVar != null) {
            eVar.a(bArr);
        } else {
            this.f525a.a(bArr);
        }
    }

    public e b() {
        return this.f526b;
    }

    public byte[] c() {
        e eVar = this.f526b;
        return eVar != null ? eVar.d() : this.f525a.g;
    }

    /* renamed from: d */
    public a clone() {
        e eVar = this.f526b;
        return new a(eVar == null ? null : eVar.clone(), this.f525a.clone());
    }
}
