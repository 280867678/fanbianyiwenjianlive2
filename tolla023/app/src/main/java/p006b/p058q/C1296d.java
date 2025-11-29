package p006b.p058q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import p006b.p028g.p038l.C1158w;

/* renamed from: b.q.d */
/* loaded from: classes.dex */
public class C1296d extends AbstractC1315j0 {

    /* renamed from: b.q.d$a */
    /* loaded from: classes.dex */
    public class C1297a extends C1331n {

        /* renamed from: a */
        final /* synthetic */ View f6164a;

        C1297a(View view) {
            C1296d.this = r1;
            this.f6164a = view;
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: c */
        public void mo22006c(AbstractC1323m abstractC1323m) {
            C1293c0.m22133g(this.f6164a, 1.0f);
            C1293c0.m22139a(this.f6164a);
            abstractC1323m.mo22036P(this);
        }
    }

    /* renamed from: b.q.d$b */
    /* loaded from: classes.dex */
    public static class C1298b extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f6166a;

        /* renamed from: b */
        private boolean f6167b = false;

        C1298b(View view) {
            this.f6166a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1293c0.m22133g(this.f6166a, 1.0f);
            if (this.f6167b) {
                this.f6166a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!C1158w.m22618O(this.f6166a) || this.f6166a.getLayerType() != 0) {
                return;
            }
            this.f6167b = true;
            this.f6166a.setLayerType(2, null);
        }
    }

    public C1296d(int i) {
        m22087n0(i);
    }

    /* renamed from: o0 */
    private Animator m22125o0(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C1293c0.m22133g(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C1293c0.f6162b, f2);
        ofFloat.addListener(new C1298b(view));
        mo22031a(new C1297a(view));
        return ofFloat;
    }

    /* renamed from: p0 */
    private static float m22124p0(C1340s c1340s, float f) {
        Float f2;
        return (c1340s == null || (f2 = (Float) c1340s.f6286a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // p006b.p058q.AbstractC1315j0, p006b.p058q.AbstractC1323m
    /* renamed from: i */
    public void mo10223i(C1340s c1340s) {
        super.mo10223i(c1340s);
        c1340s.f6286a.put("android:fade:transitionAlpha", Float.valueOf(C1293c0.m22137c(c1340s.f6287b)));
    }

    @Override // p006b.p058q.AbstractC1315j0
    /* renamed from: j0 */
    public Animator mo22091j0(ViewGroup viewGroup, View view, C1340s c1340s, C1340s c1340s2) {
        float f = 0.0f;
        float m22124p0 = m22124p0(c1340s, 0.0f);
        if (m22124p0 != 1.0f) {
            f = m22124p0;
        }
        return m22125o0(view, f, 1.0f);
    }

    @Override // p006b.p058q.AbstractC1315j0
    /* renamed from: l0 */
    public Animator mo22089l0(ViewGroup viewGroup, View view, C1340s c1340s, C1340s c1340s2) {
        C1293c0.m22135e(view);
        return m22125o0(view, m22124p0(c1340s, 1.0f), 0.0f);
    }
}
