package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes5.dex */
public interface c10 extends AbstractC1582ku.OooO0O0 {
    public static final OooO0O0 OooO0OO = OooO0O0.OooO00o;

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public static /* synthetic */ void OooO00o(c10 c10Var, CancellationException cancellationException, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    cancellationException = null;
                }
                c10Var.OooOOO0(cancellationException);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }

        public static <R> R OooO0O0(c10 c10Var, R r, AbstractC1227aw<? super R, ? super AbstractC1582ku.OooO0O0, ? extends R> awVar) {
            return (R) AbstractC1582ku.OooO0O0.OooO00o.OooO00o(c10Var, r, awVar);
        }

        public static <E extends AbstractC1582ku.OooO0O0> E OooO0OO(c10 c10Var, AbstractC1582ku.OooO0OO<E> oooO0OO) {
            return (E) AbstractC1582ku.OooO0O0.OooO00o.OooO0O0(c10Var, oooO0OO);
        }

        public static /* synthetic */ m00 OooO0Oo(c10 c10Var, boolean z, boolean z2, AbstractC2015wv wvVar, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                if ((i & 2) != 0) {
                    z2 = true;
                }
                return c10Var.OooO0OO(z, z2, wvVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }

        public static AbstractC1582ku OooO0o(c10 c10Var, AbstractC1582ku kuVar) {
            return AbstractC1582ku.OooO0O0.OooO00o.OooO0Oo(c10Var, kuVar);
        }

        public static AbstractC1582ku OooO0o0(c10 c10Var, AbstractC1582ku.OooO0OO<?> oooO0OO) {
            return AbstractC1582ku.OooO0O0.OooO00o.OooO0OO(c10Var, oooO0OO);
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1582ku.OooO0OO<c10> {
        public static final /* synthetic */ OooO0O0 OooO00o = new OooO0O0();

        static {
            CoroutineExceptionHandler.OooO00o oooO00o = CoroutineExceptionHandler.OooO0O0;
        }
    }

    m00 OooO0OO(boolean z, boolean z2, AbstractC2015wv<? super Throwable, C2122zs> wvVar);

    CancellationException OooO0Oo();

    void OooOOO0(CancellationException cancellationException);

    AbstractC1412fz OooOOOO(AbstractC1481hz hzVar);

    boolean isActive();

    boolean start();
}
