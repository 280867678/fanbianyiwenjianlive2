package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Hex;
import com.swift.sandhook.annotation.MethodReflectParams;

/* renamed from: com.android.dx.rop.cst.CstLong */
/* loaded from: classes.dex */
public final class CstLong extends CstLiteral64 {

    /* renamed from: b */
    public static final CstLong f10803b = m33798a(0);

    /* renamed from: c */
    public static final CstLong f10804c = m33798a(1);

    public CstLong(long j) {
        super(j);
    }

    /* renamed from: a */
    public static CstLong m33798a(long j) {
        return new CstLong(j);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return Long.toString(mo33799q());
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10904h;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return MethodReflectParams.LONG;
    }

    /* renamed from: r */
    public long m33797r() {
        return mo33799q();
    }

    public String toString() {
        long q = mo33799q();
        return "long{0x" + Hex.m33311b(q) + " / " + q + '}';
    }
}
