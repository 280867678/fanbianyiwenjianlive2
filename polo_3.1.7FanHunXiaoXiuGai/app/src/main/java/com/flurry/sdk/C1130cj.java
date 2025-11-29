package com.flurry.sdk;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.cj */
/* loaded from: classes.dex */
public final class C1130cj implements Comparable<C1130cj> {

    /* renamed from: a */
    public C1125cg f2578a;

    /* renamed from: b */
    public int f2579b;

    /* renamed from: c */
    public int f2580c;

    /* renamed from: d */
    public JSONObject f2581d;

    /* renamed from: e */
    public Map<String, C1107by> f2582e;

    public C1130cj(C1130cj cjVar) {
        this.f2582e = new HashMap();
        this.f2578a = cjVar.f2578a;
        this.f2579b = cjVar.f2579b;
        this.f2580c = cjVar.f2580c;
        this.f2581d = cjVar.f2581d;
        this.f2582e = new HashMap(cjVar.f2582e);
    }

    /* renamed from: a */
    public final C1107by m19668a(String str) {
        return this.f2582e.get(str);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C1130cj cjVar) {
        C1130cj cjVar2 = cjVar;
        C1125cg cgVar = this.f2578a;
        if (cgVar != cjVar2.f2578a) {
            return cgVar == C1125cg.f2563a ? -1 : 1;
        }
        return this.f2579b - cjVar2.f2579b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1130cj)) {
            return false;
        }
        C1130cj cjVar = (C1130cj) obj;
        return this.f2578a == cjVar.f2578a && this.f2579b == cjVar.f2579b;
    }

    public final int hashCode() {
        return (this.f2578a.hashCode() * 31) + this.f2579b;
    }

    public final String toString() {
        return this.f2578a + ":" + this.f2579b + ":" + this.f2580c;
    }

    /* renamed from: a */
    public final Set<Map.Entry<String, C1107by>> m19670a() {
        return this.f2582e.entrySet();
    }

    /* renamed from: a */
    public final void m19669a(C1130cj cjVar) {
        for (Map.Entry<String, C1107by> entry : cjVar.m19670a()) {
            String key = entry.getKey();
            if (!this.f2582e.containsKey(key)) {
                this.f2582e.put(key, entry.getValue());
            }
        }
    }

    public C1130cj(C1125cg cgVar) {
        this.f2582e = new HashMap();
        this.f2578a = cgVar;
    }
}
