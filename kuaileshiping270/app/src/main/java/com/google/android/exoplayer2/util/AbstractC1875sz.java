package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1511iu;
import com.google.android.exoplayer2.util.AbstractC1582ku;

/* renamed from: com.google.android.exoplayer2.util.sz */
/* loaded from: classes5.dex */
public abstract class AbstractC1875sz extends AbstractC1372eu implements AbstractC1511iu {
    public static final OooO00o Key = new OooO00o(null);

    /* renamed from: com.google.android.exoplayer2.util.sz$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1407fu<AbstractC1511iu, AbstractC1875sz> {

        /* renamed from: com.google.android.exoplayer2.util.sz$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C3034OooO00o extends AbstractC1943uw implements AbstractC2015wv<AbstractC1582ku.OooO0O0, AbstractC1875sz> {
            public static final C3034OooO00o OooO0Oo = new C3034OooO00o();

            public C3034OooO00o() {
                super(1);
            }

            /* renamed from: OooO0O0 */
            public final AbstractC1875sz invoke(AbstractC1582ku.OooO0O0 oooO0O0) {
                if (!(oooO0O0 instanceof AbstractC1875sz)) {
                    oooO0O0 = null;
                }
                return (AbstractC1875sz) oooO0O0;
            }
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }

        public OooO00o() {
            super(AbstractC1511iu.OooO00o, C3034OooO00o.OooO0Oo);
        }
    }

    public AbstractC1875sz() {
        super(AbstractC1511iu.OooO00o);
    }

    public abstract void dispatch(AbstractC1582ku kuVar, Runnable runnable);

    public void dispatchYield(AbstractC1582ku kuVar, Runnable runnable) {
        dispatch(kuVar, runnable);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1372eu, com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0, com.google.android.exoplayer2.util.AbstractC1582ku
    public <E extends AbstractC1582ku.OooO0O0> E get(AbstractC1582ku.OooO0OO<E> oooO0OO) {
        return (E) AbstractC1511iu.OooO00o.OooO00o(this, oooO0OO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1511iu
    public final <T> AbstractC1476hu<T> interceptContinuation(AbstractC1476hu<? super T> huVar) {
        return new v20(this, huVar);
    }

    public boolean isDispatchNeeded(AbstractC1582ku kuVar) {
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1372eu, com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku minusKey(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        return AbstractC1511iu.OooO00o.OooO0O0(this, oooO0OO);
    }

    public final AbstractC1875sz plus(AbstractC1875sz szVar) {
        return szVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1511iu
    public void releaseInterceptedContinuation(AbstractC1476hu<?> huVar) {
        if (huVar != null) {
            C1267bz<?> OooOO0 = ((v20) huVar).OooOO0();
            if (OooOO0 != null) {
                OooOO0.OooOOOo();
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
    }

    public String toString() {
        return d00.OooO00o(this) + '@' + d00.OooO0O0(this);
    }
}
