package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.xr */
/* loaded from: classes5.dex */
public final class C2048xr {
    public static final <O> O OooO00o(Intent intent, String str, O o) {
        Map<String, Object> OooO0o0;
        C1907tw.OooO0o(str, "key");
        O o2 = null;
        Object obj = (intent == null || (OooO0o0 = C2085yr.OooO0o0.OooO0o0(intent)) == null) ? null : OooO0o0.get(str);
        if (obj instanceof Object) {
            o2 = obj;
        }
        return o2 != null ? o2 : o;
    }

    public static /* synthetic */ Object OooO0O0(Intent intent, String str, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return OooO00o(intent, str, obj);
    }

    public static final <T> Intent OooO0OO(Intent intent, C1795qs<String, ? extends T>... qsVarArr) {
        C1907tw.OooO0o(intent, "$this$putExtras");
        C1907tw.OooO0o(qsVarArr, "params");
        if (qsVarArr.length == 0) {
            return intent;
        }
        for (C1795qs<String, ? extends T> qsVar : qsVarArr) {
            String OooO00o = qsVar.OooO00o();
            T OooO0O0 = qsVar.OooO0O0();
            if (OooO0O0 instanceof Integer) {
                intent.putExtra(OooO00o, ((Number) OooO0O0).intValue());
            } else if (OooO0O0 instanceof Byte) {
                intent.putExtra(OooO00o, ((Number) OooO0O0).byteValue());
            } else if (OooO0O0 instanceof Character) {
                intent.putExtra(OooO00o, ((Character) OooO0O0).charValue());
            } else if (OooO0O0 instanceof Long) {
                intent.putExtra(OooO00o, ((Number) OooO0O0).longValue());
            } else if (OooO0O0 instanceof Float) {
                intent.putExtra(OooO00o, ((Number) OooO0O0).floatValue());
            } else if (OooO0O0 instanceof Short) {
                intent.putExtra(OooO00o, ((Number) OooO0O0).shortValue());
            } else if (OooO0O0 instanceof Double) {
                intent.putExtra(OooO00o, ((Number) OooO0O0).doubleValue());
            } else if (OooO0O0 instanceof Boolean) {
                intent.putExtra(OooO00o, ((Boolean) OooO0O0).booleanValue());
            } else if (OooO0O0 instanceof Bundle) {
                intent.putExtra(OooO00o, (Bundle) OooO0O0);
            } else if (OooO0O0 instanceof String) {
                intent.putExtra(OooO00o, (String) OooO0O0);
            } else if (OooO0O0 instanceof int[]) {
                intent.putExtra(OooO00o, (int[]) OooO0O0);
            } else if (OooO0O0 instanceof byte[]) {
                intent.putExtra(OooO00o, (byte[]) OooO0O0);
            } else if (OooO0O0 instanceof char[]) {
                intent.putExtra(OooO00o, (char[]) OooO0O0);
            } else if (OooO0O0 instanceof long[]) {
                intent.putExtra(OooO00o, (long[]) OooO0O0);
            } else if (OooO0O0 instanceof float[]) {
                intent.putExtra(OooO00o, (float[]) OooO0O0);
            } else if (OooO0O0 instanceof Parcelable) {
                intent.putExtra(OooO00o, (Parcelable) OooO0O0);
            } else if (OooO0O0 instanceof short[]) {
                intent.putExtra(OooO00o, (short[]) OooO0O0);
            } else if (OooO0O0 instanceof double[]) {
                intent.putExtra(OooO00o, (double[]) OooO0O0);
            } else if (OooO0O0 instanceof boolean[]) {
                intent.putExtra(OooO00o, (boolean[]) OooO0O0);
            } else if (OooO0O0 instanceof CharSequence) {
                intent.putExtra(OooO00o, (CharSequence) OooO0O0);
            } else if (OooO0O0 instanceof Object[]) {
                Object[] objArr = (Object[]) OooO0O0;
                if (objArr instanceof String[]) {
                    if (OooO0O0 != null) {
                        intent.putExtra(OooO00o, (String[]) OooO0O0);
                    } else {
                        throw new C2012ws("null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
                    }
                } else if (objArr instanceof Parcelable[]) {
                    if (OooO0O0 != null) {
                        intent.putExtra(OooO00o, (Parcelable[]) OooO0O0);
                    } else {
                        throw new C2012ws("null cannot be cast to non-null type kotlin.Array<android.os.Parcelable?>");
                    }
                } else if (!(objArr instanceof CharSequence[])) {
                    intent.putExtra(OooO00o, (Serializable) OooO0O0);
                } else if (OooO0O0 != null) {
                    intent.putExtra(OooO00o, (CharSequence[]) OooO0O0);
                } else {
                    throw new C2012ws("null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence?>");
                }
            } else if (OooO0O0 instanceof Serializable) {
                intent.putExtra(OooO00o, (Serializable) OooO0O0);
            }
        }
        return intent;
    }
}
