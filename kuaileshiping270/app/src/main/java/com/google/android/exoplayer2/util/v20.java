package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
public final class v20<T> extends j00<T> implements AbstractC1905tu, AbstractC1476hu<T> {
    public static final AtomicReferenceFieldUpdater OooOO0o = AtomicReferenceFieldUpdater.newUpdater(v20.class, Object.class, "_reusableCancellableContinuation");
    public final Object OooO;
    public Object OooO0oO = w20.OooO00o();
    public final AbstractC1905tu OooO0oo;
    public final AbstractC1875sz OooOO0;
    public final AbstractC1476hu<T> OooOO0O;
    public volatile Object _reusableCancellableContinuation;

    /* JADX WARN: Multi-variable type inference failed */
    public v20(AbstractC1875sz szVar, AbstractC1476hu<? super T> huVar) {
        super(-1);
        this.OooOO0 = szVar;
        this.OooOO0O = huVar;
        AbstractC1476hu<T> huVar2 = this.OooOO0O;
        this.OooO0oo = (AbstractC1905tu) (!(huVar2 instanceof AbstractC1905tu) ? null : huVar2);
        this.OooO = q30.OooO0O0(getContext());
        this._reusableCancellableContinuation = null;
    }

    public final Throwable OooO(AbstractC1230az<?> azVar) {
        m30 m30Var;
        do {
            Object obj = this._reusableCancellableContinuation;
            m30Var = w20.OooO0O0;
            if (obj != m30Var) {
                if (obj == null) {
                    return null;
                }
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                } else if (OooOO0o.compareAndSet(this, obj, null)) {
                    return (Throwable) obj;
                } else {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        } while (!OooOO0o.compareAndSet(this, m30Var, azVar));
        return null;
    }

    @Override // com.google.android.exoplayer2.util.j00
    public void OooO00o(Object obj, Throwable th) {
        if (obj instanceof C1658mz) {
            ((C1658mz) obj).OooO0O0.invoke(th);
        }
    }

    @Override // com.google.android.exoplayer2.util.j00
    public AbstractC1476hu<T> OooO0OO() {
        return this;
    }

    @Override // com.google.android.exoplayer2.util.j00
    public Object OooO0oo() {
        Object obj = this.OooO0oO;
        if (c00.OooO00o()) {
            if (!(obj != w20.OooO00o())) {
                throw new AssertionError();
            }
        }
        this.OooO0oO = w20.OooO00o();
        return obj;
    }

    public final C1267bz<?> OooOO0() {
        Object obj = this._reusableCancellableContinuation;
        if (!(obj instanceof C1267bz)) {
            obj = null;
        }
        return (C1267bz) obj;
    }

    public final boolean OooOO0O(C1267bz<?> bzVar) {
        Object obj = this._reusableCancellableContinuation;
        if (obj != null) {
            return !(obj instanceof C1267bz) || obj == bzVar;
        }
        return false;
    }

    public final boolean OooOO0o(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (C1907tw.OooO00o(obj, w20.OooO0O0)) {
                if (OooOO0o.compareAndSet(this, w20.OooO0O0, th)) {
                    return true;
                }
            } else if (obj instanceof Throwable) {
                return true;
            } else {
                if (OooOO0o.compareAndSet(this, obj, null)) {
                    return false;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1905tu
    public AbstractC1905tu getCallerFrame() {
        return this.OooO0oo;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public AbstractC1582ku getContext() {
        return this.OooOO0O.getContext();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1905tu
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public void resumeWith(Object obj) {
        AbstractC1582ku context = this.OooOO0O.getContext();
        Object OooO0Oo = C1767pz.OooO0Oo(obj, null, 1, null);
        if (this.OooOO0.isDispatchNeeded(context)) {
            this.OooO0oO = OooO0Oo;
            this.OooO0o = 0;
            this.OooOO0.dispatch(context, this);
            return;
        }
        c00.OooO00o();
        q00 OooO00o = v10.OooO0O0.OooO00o();
        if (OooO00o.OooOo0O()) {
            this.OooO0oO = OooO0Oo;
            this.OooO0o = 0;
            OooO00o.OooOOo(this);
            return;
        }
        OooO00o.OooOo00(true);
        try {
            AbstractC1582ku context2 = getContext();
            Object OooO0OO = q30.OooO0OO(context2, this.OooO);
            this.OooOO0O.resumeWith(obj);
            C2122zs zsVar = C2122zs.OooO00o;
            q30.OooO00o(context2, OooO0OO);
            do {
            } while (OooO00o.OooOo());
        } finally {
            try {
            } finally {
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.OooOO0 + ", " + d00.OooO0OO(this.OooOO0O) + ']';
    }
}
