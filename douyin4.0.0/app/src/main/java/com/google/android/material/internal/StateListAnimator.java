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
    private final ArrayList<C4308a> f24524b = new ArrayList<>();

    /* renamed from: c */
    private C4308a f24525c = null;

    /* renamed from: a */
    ValueAnimator f24523a = null;

    /* renamed from: d */
    private final Animator.AnimatorListener f24526d = new AnimatorListenerAdapter() { // from class: com.google.android.material.internal.i.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (StateListAnimator.this.f24523a == animator) {
                StateListAnimator.this.f24523a = null;
            }
        }
    };

    /* renamed from: a */
    public void m17228a(int[] iArr, ValueAnimator valueAnimator) {
        C4308a aVar = new C4308a(iArr, valueAnimator);
        valueAnimator.addListener(this.f24526d);
        this.f24524b.add(aVar);
    }

    /* renamed from: a */
    public void m17229a(int[] iArr) {
        C4308a aVar;
        int size = this.f24524b.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f24524b.get(i);
            if (StateSet.stateSetMatches(aVar.f24528a, iArr)) {
                break;
            }
            i++;
        }
        C4308a aVar2 = this.f24525c;
        if (aVar != aVar2) {
            if (aVar2 != null) {
                m17227b();
            }
            this.f24525c = aVar;
            if (aVar != null) {
                m17230a(aVar);
            }
        }
    }

    /* renamed from: a */
    private void m17230a(C4308a aVar) {
        this.f24523a = aVar.f24529b;
        this.f24523a.start();
    }

    /* renamed from: b */
    private void m17227b() {
        ValueAnimator valueAnimator = this.f24523a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f24523a = null;
        }
    }

    /* renamed from: a */
    public void m17231a() {
        ValueAnimator valueAnimator = this.f24523a;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f24523a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateListAnimator.java */
    /* renamed from: com.google.android.material.internal.i$a */
    /* loaded from: classes.dex */
    public static class C4308a {

        /* renamed from: a */
        final int[] f24528a;

        /* renamed from: b */
        final ValueAnimator f24529b;

        C4308a(int[] iArr, ValueAnimator valueAnimator) {
            this.f24528a = iArr;
            this.f24529b = valueAnimator;
        }
    }
}
