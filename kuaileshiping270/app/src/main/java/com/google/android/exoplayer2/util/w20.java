package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;
import java.util.concurrent.CancellationException;

/* loaded from: classes5.dex */
public final class w20 {
    public static final m30 OooO00o = new m30("UNDEFINED");
    public static final m30 OooO0O0 = new m30("REUSABLE_CLAIMED");

    public static final <T> void OooO0O0(AbstractC1476hu<? super T> huVar, Object obj, AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        boolean z;
        if (huVar instanceof v20) {
            v20 v20Var = (v20) huVar;
            Object OooO0O02 = C1767pz.OooO0O0(obj, wvVar);
            if (v20Var.OooOO0.isDispatchNeeded(v20Var.getContext())) {
                v20Var.OooO0oO = OooO0O02;
                v20Var.OooO0o = 1;
                v20Var.OooOO0.dispatch(v20Var.getContext(), v20Var);
                return;
            }
            c00.OooO00o();
            q00 OooO00o2 = v10.OooO0O0.OooO00o();
            if (OooO00o2.OooOo0O()) {
                v20Var.OooO0oO = OooO0O02;
                v20Var.OooO0o = 1;
                OooO00o2.OooOOo(v20Var);
                return;
            }
            OooO00o2.OooOo00(true);
            try {
                c10 c10Var = (c10) v20Var.getContext().get(c10.OooO0OO);
                if (c10Var == null || c10Var.isActive()) {
                    z = false;
                } else {
                    CancellationException OooO0Oo = c10Var.OooO0Oo();
                    v20Var.OooO00o(OooO0O02, OooO0Oo);
                    C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                    Object OooO00o3 = C1868ss.OooO00o(OooO0Oo);
                    C1831rs.OooO00o(OooO00o3);
                    v20Var.resumeWith(OooO00o3);
                    z = true;
                }
                if (!z) {
                    AbstractC1582ku context = v20Var.getContext();
                    Object OooO0OO = q30.OooO0OO(context, v20Var.OooO);
                    v20Var.OooOO0O.resumeWith(obj);
                    C2122zs zsVar = C2122zs.OooO00o;
                    q30.OooO00o(context, OooO0OO);
                }
                do {
                } while (OooO00o2.OooOo());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        huVar.resumeWith(obj);
    }

    public static /* synthetic */ void OooO0OO(AbstractC1476hu huVar, Object obj, AbstractC2015wv wvVar, int i, Object obj2) {
        if ((i & 2) != 0) {
            wvVar = null;
        }
        OooO0O0(huVar, obj, wvVar);
    }
}
