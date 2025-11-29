package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.c10;
import com.google.android.exoplayer2.util.c30;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
public class j10 implements c10, AbstractC1481hz, q10 {
    public static final AtomicReferenceFieldUpdater OooO0Oo = AtomicReferenceFieldUpdater.newUpdater(j10.class, Object.class, "_state");
    public volatile Object _parentHandle;
    public volatile Object _state;

    /* loaded from: classes5.dex */
    public static final class OooO00o extends i10<c10> {
        public final OooO0O0 OooO;
        public final j10 OooO0oo;
        public final C1447gz OooOO0;
        public final Object OooOO0O;

        public OooO00o(j10 j10Var, OooO0O0 oooO0O0, C1447gz gzVar, Object obj) {
            super(gzVar.OooO0oo);
            this.OooO0oo = j10Var;
            this.OooO = oooO0O0;
            this.OooOO0 = gzVar;
            this.OooOO0O = obj;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1694nz
        public void OooOOo(Throwable th) {
            this.OooO0oo.OooOo0o(this.OooO, this.OooOO0, this.OooOO0O);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
            OooOOo(th);
            return C2122zs.OooO00o;
        }

        @Override // com.google.android.exoplayer2.util.c30
        public String toString() {
            return "ChildCompletion[" + this.OooOO0 + ", " + this.OooOO0O + ']';
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements x00 {
        public final n10 OooO0Oo;
        public volatile Object _exceptionsHolder = null;
        public volatile int _isCompleting;
        public volatile Object _rootCause;

        public OooO0O0(n10 n10Var, boolean z, Throwable th) {
            this.OooO0Oo = n10Var;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        public final List<Throwable> OooO(Throwable th) {
            ArrayList<Throwable> arrayList;
            m30 m30Var;
            Object OooO0Oo = OooO0Oo();
            if (OooO0Oo == null) {
                arrayList = OooO0O0();
            } else if (OooO0Oo instanceof Throwable) {
                ArrayList<Throwable> OooO0O0 = OooO0O0();
                OooO0O0.add(OooO0Oo);
                arrayList = OooO0O0;
            } else if (OooO0Oo instanceof ArrayList) {
                arrayList = (ArrayList) OooO0Oo;
            } else {
                throw new IllegalStateException(("State is " + OooO0Oo).toString());
            }
            Throwable OooO0o0 = OooO0o0();
            if (OooO0o0 != null) {
                arrayList.add(0, OooO0o0);
            }
            if (th != null && (!C1907tw.OooO00o(th, OooO0o0))) {
                arrayList.add(th);
            }
            m30Var = k10.OooO0o0;
            OooOO0O(m30Var);
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void OooO00o(Throwable th) {
            Throwable OooO0o0 = OooO0o0();
            if (OooO0o0 == null) {
                OooOO0o(th);
            } else if (th != OooO0o0) {
                Object OooO0Oo = OooO0Oo();
                if (OooO0Oo == null) {
                    OooOO0O(th);
                } else if (OooO0Oo instanceof Throwable) {
                    if (th != OooO0Oo) {
                        ArrayList<Throwable> OooO0O0 = OooO0O0();
                        OooO0O0.add(OooO0Oo);
                        OooO0O0.add(th);
                        C2122zs zsVar = C2122zs.OooO00o;
                        OooOO0O(OooO0O0);
                    }
                } else if (OooO0Oo instanceof ArrayList) {
                    ((ArrayList) OooO0Oo).add(th);
                } else {
                    throw new IllegalStateException(("State is " + OooO0Oo).toString());
                }
            }
        }

        public final ArrayList<Throwable> OooO0O0() {
            return new ArrayList<>(4);
        }

        @Override // com.google.android.exoplayer2.util.x00
        public n10 OooO0OO() {
            return this.OooO0Oo;
        }

        public final Object OooO0Oo() {
            return this._exceptionsHolder;
        }

        public final boolean OooO0o() {
            return OooO0o0() != null;
        }

        public final Throwable OooO0o0() {
            return (Throwable) this._rootCause;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean OooO0oO() {
            return this._isCompleting;
        }

        public final boolean OooO0oo() {
            m30 m30Var;
            Object OooO0Oo = OooO0Oo();
            m30Var = k10.OooO0o0;
            return OooO0Oo == m30Var;
        }

        public final void OooOO0(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final void OooOO0O(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void OooOO0o(Throwable th) {
            this._rootCause = th;
        }

        @Override // com.google.android.exoplayer2.util.x00
        public boolean isActive() {
            return OooO0o0() == null;
        }

        public String toString() {
            return "Finishing[cancelling=" + OooO0o() + ", completing=" + OooO0oO() + ", rootCause=" + OooO0o0() + ", exceptions=" + OooO0Oo() + ", list=" + OooO0OO() + ']';
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0OO extends c30.OooO00o {
        public final /* synthetic */ j10 OooO0Oo;
        public final /* synthetic */ Object OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(c30 c30Var, c30 c30Var2, j10 j10Var, Object obj) {
            super(c30Var2);
            this.OooO0Oo = j10Var;
            this.OooO0o0 = obj;
        }

        /* renamed from: OooO */
        public Object OooO0oO(c30 c30Var) {
            if (this.OooO0Oo.Oooo00O() == this.OooO0o0) {
                return null;
            }
            return b30.OooO00o();
        }
    }

    public j10(boolean z) {
        this._state = z ? k10.OooO0oO : k10.OooO0o;
        this._parentHandle = null;
    }

    public static /* synthetic */ CancellationException OooooO0(j10 j10Var, Throwable th, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return j10Var.Ooooo0o(th, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    public final void OooO(Throwable th, List<? extends Throwable> list) {
        if (list.size() > 1) {
            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
            Throwable OooOO0O = !c00.OooO0Oo() ? th : l30.OooOO0O(th);
            for (Throwable th2 : list) {
                if (c00.OooO0Oo()) {
                    th2 = l30.OooOO0O(th2);
                }
                if (th2 != th && th2 != OooOO0O && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                    C1509is.OooO00o(th, th2);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.c10
    public final m00 OooO0OO(boolean z, boolean z2, AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        Throwable th;
        Throwable th2 = null;
        i10<?> i10Var = null;
        while (true) {
            Object Oooo00O = Oooo00O();
            if (Oooo00O instanceof p00) {
                p00 p00Var = (p00) Oooo00O;
                if (p00Var.isActive()) {
                    if (i10Var == null) {
                        i10Var = Oooo0oo(wvVar, z);
                    }
                    if (OooO0Oo.compareAndSet(this, Oooo00O, i10Var)) {
                        return i10Var;
                    }
                } else {
                    OoooOOO(p00Var);
                }
            } else if (Oooo00O instanceof x00) {
                n10 OooO0OO2 = ((x00) Oooo00O).OooO0OO();
                if (OooO0OO2 != null) {
                    m00 m00Var = o10.OooO0Oo;
                    if (!z || !(Oooo00O instanceof OooO0O0)) {
                        th = null;
                    } else {
                        synchronized (Oooo00O) {
                            th = ((OooO0O0) Oooo00O).OooO0o0();
                            if (th == null || ((wvVar instanceof C1447gz) && !((OooO0O0) Oooo00O).OooO0oO())) {
                                if (i10Var == null) {
                                    i10Var = Oooo0oo(wvVar, z);
                                }
                                if (OooO0oo(Oooo00O, OooO0OO2, i10Var)) {
                                    if (th == null) {
                                        return i10Var;
                                    }
                                    m00Var = i10Var;
                                }
                            }
                            C2122zs zsVar = C2122zs.OooO00o;
                        }
                    }
                    if (th != null) {
                        if (z2) {
                            wvVar.invoke(th);
                        }
                        return m00Var;
                    }
                    if (i10Var == null) {
                        i10Var = Oooo0oo(wvVar, z);
                    }
                    if (OooO0oo(Oooo00O, OooO0OO2, i10Var)) {
                        return i10Var;
                    }
                } else if (Oooo00O != null) {
                    OoooOOo((i10) Oooo00O);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode<*>");
                }
            } else {
                if (z2) {
                    if (!(Oooo00O instanceof C1622lz)) {
                        Oooo00O = null;
                    }
                    C1622lz lzVar = (C1622lz) Oooo00O;
                    if (lzVar != null) {
                        th2 = lzVar.OooO00o;
                    }
                    wvVar.invoke(th2);
                }
                return o10.OooO0Oo;
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.c10
    public final CancellationException OooO0Oo() {
        Object Oooo00O = Oooo00O();
        if (Oooo00O instanceof OooO0O0) {
            Throwable OooO0o0 = ((OooO0O0) Oooo00O).OooO0o0();
            if (OooO0o0 != null) {
                CancellationException Ooooo0o = Ooooo0o(OooO0o0, d00.OooO00o(this) + " is cancelling");
                if (Ooooo0o != null) {
                    return Ooooo0o;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (Oooo00O instanceof x00) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (Oooo00O instanceof C1622lz) {
            return OooooO0(this, ((C1622lz) Oooo00O).OooO00o, null, 1, null);
        } else {
            return new d10(d00.OooO00o(this) + " has completed normally", null, this);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1481hz
    public final void OooO0o0(q10 q10Var) {
        OooOOOo(q10Var);
    }

    public final boolean OooO0oo(Object obj, n10 n10Var, i10<?> i10Var) {
        int OooOOo0;
        OooO0OO oooO0OO = new OooO0OO(i10Var, i10Var, this, obj);
        do {
            OooOOo0 = n10Var.OooOO0o().OooOOo0(i10Var, n10Var, oooO0OO);
            if (OooOOo0 == 1) {
                return true;
            }
        } while (OooOOo0 != 2);
        return false;
    }

    public void OooOO0O(Object obj) {
    }

    @Override // com.google.android.exoplayer2.util.q10
    public CancellationException OooOO0o() {
        Throwable th;
        Object Oooo00O = Oooo00O();
        CancellationException cancellationException = null;
        if (Oooo00O instanceof OooO0O0) {
            th = ((OooO0O0) Oooo00O).OooO0o0();
        } else if (Oooo00O instanceof C1622lz) {
            th = ((C1622lz) Oooo00O).OooO00o;
        } else if (!(Oooo00O instanceof x00)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + Oooo00O).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        CancellationException cancellationException2 = cancellationException;
        if (cancellationException2 != null) {
            return cancellationException2;
        }
        return new d10("Parent job is " + Ooooo00(Oooo00O), th, this);
    }

    @Override // com.google.android.exoplayer2.util.c10
    public void OooOOO0(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new d10(OooOo00(), null, this);
        }
        OooOOo0(cancellationException);
    }

    @Override // com.google.android.exoplayer2.util.c10
    public final AbstractC1412fz OooOOOO(AbstractC1481hz hzVar) {
        m00 OooO0Oo2 = c10.OooO00o.OooO0Oo(this, true, false, new C1447gz(this, hzVar), 2, null);
        if (OooO0Oo2 != null) {
            return (AbstractC1412fz) OooO0Oo2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
    }

    public final boolean OooOOOo(Object obj) {
        Object obj2;
        m30 m30Var;
        m30 m30Var2;
        m30 m30Var3;
        obj2 = k10.OooO00o;
        if (OooOooO() && (obj2 = OooOOo(obj)) == k10.OooO0O0) {
            return true;
        }
        m30Var = k10.OooO00o;
        if (obj2 == m30Var) {
            obj2 = Oooo0o(obj);
        }
        m30Var2 = k10.OooO00o;
        if (obj2 == m30Var2 || obj2 == k10.OooO0O0) {
            return true;
        }
        m30Var3 = k10.OooO0Oo;
        if (obj2 == m30Var3) {
            return false;
        }
        OooOO0O(obj2);
        return true;
    }

    public final Object OooOOo(Object obj) {
        m30 m30Var;
        Object Oooooo;
        m30 m30Var2;
        do {
            Object Oooo00O = Oooo00O();
            if (!(Oooo00O instanceof x00) || ((Oooo00O instanceof OooO0O0) && ((OooO0O0) Oooo00O).OooO0oO())) {
                m30Var = k10.OooO00o;
                return m30Var;
            }
            Oooooo = Oooooo(Oooo00O, new C1622lz(OooOo(obj), false, 2, null));
            m30Var2 = k10.OooO0OO;
        } while (Oooooo == m30Var2);
        return Oooooo;
    }

    public void OooOOo0(Throwable th) {
        OooOOOo(th);
    }

    public final boolean OooOOoo(Throwable th) {
        if (Oooo0o0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        AbstractC1412fz Oooo000 = Oooo000();
        return (Oooo000 == null || Oooo000 == o10.OooO0Oo) ? z : Oooo000.OooO0O0(th) || z;
    }

    public final Throwable OooOo(Object obj) {
        if (obj != null ? obj instanceof Throwable : true) {
            return obj != null ? (Throwable) obj : new d10(OooOo00(), null, this);
        }
        if (obj != null) {
            return ((q10) obj).OooOO0o();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    public boolean OooOo0(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return OooOOOo(th) && OooOoo();
    }

    public String OooOo00() {
        return "Job was cancelled";
    }

    public final void OooOo0O(x00 x00Var, Object obj) {
        AbstractC1412fz Oooo000 = Oooo000();
        if (Oooo000 != null) {
            Oooo000.OooO0Oo();
            OoooOoO(o10.OooO0Oo);
        }
        Throwable th = null;
        if (!(obj instanceof C1622lz)) {
            obj = null;
        }
        C1622lz lzVar = (C1622lz) obj;
        if (lzVar != null) {
            th = lzVar.OooO00o;
        }
        if (x00Var instanceof i10) {
            try {
                ((i10) x00Var).OooOOo(th);
            } catch (Throwable th2) {
                Oooo0(new C1731oz("Exception in completion handler " + x00Var + " for " + this, th2));
            }
        } else {
            n10 OooO0OO2 = x00Var.OooO0OO();
            if (OooO0OO2 != null) {
                OoooO0O(OooO0OO2, th);
            }
        }
    }

    public final void OooOo0o(OooO0O0 oooO0O0, C1447gz gzVar, Object obj) {
        if (c00.OooO00o()) {
            if (!(Oooo00O() == oooO0O0)) {
                throw new AssertionError();
            }
        }
        C1447gz OoooO00 = OoooO00(gzVar);
        if (OoooO00 == null || !Ooooooo(oooO0O0, OoooO00, obj)) {
            OooOO0O(OooOoO0(oooO0O0, obj));
        }
    }

    public final C1447gz OooOoO(x00 x00Var) {
        C1447gz gzVar = (C1447gz) (!(x00Var instanceof C1447gz) ? null : x00Var);
        if (gzVar != null) {
            return gzVar;
        }
        n10 OooO0OO2 = x00Var.OooO0OO();
        if (OooO0OO2 != null) {
            return OoooO00(OooO0OO2);
        }
        return null;
    }

    public final Object OooOoO0(OooO0O0 oooO0O0, Object obj) {
        boolean OooO0o;
        Throwable OooOoo0;
        boolean z = true;
        if (c00.OooO00o()) {
            if (!(Oooo00O() == oooO0O0)) {
                throw new AssertionError();
            }
        }
        if (c00.OooO00o() && !(!oooO0O0.OooO0oo())) {
            throw new AssertionError();
        } else if (!c00.OooO00o() || oooO0O0.OooO0oO()) {
            C1622lz lzVar = (C1622lz) (!(obj instanceof C1622lz) ? null : obj);
            Throwable th = lzVar != null ? lzVar.OooO00o : null;
            synchronized (oooO0O0) {
                OooO0o = oooO0O0.OooO0o();
                List<Throwable> OooO = oooO0O0.OooO(th);
                OooOoo0 = OooOoo0(oooO0O0, OooO);
                if (OooOoo0 != null) {
                    OooO(OooOoo0, OooO);
                }
            }
            if (!(OooOoo0 == null || OooOoo0 == th)) {
                obj = new C1622lz(OooOoo0, false, 2, null);
            }
            if (OooOoo0 != null) {
                if (!OooOOoo(OooOoo0) && !Oooo00o(OooOoo0)) {
                    z = false;
                }
                if (z) {
                    if (obj != null) {
                        ((C1622lz) obj).OooO0O0();
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                    }
                }
            }
            if (!OooO0o) {
                OoooO(OooOoo0);
            }
            OoooOO0(obj);
            boolean compareAndSet = OooO0Oo.compareAndSet(this, oooO0O0, k10.OooO0oO(obj));
            if (!c00.OooO00o() || compareAndSet) {
                OooOo0O(oooO0O0, obj);
                return obj;
            }
            throw new AssertionError();
        } else {
            throw new AssertionError();
        }
    }

    public final Throwable OooOoOO(Object obj) {
        if (!(obj instanceof C1622lz)) {
            obj = null;
        }
        C1622lz lzVar = (C1622lz) obj;
        if (lzVar != null) {
            return lzVar.OooO00o;
        }
        return null;
    }

    public boolean OooOoo() {
        return true;
    }

    public final Throwable OooOoo0(OooO0O0 oooO0O0, List<? extends Throwable> list) {
        Object obj = null;
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!(((Throwable) next) instanceof CancellationException)) {
                    obj = next;
                    break;
                }
            }
            Throwable th = (Throwable) obj;
            return th != null ? th : list.get(0);
        } else if (oooO0O0.OooO0o()) {
            return new d10(OooOo00(), null, this);
        } else {
            return null;
        }
    }

    public boolean OooOooO() {
        return false;
    }

    public final n10 OooOooo(x00 x00Var) {
        n10 OooO0OO2 = x00Var.OooO0OO();
        if (OooO0OO2 != null) {
            return OooO0OO2;
        }
        if (x00Var instanceof p00) {
            return new n10();
        }
        if (x00Var instanceof i10) {
            OoooOOo((i10) x00Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + x00Var).toString());
    }

    public String Oooo() {
        return d00.OooO00o(this);
    }

    public void Oooo0(Throwable th) {
        throw th;
    }

    public final AbstractC1412fz Oooo000() {
        return (AbstractC1412fz) this._parentHandle;
    }

    public final Object Oooo00O() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof i30)) {
                return obj;
            }
            ((i30) obj).OooO0OO(this);
        }
    }

    public boolean Oooo00o(Throwable th) {
        return false;
    }

    public final void Oooo0O0(c10 c10Var) {
        if (c00.OooO00o()) {
            if (!(Oooo000() == null)) {
                throw new AssertionError();
            }
        }
        if (c10Var == null) {
            OoooOoO(o10.OooO0Oo);
            return;
        }
        c10Var.start();
        AbstractC1412fz OooOOOO = c10Var.OooOOOO(this);
        OoooOoO(OooOOOO);
        if (Oooo0OO()) {
            OooOOOO.OooO0Oo();
            OoooOoO(o10.OooO0Oo);
        }
    }

    public final boolean Oooo0OO() {
        return !(Oooo00O() instanceof x00);
    }

    public final Object Oooo0o(Object obj) {
        m30 m30Var;
        m30 m30Var2;
        m30 m30Var3;
        m30 m30Var4;
        m30 m30Var5;
        m30 m30Var6;
        Throwable th = null;
        Throwable th2 = null;
        while (true) {
            Object Oooo00O = Oooo00O();
            if (Oooo00O instanceof OooO0O0) {
                synchronized (Oooo00O) {
                    if (((OooO0O0) Oooo00O).OooO0oo()) {
                        m30Var2 = k10.OooO0Oo;
                        return m30Var2;
                    }
                    boolean OooO0o = ((OooO0O0) Oooo00O).OooO0o();
                    if (obj != null || !OooO0o) {
                        if (th2 == null) {
                            th2 = OooOo(obj);
                        }
                        ((OooO0O0) Oooo00O).OooO00o(th2);
                    }
                    th = ((OooO0O0) Oooo00O).OooO0o0();
                    if (!OooO0o) {
                    }
                    if (th != null) {
                        OoooO0(((OooO0O0) Oooo00O).OooO0OO(), th);
                    }
                    m30Var = k10.OooO00o;
                    return m30Var;
                }
            } else if (Oooo00O instanceof x00) {
                if (th2 == null) {
                    th2 = OooOo(obj);
                }
                x00 x00Var = (x00) Oooo00O;
                if (!x00Var.isActive()) {
                    Object Oooooo = Oooooo(Oooo00O, new C1622lz(th2, false, 2, null));
                    m30Var5 = k10.OooO00o;
                    if (Oooooo != m30Var5) {
                        m30Var6 = k10.OooO0OO;
                        if (Oooooo != m30Var6) {
                            return Oooooo;
                        }
                    } else {
                        throw new IllegalStateException(("Cannot happen in " + Oooo00O).toString());
                    }
                } else if (Oooooo0(x00Var, th2)) {
                    m30Var4 = k10.OooO00o;
                    return m30Var4;
                }
            } else {
                m30Var3 = k10.OooO0Oo;
                return m30Var3;
            }
        }
    }

    public boolean Oooo0o0() {
        return false;
    }

    public final Object Oooo0oO(Object obj) {
        Object Oooooo;
        m30 m30Var;
        m30 m30Var2;
        do {
            Oooooo = Oooooo(Oooo00O(), obj);
            m30Var = k10.OooO00o;
            if (Oooooo != m30Var) {
                m30Var2 = k10.OooO0OO;
            } else {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, OooOoOO(obj));
            }
        } while (Oooooo == m30Var2);
        return Oooooo;
    }

    public final i10<?> Oooo0oo(AbstractC2015wv<? super Throwable, C2122zs> wvVar, boolean z) {
        boolean z2 = true;
        e10 e10Var = null;
        if (z) {
            if (wvVar instanceof e10) {
                e10Var = wvVar;
            }
            e10 e10Var2 = e10Var;
            if (e10Var2 != null) {
                if (c00.OooO00o()) {
                    if (e10Var2.OooO0oO != this) {
                        z2 = false;
                    }
                    if (!z2) {
                        throw new AssertionError();
                    }
                }
                if (e10Var2 != null) {
                    return e10Var2;
                }
            }
            return new a10(this, wvVar);
        }
        if (wvVar instanceof i10) {
            e10Var = wvVar;
        }
        i10<?> i10Var = e10Var;
        if (i10Var != null) {
            if (c00.OooO00o()) {
                if (i10Var.OooO0oO != this || (i10Var instanceof e10)) {
                    z2 = false;
                }
                if (!z2) {
                    throw new AssertionError();
                }
            }
            if (i10Var != null) {
                return i10Var;
            }
        }
        return new b10(this, wvVar);
    }

    public void OoooO(Throwable th) {
    }

    public final void OoooO0(n10 n10Var, Throwable th) {
        OoooO(th);
        Object OooOO0 = n10Var.OooOO0();
        if (OooOO0 != null) {
            C1731oz ozVar = null;
            for (c30 c30Var = (c30) OooOO0; !C1907tw.OooO00o(c30Var, n10Var); c30Var = c30Var.OooOO0O()) {
                if (c30Var instanceof e10) {
                    i10 i10Var = (i10) c30Var;
                    try {
                        i10Var.OooOOo(th);
                    } catch (Throwable th2) {
                        if (ozVar != null) {
                            C1509is.OooO00o(ozVar, th2);
                            if (ozVar != null) {
                            }
                        }
                        ozVar = new C1731oz("Exception in completion handler " + i10Var + " for " + this, th2);
                        C2122zs zsVar = C2122zs.OooO00o;
                    }
                }
            }
            if (ozVar != null) {
                Oooo0(ozVar);
            }
            OooOOoo(th);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    public final C1447gz OoooO00(c30 c30Var) {
        while (c30Var.OooOOO0()) {
            c30Var = c30Var.OooOO0o();
        }
        while (true) {
            c30Var = c30Var.OooOO0O();
            if (!c30Var.OooOOO0()) {
                if (c30Var instanceof C1447gz) {
                    return (C1447gz) c30Var;
                }
                if (c30Var instanceof n10) {
                    return null;
                }
            }
        }
    }

    public final void OoooO0O(n10 n10Var, Throwable th) {
        Object OooOO0 = n10Var.OooOO0();
        if (OooOO0 != null) {
            C1731oz ozVar = null;
            for (c30 c30Var = (c30) OooOO0; !C1907tw.OooO00o(c30Var, n10Var); c30Var = c30Var.OooOO0O()) {
                if (c30Var instanceof i10) {
                    i10 i10Var = (i10) c30Var;
                    try {
                        i10Var.OooOOo(th);
                    } catch (Throwable th2) {
                        if (ozVar != null) {
                            C1509is.OooO00o(ozVar, th2);
                            if (ozVar != null) {
                            }
                        }
                        ozVar = new C1731oz("Exception in completion handler " + i10Var + " for " + this, th2);
                        C2122zs zsVar = C2122zs.OooO00o;
                    }
                }
            }
            if (ozVar != null) {
                Oooo0(ozVar);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    public void OoooOO0(Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.exoplayer2.util.w00] */
    public final void OoooOOO(p00 p00Var) {
        n10 n10Var = new n10();
        n10 n10Var2 = n10Var;
        if (!p00Var.isActive()) {
            n10Var2 = new w00(n10Var);
        }
        OooO0Oo.compareAndSet(this, p00Var, n10Var2);
    }

    public final void OoooOOo(i10<?> i10Var) {
        i10Var.OooO0o(new n10());
        OooO0Oo.compareAndSet(this, i10Var, i10Var.OooOO0O());
    }

    public final void OoooOo0(i10<?> i10Var) {
        Object Oooo00O;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        p00 p00Var;
        do {
            Oooo00O = Oooo00O();
            if (Oooo00O instanceof i10) {
                if (Oooo00O == i10Var) {
                    atomicReferenceFieldUpdater = OooO0Oo;
                    p00Var = k10.OooO0oO;
                } else {
                    return;
                }
            } else if ((Oooo00O instanceof x00) && ((x00) Oooo00O).OooO0OO() != null) {
                i10Var.OooOOO();
                return;
            } else {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, Oooo00O, p00Var));
    }

    public final void OoooOoO(AbstractC1412fz fzVar) {
        this._parentHandle = fzVar;
    }

    public final int OoooOoo(Object obj) {
        p00 p00Var;
        if (obj instanceof p00) {
            if (((p00) obj).isActive()) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = OooO0Oo;
            p00Var = k10.OooO0oO;
            if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, p00Var)) {
                return -1;
            }
            o000oOoO();
            return 1;
        } else if (!(obj instanceof w00)) {
            return 0;
        } else {
            if (!OooO0Oo.compareAndSet(this, obj, ((w00) obj).OooO0OO())) {
                return -1;
            }
            o000oOoO();
            return 1;
        }
    }

    public final String Ooooo00(Object obj) {
        if (!(obj instanceof OooO0O0)) {
            return obj instanceof x00 ? ((x00) obj).isActive() ? "Active" : "New" : obj instanceof C1622lz ? "Cancelled" : "Completed";
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        return oooO0O0.OooO0o() ? "Cancelling" : oooO0O0.OooO0oO() ? "Completing" : "Active";
    }

    public final CancellationException Ooooo0o(Throwable th, String str) {
        CancellationException cancellationException = (CancellationException) (!(th instanceof CancellationException) ? null : th);
        if (cancellationException == null) {
            if (str == null) {
                str = OooOo00();
            }
            cancellationException = new d10(str, th, this);
        }
        return cancellationException;
    }

    public final String OooooOO() {
        return Oooo() + '{' + Ooooo00(Oooo00O()) + '}';
    }

    public final boolean OooooOo(x00 x00Var, Object obj) {
        if (c00.OooO00o()) {
            if (!((x00Var instanceof p00) || (x00Var instanceof i10))) {
                throw new AssertionError();
            }
        }
        if (c00.OooO00o() && !(!(obj instanceof C1622lz))) {
            throw new AssertionError();
        } else if (!OooO0Oo.compareAndSet(this, x00Var, k10.OooO0oO(obj))) {
            return false;
        } else {
            OoooO(null);
            OoooOO0(obj);
            OooOo0O(x00Var, obj);
            return true;
        }
    }

    public final Object Oooooo(Object obj, Object obj2) {
        m30 m30Var;
        m30 m30Var2;
        if (!(obj instanceof x00)) {
            m30Var2 = k10.OooO00o;
            return m30Var2;
        } else if ((!(obj instanceof p00) && !(obj instanceof i10)) || (obj instanceof C1447gz) || (obj2 instanceof C1622lz)) {
            return OoooooO((x00) obj, obj2);
        } else {
            if (OooooOo((x00) obj, obj2)) {
                return obj2;
            }
            m30Var = k10.OooO0OO;
            return m30Var;
        }
    }

    public final boolean Oooooo0(x00 x00Var, Throwable th) {
        if (c00.OooO00o() && !(!(x00Var instanceof OooO0O0))) {
            throw new AssertionError();
        } else if (!c00.OooO00o() || x00Var.isActive()) {
            n10 OooOooo = OooOooo(x00Var);
            if (OooOooo == null) {
                return false;
            }
            if (!OooO0Oo.compareAndSet(this, x00Var, new OooO0O0(OooOooo, false, th))) {
                return false;
            }
            OoooO0(OooOooo, th);
            return true;
        } else {
            throw new AssertionError();
        }
    }

    public final Object OoooooO(x00 x00Var, Object obj) {
        m30 m30Var;
        m30 m30Var2;
        m30 m30Var3;
        n10 OooOooo = OooOooo(x00Var);
        if (OooOooo != null) {
            Throwable th = null;
            OooO0O0 oooO0O0 = (OooO0O0) (!(x00Var instanceof OooO0O0) ? null : x00Var);
            if (oooO0O0 == null) {
                oooO0O0 = new OooO0O0(OooOooo, false, null);
            }
            synchronized (oooO0O0) {
                if (oooO0O0.OooO0oO()) {
                    m30Var3 = k10.OooO00o;
                    return m30Var3;
                }
                oooO0O0.OooOO0(true);
                if (oooO0O0 == x00Var || OooO0Oo.compareAndSet(this, x00Var, oooO0O0)) {
                    if (c00.OooO00o() && !(!oooO0O0.OooO0oo())) {
                        throw new AssertionError();
                    }
                    boolean OooO0o = oooO0O0.OooO0o();
                    C1622lz lzVar = (C1622lz) (!(obj instanceof C1622lz) ? null : obj);
                    if (lzVar != null) {
                        oooO0O0.OooO00o(lzVar.OooO00o);
                    }
                    Throwable OooO0o0 = oooO0O0.OooO0o0();
                    if (true ^ OooO0o) {
                        th = OooO0o0;
                    }
                    C2122zs zsVar = C2122zs.OooO00o;
                    if (th != null) {
                        OoooO0(OooOooo, th);
                    }
                    C1447gz OooOoO = OooOoO(x00Var);
                    if (OooOoO == null || !Ooooooo(oooO0O0, OooOoO, obj)) {
                        return OooOoO0(oooO0O0, obj);
                    }
                    return k10.OooO0O0;
                }
                m30Var2 = k10.OooO0OO;
                return m30Var2;
            }
        }
        m30Var = k10.OooO0OO;
        return m30Var;
    }

    public final boolean Ooooooo(OooO0O0 oooO0O0, C1447gz gzVar, Object obj) {
        while (c10.OooO00o.OooO0Oo(gzVar.OooO0oo, false, false, new OooO00o(this, oooO0O0, gzVar, obj), 1, null) == o10.OooO0Oo) {
            gzVar = OoooO00(gzVar);
            if (gzVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public <R> R fold(R r, AbstractC1227aw<? super R, ? super AbstractC1582ku.OooO0O0, ? extends R> awVar) {
        return (R) c10.OooO00o.OooO0O0(this, r, awVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0, com.google.android.exoplayer2.util.AbstractC1582ku
    public <E extends AbstractC1582ku.OooO0O0> E get(AbstractC1582ku.OooO0OO<E> oooO0OO) {
        return (E) c10.OooO00o.OooO0OO(this, oooO0OO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0
    public final AbstractC1582ku.OooO0OO<?> getKey() {
        return c10.OooO0OO;
    }

    @Override // com.google.android.exoplayer2.util.c10
    public boolean isActive() {
        Object Oooo00O = Oooo00O();
        return (Oooo00O instanceof x00) && ((x00) Oooo00O).isActive();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku minusKey(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        return c10.OooO00o.OooO0o0(this, oooO0OO);
    }

    public void o000oOoO() {
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku plus(AbstractC1582ku kuVar) {
        return c10.OooO00o.OooO0o(this, kuVar);
    }

    @Override // com.google.android.exoplayer2.util.c10
    public final boolean start() {
        int OoooOoo;
        do {
            OoooOoo = OoooOoo(Oooo00O());
            if (OoooOoo == 0) {
                return false;
            }
        } while (OoooOoo != 1);
        return true;
    }

    public String toString() {
        return OooooOO() + '@' + d00.OooO0O0(this);
    }
}
