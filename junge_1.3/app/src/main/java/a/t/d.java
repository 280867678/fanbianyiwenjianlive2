package a.t;

import a.h.j.m;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class d extends i0 {

    /* loaded from: classes.dex */
    public class a extends m {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f1387a;

        public a(d dVar, View view) {
            this.f1387a = view;
        }

        @Override // a.t.j.d
        public void e(j jVar) {
            View view = this.f1387a;
            g0 g0Var = a0.f1371a;
            g0Var.e(view, 1.0f);
            g0Var.a(this.f1387a);
            jVar.v(this);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final View f1388a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1389b = false;

        public b(View view) {
            this.f1388a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a0.f1371a.e(this.f1388a, 1.0f);
            if (this.f1389b) {
                this.f1388a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f1388a;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            if (view.hasOverlappingRendering() && this.f1388a.getLayerType() == 0) {
                this.f1389b = true;
                this.f1388a.setLayerType(2, null);
            }
        }
    }

    public d(int i) {
        if ((i & (-4)) == 0) {
            this.y = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // a.t.i0
    public Animator J(ViewGroup viewGroup, View view, r rVar, r rVar2) {
        a0.f1371a.c(view);
        Float f2 = (Float) rVar.f1453a.get("android:fade:transitionAlpha");
        return K(view, f2 != null ? f2.floatValue() : 1.0f, 0.0f);
    }

    public final Animator K(View view, float f2, float f3) {
        if (f2 == f3) {
            return null;
        }
        a0.f1371a.e(view, f2);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, a0.f1372b, f3);
        ofFloat.addListener(new b(view));
        a(new a(this, view));
        return ofFloat;
    }

    @Override // a.t.j
    public void g(r rVar) {
        H(rVar);
        rVar.f1453a.put("android:fade:transitionAlpha", Float.valueOf(a0.a(rVar.f1454b)));
    }
}
