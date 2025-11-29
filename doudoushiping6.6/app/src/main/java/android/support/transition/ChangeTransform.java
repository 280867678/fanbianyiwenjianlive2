package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public class ChangeTransform extends Transition {

    /* renamed from: n */
    private static final String f2410n = "android:changeTransform:parent";

    /* renamed from: p */
    private static final String f2412p = "android:changeTransform:intermediateParentMatrix";

    /* renamed from: q */
    private static final String f2413q = "android:changeTransform:intermediateMatrix";

    /* renamed from: u */
    private static final boolean f2417u;

    /* renamed from: v */
    private boolean f2418v;

    /* renamed from: w */
    private boolean f2419w;

    /* renamed from: x */
    private Matrix f2420x;

    /* renamed from: a */
    private static final String f2408a = "android:changeTransform:matrix";

    /* renamed from: b */
    private static final String f2409b = "android:changeTransform:transforms";

    /* renamed from: o */
    private static final String f2411o = "android:changeTransform:parentMatrix";

    /* renamed from: r */
    private static final String[] f2414r = {f2408a, f2409b, f2411o};

    /* renamed from: s */
    private static final Property<C0558b, float[]> f2415s = new Property<C0558b, float[]>(float[].class, "nonTranslations") { // from class: android.support.transition.ChangeTransform.1
        /* renamed from: a */
        public float[] get(C0558b bVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0558b bVar, float[] fArr) {
            bVar.m70818a(fArr);
        }
    };

    /* renamed from: t */
    private static final Property<C0558b, PointF> f2416t = new Property<C0558b, PointF>(PointF.class, "translations") { // from class: android.support.transition.ChangeTransform.2
        /* renamed from: a */
        public PointF get(C0558b bVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0558b bVar, PointF pointF) {
            bVar.m70819a(pointF);
        }
    };

    static {
        f2417u = Build.VERSION.SDK_INT >= 21;
    }

    public ChangeTransform() {
        this.f2418v = true;
        this.f2419w = true;
        this.f2420x = new Matrix();
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2418v = true;
        this.f2419w = true;
        this.f2420x = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2596g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f2418v = TypedArrayUtils.getNamedBoolean(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.f2419w = TypedArrayUtils.getNamedBoolean(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public boolean m70833b() {
        return this.f2418v;
    }

    /* renamed from: a */
    public void m70834a(boolean z) {
        this.f2418v = z;
    }

    /* renamed from: c */
    public boolean m70828c() {
        return this.f2419w;
    }

    /* renamed from: b */
    public void m70829b(boolean z) {
        this.f2419w = z;
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public String[] mo70681a() {
        return f2414r;
    }

    /* renamed from: d */
    private void m70827d(C0618ah ahVar) {
        View view = ahVar.f2643b;
        if (view.getVisibility() != 8) {
            ahVar.f2642a.put(f2410n, view.getParent());
            ahVar.f2642a.put(f2409b, new C0559c(view));
            Matrix matrix = view.getMatrix();
            ahVar.f2642a.put(f2408a, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
            if (this.f2419w) {
                Matrix matrix2 = new Matrix();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                C0633at.m70608a(viewGroup, matrix2);
                matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                ahVar.f2642a.put(f2411o, matrix2);
                ahVar.f2642a.put(f2413q, view.getTag(C0568R.C0570id.transition_transform));
                ahVar.f2642a.put(f2412p, view.getTag(C0568R.C0570id.parent_matrix));
            }
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        m70827d(ahVar);
        if (!f2417u) {
            ((ViewGroup) ahVar.f2643b.getParent()).startViewTransition(ahVar.f2643b);
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        m70827d(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public Animator mo70677a(@AbstractC0208af ViewGroup viewGroup, C0618ah ahVar, C0618ah ahVar2) {
        if (ahVar == null || ahVar2 == null || !ahVar.f2642a.containsKey(f2410n) || !ahVar2.f2642a.containsKey(f2410n)) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) ahVar.f2642a.get(f2410n);
        boolean z = this.f2419w && !m70835a(viewGroup2, (ViewGroup) ahVar2.f2642a.get(f2410n));
        Matrix matrix = (Matrix) ahVar.f2642a.get(f2413q);
        if (matrix != null) {
            ahVar.f2642a.put(f2408a, matrix);
        }
        Matrix matrix2 = (Matrix) ahVar.f2642a.get(f2412p);
        if (matrix2 != null) {
            ahVar.f2642a.put(f2411o, matrix2);
        }
        if (z) {
            m70832b(ahVar, ahVar2);
        }
        ObjectAnimator a = m70838a(ahVar, ahVar2, z);
        if (z && a != null && this.f2418v) {
            m70830b(viewGroup, ahVar, ahVar2);
        } else if (!f2417u) {
            viewGroup2.endViewTransition(ahVar.f2643b);
        }
        return a;
    }

    /* renamed from: a */
    private ObjectAnimator m70838a(C0618ah ahVar, C0618ah ahVar2, final boolean z) {
        Matrix matrix = (Matrix) ahVar.f2642a.get(f2408a);
        Matrix matrix2 = (Matrix) ahVar2.f2642a.get(f2408a);
        if (matrix == null) {
            matrix = C0663n.f2717a;
        }
        if (matrix2 == null) {
            matrix2 = C0663n.f2717a;
        }
        final Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        final C0559c cVar = (C0559c) ahVar2.f2642a.get(f2409b);
        final View view = ahVar2.f2643b;
        m70826f(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        final C0558b bVar = new C0558b(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bVar, PropertyValuesHolder.ofObject(f2415s, new C0651f(new float[9]), fArr, fArr2), C0670u.m70544a(f2416t, m70758o().mo70753a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeTransform.3

            /* renamed from: g */
            private boolean f2427g;

            /* renamed from: h */
            private Matrix f2428h = new Matrix();

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f2427g = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f2427g) {
                    if (!z || !ChangeTransform.this.f2418v) {
                        view.setTag(C0568R.C0570id.transition_transform, null);
                        view.setTag(C0568R.C0570id.parent_matrix, null);
                    } else {
                        m70821a(matrix3);
                    }
                }
                C0633at.m70604c(view, null);
                cVar.m70816a(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                m70821a(bVar.m70820a());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                ChangeTransform.m70826f(view);
            }

            /* renamed from: a */
            private void m70821a(Matrix matrix4) {
                this.f2428h.set(matrix4);
                view.setTag(C0568R.C0570id.transition_transform, this.f2428h);
                cVar.m70816a(view);
            }
        };
        ofPropertyValuesHolder.addListener(animatorListenerAdapter);
        C0596a.m70664a(ofPropertyValuesHolder, animatorListenerAdapter);
        return ofPropertyValuesHolder;
    }

    /* renamed from: a */
    private boolean m70835a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (m70775b((View) viewGroup) && m70775b((View) viewGroup2)) {
            C0618ah d = m70769d(viewGroup, true);
            if (d == null || viewGroup2 != d.f2643b) {
                return false;
            }
        } else if (viewGroup != viewGroup2) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    private void m70830b(ViewGroup viewGroup, C0618ah ahVar, C0618ah ahVar2) {
        View view = ahVar2.f2643b;
        Matrix matrix = new Matrix((Matrix) ahVar2.f2642a.get(f2411o));
        C0633at.m70606b(viewGroup, matrix);
        AbstractC0655h a = C0657i.m70557a(view, viewGroup, matrix);
        if (a != null) {
            a.mo70561a((ViewGroup) ahVar.f2642a.get(f2410n), ahVar.f2643b);
            Transition transition = this;
            while (transition.f2533k != null) {
                transition = transition.f2533k;
            }
            transition.mo70743a(new C0557a(view, a));
            if (f2417u) {
                if (ahVar.f2643b != ahVar2.f2643b) {
                    C0633at.m70611a(ahVar.f2643b, 0.0f);
                }
                C0633at.m70611a(view, 1.0f);
            }
        }
    }

    /* renamed from: b */
    private void m70832b(C0618ah ahVar, C0618ah ahVar2) {
        Matrix matrix = (Matrix) ahVar2.f2642a.get(f2411o);
        ahVar2.f2643b.setTag(C0568R.C0570id.parent_matrix, matrix);
        Matrix matrix2 = this.f2420x;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) ahVar.f2642a.get(f2408a);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            ahVar.f2642a.put(f2408a, matrix3);
        }
        matrix3.postConcat((Matrix) ahVar.f2642a.get(f2411o));
        matrix3.postConcat(matrix2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m70826f(View view) {
        m70831b(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m70831b(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        ViewCompat.setTranslationZ(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.ChangeTransform$c */
    /* loaded from: classes3.dex */
    public static class C0559c {

        /* renamed from: a */
        final float f2436a;

        /* renamed from: b */
        final float f2437b;

        /* renamed from: c */
        final float f2438c;

        /* renamed from: d */
        final float f2439d;

        /* renamed from: e */
        final float f2440e;

        /* renamed from: f */
        final float f2441f;

        /* renamed from: g */
        final float f2442g;

        /* renamed from: h */
        final float f2443h;

        C0559c(View view) {
            this.f2436a = view.getTranslationX();
            this.f2437b = view.getTranslationY();
            this.f2438c = ViewCompat.getTranslationZ(view);
            this.f2439d = view.getScaleX();
            this.f2440e = view.getScaleY();
            this.f2441f = view.getRotationX();
            this.f2442g = view.getRotationY();
            this.f2443h = view.getRotation();
        }

        /* renamed from: a */
        public void m70816a(View view) {
            ChangeTransform.m70831b(view, this.f2436a, this.f2437b, this.f2438c, this.f2439d, this.f2440e, this.f2441f, this.f2442g, this.f2443h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0559c)) {
                return false;
            }
            C0559c cVar = (C0559c) obj;
            return cVar.f2436a == this.f2436a && cVar.f2437b == this.f2437b && cVar.f2438c == this.f2438c && cVar.f2439d == this.f2439d && cVar.f2440e == this.f2440e && cVar.f2441f == this.f2441f && cVar.f2442g == this.f2442g && cVar.f2443h == this.f2443h;
        }

        public int hashCode() {
            float f = this.f2436a;
            int i = 0;
            int floatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.f2437b;
            int floatToIntBits2 = (floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.f2438c;
            int floatToIntBits3 = (floatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f2439d;
            int floatToIntBits4 = (floatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.f2440e;
            int floatToIntBits5 = (floatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f2441f;
            int floatToIntBits6 = (floatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f2442g;
            int floatToIntBits7 = (floatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f2443h;
            if (f8 != 0.0f) {
                i = Float.floatToIntBits(f8);
            }
            return floatToIntBits7 + i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.ChangeTransform$a */
    /* loaded from: classes3.dex */
    public static class C0557a extends C0611ad {

        /* renamed from: a */
        private View f2429a;

        /* renamed from: b */
        private AbstractC0655h f2430b;

        C0557a(View view, AbstractC0655h hVar) {
            this.f2429a = view;
            this.f2430b = hVar;
        }

        @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
        /* renamed from: b */
        public void mo70631b(@AbstractC0208af Transition transition) {
            transition.mo70728b(this);
            C0657i.m70558a(this.f2429a);
            this.f2429a.setTag(C0568R.C0570id.transition_transform, null);
            this.f2429a.setTag(C0568R.C0570id.parent_matrix, null);
        }

        @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
        /* renamed from: c */
        public void mo70649c(@AbstractC0208af Transition transition) {
            this.f2430b.setVisibility(4);
        }

        @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
        /* renamed from: d */
        public void mo70648d(@AbstractC0208af Transition transition) {
            this.f2430b.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.ChangeTransform$b */
    /* loaded from: classes3.dex */
    public static class C0558b {

        /* renamed from: a */
        private final Matrix f2431a = new Matrix();

        /* renamed from: b */
        private final View f2432b;

        /* renamed from: c */
        private final float[] f2433c;

        /* renamed from: d */
        private float f2434d;

        /* renamed from: e */
        private float f2435e;

        C0558b(View view, float[] fArr) {
            this.f2432b = view;
            this.f2433c = (float[]) fArr.clone();
            float[] fArr2 = this.f2433c;
            this.f2434d = fArr2[2];
            this.f2435e = fArr2[5];
            m70817b();
        }

        /* renamed from: a */
        void m70818a(float[] fArr) {
            System.arraycopy(fArr, 0, this.f2433c, 0, fArr.length);
            m70817b();
        }

        /* renamed from: a */
        void m70819a(PointF pointF) {
            this.f2434d = pointF.x;
            this.f2435e = pointF.y;
            m70817b();
        }

        /* renamed from: b */
        private void m70817b() {
            float[] fArr = this.f2433c;
            fArr[2] = this.f2434d;
            fArr[5] = this.f2435e;
            this.f2431a.setValues(fArr);
            C0633at.m70604c(this.f2432b, this.f2431a);
        }

        /* renamed from: a */
        Matrix m70820a() {
            return this.f2431a;
        }
    }
}
