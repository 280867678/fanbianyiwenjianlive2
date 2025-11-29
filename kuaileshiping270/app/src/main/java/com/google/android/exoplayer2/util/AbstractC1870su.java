package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* renamed from: com.google.android.exoplayer2.util.su */
/* loaded from: classes7.dex */
public abstract class AbstractC1870su extends AbstractC1762pu {
    public final AbstractC1582ku _context;
    public transient AbstractC1476hu<Object> intercepted;

    public AbstractC1870su(AbstractC1476hu<Object> huVar, AbstractC1582ku kuVar) {
        super(huVar);
        this._context = kuVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public AbstractC1582ku getContext() {
        AbstractC1582ku kuVar = this._context;
        C1907tw.OooO0OO(kuVar);
        return kuVar;
    }

    public final AbstractC1476hu<Object> intercepted() {
        AbstractC1476hu<Object> huVar = this.intercepted;
        if (huVar == null) {
            AbstractC1511iu iuVar = (AbstractC1511iu) getContext().get(AbstractC1511iu.OooO00o);
            if (iuVar == null || (huVar = iuVar.interceptContinuation(this)) == null) {
                huVar = this;
            }
            this.intercepted = huVar;
        }
        return huVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public void releaseIntercepted() {
        AbstractC1476hu<?> huVar = this.intercepted;
        if (!(huVar == null || huVar == this)) {
            AbstractC1582ku.OooO0O0 oooO0O0 = getContext().get(AbstractC1511iu.OooO00o);
            C1907tw.OooO0OO(oooO0O0);
            ((AbstractC1511iu) oooO0O0).releaseInterceptedContinuation(huVar);
        }
        this.intercepted = C1833ru.OooO0Oo;
    }

    public AbstractC1870su(AbstractC1476hu<Object> huVar) {
        this(huVar, huVar != null ? huVar.getContext() : null);
    }
}
