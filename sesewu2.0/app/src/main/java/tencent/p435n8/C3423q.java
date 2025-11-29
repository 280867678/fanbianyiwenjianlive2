package tencent.p435n8;

import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.Arrays;
import tencent.p490p1.Animatable2Compat;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p799z0.FastOutSlowInInterpolator;

/* compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
/* renamed from: tencent.n8.q */
/* loaded from: classes.dex */
public final class C3423q extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* renamed from: j */
    public static final Property<C3423q, Float> f14724j = new C3424a(Float.class, "animationFraction");

    /* renamed from: d */
    public ObjectAnimator f14725d;

    /* renamed from: f */
    public final BaseProgressIndicatorSpec f14727f;

    /* renamed from: h */
    public boolean f14729h;

    /* renamed from: i */
    public float f14730i;

    /* renamed from: g */
    public int f14728g = 1;

    /* renamed from: e */
    public FastOutSlowInInterpolator f14726e = new FastOutSlowInInterpolator();

    /* compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    /* renamed from: tencent.n8.q$a */
    /* loaded from: classes.dex */
    public static class C3424a extends Property<C3423q, Float> {
        public C3424a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(C3423q qVar) {
            return Float.valueOf(qVar.f14730i);
        }

        @Override // android.util.Property
        public void set(C3423q qVar, Float f) {
            C3423q qVar2 = qVar;
            float floatValue = f.floatValue();
            qVar2.f14730i = floatValue;
            qVar2.f14717b[0] = 0.0f;
            float b = qVar2.m6809b((int) (floatValue * 333.0f), 0, 667);
            float[] fArr = qVar2.f14717b;
            float interpolation = qVar2.f14726e.getInterpolation(b);
            fArr[2] = interpolation;
            fArr[1] = interpolation;
            float[] fArr2 = qVar2.f14717b;
            float interpolation2 = qVar2.f14726e.getInterpolation(b + 0.49925038f);
            fArr2[4] = interpolation2;
            fArr2[3] = interpolation2;
            float[] fArr3 = qVar2.f14717b;
            fArr3[5] = 1.0f;
            if (qVar2.f14729h && fArr3[3] < 1.0f) {
                int[] iArr = qVar2.f14718c;
                iArr[2] = iArr[1];
                iArr[1] = iArr[0];
                iArr[0] = AnimatorSetCompat.m2322q(qVar2.f14727f.f14673c[qVar2.f14728g], qVar2.f14716a.f14713j);
                qVar2.f14729h = false;
            }
            qVar2.f14716a.invalidateSelf();
        }
    }

    public C3423q(LinearProgressIndicatorSpec tVar) {
        super(3);
        this.f14727f = tVar;
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo6800a() {
        ObjectAnimator objectAnimator = this.f14725d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: c */
    public void mo6799c() {
        m6801h();
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: d */
    public void mo6798d(Animatable2Compat aVar) {
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: e */
    public void mo6797e() {
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: f */
    public void mo6796f() {
        if (this.f14725d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f14724j, 0.0f, 1.0f);
            this.f14725d = ofFloat;
            ofFloat.setDuration(333L);
            this.f14725d.setInterpolator(null);
            this.f14725d.setRepeatCount(-1);
            this.f14725d.addListener(new LinearIndeterminateContiguousAnimatorDelegate(this));
        }
        m6801h();
        this.f14725d.start();
    }

    @Override // tencent.p435n8.IndeterminateAnimatorDelegate
    /* renamed from: g */
    public void mo6795g() {
    }

    /* renamed from: h */
    public void m6801h() {
        this.f14729h = true;
        this.f14728g = 1;
        Arrays.fill(this.f14718c, AnimatorSetCompat.m2322q(this.f14727f.f14673c[0], this.f14716a.f14713j));
    }
}
