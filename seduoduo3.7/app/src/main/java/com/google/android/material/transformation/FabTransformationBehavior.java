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
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.google.android.material.animation.ChildrenAlphaProperty;
import com.google.android.material.animation.DrawableAlphaProperty;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.MotionTiming;
import com.google.android.material.animation.Positioning;
import com.google.android.material.circularreveal.CircularRevealCompat;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.math.MathUtils;
import java.util.ArrayList;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    public final Rect f24010c;

    /* renamed from: d */
    public final RectF f24011d;

    /* renamed from: e */
    public final RectF f24012e;

    /* renamed from: f */
    public final int[] f24013f;

    /* renamed from: g */
    public float f24014g;

    /* renamed from: h */
    public float f24015h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class FabTransformationSpec {
        @Nullable

        /* renamed from: a */
        public MotionSpec f24023a;

        /* renamed from: b */
        public Positioning f24024b;
    }

    public FabTransformationBehavior() {
        this.f24010c = new Rect();
        this.f24011d = new RectF();
        this.f24012e = new RectF();
        this.f24013f = new int[2];
    }

    /* renamed from: a */
    public abstract FabTransformationSpec mo19366a(Context context, boolean z);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: a */
    public boolean mo19369a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    /* renamed from: b */
    public AnimatorSet mo19368b(@NonNull final View view, @NonNull final View view2, final boolean z, boolean z2) {
        FabTransformationSpec a = mo19366a(view2.getContext(), z);
        if (z) {
            this.f24014g = view.getTranslationX();
            this.f24015h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            m19373c(view, view2, z, z2, a, arrayList, arrayList2);
        }
        RectF rectF = this.f24011d;
        m19383a(view, view2, z, z2, a, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        m19386a(view, view2, z, a, arrayList);
        m19371d(view, view2, z, z2, a, arrayList, arrayList2);
        m19385a(view, view2, z, z2, a, width, height, arrayList, arrayList2);
        m19376b(view, view2, z, z2, a, arrayList, arrayList2);
        m19384a(view, view2, z, z2, a, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m21827a(animatorSet, arrayList);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!z) {
                    view2.setVisibility(4);
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (z) {
                    view2.setVisibility(0);
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
            }
        });
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener(arrayList2.get(i));
        }
        return animatorSet;
    }

    @TargetApi(21)
    /* renamed from: c */
    public final void m19373c(View view, @NonNull View view2, boolean z, boolean z2, @NonNull FabTransformationSpec fabTransformationSpec, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        float m = ViewCompat.m39596m(view2) - ViewCompat.m39596m(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-m);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -m);
        }
        fabTransformationSpec.f24023a.m21808b("elevation").m21804a((Animator) objectAnimator);
        list.add(objectAnimator);
    }

    /* renamed from: d */
    public final void m19371d(View view, final View view2, boolean z, boolean z2, @NonNull FabTransformationSpec fabTransformationSpec, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if ((view2 instanceof CircularRevealWidget) && (view instanceof ImageView)) {
            final CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
            final Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f22139a, 0);
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f22139a, 255);
                }
                objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.transformation.FabTransformationBehavior.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        view2.invalidate();
                    }
                });
                fabTransformationSpec.f24023a.m21808b("iconFade").m21804a((Animator) objectAnimator);
                list.add(objectAnimator);
                list2.add(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        circularRevealWidget.setCircularRevealOverlayDrawable(null);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        circularRevealWidget.setCircularRevealOverlayDrawable(drawable);
                    }
                });
            }
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24010c = new Rect();
        this.f24011d = new RectF();
        this.f24012e = new RectF();
        this.f24013f = new int[2];
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: a */
    public void mo19381a(@NonNull CoordinatorLayout.LayoutParams layoutParams) {
        if (layoutParams.f2945h == 0) {
            layoutParams.f2945h = 80;
        }
    }

    /* renamed from: c */
    public final float m19374c(@NonNull View view, @NonNull View view2, @NonNull Positioning positioning) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.f24011d;
        RectF rectF2 = this.f24012e;
        m19388a(view, rectF);
        m19378b(view2, rectF2);
        int i = positioning.f22152a & 7;
        if (i == 1) {
            f3 = rectF2.centerX();
            f2 = rectF.centerX();
        } else if (i == 3) {
            f3 = rectF2.left;
            f2 = rectF.left;
        } else if (i != 5) {
            f = 0.0f;
            return f + positioning.f22153b;
        } else {
            f3 = rectF2.right;
            f2 = rectF.right;
        }
        f = f3 - f2;
        return f + positioning.f22153b;
    }

    /* renamed from: a */
    public final void m19386a(@NonNull View view, @NonNull View view2, boolean z, @NonNull FabTransformationSpec fabTransformationSpec, @NonNull List<Animator> list) {
        float c = m19374c(view, view2, fabTransformationSpec.f24024b);
        float d = m19372d(view, view2, fabTransformationSpec.f24024b);
        Pair<MotionTiming, MotionTiming> a = m19392a(c, d, z, fabTransformationSpec);
        MotionTiming motionTiming = (MotionTiming) a.first;
        MotionTiming motionTiming2 = (MotionTiming) a.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            c = this.f24014g;
        }
        fArr[0] = c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            d = this.f24015h;
        }
        fArr2[0] = d;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        motionTiming.m21804a((Animator) ofFloat);
        motionTiming2.m21804a((Animator) ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    /* renamed from: d */
    public final float m19372d(@NonNull View view, @NonNull View view2, @NonNull Positioning positioning) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.f24011d;
        RectF rectF2 = this.f24012e;
        m19388a(view, rectF);
        m19378b(view2, rectF2);
        int i = positioning.f22152a & 112;
        if (i == 16) {
            f3 = rectF2.centerY();
            f2 = rectF.centerY();
        } else if (i == 48) {
            f3 = rectF2.top;
            f2 = rectF.top;
        } else if (i != 80) {
            f = 0.0f;
            return f + positioning.f22154c;
        } else {
            f3 = rectF2.bottom;
            f2 = rectF.bottom;
        }
        f = f3 - f2;
        return f + positioning.f22154c;
    }

    @Nullable
    /* renamed from: c */
    public final ViewGroup m19375c(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* renamed from: a */
    public final void m19383a(@NonNull View view, @NonNull View view2, boolean z, boolean z2, @NonNull FabTransformationSpec fabTransformationSpec, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2, @NonNull RectF rectF) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        float c = m19374c(view, view2, fabTransformationSpec.f24024b);
        float d = m19372d(view, view2, fabTransformationSpec.f24024b);
        Pair<MotionTiming, MotionTiming> a = m19392a(c, d, z, fabTransformationSpec);
        MotionTiming motionTiming = (MotionTiming) a.first;
        MotionTiming motionTiming2 = (MotionTiming) a.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-c);
                view2.setTranslationY(-d);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            m19382a(view2, fabTransformationSpec, motionTiming, motionTiming2, -c, -d, 0.0f, 0.0f, rectF);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -c);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -d);
        }
        motionTiming.m21804a((Animator) objectAnimator2);
        motionTiming2.m21804a((Animator) objectAnimator);
        list.add(objectAnimator2);
        list.add(objectAnimator);
    }

    /* renamed from: b */
    public final void m19376b(@NonNull View view, View view2, boolean z, boolean z2, @NonNull FabTransformationSpec fabTransformationSpec, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof CircularRevealWidget) {
            CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
            int b = m19379b(view);
            int i = 16777215 & b;
            if (z) {
                if (!z2) {
                    circularRevealWidget.setCircularRevealScrimColor(b);
                }
                objectAnimator = ObjectAnimator.ofInt(circularRevealWidget, CircularRevealWidget.CircularRevealScrimColorProperty.f22642a, i);
            } else {
                objectAnimator = ObjectAnimator.ofInt(circularRevealWidget, CircularRevealWidget.CircularRevealScrimColorProperty.f22642a, b);
            }
            objectAnimator.setEvaluator(ArgbEvaluatorCompat.m21826a());
            fabTransformationSpec.f24023a.m21808b("color").m21804a((Animator) objectAnimator);
            list.add(objectAnimator);
        }
    }

    /* renamed from: b */
    public final void m19378b(@NonNull View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f24013f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: a */
    public final void m19385a(@NonNull View view, View view2, boolean z, boolean z2, @NonNull FabTransformationSpec fabTransformationSpec, float f, float f2, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (view2 instanceof CircularRevealWidget) {
            final CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
            float a = m19387a(view, view2, fabTransformationSpec.f24024b);
            float b = m19377b(view, view2, fabTransformationSpec.f24024b);
            ((FloatingActionButton) view).m20790a(this.f24010c);
            float width = this.f24010c.width() / 2.0f;
            MotionTiming b2 = fabTransformationSpec.f24023a.m21808b("expansion");
            if (z) {
                if (!z2) {
                    circularRevealWidget.setRevealInfo(new CircularRevealWidget.RevealInfo(a, b, width));
                }
                if (z2) {
                    width = circularRevealWidget.getRevealInfo().f22645c;
                }
                animator = CircularRevealCompat.m21090a(circularRevealWidget, a, b, MathUtils.m20467a(a, b, 0.0f, 0.0f, f, f2));
                animator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.4
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        CircularRevealWidget.RevealInfo revealInfo = circularRevealWidget.getRevealInfo();
                        revealInfo.f22645c = Float.MAX_VALUE;
                        circularRevealWidget.setRevealInfo(revealInfo);
                    }
                });
                m19390a(view2, b2.m21805a(), (int) a, (int) b, width, list);
            } else {
                float f3 = circularRevealWidget.getRevealInfo().f22645c;
                Animator a2 = CircularRevealCompat.m21090a(circularRevealWidget, a, b, width);
                int i = (int) a;
                int i2 = (int) b;
                m19390a(view2, b2.m21805a(), i, i2, f3, list);
                m19389a(view2, b2.m21805a(), b2.m21802b(), fabTransformationSpec.f24023a.m21818a(), i, i2, width, list);
                animator = a2;
            }
            b2.m21804a(animator);
            list.add(animator);
            list2.add(CircularRevealCompat.m21091a(circularRevealWidget));
        }
    }

    /* renamed from: b */
    public final float m19377b(@NonNull View view, @NonNull View view2, @NonNull Positioning positioning) {
        RectF rectF = this.f24011d;
        RectF rectF2 = this.f24012e;
        m19388a(view, rectF);
        m19378b(view2, rectF2);
        rectF2.offset(0.0f, -m19372d(view, view2, positioning));
        return rectF.centerY() - rectF2.top;
    }

    /* renamed from: b */
    public final int m19379b(@NonNull View view) {
        ColorStateList i = ViewCompat.m39601i(view);
        if (i != null) {
            return i.getColorForState(view.getDrawableState(), i.getDefaultColor());
        }
        return 0;
    }

    /* renamed from: a */
    public final void m19384a(View view, View view2, boolean z, boolean z2, @NonNull FabTransformationSpec fabTransformationSpec, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup a;
        ObjectAnimator objectAnimator;
        if (view2 instanceof ViewGroup) {
            if ((!(view2 instanceof CircularRevealWidget) || CircularRevealHelper.f22627a != 0) && (a = m19391a(view2)) != null) {
                if (z) {
                    if (!z2) {
                        ChildrenAlphaProperty.f22138a.set(a, Float.valueOf(0.0f));
                    }
                    objectAnimator = ObjectAnimator.ofFloat(a, ChildrenAlphaProperty.f22138a, 1.0f);
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(a, ChildrenAlphaProperty.f22138a, 0.0f);
                }
                fabTransformationSpec.f24023a.m21808b("contentFade").m21804a((Animator) objectAnimator);
                list.add(objectAnimator);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public final Pair<MotionTiming, MotionTiming> m19392a(float f, float f2, boolean z, @NonNull FabTransformationSpec fabTransformationSpec) {
        MotionTiming motionTiming;
        MotionTiming motionTiming2;
        int i;
        if (f == 0.0f || f2 == 0.0f) {
            motionTiming2 = fabTransformationSpec.f24023a.m21808b("translationXLinear");
            motionTiming = fabTransformationSpec.f24023a.m21808b("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || i <= 0)) {
            motionTiming2 = fabTransformationSpec.f24023a.m21808b("translationXCurveDownwards");
            motionTiming = fabTransformationSpec.f24023a.m21808b("translationYCurveDownwards");
        } else {
            motionTiming2 = fabTransformationSpec.f24023a.m21808b("translationXCurveUpwards");
            motionTiming = fabTransformationSpec.f24023a.m21808b("translationYCurveUpwards");
        }
        return new Pair<>(motionTiming2, motionTiming);
    }

    /* renamed from: a */
    public final void m19388a(@NonNull View view, @NonNull RectF rectF) {
        m19378b(view, rectF);
        rectF.offset(this.f24014g, this.f24015h);
    }

    /* renamed from: a */
    public final float m19387a(@NonNull View view, @NonNull View view2, @NonNull Positioning positioning) {
        RectF rectF = this.f24011d;
        RectF rectF2 = this.f24012e;
        m19388a(view, rectF);
        m19378b(view2, rectF2);
        rectF2.offset(-m19374c(view, view2, positioning), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: a */
    public final void m19382a(@NonNull View view, @NonNull FabTransformationSpec fabTransformationSpec, @NonNull MotionTiming motionTiming, @NonNull MotionTiming motionTiming2, float f, float f2, float f3, float f4, @NonNull RectF rectF) {
        float a = m19380a(fabTransformationSpec, motionTiming, f, f3);
        float a2 = m19380a(fabTransformationSpec, motionTiming2, f2, f4);
        Rect rect = this.f24010c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f24011d;
        rectF2.set(rect);
        RectF rectF3 = this.f24012e;
        m19378b(view, rectF3);
        rectF3.offset(a, a2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: a */
    public final float m19380a(@NonNull FabTransformationSpec fabTransformationSpec, @NonNull MotionTiming motionTiming, float f, float f2) {
        long a = motionTiming.m21805a();
        long b = motionTiming.m21802b();
        MotionTiming b2 = fabTransformationSpec.f24023a.m21808b("expansion");
        return AnimationUtils.m21830a(f, f2, motionTiming.m21800c().getInterpolation(((float) (((b2.m21805a() + b2.m21802b()) + 17) - a)) / ((float) b)));
    }

    @Nullable
    /* renamed from: a */
    public final ViewGroup m19391a(@NonNull View view) {
        View findViewById = view.findViewById(C3162R.C3166id.mtrl_child_content_container);
        if (findViewById != null) {
            return m19375c(findViewById);
        }
        if ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) {
            return m19375c(((ViewGroup) view).getChildAt(0));
        }
        return m19375c(view);
    }

    /* renamed from: a */
    public final void m19390a(View view, long j, int i, int i2, float f, @NonNull List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21 && j > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j);
            list.add(createCircularReveal);
        }
    }

    /* renamed from: a */
    public final void m19389a(View view, long j, long j2, long j3, int i, int i2, float f, @NonNull List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21) {
            long j4 = j + j2;
            if (j4 < j3) {
                Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
                createCircularReveal.setStartDelay(j4);
                createCircularReveal.setDuration(j3 - j4);
                list.add(createCircularReveal);
            }
        }
    }
}
