package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* renamed from: com.google.android.exoplayer2.util.iu */
/* loaded from: classes5.dex */
public interface AbstractC1511iu extends AbstractC1582ku.OooO0O0 {
    public static final OooO0O0 OooO00o = OooO0O0.OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.iu$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public static <E extends AbstractC1582ku.OooO0O0> E OooO00o(AbstractC1511iu iuVar, AbstractC1582ku.OooO0OO<E> oooO0OO) {
            C1907tw.OooO0o0(oooO0OO, "key");
            if (oooO0OO instanceof AbstractC1407fu) {
                AbstractC1407fu fuVar = (AbstractC1407fu) oooO0OO;
                if (!fuVar.OooO00o(iuVar.getKey())) {
                    return null;
                }
                E e = (E) fuVar.OooO0O0(iuVar);
                if (!(e instanceof AbstractC1582ku.OooO0O0)) {
                    return null;
                }
                return e;
            } else if (AbstractC1511iu.OooO00o != oooO0OO) {
                return null;
            } else {
                if (iuVar != null) {
                    return iuVar;
                }
                throw new NullPointerException("null cannot be cast to non-null type E");
            }
        }

        public static AbstractC1582ku OooO0O0(AbstractC1511iu iuVar, AbstractC1582ku.OooO0OO<?> oooO0OO) {
            C1907tw.OooO0o0(oooO0OO, "key");
            if (!(oooO0OO instanceof AbstractC1407fu)) {
                return AbstractC1511iu.OooO00o == oooO0OO ? C1617lu.OooO0Oo : iuVar;
            }
            AbstractC1407fu fuVar = (AbstractC1407fu) oooO0OO;
            return (!fuVar.OooO00o(iuVar.getKey()) || fuVar.OooO0O0(iuVar) == null) ? iuVar : C1617lu.OooO0Oo;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.iu$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1582ku.OooO0OO<AbstractC1511iu> {
        public static final /* synthetic */ OooO0O0 OooO00o = new OooO0O0();
    }

    <T> AbstractC1476hu<T> interceptContinuation(AbstractC1476hu<? super T> huVar);

    void releaseInterceptedContinuation(AbstractC1476hu<?> huVar);
}
