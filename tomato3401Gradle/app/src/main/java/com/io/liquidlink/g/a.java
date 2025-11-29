package com.io.liquidlink.g;

/* loaded from: classes3.dex */
public class a implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private final g f554a;

    /* renamed from: b  reason: collision with root package name */
    private final e f555b;

    public a(e eVar, g gVar) {
        this.f554a = gVar;
        this.f555b = eVar;
    }

    public a(g gVar) {
        this(null, gVar);
    }

    public g a() {
        return this.f554a;
    }

    public void a(byte[] bArr) {
        e eVar = this.f555b;
        if (eVar != null) {
            eVar.a(bArr);
        } else {
            this.f554a.a(bArr);
        }
    }

    public e b() {
        return this.f555b;
    }

    public byte[] c() {
        e eVar = this.f555b;
        return eVar != null ? eVar.d() : this.f554a.g;
    }

    /* renamed from: d */
    public a clone() {
        e eVar = this.f555b;
        return new a(eVar == null ? null : eVar.clone(), this.f554a.clone());
    }
}
