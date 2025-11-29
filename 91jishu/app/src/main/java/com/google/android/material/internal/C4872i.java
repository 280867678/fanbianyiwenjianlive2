package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* renamed from: com.google.android.material.internal.i */
/* loaded from: classes.dex */
public final class C4872i {

    /* renamed from: a */
    private final ArrayList<C4874b> f18910a = new ArrayList<>();

    /* renamed from: b */
    private C4874b f18911b = null;

    /* renamed from: c */
    ValueAnimator f18912c = null;

    /* renamed from: d */
    private final Animator.AnimatorListener f18913d = new C4873a();

    /* renamed from: com.google.android.material.internal.i$a */
    /* loaded from: classes.dex */
    class C4873a extends AnimatorListenerAdapter {
        C4873a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4872i c4872i = C4872i.this;
            if (c4872i.f18912c == animator) {
                c4872i.f18912c = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.i$b */
    /* loaded from: classes.dex */
    public static class C4874b {

        /* renamed from: a */
        final int[] f18915a;

        /* renamed from: b */
        final ValueAnimator f18916b;

        C4874b(int[] iArr, ValueAnimator valueAnimator) {
            this.f18915a = iArr;
            this.f18916b = valueAnimator;
        }
    }

    /* renamed from: b */
    private void m9340b() {
        ValueAnimator valueAnimator = this.f18912c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f18912c = null;
        }
    }

    /* renamed from: e */
    private void m9337e(C4874b c4874b) {
        ValueAnimator valueAnimator = c4874b.f18916b;
        this.f18912c = valueAnimator;
        valueAnimator.start();
    }

    /* renamed from: a */
    public void m9341a(int[] iArr, ValueAnimator valueAnimator) {
        C4874b c4874b = new C4874b(iArr, valueAnimator);
        valueAnimator.addListener(this.f18913d);
        this.f18910a.add(c4874b);
    }

    /* renamed from: c */
    public void m9339c() {
        ValueAnimator valueAnimator = this.f18912c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f18912c = null;
        }
    }

    /* renamed from: d */
    public void m9338d(int[] iArr) {
        C4874b c4874b;
        int size = this.f18910a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c4874b = null;
                break;
            }
            c4874b = this.f18910a.get(i);
            if (StateSet.stateSetMatches(c4874b.f18915a, iArr)) {
                break;
            }
            i++;
        }
        C4874b c4874b2 = this.f18911b;
        if (c4874b == c4874b2) {
            return;
        }
        if (c4874b2 != null) {
            m9340b();
        }
        this.f18911b = c4874b;
        if (c4874b == null) {
            return;
        }
        m9337e(c4874b);
    }
}
