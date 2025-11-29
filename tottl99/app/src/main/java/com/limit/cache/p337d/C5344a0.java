package com.limit.cache.p337d;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.d.a0 */
/* loaded from: classes.dex */
public final class C5344a0 {

    /* renamed from: a */
    private final String f20729a;

    /* renamed from: b */
    private final int f20730b;

    public C5344a0(String str, int i) {
        C7234l.m30617e(str, "starId");
        this.f20729a = str;
        this.f20730b = i;
    }

    /* renamed from: a */
    public final String mo20821a() {
        return this.f20729a;
    }

    /* renamed from: b */
    public final int mo20822b() {
        return this.f20730b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5344a0)) {
            return false;
        }
        C5344a0 c5344a0 = (C5344a0) obj;
        return C7234l.m30613a(this.f20729a, c5344a0.f20729a) && this.f20730b == c5344a0.f20730b;
    }

    public int hashCode() {
        return (this.f20729a.hashCode() * 31) + this.f20730b;
    }

    public String toString() {
        return "SubscribeChangeEvent(starId=" + this.f20729a + ", subscribed=" + this.f20730b + ')';
    }
}
