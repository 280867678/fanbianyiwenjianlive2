package com.limit.cache.p341d;

import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.d.f0 */
/* loaded from: classes.dex */
public final class C5472f0 {

    /* renamed from: a */
    private final String f23168a;

    /* renamed from: b */
    private final int f23169b;

    public C5472f0(String str, int i) {
        C7603l.m1980e(str, "starId");
        this.f23168a = str;
        this.f23169b = i;
    }

    /* renamed from: a */
    public final String m8345a() {
        return this.f23168a;
    }

    /* renamed from: b */
    public final int m8344b() {
        return this.f23169b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5472f0)) {
            return false;
        }
        C5472f0 c5472f0 = (C5472f0) obj;
        return C7603l.m1984a(this.f23168a, c5472f0.f23168a) && this.f23169b == c5472f0.f23169b;
    }

    public int hashCode() {
        return (this.f23168a.hashCode() * 31) + this.f23169b;
    }

    public String toString() {
        return "SubscribeChangeEvent(starId=" + this.f23168a + ", subscribed=" + this.f23169b + ')';
    }
}
