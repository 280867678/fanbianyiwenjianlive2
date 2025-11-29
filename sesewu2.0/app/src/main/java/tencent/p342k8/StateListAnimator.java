package tencent.p342k8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* renamed from: tencent.k8.g */
/* loaded from: classes.dex */
public final class StateListAnimator {

    /* renamed from: a */
    public final ArrayList<C2866b> f12708a = new ArrayList<>();

    /* renamed from: b */
    public C2866b f12709b = null;

    /* renamed from: c */
    public ValueAnimator f12710c = null;

    /* renamed from: d */
    public final Animator.AnimatorListener f12711d = new C2865a();

    /* compiled from: StateListAnimator.java */
    /* renamed from: tencent.k8.g$a */
    /* loaded from: classes.dex */
    public class C2865a extends AnimatorListenerAdapter {
        public C2865a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StateListAnimator gVar = StateListAnimator.this;
            if (gVar.f12710c == animator) {
                gVar.f12710c = null;
            }
        }
    }

    /* compiled from: StateListAnimator.java */
    /* renamed from: tencent.k8.g$b */
    /* loaded from: classes.dex */
    public static class C2866b {

        /* renamed from: a */
        public final int[] f12712a;

        /* renamed from: b */
        public final ValueAnimator f12713b;

        public C2866b(int[] iArr, ValueAnimator valueAnimator) {
            this.f12712a = iArr;
            this.f12713b = valueAnimator;
        }
    }

    /* renamed from: a */
    public void m7408a(int[] iArr, ValueAnimator valueAnimator) {
        C2866b bVar = new C2866b(iArr, valueAnimator);
        valueAnimator.addListener(this.f12711d);
        this.f12708a.add(bVar);
    }
}
