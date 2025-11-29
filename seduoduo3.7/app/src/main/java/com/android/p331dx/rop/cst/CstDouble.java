package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Hex;
import com.swift.sandhook.annotation.MethodReflectParams;

/* renamed from: com.android.dx.rop.cst.CstDouble */
/* loaded from: classes.dex */
public final class CstDouble extends CstLiteral64 {

    /* renamed from: b */
    public static final CstDouble f10779b = new CstDouble(Double.doubleToLongBits(0.0d));

    /* renamed from: c */
    public static final CstDouble f10780c = new CstDouble(Double.doubleToLongBits(1.0d));

    public CstDouble(long j) {
        super(j);
    }

    /* renamed from: a */
    public static CstDouble m33821a(long j) {
        return new CstDouble(j);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return Double.toString(Double.longBitsToDouble(mo33799q()));
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10901e;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return MethodReflectParams.DOUBLE;
    }

    public String toString() {
        long q = mo33799q();
        return "double{0x" + Hex.m33311b(q) + " / " + Double.longBitsToDouble(q) + '}';
    }
}
