package com.p440wj.rebound;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.wj.rebound.l */
/* loaded from: classes5.dex */
public class C16644l {

    /* renamed from: a */
    private static final C16644l f52337a = new C16644l(true);

    /* renamed from: b */
    private final Map<C16643k, String> f52338b = new HashMap();

    /* renamed from: a */
    public static C16644l m22075a() {
        return f52337a;
    }

    C16644l(boolean z) {
        if (z) {
            m22073a(C16643k.f52334c, "default config");
        }
    }

    /* renamed from: a */
    public boolean m22073a(C16643k kVar, String str) {
        if (kVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        } else if (str == null) {
            throw new IllegalArgumentException("configName is required");
        } else if (this.f52338b.containsKey(kVar)) {
            return false;
        } else {
            this.f52338b.put(kVar, str);
            return true;
        }
    }

    /* renamed from: a */
    public boolean m22074a(C16643k kVar) {
        if (kVar != null) {
            return this.f52338b.remove(kVar) != null;
        }
        throw new IllegalArgumentException("springConfig is required");
    }

    /* renamed from: b */
    public Map<C16643k, String> m22072b() {
        return Collections.unmodifiableMap(this.f52338b);
    }

    /* renamed from: c */
    public void m22071c() {
        this.f52338b.clear();
    }
}
