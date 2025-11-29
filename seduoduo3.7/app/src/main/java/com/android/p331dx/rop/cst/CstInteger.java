package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Hex;
import com.swift.sandhook.annotation.MethodReflectParams;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.android.dx.rop.cst.CstInteger */
/* loaded from: classes.dex */
public final class CstInteger extends CstLiteral32 {

    /* renamed from: b */
    public static final CstInteger[] f10785b = new CstInteger[TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBFAILED];

    /* renamed from: c */
    public static final CstInteger f10786c = m33817a(-1);

    /* renamed from: d */
    public static final CstInteger f10787d = m33817a(0);

    /* renamed from: e */
    public static final CstInteger f10788e = m33817a(1);

    /* renamed from: f */
    public static final CstInteger f10789f = m33817a(2);

    /* renamed from: g */
    public static final CstInteger f10790g = m33817a(3);

    /* renamed from: h */
    public static final CstInteger f10791h = m33817a(4);

    /* renamed from: i */
    public static final CstInteger f10792i = m33817a(5);

    public CstInteger(int i) {
        super(i);
    }

    /* renamed from: a */
    public static CstInteger m33817a(int i) {
        CstInteger[] cstIntegerArr = f10785b;
        int length = (Integer.MAX_VALUE & i) % cstIntegerArr.length;
        CstInteger cstInteger = cstIntegerArr[length];
        if (cstInteger != null && cstInteger.m33816r() == i) {
            return cstInteger;
        }
        CstInteger cstInteger2 = new CstInteger(i);
        f10785b[length] = cstInteger2;
        return cstInteger2;
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return Integer.toString(mo33800p());
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10903g;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return MethodReflectParams.INT;
    }

    /* renamed from: r */
    public int m33816r() {
        return mo33800p();
    }

    public String toString() {
        int p = mo33800p();
        return "int{0x" + Hex.m33305h(p) + " / " + p + '}';
    }
}
