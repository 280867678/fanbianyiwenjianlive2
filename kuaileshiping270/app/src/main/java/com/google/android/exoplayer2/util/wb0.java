package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.ra0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* loaded from: classes6.dex */
public final class wb0 extends ra0.OooO00o {
    public static wb0 OooO0o() {
        return new wb0();
    }

    @Override // com.google.android.exoplayer2.util.ra0.OooO00o
    public ra0<?, a60> OooO0OO(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, eb0 eb0Var) {
        if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
            return mb0.OooO00o;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.util.ra0.OooO00o
    public ra0<c60, ?> OooO0Oo(Type type, Annotation[] annotationArr, eb0 eb0Var) {
        if (type == String.class) {
            return vb0.OooO00o;
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return nb0.OooO00o;
        }
        if (type == Byte.class || type == Byte.TYPE) {
            return ob0.OooO00o;
        }
        if (type == Character.class || type == Character.TYPE) {
            return pb0.OooO00o;
        }
        if (type == Double.class || type == Double.TYPE) {
            return qb0.OooO00o;
        }
        if (type == Float.class || type == Float.TYPE) {
            return rb0.OooO00o;
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return sb0.OooO00o;
        }
        if (type == Long.class || type == Long.TYPE) {
            return tb0.OooO00o;
        }
        if (type == Short.class || type == Short.TYPE) {
            return ub0.OooO00o;
        }
        return null;
    }
}
