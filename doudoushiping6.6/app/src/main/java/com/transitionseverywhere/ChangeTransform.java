package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C15907e;
import com.transitionseverywhere.utils.C15927n;

@TargetApi(21)
/* loaded from: classes5.dex */
public class ChangeTransform extends Transition {

    /* renamed from: M */
    private static final String f49135M = "android:changeTransform:intermediateParentMatrix";

    /* renamed from: N */
    private static final String f49136N = "android:changeTransform:intermediateMatrix";

    /* renamed from: P */
    private static final Property<View, Matrix> f49138P;

    /* renamed from: a */
    private static final String f49139a = "ChangeTransform";

    /* renamed from: d */
    private static final String f49142d = "android:changeTransform:parent";

    /* renamed from: Q */
    private boolean f49144Q;

    /* renamed from: R */
    private boolean f49145R;

    /* renamed from: S */
    private Matrix f49146S;

    /* renamed from: b */
    private static final String f49140b = "android:changeTransform:matrix";

    /* renamed from: c */
    private static final String f49141c = "android:changeTransform:transforms";

    /* renamed from: e */
    private static final String f49143e = "android:changeTransform:parentMatrix";

    /* renamed from: O */
    private static final String[] f49137O = {f49140b, f49141c, f49143e};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f49138P = new Property<View, Matrix>(Matrix.class, "animationMatrix") { // from class: com.transitionseverywhere.ChangeTransform.1
                /* renamed from: a */
                public Matrix get(View view) {
                    return null;
                }

                /* renamed from: a */
                public void set(View view, Matrix matrix) {
                    C15927n.m24800c(view, matrix);
                }
            };
        } else {
            f49138P = null;
        }
    }

    public ChangeTransform() {
        this.f49144Q = true;
        this.f49145R = true;
        this.f49146S = new Matrix();
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49144Q = true;
        this.f49145R = true;
        this.f49146S = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.ChangeTransform);
        this.f49144Q = obtainStyledAttributes.getBoolean(C15837R.styleable.ChangeTransform_reparentWithOverlay, true);
        this.f49145R = obtainStyledAttributes.getBoolean(C15837R.styleable.ChangeTransform_reparent, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public boolean m25139b() {
        return this.f49144Q;
    }

    /* renamed from: a */
    public void m25140a(boolean z) {
        this.f49144Q = z;
    }

    /* renamed from: c */
    public boolean m25134c() {
        return this.f49145R;
    }

    /* renamed from: b */
    public void m25135b(boolean z) {
        this.f49145R = z;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo24996a() {
        return f49137O;
    }

    /* renamed from: d */
    private void m25132d(C15891n nVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            View view = nVar.f49397a;
            if (view.getVisibility() != 8) {
                nVar.f49398b.put(f49142d, view.getParent());
                nVar.f49398b.put(f49141c, new C15833b(view));
                Matrix matrix = view.getMatrix();
                nVar.f49398b.put(f49140b, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
                if (this.f49145R) {
                    Matrix matrix2 = new Matrix();
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    C15927n.m24810a(viewGroup, matrix2);
                    matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                    nVar.f49398b.put(f49143e, matrix2);
                    nVar.f49398b.put(f49136N, view.getTag(C15837R.C15838id.transitionTransform));
                    nVar.f49398b.put(f49135M, view.getTag(C15837R.C15838id.parentMatrix));
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m25132d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m25132d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 21 || !nVar.f49398b.containsKey(f49142d) || !nVar2.f49398b.containsKey(f49142d)) {
            return null;
        }
        boolean z = this.f49145R && !m25143a((ViewGroup) nVar.f49398b.get(f49142d), (ViewGroup) nVar2.f49398b.get(f49142d));
        Matrix matrix = (Matrix) nVar.f49398b.get(f49136N);
        if (matrix != null) {
            nVar.f49398b.put(f49140b, matrix);
        }
        Matrix matrix2 = (Matrix) nVar.f49398b.get(f49135M);
        if (matrix2 != null) {
            nVar.f49398b.put(f49143e, matrix2);
        }
        if (z) {
            m25136b(nVar, nVar2);
        }
        ObjectAnimator a = m25141a(nVar, nVar2, z);
        if (z && a != null && this.f49144Q) {
            m25137b(viewGroup, nVar, nVar2);
        }
        return a;
    }

    /* renamed from: a */
    private ObjectAnimator m25141a(C15891n nVar, C15891n nVar2, final boolean z) {
        Matrix matrix = (Matrix) nVar.f49398b.get(f49140b);
        Matrix matrix2 = (Matrix) nVar2.f49398b.get(f49140b);
        if (matrix == null) {
            matrix = C15907e.f49424a;
        }
        if (matrix2 == null) {
            matrix2 = C15907e.f49424a;
        }
        final Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        final C15833b bVar = (C15833b) nVar2.f49398b.get(f49141c);
        final View view = nVar2.f49397a;
        m25131f(view);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(view, (Property<View, V>) f49138P, (TypeEvaluator) new C15907e.C15909a(), (Object[]) new Matrix[]{matrix, matrix3});
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeTransform.2

            /* renamed from: f */
            private boolean f49152f;

            /* renamed from: g */
            private Matrix f49153g = new Matrix();

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f49152f = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f49152f) {
                    if (!z || !ChangeTransform.this.f49144Q) {
                        view.setTag(C15837R.C15838id.transitionTransform, null);
                        view.setTag(C15837R.C15838id.parentMatrix, null);
                    } else {
                        m25128a(matrix3);
                    }
                }
                ChangeTransform.f49138P.set(view, null);
                bVar.m25127a(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                m25128a((Matrix) ((ValueAnimator) animator).getAnimatedValue());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                ChangeTransform.m25131f(view);
            }

            /* renamed from: a */
            private void m25128a(Matrix matrix4) {
                this.f49153g.set(matrix4);
                view.setTag(C15837R.C15838id.transitionTransform, this.f49153g);
                bVar.m25127a(view);
            }
        };
        ofObject.addListener(animatorListenerAdapter);
        ofObject.addPauseListener(animatorListenerAdapter);
        return ofObject;
    }

    /* renamed from: a */
    private boolean m25143a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (m25090b((View) viewGroup) && m25090b((View) viewGroup2)) {
            C15891n d = m25085d(viewGroup, true);
            if (d == null || viewGroup2 != d.f49397a) {
                return false;
            }
        } else if (viewGroup != viewGroup2) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    private void m25137b(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        View view = nVar2.f49397a;
        Matrix matrix = (Matrix) nVar2.f49398b.get(f49143e);
        Matrix matrix2 = new Matrix(matrix);
        C15927n.m24803b(viewGroup, matrix2);
        Transition transition = this;
        while (transition.f49243y != null) {
            transition = transition.f49243y;
        }
        View a = C15927n.m24807a(view, viewGroup, matrix2);
        if (a != null) {
            transition.mo25053a(new C15832a(view, a, matrix));
        }
        if (nVar.f49397a != nVar2.f49397a) {
            view.setAlpha(0.0f);
        }
        view.setAlpha(1.0f);
    }

    /* renamed from: b */
    private void m25136b(C15891n nVar, C15891n nVar2) {
        Matrix matrix = (Matrix) nVar2.f49398b.get(f49143e);
        nVar2.f49397a.setTag(C15837R.C15838id.parentMatrix, matrix);
        Matrix matrix2 = this.f49146S;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) nVar.f49398b.get(f49140b);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            nVar.f49398b.put(f49140b, matrix3);
        }
        matrix3.postConcat((Matrix) nVar.f49398b.get(f49143e));
        matrix3.postConcat(matrix2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m25131f(View view) {
        m25138b(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m25138b(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        C15927n.m24813a(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeTransform$b */
    /* loaded from: classes5.dex */
    public static class C15833b {

        /* renamed from: a */
        public final float f49157a;

        /* renamed from: b */
        public final float f49158b;

        /* renamed from: c */
        public final float f49159c;

        /* renamed from: d */
        public final float f49160d;

        /* renamed from: e */
        public final float f49161e;

        /* renamed from: f */
        public final float f49162f;

        /* renamed from: g */
        public final float f49163g;

        /* renamed from: h */
        public final float f49164h;

        public C15833b(View view) {
            this.f49157a = view.getTranslationX();
            this.f49158b = view.getTranslationY();
            this.f49159c = C15927n.m24799d(view);
            this.f49160d = view.getScaleX();
            this.f49161e = view.getScaleY();
            this.f49162f = view.getRotationX();
            this.f49163g = view.getRotationY();
            this.f49164h = view.getRotation();
        }

        /* renamed from: a */
        public void m25127a(View view) {
            ChangeTransform.m25138b(view, this.f49157a, this.f49158b, this.f49159c, this.f49160d, this.f49161e, this.f49162f, this.f49163g, this.f49164h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C15833b)) {
                return false;
            }
            C15833b bVar = (C15833b) obj;
            return bVar.f49157a == this.f49157a && bVar.f49158b == this.f49158b && bVar.f49159c == this.f49159c && bVar.f49160d == this.f49160d && bVar.f49161e == this.f49161e && bVar.f49162f == this.f49162f && bVar.f49163g == this.f49163g && bVar.f49164h == this.f49164h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeTransform$a */
    /* loaded from: classes5.dex */
    public static class C15832a extends Transition.C15857e {

        /* renamed from: a */
        private View f49154a;

        /* renamed from: b */
        private View f49155b;

        /* renamed from: c */
        private Matrix f49156c;

        public C15832a(View view, View view2, Matrix matrix) {
            this.f49154a = view;
            this.f49155b = view2;
            this.f49156c = matrix;
        }

        @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: b */
        public void mo24901b(Transition transition) {
            transition.mo25040b(this);
            C15927n.m24798e(this.f49154a);
            this.f49154a.setTag(C15837R.C15838id.transitionTransform, null);
            this.f49154a.setTag(C15837R.C15838id.parentMatrix, null);
        }

        @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: c */
        public void mo24900c(Transition transition) {
            this.f49155b.setVisibility(4);
        }

        @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: d */
        public void mo24899d(Transition transition) {
            this.f49155b.setVisibility(0);
        }
    }
}
