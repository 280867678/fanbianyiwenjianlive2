package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import p006b.p050m.p051a.p052a.C1234b;
import p006b.p059r.p060a.p061a.AbstractC1351b;
import p063c.p120j.p121a.p168b.p170m.C2586c;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.d */
/* loaded from: classes.dex */
public final class C4980d extends AbstractC4993i<ObjectAnimator> {

    /* renamed from: d */
    private static final int[] f19177d = {0, 1350, 2700, 4050};

    /* renamed from: e */
    private static final int[] f19178e = {667, 2017, 3367, 4717};

    /* renamed from: f */
    private static final int[] f19179f = {IjkMediaCodecInfo.RANK_MAX, 2350, 3700, 5050};

    /* renamed from: g */
    private static final Property<C4980d, Float> f19180g = new C4983c(Float.class, "animationFraction");

    /* renamed from: h */
    private static final Property<C4980d, Float> f19181h = new C4984d(Float.class, "completeEndFraction");

    /* renamed from: i */
    private ObjectAnimator f19182i;

    /* renamed from: j */
    private ObjectAnimator f19183j;

    /* renamed from: l */
    private final AbstractC4978b f19185l;

    /* renamed from: n */
    private float f19187n;

    /* renamed from: o */
    private float f19188o;

    /* renamed from: m */
    private int f19186m = 0;

    /* renamed from: p */
    AbstractC1351b f19189p = null;

    /* renamed from: k */
    private final C1234b f19184k = new C1234b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.d$a */
    /* loaded from: classes.dex */
    public class C4981a extends AnimatorListenerAdapter {
        C4981a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4980d c4980d = C4980d.this;
            c4980d.f19186m = (c4980d.f19186m + 4) % C4980d.this.f19185l.f19169c.length;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.d$b */
    /* loaded from: classes.dex */
    public class C4982b extends AnimatorListenerAdapter {
        C4982b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C4980d.this.mo10065a();
            C4980d c4980d = C4980d.this;
            c4980d.f19189p.mo10159a(c4980d.f19220a);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.d$c */
    /* loaded from: classes.dex */
    static class C4983c extends Property<C4980d, Float> {
        C4983c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4980d c4980d) {
            return Float.valueOf(c4980d.m10139o());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4980d c4980d, Float f) {
            c4980d.m10134t(f.floatValue());
        }
    }

    /* renamed from: com.google.android.material.progressindicator.d$d */
    /* loaded from: classes.dex */
    static class C4984d extends Property<C4980d, Float> {
        C4984d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4980d c4980d) {
            return Float.valueOf(c4980d.m10138p());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4980d c4980d, Float f) {
            c4980d.m10133u(f.floatValue());
        }
    }

    public C4980d(C4985e c4985e) {
        super(1);
        this.f19185l = c4985e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public float m10139o() {
        return this.f19187n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public float m10138p() {
        return this.f19188o;
    }

    /* renamed from: q */
    private void m10137q() {
        if (this.f19182i == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19180g, 0.0f, 1.0f);
            this.f19182i = ofFloat;
            ofFloat.setDuration(5400L);
            this.f19182i.setInterpolator(null);
            this.f19182i.setRepeatCount(-1);
            this.f19182i.addListener(new C4981a());
        }
        if (this.f19183j == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f19181h, 0.0f, 1.0f);
            this.f19183j = ofFloat2;
            ofFloat2.setDuration(333L);
            this.f19183j.setInterpolator(this.f19184k);
            this.f19183j.addListener(new C4982b());
        }
    }

    /* renamed from: r */
    private void m10136r(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            float m10099b = m10099b(i, f19179f[i2], 333);
            if (m10099b >= 0.0f && m10099b <= 1.0f) {
                int i3 = i2 + this.f19186m;
                int[] iArr = this.f19185l.f19169c;
                int length = i3 % iArr.length;
                int m17685a = C2601a.m17685a(iArr[length], this.f19220a.getAlpha());
                int m17685a2 = C2601a.m17685a(this.f19185l.f19169c[(length + 1) % iArr.length], this.f19220a.getAlpha());
                this.f19222c[0] = C2586c.m17773b().evaluate(this.f19184k.getInterpolation(m10099b), Integer.valueOf(m17685a), Integer.valueOf(m17685a2)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m10133u(float f) {
        this.f19188o = f;
    }

    /* renamed from: v */
    private void m10132v(int i) {
        float[] fArr = this.f19221b;
        float f = this.f19187n;
        fArr[0] = (f * 1520.0f) - 20.0f;
        fArr[1] = f * 1520.0f;
        for (int i2 = 0; i2 < 4; i2++) {
            float m10099b = m10099b(i, f19177d[i2], 667);
            float[] fArr2 = this.f19221b;
            fArr2[1] = fArr2[1] + (this.f19184k.getInterpolation(m10099b) * 250.0f);
            float m10099b2 = m10099b(i, f19178e[i2], 667);
            float[] fArr3 = this.f19221b;
            fArr3[0] = fArr3[0] + (this.f19184k.getInterpolation(m10099b2) * 250.0f);
        }
        float[] fArr4 = this.f19221b;
        fArr4[0] = fArr4[0] + ((fArr4[1] - fArr4[0]) * this.f19188o);
        fArr4[0] = fArr4[0] / 360.0f;
        fArr4[1] = fArr4[1] / 360.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: a */
    public void mo10065a() {
        ObjectAnimator objectAnimator = this.f19182i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: c */
    public void mo10064c() {
        m10135s();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: d */
    public void mo10063d(AbstractC1351b abstractC1351b) {
        this.f19189p = abstractC1351b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: f */
    public void mo10062f() {
        if (this.f19183j.isRunning()) {
            return;
        }
        if (this.f19220a.isVisible()) {
            this.f19183j.start();
        } else {
            mo10065a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: g */
    public void mo10061g() {
        m10137q();
        m10135s();
        this.f19182i.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: h */
    public void mo10060h() {
        this.f19189p = null;
    }

    /* renamed from: s */
    void m10135s() {
        this.f19186m = 0;
        this.f19222c[0] = C2601a.m17685a(this.f19185l.f19169c[0], this.f19220a.getAlpha());
        this.f19188o = 0.0f;
    }

    /* renamed from: t */
    void m10134t(float f) {
        this.f19187n = f;
        int i = (int) (f * 5400.0f);
        m10132v(i);
        m10136r(i);
        this.f19220a.invalidateSelf();
    }
}
