package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.c50;
import com.google.android.exoplayer2.util.ib0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public abstract class ua0<ResponseT, ReturnT> extends fb0<ReturnT> {
    public final cb0 OooO00o;
    public final c50.OooO00o OooO0O0;
    public final ra0<c60, ResponseT> OooO0OO;

    /* loaded from: classes6.dex */
    public static final class OooO00o<ResponseT, ReturnT> extends ua0<ResponseT, ReturnT> {
        public final oa0<ResponseT, ReturnT> OooO0Oo;

        public OooO00o(cb0 cb0Var, c50.OooO00o oooO00o, ra0<c60, ResponseT> ra0Var, oa0<ResponseT, ReturnT> oa0Var) {
            super(cb0Var, oooO00o, ra0Var);
            this.OooO0Oo = oa0Var;
        }

        @Override // com.google.android.exoplayer2.util.ua0
        public ReturnT OooO0OO(na0<ResponseT> na0Var, Object[] objArr) {
            return this.OooO0Oo.OooO0O0(na0Var);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0<ResponseT> extends ua0<ResponseT, Object> {
        public final oa0<ResponseT, na0<ResponseT>> OooO0Oo;
        public final boolean OooO0o0;

        public OooO0O0(cb0 cb0Var, c50.OooO00o oooO00o, ra0<c60, ResponseT> ra0Var, oa0<ResponseT, na0<ResponseT>> oa0Var, boolean z) {
            super(cb0Var, oooO00o, ra0Var);
            this.OooO0Oo = oa0Var;
            this.OooO0o0 = z;
        }

        @Override // com.google.android.exoplayer2.util.ua0
        public Object OooO0OO(na0<ResponseT> na0Var, Object[] objArr) {
            na0<ResponseT> OooO0O0 = this.OooO0Oo.OooO0O0(na0Var);
            AbstractC1476hu huVar = (AbstractC1476hu) objArr[objArr.length - 1];
            try {
                if (this.OooO0o0) {
                    return wa0.OooO0O0(OooO0O0, huVar);
                }
                return wa0.OooO00o(OooO0O0, huVar);
            } catch (Exception e) {
                return wa0.OooO0Oo(e, huVar);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0OO<ResponseT> extends ua0<ResponseT, Object> {
        public final oa0<ResponseT, na0<ResponseT>> OooO0Oo;

        public OooO0OO(cb0 cb0Var, c50.OooO00o oooO00o, ra0<c60, ResponseT> ra0Var, oa0<ResponseT, na0<ResponseT>> oa0Var) {
            super(cb0Var, oooO00o, ra0Var);
            this.OooO0Oo = oa0Var;
        }

        @Override // com.google.android.exoplayer2.util.ua0
        public Object OooO0OO(na0<ResponseT> na0Var, Object[] objArr) {
            na0<ResponseT> OooO0O0 = this.OooO0Oo.OooO0O0(na0Var);
            AbstractC1476hu huVar = (AbstractC1476hu) objArr[objArr.length - 1];
            try {
                return wa0.OooO0OO(OooO0O0, huVar);
            } catch (Exception e) {
                return wa0.OooO0Oo(e, huVar);
            }
        }
    }

    public ua0(cb0 cb0Var, c50.OooO00o oooO00o, ra0<c60, ResponseT> ra0Var) {
        this.OooO00o = cb0Var;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = ra0Var;
    }

    public static <ResponseT, ReturnT> oa0<ResponseT, ReturnT> OooO0Oo(eb0 eb0Var, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (oa0<ResponseT, ReturnT>) eb0Var.OooO00o(type, annotationArr);
        } catch (RuntimeException e) {
            throw ib0.OooOOO(method, e, "Unable to create call adapter for %s", type);
        }
    }

    public static <ResponseT, ReturnT> ua0<ResponseT, ReturnT> OooO0o(eb0 eb0Var, Method method, cb0 cb0Var) {
        Type type;
        boolean z;
        boolean z2 = cb0Var.OooOO0O;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type OooO0o = ib0.OooO0o(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (ib0.OooO0oo(OooO0o) != db0.class || !(OooO0o instanceof ParameterizedType)) {
                z = false;
            } else {
                OooO0o = ib0.OooO0oO(0, (ParameterizedType) OooO0o);
                z = true;
            }
            type = new ib0.OooO0O0(null, na0.class, OooO0o);
            annotations = hb0.OooO00o(annotations);
        } else {
            type = method.getGenericReturnType();
            z = false;
        }
        oa0 OooO0Oo = OooO0Oo(eb0Var, method, type, annotations);
        Type OooO00o2 = OooO0Oo.OooO00o();
        if (OooO00o2 == b60.class) {
            throw ib0.OooOOO0(method, "'" + ib0.OooO0oo(OooO00o2).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        } else if (OooO00o2 == db0.class) {
            throw ib0.OooOOO0(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        } else if (!cb0Var.OooO0OO.equals("HEAD") || Void.class.equals(OooO00o2)) {
            ra0 OooO0o0 = OooO0o0(eb0Var, method, OooO00o2);
            c50.OooO00o oooO00o = eb0Var.OooO0O0;
            if (!z2) {
                return new OooO00o(cb0Var, oooO00o, OooO0o0, OooO0Oo);
            }
            if (z) {
                return new OooO0OO(cb0Var, oooO00o, OooO0o0, OooO0Oo);
            }
            return new OooO0O0(cb0Var, oooO00o, OooO0o0, OooO0Oo, false);
        } else {
            throw ib0.OooOOO0(method, "HEAD method must use Void as response type.", new Object[0]);
        }
    }

    public static <ResponseT> ra0<c60, ResponseT> OooO0o0(eb0 eb0Var, Method method, Type type) {
        try {
            return eb0Var.OooO0oo(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw ib0.OooOOO(method, e, "Unable to create converter for %s", type);
        }
    }

    @Override // com.google.android.exoplayer2.util.fb0
    @Nullable
    public final ReturnT OooO00o(Object[] objArr) {
        return OooO0OO(new xa0(this.OooO00o, objArr, this.OooO0O0, this.OooO0OO), objArr);
    }

    @Nullable
    public abstract ReturnT OooO0OO(na0<ResponseT> na0Var, Object[] objArr);
}
