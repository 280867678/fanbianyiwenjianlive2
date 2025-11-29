package com.flurry.sdk;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.bw */
/* loaded from: classes.dex */
public final class C1102bw {

    /* renamed from: a */
    public final C1123ce f2488a;

    /* renamed from: b */
    public C1131ck f2489b;

    public C1102bw(C1123ce ceVar, C1131ck ckVar) {
        this.f2488a = ceVar;
        this.f2489b = ckVar;
    }

    /* renamed from: a */
    public final String m19738a(String str, String str2, C1125cg cgVar) {
        C1107by a = this.f2489b.m19665a(str, cgVar);
        if (a == null) {
            a = this.f2488a.m19685a(str);
        }
        return a != null ? a.m19727a() : str2;
    }

    /* renamed from: a */
    public final int m19740a(String str, int i, C1125cg cgVar) {
        C1107by a = this.f2489b.m19665a(str, cgVar);
        if (a == null) {
            a = this.f2488a.m19685a(str);
        }
        if (a != null) {
            try {
                return Integer.decode(a.m19727a()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    /* renamed from: a */
    public final float m19741a(String str, float f, C1125cg cgVar) {
        C1107by a = this.f2489b.m19665a(str, cgVar);
        if (a == null) {
            a = this.f2488a.m19685a(str);
        }
        if (a != null) {
            try {
                return Float.parseFloat(a.m19727a());
            } catch (NumberFormatException unused) {
            }
        }
        return f;
    }

    /* renamed from: a */
    public final long m19739a(String str, long j, C1125cg cgVar) {
        C1107by a = this.f2489b.m19665a(str, cgVar);
        if (a == null) {
            a = this.f2488a.m19685a(str);
        }
        if (a != null) {
            try {
                return Long.decode(a.m19727a()).longValue();
            } catch (NumberFormatException unused) {
            }
        }
        return j;
    }

    /* renamed from: a */
    public final double m19742a(String str, double d, C1125cg cgVar) {
        C1107by a = this.f2489b.m19665a(str, cgVar);
        if (a == null) {
            a = this.f2488a.m19685a(str);
        }
        if (a != null) {
            try {
                return Double.parseDouble(a.m19727a());
            } catch (NumberFormatException unused) {
            }
        }
        return d;
    }

    /* renamed from: a */
    public final Map<String, String> m19743a(C1125cg cgVar) {
        C1131ck ckVar = this.f2489b;
        HashMap hashMap = new HashMap();
        if (cgVar == null) {
            for (Map<String, C1107by> map : ckVar.f2584b.values()) {
                for (Map.Entry<String, C1107by> entry : map.entrySet()) {
                    hashMap.put(entry.getKey(), entry.getValue().m19727a());
                }
            }
        } else {
            Map<String, C1107by> map2 = ckVar.f2584b.get(cgVar);
            if (map2 != null) {
                for (Map.Entry<String, C1107by> entry2 : map2.entrySet()) {
                    hashMap.put(entry2.getKey(), entry2.getValue().m19727a());
                }
            }
        }
        return hashMap;
    }
}
