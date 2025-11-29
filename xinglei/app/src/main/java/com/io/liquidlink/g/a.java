package com.io.liquidlink.g;

/* loaded from: classes6.dex */
public class a implements Cloneable {
    private final g a;
    private final e b;

    public a(e eVar, g gVar) {
        this.a = gVar;
        this.b = eVar;
    }

    public a(g gVar) {
        this(null, gVar);
    }

    public g a() {
        return this.a;
    }

    public void a(byte[] bArr) {
        e eVar = this.b;
        if (eVar != null) {
            eVar.a(bArr);
        } else {
            this.a.a(bArr);
        }
    }

    public e b() {
        return this.b;
    }

    public byte[] c() {
        e eVar = this.b;
        return eVar != null ? eVar.d() : this.a.g;
    }

    /* renamed from: d */
    public a clone() {
        e eVar = this.b;
        return new a(eVar == null ? null : eVar.clone(), this.a.clone());
    }
}
