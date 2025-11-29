package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* renamed from: com.google.android.material.internal.i */
/* loaded from: classes.dex */
public final class C4848i {

    /* renamed from: a */
    private final ArrayList<C4850b> f18897a = new ArrayList<>();

    /* renamed from: b */
    private C4850b f18898b = null;

    /* renamed from: c */
    ValueAnimator f18899c = null;

    /* renamed from: d */
    private final Animator.AnimatorListener f18900d = new C4849a();

    /* renamed from: com.google.android.material.internal.i$a */
    /* loaded from: classes.dex */
    class C4849a extends AnimatorListenerAdapter {
        C4849a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4848i c4848i = C4848i.this;
            if (c4848i.f18899c == animator) {
                c4848i.f18899c = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.i$b */
    /* loaded from: classes.dex */
    public static class C4850b {

        /* renamed from: a */
        final int[] f18902a;

        /* renamed from: b */
        final ValueAnimator f18903b;

        C4850b(int[] iArr, ValueAnimator valueAnimator) {
            this.f18902a = iArr;
            this.f18903b = valueAnimator;
        }
    }

    /* renamed from: b */
    private void m21680b() {
        ValueAnimator valueAnimator = this.f18899c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f18899c = null;
        }
    }

    /* renamed from: e */
    private void m21681e(C4850b c4850b) {
        ValueAnimator valueAnimator = c4850b.f18903b;
        this.f18899c = valueAnimator;
        valueAnimator.start();
    }

    /* renamed from: a */
    public void mo17560a(int[] iArr, ValueAnimator valueAnimator) {
        C4850b c4850b = new C4850b(iArr, valueAnimator);
        valueAnimator.addListener(this.f18900d);
        this.f18897a.add(c4850b);
    }

    /* renamed from: c */
    public void mo17561c() {
        ValueAnimator valueAnimator = this.f18899c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f18899c = null;
        }
    }

    /* renamed from: d */
    public void mo17562d(int[] iArr) {
        C4850b c4850b;
        int size = this.f18897a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c4850b = null;
                break;
            }
            c4850b = this.f18897a.get(i);
            if (StateSet.stateSetMatches(c4850b.f18902a, iArr)) {
                break;
            }
            i++;
        }
        C4850b c4850b2 = this.f18898b;
        if (c4850b == c4850b2) {
            return;
        }
        if (c4850b2 != null) {
            m21680b();
        }
        this.f18898b = c4850b;
        if (c4850b == null) {
            return;
        }
        m21681e(c4850b);
    }
}
