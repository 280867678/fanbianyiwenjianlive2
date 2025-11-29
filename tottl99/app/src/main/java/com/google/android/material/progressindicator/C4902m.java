package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.Arrays;
import p006b.p059r.p060a.p061a.AbstractC1325b;
import p006b.p059r.p060a.p061a.C1330d;
import p063c.p118i.p119a.p166b.C2528a;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.m */
/* loaded from: classes.dex */
public final class C4902m extends AbstractC4896i<ObjectAnimator> {

    /* renamed from: d */
    private static final int[] f19050d = {533, 567, 850, 750};

    /* renamed from: e */
    private static final int[] f19051e = {1267, IjkMediaCodecInfo.RANK_MAX, 333, 0};

    /* renamed from: f */
    private static final Property<C4902m, Float> f19052f = new C4904b(Float.class, "animationFraction");

    /* renamed from: g */
    private ObjectAnimator f19053g;

    /* renamed from: h */
    private final Interpolator[] f19054h;

    /* renamed from: i */
    private final AbstractC4881b f19055i;

    /* renamed from: k */
    private boolean f19057k;

    /* renamed from: l */
    private float f19058l;

    /* renamed from: m */
    private boolean f19059m;

    /* renamed from: j */
    private int f19056j = 0;

    /* renamed from: n */
    AbstractC1325b f19060n = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.m$a */
    /* loaded from: classes.dex */
    public class C4903a extends AnimatorListenerAdapter {
        C4903a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (C4902m.this.f19059m) {
                C4902m.this.f19053g.setRepeatCount(-1);
                C4902m c4902m = C4902m.this;
                c4902m.f19060n.mo6521a(c4902m.f19034a);
                C4902m.this.f19059m = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4902m c4902m = C4902m.this;
            c4902m.f19056j = (c4902m.f19056j + 1) % C4902m.this.f19055i.f18983c.length;
            C4902m.this.f19057k = true;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.m$b */
    /* loaded from: classes.dex */
    static class C4904b extends Property<C4902m, Float> {
        C4904b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4902m c4902m) {
            return Float.valueOf(c4902m.m21925q());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4902m c4902m, Float f) {
            c4902m.mo17761u(f.floatValue());
        }
    }

    public C4902m(Context context, C4905n c4905n) {
        super(2);
        this.f19055i = c4905n;
        this.f19054h = new Interpolator[]{C1330d.m7093b(context, C2528a.f10832c), C1330d.m7093b(context, C2528a.f10833d), C1330d.m7093b(context, C2528a.f10834e), C1330d.m7093b(context, C2528a.f10835f)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public float m21925q() {
        return this.f19058l;
    }

    /* renamed from: r */
    private void m21926r() {
        if (this.f19053g == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19052f, 0.0f, 1.0f);
            this.f19053g = ofFloat;
            ofFloat.setDuration(1800L);
            this.f19053g.setInterpolator(null);
            this.f19053g.setRepeatCount(-1);
            this.f19053g.addListener(new C4903a());
        }
    }

    /* renamed from: s */
    private void m21927s() {
        if (this.f19057k) {
            Arrays.fill(this.f19036c, C2559a.m12738a(this.f19055i.f18983c[this.f19056j], this.f19034a.getAlpha()));
            this.f19057k = false;
        }
    }

    /* renamed from: v */
    private void m21928v(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            this.f19035b[i2] = Math.max(0.0f, Math.min(1.0f, this.f19054h[i2].getInterpolation(mo17744b(i, f19051e[i2], f19050d[i2]))));
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: a */
    public void mo17691a() {
        ObjectAnimator objectAnimator = this.f19053g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: c */
    public void mo17692c() {
        mo17760t();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: d */
    public void mo17693d(AbstractC1325b abstractC1325b) {
        this.f19060n = abstractC1325b;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: f */
    public void mo17694f() {
        if (!this.f19034a.isVisible()) {
            mo17691a();
            return;
        }
        this.f19059m = true;
        this.f19053g.setRepeatCount(0);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: g */
    public void mo17695g() {
        m21926r();
        mo17760t();
        this.f19053g.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4896i
    /* renamed from: h */
    public void mo17696h() {
        this.f19060n = null;
    }

    /* renamed from: t */
    void mo17760t() {
        this.f19056j = 0;
        int m12738a = C2559a.m12738a(this.f19055i.f18983c[0], this.f19034a.getAlpha());
        int[] iArr = this.f19036c;
        iArr[0] = m12738a;
        iArr[1] = m12738a;
    }

    /* renamed from: u */
    void mo17761u(float f) {
        this.f19058l = f;
        m21928v((int) (f * 1800.0f));
        m21927s();
        this.f19034a.invalidateSelf();
    }
}
