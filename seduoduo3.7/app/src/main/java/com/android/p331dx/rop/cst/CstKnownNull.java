package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.CstKnownNull */
/* loaded from: classes.dex */
public final class CstKnownNull extends CstLiteralBits {

    /* renamed from: a */
    public static final CstKnownNull f10800a = new CstKnownNull();

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        return 0;
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return "null";
    }

    public boolean equals(Object obj) {
        return obj instanceof CstKnownNull;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10907k;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "known-null";
    }

    public int hashCode() {
        return 1147565434;
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: k */
    public boolean mo33801k() {
        return true;
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: p */
    public int mo33800p() {
        return 0;
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: q */
    public long mo33799q() {
        return 0L;
    }

    public String toString() {
        return "known-null";
    }
}
