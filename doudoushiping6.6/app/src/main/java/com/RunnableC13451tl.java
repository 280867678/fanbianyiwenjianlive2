package com;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* compiled from: ۖۖۢۖۢۢۖۖۢۢۢۢۢۢۖۢۢۢۢۢۖۖۖۢۖۢۢۖۖۢ */
/* renamed from: com.tl */
/* loaded from: classes6.dex */
public class RunnableC13451tl extends AnimationSet implements Runnable {

    /* renamed from: a */
    public final ViewGroup f47030a;

    /* renamed from: b */
    public final View f47031b;

    /* renamed from: c */
    public boolean f47032c;

    /* renamed from: d */
    public boolean f47033d;

    /* renamed from: e */
    public boolean f47034e = true;

    public RunnableC13451tl(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f47030a = viewGroup;
        this.f47031b = view;
        addAnimation(animation);
        this.f47030a.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation) {
        this.f47034e = true;
        if (this.f47032c) {
            return !this.f47033d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f47032c = true;
            ViewTreeObserver$OnPreDrawListenerC11263pf.m34082a(this.f47030a, this);
        }
        return true;
    }

    @Override // android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation, float f) {
        this.f47034e = true;
        if (this.f47032c) {
            return !this.f47033d;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.f47032c = true;
            ViewTreeObserver$OnPreDrawListenerC11263pf.m34082a(this.f47030a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f47032c || !this.f47034e) {
            this.f47030a.endViewTransition(this.f47031b);
            this.f47033d = true;
            return;
        }
        this.f47034e = false;
        this.f47030a.post(this);
    }
}
