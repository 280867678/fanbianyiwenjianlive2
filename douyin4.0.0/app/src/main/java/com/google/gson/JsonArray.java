package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.gson.h */
/* loaded from: classes2.dex */
public final class JsonArray extends JsonElement implements Iterable<JsonElement> {

    /* renamed from: a */
    private final List<JsonElement> f25339a;

    public JsonArray() {
        this.f25339a = new ArrayList();
    }

    public JsonArray(int i) {
        this.f25339a = new ArrayList(i);
    }

    /* renamed from: a */
    public JsonArray mo16087o() {
        if (this.f25339a.isEmpty()) {
            return new JsonArray();
        }
        JsonArray hVar = new JsonArray(this.f25339a.size());
        for (JsonElement kVar : this.f25339a) {
            hVar.m16362a(kVar.mo16087o());
        }
        return hVar;
    }

    /* renamed from: a */
    public void m16361a(Boolean bool) {
        this.f25339a.add(bool == null ? JsonNull.f25584a : new JsonPrimitive(bool));
    }

    /* renamed from: a */
    public void m16360a(Character ch) {
        this.f25339a.add(ch == null ? JsonNull.f25584a : new JsonPrimitive(ch));
    }

    /* renamed from: a */
    public void m16359a(Number number) {
        this.f25339a.add(number == null ? JsonNull.f25584a : new JsonPrimitive(number));
    }

    /* renamed from: a */
    public void m16358a(String str) {
        this.f25339a.add(str == null ? JsonNull.f25584a : new JsonPrimitive(str));
    }

    /* renamed from: a */
    public void m16362a(JsonElement kVar) {
        if (kVar == null) {
            kVar = JsonNull.f25584a;
        }
        this.f25339a.add(kVar);
    }

    /* renamed from: a */
    public void m16363a(JsonArray hVar) {
        this.f25339a.addAll(hVar.f25339a);
    }

    /* renamed from: a */
    public JsonElement m16364a(int i, JsonElement kVar) {
        return this.f25339a.set(i, kVar);
    }

    /* renamed from: b */
    public boolean m16355b(JsonElement kVar) {
        return this.f25339a.remove(kVar);
    }

    /* renamed from: a */
    public JsonElement m16365a(int i) {
        return this.f25339a.remove(i);
    }

    /* renamed from: c */
    public boolean m16354c(JsonElement kVar) {
        return this.f25339a.contains(kVar);
    }

    /* renamed from: b */
    public int m16357b() {
        return this.f25339a.size();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.f25339a.iterator();
    }

    /* renamed from: b */
    public JsonElement m16356b(int i) {
        return this.f25339a.get(i);
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: c */
    public Number mo16099c() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16099c();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: d */
    public String mo16098d() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16098d();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: e */
    public double mo16097e() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16097e();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: f */
    public BigDecimal mo16096f() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16096f();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: g */
    public BigInteger mo16095g() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16095g();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: h */
    public float mo16094h() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16094h();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: i */
    public long mo16093i() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16093i();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: j */
    public int mo16092j() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16092j();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: k */
    public byte mo16091k() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16091k();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: l */
    public char mo16090l() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16090l();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: m */
    public short mo16089m() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16089m();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: n */
    public boolean mo16088n() {
        if (this.f25339a.size() == 1) {
            return this.f25339a.get(0).mo16088n();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonArray) && ((JsonArray) obj).f25339a.equals(this.f25339a));
    }

    public int hashCode() {
        return this.f25339a.hashCode();
    }
}
