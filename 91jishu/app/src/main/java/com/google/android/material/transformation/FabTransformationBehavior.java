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
import com.google.android.material.circularreveal.AbstractC4752c;
import com.google.android.material.circularreveal.C4748a;
import com.google.android.material.circularreveal.C4750b;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p168m.C2561b;
import p063c.p118i.p119a.p166b.p168m.C2562c;
import p063c.p118i.p119a.p166b.p168m.C2563d;
import p063c.p118i.p119a.p166b.p168m.C2564e;
import p063c.p118i.p119a.p166b.p168m.C2567h;
import p063c.p118i.p119a.p166b.p168m.C2568i;
import p063c.p118i.p119a.p166b.p168m.C2569j;
import p063c.p118i.p119a.p166b.p176u.C2583a;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends AbstractC5070x75b6e8af {

    /* renamed from: c */
    private final Rect f19632c;

    /* renamed from: d */
    private final RectF f19633d;

    /* renamed from: e */
    private final RectF f19634e;

    /* renamed from: f */
    private final int[] f19635f;

    /* renamed from: g */
    private float f19636g;

    /* renamed from: h */
    private float f19637h;

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    /* loaded from: classes.dex */
    class C5072a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f19638a;

        /* renamed from: b */
        final /* synthetic */ View f19639b;

        /* renamed from: c */
        final /* synthetic */ View f19640c;

        C5072a(boolean z, View view, View view2) {
            FabTransformationBehavior.this = r1;
            this.f19638a = z;
            this.f19639b = view;
            this.f19640c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f19638a) {
                this.f19639b.setVisibility(4);
                this.f19640c.setAlpha(1.0f);
                this.f19640c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f19638a) {
                this.f19639b.setVisibility(0);
                this.f19640c.setAlpha(0.0f);
                this.f19640c.setVisibility(4);
            }
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    /* loaded from: classes.dex */
    public class C5073b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ View f19642a;

        C5073b(View view) {
            FabTransformationBehavior.this = r1;
            this.f19642a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f19642a.invalidate();
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$c */
    /* loaded from: classes.dex */
    public class C5074c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4752c f19644a;

        /* renamed from: b */
        final /* synthetic */ Drawable f19645b;

        C5074c(AbstractC4752c abstractC4752c, Drawable drawable) {
            FabTransformationBehavior.this = r1;
            this.f19644a = abstractC4752c;
            this.f19645b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19644a.mo9809x72714ee0(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f19644a.mo9809x72714ee0(this.f19645b);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$d */
    /* loaded from: classes.dex */
    public class C5075d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4752c f19647a;

        C5075d(AbstractC4752c abstractC4752c) {
            FabTransformationBehavior.this = r1;
            this.f19647a = abstractC4752c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC4752c.C4757e revealInfo = this.f19647a.getRevealInfo();
            revealInfo.f18490c = Float.MAX_VALUE;
            this.f19647a.setRevealInfo(revealInfo);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$e */
    /* loaded from: classes.dex */
    public static class C5076e {

        /* renamed from: a */
        public C2567h f19649a;

        /* renamed from: b */
        public C2569j f19650b;
    }

    public FabTransformationBehavior() {
        this.f19632c = new Rect();
        this.f19633d = new RectF();
        this.f19634e = new RectF();
        this.f19635f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19632c = new Rect();
        this.f19633d = new RectF();
        this.f19634e = new RectF();
        this.f19635f = new int[2];
    }

    /* renamed from: K */
    private ViewGroup m8512K(View view) {
        View findViewById = view.findViewById(C2553f.f11031P);
        return findViewById != null ? m8492f0(findViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? m8492f0(((ViewGroup) view).getChildAt(0)) : m8492f0(view);
    }

    /* renamed from: L */
    private void m8511L(View view, C5076e c5076e, C2568i c2568i, C2568i c2568i2, float f, float f2, float f3, float f4, RectF rectF) {
        float m8504S = m8504S(c5076e, c2568i, f, f3);
        float m8504S2 = m8504S(c5076e, c2568i2, f2, f4);
        Rect rect = this.f19632c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f19633d;
        rectF2.set(rect);
        RectF rectF3 = this.f19634e;
        m8503T(view, rectF3);
        rectF3.offset(m8504S, m8504S2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: M */
    private void m8510M(View view, RectF rectF) {
        m8503T(view, rectF);
        rectF.offset(this.f19636g, this.f19637h);
    }

    /* renamed from: N */
    private Pair<C2568i, C2568i> m8509N(float f, float f2, boolean z, C5076e c5076e) {
        C2568i m16752h;
        C2567h c2567h;
        String str;
        int i;
        if (f == 0.0f || f2 == 0.0f) {
            m16752h = c5076e.f19649a.m16752h("translationXLinear");
            c2567h = c5076e.f19649a;
            str = "translationYLinear";
        } else if ((!z || f2 >= 0.0f) && (z || i <= 0)) {
            m16752h = c5076e.f19649a.m16752h("translationXCurveDownwards");
            c2567h = c5076e.f19649a;
            str = "translationYCurveDownwards";
        } else {
            m16752h = c5076e.f19649a.m16752h("translationXCurveUpwards");
            c2567h = c5076e.f19649a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(m16752h, c2567h.m16752h(str));
    }

    /* renamed from: O */
    private float m8508O(View view, View view2, C2569j c2569j) {
        RectF rectF = this.f19633d;
        RectF rectF2 = this.f19634e;
        m8510M(view, rectF);
        m8503T(view2, rectF2);
        rectF2.offset(-m8506Q(view, view2, c2569j), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: P */
    private float m8507P(View view, View view2, C2569j c2569j) {
        RectF rectF = this.f19633d;
        RectF rectF2 = this.f19634e;
        m8510M(view, rectF);
        m8503T(view2, rectF2);
        rectF2.offset(0.0f, -m8505R(view, view2, c2569j));
        return rectF.centerY() - rectF2.top;
    }

    /* renamed from: Q */
    private float m8506Q(View view, View view2, C2569j c2569j) {
        float centerX;
        float centerX2;
        float f;
        RectF rectF = this.f19633d;
        RectF rectF2 = this.f19634e;
        m8510M(view, rectF);
        m8503T(view2, rectF2);
        int i = c2569j.f11750a & 7;
        if (i == 1) {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        } else if (i == 3) {
            centerX = rectF2.left;
            centerX2 = rectF.left;
        } else if (i != 5) {
            f = 0.0f;
            return f + c2569j.f11751b;
        } else {
            centerX = rectF2.right;
            centerX2 = rectF.right;
        }
        f = centerX - centerX2;
        return f + c2569j.f11751b;
    }

    /* renamed from: R */
    private float m8505R(View view, View view2, C2569j c2569j) {
        float centerY;
        float centerY2;
        float f;
        RectF rectF = this.f19633d;
        RectF rectF2 = this.f19634e;
        m8510M(view, rectF);
        m8503T(view2, rectF2);
        int i = c2569j.f11750a & 112;
        if (i == 16) {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        } else if (i == 48) {
            centerY = rectF2.top;
            centerY2 = rectF.top;
        } else if (i != 80) {
            f = 0.0f;
            return f + c2569j.f11752c;
        } else {
            centerY = rectF2.bottom;
            centerY2 = rectF.bottom;
        }
        f = centerY - centerY2;
        return f + c2569j.f11752c;
    }

    /* renamed from: S */
    private float m8504S(C5076e c5076e, C2568i c2568i, float f, float f2) {
        long m16744c = c2568i.m16744c();
        long m16743d = c2568i.m16743d();
        C2568i m16752h = c5076e.f19649a.m16752h("expansion");
        return C2560a.m16771a(f, f2, c2568i.m16742e().getInterpolation(((float) (((m16752h.m16744c() + m16752h.m16743d()) + 17) - m16744c)) / ((float) m16743d)));
    }

    /* renamed from: T */
    private void m8503T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f19635f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: U */
    private void m8502U(View view, View view2, boolean z, boolean z2, C5076e c5076e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup m8512K;
        ObjectAnimator ofFloat;
        if (!(view2 instanceof ViewGroup)) {
            return;
        }
        if (((view2 instanceof AbstractC4752c) && C4750b.f18474a == 0) || (m8512K = m8512K(view2)) == null) {
            return;
        }
        if (z) {
            if (!z2) {
                C2563d.f11736a.set(m8512K, Float.valueOf(0.0f));
            }
            ofFloat = ObjectAnimator.ofFloat(m8512K, C2563d.f11736a, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(m8512K, C2563d.f11736a, 0.0f);
        }
        c5076e.f19649a.m16752h("contentFade").m16746a(ofFloat);
        list.add(ofFloat);
    }

    /* renamed from: V */
    private void m8501V(View view, View view2, boolean z, boolean z2, C5076e c5076e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof AbstractC4752c)) {
            return;
        }
        AbstractC4752c abstractC4752c = (AbstractC4752c) view2;
        int m8493d0 = m8493d0(view);
        int i = 16777215 & m8493d0;
        if (z) {
            if (!z2) {
                abstractC4752c.setCircularRevealScrimColor(m8493d0);
            }
            ofInt = ObjectAnimator.ofInt(abstractC4752c, AbstractC4752c.C4756d.f18487a, i);
        } else {
            ofInt = ObjectAnimator.ofInt(abstractC4752c, AbstractC4752c.C4756d.f18487a, m8493d0);
        }
        ofInt.setEvaluator(C2562c.m16766b());
        c5076e.f19649a.m16752h("color").m16746a(ofInt);
        list.add(ofInt);
    }

    /* renamed from: W */
    private void m8500W(View view, View view2, boolean z, C5076e c5076e, List<Animator> list) {
        float m8506Q = m8506Q(view, view2, c5076e.f19650b);
        float m8505R = m8505R(view, view2, c5076e.f19650b);
        Pair<C2568i, C2568i> m8509N = m8509N(m8506Q, m8505R, z, c5076e);
        C2568i c2568i = (C2568i) m8509N.first;
        C2568i c2568i2 = (C2568i) m8509N.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            m8506Q = this.f19636g;
        }
        fArr[0] = m8506Q;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            m8505R = this.f19637h;
        }
        fArr2[0] = m8505R;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        c2568i.m16746a(ofFloat);
        c2568i2.m16746a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    @TargetApi(21)
    /* renamed from: X */
    private void m8499X(View view, View view2, boolean z, boolean z2, C5076e c5076e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        float m21512w = C1150w.m21512w(view2) - C1150w.m21512w(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-m21512w);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -m21512w);
        }
        c5076e.f19649a.m16752h("elevation").m16746a(ofFloat);
        list.add(ofFloat);
    }

    /* renamed from: Y */
    private void m8498Y(View view, View view2, boolean z, boolean z2, C5076e c5076e, float f, float f2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (!(view2 instanceof AbstractC4752c)) {
            return;
        }
        AbstractC4752c abstractC4752c = (AbstractC4752c) view2;
        float m8508O = m8508O(view, view2, c5076e.f19650b);
        float m8507P = m8507P(view, view2, c5076e.f19650b);
        ((FloatingActionButton) view).m9616h(this.f19632c);
        float width = this.f19632c.width() / 2.0f;
        C2568i m16752h = c5076e.f19649a.m16752h("expansion");
        if (z) {
            if (!z2) {
                abstractC4752c.setRevealInfo(new AbstractC4752c.C4757e(m8508O, m8507P, width));
            }
            if (z2) {
                width = abstractC4752c.getRevealInfo().f18490c;
            }
            animator = C4748a.m9841a(abstractC4752c, m8508O, m8507P, C2583a.m16656b(m8508O, m8507P, 0.0f, 0.0f, f, f2));
            animator.addListener(new C5075d(abstractC4752c));
            m8495b0(view2, m16752h.m16744c(), (int) m8508O, (int) m8507P, width, list);
        } else {
            float f3 = abstractC4752c.getRevealInfo().f18490c;
            Animator m9841a = C4748a.m9841a(abstractC4752c, m8508O, m8507P, width);
            int i = (int) m8508O;
            int i2 = (int) m8507P;
            m8495b0(view2, m16752h.m16744c(), i, i2, f3, list);
            m8496a0(view2, m16752h.m16744c(), m16752h.m16743d(), c5076e.f19649a.m16751i(), i, i2, width, list);
            animator = m9841a;
        }
        m16752h.m16746a(animator);
        list.add(animator);
        list2.add(C4748a.m9840b(abstractC4752c));
    }

    /* renamed from: Z */
    private void m8497Z(View view, View view2, boolean z, boolean z2, C5076e c5076e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof AbstractC4752c) || !(view instanceof ImageView)) {
            return;
        }
        AbstractC4752c abstractC4752c = (AbstractC4752c) view2;
        Drawable drawable = ((ImageView) view).getDrawable();
        if (drawable == null) {
            return;
        }
        drawable.mutate();
        if (z) {
            if (!z2) {
                drawable.setAlpha(255);
            }
            ofInt = ObjectAnimator.ofInt(drawable, C2564e.f11737a, 0);
        } else {
            ofInt = ObjectAnimator.ofInt(drawable, C2564e.f11737a, 255);
        }
        ofInt.addUpdateListener(new C5073b(view2));
        c5076e.f19649a.m16752h("iconFade").m16746a(ofInt);
        list.add(ofInt);
        list2.add(new C5074c(abstractC4752c, drawable));
    }

    /* renamed from: a0 */
    private void m8496a0(View view, long j, long j2, long j3, int i, int i2, float f, List<Animator> list) {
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
    private void m8495b0(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT < 21 || j <= 0) {
            return;
        }
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
        createCircularReveal.setStartDelay(0L);
        createCircularReveal.setDuration(j);
        list.add(createCircularReveal);
    }

    /* renamed from: c0 */
    private void m8494c0(View view, View view2, boolean z, boolean z2, C5076e c5076e, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float m8506Q = m8506Q(view, view2, c5076e.f19650b);
        float m8505R = m8505R(view, view2, c5076e.f19650b);
        Pair<C2568i, C2568i> m8509N = m8509N(m8506Q, m8505R, z, c5076e);
        C2568i c2568i = (C2568i) m8509N.first;
        C2568i c2568i2 = (C2568i) m8509N.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-m8506Q);
                view2.setTranslationY(-m8505R);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            m8511L(view2, c5076e, c2568i, c2568i2, -m8506Q, -m8505R, 0.0f, 0.0f, rectF);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -m8506Q);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -m8505R);
        }
        c2568i.m16746a(ofFloat);
        c2568i2.m16746a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    /* renamed from: d0 */
    private int m8493d0(View view) {
        ColorStateList m21520s = C1150w.m21520s(view);
        if (m21520s != null) {
            return m21520s.getColorForState(view.getDrawableState(), m21520s.getDefaultColor());
        }
        return 0;
    }

    /* renamed from: f0 */
    private ViewGroup m8492f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.AbstractC5070x75b6e8af
    /* renamed from: J */
    protected AnimatorSet mo8489J(View view, View view2, boolean z, boolean z2) {
        C5076e mo8485e0 = mo8485e0(view2.getContext(), z);
        if (z) {
            this.f19636g = view.getTranslationX();
            this.f19637h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            m8499X(view, view2, z, z2, mo8485e0, arrayList, arrayList2);
        }
        RectF rectF = this.f19633d;
        m8494c0(view, view2, z, z2, mo8485e0, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        m8500W(view, view2, z, mo8485e0, arrayList);
        m8497Z(view, view2, z, z2, mo8485e0, arrayList, arrayList2);
        m8498Y(view, view2, z, z2, mo8485e0, width, height, arrayList, arrayList2);
        m8501V(view, view2, z, z2, mo8485e0, arrayList, arrayList2);
        m8502U(view, view2, z, z2, mo8485e0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C2561b.m16768a(animatorSet, arrayList);
        animatorSet.addListener(new C5072a(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener(arrayList2.get(i));
        }
        return animatorSet;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: e */
    public boolean mo8487e(CoordinatorLayout coordinatorLayout, View view, View view2) {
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
    protected abstract C5076e mo8485e0(Context context, boolean z);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: g */
    public void mo8491g(CoordinatorLayout.C0425f c0425f) {
        if (c0425f.f2657h == 0) {
            c0425f.f2657h = 80;
        }
    }
}
