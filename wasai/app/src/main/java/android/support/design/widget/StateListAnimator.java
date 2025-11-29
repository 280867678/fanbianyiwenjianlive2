package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* renamed from: android.support.design.widget.m */
/* loaded from: classes.dex */
public final class StateListAnimator {

    /* renamed from: b */
    private final ArrayList<C0221a> f1499b = new ArrayList<>();

    /* renamed from: c */
    private C0221a f1500c = null;

    /* renamed from: a */
    ValueAnimator f1498a = null;

    /* renamed from: d */
    private final Animator.AnimatorListener f1501d = new AnimatorListenerAdapter() { // from class: android.support.design.widget.m.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (StateListAnimator.this.f1498a == animator) {
                StateListAnimator.this.f1498a = null;
            }
        }
    };

    /* renamed from: a */
    public void m24946a(int[] iArr, ValueAnimator valueAnimator) {
        C0221a aVar = new C0221a(iArr, valueAnimator);
        valueAnimator.addListener(this.f1501d);
        this.f1499b.add(aVar);
    }

    /* renamed from: a */
    public void m24947a(int[] iArr) {
        C0221a aVar;
        int size = this.f1499b.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f1499b.get(i);
            if (StateSet.stateSetMatches(aVar.f1503a, iArr)) {
                break;
            }
            i++;
        }
        C0221a aVar2 = this.f1500c;
        if (aVar != aVar2) {
            if (aVar2 != null) {
                m24945b();
            }
            this.f1500c = aVar;
            if (aVar != null) {
                m24948a(aVar);
            }
        }
    }

    /* renamed from: a */
    private void m24948a(C0221a aVar) {
        this.f1498a = aVar.f1504b;
        this.f1498a.start();
    }

    /* renamed from: b */
    private void m24945b() {
        ValueAnimator valueAnimator = this.f1498a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f1498a = null;
        }
    }

    /* renamed from: a */
    public void m24949a() {
        ValueAnimator valueAnimator = this.f1498a;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f1498a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateListAnimator.java */
    /* renamed from: android.support.design.widget.m$a */
    /* loaded from: classes.dex */
    public static class C0221a {

        /* renamed from: a */
        final int[] f1503a;

        /* renamed from: b */
        final ValueAnimator f1504b;

        C0221a(int[] iArr, ValueAnimator valueAnimator) {
            this.f1503a = iArr;
            this.f1504b = valueAnimator;
        }
    }
}
