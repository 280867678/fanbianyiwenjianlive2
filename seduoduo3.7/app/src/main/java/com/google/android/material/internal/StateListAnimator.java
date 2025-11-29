package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class StateListAnimator {

    /* renamed from: a */
    public final ArrayList<Tuple> f23072a = new ArrayList<>();
    @Nullable

    /* renamed from: b */
    public Tuple f23073b = null;
    @Nullable

    /* renamed from: c */
    public ValueAnimator f23074c = null;

    /* renamed from: d */
    public final Animator.AnimatorListener f23075d = new AnimatorListenerAdapter() { // from class: com.google.android.material.internal.StateListAnimator.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StateListAnimator stateListAnimator = StateListAnimator.this;
            if (stateListAnimator.f23074c == animator) {
                stateListAnimator.f23074c = null;
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Tuple {

        /* renamed from: a */
        public final int[] f23076a;

        /* renamed from: b */
        public final ValueAnimator f23077b;

        public Tuple(int[] iArr, ValueAnimator valueAnimator) {
            this.f23076a = iArr;
            this.f23077b = valueAnimator;
        }
    }

    /* renamed from: a */
    public void m20527a(int[] iArr, ValueAnimator valueAnimator) {
        Tuple tuple = new Tuple(iArr, valueAnimator);
        valueAnimator.addListener(this.f23075d);
        this.f23072a.add(tuple);
    }

    /* renamed from: b */
    public void m20526b() {
        ValueAnimator valueAnimator = this.f23074c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f23074c = null;
        }
    }

    /* renamed from: a */
    public void m20528a(int[] iArr) {
        Tuple tuple;
        int size = this.f23072a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                tuple = null;
                break;
            }
            tuple = this.f23072a.get(i);
            if (StateSet.stateSetMatches(tuple.f23076a, iArr)) {
                break;
            }
            i++;
        }
        Tuple tuple2 = this.f23073b;
        if (tuple != tuple2) {
            if (tuple2 != null) {
                m20530a();
            }
            this.f23073b = tuple;
            if (tuple != null) {
                m20529a(tuple);
            }
        }
    }

    /* renamed from: a */
    public final void m20529a(@NonNull Tuple tuple) {
        this.f23074c = tuple.f23077b;
        this.f23074c.start();
    }

    /* renamed from: a */
    public final void m20530a() {
        ValueAnimator valueAnimator = this.f23074c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f23074c = null;
        }
    }
}
