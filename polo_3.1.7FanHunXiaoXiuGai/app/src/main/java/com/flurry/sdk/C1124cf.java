package com.flurry.sdk;

import com.flurry.android.FlurryConfigListener;
import java.util.Map;

/* renamed from: com.flurry.sdk.cf */
/* loaded from: classes.dex */
public final class C1124cf {

    /* renamed from: b */
    public static C1124cf f2561b;

    /* renamed from: a */
    public C1109bz f2562a = C1109bz.m19724a();

    /* renamed from: a */
    public static synchronized C1124cf m19684a() {
        C1124cf cfVar;
        synchronized (C1124cf.class) {
            if (f2561b == null) {
                if (C0941a.m19897i()) {
                    f2561b = new C1124cf();
                } else {
                    throw new IllegalStateException("Flurry SDK must be initialized before starting config");
                }
            }
            cfVar = f2561b;
        }
        return cfVar;
    }

    /* renamed from: b */
    public final Map<String, String> m19680b(C1125cg cgVar) {
        return this.f2562a.m19713c().m19743a(cgVar);
    }

    /* renamed from: a */
    public final boolean m19682a(C1125cg cgVar) {
        return this.f2562a.m19718a(cgVar);
    }

    /* renamed from: a */
    public final void m19683a(FlurryConfigListener flurryConfigListener, C1125cg cgVar) {
        this.f2562a.m19722a(flurryConfigListener, cgVar, null);
    }

    /* renamed from: a */
    public final String m19681a(String str, String str2, C1125cg cgVar) {
        return this.f2562a.m19713c().m19738a(str, str2, cgVar);
    }
}
