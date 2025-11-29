package tencent.p435n8;

import android.animation.Animator;
import tencent.p490p1.Animatable2Compat;

/* renamed from: tencent.n8.m */
/* loaded from: classes.dex */
public abstract class IndeterminateAnimatorDelegate<T extends Animator> {

    /* renamed from: a */
    public IndeterminateDrawable f14716a;

    /* renamed from: b */
    public final float[] f14717b;

    /* renamed from: c */
    public final int[] f14718c;

    public IndeterminateAnimatorDelegate(int i) {
        this.f14717b = new float[i * 2];
        this.f14718c = new int[i];
    }

    /* renamed from: a */
    public abstract void mo6800a();

    /* renamed from: b */
    public float m6809b(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    /* renamed from: c */
    public abstract void mo6799c();

    /* renamed from: d */
    public abstract void mo6798d(Animatable2Compat aVar);

    /* renamed from: e */
    public abstract void mo6797e();

    /* renamed from: f */
    public abstract void mo6796f();

    /* renamed from: g */
    public abstract void mo6795g();
}
