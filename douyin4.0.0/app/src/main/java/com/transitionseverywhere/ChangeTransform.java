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
import com.transitionseverywhere.utils.C6898e;
import com.transitionseverywhere.utils.C6912n;

@TargetApi(21)
/* loaded from: classes2.dex */
public class ChangeTransform extends Transition {

    /* renamed from: M */
    private static final String f34464M = "android:changeTransform:intermediateParentMatrix";

    /* renamed from: N */
    private static final String f34465N = "android:changeTransform:intermediateMatrix";

    /* renamed from: P */
    private static final Property<View, Matrix> f34467P;

    /* renamed from: a */
    private static final String f34468a = "ChangeTransform";

    /* renamed from: d */
    private static final String f34471d = "android:changeTransform:parent";

    /* renamed from: Q */
    private boolean f34473Q;

    /* renamed from: R */
    private boolean f34474R;

    /* renamed from: S */
    private Matrix f34475S;

    /* renamed from: b */
    private static final String f34469b = "android:changeTransform:matrix";

    /* renamed from: c */
    private static final String f34470c = "android:changeTransform:transforms";

    /* renamed from: e */
    private static final String f34472e = "android:changeTransform:parentMatrix";

    /* renamed from: O */
    private static final String[] f34466O = {f34469b, f34470c, f34472e};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f34467P = new Property<View, Matrix>(Matrix.class, "animationMatrix") { // from class: com.transitionseverywhere.ChangeTransform.1
                /* renamed from: a */
                public Matrix get(View view) {
                    return null;
                }

                /* renamed from: a */
                public void set(View view, Matrix matrix) {
                    C6912n.m4398c(view, matrix);
                }
            };
        } else {
            f34467P = null;
        }
    }

    public ChangeTransform() {
        this.f34473Q = true;
        this.f34474R = true;
        this.f34475S = new Matrix();
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34473Q = true;
        this.f34474R = true;
        this.f34475S = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.ChangeTransform);
        this.f34473Q = obtainStyledAttributes.getBoolean(C6833R.styleable.ChangeTransform_reparentWithOverlay, true);
        this.f34474R = obtainStyledAttributes.getBoolean(C6833R.styleable.ChangeTransform_reparent, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public boolean m4738b() {
        return this.f34473Q;
    }

    /* renamed from: a */
    public void m4739a(boolean z) {
        this.f34473Q = z;
    }

    /* renamed from: c */
    public boolean m4733c() {
        return this.f34474R;
    }

    /* renamed from: b */
    public void m4734b(boolean z) {
        this.f34474R = z;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4594a() {
        return f34466O;
    }

    /* renamed from: d */
    private void m4731d(C6883n nVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            View view = nVar.f34726a;
            if (view.getVisibility() != 8) {
                nVar.f34727b.put(f34471d, view.getParent());
                nVar.f34727b.put(f34470c, new C6829b(view));
                Matrix matrix = view.getMatrix();
                nVar.f34727b.put(f34469b, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
                if (this.f34474R) {
                    Matrix matrix2 = new Matrix();
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    C6912n.m4408a(viewGroup, matrix2);
                    matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                    nVar.f34727b.put(f34472e, matrix2);
                    nVar.f34727b.put(f34465N, view.getTag(C6833R.C6834id.transitionTransform));
                    nVar.f34727b.put(f34464M, view.getTag(C6833R.C6834id.parentMatrix));
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4731d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4731d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 21 || !nVar.f34727b.containsKey(f34471d) || !nVar2.f34727b.containsKey(f34471d)) {
            return null;
        }
        boolean z = this.f34474R && !m4742a((ViewGroup) nVar.f34727b.get(f34471d), (ViewGroup) nVar2.f34727b.get(f34471d));
        Matrix matrix = (Matrix) nVar.f34727b.get(f34465N);
        if (matrix != null) {
            nVar.f34727b.put(f34469b, matrix);
        }
        Matrix matrix2 = (Matrix) nVar.f34727b.get(f34464M);
        if (matrix2 != null) {
            nVar.f34727b.put(f34472e, matrix2);
        }
        if (z) {
            m4735b(nVar, nVar2);
        }
        ObjectAnimator a = m4740a(nVar, nVar2, z);
        if (z && a != null && this.f34473Q) {
            m4736b(viewGroup, nVar, nVar2);
        }
        return a;
    }

    /* renamed from: a */
    private ObjectAnimator m4740a(C6883n nVar, C6883n nVar2, final boolean z) {
        Matrix matrix = (Matrix) nVar.f34727b.get(f34469b);
        Matrix matrix2 = (Matrix) nVar2.f34727b.get(f34469b);
        if (matrix == null) {
            matrix = C6898e.f34753a;
        }
        final Matrix matrix3 = matrix2 == null ? C6898e.f34753a : matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        final C6829b bVar = (C6829b) nVar2.f34727b.get(f34470c);
        final View view = nVar2.f34726a;
        m4730g(view);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(view, (Property<View, V>) f34467P, (TypeEvaluator) new C6898e.C6900a(), (Object[]) new Matrix[]{matrix, matrix3});
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeTransform.2

            /* renamed from: f */
            private boolean f34481f;

            /* renamed from: g */
            private Matrix f34482g = new Matrix();

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f34481f = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f34481f) {
                    if (!z || !ChangeTransform.this.f34473Q) {
                        view.setTag(C6833R.C6834id.transitionTransform, null);
                        view.setTag(C6833R.C6834id.parentMatrix, null);
                    } else {
                        m4727a(matrix3);
                    }
                }
                ChangeTransform.f34467P.set(view, null);
                bVar.m4726a(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                m4727a((Matrix) ((ValueAnimator) animator).getAnimatedValue());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                ChangeTransform.m4730g(view);
            }

            /* renamed from: a */
            private void m4727a(Matrix matrix4) {
                this.f34482g.set(matrix4);
                view.setTag(C6833R.C6834id.transitionTransform, this.f34482g);
                bVar.m4726a(view);
            }
        };
        ofObject.addListener(animatorListenerAdapter);
        ofObject.addPauseListener(animatorListenerAdapter);
        return ofObject;
    }

    /* renamed from: a */
    private boolean m4742a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!m4690b((View) viewGroup) || !m4690b((View) viewGroup2)) {
            return viewGroup == viewGroup2;
        }
        C6883n d = m4684d(viewGroup, true);
        return d != null && viewGroup2 == d.f34726a;
    }

    /* renamed from: b */
    private void m4736b(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        View view = nVar2.f34726a;
        Matrix matrix = (Matrix) nVar2.f34727b.get(f34472e);
        Matrix matrix2 = new Matrix(matrix);
        C6912n.m4401b(viewGroup, matrix2);
        Transition transition = this;
        while (transition.f34572y != null) {
            transition = transition.f34572y;
        }
        View a = C6912n.m4405a(view, viewGroup, matrix2);
        if (a != null) {
            transition.mo4652a(new C6828a(view, a, matrix));
        }
        if (nVar.f34726a != nVar2.f34726a) {
            view.setAlpha(0.0f);
        }
        view.setAlpha(1.0f);
    }

    /* renamed from: b */
    private void m4735b(C6883n nVar, C6883n nVar2) {
        Matrix matrix = (Matrix) nVar2.f34727b.get(f34472e);
        nVar2.f34726a.setTag(C6833R.C6834id.parentMatrix, matrix);
        Matrix matrix2 = this.f34475S;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) nVar.f34727b.get(f34469b);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            nVar.f34727b.put(f34469b, matrix3);
        }
        matrix3.postConcat((Matrix) nVar.f34727b.get(f34472e));
        matrix3.postConcat(matrix2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m4730g(View view) {
        m4737b(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m4737b(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        C6912n.m4411a(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeTransform$b */
    /* loaded from: classes2.dex */
    public static class C6829b {

        /* renamed from: a */
        public final float f34486a;

        /* renamed from: b */
        public final float f34487b;

        /* renamed from: c */
        public final float f34488c;

        /* renamed from: d */
        public final float f34489d;

        /* renamed from: e */
        public final float f34490e;

        /* renamed from: f */
        public final float f34491f;

        /* renamed from: g */
        public final float f34492g;

        /* renamed from: h */
        public final float f34493h;

        public C6829b(View view) {
            this.f34486a = view.getTranslationX();
            this.f34487b = view.getTranslationY();
            this.f34488c = C6912n.m4397d(view);
            this.f34489d = view.getScaleX();
            this.f34490e = view.getScaleY();
            this.f34491f = view.getRotationX();
            this.f34492g = view.getRotationY();
            this.f34493h = view.getRotation();
        }

        /* renamed from: a */
        public void m4726a(View view) {
            ChangeTransform.m4737b(view, this.f34486a, this.f34487b, this.f34488c, this.f34489d, this.f34490e, this.f34491f, this.f34492g, this.f34493h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C6829b)) {
                return false;
            }
            C6829b bVar = (C6829b) obj;
            return bVar.f34486a == this.f34486a && bVar.f34487b == this.f34487b && bVar.f34488c == this.f34488c && bVar.f34489d == this.f34489d && bVar.f34490e == this.f34490e && bVar.f34491f == this.f34491f && bVar.f34492g == this.f34492g && bVar.f34493h == this.f34493h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeTransform$a */
    /* loaded from: classes2.dex */
    public static class C6828a extends Transition.C6852e {

        /* renamed from: a */
        private View f34483a;

        /* renamed from: b */
        private View f34484b;

        /* renamed from: c */
        private Matrix f34485c;

        public C6828a(View view, View view2, Matrix matrix) {
            this.f34483a = view;
            this.f34484b = view2;
            this.f34485c = matrix;
        }

        @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: b */
        public void mo4499b(Transition transition) {
            transition.mo4639b(this);
            C6912n.m4396e(this.f34483a);
            this.f34483a.setTag(C6833R.C6834id.transitionTransform, null);
            this.f34483a.setTag(C6833R.C6834id.parentMatrix, null);
        }

        @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: c */
        public void mo4498c(Transition transition) {
            this.f34484b.setVisibility(4);
        }

        @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: d */
        public void mo4497d(Transition transition) {
            this.f34484b.setVisibility(0);
        }
    }
}
