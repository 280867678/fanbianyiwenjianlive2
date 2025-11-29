package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.Arrays;
import p006b.p059r.p060a.p061a.AbstractC1351b;
import p006b.p059r.p060a.p061a.C1356d;
import p063c.p120j.p121a.p168b.C2570a;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.m */
/* loaded from: classes.dex */
public final class C4999m extends AbstractC4993i<ObjectAnimator> {

    /* renamed from: d */
    private static final int[] f19236d = {533, 567, 850, 750};

    /* renamed from: e */
    private static final int[] f19237e = {1267, IjkMediaCodecInfo.RANK_MAX, 333, 0};

    /* renamed from: f */
    private static final Property<C4999m, Float> f19238f = new C5001b(Float.class, "animationFraction");

    /* renamed from: g */
    private ObjectAnimator f19239g;

    /* renamed from: h */
    private final Interpolator[] f19240h;

    /* renamed from: i */
    private final AbstractC4978b f19241i;

    /* renamed from: k */
    private boolean f19243k;

    /* renamed from: l */
    private float f19244l;

    /* renamed from: m */
    private boolean f19245m;

    /* renamed from: j */
    private int f19242j = 0;

    /* renamed from: n */
    AbstractC1351b f19246n = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.progressindicator.m$a */
    /* loaded from: classes.dex */
    public class C5000a extends AnimatorListenerAdapter {
        C5000a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (C4999m.this.f19245m) {
                C4999m.this.f19239g.setRepeatCount(-1);
                C4999m c4999m = C4999m.this;
                c4999m.f19246n.mo10159a(c4999m.f19220a);
                C4999m.this.f19245m = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4999m c4999m = C4999m.this;
            c4999m.f19242j = (c4999m.f19242j + 1) % C4999m.this.f19241i.f19169c.length;
            C4999m.this.f19243k = true;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.m$b */
    /* loaded from: classes.dex */
    static class C5001b extends Property<C4999m, Float> {
        C5001b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(C4999m c4999m) {
            return Float.valueOf(c4999m.m10051q());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C4999m c4999m, Float f) {
            c4999m.m10047u(f.floatValue());
        }
    }

    public C4999m(Context context, C5002n c5002n) {
        super(2);
        this.f19241i = c5002n;
        this.f19240h = new Interpolator[]{C1356d.m21977b(context, C2570a.f10866c), C1356d.m21977b(context, C2570a.f10867d), C1356d.m21977b(context, C2570a.f10868e), C1356d.m21977b(context, C2570a.f10869f)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public float m10051q() {
        return this.f19244l;
    }

    /* renamed from: r */
    private void m10050r() {
        if (this.f19239g == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f19238f, 0.0f, 1.0f);
            this.f19239g = ofFloat;
            ofFloat.setDuration(1800L);
            this.f19239g.setInterpolator(null);
            this.f19239g.setRepeatCount(-1);
            this.f19239g.addListener(new C5000a());
        }
    }

    /* renamed from: s */
    private void m10049s() {
        if (this.f19243k) {
            Arrays.fill(this.f19222c, C2601a.m17685a(this.f19241i.f19169c[this.f19242j], this.f19220a.getAlpha()));
            this.f19243k = false;
        }
    }

    /* renamed from: v */
    private void m10046v(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            this.f19221b[i2] = Math.max(0.0f, Math.min(1.0f, this.f19240h[i2].getInterpolation(m10099b(i, f19237e[i2], f19236d[i2]))));
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: a */
    public void mo10065a() {
        ObjectAnimator objectAnimator = this.f19239g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: c */
    public void mo10064c() {
        m10048t();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: d */
    public void mo10063d(AbstractC1351b abstractC1351b) {
        this.f19246n = abstractC1351b;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: f */
    public void mo10062f() {
        if (!this.f19220a.isVisible()) {
            mo10065a();
            return;
        }
        this.f19245m = true;
        this.f19239g.setRepeatCount(0);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: g */
    public void mo10061g() {
        m10050r();
        m10048t();
        this.f19239g.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4993i
    /* renamed from: h */
    public void mo10060h() {
        this.f19246n = null;
    }

    /* renamed from: t */
    void m10048t() {
        this.f19242j = 0;
        int m17685a = C2601a.m17685a(this.f19241i.f19169c[0], this.f19220a.getAlpha());
        int[] iArr = this.f19222c;
        iArr[0] = m17685a;
        iArr[1] = m17685a;
    }

    /* renamed from: u */
    void m10047u(float f) {
        this.f19244l = f;
        m10046v((int) (f * 1800.0f));
        m10049s();
        this.f19220a.invalidateSelf();
    }
}
