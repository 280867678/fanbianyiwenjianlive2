package com.google.android.exoplayer2.util;

import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.xx */
/* loaded from: classes5.dex */
public class C2054xx {

    /* renamed from: com.google.android.exoplayer2.util.xx$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements AbstractC1944ux<T> {
        public final /* synthetic */ AbstractC1227aw OooO00o;

        public OooO00o(AbstractC1227aw awVar) {
            this.OooO00o = awVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1944ux
        public Iterator<T> iterator() {
            return C2054xx.OooO00o(this.OooO00o);
        }
    }

    public static final <T> Iterator<T> OooO00o(AbstractC1227aw<? super AbstractC2017wx<? super T>, ? super AbstractC1476hu<? super C2122zs>, ? extends Object> awVar) {
        C1907tw.OooO0o0(awVar, "block");
        C1981vx vxVar = new C1981vx();
        vxVar.OooO0oo(C1689nu.OooO00o(awVar, vxVar, vxVar));
        return vxVar;
    }

    public static final <T> AbstractC1944ux<T> OooO0O0(AbstractC1227aw<? super AbstractC2017wx<? super T>, ? super AbstractC1476hu<? super C2122zs>, ? extends Object> awVar) {
        C1907tw.OooO0o0(awVar, "block");
        return new OooO00o(awVar);
    }
}
