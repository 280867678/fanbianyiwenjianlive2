package com.android.p331dx.p332cf.code;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.cf.code.ReturnAddress */
/* loaded from: classes.dex */
public final class ReturnAddress implements TypeBearer {

    /* renamed from: a */
    public final int f9369a;

    public ReturnAddress(int i) {
        if (i >= 0) {
            this.f9369a = i;
            return;
        }
        throw new IllegalArgumentException("subroutineAddress < 0");
    }

    /* renamed from: a */
    public int m34865a() {
        return this.f9369a;
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return toString();
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: d */
    public int mo33709d() {
        return Type.f10908l.mo33709d();
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: e */
    public int mo33708e() {
        return Type.f10908l.mo33708e();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReturnAddress) && this.f9369a == ((ReturnAddress) obj).f9369a;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: f */
    public TypeBearer mo33707f() {
        return this;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: g */
    public boolean mo33706g() {
        return false;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10908l;
    }

    public int hashCode() {
        return this.f9369a;
    }

    public String toString() {
        return "<addr:" + Hex.m33308e(this.f9369a) + ">";
    }
}
