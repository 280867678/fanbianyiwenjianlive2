package com.airbnb.lottie.p054e;

import android.graphics.PointF;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0243q;
import android.view.animation.Interpolator;
import com.airbnb.lottie.C2535f;

/* renamed from: com.airbnb.lottie.e.a */
/* loaded from: classes2.dex */
public class C2523a<T> {
    @AbstractC0209ag

    /* renamed from: a */
    public final T f4805a;
    @AbstractC0209ag

    /* renamed from: b */
    public final T f4806b;
    @AbstractC0209ag

    /* renamed from: c */
    public final Interpolator f4807c;

    /* renamed from: d */
    public final float f4808d;
    @AbstractC0209ag

    /* renamed from: e */
    public Float f4809e;

    /* renamed from: f */
    public PointF f4810f;

    /* renamed from: g */
    public PointF f4811g;
    @AbstractC0209ag

    /* renamed from: h */
    private final C2535f f4812h;

    /* renamed from: i */
    private float f4813i;

    /* renamed from: j */
    private float f4814j;

    public C2523a(C2535f fVar, @AbstractC0209ag T t, @AbstractC0209ag T t2, @AbstractC0209ag Interpolator interpolator, float f, @AbstractC0209ag Float f2) {
        this.f4813i = Float.MIN_VALUE;
        this.f4814j = Float.MIN_VALUE;
        this.f4810f = null;
        this.f4811g = null;
        this.f4812h = fVar;
        this.f4805a = t;
        this.f4806b = t2;
        this.f4807c = interpolator;
        this.f4808d = f;
        this.f4809e = f2;
    }

    public C2523a(T t) {
        this.f4813i = Float.MIN_VALUE;
        this.f4814j = Float.MIN_VALUE;
        this.f4810f = null;
        this.f4811g = null;
        this.f4812h = null;
        this.f4805a = t;
        this.f4806b = t;
        this.f4807c = null;
        this.f4808d = Float.MIN_VALUE;
        this.f4809e = Float.valueOf(Float.MAX_VALUE);
    }

    /* renamed from: b */
    public float m67520b() {
        C2535f fVar = this.f4812h;
        if (fVar == null) {
            return 0.0f;
        }
        if (this.f4813i == Float.MIN_VALUE) {
            this.f4813i = (this.f4808d - fVar.m67484e()) / this.f4812h.m67476m();
        }
        return this.f4813i;
    }

    /* renamed from: c */
    public float m67519c() {
        if (this.f4812h == null) {
            return 1.0f;
        }
        if (this.f4814j == Float.MIN_VALUE) {
            if (this.f4809e == null) {
                this.f4814j = 1.0f;
            } else {
                this.f4814j = m67520b() + ((this.f4809e.floatValue() - this.f4808d) / this.f4812h.m67476m());
            }
        }
        return this.f4814j;
    }

    /* renamed from: d */
    public boolean m67518d() {
        return this.f4807c == null;
    }

    /* renamed from: a */
    public boolean m67521a(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return f >= m67520b() && f < m67519c();
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f4805a + ", endValue=" + this.f4806b + ", startFrame=" + this.f4808d + ", endFrame=" + this.f4809e + ", interpolator=" + this.f4807c + '}';
    }
}
