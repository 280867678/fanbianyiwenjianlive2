package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p029a9.C0864b;
import tencent.p029a9.C0865c;
import tencent.p155e8.CircularRevealCompat;
import tencent.p155e8.CircularRevealWidget;
import tencent.p458o0.ViewCompat;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.ArgbEvaluatorCompat;
import tencent.p682v7.ChildrenAlphaProperty;
import tencent.p682v7.DrawableAlphaProperty;
import tencent.p682v7.MotionSpec;
import tencent.p682v7.MotionTiming;
import tencent.p682v7.Positioning;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    public final Rect f2602c;

    /* renamed from: d */
    public final RectF f2603d;

    /* renamed from: e */
    public final RectF f2604e;

    /* renamed from: f */
    public final int[] f2605f;

    /* renamed from: g */
    public float f2606g;

    /* renamed from: h */
    public float f2607h;

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    /* loaded from: classes.dex */
    public class C0452a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f2608a;

        /* renamed from: b */
        public final /* synthetic */ View f2609b;

        /* renamed from: c */
        public final /* synthetic */ View f2610c;

        public C0452a(FabTransformationBehavior fabTransformationBehavior, boolean z, View view, View view2) {
            this.f2608a = z;
            this.f2609b = view;
            this.f2610c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f2608a) {
                this.f2609b.setVisibility(4);
                this.f2610c.setAlpha(1.0f);
                this.f2610c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f2608a) {
                this.f2609b.setVisibility(0);
                this.f2610c.setAlpha(0.0f);
                this.f2610c.setVisibility(4);
            }
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    /* loaded from: classes.dex */
    public static class C0453b {

        /* renamed from: a */
        public MotionSpec f2611a;

        /* renamed from: b */
        public Positioning f2612b;
    }

    public FabTransformationBehavior() {
        this.f2602c = new Rect();
        this.f2603d = new RectF();
        this.f2604e = new RectF();
        this.f2605f = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* renamed from: D */
    public AnimatorSet mo11639D(View view, View view2, boolean z, boolean z2) {
        C0453b bVar;
        ArrayList arrayList;
        CircularRevealWidget cVar;
        ArrayList arrayList2;
        MotionTiming iVar;
        Animator animator;
        ObjectAnimator objectAnimator;
        C0453b N = mo11635N(view2.getContext(), z);
        if (z) {
            this.f2606g = view.getTranslationX();
            this.f2607h = view.getTranslationY();
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        m11643L(view, view2, z, z2, N, arrayList3);
        RectF rectF = this.f2603d;
        m11642M(view, view2, z, z2, N, arrayList3, rectF);
        float width = rectF.width();
        float height = rectF.height();
        float F = m11649F(view, view2, N.f2612b);
        float G = m11648G(view, view2, N.f2612b);
        Pair<MotionTiming, MotionTiming> E = m11650E(F, G, z, N);
        MotionTiming iVar2 = (MotionTiming) E.first;
        MotionTiming iVar3 = (MotionTiming) E.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            F = this.f2606g;
        }
        fArr[0] = F;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            G = this.f2607h;
        }
        fArr2[0] = G;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        iVar2.m2295a(ofFloat);
        iVar3.m2295a(ofFloat2);
        arrayList3.add(ofFloat);
        arrayList3.add(ofFloat2);
        boolean z3 = view2 instanceof CircularRevealWidget;
        if (z3 && (view instanceof ImageView)) {
            CircularRevealWidget cVar2 = (CircularRevealWidget) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(NeuQuant.maxnetpos);
                    }
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f22487b, 0);
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f22487b, NeuQuant.maxnetpos);
                }
                objectAnimator.addUpdateListener(new tencent.p029a9.FabTransformationBehavior(this, view2));
                N.f2611a.m2297f("iconFade").m2295a(objectAnimator);
                arrayList3.add(objectAnimator);
                arrayList4.add(new C0864b(this, cVar2, drawable));
            }
        }
        if (!z3) {
            bVar = N;
            arrayList = arrayList4;
        } else {
            CircularRevealWidget cVar3 = (CircularRevealWidget) view2;
            Positioning jVar = N.f2612b;
            RectF rectF2 = this.f2603d;
            RectF rectF3 = this.f2604e;
            m11646I(view, rectF2);
            rectF2.offset(this.f2606g, this.f2607h);
            m11646I(view2, rectF3);
            rectF3.offset(-m11649F(view, view2, jVar), 0.0f);
            float centerX = rectF2.centerX() - rectF3.left;
            Positioning jVar2 = N.f2612b;
            RectF rectF4 = this.f2603d;
            RectF rectF5 = this.f2604e;
            m11646I(view, rectF4);
            rectF4.offset(this.f2606g, this.f2607h);
            m11646I(view2, rectF5);
            rectF5.offset(0.0f, -m11648G(view, view2, jVar2));
            float centerY = rectF4.centerY() - rectF5.top;
            ((FloatingActionButton) view).m11771g(this.f2602c);
            float width2 = this.f2602c.width() / 2.0f;
            MotionTiming f = N.f2611a.m2297f("expansion");
            if (z) {
                if (!z2) {
                    cVar3.setRevealInfo(new CircularRevealWidget.C1731e(centerX, centerY, width2));
                }
                if (z2) {
                    width2 = cVar3.getRevealInfo().f8447c;
                }
                float f2 = width2;
                animator = AnimatorSetCompat.m2318s(cVar3, centerX, centerY, AnimatorSetCompat.m2306y(centerX, centerY, 0.0f, 0.0f, width, height));
                animator.addListener(new C0865c(this, cVar3));
                iVar = f;
                long j = iVar.f22495a;
                int i = (int) centerX;
                int i2 = (int) centerY;
                if (j > 0) {
                    Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i, i2, f2, f2);
                    createCircularReveal.setStartDelay(0L);
                    createCircularReveal.setDuration(j);
                    arrayList3.add(createCircularReveal);
                }
                cVar = cVar3;
                arrayList2 = arrayList4;
                bVar = N;
            } else {
                MotionTiming iVar4 = f;
                float f3 = cVar3.getRevealInfo().f8447c;
                Animator s = AnimatorSetCompat.m2318s(cVar3, centerX, centerY, width2);
                long j2 = iVar4.f22495a;
                int i3 = (int) centerX;
                int i4 = (int) centerY;
                if (j2 > 0) {
                    Animator createCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i3, i4, f3, f3);
                    createCircularReveal2.setStartDelay(0L);
                    createCircularReveal2.setDuration(j2);
                    arrayList3.add(createCircularReveal2);
                }
                long j3 = iVar4.f22495a;
                long j4 = iVar4.f22496b;
                MotionSpec hVar = N.f2611a;
                int i5 = hVar.f22493a.f20933c;
                arrayList2 = arrayList4;
                bVar = N;
                long j5 = 0;
                for (int i6 = 0; i6 < i5; i6++) {
                    i5 = i5;
                    MotionTiming l = hVar.f22493a.m3226l(i6);
                    iVar4 = iVar4;
                    hVar = hVar;
                    cVar3 = cVar3;
                    i3 = i3;
                    j5 = Math.max(j5, l.f22495a + l.f22496b);
                }
                iVar = iVar4;
                cVar = cVar3;
                int i7 = i3;
                long j6 = j3 + j4;
                if (j6 < j5) {
                    Animator createCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i7, i4, width2, width2);
                    createCircularReveal3.setStartDelay(j6);
                    createCircularReveal3.setDuration(j5 - j6);
                    arrayList3.add(createCircularReveal3);
                }
                animator = s;
            }
            iVar.m2295a(animator);
            arrayList3.add(animator);
            arrayList = arrayList2;
            arrayList.add(new CircularRevealCompat(cVar));
        }
        m11644K(view, view2, z, z2, bVar, arrayList3);
        m11645J(view2, z, z2, bVar, arrayList3);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m2333k0(animatorSet, arrayList3);
        animatorSet.addListener(new C0452a(this, z, view2, view));
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList.get(i8));
        }
        return animatorSet;
    }

    /* renamed from: E */
    public final Pair<MotionTiming, MotionTiming> m11650E(float f, float f2, boolean z, C0453b bVar) {
        MotionTiming iVar;
        MotionTiming iVar2;
        int i;
        if (f == 0.0f || f2 == 0.0f) {
            iVar2 = bVar.f2611a.m2297f("translationXLinear");
            iVar = bVar.f2611a.m2297f("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || i <= 0)) {
            iVar2 = bVar.f2611a.m2297f("translationXCurveDownwards");
            iVar = bVar.f2611a.m2297f("translationYCurveDownwards");
        } else {
            iVar2 = bVar.f2611a.m2297f("translationXCurveUpwards");
            iVar = bVar.f2611a.m2297f("translationYCurveUpwards");
        }
        return new Pair<>(iVar2, iVar);
    }

    /* renamed from: F */
    public final float m11649F(View view, View view2, Positioning jVar) {
        RectF rectF = this.f2603d;
        RectF rectF2 = this.f2604e;
        m11646I(view, rectF);
        rectF.offset(this.f2606g, this.f2607h);
        m11646I(view2, rectF2);
        Objects.requireNonNull(jVar);
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    /* renamed from: G */
    public final float m11648G(View view, View view2, Positioning jVar) {
        RectF rectF = this.f2603d;
        RectF rectF2 = this.f2604e;
        m11646I(view, rectF);
        rectF.offset(this.f2606g, this.f2607h);
        m11646I(view2, rectF2);
        Objects.requireNonNull(jVar);
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    /* renamed from: H */
    public final float m11647H(C0453b bVar, MotionTiming iVar, float f, float f2) {
        long j = iVar.f22495a;
        long j2 = iVar.f22496b;
        MotionTiming f3 = bVar.f2611a.m2297f("expansion");
        return AnimationUtils.m2383a(f, f2, iVar.m2294b().getInterpolation(((float) (((f3.f22495a + f3.f22496b) + 17) - j)) / ((float) j2)));
    }

    /* renamed from: I */
    public final void m11646I(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f2605f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: J */
    public final void m11645J(View view, boolean z, boolean z2, C0453b bVar, List list) {
        ViewGroup viewGroup;
        ObjectAnimator objectAnimator;
        if (view instanceof ViewGroup) {
            boolean z3 = view instanceof CircularRevealWidget;
            View findViewById = view.findViewById(R.id.mtrl_child_content_container);
            if (findViewById != null) {
                viewGroup = m11641O(findViewById);
            } else if ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) {
                viewGroup = m11641O(((ViewGroup) view).getChildAt(0));
            } else {
                viewGroup = m11641O(view);
            }
            if (viewGroup != null) {
                if (z) {
                    if (!z2) {
                        ChildrenAlphaProperty.f22486a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    objectAnimator = ObjectAnimator.ofFloat(viewGroup, ChildrenAlphaProperty.f22486a, 1.0f);
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(viewGroup, ChildrenAlphaProperty.f22486a, 0.0f);
                }
                bVar.f2611a.m2297f("contentFade").m2295a(objectAnimator);
                list.add(objectAnimator);
            }
        }
    }

    /* renamed from: K */
    public final void m11644K(View view, View view2, boolean z, boolean z2, C0453b bVar, List list) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof CircularRevealWidget) {
            CircularRevealWidget cVar = (CircularRevealWidget) view2;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            ColorStateList backgroundTintList = view.getBackgroundTintList();
            int colorForState = backgroundTintList != null ? backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor()) : 0;
            int i = 16777215 & colorForState;
            if (z) {
                if (!z2) {
                    cVar.setCircularRevealScrimColor(colorForState);
                }
                objectAnimator = ObjectAnimator.ofInt(cVar, CircularRevealWidget.C1730d.f8444a, i);
            } else {
                objectAnimator = ObjectAnimator.ofInt(cVar, CircularRevealWidget.C1730d.f8444a, colorForState);
            }
            objectAnimator.setEvaluator(ArgbEvaluatorCompat.f22485a);
            bVar.f2611a.m2297f("color").m2295a(objectAnimator);
            list.add(objectAnimator);
        }
    }

    @TargetApi(21)
    /* renamed from: L */
    public final void m11643L(View view, View view2, boolean z, boolean z2, C0453b bVar, List list) {
        ObjectAnimator objectAnimator;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        float elevation = view2.getElevation() - view.getElevation();
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -elevation);
        }
        bVar.f2611a.m2297f("elevation").m2295a(objectAnimator);
        list.add(objectAnimator);
    }

    /* renamed from: M */
    public final void m11642M(View view, View view2, boolean z, boolean z2, C0453b bVar, List list, RectF rectF) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        float F = m11649F(view, view2, bVar.f2612b);
        float G = m11648G(view, view2, bVar.f2612b);
        Pair<MotionTiming, MotionTiming> E = m11650E(F, G, z, bVar);
        MotionTiming iVar = (MotionTiming) E.first;
        MotionTiming iVar2 = (MotionTiming) E.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-F);
                view2.setTranslationY(-G);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            float H = m11647H(bVar, iVar, -F, 0.0f);
            float H2 = m11647H(bVar, iVar2, -G, 0.0f);
            Rect rect = this.f2602c;
            view2.getWindowVisibleDisplayFrame(rect);
            RectF rectF2 = this.f2603d;
            rectF2.set(rect);
            RectF rectF3 = this.f2604e;
            m11646I(view2, rectF3);
            rectF3.offset(H, H2);
            rectF3.intersect(rectF2);
            rectF.set(rectF3);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -F);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -G);
        }
        iVar.m2295a(objectAnimator2);
        iVar2.m2295a(objectAnimator);
        list.add(objectAnimator2);
        list.add(objectAnimator);
    }

    /* renamed from: N */
    public abstract C0453b mo11635N(Context context, boolean z);

    /* renamed from: O */
    public final ViewGroup m11641O(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: d */
    public boolean mo11637d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: f */
    public void mo11640f(CoordinatorLayout.C0111f fVar) {
        if (fVar.f826h == 0) {
            fVar.f826h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2602c = new Rect();
        this.f2603d = new RectF();
        this.f2604e = new RectF();
        this.f2605f = new int[2];
    }
}
