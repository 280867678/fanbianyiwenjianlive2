package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Hex;
import com.swift.sandhook.annotation.MethodReflectParams;

/* renamed from: com.android.dx.rop.cst.CstByte */
/* loaded from: classes.dex */
public final class CstByte extends CstLiteral32 {

    /* renamed from: b */
    public static final CstByte f10775b = m33829a((byte) 0);

    public CstByte(byte b) {
        super(b);
    }

    /* renamed from: a */
    public static CstByte m33829a(byte b) {
        return new CstByte(b);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return Integer.toString(mo33800p());
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10899c;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return MethodReflectParams.BYTE;
    }

    public String toString() {
        int p = mo33800p();
        return "byte{0x" + Hex.m33309d(p) + " / " + p + '}';
    }

    /* renamed from: a */
    public static CstByte m33828a(int i) {
        byte b = (byte) i;
        if (b == i) {
            return m33829a(b);
        }
        throw new IllegalArgumentException("bogus byte value: " + i);
    }
}
