package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.i */
/* loaded from: classes.dex */
public final class StateListAnimator {

    /* renamed from: b */
    private final ArrayList<C3945a> f22498b = new ArrayList<>();

    /* renamed from: c */
    private C3945a f22499c = null;

    /* renamed from: a */
    ValueAnimator f22497a = null;

    /* renamed from: d */
    private final Animator.AnimatorListener f22500d = new AnimatorListenerAdapter() { // from class: com.google.android.material.internal.i.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (StateListAnimator.this.f22497a == animator) {
                StateListAnimator.this.f22497a = null;
            }
        }
    };

    /* renamed from: a */
    public void m14643a(int[] iArr, ValueAnimator valueAnimator) {
        C3945a aVar = new C3945a(iArr, valueAnimator);
        valueAnimator.addListener(this.f22500d);
        this.f22498b.add(aVar);
    }

    /* renamed from: a */
    public void m14644a(int[] iArr) {
        C3945a aVar;
        int size = this.f22498b.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f22498b.get(i);
            if (StateSet.stateSetMatches(aVar.f22502a, iArr)) {
                break;
            }
            i++;
        }
        C3945a aVar2 = this.f22499c;
        if (aVar != aVar2) {
            if (aVar2 != null) {
                m14642b();
            }
            this.f22499c = aVar;
            if (aVar != null) {
                m14645a(aVar);
            }
        }
    }

    /* renamed from: a */
    private void m14645a(C3945a aVar) {
        this.f22497a = aVar.f22503b;
        this.f22497a.start();
    }

    /* renamed from: b */
    private void m14642b() {
        ValueAnimator valueAnimator = this.f22497a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f22497a = null;
        }
    }

    /* renamed from: a */
    public void m14646a() {
        ValueAnimator valueAnimator = this.f22497a;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f22497a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateListAnimator.java */
    /* renamed from: com.google.android.material.internal.i$a */
    /* loaded from: classes.dex */
    public static class C3945a {

        /* renamed from: a */
        final int[] f22502a;

        /* renamed from: b */
        final ValueAnimator f22503b;

        C3945a(int[] iArr, ValueAnimator valueAnimator) {
            this.f22502a = iArr;
            this.f22503b = valueAnimator;
        }
    }
}
