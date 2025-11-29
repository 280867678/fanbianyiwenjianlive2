package com.google.android.material.progressindicator;

import android.animation.Animator;
import androidx.annotation.NonNull;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* loaded from: classes.dex */
public abstract class IndeterminateAnimatorDelegate<T extends Animator> {

    /* renamed from: a */
    public IndeterminateDrawable f23259a;

    /* renamed from: b */
    public final float[] f23260b;

    /* renamed from: c */
    public final int[] f23261c;

    public IndeterminateAnimatorDelegate(int i) {
        this.f23260b = new float[i * 2];
        this.f23261c = new int[i];
    }

    /* renamed from: a */
    public float m20319a(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    /* renamed from: a */
    public abstract void mo20291a();

    /* renamed from: a */
    public abstract void mo20288a(@NonNull Animatable2Compat.AnimationCallback animationCallback);

    /* renamed from: a */
    public void m20318a(@NonNull IndeterminateDrawable indeterminateDrawable) {
        this.f23259a = indeterminateDrawable;
    }

    /* renamed from: b */
    public abstract void mo20284b();

    /* renamed from: c */
    public abstract void mo20281c();

    /* renamed from: d */
    public abstract void mo20279d();

    /* renamed from: e */
    public abstract void mo20277e();
}
