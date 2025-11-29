package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import p006b.p050m.p051a.p052a.C1208b;
import p006b.p059r.p060a.p061a.AbstractC1325b;
import p063c.p118i.p119a.p166b.p168m.C2544c;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.d */
/* loaded from: classes.dex */
public final class C4883d extends AbstractC4896i<ObjectAnimator> {

    /* renamed from: d */
    private static final int[] f18991d = {0, 1350, 2700, 4050};

    /* renamed from: e */
    private static final int[] f18992e = {667, 2017, 3367, 4717};

    /* renamed from: f */
    private static final int[] f18993f = {IjkMediaCodecInfo.RANK_MAX, 2350, 3700, 5050};

    /* renamed from: g */
    private static final Property<C4883d, Float> f18994g = new C4886c(Float.class, "animationFraction");

    /* renamed from: h */
    private static final Property<C4883d, Float> f18995h = new C4887d(Float.class, "completeEndFraction");

    /* renamed from: i */
    private ObjectAnimator f18996i;

    /* renamed from: j */
    private ObjectAnimator f18997j;

    /* renamed from: l */
    private final AbstractC4881b f18999l;

    /* renamed from: n */
    private float f19001n;

    /* renamed from: o */
    private float f19002o;

    /* renamed from: m */
    private int f19000m = 0;

    /* renamed from: p */
    AbstractC1325b f19003p = null;

    /* renamed from: k */
    private final C1208b f18998k = new C1208b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.d$a */
    /* loaded from: classes.dex */
    public class C4884a extends AnimatorListenerAdapter {
        C4884a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4883d c4883d = C4883d.this;
            c4883d.f19000m = (c4883d.f19000m + 4) % C4883d.this.f18999l.f18983c.length;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.d$b */
    /* loaded from: classes.dex */
    public class C4885b extends AnimatorListenerAdapter {
        C4885b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C4883d.this.mo17691a();
            C4883d c4883d = C4883d.this;
            c4883d.f19003p.mo6521a(c4883d.f19034a);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.d$c */
    /* loaded from: classes.dex */
    static class C4886c extends Property<C4883d, Float> {
        C4886c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4883d c4883d) {
            return Float.valueOf(c4883d.m21805o());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4883d c4883d, Float f) {
            c4883d.mo17698t(f.floatValue());
        }
    }

    /* renamed from: com.google.android.material.progressindicator.d$d */
    /* loaded from: classes.dex */
    static class C4887d extends Property<C4883d, Float> {
        C4887d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4883d c4883d) {
            return Float.valueOf(c4883d.m21806p());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4883d c4883d, Float f) {
            c4883d.m21809u(f.floatValue());
        }
    }

    public C4883d(C4888e c4888e) {
        super(1);
        this.f18999l = c4888e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public float m21805o() {
        return this.f19001n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public float m21806p() {
        return this.f19002o;
    }

    /* renamed from: q */
    private void m21807q() {
        if (this.f18996i == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f18994g, 0.0f, 1.0f);
            this.f18996i = ofFloat;
            ofFloat.setDuration(5400L);
            this.f18996i.setInterpolator(null);
            this.f18996i.setRepeatCount(-1);
            this.f18996i.addListener(new C4884a());
        }
        if (this.f18997j == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f18995h, 0.0f, 1.0f);
            this.f18997j = ofFloat2;
            ofFloat2.setDuration(333L);
            this.f18997j.setInterpolator(this.f18998k);
            this.f18997j.addListener(new C4885b());
        }
    }

    /* renamed from: r */
    private void m21808r(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            float mo17744b = mo17744b(i, f18993f[i2], 333);
            if (mo17744b >= 0.0f && mo17744b <= 1.0f) {
                int i3 = i2 + this.f19000m;
                int[] iArr = this.f18999l.f18983c;
                int length = i3 % iArr.length;
                int m12738a = C2559a.m12738a(iArr[length], this.f19034a.getAlpha());
                int m12738a2 = C2559a.m12738a(this.f18999l.f18983c[(length + 1) % iArr.length], this.f19034a.getAlpha());
                this.f19036c[0] = C2544c.m12645b().evaluate(this.f18998k.getInterpolation(mo17744b), Integer.valueOf(m12738a), Integer.valueOf(m12738a2)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m21809u(float f) {
        this.f19002o = f;
    }

    /* renamed from: v */
    private void m21810v(int i) {
        float[] fArr = this.f19035b;
        float f = this.f19001n;
        fArr[0] = (f * 1520.0f) - 20.0f;
        fArr[1] = f * 1520.0f;
        for (int i2 = 0; i2 < 4; i2++) {
            float mo17744b = mo17744b(i, f18991d[i2], 667);
            float[] fArr2 = this.f19035b;
            fArr2[1] = fArr2[1] + (this.f18998k.getInterpolation(mo17744b) * 250.0f);
            float mo17744b2 = mo17744b(i, f18992e[i2], 667);
            float[] fArr3 = this.f19035b;
            fArr3[0] = fArr3[0] + (this.f18998k.getInterpolation(mo17744b2) * 250.0f);
        }
        float[] fArr4 = this.f19035b;
        fArr4[0] = fArr4[0] + ((fArr4[1] - fArr4[0]) * this.f19002o);
        fArr4[0] = fArr4[0] / 360.0f;
        fArr4[1] = fArr4[1] / 360.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: a */
    public void mo17691a() {
        ObjectAnimator objectAnimator = this.f18996i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: c */
    public void mo17692c() {
        mo17697s();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: d */
    public void mo17693d(AbstractC1325b abstractC1325b) {
        this.f19003p = abstractC1325b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: f */
    public void mo17694f() {
        if (this.f18997j.isRunning()) {
            return;
        }
        if (this.f19034a.isVisible()) {
            this.f18997j.start();
        } else {
            mo17691a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: g */
    public void mo17695g() {
        m21807q();
        mo17697s();
        this.f18996i.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: h */
    public void mo17696h() {
        this.f19003p = null;
    }

    /* renamed from: s */
    void mo17697s() {
        this.f19000m = 0;
        this.f19036c[0] = C2559a.m12738a(this.f18999l.f18983c[0], this.f19034a.getAlpha());
        this.f19002o = 0.0f;
    }

    /* renamed from: t */
    void mo17698t(float f) {
        this.f19001n = f;
        int i = (int) (f * 5400.0f);
        m21810v(i);
        m21808r(i);
        this.f19034a.invalidateSelf();
    }
}
