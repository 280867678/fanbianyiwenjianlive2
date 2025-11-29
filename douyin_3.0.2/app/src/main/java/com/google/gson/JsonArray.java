package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.gson.h */
/* loaded from: classes.dex */
public final class JsonArray extends JsonElement implements Iterable<JsonElement> {

    /* renamed from: a */
    private final List<JsonElement> f23313a;

    public JsonArray() {
        this.f23313a = new ArrayList();
    }

    public JsonArray(int i) {
        this.f23313a = new ArrayList(i);
    }

    /* renamed from: a */
    public JsonArray mo13502o() {
        if (this.f23313a.isEmpty()) {
            return new JsonArray();
        }
        JsonArray hVar = new JsonArray(this.f23313a.size());
        for (JsonElement kVar : this.f23313a) {
            hVar.m13777a(kVar.mo13502o());
        }
        return hVar;
    }

    /* renamed from: a */
    public void m13776a(Boolean bool) {
        this.f23313a.add(bool == null ? JsonNull.f23558a : new JsonPrimitive(bool));
    }

    /* renamed from: a */
    public void m13775a(Character ch) {
        this.f23313a.add(ch == null ? JsonNull.f23558a : new JsonPrimitive(ch));
    }

    /* renamed from: a */
    public void m13774a(Number number) {
        this.f23313a.add(number == null ? JsonNull.f23558a : new JsonPrimitive(number));
    }

    /* renamed from: a */
    public void m13773a(String str) {
        this.f23313a.add(str == null ? JsonNull.f23558a : new JsonPrimitive(str));
    }

    /* renamed from: a */
    public void m13777a(JsonElement kVar) {
        if (kVar == null) {
            kVar = JsonNull.f23558a;
        }
        this.f23313a.add(kVar);
    }

    /* renamed from: a */
    public void m13778a(JsonArray hVar) {
        this.f23313a.addAll(hVar.f23313a);
    }

    /* renamed from: a */
    public JsonElement m13779a(int i, JsonElement kVar) {
        return this.f23313a.set(i, kVar);
    }

    /* renamed from: b */
    public boolean m13770b(JsonElement kVar) {
        return this.f23313a.remove(kVar);
    }

    /* renamed from: a */
    public JsonElement m13780a(int i) {
        return this.f23313a.remove(i);
    }

    /* renamed from: c */
    public boolean m13769c(JsonElement kVar) {
        return this.f23313a.contains(kVar);
    }

    /* renamed from: b */
    public int m13772b() {
        return this.f23313a.size();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.f23313a.iterator();
    }

    /* renamed from: b */
    public JsonElement m13771b(int i) {
        return this.f23313a.get(i);
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: c */
    public Number mo13514c() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13514c();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: d */
    public String mo13513d() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13513d();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: e */
    public double mo13512e() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13512e();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: f */
    public BigDecimal mo13511f() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13511f();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: g */
    public BigInteger mo13510g() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13510g();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: h */
    public float mo13509h() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13509h();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: i */
    public long mo13508i() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13508i();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: j */
    public int mo13507j() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13507j();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: k */
    public byte mo13506k() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13506k();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: l */
    public char mo13505l() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13505l();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: m */
    public short mo13504m() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13504m();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: n */
    public boolean mo13503n() {
        if (this.f23313a.size() == 1) {
            return this.f23313a.get(0).mo13503n();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonArray) && ((JsonArray) obj).f23313a.equals(this.f23313a));
    }

    public int hashCode() {
        return this.f23313a.hashCode();
    }
}
