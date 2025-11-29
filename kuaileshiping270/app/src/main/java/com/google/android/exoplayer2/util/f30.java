package com.google.android.exoplayer2.util;

import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.internal.MainDispatcherFactory;

/* loaded from: classes5.dex */
public final class f30 {
    public static final boolean OooO00o = n30.OooO0o0("kotlinx.coroutines.fast.service.loader", true);
    public static final m10 OooO0O0 = new f30().OooO00o();

    public final m10 OooO00o() {
        List<MainDispatcherFactory> list;
        Object obj;
        m10 OooO0Oo;
        try {
            if (OooO00o) {
                list = y20.OooO00o.OooO0OO();
            } else {
                list = C1266by.OooO(C2127zx.OooO0OO(ServiceLoader.OooO0O0()));
            }
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                obj = null;
            } else {
                obj = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((MainDispatcherFactory) obj).getLoadPriority();
                    do {
                        Object next = it.next();
                        int loadPriority2 = ((MainDispatcherFactory) next).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            obj = next;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) obj;
            return (mainDispatcherFactory == null || (OooO0Oo = g30.OooO0Oo(mainDispatcherFactory, list)) == null) ? g30.OooO0O0(null, null, 3, null) : OooO0Oo;
        } catch (Throwable th) {
            return g30.OooO0O0(th, null, 2, null);
        }
    }
}
