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
    private static final String f7192p = "android:changeTransform:parent";

    /* renamed from: r */
    private static final String f7194r = "android:changeTransform:intermediateParentMatrix";

    /* renamed from: s */
    private static final String f7195s = "android:changeTransform:intermediateMatrix";

    /* renamed from: w */
    private static final boolean f7199w;

    /* renamed from: a */
    boolean f7200a;

    /* renamed from: x */
    private boolean f7201x;

    /* renamed from: y */
    private Matrix f7202y;

    /* renamed from: b */
    private static final String f7190b = "android:changeTransform:matrix";

    /* renamed from: o */
    private static final String f7191o = "android:changeTransform:transforms";

    /* renamed from: q */
    private static final String f7193q = "android:changeTransform:parentMatrix";

    /* renamed from: t */
    private static final String[] f7196t = {f7190b, f7191o, f7193q};

    /* renamed from: u */
    private static final Property<C0980b, float[]> f7197u = new Property<C0980b, float[]>(float[].class, "nonTranslations") { // from class: androidx.transition.ChangeTransform.1
        /* renamed from: a */
        public float[] get(C0980b bVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0980b bVar, float[] fArr) {
            bVar.m31669a(fArr);
        }
    };

    /* renamed from: v */
    private static final Property<C0980b, PointF> f7198v = new Property<C0980b, PointF>(PointF.class, "translations") { // from class: androidx.transition.ChangeTransform.2
        /* renamed from: a */
        public PointF get(C0980b bVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0980b bVar, PointF pointF) {
            bVar.m31670a(pointF);
        }
    };

    static {
        f7199w = Build.VERSION.SDK_INT >= 21;
    }

    public ChangeTransform() {
        this.f7200a = true;
        this.f7201x = true;
        this.f7202y = new Matrix();
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7200a = true;
        this.f7201x = true;
        this.f7202y = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f7450g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f7200a = TypedArrayUtils.m35793a(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.f7201x = TypedArrayUtils.m35793a(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public boolean m31682b() {
        return this.f7200a;
    }

    /* renamed from: a */
    public void m31683a(boolean z) {
        this.f7200a = z;
    }

    /* renamed from: c */
    public boolean m31678c() {
        return this.f7201x;
    }

    /* renamed from: b */
    public void m31679b(boolean z) {
        this.f7201x = z;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public String[] mo31554a() {
        return f7196t;
    }

    /* renamed from: d */
    private void m31677d(TransitionValues xVar) {
        View view = xVar.f7500b;
        if (view.getVisibility() != 8) {
            xVar.f7499a.put(f7192p, view.getParent());
            xVar.f7499a.put(f7191o, new C0981c(view));
            Matrix matrix = view.getMatrix();
            xVar.f7499a.put(f7190b, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
            if (this.f7201x) {
                Matrix matrix2 = new Matrix();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                C1014aj.m31508a(viewGroup, matrix2);
                matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                xVar.f7499a.put(f7193q, matrix2);
                xVar.f7499a.put(f7195s, view.getTag(C0984R.C0986id.transition_transform));
                xVar.f7499a.put(f7194r, view.getTag(C0984R.C0986id.parent_matrix));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        m31677d(xVar);
        if (!f7199w) {
            ((ViewGroup) xVar.f7500b.getParent()).startViewTransition(xVar.f7500b);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        m31677d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo14641a(@NonNull ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null || xVar2 == null || !xVar.f7499a.containsKey(f7192p) || !xVar2.f7499a.containsKey(f7192p)) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) xVar.f7499a.get(f7192p);
        boolean z = this.f7201x && !m31685a(viewGroup2, (ViewGroup) xVar2.f7499a.get(f7192p));
        Matrix matrix = (Matrix) xVar.f7499a.get(f7195s);
        if (matrix != null) {
            xVar.f7499a.put(f7190b, matrix);
        }
        Matrix matrix2 = (Matrix) xVar.f7499a.get(f7194r);
        if (matrix2 != null) {
            xVar.f7499a.put(f7193q, matrix2);
        }
        if (z) {
            m31680b(xVar, xVar2);
        }
        ObjectAnimator a = m31684a(xVar, xVar2, z);
        if (z && a != null && this.f7200a) {
            m31681b(viewGroup, xVar, xVar2);
        } else if (!f7199w) {
            viewGroup2.endViewTransition(xVar.f7500b);
        }
        return a;
    }

    /* renamed from: a */
    private ObjectAnimator m31684a(TransitionValues xVar, TransitionValues xVar2, final boolean z) {
        Matrix matrix = (Matrix) xVar.f7499a.get(f7190b);
        Matrix matrix2 = (Matrix) xVar2.f7499a.get(f7190b);
        if (matrix == null) {
            matrix = MatrixUtils.f7428a;
        }
        final Matrix matrix3 = matrix2 == null ? MatrixUtils.f7428a : matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        final C0981c cVar = (C0981c) xVar2.f7499a.get(f7191o);
        final View view = xVar2.f7500b;
        m31687a(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        final C0980b bVar = new C0980b(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bVar, PropertyValuesHolder.ofObject(f7197u, new FloatArrayEvaluator(new float[9]), fArr, fArr2), PropertyValuesHolderUtils.m31437a(f7198v, m31614o().mo31609a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeTransform.3

            /* renamed from: g */
            private boolean f7209g;

            /* renamed from: h */
            private Matrix f7210h = new Matrix();

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f7209g = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f7209g) {
                    if (!z || !ChangeTransform.this.f7200a) {
                        view.setTag(C0984R.C0986id.transition_transform, null);
                        view.setTag(C0984R.C0986id.parent_matrix, null);
                    } else {
                        m31672a(matrix3);
                    }
                }
                C1014aj.m31504c(view, null);
                cVar.m31667a(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                m31672a(bVar.m31671a());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                ChangeTransform.m31687a(view);
            }

            /* renamed from: a */
            private void m31672a(Matrix matrix4) {
                this.f7210h.set(matrix4);
                view.setTag(C0984R.C0986id.transition_transform, this.f7210h);
                cVar.m31667a(view);
            }
        };
        ofPropertyValuesHolder.addListener(animatorListenerAdapter);
        AnimatorUtils.m31540a(ofPropertyValuesHolder, animatorListenerAdapter);
        return ofPropertyValuesHolder;
    }

    /* renamed from: a */
    private boolean m31685a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!m31632b((View) viewGroup) || !m31632b((View) viewGroup2)) {
            return viewGroup == viewGroup2;
        }
        TransitionValues d = m31625d(viewGroup, true);
        return d != null && viewGroup2 == d.f7500b;
    }

    /* renamed from: b */
    private void m31681b(ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        View view = xVar2.f7500b;
        Matrix matrix = new Matrix((Matrix) xVar2.f7499a.get(f7193q));
        C1014aj.m31506b(viewGroup, matrix);
        GhostViewImpl a = GhostViewUtils.m31446a(view, viewGroup, matrix);
        if (a != null) {
            a.mo31448a((ViewGroup) xVar.f7499a.get(f7192p), xVar.f7500b);
            Transition transition = this;
            while (transition.f7291k != null) {
                transition = transition.f7291k;
            }
            transition.mo31597a(new C0979a(view, a));
            if (f7199w) {
                if (xVar.f7500b != xVar2.f7500b) {
                    C1014aj.m31511a(xVar.f7500b, 0.0f);
                }
                C1014aj.m31511a(view, 1.0f);
            }
        }
    }

    /* renamed from: b */
    private void m31680b(TransitionValues xVar, TransitionValues xVar2) {
        Matrix matrix = (Matrix) xVar2.f7499a.get(f7193q);
        xVar2.f7500b.setTag(C0984R.C0986id.parent_matrix, matrix);
        Matrix matrix2 = this.f7202y;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) xVar.f7499a.get(f7190b);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            xVar.f7499a.put(f7190b, matrix3);
        }
        matrix3.postConcat((Matrix) xVar.f7499a.get(f7193q));
        matrix3.postConcat(matrix2);
    }

    /* renamed from: a */
    static void m31687a(View view) {
        m31686a(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: a */
    static void m31686a(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        ViewCompat.m35196n(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.ChangeTransform$c */
    /* loaded from: classes.dex */
    public static class C0981c {

        /* renamed from: a */
        final float f7218a;

        /* renamed from: b */
        final float f7219b;

        /* renamed from: c */
        final float f7220c;

        /* renamed from: d */
        final float f7221d;

        /* renamed from: e */
        final float f7222e;

        /* renamed from: f */
        final float f7223f;

        /* renamed from: g */
        final float f7224g;

        /* renamed from: h */
        final float f7225h;

        C0981c(View view) {
            this.f7218a = view.getTranslationX();
            this.f7219b = view.getTranslationY();
            this.f7220c = ViewCompat.m35333Q(view);
            this.f7221d = view.getScaleX();
            this.f7222e = view.getScaleY();
            this.f7223f = view.getRotationX();
            this.f7224g = view.getRotationY();
            this.f7225h = view.getRotation();
        }

        /* renamed from: a */
        public void m31667a(View view) {
            ChangeTransform.m31686a(view, this.f7218a, this.f7219b, this.f7220c, this.f7221d, this.f7222e, this.f7223f, this.f7224g, this.f7225h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0981c)) {
                return false;
            }
            C0981c cVar = (C0981c) obj;
            return cVar.f7218a == this.f7218a && cVar.f7219b == this.f7219b && cVar.f7220c == this.f7220c && cVar.f7221d == this.f7221d && cVar.f7222e == this.f7222e && cVar.f7223f == this.f7223f && cVar.f7224g == this.f7224g && cVar.f7225h == this.f7225h;
        }

        public int hashCode() {
            float f = this.f7218a;
            int i = 0;
            int floatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.f7219b;
            int floatToIntBits2 = (floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.f7220c;
            int floatToIntBits3 = (floatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f7221d;
            int floatToIntBits4 = (floatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.f7222e;
            int floatToIntBits5 = (floatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f7223f;
            int floatToIntBits6 = (floatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f7224g;
            int floatToIntBits7 = (floatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f7225h;
            if (f8 != 0.0f) {
                i = Float.floatToIntBits(f8);
            }
            return floatToIntBits7 + i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.ChangeTransform$a */
    /* loaded from: classes.dex */
    public static class C0979a extends TransitionListenerAdapter {

        /* renamed from: a */
        private View f7211a;

        /* renamed from: b */
        private GhostViewImpl f7212b;

        C0979a(View view, GhostViewImpl gVar) {
            this.f7211a = view;
            this.f7212b = gVar;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
        /* renamed from: b */
        public void mo10581b(@NonNull Transition transition) {
            transition.mo31585b(this);
            GhostViewUtils.m31447a(this.f7211a);
            this.f7211a.setTag(C0984R.C0986id.transition_transform, null);
            this.f7211a.setTag(C0984R.C0986id.parent_matrix, null);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
        /* renamed from: c */
        public void mo31413c(@NonNull Transition transition) {
            this.f7212b.setVisibility(4);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
        /* renamed from: d */
        public void mo31412d(@NonNull Transition transition) {
            this.f7212b.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.ChangeTransform$b */
    /* loaded from: classes.dex */
    public static class C0980b {

        /* renamed from: a */
        private final Matrix f7213a = new Matrix();

        /* renamed from: b */
        private final View f7214b;

        /* renamed from: c */
        private final float[] f7215c;

        /* renamed from: d */
        private float f7216d;

        /* renamed from: e */
        private float f7217e;

        C0980b(View view, float[] fArr) {
            this.f7214b = view;
            this.f7215c = (float[]) fArr.clone();
            float[] fArr2 = this.f7215c;
            this.f7216d = fArr2[2];
            this.f7217e = fArr2[5];
            m31668b();
        }

        /* renamed from: a */
        void m31669a(float[] fArr) {
            System.arraycopy(fArr, 0, this.f7215c, 0, fArr.length);
            m31668b();
        }

        /* renamed from: a */
        void m31670a(PointF pointF) {
            this.f7216d = pointF.x;
            this.f7217e = pointF.y;
            m31668b();
        }

        /* renamed from: b */
        private void m31668b() {
            float[] fArr = this.f7215c;
            fArr[2] = this.f7216d;
            fArr[5] = this.f7217e;
            this.f7213a.setValues(fArr);
            C1014aj.m31504c(this.f7214b, this.f7213a);
        }

        /* renamed from: a */
        Matrix m31671a() {
            return this.f7213a;
        }
    }
}
