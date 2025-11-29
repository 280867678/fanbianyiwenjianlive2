package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import p006b.p050m.p051a.p052a.C1226b;
import p006b.p059r.p060a.p061a.AbstractC1343b;
import p063c.p118i.p119a.p166b.p168m.C2562c;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.d */
/* loaded from: classes.dex */
public final class C4907d extends AbstractC4920i<ObjectAnimator> {

    /* renamed from: d */
    private static final int[] f19004d = {0, 1350, 2700, 4050};

    /* renamed from: e */
    private static final int[] f19005e = {667, 2017, 3367, 4717};

    /* renamed from: f */
    private static final int[] f19006f = {IjkMediaCodecInfo.RANK_MAX, 2350, 3700, 5050};

    /* renamed from: g */
    private static final Property<C4907d, Float> f19007g = new C4910c(Float.class, "animationFraction");

    /* renamed from: h */
    private static final Property<C4907d, Float> f19008h = new C4911d(Float.class, "completeEndFraction");

    /* renamed from: i */
    private ObjectAnimator f19009i;

    /* renamed from: j */
    private ObjectAnimator f19010j;

    /* renamed from: l */
    private final AbstractC4905b f19012l;

    /* renamed from: n */
    private float f19014n;

    /* renamed from: o */
    private float f19015o;

    /* renamed from: m */
    private int f19013m = 0;

    /* renamed from: p */
    AbstractC1343b f19016p = null;

    /* renamed from: k */
    private final C1226b f19011k = new C1226b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.d$a */
    /* loaded from: classes.dex */
    public class C4908a extends AnimatorListenerAdapter {
        C4908a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4907d c4907d = C4907d.this;
            c4907d.f19013m = (c4907d.f19013m + 4) % C4907d.this.f19012l.f18996c.length;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.d$b */
    /* loaded from: classes.dex */
    public class C4909b extends AnimatorListenerAdapter {
        C4909b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C4907d.this.mo9155a();
            C4907d c4907d = C4907d.this;
            c4907d.f19016p.mo9249a(c4907d.f19047a);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.d$c */
    /* loaded from: classes.dex */
    static class C4910c extends Property<C4907d, Float> {
        C4910c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4907d c4907d) {
            return Float.valueOf(c4907d.m9229o());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4907d c4907d, Float f) {
            c4907d.m9224t(f.floatValue());
        }
    }

    /* renamed from: com.google.android.material.progressindicator.d$d */
    /* loaded from: classes.dex */
    static class C4911d extends Property<C4907d, Float> {
        C4911d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4907d c4907d) {
            return Float.valueOf(c4907d.m9228p());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4907d c4907d, Float f) {
            c4907d.m9223u(f.floatValue());
        }
    }

    public C4907d(C4912e c4912e) {
        super(1);
        this.f19012l = c4912e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public float m9229o() {
        return this.f19014n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public float m9228p() {
        return this.f19015o;
    }

    /* renamed from: q */
    private void m9227q() {
        if (this.f19009i == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19007g, 0.0f, 1.0f);
            this.f19009i = ofFloat;
            ofFloat.setDuration(5400L);
            this.f19009i.setInterpolator(null);
            this.f19009i.setRepeatCount(-1);
            this.f19009i.addListener(new C4908a());
        }
        if (this.f19010j == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f19008h, 0.0f, 1.0f);
            this.f19010j = ofFloat2;
            ofFloat2.setDuration(333L);
            this.f19010j.setInterpolator(this.f19011k);
            this.f19010j.addListener(new C4909b());
        }
    }

    /* renamed from: r */
    private void m9226r(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            float m9189b = m9189b(i, f19006f[i2], 333);
            if (m9189b >= 0.0f && m9189b <= 1.0f) {
                int i3 = i2 + this.f19013m;
                int[] iArr = this.f19012l.f18996c;
                int length = i3 % iArr.length;
                int m16678a = C2577a.m16678a(iArr[length], this.f19047a.getAlpha());
                int m16678a2 = C2577a.m16678a(this.f19012l.f18996c[(length + 1) % iArr.length], this.f19047a.getAlpha());
                this.f19049c[0] = C2562c.m16766b().evaluate(this.f19011k.getInterpolation(m9189b), Integer.valueOf(m16678a), Integer.valueOf(m16678a2)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m9223u(float f) {
        this.f19015o = f;
    }

    /* renamed from: v */
    private void m9222v(int i) {
        float[] fArr = this.f19048b;
        float f = this.f19014n;
        fArr[0] = (f * 1520.0f) - 20.0f;
        fArr[1] = f * 1520.0f;
        for (int i2 = 0; i2 < 4; i2++) {
            float m9189b = m9189b(i, f19004d[i2], 667);
            float[] fArr2 = this.f19048b;
            fArr2[1] = fArr2[1] + (this.f19011k.getInterpolation(m9189b) * 250.0f);
            float m9189b2 = m9189b(i, f19005e[i2], 667);
            float[] fArr3 = this.f19048b;
            fArr3[0] = fArr3[0] + (this.f19011k.getInterpolation(m9189b2) * 250.0f);
        }
        float[] fArr4 = this.f19048b;
        fArr4[0] = fArr4[0] + ((fArr4[1] - fArr4[0]) * this.f19015o);
        fArr4[0] = fArr4[0] / 360.0f;
        fArr4[1] = fArr4[1] / 360.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: a */
    public void mo9155a() {
        ObjectAnimator objectAnimator = this.f19009i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: c */
    public void mo9154c() {
        m9225s();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: d */
    public void mo9153d(AbstractC1343b abstractC1343b) {
        this.f19016p = abstractC1343b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: f */
    public void mo9152f() {
        if (this.f19010j.isRunning()) {
            return;
        }
        if (this.f19047a.isVisible()) {
            this.f19010j.start();
        } else {
            mo9155a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: g */
    public void mo9151g() {
        m9227q();
        m9225s();
        this.f19009i.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: h */
    public void mo9150h() {
        this.f19016p = null;
    }

    /* renamed from: s */
    void m9225s() {
        this.f19013m = 0;
        this.f19049c[0] = C2577a.m16678a(this.f19012l.f18996c[0], this.f19047a.getAlpha());
        this.f19015o = 0.0f;
    }

    /* renamed from: t */
    void m9224t(float f) {
        this.f19014n = f;
        int i = (int) (f * 5400.0f);
        m9222v(i);
        m9226r(i);
        this.f19047a.invalidateSelf();
    }
}
