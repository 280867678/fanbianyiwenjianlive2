package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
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

    /* renamed from: p */
    private static final String f8578p = "android:changeTransform:parent";

    /* renamed from: r */
    private static final String f8580r = "android:changeTransform:intermediateParentMatrix";

    /* renamed from: s */
    private static final String f8581s = "android:changeTransform:intermediateMatrix";

    /* renamed from: w */
    private static final boolean f8585w;

    /* renamed from: a */
    boolean f8586a;

    /* renamed from: x */
    private boolean f8587x;

    /* renamed from: y */
    private Matrix f8588y;

    /* renamed from: b */
    private static final String f8576b = "android:changeTransform:matrix";

    /* renamed from: o */
    private static final String f8577o = "android:changeTransform:transforms";

    /* renamed from: q */
    private static final String f8579q = "android:changeTransform:parentMatrix";

    /* renamed from: t */
    private static final String[] f8582t = {f8576b, f8577o, f8579q};

    /* renamed from: u */
    private static final Property<C1141b, float[]> f8583u = new Property<C1141b, float[]>(float[].class, "nonTranslations") { // from class: androidx.transition.ChangeTransform.1
        /* renamed from: a */
        public float[] get(C1141b bVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C1141b bVar, float[] fArr) {
            bVar.m35655a(fArr);
        }
    };

    /* renamed from: v */
    private static final Property<C1141b, PointF> f8584v = new Property<C1141b, PointF>(PointF.class, "translations") { // from class: androidx.transition.ChangeTransform.2
        /* renamed from: a */
        public PointF get(C1141b bVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C1141b bVar, PointF pointF) {
            bVar.m35656a(pointF);
        }
    };

    static {
        f8585w = Build.VERSION.SDK_INT >= 21;
    }

    public ChangeTransform() {
        this.f8586a = true;
        this.f8587x = true;
        this.f8588y = new Matrix();
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8586a = true;
        this.f8587x = true;
        this.f8588y = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8836g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f8586a = TypedArrayUtils.m39583a(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.f8587x = TypedArrayUtils.m39583a(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public boolean m35668b() {
        return this.f8586a;
    }

    /* renamed from: a */
    public void m35669a(boolean z) {
        this.f8586a = z;
    }

    /* renamed from: c */
    public boolean m35664c() {
        return this.f8587x;
    }

    /* renamed from: b */
    public void m35665b(boolean z) {
        this.f8587x = z;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public String[] mo35540a() {
        return f8582t;
    }

    /* renamed from: d */
    private void m35663d(TransitionValues xVar) {
        View view = xVar.f8886b;
        if (view.getVisibility() != 8) {
            xVar.f8885a.put(f8578p, view.getParent());
            xVar.f8885a.put(f8577o, new C1142c(view));
            Matrix matrix = view.getMatrix();
            xVar.f8885a.put(f8576b, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
            if (this.f8587x) {
                Matrix matrix2 = new Matrix();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                C1175aj.m35494a(viewGroup, matrix2);
                matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                xVar.f8885a.put(f8579q, matrix2);
                xVar.f8885a.put(f8581s, view.getTag(C1145R.C1147id.transition_transform));
                xVar.f8885a.put(f8580r, view.getTag(C1145R.C1147id.parent_matrix));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        m35663d(xVar);
        if (!f8585w) {
            ((ViewGroup) xVar.f8886b.getParent()).startViewTransition(xVar.f8886b);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(@NonNull TransitionValues xVar) {
        m35663d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo17226a(@NonNull ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null || xVar2 == null || !xVar.f8885a.containsKey(f8578p) || !xVar2.f8885a.containsKey(f8578p)) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) xVar.f8885a.get(f8578p);
        boolean z = this.f8587x && !m35671a(viewGroup2, (ViewGroup) xVar2.f8885a.get(f8578p));
        Matrix matrix = (Matrix) xVar.f8885a.get(f8581s);
        if (matrix != null) {
            xVar.f8885a.put(f8576b, matrix);
        }
        Matrix matrix2 = (Matrix) xVar.f8885a.get(f8580r);
        if (matrix2 != null) {
            xVar.f8885a.put(f8579q, matrix2);
        }
        if (z) {
            m35666b(xVar, xVar2);
        }
        ObjectAnimator a = m35670a(xVar, xVar2, z);
        if (z && a != null && this.f8586a) {
            m35667b(viewGroup, xVar, xVar2);
        } else if (!f8585w) {
            viewGroup2.endViewTransition(xVar.f8886b);
        }
        return a;
    }

    /* renamed from: a */
    private ObjectAnimator m35670a(TransitionValues xVar, TransitionValues xVar2, final boolean z) {
        Matrix matrix = (Matrix) xVar.f8885a.get(f8576b);
        Matrix matrix2 = (Matrix) xVar2.f8885a.get(f8576b);
        if (matrix == null) {
            matrix = MatrixUtils.f8814a;
        }
        final Matrix matrix3 = matrix2 == null ? MatrixUtils.f8814a : matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        final C1142c cVar = (C1142c) xVar2.f8885a.get(f8577o);
        final View view = xVar2.f8886b;
        m35673a(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        final C1141b bVar = new C1141b(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bVar, PropertyValuesHolder.ofObject(f8583u, new FloatArrayEvaluator(new float[9]), fArr, fArr2), PropertyValuesHolderUtils.m35423a(f8584v, m35600o().mo35595a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeTransform.3

            /* renamed from: g */
            private boolean f8595g;

            /* renamed from: h */
            private Matrix f8596h = new Matrix();

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f8595g = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f8595g) {
                    if (!z || !ChangeTransform.this.f8586a) {
                        view.setTag(C1145R.C1147id.transition_transform, null);
                        view.setTag(C1145R.C1147id.parent_matrix, null);
                    } else {
                        m35658a(matrix3);
                    }
                }
                C1175aj.m35490c(view, null);
                cVar.m35653a(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                m35658a(bVar.m35657a());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                ChangeTransform.m35673a(view);
            }

            /* renamed from: a */
            private void m35658a(Matrix matrix4) {
                this.f8596h.set(matrix4);
                view.setTag(C1145R.C1147id.transition_transform, this.f8596h);
                cVar.m35653a(view);
            }
        };
        ofPropertyValuesHolder.addListener(animatorListenerAdapter);
        AnimatorUtils.m35526a(ofPropertyValuesHolder, animatorListenerAdapter);
        return ofPropertyValuesHolder;
    }

    /* renamed from: a */
    private boolean m35671a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!m35618b((View) viewGroup) || !m35618b((View) viewGroup2)) {
            return viewGroup == viewGroup2;
        }
        TransitionValues d = m35611d(viewGroup, true);
        return d != null && viewGroup2 == d.f8886b;
    }

    /* renamed from: b */
    private void m35667b(ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        View view = xVar2.f8886b;
        Matrix matrix = new Matrix((Matrix) xVar2.f8885a.get(f8579q));
        C1175aj.m35492b(viewGroup, matrix);
        GhostViewImpl a = GhostViewUtils.m35432a(view, viewGroup, matrix);
        if (a != null) {
            a.mo35434a((ViewGroup) xVar.f8885a.get(f8578p), xVar.f8886b);
            Transition transition = this;
            while (transition.f8677k != null) {
                transition = transition.f8677k;
            }
            transition.mo35583a(new C1140a(view, a));
            if (f8585w) {
                if (xVar.f8886b != xVar2.f8886b) {
                    C1175aj.m35497a(xVar.f8886b, 0.0f);
                }
                C1175aj.m35497a(view, 1.0f);
            }
        }
    }

    /* renamed from: b */
    private void m35666b(TransitionValues xVar, TransitionValues xVar2) {
        Matrix matrix = (Matrix) xVar2.f8885a.get(f8579q);
        xVar2.f8886b.setTag(C1145R.C1147id.parent_matrix, matrix);
        Matrix matrix2 = this.f8588y;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) xVar.f8885a.get(f8576b);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            xVar.f8885a.put(f8576b, matrix3);
        }
        matrix3.postConcat((Matrix) xVar.f8885a.get(f8579q));
        matrix3.postConcat(matrix2);
    }

    /* renamed from: a */
    static void m35673a(View view) {
        m35672a(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: a */
    static void m35672a(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        ViewCompat.m38958n(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.ChangeTransform$c */
    /* loaded from: classes.dex */
    public static class C1142c {

        /* renamed from: a */
        final float f8604a;

        /* renamed from: b */
        final float f8605b;

        /* renamed from: c */
        final float f8606c;

        /* renamed from: d */
        final float f8607d;

        /* renamed from: e */
        final float f8608e;

        /* renamed from: f */
        final float f8609f;

        /* renamed from: g */
        final float f8610g;

        /* renamed from: h */
        final float f8611h;

        C1142c(View view) {
            this.f8604a = view.getTranslationX();
            this.f8605b = view.getTranslationY();
            this.f8606c = ViewCompat.m39101Q(view);
            this.f8607d = view.getScaleX();
            this.f8608e = view.getScaleY();
            this.f8609f = view.getRotationX();
            this.f8610g = view.getRotationY();
            this.f8611h = view.getRotation();
        }

        /* renamed from: a */
        public void m35653a(View view) {
            ChangeTransform.m35672a(view, this.f8604a, this.f8605b, this.f8606c, this.f8607d, this.f8608e, this.f8609f, this.f8610g, this.f8611h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1142c)) {
                return false;
            }
            C1142c cVar = (C1142c) obj;
            return cVar.f8604a == this.f8604a && cVar.f8605b == this.f8605b && cVar.f8606c == this.f8606c && cVar.f8607d == this.f8607d && cVar.f8608e == this.f8608e && cVar.f8609f == this.f8609f && cVar.f8610g == this.f8610g && cVar.f8611h == this.f8611h;
        }

        public int hashCode() {
            float f = this.f8604a;
            int i = 0;
            int floatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.f8605b;
            int floatToIntBits2 = (floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.f8606c;
            int floatToIntBits3 = (floatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f8607d;
            int floatToIntBits4 = (floatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.f8608e;
            int floatToIntBits5 = (floatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f8609f;
            int floatToIntBits6 = (floatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f8610g;
            int floatToIntBits7 = (floatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f8611h;
            if (f8 != 0.0f) {
                i = Float.floatToIntBits(f8);
            }
            return floatToIntBits7 + i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.ChangeTransform$a */
    /* loaded from: classes.dex */
    public static class C1140a extends TransitionListenerAdapter {

        /* renamed from: a */
        private View f8597a;

        /* renamed from: b */
        private GhostViewImpl f8598b;

        C1140a(View view, GhostViewImpl gVar) {
            this.f8597a = view;
            this.f8598b = gVar;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
        /* renamed from: b */
        public void mo6274b(@NonNull Transition transition) {
            transition.mo35571b(this);
            GhostViewUtils.m35433a(this.f8597a);
            this.f8597a.setTag(C1145R.C1147id.transition_transform, null);
            this.f8597a.setTag(C1145R.C1147id.parent_matrix, null);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
        /* renamed from: c */
        public void mo35399c(@NonNull Transition transition) {
            this.f8598b.setVisibility(4);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
        /* renamed from: d */
        public void mo35398d(@NonNull Transition transition) {
            this.f8598b.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.ChangeTransform$b */
    /* loaded from: classes.dex */
    public static class C1141b {

        /* renamed from: a */
        private final Matrix f8599a = new Matrix();

        /* renamed from: b */
        private final View f8600b;

        /* renamed from: c */
        private final float[] f8601c;

        /* renamed from: d */
        private float f8602d;

        /* renamed from: e */
        private float f8603e;

        C1141b(View view, float[] fArr) {
            this.f8600b = view;
            this.f8601c = (float[]) fArr.clone();
            float[] fArr2 = this.f8601c;
            this.f8602d = fArr2[2];
            this.f8603e = fArr2[5];
            m35654b();
        }

        /* renamed from: a */
        void m35655a(float[] fArr) {
            System.arraycopy(fArr, 0, this.f8601c, 0, fArr.length);
            m35654b();
        }

        /* renamed from: a */
        void m35656a(PointF pointF) {
            this.f8602d = pointF.x;
            this.f8603e = pointF.y;
            m35654b();
        }

        /* renamed from: b */
        private void m35654b() {
            float[] fArr = this.f8601c;
            fArr[2] = this.f8602d;
            fArr[5] = this.f8603e;
            this.f8599a.setValues(fArr);
            C1175aj.m35490c(this.f8600b, this.f8599a);
        }

        /* renamed from: a */
        Matrix m35657a() {
            return this.f8599a;
        }
    }
}
