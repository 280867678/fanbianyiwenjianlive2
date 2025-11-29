package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* renamed from: android.support.design.widget.k */
/* loaded from: classes3.dex */
final class C0448k {

    /* renamed from: b */
    private final ArrayList<C0450a> f1617b = new ArrayList<>();

    /* renamed from: c */
    private C0450a f1618c = null;

    /* renamed from: a */
    ValueAnimator f1616a = null;

    /* renamed from: d */
    private final Animator.AnimatorListener f1619d = new AnimatorListenerAdapter() { // from class: android.support.design.widget.k.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C0448k.this.f1616a == animator) {
                C0448k.this.f1616a = null;
            }
        }
    };

    /* renamed from: a */
    public void m71144a(int[] iArr, ValueAnimator valueAnimator) {
        C0450a aVar = new C0450a(iArr, valueAnimator);
        valueAnimator.addListener(this.f1619d);
        this.f1617b.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71145a(int[] iArr) {
        C0450a aVar;
        int size = this.f1617b.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f1617b.get(i);
            if (StateSet.stateSetMatches(aVar.f1621a, iArr)) {
                break;
            }
            i++;
        }
        C0450a aVar2 = this.f1618c;
        if (aVar != aVar2) {
            if (aVar2 != null) {
                m71143b();
            }
            this.f1618c = aVar;
            if (aVar != null) {
                m71146a(aVar);
            }
        }
    }

    /* renamed from: a */
    private void m71146a(C0450a aVar) {
        this.f1616a = aVar.f1622b;
        this.f1616a.start();
    }

    /* renamed from: b */
    private void m71143b() {
        ValueAnimator valueAnimator = this.f1616a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f1616a = null;
        }
    }

    /* renamed from: a */
    public void m71147a() {
        ValueAnimator valueAnimator = this.f1616a;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f1616a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.design.widget.k$a */
    /* loaded from: classes3.dex */
    public static class C0450a {

        /* renamed from: a */
        final int[] f1621a;

        /* renamed from: b */
        final ValueAnimator f1622b;

        C0450a(int[] iArr, ValueAnimator valueAnimator) {
            this.f1621a = iArr;
            this.f1622b = valueAnimator;
        }
    }
}
