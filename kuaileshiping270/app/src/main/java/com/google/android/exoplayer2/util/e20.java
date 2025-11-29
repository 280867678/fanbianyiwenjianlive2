package com.google.android.exoplayer2.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.util.C1831rs;

/* loaded from: classes5.dex */
public final class e20 {
    static {
        Object obj;
        d20 d20Var = null;
        try {
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            obj = new c20(OooO00o(Looper.getMainLooper(), true), null, 2, null);
            C1831rs.OooO00o(obj);
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            obj = C1868ss.OooO00o(th);
            C1831rs.OooO00o(obj);
        }
        if (!C1831rs.OooO0OO(obj)) {
            d20Var = obj;
        }
    }

    @VisibleForTesting
    public static final Handler OooO00o(Looper looper, boolean z) {
        int i;
        if (!z || (i = Build.VERSION.SDK_INT) < 16) {
            return new Handler(looper);
        }
        if (i >= 28) {
            Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            if (invoke != null) {
                return (Handler) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
