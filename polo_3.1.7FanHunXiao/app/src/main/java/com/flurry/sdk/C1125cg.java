package com.flurry.sdk;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.cg */
/* loaded from: classes.dex */
public final class C1125cg {

    /* renamed from: e */
    public String f2567e;

    /* renamed from: c */
    public static final Map<String, C1125cg> f2565c = new HashMap();

    /* renamed from: d */
    public static final Map<String, C1125cg> f2566d = new HashMap();

    /* renamed from: a */
    public static final C1125cg f2563a = new C1125cg("APP");

    /* renamed from: b */
    public static final C1125cg f2564b = new C1125cg("KILLSWITCH");

    public C1125cg(String str) {
        this.f2567e = str;
        f2565c.put(str, this);
    }

    /* renamed from: a */
    public static C1125cg m19678a(String str) {
        if (f2565c.containsKey(str)) {
            return f2565c.get(str);
        }
        C1125cg cgVar = new C1125cg(str);
        f2566d.put(str, cgVar);
        return cgVar;
    }

    /* renamed from: b */
    public static Collection<C1125cg> m19677b() {
        return f2565c.values();
    }

    public final String toString() {
        return this.f2567e;
    }

    /* renamed from: a */
    public static Map<String, C1125cg> m19679a() {
        return f2566d;
    }
}
