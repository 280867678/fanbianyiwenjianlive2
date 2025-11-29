package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.by */
/* loaded from: classes5.dex */
public class C1266by extends C1229ay {

    /* renamed from: com.google.android.exoplayer2.util.by$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements Iterable<T> {
        public final /* synthetic */ AbstractC1944ux OooO0Oo;

        public OooO00o(AbstractC1944ux uxVar) {
            this.OooO0Oo = uxVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.OooO0Oo.iterator();
        }
    }

    public static final <T> List<T> OooO(AbstractC1944ux<? extends T> uxVar) {
        C1907tw.OooO0o0(uxVar, "$this$toList");
        return C1546jt.OooO(OooOO0(uxVar));
    }

    public static final <T> Iterable<T> OooO0o(AbstractC1944ux<? extends T> uxVar) {
        C1907tw.OooO0o0(uxVar, "$this$asIterable");
        return new OooO00o(uxVar);
    }

    public static final <T, R> AbstractC1944ux<R> OooO0oO(AbstractC1944ux<? extends T> uxVar, AbstractC2015wv<? super T, ? extends R> wvVar) {
        C1907tw.OooO0o0(uxVar, "$this$map");
        C1907tw.OooO0o0(wvVar, "transform");
        return new C1303cy(uxVar, wvVar);
    }

    public static final <T, C extends Collection<? super T>> C OooO0oo(AbstractC1944ux<? extends T> uxVar, C c) {
        C1907tw.OooO0o0(uxVar, "$this$toCollection");
        C1907tw.OooO0o0(c, "destination");
        for (T t : uxVar) {
            c.add(t);
        }
        return c;
    }

    public static final <T> List<T> OooOO0(AbstractC1944ux<? extends T> uxVar) {
        C1907tw.OooO0o0(uxVar, "$this$toMutableList");
        ArrayList arrayList = new ArrayList();
        OooO0oo(uxVar, arrayList);
        return arrayList;
    }
}
