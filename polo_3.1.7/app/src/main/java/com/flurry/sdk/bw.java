package com.flurry.sdk;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class bw {

    /* renamed from: a  reason: collision with root package name */
    public final ce f1716a;

    /* renamed from: b  reason: collision with root package name */
    public ck f1717b;

    public bw(ce ceVar, ck ckVar) {
        this.f1716a = ceVar;
        this.f1717b = ckVar;
    }

    public final String a(String str, String str2, cg cgVar) {
        by a2 = this.f1717b.a(str, cgVar);
        if (a2 == null) {
            a2 = this.f1716a.a(str);
        }
        return a2 != null ? a2.a() : str2;
    }

    public final int a(String str, int i2, cg cgVar) {
        by a2 = this.f1717b.a(str, cgVar);
        if (a2 == null) {
            a2 = this.f1716a.a(str);
        }
        if (a2 != null) {
            try {
                return Integer.decode(a2.a()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return i2;
    }

    public final float a(String str, float f2, cg cgVar) {
        by a2 = this.f1717b.a(str, cgVar);
        if (a2 == null) {
            a2 = this.f1716a.a(str);
        }
        if (a2 != null) {
            try {
                return Float.parseFloat(a2.a());
            } catch (NumberFormatException unused) {
            }
        }
        return f2;
    }

    public final long a(String str, long j, cg cgVar) {
        by a2 = this.f1717b.a(str, cgVar);
        if (a2 == null) {
            a2 = this.f1716a.a(str);
        }
        if (a2 != null) {
            try {
                return Long.decode(a2.a()).longValue();
            } catch (NumberFormatException unused) {
            }
        }
        return j;
    }

    public final double a(String str, double d2, cg cgVar) {
        by a2 = this.f1717b.a(str, cgVar);
        if (a2 == null) {
            a2 = this.f1716a.a(str);
        }
        if (a2 != null) {
            try {
                return Double.parseDouble(a2.a());
            } catch (NumberFormatException unused) {
            }
        }
        return d2;
    }

    public final Map<String, String> a(cg cgVar) {
        ck ckVar = this.f1717b;
        HashMap hashMap = new HashMap();
        if (cgVar == null) {
            for (Map<String, by> map : ckVar.f1805b.values()) {
                for (Map.Entry<String, by> entry : map.entrySet()) {
                    hashMap.put(entry.getKey(), entry.getValue().a());
                }
            }
        } else {
            Map<String, by> map2 = ckVar.f1805b.get(cgVar);
            if (map2 != null) {
                for (Map.Entry<String, by> entry2 : map2.entrySet()) {
                    hashMap.put(entry2.getKey(), entry2.getValue().a());
                }
            }
        }
        return hashMap;
    }
}
