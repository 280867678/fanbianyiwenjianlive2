package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* compiled from: StateListAnimator.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f6923a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private b f6924b = null;

    /* renamed from: c  reason: collision with root package name */
    ValueAnimator f6925c = null;

    /* renamed from: d  reason: collision with root package name */
    private final Animator.AnimatorListener f6926d = new a();

    /* compiled from: StateListAnimator.java */
    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i iVar = i.this;
            if (iVar.f6925c == animator) {
                iVar.f6925c = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateListAnimator.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final int[] f6927a;

        /* renamed from: b  reason: collision with root package name */
        final ValueAnimator f6928b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f6927a = iArr;
            this.f6928b = valueAnimator;
        }
    }

    private void b() {
        ValueAnimator valueAnimator = this.f6925c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f6925c = null;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f6926d);
        this.f6923a.add(bVar);
    }

    public void a(int[] iArr) {
        b bVar;
        int size = this.f6923a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bVar = null;
                break;
            }
            bVar = this.f6923a.get(i);
            if (StateSet.stateSetMatches(bVar.f6927a, iArr)) {
                break;
            }
            i++;
        }
        b bVar2 = this.f6924b;
        if (bVar != bVar2) {
            if (bVar2 != null) {
                b();
            }
            this.f6924b = bVar;
            if (bVar != null) {
                a(bVar);
            }
        }
    }

    private void a(b bVar) {
        this.f6925c = bVar.f6928b;
        this.f6925c.start();
    }

    public void a() {
        ValueAnimator valueAnimator = this.f6925c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f6925c = null;
        }
    }
}
