package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.AbstractC4825c;
import com.google.android.material.circularreveal.C4821a;
import com.google.android.material.circularreveal.C4823b;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p170m.C2585b;
import p063c.p120j.p121a.p168b.p170m.C2586c;
import p063c.p120j.p121a.p168b.p170m.C2587d;
import p063c.p120j.p121a.p168b.p170m.C2588e;
import p063c.p120j.p121a.p168b.p170m.C2591h;
import p063c.p120j.p121a.p168b.p170m.C2592i;
import p063c.p120j.p121a.p168b.p170m.C2593j;
import p063c.p120j.p121a.p168b.p178u.C2607a;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends AbstractC5143x75b6e8af {

    /* renamed from: c */
    private final Rect f19805c;

    /* renamed from: d */
    private final RectF f19806d;

    /* renamed from: e */
    private final RectF f19807e;

    /* renamed from: f */
    private final int[] f19808f;

    /* renamed from: g */
    private float f19809g;

    /* renamed from: h */
    private float f19810h;

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    /* loaded from: classes.dex */
    class C5145a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f19811a;

        /* renamed from: b */
        final /* synthetic */ View f19812b;

        /* renamed from: c */
        final /* synthetic */ View f19813c;

        C5145a(boolean z, View view, View view2) {
            FabTransformationBehavior.this = r1;
            this.f19811a = z;
            this.f19812b = view;
            this.f19813c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f19811a) {
                this.f19812b.setVisibility(4);
                this.f19813c.setAlpha(1.0f);
                this.f19813c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f19811a) {
                this.f19812b.setVisibility(0);
                this.f19813c.setAlpha(0.0f);
                this.f19813c.setVisibility(4);
            }
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    /* loaded from: classes.dex */
    public class C5146b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ View f19815a;

        C5146b(View view) {
            FabTransformationBehavior.this = r1;
            this.f19815a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f19815a.invalidate();
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$c */
    /* loaded from: classes.dex */
    public class C5147c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4825c f19817a;

        /* renamed from: b */
        final /* synthetic */ Drawable f19818b;

        C5147c(AbstractC4825c abstractC4825c, Drawable drawable) {
            FabTransformationBehavior.this = r1;
            this.f19817a = abstractC4825c;
            this.f19818b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19817a.mo10719x72714ee0(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f19817a.mo10719x72714ee0(this.f19818b);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$d */
    /* loaded from: classes.dex */
    public class C5148d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4825c f19820a;

        C5148d(AbstractC4825c abstractC4825c) {
            FabTransformationBehavior.this = r1;
            this.f19820a = abstractC4825c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC4825c.C4830e revealInfo = this.f19820a.getRevealInfo();
            revealInfo.f18663c = Float.MAX_VALUE;
            this.f19820a.setRevealInfo(revealInfo);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$e */
    /* loaded from: classes.dex */
    public static class C5149e {

        /* renamed from: a */
        public C2591h f19822a;

        /* renamed from: b */
        public C2593j f19823b;
    }

    public FabTransformationBehavior() {
        this.f19805c = new Rect();
        this.f19806d = new RectF();
        this.f19807e = new RectF();
        this.f19808f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19805c = new Rect();
        this.f19806d = new RectF();
        this.f19807e = new RectF();
        this.f19808f = new int[2];
    }

    /* renamed from: K */
    private ViewGroup m9422K(View view) {
        View findViewById = view.findViewById(C2577f.f11059P);
        return findViewById != null ? m9402f0(findViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? m9402f0(((ViewGroup) view).getChildAt(0)) : m9402f0(view);
    }

    /* renamed from: L */
    private void m9421L(View view, C5149e c5149e, C2592i c2592i, C2592i c2592i2, float f, float f2, float f3, float f4, RectF rectF) {
        float m9414S = m9414S(c5149e, c2592i, f, f3);
        float m9414S2 = m9414S(c5149e, c2592i2, f2, f4);
        Rect rect = this.f19805c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f19806d;
        rectF2.set(rect);
        RectF rectF3 = this.f19807e;
        m9413T(view, rectF3);
        rectF3.offset(m9414S, m9414S2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: M */
    private void m9420M(View view, RectF rectF) {
        m9413T(view, rectF);
        rectF.offset(this.f19809g, this.f19810h);
    }

    /* renamed from: N */
    private Pair<C2592i, C2592i> m9419N(float f, float f2, boolean z, C5149e c5149e) {
        C2592i m17759h;
        C2591h c2591h;
        String str;
        int i;
        if (f == 0.0f || f2 == 0.0f) {
            m17759h = c5149e.f19822a.m17759h("translationXLinear");
            c2591h = c5149e.f19822a;
            str = "translationYLinear";
        } else if ((!z || f2 >= 0.0f) && (z || i <= 0)) {
            m17759h = c5149e.f19822a.m17759h("translationXCurveDownwards");
            c2591h = c5149e.f19822a;
            str = "translationYCurveDownwards";
        } else {
            m17759h = c5149e.f19822a.m17759h("translationXCurveUpwards");
            c2591h = c5149e.f19822a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(m17759h, c2591h.m17759h(str));
    }

    /* renamed from: O */
    private float m9418O(View view, View view2, C2593j c2593j) {
        RectF rectF = this.f19806d;
        RectF rectF2 = this.f19807e;
        m9420M(view, rectF);
        m9413T(view2, rectF2);
        rectF2.offset(-m9416Q(view, view2, c2593j), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: P */
    private float m9417P(View view, View view2, C2593j c2593j) {
        RectF rectF = this.f19806d;
        RectF rectF2 = this.f19807e;
        m9420M(view, rectF);
        m9413T(view2, rectF2);
        rectF2.offset(0.0f, -m9415R(view, view2, c2593j));
        return rectF.centerY() - rectF2.top;
    }

    /* renamed from: Q */
    private float m9416Q(View view, View view2, C2593j c2593j) {
        float centerX;
        float centerX2;
        float f;
        RectF rectF = this.f19806d;
        RectF rectF2 = this.f19807e;
        m9420M(view, rectF);
        m9413T(view2, rectF2);
        int i = c2593j.f11778a & 7;
        if (i == 1) {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        } else if (i == 3) {
            centerX = rectF2.left;
            centerX2 = rectF.left;
        } else if (i != 5) {
            f = 0.0f;
            return f + c2593j.f11779b;
        } else {
            centerX = rectF2.right;
            centerX2 = rectF.right;
        }
        f = centerX - centerX2;
        return f + c2593j.f11779b;
    }

    /* renamed from: R */
    private float m9415R(View view, View view2, C2593j c2593j) {
        float centerY;
        float centerY2;
        float f;
        RectF rectF = this.f19806d;
        RectF rectF2 = this.f19807e;
        m9420M(view, rectF);
        m9413T(view2, rectF2);
        int i = c2593j.f11778a & 112;
        if (i == 16) {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        } else if (i == 48) {
            centerY = rectF2.top;
            centerY2 = rectF.top;
        } else if (i != 80) {
            f = 0.0f;
            return f + c2593j.f11780c;
        } else {
            centerY = rectF2.bottom;
            centerY2 = rectF.bottom;
        }
        f = centerY - centerY2;
        return f + c2593j.f11780c;
    }

    /* renamed from: S */
    private float m9414S(C5149e c5149e, C2592i c2592i, float f, float f2) {
        long m17751c = c2592i.m17751c();
        long m17750d = c2592i.m17750d();
        C2592i m17759h = c5149e.f19822a.m17759h("expansion");
        return C2584a.m17778a(f, f2, c2592i.m17749e().getInterpolation(((float) (((m17759h.m17751c() + m17759h.m17750d()) + 17) - m17751c)) / ((float) m17750d)));
    }

    /* renamed from: T */
    private void m9413T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f19808f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: U */
    private void m9412U(View view, View view2, boolean z, boolean z2, C5149e c5149e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup m9422K;
        ObjectAnimator ofFloat;
        if (!(view2 instanceof ViewGroup)) {
            return;
        }
        if (((view2 instanceof AbstractC4825c) && C4823b.f18647a == 0) || (m9422K = m9422K(view2)) == null) {
            return;
        }
        if (z) {
            if (!z2) {
                C2587d.f11764a.set(m9422K, Float.valueOf(0.0f));
            }
            ofFloat = ObjectAnimator.ofFloat(m9422K, C2587d.f11764a, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(m9422K, C2587d.f11764a, 0.0f);
        }
        c5149e.f19822a.m17759h("contentFade").m17753a(ofFloat);
        list.add(ofFloat);
    }

    /* renamed from: V */
    private void m9411V(View view, View view2, boolean z, boolean z2, C5149e c5149e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof AbstractC4825c)) {
            return;
        }
        AbstractC4825c abstractC4825c = (AbstractC4825c) view2;
        int m9403d0 = m9403d0(view);
        int i = 16777215 & m9403d0;
        if (z) {
            if (!z2) {
                abstractC4825c.setCircularRevealScrimColor(m9403d0);
            }
            ofInt = ObjectAnimator.ofInt(abstractC4825c, AbstractC4825c.C4829d.f18660a, i);
        } else {
            ofInt = ObjectAnimator.ofInt(abstractC4825c, AbstractC4825c.C4829d.f18660a, m9403d0);
        }
        ofInt.setEvaluator(C2586c.m17773b());
        c5149e.f19822a.m17759h("color").m17753a(ofInt);
        list.add(ofInt);
    }

    /* renamed from: W */
    private void m9410W(View view, View view2, boolean z, C5149e c5149e, List<Animator> list) {
        float m9416Q = m9416Q(view, view2, c5149e.f19823b);
        float m9415R = m9415R(view, view2, c5149e.f19823b);
        Pair<C2592i, C2592i> m9419N = m9419N(m9416Q, m9415R, z, c5149e);
        C2592i c2592i = (C2592i) m9419N.first;
        C2592i c2592i2 = (C2592i) m9419N.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            m9416Q = this.f19809g;
        }
        fArr[0] = m9416Q;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            m9415R = this.f19810h;
        }
        fArr2[0] = m9415R;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        c2592i.m17753a(ofFloat);
        c2592i2.m17753a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    @TargetApi(21)
    /* renamed from: X */
    private void m9409X(View view, View view2, boolean z, boolean z2, C5149e c5149e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        float m22557w = C1158w.m22557w(view2) - C1158w.m22557w(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-m22557w);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -m22557w);
        }
        c5149e.f19822a.m17759h("elevation").m17753a(ofFloat);
        list.add(ofFloat);
    }

    /* renamed from: Y */
    private void m9408Y(View view, View view2, boolean z, boolean z2, C5149e c5149e, float f, float f2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (!(view2 instanceof AbstractC4825c)) {
            return;
        }
        AbstractC4825c abstractC4825c = (AbstractC4825c) view2;
        float m9418O = m9418O(view, view2, c5149e.f19823b);
        float m9417P = m9417P(view, view2, c5149e.f19823b);
        ((FloatingActionButton) view).m10526h(this.f19805c);
        float width = this.f19805c.width() / 2.0f;
        C2592i m17759h = c5149e.f19822a.m17759h("expansion");
        if (z) {
            if (!z2) {
                abstractC4825c.setRevealInfo(new AbstractC4825c.C4830e(m9418O, m9417P, width));
            }
            if (z2) {
                width = abstractC4825c.getRevealInfo().f18663c;
            }
            animator = C4821a.m10751a(abstractC4825c, m9418O, m9417P, C2607a.m17663b(m9418O, m9417P, 0.0f, 0.0f, f, f2));
            animator.addListener(new C5148d(abstractC4825c));
            m9405b0(view2, m17759h.m17751c(), (int) m9418O, (int) m9417P, width, list);
        } else {
            float f3 = abstractC4825c.getRevealInfo().f18663c;
            Animator m10751a = C4821a.m10751a(abstractC4825c, m9418O, m9417P, width);
            int i = (int) m9418O;
            int i2 = (int) m9417P;
            m9405b0(view2, m17759h.m17751c(), i, i2, f3, list);
            m9406a0(view2, m17759h.m17751c(), m17759h.m17750d(), c5149e.f19822a.m17758i(), i, i2, width, list);
            animator = m10751a;
        }
        m17759h.m17753a(animator);
        list.add(animator);
        list2.add(C4821a.m10750b(abstractC4825c));
    }

    /* renamed from: Z */
    private void m9407Z(View view, View view2, boolean z, boolean z2, C5149e c5149e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof AbstractC4825c) || !(view instanceof ImageView)) {
            return;
        }
        AbstractC4825c abstractC4825c = (AbstractC4825c) view2;
        Drawable drawable = ((ImageView) view).getDrawable();
        if (drawable == null) {
            return;
        }
        drawable.mutate();
        if (z) {
            if (!z2) {
                drawable.setAlpha(255);
            }
            ofInt = ObjectAnimator.ofInt(drawable, C2588e.f11765a, 0);
        } else {
            ofInt = ObjectAnimator.ofInt(drawable, C2588e.f11765a, 255);
        }
        ofInt.addUpdateListener(new C5146b(view2));
        c5149e.f19822a.m17759h("iconFade").m17753a(ofInt);
        list.add(ofInt);
        list2.add(new C5147c(abstractC4825c, drawable));
    }

    /* renamed from: a0 */
    private void m9406a0(View view, long j, long j2, long j3, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21) {
            long j4 = j + j2;
            if (j4 >= j3) {
                return;
            }
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(j4);
            createCircularReveal.setDuration(j3 - j4);
            list.add(createCircularReveal);
        }
    }

    /* renamed from: b0 */
    private void m9405b0(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT < 21 || j <= 0) {
            return;
        }
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
        createCircularReveal.setStartDelay(0L);
        createCircularReveal.setDuration(j);
        list.add(createCircularReveal);
    }

    /* renamed from: c0 */
    private void m9404c0(View view, View view2, boolean z, boolean z2, C5149e c5149e, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float m9416Q = m9416Q(view, view2, c5149e.f19823b);
        float m9415R = m9415R(view, view2, c5149e.f19823b);
        Pair<C2592i, C2592i> m9419N = m9419N(m9416Q, m9415R, z, c5149e);
        C2592i c2592i = (C2592i) m9419N.first;
        C2592i c2592i2 = (C2592i) m9419N.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-m9416Q);
                view2.setTranslationY(-m9415R);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            m9421L(view2, c5149e, c2592i, c2592i2, -m9416Q, -m9415R, 0.0f, 0.0f, rectF);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -m9416Q);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -m9415R);
        }
        c2592i.m17753a(ofFloat);
        c2592i2.m17753a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    /* renamed from: d0 */
    private int m9403d0(View view) {
        ColorStateList m22565s = C1158w.m22565s(view);
        if (m22565s != null) {
            return m22565s.getColorForState(view.getDrawableState(), m22565s.getDefaultColor());
        }
        return 0;
    }

    /* renamed from: f0 */
    private ViewGroup m9402f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.AbstractC5143x75b6e8af
    /* renamed from: J */
    protected AnimatorSet mo9399J(View view, View view2, boolean z, boolean z2) {
        C5149e mo9395e0 = mo9395e0(view2.getContext(), z);
        if (z) {
            this.f19809g = view.getTranslationX();
            this.f19810h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            m9409X(view, view2, z, z2, mo9395e0, arrayList, arrayList2);
        }
        RectF rectF = this.f19806d;
        m9404c0(view, view2, z, z2, mo9395e0, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        m9410W(view, view2, z, mo9395e0, arrayList);
        m9407Z(view, view2, z, z2, mo9395e0, arrayList, arrayList2);
        m9408Y(view, view2, z, z2, mo9395e0, width, height, arrayList, arrayList2);
        m9411V(view, view2, z, z2, mo9395e0, arrayList, arrayList2);
        m9412U(view, view2, z, z2, mo9395e0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C2585b.m17775a(animatorSet, arrayList);
        animatorSet.addListener(new C5145a(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener(arrayList2.get(i));
        }
        return animatorSet;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: e */
    public boolean mo9397e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            if (!(view2 instanceof FloatingActionButton)) {
                return false;
            }
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    /* renamed from: e0 */
    protected abstract C5149e mo9395e0(Context context, boolean z);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: g */
    public void mo9401g(CoordinatorLayout.C0425f c0425f) {
        if (c0425f.f2657h == 0) {
            c0425f.f2657h = 80;
        }
    }
}
