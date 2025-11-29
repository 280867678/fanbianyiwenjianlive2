package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Hex;
import com.swift.sandhook.annotation.MethodReflectParams;

/* renamed from: com.android.dx.rop.cst.CstFloat */
/* loaded from: classes.dex */
public final class CstFloat extends CstLiteral32 {

    /* renamed from: b */
    public static final CstFloat f10782b = m33818a(Float.floatToIntBits(0.0f));

    /* renamed from: c */
    public static final CstFloat f10783c = m33818a(Float.floatToIntBits(1.0f));

    /* renamed from: d */
    public static final CstFloat f10784d = m33818a(Float.floatToIntBits(2.0f));

    public CstFloat(int i) {
        super(i);
    }

    /* renamed from: a */
    public static CstFloat m33818a(int i) {
        return new CstFloat(i);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return Float.toString(Float.intBitsToFloat(mo33800p()));
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10902f;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return MethodReflectParams.FLOAT;
    }

    public String toString() {
        int p = mo33800p();
        return "float{0x" + Hex.m33305h(p) + " / " + Float.intBitsToFloat(p) + '}';
    }
}
