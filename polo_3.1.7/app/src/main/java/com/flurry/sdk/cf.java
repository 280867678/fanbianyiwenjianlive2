package com.flurry.sdk;

import com.flurry.android.FlurryConfigListener;
import java.util.Map;

/* loaded from: classes.dex */
public final class cf {

    /* renamed from: b  reason: collision with root package name */
    public static cf f1782b;

    /* renamed from: a  reason: collision with root package name */
    public bz f1783a = bz.a();

    public static synchronized cf a() {
        cf cfVar;
        synchronized (cf.class) {
            if (f1782b == null) {
                if (a.i()) {
                    f1782b = new cf();
                } else {
                    throw new IllegalStateException("Flurry SDK must be initialized before starting config");
                }
            }
            cfVar = f1782b;
        }
        return cfVar;
    }

    public final Map<String, String> b(cg cgVar) {
        return this.f1783a.c().a(cgVar);
    }

    public final boolean a(cg cgVar) {
        return this.f1783a.a(cgVar);
    }

    public final void a(FlurryConfigListener flurryConfigListener, cg cgVar) {
        this.f1783a.a(flurryConfigListener, cgVar, null);
    }

    public final String a(String str, String str2, cg cgVar) {
        return this.f1783a.c().a(str, str2, cgVar);
    }
}
