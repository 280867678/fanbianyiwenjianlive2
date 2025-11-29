package com.limit.cache.p336d;

import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.d.a0 */
/* loaded from: classes.dex */
public final class C5369a0 {

    /* renamed from: a */
    private final String f22882a;

    /* renamed from: b */
    private final int f22883b;

    public C5369a0(String str, int i) {
        C7261l.m1863e(str, "starId");
        this.f22882a = str;
        this.f22883b = i;
    }

    /* renamed from: a */
    public final String m7539a() {
        return this.f22882a;
    }

    /* renamed from: b */
    public final int m7538b() {
        return this.f22883b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5369a0)) {
            return false;
        }
        C5369a0 c5369a0 = (C5369a0) obj;
        return C7261l.m1867a(this.f22882a, c5369a0.f22882a) && this.f22883b == c5369a0.f22883b;
    }

    public int hashCode() {
        return (this.f22882a.hashCode() * 31) + this.f22883b;
    }

    public String toString() {
        return "SubscribeChangeEvent(starId=" + this.f22882a + ", subscribed=" + this.f22883b + ')';
    }
}
