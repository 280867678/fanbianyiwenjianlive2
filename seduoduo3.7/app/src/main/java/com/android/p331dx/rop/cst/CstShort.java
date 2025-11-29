package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Hex;
import com.swift.sandhook.annotation.MethodReflectParams;

/* renamed from: com.android.dx.rop.cst.CstShort */
/* loaded from: classes.dex */
public final class CstShort extends CstLiteral32 {

    /* renamed from: b */
    public static final CstShort f10814b = m33778a((short) 0);

    public CstShort(short s) {
        super(s);
    }

    /* renamed from: a */
    public static CstShort m33778a(short s) {
        return new CstShort(s);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return Integer.toString(mo33800p());
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10905i;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return MethodReflectParams.SHORT;
    }

    public String toString() {
        int p = mo33800p();
        return "short{0x" + Hex.m33308e(p) + " / " + p + '}';
    }

    /* renamed from: a */
    public static CstShort m33779a(int i) {
        short s = (short) i;
        if (s == i) {
            return m33778a(s);
        }
        throw new IllegalArgumentException("bogus short value: " + i);
    }
}
