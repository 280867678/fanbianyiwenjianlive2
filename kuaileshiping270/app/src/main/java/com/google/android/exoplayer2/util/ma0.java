package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.ra0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public final class ma0 extends ra0.OooO00o {
    public boolean OooO00o = true;

    /* loaded from: classes6.dex */
    public static final class OooO implements ra0<c60, C2122zs> {
        public static final OooO OooO00o = new OooO();

        /* renamed from: OooO0O0 */
        public C2122zs OooO00o(c60 c60Var) {
            c60Var.close();
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO00o implements ra0<c60, c60> {
        public static final OooO00o OooO00o = new OooO00o();

        /* renamed from: OooO0O0 */
        public c60 OooO00o(c60 c60Var) throws IOException {
            try {
                return ib0.OooO00o(c60Var);
            } finally {
                c60Var.close();
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 implements ra0<a60, a60> {
        public static final OooO0O0 OooO00o = new OooO0O0();

        @Override // com.google.android.exoplayer2.util.ra0
        public /* bridge */ /* synthetic */ a60 OooO00o(a60 a60Var) throws IOException {
            a60 a60Var2 = a60Var;
            OooO0O0(a60Var2);
            return a60Var2;
        }

        public a60 OooO0O0(a60 a60Var) {
            return a60Var;
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0OO implements ra0<c60, c60> {
        public static final OooO0OO OooO00o = new OooO0OO();

        @Override // com.google.android.exoplayer2.util.ra0
        public /* bridge */ /* synthetic */ c60 OooO00o(c60 c60Var) throws IOException {
            c60 c60Var2 = c60Var;
            OooO0O0(c60Var2);
            return c60Var2;
        }

        public c60 OooO0O0(c60 c60Var) {
            return c60Var;
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0o implements ra0<Object, String> {
        public static final OooO0o OooO00o = new OooO0o();

        /* renamed from: OooO0O0 */
        public String OooO00o(Object obj) {
            return obj.toString();
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0 implements ra0<c60, Void> {
        public static final OooOO0 OooO00o = new OooOO0();

        /* renamed from: OooO0O0 */
        public Void OooO00o(c60 c60Var) {
            c60Var.close();
            return null;
        }
    }

    @Override // com.google.android.exoplayer2.util.ra0.OooO00o
    @Nullable
    public ra0<?, a60> OooO0OO(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, eb0 eb0Var) {
        if (a60.class.isAssignableFrom(ib0.OooO0oo(type))) {
            return OooO0O0.OooO00o;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.util.ra0.OooO00o
    @Nullable
    public ra0<c60, ?> OooO0Oo(Type type, Annotation[] annotationArr, eb0 eb0Var) {
        if (type == c60.class) {
            if (ib0.OooOO0o(annotationArr, rc0.class)) {
                return OooO0OO.OooO00o;
            }
            return OooO00o.OooO00o;
        } else if (type == Void.class) {
            return OooOO0.OooO00o;
        } else {
            if (!this.OooO00o || type != C2122zs.class) {
                return null;
            }
            try {
                return OooO.OooO00o;
            } catch (NoClassDefFoundError unused) {
                this.OooO00o = false;
                return null;
            }
        }
    }
}
