package com;

/* compiled from: ۢۢۖۢۢۖۖۖۢۢۢۖۖۢۖۢۖۖۢۖۖۖۢۖۢۖۢۢۖۖ */
/* renamed from: com.oG */
/* loaded from: classes6.dex */
public final class C8573oG implements AbstractC8533nT {

    /* renamed from: a */
    public final String f27654a;

    public C8573oG(String str) {
        this.f27654a = str;
    }

    @Override // com.AbstractC8533nT
    /* renamed from: a */
    public String mo42117a() {
        return this.f27654a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C8573oG) {
            return this.f27654a.equals(((C8573oG) obj).f27654a);
        }
        return false;
    }

    public int hashCode() {
        return this.f27654a.hashCode();
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("StringHeaderFactory{value='");
        a.append(this.f27654a);
        a.append('\'');
        a.append('}');
        return a.toString();
    }
}
