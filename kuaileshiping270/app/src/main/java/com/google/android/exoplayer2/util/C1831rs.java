package com.google.android.exoplayer2.util;

import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.rs */
/* loaded from: classes5.dex */
public final class C1831rs<T> implements Serializable {
    public static final OooO00o OooO0Oo = new OooO00o(null);

    /* renamed from: com.google.android.exoplayer2.util.rs$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.rs$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements Serializable {
        public final Throwable OooO0Oo;

        public OooO0O0(Throwable th) {
            C1907tw.OooO0o0(th, "exception");
            this.OooO0Oo = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof OooO0O0) && C1907tw.OooO00o(this.OooO0Oo, ((OooO0O0) obj).OooO0Oo);
        }

        public int hashCode() {
            return this.OooO0Oo.hashCode();
        }

        public String toString() {
            return "Failure(" + this.OooO0Oo + ')';
        }
    }

    public static Object OooO00o(Object obj) {
        return obj;
    }

    public static final Throwable OooO0O0(Object obj) {
        if (obj instanceof OooO0O0) {
            return ((OooO0O0) obj).OooO0Oo;
        }
        return null;
    }

    public static final boolean OooO0OO(Object obj) {
        return obj instanceof OooO0O0;
    }

    public static final boolean OooO0Oo(Object obj) {
        return !(obj instanceof OooO0O0);
    }
}
