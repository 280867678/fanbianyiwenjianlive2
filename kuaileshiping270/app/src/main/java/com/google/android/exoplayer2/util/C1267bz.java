package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.c10;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.google.android.exoplayer2.util.bz */
/* loaded from: classes5.dex */
public class C1267bz<T> extends j00<T> implements AbstractC1230az<T>, AbstractC1905tu {
    public static final AtomicIntegerFieldUpdater OooO = AtomicIntegerFieldUpdater.newUpdater(C1267bz.class, "_decision");
    public static final AtomicReferenceFieldUpdater OooOO0 = AtomicReferenceFieldUpdater.newUpdater(C1267bz.class, Object.class, "_state");
    public final AbstractC1582ku OooO0oO;
    public final AbstractC1476hu<T> OooO0oo;
    public volatile int _decision;
    public volatile Object _parentHandle;
    public volatile Object _state;

    /* JADX WARN: Multi-variable type inference failed */
    public C1267bz(AbstractC1476hu<? super T> huVar, int i) {
        super(i);
        this.OooO0oo = huVar;
        if (c00.OooO00o()) {
            if (!(i != -1)) {
                throw new AssertionError();
            }
        }
        this.OooO0oO = this.OooO0oo.getContext();
        this._decision = 0;
        this._state = C1945uy.OooO0Oo;
        this._parentHandle = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void OooOooo(C1267bz bzVar, Object obj, int i, AbstractC2015wv wvVar, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 4) != 0) {
                wvVar = null;
            }
            bzVar.OooOooO(obj, i, wvVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
    }

