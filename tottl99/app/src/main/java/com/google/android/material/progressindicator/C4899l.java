package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.Arrays;
import p006b.p050m.p051a.p052a.C1208b;
import p006b.p059r.p060a.p061a.AbstractC1325b;
import p063c.p118i.p119a.p166b.p171p.C2559a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.l */
/* loaded from: classes.dex */
public final class C4899l extends AbstractC4896i<ObjectAnimator> {

    /* renamed from: d */
    private static final Property<C4899l, Float> f19042d = new C4901b(Float.class, "animationFraction");

    /* renamed from: e */
    private ObjectAnimator f19043e;

    /* renamed from: g */
    private final AbstractC4881b f19045g;

    /* renamed from: i */
    private boolean f19047i;

    /* renamed from: j */
    private float f19048j;

    /* renamed from: h */
    private int f19046h = 1;

    /* renamed from: f */
    private C1208b f19044f = new C1208b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.l$a */
    /* loaded from: classes.dex */
    public class C4900a extends AnimatorListenerAdapter {
        C4900a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4899l c4899l = C4899l.this;
            c4899l.f19046h = (c4899l.f19046h + 1) % C4899l.this.f19045g.f18983c.length;
            C4899l.this.f19047i = true;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.l$b */
    /* loaded from: classes.dex */
    static class C4901b extends Property<C4899l, Float> {
        C4901b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4899l c4899l) {
            return Float.valueOf(c4899l.m21903n());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4899l c4899l, Float f) {
            c4899l.mo17754r(f.floatValue());
        }
    }

    public C4899l(C4905n c4905n) {
        super(3);
        this.f19045g = c4905n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public float m21903n() {
        return this.f19048j;
    }

    /* renamed from: o */
    private void m21904o() {
        if (this.f19043e == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19042d, 0.0f, 1.0f);
            this.f19043e = ofFloat;
            ofFloat.setDuration(333L);
            this.f19043e.setInterpolator(null);
            this.f19043e.setRepeatCount(-1);
            this.f19043e.addListener(new C4900a());
        }
    }

    /* renamed from: p */
    private void m21905p() {
        if (!this.f19047i || this.f19035b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.f19036c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = C2559a.m12738a(this.f19045g.f18983c[this.f19046h], this.f19034a.getAlpha());
        this.f19047i = false;
    }

    /* renamed from: s */
    private void m21906s(int i) {
        this.f19035b[0] = 0.0f;
        float mo17744b = mo17744b(i, 0, 667);
        float[] fArr = this.f19035b;
        float interpolation = this.f19044f.getInterpolation(mo17744b);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f19035b;
        float interpolation2 = this.f19044f.getInterpolation(mo17744b + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f19035b[5] = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: a */
    public void mo17691a() {
        ObjectAnimator objectAnimator = this.f19043e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: c */
    public void mo17692c() {
        mo17753q();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: d */
    public void mo17693d(AbstractC1325b abstractC1325b) {
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: f */
    public void mo17694f() {
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: g */
    public void mo17695g() {
        m21904o();
        mo17753q();
        this.f19043e.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: h */
    public void mo17696h() {
    }

    /* renamed from: q */
    void mo17753q() {
        this.f19047i = true;
        this.f19046h = 1;
        Arrays.fill(this.f19036c, C2559a.m12738a(this.f19045g.f18983c[0], this.f19034a.getAlpha()));
    }

    /* renamed from: r */
    void mo17754r(float f) {
        this.f19048j = f;
        m21906s((int) (f * 333.0f));
        m21905p();
        this.f19034a.invalidateSelf();
    }
}
