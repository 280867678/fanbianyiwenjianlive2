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
import androidx.core.content.res.g;
import androidx.core.view.ViewCompat;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ChangeTransform extends Transition {
    private static final String p1 = "android:changeTransform:parent";
    private static final String r1 = "android:changeTransform:intermediateParentMatrix";
    private static final String s1 = "android:changeTransform:intermediateMatrix";
    private static final boolean w1;
    boolean k1;
    private boolean l1;
    private Matrix m1;
    private static final String n1 = "android:changeTransform:matrix";
    private static final String o1 = "android:changeTransform:transforms";
    private static final String q1 = "android:changeTransform:parentMatrix";
    private static final String[] t1 = {n1, o1, q1};
    private static final Property<e, float[]> u1 = new a(float[].class, "nonTranslations");
    private static final Property<e, PointF> v1 = new b(PointF.class, "translations");

    /* loaded from: classes.dex */
    static class a extends Property<e, float[]> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public void set(e eVar, float[] fArr) {
            eVar.a(fArr);
        }

        /* renamed from: a */
        public float[] get(e eVar) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    static class b extends Property<e, PointF> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(e eVar) {
            return null;
        }

        /* renamed from: a */
        public void set(e eVar, PointF pointF) {
            eVar.a(pointF);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        private boolean o0;
        private Matrix p0 = new Matrix();
        final /* synthetic */ boolean q0;
        final /* synthetic */ Matrix r0;
        final /* synthetic */ View s0;
        final /* synthetic */ f t0;
        final /* synthetic */ e u0;

        c(boolean z, Matrix matrix, View view, f fVar, e eVar) {
            this.q0 = z;
            this.r0 = matrix;
            this.s0 = view;
            this.t0 = fVar;
            this.u0 = eVar;
        }

        private void a(Matrix matrix) {
            this.p0.set(matrix);
            this.s0.setTag(R.id.transition_transform, this.p0);
            this.t0.a(this.s0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.o0 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.o0) {
                if (!this.q0 || !ChangeTransform.this.k1) {
                    this.s0.setTag(R.id.transition_transform, null);
                    this.s0.setTag(R.id.parent_matrix, null);
                } else {
                    a(this.r0);
                }
            }
            i0.a(this.s0, (Matrix) null);
            this.t0.a(this.s0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            a(this.u0.a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.f(this.s0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends s {
        private View o0;
        private g p0;

        d(View view, g gVar) {
            this.o0 = view;
            this.p0 = gVar;
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void b(@NonNull Transition transition) {
            this.p0.setVisibility(4);
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            transition.b(this);
            h.a(this.o0);
            this.o0.setTag(R.id.transition_transform, null);
            this.o0.setTag(R.id.parent_matrix, null);
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void e(@NonNull Transition transition) {
            this.p0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        final float f1971a;

        /* renamed from: b  reason: collision with root package name */
        final float f1972b;

        /* renamed from: c  reason: collision with root package name */
        final float f1973c;

        /* renamed from: d  reason: collision with root package name */
        final float f1974d;
        final float e;
        final float f;
        final float g;
        final float h;

        f(View view) {
            this.f1971a = view.getTranslationX();
            this.f1972b = view.getTranslationY();
            this.f1973c = ViewCompat.Y(view);
            this.f1974d = view.getScaleX();
            this.e = view.getScaleY();
            this.f = view.getRotationX();
            this.g = view.getRotationY();
            this.h = view.getRotation();
        }

        public void a(View view) {
            ChangeTransform.a(view, this.f1971a, this.f1972b, this.f1973c, this.f1974d, this.e, this.f, this.g, this.h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.f1971a == this.f1971a && fVar.f1972b == this.f1972b && fVar.f1973c == this.f1973c && fVar.f1974d == this.f1974d && fVar.e == this.e && fVar.f == this.f && fVar.g == this.g && fVar.h == this.h;
        }

        public int hashCode() {
            float f = this.f1971a;
            int i = 0;
            int floatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.f1972b;
            int floatToIntBits2 = (floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.f1973c;
            int floatToIntBits3 = (floatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f1974d;
            int floatToIntBits4 = (floatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.e;
            int floatToIntBits5 = (floatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f;
            int floatToIntBits6 = (floatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.g;
            int floatToIntBits7 = (floatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.h;
            if (f8 != 0.0f) {
                i = Float.floatToIntBits(f8);
            }
            return floatToIntBits7 + i;
        }
    }

    static {
        w1 = Build.VERSION.SDK_INT >= 21;
    }

    public ChangeTransform() {
        this.k1 = true;
        this.l1 = true;
        this.m1 = new Matrix();
    }

    private void b(ViewGroup viewGroup, w wVar, w wVar2) {
        View view = wVar2.f2070b;
        Matrix matrix = new Matrix((Matrix) wVar2.f2069a.get(q1));
        i0.c(viewGroup, matrix);
        g a2 = h.a(view, viewGroup, matrix);
        if (a2 != null) {
            a2.a((ViewGroup) wVar.f2069a.get(p1), wVar.f2070b);
            Transition transition = this;
            while (true) {
                Transition transition2 = transition.F0;
                if (transition2 == null) {
                    break;
                }
                transition = transition2;
            }
            transition.a(new d(view, a2));
            if (w1) {
                View view2 = wVar.f2070b;
                if (view2 != wVar2.f2070b) {
                    i0.a(view2, 0.0f);
                }
                i0.a(view, 1.0f);
            }
        }
    }

    static void f(View view) {
        a(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // androidx.transition.Transition
    public void a(@NonNull w wVar) {
        d(wVar);
    }

    public void c(boolean z) {
        this.l1 = z;
    }

    public void d(boolean z) {
        this.k1 = z;
    }

    @Override // androidx.transition.Transition
    public String[] p() {
        return t1;
    }

    public boolean s() {
        return this.l1;
    }

    public boolean y() {
        return this.k1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final Matrix f1967a = new Matrix();

        /* renamed from: b  reason: collision with root package name */
        private final View f1968b;

        /* renamed from: c  reason: collision with root package name */
        private final float[] f1969c;

        /* renamed from: d  reason: collision with root package name */
        private float f1970d;
        private float e;

        e(View view, float[] fArr) {
            this.f1968b = view;
            this.f1969c = (float[]) fArr.clone();
            float[] fArr2 = this.f1969c;
            this.f1970d = fArr2[2];
            this.e = fArr2[5];
            b();
        }

        private void b() {
            float[] fArr = this.f1969c;
            fArr[2] = this.f1970d;
            fArr[5] = this.e;
            this.f1967a.setValues(fArr);
            i0.a(this.f1968b, this.f1967a);
        }

        void a(float[] fArr) {
            System.arraycopy(fArr, 0, this.f1969c, 0, fArr.length);
            b();
        }

        void a(PointF pointF) {
            this.f1970d = pointF.x;
            this.e = pointF.y;
            b();
        }

        Matrix a() {
            return this.f1967a;
        }
    }

    private void d(w wVar) {
        View view = wVar.f2070b;
        if (view.getVisibility() != 8) {
            wVar.f2069a.put(p1, view.getParent());
            wVar.f2069a.put(o1, new f(view));
            Matrix matrix = view.getMatrix();
            wVar.f2069a.put(n1, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
            if (this.l1) {
                Matrix matrix2 = new Matrix();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                i0.b(viewGroup, matrix2);
                matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                wVar.f2069a.put(q1, matrix2);
                wVar.f2069a.put(s1, view.getTag(R.id.transition_transform));
                wVar.f2069a.put(r1, view.getTag(R.id.parent_matrix));
            }
        }
    }

    @Override // androidx.transition.Transition
    public Animator a(@NonNull ViewGroup viewGroup, w wVar, w wVar2) {
        if (wVar == null || wVar2 == null || !wVar.f2069a.containsKey(p1) || !wVar2.f2069a.containsKey(p1)) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) wVar.f2069a.get(p1);
        boolean z = this.l1 && !a(viewGroup2, (ViewGroup) wVar2.f2069a.get(p1));
        Matrix matrix = (Matrix) wVar.f2069a.get(s1);
        if (matrix != null) {
            wVar.f2069a.put(n1, matrix);
        }
        Matrix matrix2 = (Matrix) wVar.f2069a.get(r1);
        if (matrix2 != null) {
            wVar.f2069a.put(q1, matrix2);
        }
        if (z) {
            b(wVar, wVar2);
        }
        ObjectAnimator a2 = a(wVar, wVar2, z);
        if (z && a2 != null && this.k1) {
            b(viewGroup, wVar, wVar2);
        } else if (!w1) {
            viewGroup2.endViewTransition(wVar.f2070b);
        }
        return a2;
    }

    @Override // androidx.transition.Transition
    public void c(@NonNull w wVar) {
        d(wVar);
        if (!w1) {
            ((ViewGroup) wVar.f2070b.getParent()).startViewTransition(wVar.f2070b);
        }
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k1 = true;
        this.l1 = true;
        this.m1 = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.k1 = g.a(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.l1 = g.a(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    private void b(w wVar, w wVar2) {
        Matrix matrix = (Matrix) wVar2.f2069a.get(q1);
        wVar2.f2070b.setTag(R.id.parent_matrix, matrix);
        Matrix matrix2 = this.m1;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) wVar.f2069a.get(n1);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            wVar.f2069a.put(n1, matrix3);
        }
        matrix3.postConcat((Matrix) wVar.f2069a.get(q1));
        matrix3.postConcat(matrix2);
    }

    private ObjectAnimator a(w wVar, w wVar2, boolean z) {
        Matrix matrix = (Matrix) wVar.f2069a.get(n1);
        Matrix matrix2 = (Matrix) wVar2.f2069a.get(n1);
        if (matrix == null) {
            matrix = j.f2009a;
        }
        if (matrix2 == null) {
            matrix2 = j.f2009a;
        }
        if (matrix.equals(matrix2)) {
            return null;
        }
        f fVar = (f) wVar2.f2069a.get(o1);
        View view = wVar2.f2070b;
        f(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix2.getValues(fArr2);
        e eVar = new e(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(eVar, PropertyValuesHolder.ofObject(u1, new androidx.transition.c(new float[9]), fArr, fArr2), m.a(v1, i().a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        c cVar = new c(z, matrix2, view, fVar, eVar);
        ofPropertyValuesHolder.addListener(cVar);
        androidx.transition.a.a(ofPropertyValuesHolder, cVar);
        return ofPropertyValuesHolder;
    }

    private boolean a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (b((View) viewGroup) && b((View) viewGroup2)) {
            w c2 = c(viewGroup, true);
            if (c2 == null || viewGroup2 != c2.f2070b) {
                return false;
            }
        } else if (viewGroup != viewGroup2) {
            return false;
        }
        return true;
    }

    static void a(View view, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        ViewCompat.l(view, f4);
        view.setScaleX(f5);
        view.setScaleY(f6);
        view.setRotationX(f7);
        view.setRotationY(f8);
        view.setRotation(f9);
    }
}
