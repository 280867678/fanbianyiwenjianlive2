package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.Arrays;
import p006b.p050m.p051a.p052a.C1234b;
import p006b.p059r.p060a.p061a.AbstractC1351b;
import p063c.p120j.p121a.p168b.p173p.C2601a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.l */
/* loaded from: classes.dex */
public final class C4996l extends AbstractC4993i<ObjectAnimator> {

    /* renamed from: d */
    private static final Property<C4996l, Float> f19228d = new C4998b(Float.class, "animationFraction");

    /* renamed from: e */
    private ObjectAnimator f19229e;

    /* renamed from: g */
    private final AbstractC4978b f19231g;

    /* renamed from: i */
    private boolean f19233i;

    /* renamed from: j */
    private float f19234j;

    /* renamed from: h */
    private int f19232h = 1;

    /* renamed from: f */
    private C1234b f19230f = new C1234b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.l$a */
    /* loaded from: classes.dex */
    public class C4997a extends AnimatorListenerAdapter {
        C4997a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4996l c4996l = C4996l.this;
            c4996l.f19232h = (c4996l.f19232h + 1) % C4996l.this.f19231g.f19169c.length;
            C4996l.this.f19233i = true;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.l$b */
    /* loaded from: classes.dex */
    static class C4998b extends Property<C4996l, Float> {
        C4998b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4996l c4996l) {
            return Float.valueOf(c4996l.m10073n());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4996l c4996l, Float f) {
            c4996l.m10069r(f.floatValue());
        }
    }

    public C4996l(C5002n c5002n) {
        super(3);
        this.f19231g = c5002n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public float m10073n() {
        return this.f19234j;
    }

    /* renamed from: o */
    private void m10072o() {
        if (this.f19229e == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19228d, 0.0f, 1.0f);
            this.f19229e = ofFloat;
            ofFloat.setDuration(333L);
            this.f19229e.setInterpolator(null);
            this.f19229e.setRepeatCount(-1);
            this.f19229e.addListener(new C4997a());
        }
    }

    /* renamed from: p */
    private void m10071p() {
        if (!this.f19233i || this.f19221b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.f19222c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = C2601a.m17685a(this.f19231g.f19169c[this.f19232h], this.f19220a.getAlpha());
        this.f19233i = false;
    }

    /* renamed from: s */
    private void m10068s(int i) {
        this.f19221b[0] = 0.0f;
        float m10099b = m10099b(i, 0, 667);
        float[] fArr = this.f19221b;
        float interpolation = this.f19230f.getInterpolation(m10099b);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f19221b;
        float interpolation2 = this.f19230f.getInterpolation(m10099b + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f19221b[5] = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: a */
    public void mo10065a() {
        ObjectAnimator objectAnimator = this.f19229e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: c */
    public void mo10064c() {
        m10070q();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: d */
    public void mo10063d(AbstractC1351b abstractC1351b) {
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: f */
    public void mo10062f() {
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: g */
    public void mo10061g() {
        m10072o();
        m10070q();
        this.f19229e.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: h */
    public void mo10060h() {
    }

    /* renamed from: q */
    void m10070q() {
        this.f19233i = true;
        this.f19232h = 1;
        Arrays.fill(this.f19222c, C2601a.m17685a(this.f19231g.f19169c[0], this.f19220a.getAlpha()));
    }

    /* renamed from: r */
    void m10069r(float f) {
        this.f19234j = f;
        m10068s((int) (f * 333.0f));
        m10071p();
        this.f19220a.invalidateSelf();
    }
}
