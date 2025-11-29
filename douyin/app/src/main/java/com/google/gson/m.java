package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* compiled from: JsonObject.java */
/* loaded from: classes.dex */
public final class m extends k {

    /* renamed from: a  reason: collision with root package name */
    private final LinkedTreeMap<String, k> f7294a = new LinkedTreeMap<>();

    public m b(String str) {
        return (m) this.f7294a.get(str);
    }

    public o c(String str) {
        return (o) this.f7294a.get(str);
    }

    public boolean d(String str) {
        return this.f7294a.containsKey(str);
    }

    public k e(String str) {
        return this.f7294a.remove(str);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof m) && ((m) obj).f7294a.equals(this.f7294a));
    }

    public k get(String str) {
        return this.f7294a.get(str);
    }

    public int hashCode() {
        return this.f7294a.hashCode();
    }

    public int size() {
        return this.f7294a.size();
    }

    public Set<Map.Entry<String, k>> w() {
        return this.f7294a.entrySet();
    }

    public Set<String> x() {
        return this.f7294a.keySet();
    }

    @Override // com.google.gson.k
    public m a() {
        m mVar = new m();
        for (Map.Entry<String, k> entry : this.f7294a.entrySet()) {
            mVar.a(entry.getKey(), entry.getValue().a());
        }
        return mVar;
    }

    public void a(String str, k kVar) {
        if (kVar == null) {
            kVar = l.f7293a;
        }
        this.f7294a.put(str, kVar);
    }

    public void a(String str, String str2) {
        a(str, a((Object) str2));
    }

    public void a(String str, Number number) {
        a(str, a(number));
    }

    public void a(String str, Boolean bool) {
        a(str, a(bool));
    }

    public void a(String str, Character ch) {
        a(str, a(ch));
    }

    private k a(Object obj) {
        return obj == null ? l.f7293a : new o(obj);
    }

    public h a(String str) {
        return (h) this.f7294a.get(str);
    }
}
