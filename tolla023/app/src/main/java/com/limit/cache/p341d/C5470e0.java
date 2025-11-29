package com.limit.cache.p341d;

import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.d.e0 */
/* loaded from: classes.dex */
public final class C5470e0 {

    /* renamed from: a */
    private final float f23166a;

    public C5470e0(float f) {
        this.f23166a = f;
    }

    /* renamed from: a */
    public final float m8346a() {
        return this.f23166a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5470e0) && C7603l.m1984a(Float.valueOf(this.f23166a), Float.valueOf(((C5470e0) obj).f23166a));
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f23166a);
    }

    public String toString() {
        return "StarTopImageBlurPercentEvent(percent=" + this.f23166a + ')';
    }
}
