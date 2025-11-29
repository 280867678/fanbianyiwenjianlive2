package com.google.android.exoplayer2.util;

import java.util.List;
import kotlinx.coroutines.internal.MainDispatcherFactory;

/* loaded from: classes5.dex */
public final class g30 {
    public static final boolean OooO00o = true;

    public static final h30 OooO00o(Throwable th, String str) {
        if (OooO00o) {
            return new h30(th, str);
        }
        if (th != null) {
            throw th;
        }
        OooO0OO();
        throw null;
    }

    public static /* synthetic */ h30 OooO0O0(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return OooO00o(th, str);
    }

    public static final Void OooO0OO() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final m10 OooO0Oo(MainDispatcherFactory mainDispatcherFactory, List<? extends MainDispatcherFactory> list) {
        try {
            return mainDispatcherFactory.createDispatcher(list);
        } catch (Throwable th) {
            return OooO00o(th, mainDispatcherFactory.hintOnError());
        }
    }
}
