package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ChangeTransform extends Transition {

    /* renamed from: K */
    public static final String[] f5969K = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* renamed from: L */
    public static final Property<PathAnimatorMatrix, float[]> f5970L = new Property<PathAnimatorMatrix, float[]>(float[].class, "nonTranslations") { // from class: androidx.transition.ChangeTransform.1
        /* renamed from: a */
        public void set(PathAnimatorMatrix pathAnimatorMatrix, float[] fArr) {
            pathAnimatorMatrix.m36600a(fArr);
        }

        /* renamed from: a */
        public float[] get(PathAnimatorMatrix pathAnimatorMatrix) {
            return null;
        }
    };

    /* renamed from: M */
    public static final Property<PathAnimatorMatrix, PointF> f5971M = new Property<PathAnimatorMatrix, PointF>(PointF.class, "translations") { // from class: androidx.transition.ChangeTransform.2
        /* renamed from: a */
        public PointF get(PathAnimatorMatrix pathAnimatorMatrix) {
            return null;
        }

        /* renamed from: a */
        public void set(PathAnimatorMatrix pathAnimatorMatrix, PointF pointF) {
            pathAnimatorMatrix.m36601a(pointF);
        }
    };

    /* renamed from: N */
    public static final boolean f5972N;

    /* renamed from: O */
    public boolean f5973O;

    /* renamed from: P */
    public boolean f5974P;

    /* renamed from: Q */
    public Matrix f5975Q;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class GhostListener extends TransitionListenerAdapter {

        /* renamed from: a */
        public View f5983a;

        /* renamed from: b */
        public GhostView f5984b;

        public GhostListener(View view, GhostView ghostView) {
            this.f5983a = view;
            this.f5984b = ghostView;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* renamed from: a */
        public void mo7465a(@NonNull Transition transition) {
            this.f5984b.setVisibility(0);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* renamed from: c */
        public void mo7464c(@NonNull Transition transition) {
            this.f5984b.setVisibility(4);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* renamed from: d */
        public void mo7452d(@NonNull Transition transition) {
            transition.mo36476b(this);
            GhostViewUtils.m36552a(this.f5983a);
            this.f5983a.setTag(C0661R.C0664id.transition_transform, null);
            this.f5983a.setTag(C0661R.C0664id.parent_matrix, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Transforms {

        /* renamed from: a */
        public final float f5990a;

        /* renamed from: b */
        public final float f5991b;

        /* renamed from: c */
        public final float f5992c;

        /* renamed from: d */
        public final float f5993d;

        /* renamed from: e */
        public final float f5994e;

        /* renamed from: f */
        public final float f5995f;

        /* renamed from: g */
        public final float f5996g;

        /* renamed from: h */
        public final float f5997h;

        public Transforms(View view) {
            this.f5990a = view.getTranslationX();
            this.f5991b = view.getTranslationY();
            this.f5992c = ViewCompat.m39674C(view);
            this.f5993d = view.getScaleX();
            this.f5994e = view.getScaleY();
            this.f5995f = view.getRotationX();
            this.f5996g = view.getRotationY();
            this.f5997h = view.getRotation();
        }

        /* renamed from: a */
        public void m36598a(View view) {
            ChangeTransform.m36614a(view, this.f5990a, this.f5991b, this.f5992c, this.f5993d, this.f5994e, this.f5995f, this.f5996g, this.f5997h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Transforms)) {
                return false;
            }
            Transforms transforms = (Transforms) obj;
            return transforms.f5990a == this.f5990a && transforms.f5991b == this.f5991b && transforms.f5992c == this.f5992c && transforms.f5993d == this.f5993d && transforms.f5994e == this.f5994e && transforms.f5995f == this.f5995f && transforms.f5996g == this.f5996g && transforms.f5997h == this.f5997h;
        }

        public int hashCode() {
            float f = this.f5990a;
            int i = 0;
            int floatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.f5991b;
            int floatToIntBits2 = (floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.f5992c;
            int floatToIntBits3 = (floatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f5993d;
            int floatToIntBits4 = (floatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.f5994e;
            int floatToIntBits5 = (floatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f5995f;
            int floatToIntBits6 = (floatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f5996g;
            int floatToIntBits7 = (floatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f5997h;
            if (f8 != 0.0f) {
                i = Float.floatToIntBits(f8);
            }
            return floatToIntBits7 + i;
        }
    }

    static {
        f5972N = Build.VERSION.SDK_INT >= 21;
    }

    public ChangeTransform() {
        this.f5973O = true;
        this.f5974P = true;
        this.f5975Q = new Matrix();
    }

    /* renamed from: f */
    public static void m36608f(View view) {
        m36614a(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m36609d(transitionValues);
    }

    /* renamed from: b */
    public final void m36611b(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        View view = transitionValues2.f6136b;
        Matrix matrix = new Matrix((Matrix) transitionValues2.f6135a.get("android:changeTransform:parentMatrix"));
        ViewUtils.m36432c(viewGroup, matrix);
        GhostView a = GhostViewUtils.m36551a(view, viewGroup, matrix);
        if (a != null) {
            a.mo36555a((ViewGroup) transitionValues.f6135a.get("android:changeTransform:parent"), transitionValues.f6136b);
            Transition transition = this;
            while (true) {
                Transition transition2 = transition.f6100u;
                if (transition2 == null) {
                    break;
                }
                transition = transition2;
            }
            transition.mo36481a(new GhostListener(view, a));
            if (f5972N) {
                View view2 = transitionValues.f6136b;
                if (view2 != transitionValues2.f6136b) {
                    ViewUtils.m36439a(view2, 0.0f);
                }
                ViewUtils.m36439a(view, 1.0f);
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m36609d(transitionValues);
        if (!f5972N) {
            ((ViewGroup) transitionValues.f6136b.getParent()).startViewTransition(transitionValues.f6136b);
        }
    }

    /* renamed from: d */
    public final void m36609d(TransitionValues transitionValues) {
        View view = transitionValues.f6136b;
        if (view.getVisibility() != 8) {
            transitionValues.f6135a.put("android:changeTransform:parent", view.getParent());
            transitionValues.f6135a.put("android:changeTransform:transforms", new Transforms(view));
            Matrix matrix = view.getMatrix();
            transitionValues.f6135a.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
            if (this.f5974P) {
                Matrix matrix2 = new Matrix();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                ViewUtils.m36434b(viewGroup, matrix2);
                matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                transitionValues.f6135a.put("android:changeTransform:parentMatrix", matrix2);
                transitionValues.f6135a.put("android:changeTransform:intermediateMatrix", view.getTag(C0661R.C0664id.transition_transform));
                transitionValues.f6135a.put("android:changeTransform:intermediateParentMatrix", view.getTag(C0661R.C0664id.parent_matrix));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public String[] mo7447p() {
        return f5969K;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PathAnimatorMatrix {

        /* renamed from: a */
        public final Matrix f5985a = new Matrix();

        /* renamed from: b */
        public final View f5986b;

        /* renamed from: c */
        public final float[] f5987c;

        /* renamed from: d */
        public float f5988d;

        /* renamed from: e */
        public float f5989e;

        public PathAnimatorMatrix(View view, float[] fArr) {
            this.f5986b = view;
            this.f5987c = (float[]) fArr.clone();
            float[] fArr2 = this.f5987c;
            this.f5988d = fArr2[2];
            this.f5989e = fArr2[5];
            m36599b();
        }

        /* renamed from: a */
        public void m36600a(float[] fArr) {
            System.arraycopy(fArr, 0, this.f5987c, 0, fArr.length);
            m36599b();
        }

        /* renamed from: b */
        public final void m36599b() {
            float[] fArr = this.f5987c;
            fArr[2] = this.f5988d;
            fArr[5] = this.f5989e;
            this.f5985a.setValues(fArr);
            ViewUtils.m36436a(this.f5986b, this.f5985a);
        }

        /* renamed from: a */
        public void m36601a(PointF pointF) {
            this.f5988d = pointF.x;
            this.f5989e = pointF.y;
            m36599b();
        }

        /* renamed from: a */
        public Matrix m36602a() {
            return this.f5985a;
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null || !transitionValues.f6135a.containsKey("android:changeTransform:parent") || !transitionValues2.f6135a.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) transitionValues.f6135a.get("android:changeTransform:parent");
        boolean z = this.f5974P && !m36613a(viewGroup2, (ViewGroup) transitionValues2.f6135a.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) transitionValues.f6135a.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            transitionValues.f6135a.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) transitionValues.f6135a.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            transitionValues.f6135a.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z) {
            m36610b(transitionValues, transitionValues2);
        }
        ObjectAnimator a = m36612a(transitionValues, transitionValues2, z);
        if (z && a != null && this.f5973O) {
            m36611b(viewGroup, transitionValues, transitionValues2);
        } else if (!f5972N) {
            viewGroup2.endViewTransition(transitionValues.f6136b);
        }
        return a;
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5973O = true;
        this.f5974P = true;
        this.f5975Q = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6065g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f5973O = TypedArrayUtils.m40062a(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.f5974P = TypedArrayUtils.m40062a(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final void m36610b(TransitionValues transitionValues, TransitionValues transitionValues2) {
        Matrix matrix = (Matrix) transitionValues2.f6135a.get("android:changeTransform:parentMatrix");
        transitionValues2.f6136b.setTag(C0661R.C0664id.parent_matrix, matrix);
        Matrix matrix2 = this.f5975Q;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) transitionValues.f6135a.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            transitionValues.f6135a.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) transitionValues.f6135a.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    /* renamed from: a */
    public final ObjectAnimator m36612a(TransitionValues transitionValues, TransitionValues transitionValues2, final boolean z) {
        Matrix matrix = (Matrix) transitionValues.f6135a.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) transitionValues2.f6135a.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = MatrixUtils.f6034a;
        }
        if (matrix2 == null) {
            matrix2 = MatrixUtils.f6034a;
        }
        final Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        final Transforms transforms = (Transforms) transitionValues2.f6135a.get("android:changeTransform:transforms");
        final View view = transitionValues2.f6136b;
        m36608f(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        final PathAnimatorMatrix pathAnimatorMatrix = new PathAnimatorMatrix(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(pathAnimatorMatrix, PropertyValuesHolder.ofObject(f5970L, new FloatArrayEvaluator(new float[9]), fArr, fArr2), PropertyValuesHolderUtils.m36542a(f5971M, m36503h().mo19347a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeTransform.3

            /* renamed from: a */
            public boolean f5976a;

            /* renamed from: b */
            public Matrix f5977b = new Matrix();

            /* renamed from: a */
            public final void m36603a(Matrix matrix4) {
                this.f5977b.set(matrix4);
                view.setTag(C0661R.C0664id.transition_transform, this.f5977b);
                transforms.m36598a(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f5976a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f5976a) {
                    if (!z || !ChangeTransform.this.f5973O) {
                        view.setTag(C0661R.C0664id.transition_transform, null);
                        view.setTag(C0661R.C0664id.parent_matrix, null);
                    } else {
                        m36603a(matrix3);
                    }
                }
                ViewUtils.m36436a(view, (Matrix) null);
                transforms.m36598a(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                m36603a(pathAnimatorMatrix.m36602a());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                ChangeTransform.m36608f(view);
            }
        };
        ofPropertyValuesHolder.addListener(animatorListenerAdapter);
        AnimatorUtils.m36651a(ofPropertyValuesHolder, animatorListenerAdapter);
        return ofPropertyValuesHolder;
    }

    /* renamed from: a */
    public final boolean m36613a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (m36512b(viewGroup) && m36512b(viewGroup2)) {
            TransitionValues b = m36511b((View) viewGroup, true);
            if (b == null || viewGroup2 != b.f6136b) {
                return false;
            }
        } else if (viewGroup != viewGroup2) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static void m36614a(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        ViewCompat.m39625b(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }
}
