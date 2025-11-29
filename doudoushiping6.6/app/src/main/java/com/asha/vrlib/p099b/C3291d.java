package com.asha.vrlib.p099b;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: com.asha.vrlib.b.d */
/* loaded from: classes2.dex */
public class C3291d {

    /* renamed from: a */
    private TimeInterpolator f9847a = new DecelerateInterpolator();

    /* renamed from: b */
    private long f9848b = 400;

    /* renamed from: c */
    private float f9849c = 1.0f;

    /* renamed from: a */
    public C3291d m61027a(TimeInterpolator timeInterpolator) {
        this.f9847a = timeInterpolator;
        return this;
    }

    /* renamed from: a */
    public C3291d m61028a(long j) {
        this.f9848b = j;
        return this;
    }

    /* renamed from: a */
    public C3291d m61029a(float f) {
        this.f9849c = f;
        return this;
    }

    /* renamed from: a */
    public TimeInterpolator m61030a() {
        return this.f9847a;
    }

    /* renamed from: b */
    public long m61026b() {
        return this.f9848b;
    }

    /* renamed from: c */
    public float m61025c() {
        return this.f9849c;
    }
}
