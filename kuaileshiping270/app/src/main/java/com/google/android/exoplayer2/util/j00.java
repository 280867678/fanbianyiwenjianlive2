package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;

/* loaded from: classes5.dex */
public abstract class j00<T> extends e40 {
    public int OooO0o;

    public j00(int i) {
        this.OooO0o = i;
    }

    public void OooO00o(Object obj, Throwable th) {
    }

    public abstract AbstractC1476hu<T> OooO0OO();

    public Throwable OooO0Oo(Object obj) {
        if (!(obj instanceof C1622lz)) {
            obj = null;
        }
        C1622lz lzVar = (C1622lz) obj;
        if (lzVar != null) {
            return lzVar.OooO00o;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T OooO0o0(Object obj) {
        return obj;
    }

    public final void OooO0oO(Throwable th, Throwable th2) {
        if (th != null || th2 != null) {
            if (!(th == null || th2 == null)) {
                C1509is.OooO00o(th, th2);
            }
            if (th == null) {
                th = th2;
            }
            C1907tw.OooO0OO(th);
            C1946uz.OooO00o(OooO0OO().getContext(), new b00("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
        }
    }

    public abstract Object OooO0oo();

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        if (c00.OooO00o()) {
            if (!(this.OooO0o != -1)) {
                throw new AssertionError();
            }
        }
        f40 f40Var = this.OooO0o0;
        try {
            AbstractC1476hu<T> OooO0OO = OooO0OO();
            if (OooO0OO != null) {
                v20 v20Var = (v20) OooO0OO;
                AbstractC1476hu<T> huVar = v20Var.OooOO0O;
                AbstractC1582ku context = huVar.getContext();
                Object OooO0oo = OooO0oo();
                Object OooO0OO2 = q30.OooO0OO(context, v20Var.OooO);
                Throwable OooO0Oo = OooO0Oo(OooO0oo);
                c10 c10Var = (OooO0Oo != null || !k00.OooO0O0(this.OooO0o)) ? null : (c10) context.get(c10.OooO0OO);
                if (c10Var != null && !c10Var.isActive()) {
                    Throwable OooO0Oo2 = c10Var.OooO0Oo();
                    OooO00o(OooO0oo, OooO0Oo2);
                    C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                    if (c00.OooO0Oo() && (huVar instanceof AbstractC1905tu)) {
                        OooO0Oo2 = l30.OooO00o(OooO0Oo2, (AbstractC1905tu) huVar);
                    }
                    Object OooO00o = C1868ss.OooO00o(OooO0Oo2);
                    C1831rs.OooO00o(OooO00o);
                    huVar.resumeWith(OooO00o);
                } else if (OooO0Oo != null) {
                    C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                    Object OooO00o2 = C1868ss.OooO00o(OooO0Oo);
                    C1831rs.OooO00o(OooO00o2);
                    huVar.resumeWith(OooO00o2);
                } else {
                    T OooO0o0 = OooO0o0(OooO0oo);
                    C1831rs.OooO00o oooO00o3 = C1831rs.OooO0Oo;
                    C1831rs.OooO00o(OooO0o0);
                    huVar.resumeWith(OooO0o0);
                }
                C2122zs zsVar = C2122zs.OooO00o;
                q30.OooO00o(context, OooO0OO2);
                try {
                    C1831rs.OooO00o oooO00o4 = C1831rs.OooO0Oo;
                    f40Var.OooO0O0();
                    obj2 = C2122zs.OooO00o;
                    C1831rs.OooO00o(obj2);
                } catch (Throwable th) {
                    C1831rs.OooO00o oooO00o5 = C1831rs.OooO0Oo;
                    obj2 = C1868ss.OooO00o(th);
                    C1831rs.OooO00o(obj2);
                }
                OooO0oO(null, C1831rs.OooO0O0(obj2));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>");
        } catch (Throwable th2) {
            try {
                C1831rs.OooO00o oooO00o6 = C1831rs.OooO0Oo;
                f40Var.OooO0O0();
                obj = C2122zs.OooO00o;
                C1831rs.OooO00o(obj);
            } catch (Throwable th3) {
                C1831rs.OooO00o oooO00o7 = C1831rs.OooO0Oo;
                obj = C1868ss.OooO00o(th3);
                C1831rs.OooO00o(obj);
            }
            OooO0oO(th2, C1831rs.OooO0O0(obj));
        }
    }
}
