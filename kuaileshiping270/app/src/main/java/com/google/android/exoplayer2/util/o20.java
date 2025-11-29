package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* loaded from: classes5.dex */
public final class o20<T> extends AbstractC1870su implements g20<T>, AbstractC1905tu {
    public final int OooO0Oo;
    public AbstractC1476hu<? super C2122zs> OooO0o;
    public AbstractC1582ku OooO0o0;
    public final g20<T> OooO0oO;
    public final AbstractC1582ku OooO0oo;

    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1227aw<Integer, AbstractC1582ku.OooO0O0, Integer> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(2);
        }

        public final int OooO0O0(int i, AbstractC1582ku.OooO0O0 oooO0O0) {
            return i + 1;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1227aw
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, AbstractC1582ku.OooO0O0 oooO0O0) {
            return Integer.valueOf(OooO0O0(num.intValue(), oooO0O0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o20(g20<? super T> g20Var, AbstractC1582ku kuVar) {
        super(n20.OooO0o0, C1617lu.OooO0Oo);
        this.OooO0oO = g20Var;
        this.OooO0oo = kuVar;
        this.OooO0Oo = ((Number) kuVar.fold(0, OooO00o.OooO0Oo)).intValue();
    }

    @Override // com.google.android.exoplayer2.util.g20
    public Object OooO0OO(T t, AbstractC1476hu<? super C2122zs> huVar) {
        try {
            Object OooO0o0 = OooO0o0(huVar, t);
            if (OooO0o0 == C1726ou.OooO0OO()) {
                C2014wu.OooO0OO(huVar);
            }
            return OooO0o0 == C1726ou.OooO0OO() ? OooO0o0 : C2122zs.OooO00o;
        } catch (Throwable th) {
            this.OooO0o0 = new m20(th);
            throw th;
        }
    }

    public final void OooO0Oo(AbstractC1582ku kuVar, AbstractC1582ku kuVar2, T t) {
        if (!(kuVar2 instanceof m20)) {
            q20.OooO00o(this, kuVar);
            this.OooO0o0 = kuVar;
            return;
        }
        OooO0oO((m20) kuVar2, t);
        throw null;
    }

    public final Object OooO0o0(AbstractC1476hu<? super C2122zs> huVar, T t) {
        AbstractC1264bw bwVar;
        AbstractC1582ku context = huVar.getContext();
        g10.OooO0OO(context);
        AbstractC1582ku kuVar = this.OooO0o0;
        if (kuVar != context) {
            OooO0Oo(context, kuVar, t);
        }
        this.OooO0o = huVar;
        bwVar = p20.OooO00o;
        g20<T> g20Var = this.OooO0oO;
        if (g20Var != null) {
            return bwVar.OooO00o(g20Var, t, this);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
    }

    public final void OooO0oO(m20 m20Var, Object obj) {
        throw new IllegalStateException(C1515iy.OooO0o0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + m20Var.OooO0o0 + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu, com.google.android.exoplayer2.util.AbstractC1905tu
    public AbstractC1905tu getCallerFrame() {
        AbstractC1476hu<? super C2122zs> huVar = this.OooO0o;
        if (!(huVar instanceof AbstractC1905tu)) {
            huVar = null;
        }
        return (AbstractC1905tu) huVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1870su, com.google.android.exoplayer2.util.AbstractC1476hu
    public AbstractC1582ku getContext() {
        AbstractC1582ku context;
        AbstractC1476hu<? super C2122zs> huVar = this.OooO0o;
        return (huVar == null || (context = huVar.getContext()) == null) ? C1617lu.OooO0Oo : context;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu, com.google.android.exoplayer2.util.AbstractC1905tu
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public Object invokeSuspend(Object obj) {
        Throwable OooO0O0 = C1831rs.OooO0O0(obj);
        if (OooO0O0 != null) {
            this.OooO0o0 = new m20(OooO0O0);
        }
        AbstractC1476hu<? super C2122zs> huVar = this.OooO0o;
        if (huVar != null) {
            huVar.resumeWith(obj);
        }
        return C1726ou.OooO0OO();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1870su, com.google.android.exoplayer2.util.AbstractC1762pu
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
