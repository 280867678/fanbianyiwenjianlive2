package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;

/* loaded from: classes.dex */
public final class FlingAnimation extends DynamicAnimation<FlingAnimation> {

    /* renamed from: A */
    public final DragForce f4006A;

    /* renamed from: a */
    public boolean m38945a(float f, float f2) {
        return f >= this.f3997u || f <= this.f3998v || this.f4006A.m38944a(f, f2);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* renamed from: b */
    public boolean mo38938b(long j) {
        DynamicAnimation.MassState a = this.f4006A.m38943a(this.f3992p, this.f3991o, j);
        this.f3992p = a.f4004a;
        this.f3991o = a.f4005b;
        float f = this.f3992p;
        float f2 = this.f3998v;
        if (f < f2) {
            this.f3992p = f2;
            return true;
        }
        float f3 = this.f3997u;
        if (f <= f3) {
            return m38945a(f, this.f3991o);
        }
        this.f3992p = f3;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class DragForce implements Force {

        /* renamed from: b */
        public float f4008b;

        /* renamed from: a */
        public float f4007a = -4.2f;

        /* renamed from: c */
        public final DynamicAnimation.MassState f4009c = new DynamicAnimation.MassState();

        /* renamed from: a */
        public DynamicAnimation.MassState m38943a(float f, float f2, long j) {
            float f3 = (float) j;
            this.f4009c.f4005b = (float) (f2 * Math.exp((f3 / 1000.0f) * this.f4007a));
            DynamicAnimation.MassState massState = this.f4009c;
            float f4 = this.f4007a;
            massState.f4004a = (float) ((f - (f2 / f4)) + ((f2 / f4) * Math.exp((f4 * f3) / 1000.0f)));
            DynamicAnimation.MassState massState2 = this.f4009c;
            if (m38944a(massState2.f4004a, massState2.f4005b)) {
                this.f4009c.f4005b = 0.0f;
            }
            return this.f4009c;
        }

        /* renamed from: a */
        public boolean m38944a(float f, float f2) {
            return Math.abs(f2) < this.f4008b;
        }
    }
}
