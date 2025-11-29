package com.google.android.exoplayer2.util;

import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.zx */
/* loaded from: classes5.dex */
public class C2127zx extends C2091yx {

    /* renamed from: com.google.android.exoplayer2.util.zx$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements AbstractC1944ux<T> {
        public final /* synthetic */ Iterator OooO00o;

        public OooO00o(Iterator it) {
            this.OooO00o = it;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1944ux
        public Iterator<T> iterator() {
            return this.OooO00o;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.zx$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<T> {
        public final /* synthetic */ Object OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(Object obj) {
            super(0);
            this.OooO0Oo = obj;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public final T invoke() {
            return this.OooO0Oo;
        }
    }

    public static final <T> AbstractC1944ux<T> OooO0OO(Iterator<? extends T> it) {
        C1907tw.OooO0o0(it, "$this$asSequence");
        return OooO0Oo(new OooO00o(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> AbstractC1944ux<T> OooO0Oo(AbstractC1944ux<? extends T> uxVar) {
        C1907tw.OooO0o0(uxVar, "$this$constrainOnce");
        return uxVar instanceof C1836rx ? uxVar : new C1836rx(uxVar);
    }

    public static final <T> AbstractC1944ux<T> OooO0o0(T t, AbstractC2015wv<? super T, ? extends T> wvVar) {
        C1907tw.OooO0o0(wvVar, "nextFunction");
        if (t == null) {
            return C1873sx.OooO00o;
        }
        return new C1908tx(new OooO0O0(t), wvVar);
    }
}
