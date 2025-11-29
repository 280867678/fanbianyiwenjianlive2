package tencent.p435n8;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.qq.ssw6.R;
import java.util.Arrays;
import tencent.p490p1.Animatable2Compat;
import tencent.p682v7.AnimatorSetCompat;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
/* renamed from: tencent.n8.s */
/* loaded from: classes.dex */
public final class C3425s extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* renamed from: l */
    public static final int[] f14731l = {533, 567, 850, 750};

    /* renamed from: m */
    public static final int[] f14732m = {1267, IjkMediaCodecInfo.RANK_MAX, 333, 0};

    /* renamed from: n */
    public static final Property<C3425s, Float> f14733n = new C3426a(Float.class, "animationFraction");

    /* renamed from: d */
    public ObjectAnimator f14734d;

    /* renamed from: e */
    public final Interpolator[] f14735e;

    /* renamed from: f */
    public final BaseProgressIndicatorSpec f14736f;

    /* renamed from: h */
    public boolean f14738h;

    /* renamed from: i */
    public float f14739i;

    /* renamed from: j */
    public boolean f14740j;

    /* renamed from: g */
    public int f14737g = 0;

    /* renamed from: k */
    public Animatable2Compat f14741k = null;

    /* compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    /* renamed from: tencent.n8.s$a */
    /* loaded from: classes.dex */
    public static class C3426a extends Property<C3425s, Float> {
        public C3426a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(C3425s sVar) {
            return Float.valueOf(sVar.f14739i);
        }

        @Override // android.util.Property
        public void set(C3425s sVar, Float f) {
            C3425s sVar2 = sVar;
            float floatValue = f.floatValue();
            sVar2.f14739i = floatValue;
            int i = (int) (floatValue * 1800.0f);
            for (int i2 = 0; i2 < 4; i2++) {
                sVar2.f14717b[i2] = Math.max(0.0f, Math.min(1.0f, sVar2.f14735e[i2].getInterpolation(sVar2.m6809b(i, C3425s.f14732m[i2], C3425s.f14731l[i2]))));
            }
            if (sVar2.f14738h) {
                Arrays.fill(sVar2.f14718c, AnimatorSetCompat.m2322q(sVar2.f14736f.f14673c[sVar2.f14737g], sVar2.f14716a.f14713j));
                sVar2.f14738h = false;
            }
            sVar2.f14716a.invalidateSelf();
        }
    }

    public C3425s(Context context, LinearProgressIndicatorSpec tVar) {
        super(2);
        this.f14736f = tVar;
        this.f14735e = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.animator.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.animator.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.animator.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.animator.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo6800a() {
        ObjectAnimator objectAnimator = this.f14734d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: c */
    public void mo6799c() {
        m6794h();
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: d */
    public void mo6798d(Animatable2Compat aVar) {
        this.f14741k = aVar;
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: e */
    public void mo6797e() {
        if (this.f14716a.isVisible()) {
            this.f14740j = true;
            this.f14734d.setRepeatCount(0);
            return;
        }
        ObjectAnimator objectAnimator = this.f14734d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: f */
    public void mo6796f() {
        if (this.f14734d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f14733n, 0.0f, 1.0f);
            this.f14734d = ofFloat;
            ofFloat.setDuration(1800L);
            this.f14734d.setInterpolator(null);
            this.f14734d.setRepeatCount(-1);
            this.f14734d.addListener(new LinearIndeterminateDisjointAnimatorDelegate(this));
        }
        m6794h();
        this.f14734d.start();
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: g */
    public void mo6795g() {
        this.f14741k = null;
    }

    /* renamed from: h */
    public void m6794h() {
        this.f14737g = 0;
        int q = AnimatorSetCompat.m2322q(this.f14736f.f14673c[0], this.f14716a.f14713j);
        int[] iArr = this.f14718c;
        iArr[0] = q;
        iArr[1] = q;
    }
}
