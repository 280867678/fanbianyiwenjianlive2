package com.limit.cache.p336d;

import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.d.z */
/* loaded from: classes.dex */
public final class C5406z {

    /* renamed from: a */
    private final float f22928a;

    public C5406z(float f) {
        this.f22928a = f;
    }

    /* renamed from: a */
    public final float m7375a() {
        return this.f22928a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5406z) && C7261l.m1867a(Float.valueOf(this.f22928a), Float.valueOf(((C5406z) obj).f22928a));
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f22928a);
    }

    public String toString() {
        return "StarTopImageBlurPercentEvent(percent=" + this.f22928a + ')';
    }
}
