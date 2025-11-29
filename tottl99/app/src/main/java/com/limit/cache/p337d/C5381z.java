package com.limit.cache.p337d;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.d.z */
/* loaded from: classes.dex */
public final class C5381z {

    /* renamed from: a */
    private final float f20775a;

    public C5381z(float f) {
        this.f20775a = f;
    }

    /* renamed from: a */
    public final float mo20874a() {
        return this.f20775a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5381z) && C7234l.m30613a(Float.valueOf(this.f20775a), Float.valueOf(((C5381z) obj).f20775a));
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f20775a);
    }

    public String toString() {
        return "StarTopImageBlurPercentEvent(percent=" + this.f20775a + ')';
    }
}
