package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;

/* loaded from: classes5.dex */
public final class k00 {
    public static final <T> void OooO00o(j00<? super T> j00Var, int i) {
        boolean z = true;
        if (c00.OooO00o()) {
            if (!(i != -1)) {
                throw new AssertionError();
            }
        }
        AbstractC1476hu<? super T> OooO0OO = j00Var.OooO0OO();
        if (i != 4) {
            z = false;
        }
        if (z || !(OooO0OO instanceof v20) || OooO0O0(i) != OooO0O0(j00Var.OooO0o)) {
            OooO0Oo(j00Var, OooO0OO, z);
            return;
        }
        AbstractC1875sz szVar = ((v20) OooO0OO).OooOO0;
        AbstractC1582ku context = OooO0OO.getContext();
        if (szVar.isDispatchNeeded(context)) {
            szVar.dispatch(context, j00Var);
        } else {
            OooO0o0(j00Var);
        }
    }

    public static final boolean OooO0O0(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean OooO0OO(int i) {
        return i == 2;
    }

    public static final <T> void OooO0Oo(j00<? super T> j00Var, AbstractC1476hu<? super T> huVar, boolean z) {
        Object obj;
        Object OooO0oo = j00Var.OooO0oo();
        Throwable OooO0Oo = j00Var.OooO0Oo(OooO0oo);
        if (OooO0Oo != null) {
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            obj = C1868ss.OooO00o(OooO0Oo);
        } else {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            obj = j00Var.OooO0o0(OooO0oo);
        }
        C1831rs.OooO00o(obj);
        if (!z) {
            huVar.resumeWith(obj);
        } else if (huVar != null) {
            v20 v20Var = (v20) huVar;
            AbstractC1582ku context = v20Var.getContext();
            Object OooO0OO = q30.OooO0OO(context, v20Var.OooO);
            try {
                v20Var.OooOO0O.resumeWith(obj);
                C2122zs zsVar = C2122zs.OooO00o;
            } finally {
                q30.OooO00o(context, OooO0OO);
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>");
        }
    }

    public static final void OooO0o0(j00<?> j00Var) {
        q00 OooO00o = v10.OooO0O0.OooO00o();
        if (OooO00o.OooOo0O()) {
            OooO00o.OooOOo(j00Var);
            return;
        }
        OooO00o.OooOo00(true);
        try {
            OooO0Oo(j00Var, j00Var.OooO0OO(), true);
            do {
            } while (OooO00o.OooOo());
        } finally {
            try {
            } finally {
            }
        }
    }
}
