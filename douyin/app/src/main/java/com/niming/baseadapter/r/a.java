package com.niming.baseadapter.r;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* compiled from: AlphaInAnimation.java */
/* loaded from: classes2.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final float f8233a;

    public a() {
        this(0.0f);
    }

    @Override // com.niming.baseadapter.r.b
    public Animator[] a(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "alpha", this.f8233a, 1.0f)};
    }

    public a(float f) {
        this.f8233a = f;
    }
}
