package com.flurry.sdk;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class cj implements Comparable<cj> {

    /* renamed from: a  reason: collision with root package name */
    public cg f1799a;

    /* renamed from: b  reason: collision with root package name */
    public int f1800b;

    /* renamed from: c  reason: collision with root package name */
    public int f1801c;

    /* renamed from: d  reason: collision with root package name */
    public JSONObject f1802d;

    /* renamed from: e  reason: collision with root package name */
    public Map<String, by> f1803e;

    public cj(cj cjVar) {
        this.f1803e = new HashMap();
        this.f1799a = cjVar.f1799a;
        this.f1800b = cjVar.f1800b;
        this.f1801c = cjVar.f1801c;
        this.f1802d = cjVar.f1802d;
        this.f1803e = new HashMap(cjVar.f1803e);
    }

    public final by a(String str) {
        return this.f1803e.get(str);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(cj cjVar) {
        cj cjVar2 = cjVar;
        cg cgVar = this.f1799a;
        if (cgVar != cjVar2.f1799a) {
            return cgVar == cg.f1784a ? -1 : 1;
        }
        return this.f1800b - cjVar2.f1800b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cj)) {
            return false;
        }
        cj cjVar = (cj) obj;
        return this.f1799a == cjVar.f1799a && this.f1800b == cjVar.f1800b;
    }

    public final int hashCode() {
        return (this.f1799a.hashCode() * 31) + this.f1800b;
    }

    public final String toString() {
        return this.f1799a + ":" + this.f1800b + ":" + this.f1801c;
    }

    public final Set<Map.Entry<String, by>> a() {
        return this.f1803e.entrySet();
    }

    public final void a(cj cjVar) {
        for (Map.Entry<String, by> entry : cjVar.a()) {
            String key = entry.getKey();
            if (!this.f1803e.containsKey(key)) {
                this.f1803e.put(key, entry.getValue());
            }
        }
    }

    public cj(cg cgVar) {
        this.f1803e = new HashMap();
        this.f1799a = cgVar;
    }
}
