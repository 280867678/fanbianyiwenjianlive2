package com.niming.baseadapter.p289a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* compiled from: AlphaInAnimation.java */
/* renamed from: com.niming.baseadapter.a.a */
/* loaded from: classes2.dex */
public class C5108a implements AbstractC5109b {

    /* renamed from: a */
    private final float f28628a;

    public C5108a() {
        this(0.0f);
    }

    public C5108a(float f) {
        this.f28628a = f;
    }

    @Override // com.niming.baseadapter.p289a.AbstractC5109b
    /* renamed from: a */
    public Animator[] mo12266a(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "alpha", this.f28628a, 1.0f)};
    }
}
