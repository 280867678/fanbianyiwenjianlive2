package com.android.p331dx;

import com.android.p331dx.rop.cst.CstBoolean;
import com.android.p331dx.rop.cst.CstByte;
import com.android.p331dx.rop.cst.CstChar;
import com.android.p331dx.rop.cst.CstDouble;
import com.android.p331dx.rop.cst.CstFloat;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstKnownNull;
import com.android.p331dx.rop.cst.CstLong;
import com.android.p331dx.rop.cst.CstShort;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.cst.TypedConstant;

/* renamed from: com.android.dx.Constants */
/* loaded from: classes.dex */
public final class Constants {
    /* renamed from: a */
    public static TypedConstant m35087a(Object obj) {
        if (obj == null) {
            return CstKnownNull.f10800a;
        }
        if (obj instanceof Boolean) {
            return CstBoolean.m33831a(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Byte) {
            return CstByte.m33829a(((Byte) obj).byteValue());
        }
        if (obj instanceof Character) {
            return CstChar.m33823a(((Character) obj).charValue());
        }
        if (obj instanceof Double) {
            return CstDouble.m33821a(Double.doubleToLongBits(((Double) obj).doubleValue()));
        }
        if (obj instanceof Float) {
            return CstFloat.m33818a(Float.floatToIntBits(((Float) obj).floatValue()));
        }
        if (obj instanceof Integer) {
            return CstInteger.m33817a(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return CstLong.m33798a(((Long) obj).longValue());
        }
        if (obj instanceof Short) {
            return CstShort.m33778a(((Short) obj).shortValue());
        }
        if (obj instanceof String) {
            return new CstString((String) obj);
        }
        if (obj instanceof Class) {
            return new CstType(TypeId.m35046a((Class) obj).f9264n);
        }
        if (obj instanceof TypeId) {
            return new CstType(((TypeId) obj).f9264n);
        }
        throw new UnsupportedOperationException("Not a constant: " + obj);
    }
}
