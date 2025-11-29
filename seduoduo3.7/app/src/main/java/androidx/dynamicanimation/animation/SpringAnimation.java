package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;

/* loaded from: classes.dex */
public final class SpringAnimation extends DynamicAnimation<SpringAnimation> {

    /* renamed from: A */
    public SpringForce f4013A = null;

    /* renamed from: B */
    public float f4014B = Float.MAX_VALUE;

    /* renamed from: C */
    public boolean f4015C = false;

    public <K> SpringAnimation(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        super(k, floatPropertyCompat);
    }

    /* renamed from: a */
    public SpringAnimation m38939a(SpringForce springForce) {
        this.f4013A = springForce;
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* renamed from: b */
    public boolean mo38938b(long j) {
        if (this.f4015C) {
            float f = this.f4014B;
            if (f != Float.MAX_VALUE) {
                this.f4013A.m38928b(f);
                this.f4014B = Float.MAX_VALUE;
            }
            this.f3992p = this.f4013A.m38934a();
            this.f3991o = 0.0f;
            this.f4015C = false;
            return true;
        }
        if (this.f4014B != Float.MAX_VALUE) {
            this.f4013A.m38934a();
            long j2 = j / 2;
            DynamicAnimation.MassState a = this.f4013A.m38932a(this.f3992p, this.f3991o, j2);
            this.f4013A.m38928b(this.f4014B);
            this.f4014B = Float.MAX_VALUE;
            DynamicAnimation.MassState a2 = this.f4013A.m38932a(a.f4004a, a.f4005b, j2);
            this.f3992p = a2.f4004a;
            this.f3991o = a2.f4005b;
        } else {
            DynamicAnimation.MassState a3 = this.f4013A.m38932a(this.f3992p, this.f3991o, j);
            this.f3992p = a3.f4004a;
            this.f3991o = a3.f4005b;
        }
        this.f3992p = Math.max(this.f3992p, this.f3998v);
        this.f3992p = Math.min(this.f3992p, this.f3997u);
        if (!m38940a(this.f3992p, this.f3991o)) {
            return false;
        }
        this.f3992p = this.f4013A.m38934a();
        this.f3991o = 0.0f;
        return true;
    }

    /* renamed from: c */
    public void m38937c(float f) {
        if (m38977d()) {
            this.f4014B = f;
            return;
        }
        if (this.f4013A == null) {
            this.f4013A = new SpringForce(f);
        }
        this.f4013A.m38928b(f);
        mo38936e();
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* renamed from: e */
    public void mo38936e() {
        m38935g();
        this.f4013A.m38933a(m38978c());
        super.mo38936e();
    }

    /* renamed from: g */
    public final void m38935g() {
        SpringForce springForce = this.f4013A;
        if (springForce != null) {
            double a = springForce.m38934a();
            if (a > this.f3997u) {
                throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
            } else if (a < this.f3998v) {
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
        } else {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
    }

    /* renamed from: a */
    public boolean m38940a(float f, float f2) {
        return this.f4013A.m38930a(f, f2);
    }
}
