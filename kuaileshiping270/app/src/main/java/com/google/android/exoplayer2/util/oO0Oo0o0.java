package com.google.android.exoplayer2.util;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes3.dex */
public class oO0Oo0o0 extends ooOOO00O implements Choreographer.FrameCallback {
    @Nullable
    public o000O0O0 OooOOO0;
    public float OooO0o = 1.0f;
    public boolean OooO0oO = false;
    public long OooO0oo = 0;
    public float OooO = 0.0f;
    public int OooOO0 = 0;
    public float OooOO0O = -2.14748365E9f;
    public float OooOO0o = 2.14748365E9f;
    @VisibleForTesting
    public boolean OooOOO = false;

    public void OooOO0O() {
        this.OooOOO0 = null;
        this.OooOO0O = -2.14748365E9f;
        this.OooOO0o = 2.14748365E9f;
    }

    @MainThread
    public void OooOO0o() {
        OooOo0o();
        OooO0oO(OooOOoo());
    }

    public float OooOOO() {
        return this.OooO;
    }

    @FloatRange(from = 0.0d, m1101to = 1.0d)
    public float OooOOO0() {
        o000O0O0 o000o0o0 = this.OooOOO0;
        if (o000o0o0 == null) {
            return 0.0f;
        }
        return (this.OooO - o000o0o0.OooOOOo()) / (this.OooOOO0.OooO0o() - this.OooOOO0.OooOOOo());
    }

    public final float OooOOOO() {
        o000O0O0 o000o0o0 = this.OooOOO0;
        if (o000o0o0 == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / o000o0o0.OooO()) / Math.abs(this.OooO0o);
    }

    public float OooOOOo() {
        o000O0O0 o000o0o0 = this.OooOOO0;
        if (o000o0o0 == null) {
            return 0.0f;
        }
        float f = this.OooOO0o;
        return f == 2.14748365E9f ? o000o0o0.OooO0o() : f;
    }

    public float OooOOo() {
        return this.OooO0o;
    }

    public float OooOOo0() {
        o000O0O0 o000o0o0 = this.OooOOO0;
        if (o000o0o0 == null) {
            return 0.0f;
        }
        float f = this.OooOO0O;
        return f == -2.14748365E9f ? o000o0o0.OooOOOo() : f;
    }

    public final boolean OooOOoo() {
        return OooOOo() < 0.0f;
    }

