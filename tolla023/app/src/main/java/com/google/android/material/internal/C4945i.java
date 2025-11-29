package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* renamed from: com.google.android.material.internal.i */
/* loaded from: classes.dex */
public final class C4945i {

    /* renamed from: a */
    private final ArrayList<C4947b> f19083a = new ArrayList<>();

    /* renamed from: b */
    private C4947b f19084b = null;

    /* renamed from: c */
    ValueAnimator f19085c = null;

    /* renamed from: d */
    private final Animator.AnimatorListener f19086d = new C4946a();

    /* renamed from: com.google.android.material.internal.i$a */
    /* loaded from: classes.dex */
    class C4946a extends AnimatorListenerAdapter {
        C4946a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4945i c4945i = C4945i.this;
            if (c4945i.f19085c == animator) {
                c4945i.f19085c = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.i$b */
    /* loaded from: classes.dex */
    public static class C4947b {

        /* renamed from: a */
        final int[] f19088a;

        /* renamed from: b */
        final ValueAnimator f19089b;

        C4947b(int[] iArr, ValueAnimator valueAnimator) {
            this.f19088a = iArr;
            this.f19089b = valueAnimator;
        }
    }

    /* renamed from: b */
    private void m10250b() {
        ValueAnimator valueAnimator = this.f19085c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f19085c = null;
        }
    }

    /* renamed from: e */
    private void m10247e(C4947b c4947b) {
        ValueAnimator valueAnimator = c4947b.f19089b;
        this.f19085c = valueAnimator;
        valueAnimator.start();
    }

    /* renamed from: a */
    public void m10251a(int[] iArr, ValueAnimator valueAnimator) {
        C4947b c4947b = new C4947b(iArr, valueAnimator);
        valueAnimator.addListener(this.f19086d);
        this.f19083a.add(c4947b);
    }

    /* renamed from: c */
    public void m10249c() {
        ValueAnimator valueAnimator = this.f19085c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f19085c = null;
        }
    }

    /* renamed from: d */
    public void m10248d(int[] iArr) {
        C4947b c4947b;
        int size = this.f19083a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c4947b = null;
                break;
            }
            c4947b = this.f19083a.get(i);
            if (StateSet.stateSetMatches(c4947b.f19088a, iArr)) {
                break;
            }
            i++;
        }
        C4947b c4947b2 = this.f19084b;
        if (c4947b == c4947b2) {
            return;
        }
        if (c4947b2 != null) {
            m10250b();
        }
        this.f19084b = c4947b;
        if (c4947b == null) {
            return;
        }
        m10247e(c4947b);
    }
}
