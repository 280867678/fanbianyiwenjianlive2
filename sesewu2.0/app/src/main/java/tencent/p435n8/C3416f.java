package tencent.p435n8;

import android.animation.ObjectAnimator;
import android.util.Property;
import tencent.p490p1.Animatable2Compat;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.ArgbEvaluatorCompat;
import tencent.p799z0.FastOutSlowInInterpolator;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: CircularIndeterminateAnimatorDelegate.java */
/* renamed from: tencent.n8.f */
/* loaded from: classes.dex */
public final class C3416f extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* renamed from: l */
    public static final int[] f14681l = {0, 1350, 2700, 4050};

    /* renamed from: m */
    public static final int[] f14682m = {667, 2017, 3367, 4717};

    /* renamed from: n */
    public static final int[] f14683n = {IjkMediaCodecInfo.RANK_MAX, 2350, 3700, 5050};

    /* renamed from: o */
    public static final Property<C3416f, Float> f14684o = new C3417a(Float.class, "animationFraction");

    /* renamed from: p */
    public static final Property<C3416f, Float> f14685p = new C3418b(Float.class, "completeEndFraction");

    /* renamed from: d */
    public ObjectAnimator f14686d;

    /* renamed from: e */
    public ObjectAnimator f14687e;

    /* renamed from: g */
    public final BaseProgressIndicatorSpec f14689g;

    /* renamed from: i */
    public float f14691i;

    /* renamed from: j */
    public float f14692j;

    /* renamed from: h */
    public int f14690h = 0;

    /* renamed from: k */
    public Animatable2Compat f14693k = null;

    /* renamed from: f */
    public final FastOutSlowInInterpolator f14688f = new FastOutSlowInInterpolator();

    /* compiled from: CircularIndeterminateAnimatorDelegate.java */
    /* renamed from: tencent.n8.f$a */
    /* loaded from: classes.dex */
    public static class C3417a extends Property<C3416f, Float> {
        public C3417a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(C3416f fVar) {
            return Float.valueOf(fVar.f14691i);
        }

        @Override // android.util.Property
        public void set(C3416f fVar, Float f) {
            C3416f fVar2 = fVar;
            float floatValue = f.floatValue();
            fVar2.f14691i = floatValue;
            int i = (int) (5400.0f * floatValue);
            float[] fArr = fVar2.f14717b;
            float f2 = floatValue * 1520.0f;
            fArr[0] = (-20.0f) + f2;
            fArr[1] = f2;
            for (int i2 = 0; i2 < 4; i2++) {
                float b = fVar2.m6809b(i, C3416f.f14681l[i2], 667);
                float[] fArr2 = fVar2.f14717b;
                fArr2[1] = (fVar2.f14688f.getInterpolation(b) * 250.0f) + fArr2[1];
                float b2 = fVar2.m6809b(i, C3416f.f14682m[i2], 667);
                float[] fArr3 = fVar2.f14717b;
                fArr3[0] = (fVar2.f14688f.getInterpolation(b2) * 250.0f) + fArr3[0];
            }
            float[] fArr4 = fVar2.f14717b;
            fArr4[0] = ((fArr4[1] - fArr4[0]) * fVar2.f14692j) + fArr4[0];
            fArr4[0] = fArr4[0] / 360.0f;
            fArr4[1] = fArr4[1] / 360.0f;
            int i3 = 0;
            while (true) {
                if (i3 >= 4) {
                    break;
                }
                float b3 = fVar2.m6809b(i, C3416f.f14683n[i3], 333);
                if (b3 >= 0.0f && b3 <= 1.0f) {
                    int i4 = i3 + fVar2.f14690h;
                    int[] iArr = fVar2.f14689g.f14673c;
                    int length = i4 % iArr.length;
                    fVar2.f14718c[0] = ArgbEvaluatorCompat.f22485a.evaluate(fVar2.f14688f.getInterpolation(b3), Integer.valueOf(AnimatorSetCompat.m2322q(iArr[length], fVar2.f14716a.f14713j)), Integer.valueOf(AnimatorSetCompat.m2322q(fVar2.f14689g.f14673c[(length + 1) % iArr.length], fVar2.f14716a.f14713j))).intValue();
                    break;
                }
                i3++;
            }
            fVar2.f14716a.invalidateSelf();
        }
    }

    /* compiled from: CircularIndeterminateAnimatorDelegate.java */
    /* renamed from: tencent.n8.f$b */
    /* loaded from: classes.dex */
    public static class C3418b extends Property<C3416f, Float> {
        public C3418b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(C3416f fVar) {
            return Float.valueOf(fVar.f14692j);
        }

        @Override // android.util.Property
        public void set(C3416f fVar, Float f) {
            fVar.f14692j = f.floatValue();
        }
    }

    public C3416f(CircularProgressIndicatorSpec gVar) {
        super(1);
        this.f14689g = gVar;
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo6800a() {
        ObjectAnimator objectAnimator = this.f14686d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: c */
    public void mo6799c() {
        m6819h();
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: d */
    public void mo6798d(Animatable2Compat aVar) {
        this.f14693k = aVar;
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: e */
    public void mo6797e() {
        if (!this.f14687e.isRunning()) {
            if (this.f14716a.isVisible()) {
                this.f14687e.start();
            } else {
                mo6800a();
            }
        }
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: f */
    public void mo6796f() {
        if (this.f14686d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f14684o, 0.0f, 1.0f);
            this.f14686d = ofFloat;
            ofFloat.setDuration(5400L);
            this.f14686d.setInterpolator(null);
            this.f14686d.setRepeatCount(-1);
            this.f14686d.addListener(new CircularIndeterminateAnimatorDelegate(this));
        }
        if (this.f14687e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f14685p, 0.0f, 1.0f);
            this.f14687e = ofFloat2;
            ofFloat2.setDuration(333L);
            this.f14687e.setInterpolator(this.f14688f);
            this.f14687e.addListener(new C3415e(this));
        }
        m6819h();
        this.f14686d.start();
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: g */
    public void mo6795g() {
        this.f14693k = null;
    }

    /* renamed from: h */
    public void m6819h() {
        this.f14690h = 0;
        this.f14718c[0] = AnimatorSetCompat.m2322q(this.f14689g.f14673c[0], this.f14716a.f14713j);
        this.f14692j = 0.0f;
    }
}
