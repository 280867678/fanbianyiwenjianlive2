package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.Arrays;
import p006b.p059r.p060a.p061a.AbstractC1343b;
import p006b.p059r.p060a.p061a.C1348d;
import p063c.p118i.p119a.p166b.C2546a;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.m */
/* loaded from: classes.dex */
public final class C4926m extends AbstractC4920i<ObjectAnimator> {

    /* renamed from: d */
    private static final int[] f19063d = {533, 567, 850, 750};

    /* renamed from: e */
    private static final int[] f19064e = {1267, IjkMediaCodecInfo.RANK_MAX, 333, 0};

    /* renamed from: f */
    private static final Property<C4926m, Float> f19065f = new C4928b(Float.class, "animationFraction");

    /* renamed from: g */
    private ObjectAnimator f19066g;

    /* renamed from: h */
    private final Interpolator[] f19067h;

    /* renamed from: i */
    private final AbstractC4905b f19068i;

    /* renamed from: k */
    private boolean f19070k;

    /* renamed from: l */
    private float f19071l;

    /* renamed from: m */
    private boolean f19072m;

    /* renamed from: j */
    private int f19069j = 0;

    /* renamed from: n */
    AbstractC1343b f19073n = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.m$a */
    /* loaded from: classes.dex */
    public class C4927a extends AnimatorListenerAdapter {
        C4927a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (C4926m.this.f19072m) {
                C4926m.this.f19066g.setRepeatCount(-1);
                C4926m c4926m = C4926m.this;
                c4926m.f19073n.mo9249a(c4926m.f19047a);
                C4926m.this.f19072m = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4926m c4926m = C4926m.this;
            c4926m.f19069j = (c4926m.f19069j + 1) % C4926m.this.f19068i.f18996c.length;
            C4926m.this.f19070k = true;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.m$b */
    /* loaded from: classes.dex */
    static class C4928b extends Property<C4926m, Float> {
        C4928b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4926m c4926m) {
            return Float.valueOf(c4926m.m9141q());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4926m c4926m, Float f) {
            c4926m.m9137u(f.floatValue());
        }
    }

    public C4926m(Context context, C4929n c4929n) {
        super(2);
        this.f19068i = c4929n;
        this.f19067h = new Interpolator[]{C1348d.m20932b(context, C2546a.f10838c), C1348d.m20932b(context, C2546a.f10839d), C1348d.m20932b(context, C2546a.f10840e), C1348d.m20932b(context, C2546a.f10841f)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public float m9141q() {
        return this.f19071l;
    }

    /* renamed from: r */
    private void m9140r() {
        if (this.f19066g == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19065f, 0.0f, 1.0f);
            this.f19066g = ofFloat;
            ofFloat.setDuration(1800L);
            this.f19066g.setInterpolator(null);
            this.f19066g.setRepeatCount(-1);
            this.f19066g.addListener(new C4927a());
        }
    }

    /* renamed from: s */
    private void m9139s() {
        if (this.f19070k) {
            Arrays.fill(this.f19049c, C2577a.m16678a(this.f19068i.f18996c[this.f19069j], this.f19047a.getAlpha()));
            this.f19070k = false;
        }
    }

    /* renamed from: v */
    private void m9136v(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            this.f19048b[i2] = Math.max(0.0f, Math.min(1.0f, this.f19067h[i2].getInterpolation(m9189b(i, f19064e[i2], f19063d[i2]))));
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: a */
    public void mo9155a() {
        ObjectAnimator objectAnimator = this.f19066g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: c */
    public void mo9154c() {
        m9138t();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: d */
    public void mo9153d(AbstractC1343b abstractC1343b) {
        this.f19073n = abstractC1343b;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: f */
    public void mo9152f() {
        if (!this.f19047a.isVisible()) {
            mo9155a();
            return;
        }
        this.f19072m = true;
        this.f19066g.setRepeatCount(0);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: g */
    public void mo9151g() {
        m9140r();
        m9138t();
        this.f19066g.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4920i
    /* renamed from: h */
    public void mo9150h() {
        this.f19073n = null;
    }

    /* renamed from: t */
    void m9138t() {
        this.f19069j = 0;
        int m16678a = C2577a.m16678a(this.f19068i.f18996c[0], this.f19047a.getAlpha());
        int[] iArr = this.f19049c;
        iArr[0] = m16678a;
        iArr[1] = m16678a;
    }

    /* renamed from: u */
    void m9137u(float f) {
        this.f19071l = f;
        m9136v((int) (f * 1800.0f));
        m9139s();
        this.f19047a.invalidateSelf();
    }
}
