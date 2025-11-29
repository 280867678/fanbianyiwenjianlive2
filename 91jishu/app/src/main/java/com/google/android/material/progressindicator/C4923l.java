package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.Arrays;
import p006b.p050m.p051a.p052a.C1226b;
import p006b.p059r.p060a.p061a.AbstractC1343b;
import p063c.p118i.p119a.p166b.p171p.C2577a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.l */
/* loaded from: classes.dex */
public final class C4923l extends AbstractC4920i<ObjectAnimator> {

    /* renamed from: d */
    private static final Property<C4923l, Float> f19055d = new C4925b(Float.class, "animationFraction");

    /* renamed from: e */
    private ObjectAnimator f19056e;

    /* renamed from: g */
    private final AbstractC4905b f19058g;

    /* renamed from: i */
    private boolean f19060i;

    /* renamed from: j */
    private float f19061j;

    /* renamed from: h */
    private int f19059h = 1;

    /* renamed from: f */
    private C1226b f19057f = new C1226b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.l$a */
    /* loaded from: classes.dex */
    public class C4924a extends AnimatorListenerAdapter {
        C4924a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4923l c4923l = C4923l.this;
            c4923l.f19059h = (c4923l.f19059h + 1) % C4923l.this.f19058g.f18996c.length;
            C4923l.this.f19060i = true;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.l$b */
    /* loaded from: classes.dex */
    static class C4925b extends Property<C4923l, Float> {
        C4925b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4923l c4923l) {
            return Float.valueOf(c4923l.m9163n());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4923l c4923l, Float f) {
            c4923l.m9159r(f.floatValue());
        }
    }

    public C4923l(C4929n c4929n) {
        super(3);
        this.f19058g = c4929n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public float m9163n() {
        return this.f19061j;
    }

    /* renamed from: o */
    private void m9162o() {
        if (this.f19056e == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19055d, 0.0f, 1.0f);
            this.f19056e = ofFloat;
            ofFloat.setDuration(333L);
            this.f19056e.setInterpolator(null);
            this.f19056e.setRepeatCount(-1);
            this.f19056e.addListener(new C4924a());
        }
    }

    /* renamed from: p */
    private void m9161p() {
        if (!this.f19060i || this.f19048b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.f19049c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = C2577a.m16678a(this.f19058g.f18996c[this.f19059h], this.f19047a.getAlpha());
        this.f19060i = false;
    }

    /* renamed from: s */
    private void m9158s(int i) {
        this.f19048b[0] = 0.0f;
        float m9189b = m9189b(i, 0, 667);
        float[] fArr = this.f19048b;
        float interpolation = this.f19057f.getInterpolation(m9189b);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f19048b;
        float interpolation2 = this.f19057f.getInterpolation(m9189b + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f19048b[5] = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: a */
    public void mo9155a() {
        ObjectAnimator objectAnimator = this.f19056e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: c */
    public void mo9154c() {
        m9160q();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: d */
    public void mo9153d(AbstractC1343b abstractC1343b) {
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: f */
    public void mo9152f() {
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: g */
    public void mo9151g() {
        m9162o();
        m9160q();
        this.f19056e.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: h */
    public void mo9150h() {
    }

    /* renamed from: q */
    void m9160q() {
        this.f19060i = true;
        this.f19059h = 1;
        Arrays.fill(this.f19049c, C2577a.m16678a(this.f19058g.f18996c[0], this.f19047a.getAlpha()));
    }

    /* renamed from: r */
    void m9159r(float f) {
        this.f19061j = f;
        m9158s((int) (f * 333.0f));
        m9161p();
        this.f19047a.invalidateSelf();
    }
}