    @MainThread
    public void OooOo(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.OooOOO = false;
        }
    }

    @MainThread
    public void OooOo0() {
        this.OooOOO = true;
        OooO(OooOOoo());
        OooOoo0((int) (OooOOoo() ? OooOOOo() : OooOOo0()));
        this.OooO0oo = 0L;
        this.OooOO0 = 0;
        OooOo0O();
    }

    @MainThread
    public void OooOo00() {
        OooOo0o();
    }

    public void OooOo0O() {
        if (isRunning()) {
            OooOo(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public void OooOo0o() {
        OooOo(true);
    }

    public void OooOoO() {
        Oooo000(-OooOOo());
    }

    @MainThread
    public void OooOoO0() {
        this.OooOOO = true;
        OooOo0O();
        this.OooO0oo = 0L;
        if (OooOOoo() && OooOOO() == OooOOo0()) {
            this.OooO = OooOOOo();
        } else if (!OooOOoo() && OooOOO() == OooOOOo()) {
            this.OooO = OooOOo0();
        }
    }

    public void OooOoOO(o000O0O0 o000o0o0) {
        boolean z = this.OooOOO0 == null;
        this.OooOOO0 = o000o0o0;
        if (z) {
            OooOooO((int) Math.max(this.OooOO0O, o000o0o0.OooOOOo()), (int) Math.min(this.OooOO0o, o000o0o0.OooO0o()));
        } else {
            OooOooO((int) o000o0o0.OooOOOo(), (int) o000o0o0.OooO0o());
        }
        float f = this.OooO;
        this.OooO = 0.0f;
        OooOoo0((int) f);
        OooOO0();
    }

    public void OooOoo(float f) {
        OooOooO(this.OooOO0O, f);
    }

    public void OooOoo0(float f) {
        if (this.OooO != f) {
            this.OooO = oO0oO000.OooO0OO(f, OooOOo0(), OooOOOo());
            this.OooO0oo = 0L;
            OooOO0();
        }
    }

    public void OooOooO(float f, float f2) {
        if (f <= f2) {
            o000O0O0 o000o0o0 = this.OooOOO0;
            float OooOOOo = o000o0o0 == null ? -3.4028235E38f : o000o0o0.OooOOOo();
            o000O0O0 o000o0o02 = this.OooOOO0;
            float OooO0o = o000o0o02 == null ? Float.MAX_VALUE : o000o0o02.OooO0o();
            float OooO0OO = oO0oO000.OooO0OO(f, OooOOOo, OooO0o);
            float OooO0OO2 = oO0oO000.OooO0OO(f2, OooOOOo, OooO0o);
            if (OooO0OO != this.OooOO0O || OooO0OO2 != this.OooOO0o) {
                this.OooOO0O = OooO0OO;
                this.OooOO0o = OooO0OO2;
                OooOoo0((int) oO0oO000.OooO0OO(this.OooO, OooO0OO, OooO0OO2));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }

    public void OooOooo(int i) {
        OooOooO(i, (int) this.OooOO0o);
    }

    public void Oooo000(float f) {
        this.OooO0o = f;
    }

    public final void Oooo00O() {
        if (this.OooOOO0 != null) {
            float f = this.OooO;
            if (f < this.OooOO0O || f > this.OooOO0o) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.OooOO0O), Float.valueOf(this.OooOO0o), Float.valueOf(this.OooO)));
            }
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        OooO0o();
        OooOo0o();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        OooOo0O();
        if (this.OooOOO0 != null && isRunning()) {
            o000OO0O.OooO00o("LottieValueAnimator#doFrame");
            long j2 = this.OooO0oo;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float OooOOOO = ((float) j3) / OooOOOO();
            float f = this.OooO;
            if (OooOOoo()) {
                OooOOOO = -OooOOOO;
            }
            float f2 = f + OooOOOO;
            this.OooO = f2;
            boolean z = !oO0oO000.OooO0o0(f2, OooOOo0(), OooOOOo());
            this.OooO = oO0oO000.OooO0OO(this.OooO, OooOOo0(), OooOOOo());
            this.OooO0oo = j;
            OooOO0();
            if (z) {
                if (getRepeatCount() == -1 || this.OooOO0 < getRepeatCount()) {
                    OooO0oo();
                    this.OooOO0++;
                    if (getRepeatMode() == 2) {
                        this.OooO0oO = !this.OooO0oO;
                        OooOoO();
                    } else {
                        this.OooO = OooOOoo() ? OooOOOo() : OooOOo0();
                    }
                    this.OooO0oo = j;
                } else {
                    this.OooO = this.OooO0o < 0.0f ? OooOOo0() : OooOOOo();
                    OooOo0o();
                    OooO0oO(OooOOoo());
                }
            }
            Oooo00O();
            o000OO0O.OooO0O0("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, m1101to = 1.0d)
    public float getAnimatedFraction() {
        float OooOOo0;
        float OooOOOo;
        float OooOOo02;
        if (this.OooOOO0 == null) {
            return 0.0f;
        }
        if (OooOOoo()) {
            OooOOo0 = OooOOOo() - this.OooO;
            OooOOOo = OooOOOo();
            OooOOo02 = OooOOo0();
        } else {
            OooOOo0 = this.OooO - OooOOo0();
            OooOOOo = OooOOOo();
            OooOOo02 = OooOOo0();
        }
        return OooOOo0 / (OooOOOo - OooOOo02);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(OooOOO0());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        o000O0O0 o000o0o0 = this.OooOOO0;
        if (o000o0o0 == null) {
            return 0L;
        }
        return o000o0o0.OooO0Oo();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.OooOOO;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.OooO0oO) {
            this.OooO0oO = false;
            OooOoO();
        }
    }
}
