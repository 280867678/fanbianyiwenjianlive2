package p006b.p058q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import p006b.p028g.p038l.C1150w;

/* renamed from: b.q.d */
/* loaded from: classes.dex */
public class C1288d extends AbstractC1307j0 {

    /* renamed from: b.q.d$a */
    /* loaded from: classes.dex */
    public class C1289a extends C1323n {

        /* renamed from: a */
        final /* synthetic */ View f6177a;

        C1289a(View view) {
            C1288d.this = r1;
            this.f6177a = view;
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: c */
        public void mo20961c(AbstractC1315m abstractC1315m) {
            C1285c0.m21088g(this.f6177a, 1.0f);
            C1285c0.m21094a(this.f6177a);
            abstractC1315m.mo20991P(this);
        }
    }

    /* renamed from: b.q.d$b */
    /* loaded from: classes.dex */
    public static class C1290b extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f6179a;

        /* renamed from: b */
        private boolean f6180b = false;

        C1290b(View view) {
            this.f6179a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1285c0.m21088g(this.f6179a, 1.0f);
            if (this.f6180b) {
                this.f6179a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!C1150w.m21573O(this.f6179a) || this.f6179a.getLayerType() != 0) {
                return;
            }
            this.f6180b = true;
            this.f6179a.setLayerType(2, null);
        }
    }

    public C1288d(int i) {
        m21042n0(i);
    }

    /* renamed from: o0 */
    private Animator m21080o0(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C1285c0.m21088g(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C1285c0.f6175b, f2);
        ofFloat.addListener(new C1290b(view));
        mo20986a(new C1289a(view));
        return ofFloat;
    }

    /* renamed from: p0 */
    private static float m21079p0(C1332s c1332s, float f) {
        Float f2;
        return (c1332s == null || (f2 = (Float) c1332s.f6299a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // p006b.p058q.AbstractC1307j0, p006b.p058q.AbstractC1315m
    /* renamed from: i */
    public void mo9313i(C1332s c1332s) {
        super.mo9313i(c1332s);
        c1332s.f6299a.put("android:fade:transitionAlpha", Float.valueOf(C1285c0.m21092c(c1332s.f6300b)));
    }

    @Override // p006b.p058q.AbstractC1307j0
    /* renamed from: j0 */
    public Animator mo21046j0(ViewGroup viewGroup, View view, C1332s c1332s, C1332s c1332s2) {
        float f = 0.0f;
        float m21079p0 = m21079p0(c1332s, 0.0f);
        if (m21079p0 != 1.0f) {
            f = m21079p0;
        }
        return m21080o0(view, f, 1.0f);
    }

    @Override // p006b.p058q.AbstractC1307j0
    /* renamed from: l0 */
    public Animator mo21044l0(ViewGroup viewGroup, View view, C1332s c1332s, C1332s c1332s2) {
        C1285c0.m21090e(view);
        return m21080o0(view, m21079p0(c1332s, 1.0f), 0.0f);
    }
}