    public final Void OooO(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    @Override // com.google.android.exoplayer2.util.j00
    public void OooO00o(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof p10) {
                throw new IllegalStateException("Not completed".toString());
            } else if (!(obj2 instanceof C1622lz)) {
                if (obj2 instanceof C1587kz) {
                    C1587kz kzVar = (C1587kz) obj2;
                    if (!kzVar.OooO0OO()) {
                        if (OooOO0.compareAndSet(this, obj2, C1587kz.OooO0O0(kzVar, null, null, null, null, th, 15, null))) {
                            kzVar.OooO0Oo(this, th);
                            return;
                        }
                    } else {
                        throw new IllegalStateException("Must be called at most once".toString());
                    }
                } else if (OooOO0.compareAndSet(this, obj2, new C1587kz(obj2, null, null, null, th, 14, null))) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1230az
    public void OooO0O0(AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        AbstractC2092yy OooOoO = OooOoO(wvVar);
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof C1945uy)) {
                Throwable th = null;
                if (!(obj instanceof AbstractC2092yy)) {
                    boolean z = obj instanceof C1622lz;
                    if (z) {
                        if (!((C1622lz) obj).OooO0O0()) {
                            OooOoOO(wvVar, obj);
                            throw null;
                        } else if (obj instanceof C1340dz) {
                            if (!z) {
                                obj = null;
                            }
                            C1622lz lzVar = (C1622lz) obj;
                            if (lzVar != null) {
                                th = lzVar.OooO00o;
                            }
                            OooOO0(wvVar, th);
                            return;
                        } else {
                            return;
                        }
                    } else if (obj instanceof C1587kz) {
                        C1587kz kzVar = (C1587kz) obj;
                        if (kzVar.OooO0O0 != null) {
                            OooOoOO(wvVar, obj);
                            throw null;
                        } else if (kzVar.OooO0OO()) {
                            OooOO0(wvVar, kzVar.OooO0o0);
                            return;
                        } else {
                            if (OooOO0.compareAndSet(this, obj, C1587kz.OooO0O0(kzVar, null, OooOoO, null, null, null, 29, null))) {
                                return;
                            }
                        }
                    } else {
                        if (OooOO0.compareAndSet(this, obj, new C1587kz(obj, OooOoO, null, null, null, 28, null))) {
                            return;
                        }
                    }
                } else {
                    OooOoOO(wvVar, obj);
                    throw null;
                }
            } else if (OooOO0.compareAndSet(this, obj, OooOoO)) {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.j00
    public final AbstractC1476hu<T> OooO0OO() {
        return this.OooO0oo;
    }

    @Override // com.google.android.exoplayer2.util.j00
    public Throwable OooO0Oo(Object obj) {
        Throwable OooO0Oo = super.OooO0Oo(obj);
        if (OooO0Oo == null) {
            return null;
        }
        AbstractC1476hu<T> huVar = this.OooO0oo;
        return (!c00.OooO0Oo() || !(huVar instanceof AbstractC1905tu)) ? OooO0Oo : l30.OooO00o(OooO0Oo, (AbstractC1905tu) huVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1230az
    public void OooO0o(AbstractC1875sz szVar, T t) {
        AbstractC1476hu<T> huVar = this.OooO0oo;
        AbstractC1875sz szVar2 = null;
        if (!(huVar instanceof v20)) {
            huVar = null;
        }
        v20 v20Var = (v20) huVar;
        if (v20Var != null) {
            szVar2 = v20Var.OooOO0;
        }
        OooOooo(this, t, szVar2 == szVar ? 4 : this.OooO0o, null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.util.j00
    public <T> T OooO0o0(Object obj) {
        return obj instanceof C1587kz ? (T) ((C1587kz) obj).OooO00o : obj;
    }

    @Override // com.google.android.exoplayer2.util.j00
    public Object OooO0oo() {
        return OooOo0O();
    }

    public final void OooOO0(AbstractC2015wv<? super Throwable, C2122zs> wvVar, Throwable th) {
        try {
            wvVar.invoke(th);
        } catch (Throwable th2) {
            AbstractC1582ku context = getContext();
            C1946uz.OooO00o(context, new C1731oz("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void OooOO0O(AbstractC2092yy yyVar, Throwable th) {
        try {
            yyVar.OooO0O0(th);
        } catch (Throwable th2) {
            AbstractC1582ku context = getContext();
            C1946uz.OooO00o(context, new C1731oz("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void OooOO0o(AbstractC2015wv<? super Throwable, C2122zs> wvVar, Throwable th) {
        try {
            wvVar.invoke(th);
        } catch (Throwable th2) {
            AbstractC1582ku context = getContext();
            C1946uz.OooO00o(context, new C1731oz("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final boolean OooOOO(Throwable th) {
        if (!k00.OooO0OO(this.OooO0o)) {
            return false;
        }
        AbstractC1476hu<T> huVar = this.OooO0oo;
        if (!(huVar instanceof v20)) {
            huVar = null;
        }
        v20 v20Var = (v20) huVar;
        if (v20Var != null) {
            return v20Var.OooOO0o(th);
        }
        return false;
    }

    public boolean OooOOO0(Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof p10)) {
                return false;
            }
            z = obj instanceof AbstractC2092yy;
        } while (!OooOO0.compareAndSet(this, obj, new C1340dz(this, th, z)));
        if (!z) {
            obj = null;
        }
        AbstractC2092yy yyVar = (AbstractC2092yy) obj;
        if (yyVar != null) {
            OooOO0O(yyVar, th);
        }
        OooOOo0();
        OooOOo(this.OooO0o);
        return true;
    }

    public final boolean OooOOOO() {
        Throwable OooO2;
        boolean OooOo = OooOo();
        if (!k00.OooO0OO(this.OooO0o)) {
            return OooOo;
        }
        AbstractC1476hu<T> huVar = this.OooO0oo;
        if (!(huVar instanceof v20)) {
            huVar = null;
        }
        v20 v20Var = (v20) huVar;
        if (v20Var == null || (OooO2 = v20Var.OooO(this)) == null) {
            return OooOo;
        }
        if (!OooOo) {
            OooOOO0(OooO2);
        }
        return true;
    }

    public final void OooOOOo() {
        m00 OooOo00 = OooOo00();
        if (OooOo00 != null) {
            OooOo00.OooO0Oo();
        }
        Oooo00O(o10.OooO0Oo);
    }

    public final void OooOOo(int i) {
        if (!Oooo0()) {
            k00.OooO00o(this, i);
        }
    }

    public final void OooOOo0() {
        if (!OooOoO0()) {
            OooOOOo();
        }
    }

    public Throwable OooOOoo(c10 c10Var) {
        return c10Var.OooO0Oo();
    }

    public boolean OooOo() {
        return !(OooOo0O() instanceof p10);
    }

    public final Object OooOo0() {
        c10 c10Var;
        Oooo00o();
        if (Oooo0O0()) {
            return C1726ou.OooO0OO();
        }
        Object OooOo0O = OooOo0O();
        if (OooOo0O instanceof C1622lz) {
            Throwable th = ((C1622lz) OooOo0O).OooO00o;
            if (!c00.OooO0Oo()) {
                throw th;
            }
            throw l30.OooO00o(th, this);
        } else if (!k00.OooO0O0(this.OooO0o) || (c10Var = (c10) getContext().get(c10.OooO0OO)) == null || c10Var.isActive()) {
            return OooO0o0(OooOo0O);
        } else {
            CancellationException OooO0Oo = c10Var.OooO0Oo();
            OooO00o(OooOo0O, OooO0Oo);
            if (!c00.OooO0Oo()) {
                throw OooO0Oo;
            }
            throw l30.OooO00o(OooO0Oo, this);
        }
    }

    public final m00 OooOo00() {
        return (m00) this._parentHandle;
    }

    public final Object OooOo0O() {
        return this._state;
    }

    public void OooOo0o() {
        Oooo00o();
    }

    public final AbstractC2092yy OooOoO(AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        return wvVar instanceof AbstractC2092yy ? (AbstractC2092yy) wvVar : new z00(wvVar);
    }

    public final boolean OooOoO0() {
        AbstractC1476hu<T> huVar = this.OooO0oo;
        return (huVar instanceof v20) && ((v20) huVar).OooOO0O(this);
    }

    public final void OooOoOO(AbstractC2015wv<? super Throwable, C2122zs> wvVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + wvVar + ", already has " + obj).toString());
    }

    public final void OooOoo(Throwable th) {
        if (!OooOOO(th)) {
            OooOOO0(th);
            OooOOo0();
        }
    }

    public String OooOoo0() {
        return "CancellableContinuation";
    }

    public final void OooOooO(Object obj, int i, AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        Object obj2;
        do {
            obj2 = this._state;
            if (obj2 instanceof p10) {
            } else {
                if (obj2 instanceof C1340dz) {
                    C1340dz dzVar = (C1340dz) obj2;
                    if (dzVar.OooO0OO()) {
                        if (wvVar != null) {
                            OooOO0o(wvVar, dzVar.OooO00o);
                            return;
                        }
                        return;
                    }
                }
                OooO(obj);
                throw null;
            }
        } while (!OooOO0.compareAndSet(this, obj2, Oooo000((p10) obj2, obj, i, wvVar, null)));
        OooOOo0();
        OooOOo(i);
    }

    public final boolean Oooo0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!OooO.compareAndSet(this, 0, 2));
        return true;
    }

    public final Object Oooo000(p10 p10Var, Object obj, int i, AbstractC2015wv<? super Throwable, C2122zs> wvVar, Object obj2) {
        if (obj instanceof C1622lz) {
            boolean z = true;
            if (c00.OooO00o()) {
                if (!(obj2 == null)) {
                    throw new AssertionError();
                }
            }
            if (!c00.OooO00o()) {
                return obj;
            }
            if (wvVar != null) {
                z = false;
            }
            if (z) {
                return obj;
            }
            throw new AssertionError();
        } else if (!k00.OooO0O0(i) && obj2 == null) {
            return obj;
        } else {
            if (wvVar == null && !(p10Var instanceof AbstractC2092yy) && obj2 == null) {
                return obj;
            }
            if (!(p10Var instanceof AbstractC2092yy)) {
                p10Var = null;
            }
            return new C1587kz(obj, (AbstractC2092yy) p10Var, wvVar, obj2, null, 16, null);
        }
    }

    public final void Oooo00O(m00 m00Var) {
        this._parentHandle = m00Var;
    }

    public final void Oooo00o() {
        c10 c10Var;
        if (!OooOOOO() && OooOo00() == null && (c10Var = (c10) this.OooO0oo.getContext().get(c10.OooO0OO)) != null) {
            m00 OooO0Oo = c10.OooO00o.OooO0Oo(c10Var, true, false, new C1377ez(c10Var, this), 2, null);
            Oooo00O(OooO0Oo);
            if (OooOo() && !OooOoO0()) {
                OooO0Oo.OooO0Oo();
                Oooo00O(o10.OooO0Oo);
            }
        }
    }

    public final boolean Oooo0O0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!OooO.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1905tu
    public AbstractC1905tu getCallerFrame() {
        AbstractC1476hu<T> huVar = this.OooO0oo;
        if (!(huVar instanceof AbstractC1905tu)) {
            huVar = null;
        }
        return (AbstractC1905tu) huVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public AbstractC1582ku getContext() {
        return this.OooO0oO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1905tu
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public void resumeWith(Object obj) {
        OooOooo(this, C1767pz.OooO0OO(obj, this), this.OooO0o, null, 4, null);
    }

    public String toString() {
        return OooOoo0() + '(' + d00.OooO0OO(this.OooO0oo) + "){" + OooOo0O() + "}@" + d00.OooO0O0(this);
    }
}
