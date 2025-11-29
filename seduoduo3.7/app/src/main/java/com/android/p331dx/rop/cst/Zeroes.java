package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.Zeroes */
/* loaded from: classes.dex */
public final class Zeroes {
    /* renamed from: a */
    public static Constant m33754a(Type type) {
        switch (type.mo33709d()) {
            case 1:
                return CstBoolean.f10773b;
            case 2:
                return CstByte.f10775b;
            case 3:
                return CstChar.f10778b;
            case 4:
                return CstDouble.f10779b;
            case 5:
                return CstFloat.f10782b;
            case 6:
                return CstInteger.f10787d;
            case 7:
                return CstLong.f10803b;
            case 8:
                return CstShort.f10814b;
            case 9:
                return CstKnownNull.f10800a;
            default:
                throw new UnsupportedOperationException("no zero for type: " + type.mo33264c());
        }
    }
}
