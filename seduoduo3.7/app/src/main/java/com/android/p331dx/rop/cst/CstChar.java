package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Hex;
import com.swift.sandhook.annotation.MethodReflectParams;

/* renamed from: com.android.dx.rop.cst.CstChar */
/* loaded from: classes.dex */
public final class CstChar extends CstLiteral32 {

    /* renamed from: b */
    public static final CstChar f10778b = m33823a((char) 0);

    public CstChar(char c) {
        super(c);
    }

    /* renamed from: a */
    public static CstChar m33823a(char c) {
        return new CstChar(c);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return Integer.toString(mo33800p());
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10900d;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return MethodReflectParams.CHAR;
    }

    public String toString() {
        int p = mo33800p();
        return "char{0x" + Hex.m33308e(p) + " / " + p + '}';
    }

    /* renamed from: a */
    public static CstChar m33822a(int i) {
        char c = (char) i;
        if (c == i) {
            return m33823a(c);
        }
        throw new IllegalArgumentException("bogus char value: " + i);
    }
}
