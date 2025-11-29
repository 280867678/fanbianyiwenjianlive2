package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: JsonArray.java */
/* loaded from: classes.dex */
public final class h extends k implements Iterable<k> {
    private final List<k> o0;

    public h() {
        this.o0 = new ArrayList();
    }

    public boolean b(k kVar) {
        return this.o0.contains(kVar);
    }

    public boolean c(k kVar) {
        return this.o0.remove(kVar);
    }

    @Override // com.google.gson.k
    public boolean d() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).d();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof h) && ((h) obj).o0.equals(this.o0));
    }

    @Override // com.google.gson.k
    public byte f() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).f();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public char g() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).g();
        }
        throw new IllegalStateException();
    }

    public k get(int i) {
        return this.o0.get(i);
    }

    @Override // com.google.gson.k
    public double h() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).h();
        }
        throw new IllegalStateException();
    }

    public int hashCode() {
        return this.o0.hashCode();
    }

    @Override // com.google.gson.k
    public float i() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).i();
        }
        throw new IllegalStateException();
    }

    @Override // java.lang.Iterable
    public Iterator<k> iterator() {
        return this.o0.iterator();
    }

    @Override // com.google.gson.k
    public int j() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).j();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public long o() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).o();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public Number p() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).p();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public short q() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).q();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public String r() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).r();
        }
        throw new IllegalStateException();
    }

    public k remove(int i) {
        return this.o0.remove(i);
    }

    public int size() {
        return this.o0.size();
    }

    @Override // com.google.gson.k
    public h a() {
        if (this.o0.isEmpty()) {
            return new h();
        }
        h hVar = new h(this.o0.size());
        for (k kVar : this.o0) {
            hVar.a(kVar.a());
        }
        return hVar;
    }

    @Override // com.google.gson.k
    public BigDecimal b() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public BigInteger c() {
        if (this.o0.size() == 1) {
            return this.o0.get(0).c();
        }
        throw new IllegalStateException();
    }

    public h(int i) {
        this.o0 = new ArrayList(i);
    }

    public void a(Boolean bool) {
        this.o0.add(bool == null ? l.f7293a : new o(bool));
    }

    public void a(Character ch) {
        this.o0.add(ch == null ? l.f7293a : new o(ch));
    }

    public void a(Number number) {
        this.o0.add(number == null ? l.f7293a : new o(number));
    }

    public void a(String str) {
        this.o0.add(str == null ? l.f7293a : new o(str));
    }

    public void a(k kVar) {
        if (kVar == null) {
            kVar = l.f7293a;
        }
        this.o0.add(kVar);
    }

    public void a(h hVar) {
        this.o0.addAll(hVar.o0);
    }

    public k a(int i, k kVar) {
        return this.o0.set(i, kVar);
    }
}
