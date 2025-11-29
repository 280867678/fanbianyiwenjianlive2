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
import com.google.android.material.circularreveal.AbstractC4730c;
import com.google.android.material.circularreveal.C4726a;
import com.google.android.material.circularreveal.C4728b;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p168m.C2543b;
import p063c.p118i.p119a.p166b.p168m.C2544c;
import p063c.p118i.p119a.p166b.p168m.C2545d;
import p063c.p118i.p119a.p166b.p168m.C2546e;
import p063c.p118i.p119a.p166b.p168m.C2549h;
import p063c.p118i.p119a.p166b.p168m.C2550i;
import p063c.p118i.p119a.p166b.p168m.C2551j;
import p063c.p118i.p119a.p166b.p176u.C2565a;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends AbstractC7858x75b6e8af {

    /* renamed from: c */
    private final Rect f19619c;

    /* renamed from: d */
    private final RectF f19620d;

    /* renamed from: e */
    private final RectF f19621e;

    /* renamed from: f */
    private final int[] f19622f;

    /* renamed from: g */
    private float f19623g;

    /* renamed from: h */
    private float f19624h;

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    /* loaded from: classes.dex */
    class C5047a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f19625a;

        /* renamed from: b */
        final /* synthetic */ View f19626b;

        /* renamed from: c */
        final /* synthetic */ View f19627c;

        C5047a(boolean z, View view, View view2) {
            FabTransformationBehavior.this = r1;
            this.f19625a = z;
            this.f19626b = view;
            this.f19627c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f19625a) {
                this.f19626b.setVisibility(4);
                this.f19627c.setAlpha(1.0f);
                this.f19627c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f19625a) {
                this.f19626b.setVisibility(0);
                this.f19627c.setAlpha(0.0f);
                this.f19627c.setVisibility(4);
            }
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    /* loaded from: classes.dex */
    public class C5048b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ View f19629a;

        C5048b(View view) {
            FabTransformationBehavior.this = r1;
            this.f19629a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f19629a.invalidate();
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$c */
    /* loaded from: classes.dex */
    public class C5049c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4730c f19631a;

        /* renamed from: b */
        final /* synthetic */ Drawable f19632b;

        C5049c(AbstractC4730c abstractC4730c, Drawable drawable) {
            FabTransformationBehavior.this = r1;
            this.f19631a = abstractC4730c;
            this.f19632b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19631a.mo32958x72714ee0(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f19631a.mo32958x72714ee0(this.f19632b);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$d */
    /* loaded from: classes.dex */
    public class C5050d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4730c f19634a;

        C5050d(AbstractC4730c abstractC4730c) {
            FabTransformationBehavior.this = r1;
            this.f19634a = abstractC4730c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC4730c.C4735e revealInfo = this.f19634a.getRevealInfo();
            revealInfo.f18477c = Float.MAX_VALUE;
            this.f19634a.setRevealInfo(revealInfo);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$e */
    /* loaded from: classes.dex */
    public static class C5051e {

        /* renamed from: a */
        public C2549h f19636a;

        /* renamed from: b */
        public C2551j f19637b;
    }

    public FabTransformationBehavior() {
        this.f19619c = new Rect();
        this.f19620d = new RectF();
        this.f19621e = new RectF();
        this.f19622f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19619c = new Rect();
        this.f19620d = new RectF();
        this.f19621e = new RectF();
        this.f19622f = new int[2];
    }

    /* renamed from: K */
    private ViewGroup m22589K(View view) {
        View findViewById = view.findViewById(C2535f.f11025P);
        return findViewById != null ? m22609f0(findViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? m22609f0(((ViewGroup) view).getChildAt(0)) : m22609f0(view);
    }

    /* renamed from: L */
    private void m22590L(View view, C5051e c5051e, C2550i c2550i, C2550i c2550i2, float f, float f2, float f3, float f4, RectF rectF) {
        float m22597S = m22597S(c5051e, c2550i, f, f3);
        float m22597S2 = m22597S(c5051e, c2550i2, f2, f4);
        Rect rect = this.f19619c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f19620d;
        rectF2.set(rect);
        RectF rectF3 = this.f19621e;
        m22598T(view, rectF3);
        rectF3.offset(m22597S, m22597S2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: M */
    private void m22591M(View view, RectF rectF) {
        m22598T(view, rectF);
        rectF.offset(this.f19623g, this.f19624h);
    }

    /* renamed from: N */
    private Pair<C2550i, C2550i> m22592N(float f, float f2, boolean z, C5051e c5051e) {
        C2550i mo9184h;
        C2549h c2549h;
        String str;
        int i;
        if (f == 0.0f || f2 == 0.0f) {
            mo9184h = c5051e.f19636a.mo9184h("translationXLinear");
            c2549h = c5051e.f19636a;
            str = "translationYLinear";
        } else if ((!z || f2 >= 0.0f) && (z || i <= 0)) {
            mo9184h = c5051e.f19636a.mo9184h("translationXCurveDownwards");
            c2549h = c5051e.f19636a;
            str = "translationYCurveDownwards";
        } else {
            mo9184h = c5051e.f19636a.mo9184h("translationXCurveUpwards");
            c2549h = c5051e.f19636a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(mo9184h, c2549h.mo9184h(str));
    }

    /* renamed from: O */
    private float m22593O(View view, View view2, C2551j c2551j) {
        RectF rectF = this.f19620d;
        RectF rectF2 = this.f19621e;
        m22591M(view, rectF);
        m22598T(view2, rectF2);
        rectF2.offset(-m22595Q(view, view2, c2551j), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: P */
    private float m22594P(View view, View view2, C2551j c2551j) {
        RectF rectF = this.f19620d;
        RectF rectF2 = this.f19621e;
        m22591M(view, rectF);
        m22598T(view2, rectF2);
        rectF2.offset(0.0f, -m22596R(view, view2, c2551j));
        return rectF.centerY() - rectF2.top;
    }

    /* renamed from: Q */
    private float m22595Q(View view, View view2, C2551j c2551j) {
        float centerX;
        float centerX2;
        float f;
        RectF rectF = this.f19620d;
        RectF rectF2 = this.f19621e;
        m22591M(view, rectF);
        m22598T(view2, rectF2);
        int i = c2551j.f11744a & 7;
        if (i == 1) {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        } else if (i == 3) {
            centerX = rectF2.left;
            centerX2 = rectF.left;
        } else if (i != 5) {
            f = 0.0f;
            return f + c2551j.f11745b;
        } else {
            centerX = rectF2.right;
            centerX2 = rectF.right;
        }
        f = centerX - centerX2;
        return f + c2551j.f11745b;
    }

    /* renamed from: R */
    private float m22596R(View view, View view2, C2551j c2551j) {
        float centerY;
        float centerY2;
        float f;
        RectF rectF = this.f19620d;
        RectF rectF2 = this.f19621e;
        m22591M(view, rectF);
        m22598T(view2, rectF2);
        int i = c2551j.f11744a & 112;
        if (i == 16) {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        } else if (i == 48) {
            centerY = rectF2.top;
            centerY2 = rectF.top;
        } else if (i != 80) {
            f = 0.0f;
            return f + c2551j.f11746c;
        } else {
            centerY = rectF2.bottom;
            centerY2 = rectF.bottom;
        }
        f = centerY - centerY2;
        return f + c2551j.f11746c;
    }

    /* renamed from: S */
    private float m22597S(C5051e c5051e, C2550i c2550i, float f, float f2) {
        long mo9193c = c2550i.mo9193c();
        long mo9194d = c2550i.mo9194d();
        C2550i mo9184h = c5051e.f19636a.mo9184h("expansion");
        return C2542a.m12641a(f, f2, c2550i.mo9195e().getInterpolation(((float) (((mo9184h.mo9193c() + mo9184h.mo9194d()) + 17) - mo9193c)) / ((float) mo9194d)));
    }

    /* renamed from: T */
    private void m22598T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f19622f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: U */
    private void m22599U(View view, View view2, boolean z, boolean z2, C5051e c5051e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup m22589K;
        ObjectAnimator ofFloat;
        if (!(view2 instanceof ViewGroup)) {
            return;
        }
        if (((view2 instanceof AbstractC4730c) && C4728b.f18461a == 0) || (m22589K = m22589K(view2)) == null) {
            return;
        }
        if (z) {
            if (!z2) {
                C2545d.f11730a.set(m22589K, Float.valueOf(0.0f));
            }
            ofFloat = ObjectAnimator.ofFloat(m22589K, C2545d.f11730a, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(m22589K, C2545d.f11730a, 0.0f);
        }
        c5051e.f19636a.mo9184h("contentFade").mo9192a(ofFloat);
        list.add(ofFloat);
    }

    /* renamed from: V */
    private void m22600V(View view, View view2, boolean z, boolean z2, C5051e c5051e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof AbstractC4730c)) {
            return;
        }
        AbstractC4730c abstractC4730c = (AbstractC4730c) view2;
        int m22608d0 = m22608d0(view);
        int i = 16777215 & m22608d0;
        if (z) {
            if (!z2) {
                abstractC4730c.setCircularRevealScrimColor(m22608d0);
            }
            ofInt = ObjectAnimator.ofInt(abstractC4730c, AbstractC4730c.C4734d.f18474a, i);
        } else {
            ofInt = ObjectAnimator.ofInt(abstractC4730c, AbstractC4730c.C4734d.f18474a, m22608d0);
        }
        ofInt.setEvaluator(C2544c.m12645b());
        c5051e.f19636a.mo9184h("color").mo9192a(ofInt);
        list.add(ofInt);
    }

    /* renamed from: W */
    private void m22601W(View view, View view2, boolean z, C5051e c5051e, List<Animator> list) {
        float m22595Q = m22595Q(view, view2, c5051e.f19637b);
        float m22596R = m22596R(view, view2, c5051e.f19637b);
        Pair<C2550i, C2550i> m22592N = m22592N(m22595Q, m22596R, z, c5051e);
        C2550i c2550i = (C2550i) m22592N.first;
        C2550i c2550i2 = (C2550i) m22592N.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            m22595Q = this.f19623g;
        }
        fArr[0] = m22595Q;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            m22596R = this.f19624h;
        }
        fArr2[0] = m22596R;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        c2550i.mo9192a(ofFloat);
        c2550i2.mo9192a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    @TargetApi(21)
    /* renamed from: X */
    private void m22602X(View view, View view2, boolean z, boolean z2, C5051e c5051e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        float m6336w = C1132w.m6336w(view2) - C1132w.m6336w(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-m6336w);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -m6336w);
        }
        c5051e.f19636a.mo9184h("elevation").mo9192a(ofFloat);
        list.add(ofFloat);
    }

    /* renamed from: Y */
    private void m22603Y(View view, View view2, boolean z, boolean z2, C5051e c5051e, float f, float f2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (!(view2 instanceof AbstractC4730c)) {
            return;
        }
        AbstractC4730c abstractC4730c = (AbstractC4730c) view2;
        float m22593O = m22593O(view, view2, c5051e.f19637b);
        float m22594P = m22594P(view, view2, c5051e.f19637b);
        ((FloatingActionButton) view).mo17241h(this.f19619c);
        float width = this.f19619c.width() / 2.0f;
        C2550i mo9184h = c5051e.f19636a.mo9184h("expansion");
        if (z) {
            if (!z2) {
                abstractC4730c.setRevealInfo(new AbstractC4730c.C4735e(m22593O, m22594P, width));
            }
            if (z2) {
                width = abstractC4730c.getRevealInfo().f18477c;
            }
            animator = C4726a.m21104a(abstractC4730c, m22593O, m22594P, C2565a.m12760b(m22593O, m22594P, 0.0f, 0.0f, f, f2));
            animator.addListener(new C5050d(abstractC4730c));
            m22606b0(view2, mo9184h.mo9193c(), (int) m22593O, (int) m22594P, width, list);
        } else {
            float f3 = abstractC4730c.getRevealInfo().f18477c;
            Animator m21104a = C4726a.m21104a(abstractC4730c, m22593O, m22594P, width);
            int i = (int) m22593O;
            int i2 = (int) m22594P;
            m22606b0(view2, mo9184h.mo9193c(), i, i2, f3, list);
            m22605a0(view2, mo9184h.mo9193c(), mo9184h.mo9194d(), c5051e.f19636a.mo9186i(), i, i2, width, list);
            animator = m21104a;
        }
        mo9184h.mo9192a(animator);
        list.add(animator);
        list2.add(C4726a.m21105b(abstractC4730c));
    }

    /* renamed from: Z */
    private void m22604Z(View view, View view2, boolean z, boolean z2, C5051e c5051e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof AbstractC4730c) || !(view instanceof ImageView)) {
            return;
        }
        AbstractC4730c abstractC4730c = (AbstractC4730c) view2;
        Drawable drawable = ((ImageView) view).getDrawable();
        if (drawable == null) {
            return;
        }
        drawable.mutate();
        if (z) {
            if (!z2) {
                drawable.setAlpha(255);
            }
            ofInt = ObjectAnimator.ofInt(drawable, C2546e.f11731a, 0);
        } else {
            ofInt = ObjectAnimator.ofInt(drawable, C2546e.f11731a, 255);
        }
        ofInt.addUpdateListener(new C5048b(view2));
        c5051e.f19636a.mo9184h("iconFade").mo9192a(ofInt);
        list.add(ofInt);
        list2.add(new C5049c(abstractC4730c, drawable));
    }

    /* renamed from: a0 */
    private void m22605a0(View view, long j, long j2, long j3, int i, int i2, float f, List<Animator> list) {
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
    private void m22606b0(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT < 21 || j <= 0) {
            return;
        }
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
        createCircularReveal.setStartDelay(0L);
        createCircularReveal.setDuration(j);
        list.add(createCircularReveal);
    }

    /* renamed from: c0 */
    private void m22607c0(View view, View view2, boolean z, boolean z2, C5051e c5051e, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float m22595Q = m22595Q(view, view2, c5051e.f19637b);
        float m22596R = m22596R(view, view2, c5051e.f19637b);
        Pair<C2550i, C2550i> m22592N = m22592N(m22595Q, m22596R, z, c5051e);
        C2550i c2550i = (C2550i) m22592N.first;
        C2550i c2550i2 = (C2550i) m22592N.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-m22595Q);
                view2.setTranslationY(-m22596R);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            m22590L(view2, c5051e, c2550i, c2550i2, -m22595Q, -m22596R, 0.0f, 0.0f, rectF);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -m22595Q);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -m22596R);
        }
        c2550i.mo9192a(ofFloat);
        c2550i2.mo9192a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    /* renamed from: d0 */
    private int m22608d0(View view) {
        ColorStateList m6328s = C1132w.m6328s(view);
        if (m6328s != null) {
            return m6328s.getColorForState(view.getDrawableState(), m6328s.getDefaultColor());
        }
        return 0;
    }

    /* renamed from: f0 */
    private ViewGroup m22609f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.AbstractC7858x75b6e8af
    /* renamed from: J */
    protected AnimatorSet mo18389J(View view, View view2, boolean z, boolean z2) {
        C5051e mo18391e0 = mo18391e0(view2.getContext(), z);
        if (z) {
            this.f19623g = view.getTranslationX();
            this.f19624h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            m22602X(view, view2, z, z2, mo18391e0, arrayList, arrayList2);
        }
        RectF rectF = this.f19620d;
        m22607c0(view, view2, z, z2, mo18391e0, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        m22601W(view, view2, z, mo18391e0, arrayList);
        m22604Z(view, view2, z, z2, mo18391e0, arrayList, arrayList2);
        m22603Y(view, view2, z, z2, mo18391e0, width, height, arrayList, arrayList2);
        m22600V(view, view2, z, z2, mo18391e0, arrayList, arrayList2);
        m22599U(view, view2, z, z2, mo18391e0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C2543b.m12644a(animatorSet, arrayList);
        animatorSet.addListener(new C5047a(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener(arrayList2.get(i));
        }
        return animatorSet;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: e */
    public boolean mo2551e(CoordinatorLayout coordinatorLayout, View view, View view2) {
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
    protected abstract C5051e mo18391e0(Context context, boolean z);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: g */
    public void mo2553g(CoordinatorLayout.C0414f c0414f) {
        if (c0414f.f2657h == 0) {
            c0414f.f2657h = 80;
        }
    }
}
