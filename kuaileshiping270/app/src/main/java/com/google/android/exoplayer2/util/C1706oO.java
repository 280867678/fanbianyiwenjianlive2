package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.util.oO */
/* loaded from: classes3.dex */
public class C1706oO<T> {
    public float OooO;
    @Nullable
    public final o000O0O0 OooO00o;
    @Nullable
    public final T OooO0O0;
    @Nullable
    public T OooO0OO;
    @Nullable
    public final Interpolator OooO0Oo;
    @Nullable
    public final Interpolator OooO0o;
    @Nullable
    public final Interpolator OooO0o0;
    public final float OooO0oO;
    @Nullable
    public Float OooO0oo;
    public float OooOO0;
    public int OooOO0O;
    public int OooOO0o;
    public float OooOOO;
    public float OooOOO0;
    public PointF OooOOOO;
    public PointF OooOOOo;

    public C1706oO(o000O0O0 o000o0o0, @Nullable T t, @Nullable T t2, @Nullable Interpolator interpolator, float f, @Nullable Float f2) {
        this.OooO = -3987645.8f;
        this.OooOO0 = -3987645.8f;
        this.OooOO0O = 784923401;
        this.OooOO0o = 784923401;
        this.OooOOO0 = Float.MIN_VALUE;
        this.OooOOO = Float.MIN_VALUE;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooO00o = o000o0o0;
        this.OooO0O0 = t;
        this.OooO0OO = t2;
        this.OooO0Oo = interpolator;
        this.OooO0o0 = null;
        this.OooO0o = null;
        this.OooO0oO = f;
        this.OooO0oo = f2;
    }

    public boolean OooO00o(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        return f >= OooO0o0() && f < OooO0O0();
    }

    public float OooO0O0() {
        if (this.OooO00o == null) {
            return 1.0f;
        }
        if (this.OooOOO == Float.MIN_VALUE) {
            if (this.OooO0oo == null) {
                this.OooOOO = 1.0f;
            } else {
                this.OooOOO = OooO0o0() + ((this.OooO0oo.floatValue() - this.OooO0oO) / this.OooO00o.OooO0o0());
            }
        }
        return this.OooOOO;
    }

    public float OooO0OO() {
        if (this.OooOO0 == -3987645.8f) {
            this.OooOO0 = ((Float) this.OooO0OO).floatValue();
        }
        return this.OooOO0;
    }

    public int OooO0Oo() {
        if (this.OooOO0o == 784923401) {
            this.OooOO0o = ((Integer) this.OooO0OO).intValue();
        }
        return this.OooOO0o;
    }

    public float OooO0o() {
        if (this.OooO == -3987645.8f) {
            this.OooO = ((Float) this.OooO0O0).floatValue();
        }
        return this.OooO;
    }

    public float OooO0o0() {
        o000O0O0 o000o0o0 = this.OooO00o;
        if (o000o0o0 == null) {
            return 0.0f;
        }
        if (this.OooOOO0 == Float.MIN_VALUE) {
            this.OooOOO0 = (this.OooO0oO - o000o0o0.OooOOOo()) / this.OooO00o.OooO0o0();
        }
        return this.OooOOO0;
    }

    public int OooO0oO() {
        if (this.OooOO0O == 784923401) {
            this.OooOO0O = ((Integer) this.OooO0O0).intValue();
        }
        return this.OooOO0O;
    }

    public boolean OooO0oo() {
        return this.OooO0Oo == null && this.OooO0o0 == null && this.OooO0o == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.OooO0O0 + ", endValue=" + this.OooO0OO + ", startFrame=" + this.OooO0oO + ", endFrame=" + this.OooO0oo + ", interpolator=" + this.OooO0Oo + '}';
    }

    public C1706oO(o000O0O0 o000o0o0, @Nullable T t, @Nullable T t2, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, float f, @Nullable Float f2) {
        this.OooO = -3987645.8f;
        this.OooOO0 = -3987645.8f;
        this.OooOO0O = 784923401;
        this.OooOO0o = 784923401;
        this.OooOOO0 = Float.MIN_VALUE;
        this.OooOOO = Float.MIN_VALUE;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooO00o = o000o0o0;
        this.OooO0O0 = t;
        this.OooO0OO = t2;
        this.OooO0Oo = null;
        this.OooO0o0 = interpolator;
        this.OooO0o = interpolator2;
        this.OooO0oO = f;
        this.OooO0oo = f2;
    }

    public C1706oO(o000O0O0 o000o0o0, @Nullable T t, @Nullable T t2, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, @Nullable Interpolator interpolator3, float f, @Nullable Float f2) {
        this.OooO = -3987645.8f;
        this.OooOO0 = -3987645.8f;
        this.OooOO0O = 784923401;
        this.OooOO0o = 784923401;
        this.OooOOO0 = Float.MIN_VALUE;
        this.OooOOO = Float.MIN_VALUE;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooO00o = o000o0o0;
        this.OooO0O0 = t;
        this.OooO0OO = t2;
        this.OooO0Oo = interpolator;
        this.OooO0o0 = interpolator2;
        this.OooO0o = interpolator3;
        this.OooO0oO = f;
        this.OooO0oo = f2;
    }

    public C1706oO(T t) {
        this.OooO = -3987645.8f;
        this.OooOO0 = -3987645.8f;
        this.OooOO0O = 784923401;
        this.OooOO0o = 784923401;
        this.OooOOO0 = Float.MIN_VALUE;
        this.OooOOO = Float.MIN_VALUE;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooO00o = null;
        this.OooO0O0 = t;
        this.OooO0OO = t;
        this.OooO0Oo = null;
        this.OooO0o0 = null;
        this.OooO0o = null;
        this.OooO0oO = Float.MIN_VALUE;
        this.OooO0oo = Float.valueOf(Float.MAX_VALUE);
    }
}
