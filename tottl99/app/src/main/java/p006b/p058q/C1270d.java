package p006b.p058q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import p006b.p028g.p038l.C1132w;

/* renamed from: b.q.d */
/* loaded from: classes.dex */
public class C1270d extends AbstractC1289j0 {

    /* renamed from: b.q.d$a */
    /* loaded from: classes.dex */
    public class C1271a extends C1305n {

        /* renamed from: a */
        final /* synthetic */ View f6171a;

        C1271a(View view) {
            C1270d.this = r1;
            this.f6171a = view;
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: c */
        public void mo6402c(AbstractC1297m abstractC1297m) {
            C1267c0.m6861g(this.f6171a, 1.0f);
            C1267c0.m6855a(this.f6171a);
            abstractC1297m.mo6455P(this);
        }
    }

    /* renamed from: b.q.d$b */
    /* loaded from: classes.dex */
    public static class C1272b extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f6173a;

        /* renamed from: b */
        private boolean f6174b = false;

        C1272b(View view) {
            this.f6173a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1267c0.m6861g(this.f6173a, 1.0f);
            if (this.f6174b) {
                this.f6173a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!C1132w.m6275O(this.f6173a) || this.f6173a.getLayerType() != 0) {
                return;
            }
            this.f6174b = true;
            this.f6173a.setLayerType(2, null);
        }
    }

    public C1270d(int i) {
        mo6436n0(i);
    }

    /* renamed from: o0 */
    private Animator m6869o0(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C1267c0.m6861g(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C1267c0.f6169b, f2);
        ofFloat.addListener(new C1272b(view));
        mo6460a(new C1271a(view));
        return ofFloat;
    }

    /* renamed from: p0 */
    private static float m6870p0(C1314s c1314s, float f) {
        Float f2;
        return (c1314s == null || (f2 = (Float) c1314s.f6293a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // p006b.p058q.AbstractC1289j0, p006b.p058q.AbstractC1297m
    /* renamed from: i */
    public void mo6372i(C1314s c1314s) {
        super.mo6372i(c1314s);
        c1314s.f6293a.put("android:fade:transitionAlpha", Float.valueOf(C1267c0.m6857c(c1314s.f6294b)));
    }

    @Override // p006b.p058q.AbstractC1289j0
    /* renamed from: j0 */
    public Animator mo6415j0(ViewGroup viewGroup, View view, C1314s c1314s, C1314s c1314s2) {
        float f = 0.0f;
        float m6870p0 = m6870p0(c1314s, 0.0f);
        if (m6870p0 != 1.0f) {
            f = m6870p0;
        }
        return m6869o0(view, f, 1.0f);
    }

    @Override // p006b.p058q.AbstractC1289j0
    /* renamed from: l0 */
    public Animator mo6416l0(ViewGroup viewGroup, View view, C1314s c1314s, C1314s c1314s2) {
        C1267c0.m6859e(view);
        return m6869o0(view, m6870p0(c1314s, 1.0f), 0.0f);
    }
}
