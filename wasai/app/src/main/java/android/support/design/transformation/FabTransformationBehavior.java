package android.support.design.transformation;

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
import android.support.design.C0101a;
import android.support.design.p015a.AnimationUtils;
import android.support.design.p015a.AnimatorSetCompat;
import android.support.design.p015a.ArgbEvaluatorCompat;
import android.support.design.p015a.ChildrenAlphaProperty;
import android.support.design.p015a.DrawableAlphaProperty;
import android.support.design.p015a.MotionSpec;
import android.support.design.p015a.MotionTiming;
import android.support.design.p015a.Positioning;
import android.support.design.p017c.CircularRevealCompat;
import android.support.design.p017c.CircularRevealHelper;
import android.support.design.p017c.CircularRevealWidget;
import android.support.design.widget.CoordinatorLayout;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.MathUtils;
import android.support.p025v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.imsdk.TIMImageElem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: a */
    private final Rect f1018a;

    /* renamed from: b */
    private final RectF f1019b;

    /* renamed from: c */
    private final RectF f1020c;

    /* renamed from: d */
    private final int[] f1021d;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: android.support.design.transformation.FabTransformationBehavior$a */
    /* loaded from: classes.dex */
    public static class C0138a {

        /* renamed from: a */
        public MotionSpec f1033a;

        /* renamed from: b */
        public Positioning f1034b;
    }

    /* renamed from: a */
    protected abstract C0138a mo25438a(Context context, boolean z);

    public FabTransformationBehavior() {
        this.f1018a = new Rect();
        this.f1019b = new RectF();
        this.f1020c = new RectF();
        this.f1021d = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1018a = new Rect();
        this.f1019b = new RectF();
        this.f1020c = new RectF();
        this.f1021d = new int[2];
    }

    @Override // android.support.design.transformation.ExpandableBehavior, android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo3536a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public void mo25203a(CoordinatorLayout.C0179e eVar) {
        if (eVar.f1197h == 0) {
            eVar.f1197h = 80;
        }
    }

    @Override // android.support.design.transformation.ExpandableTransformationBehavior
    /* renamed from: b */
    protected AnimatorSet mo25439b(final View view, final View view2, final boolean z, boolean z2) {
        C0138a a = mo25438a(view2.getContext(), z);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            m25450a(view, view2, z, z2, a, arrayList, arrayList2);
        }
        RectF rectF = this.f1019b;
        m25449a(view, view2, z, z2, a, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        m25446b(view, view2, z, z2, a, arrayList, arrayList2);
        m25451a(view, view2, z, z2, a, width, height, arrayList, arrayList2);
        m25443c(view, view2, z, z2, a, arrayList, arrayList2);
        m25441d(view, view2, z, z2, a, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m25650a(animatorSet, arrayList);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.transformation.FabTransformationBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (z) {
                    view2.setVisibility(0);
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!z) {
                    view2.setVisibility(4);
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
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
    /* renamed from: a */
    private void m25450a(View view, View view2, boolean z, boolean z2, C0138a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        float l = ViewCompat.m23662l(view2) - ViewCompat.m23662l(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-l);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -l);
        }
        aVar.f1033a.m25634b("elevation").m25632a((Animator) objectAnimator);
        list.add(objectAnimator);
    }

    /* renamed from: a */
    private void m25449a(View view, View view2, boolean z, boolean z2, C0138a aVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        MotionTiming iVar;
        MotionTiming iVar2;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        int i;
        float a = m25452a(view, view2, aVar.f1034b);
        float b = m25447b(view, view2, aVar.f1034b);
        if (a == 0.0f || b == 0.0f) {
            iVar2 = aVar.f1033a.m25634b("translationXLinear");
            iVar = aVar.f1033a.m25634b("translationYLinear");
        } else if ((!z || b >= 0.0f) && (z || i <= 0)) {
            iVar2 = aVar.f1033a.m25634b("translationXCurveDownwards");
            iVar = aVar.f1033a.m25634b("translationYCurveDownwards");
        } else {
            iVar2 = aVar.f1033a.m25634b("translationXCurveUpwards");
            iVar = aVar.f1033a.m25634b("translationYCurveUpwards");
        }
        if (z) {
            if (!z2) {
                view2.setTranslationX(-a);
                view2.setTranslationY(-b);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            m25453a(view2, aVar, iVar2, iVar, -a, -b, 0.0f, 0.0f, rectF);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -a);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -b);
        }
        iVar2.m25632a((Animator) objectAnimator2);
        iVar.m25632a((Animator) objectAnimator);
        list.add(objectAnimator2);
        list.add(objectAnimator);
    }

    /* renamed from: b */
    private void m25446b(View view, final View view2, boolean z, boolean z2, C0138a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if ((view2 instanceof CircularRevealWidget) && (view instanceof ImageView)) {
            final CircularRevealWidget dVar = (CircularRevealWidget) view2;
            final Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
                    }
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f829a, 0);
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f829a, TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
                }
                objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.transformation.FabTransformationBehavior.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        view2.invalidate();
                    }
                });
                aVar.f1033a.m25634b("iconFade").m25632a((Animator) objectAnimator);
                list.add(objectAnimator);
                list2.add(new AnimatorListenerAdapter() { // from class: android.support.design.transformation.FabTransformationBehavior.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        dVar.setCircularRevealOverlayDrawable(drawable);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        dVar.setCircularRevealOverlayDrawable(null);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    private void m25451a(View view, View view2, boolean z, boolean z2, C0138a aVar, float f, float f2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (view2 instanceof CircularRevealWidget) {
            final CircularRevealWidget dVar = (CircularRevealWidget) view2;
            float c = m25444c(view, view2, aVar.f1034b);
            float d = m25442d(view, view2, aVar.f1034b);
            ((FloatingActionButton) view).m25223a(this.f1018a);
            float width = this.f1018a.width() / 2.0f;
            MotionTiming b = aVar.f1033a.m25634b("expansion");
            if (z) {
                if (!z2) {
                    dVar.setRevealInfo(new CircularRevealWidget.C0124d(c, d, width));
                }
                if (z2) {
                    width = dVar.getRevealInfo().f924c;
                }
                animator = CircularRevealCompat.m25549a(dVar, c, d, MathUtils.m24982a(c, d, 0.0f, 0.0f, f, f2));
                animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.transformation.FabTransformationBehavior.4
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        CircularRevealWidget.C0124d revealInfo = dVar.getRevealInfo();
                        revealInfo.f924c = Float.MAX_VALUE;
                        dVar.setRevealInfo(revealInfo);
                    }
                });
                m25456a(view2, b.m25633a(), (int) c, (int) d, width, list);
            } else {
                float f3 = dVar.getRevealInfo().f924c;
                Animator a = CircularRevealCompat.m25549a(dVar, c, d, width);
                int i = (int) c;
                int i2 = (int) d;
                m25456a(view2, b.m25633a(), i, i2, f3, list);
                m25455a(view2, b.m25633a(), b.m25630b(), aVar.f1033a.m25640a(), i, i2, width, list);
                animator = a;
            }
            b.m25632a(animator);
            list.add(animator);
            list2.add(CircularRevealCompat.m25550a(dVar));
        }
    }

    /* renamed from: c */
    private void m25443c(View view, View view2, boolean z, boolean z2, C0138a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof CircularRevealWidget) {
            CircularRevealWidget dVar = (CircularRevealWidget) view2;
            int c = m25445c(view);
            int i = 16777215 & c;
            if (z) {
                if (!z2) {
                    dVar.setCircularRevealScrimColor(c);
                }
                objectAnimator = ObjectAnimator.ofInt(dVar, CircularRevealWidget.C0123c.f921a, i);
            } else {
                objectAnimator = ObjectAnimator.ofInt(dVar, CircularRevealWidget.C0123c.f921a, c);
            }
            objectAnimator.setEvaluator(ArgbEvaluatorCompat.m25649a());
            aVar.f1033a.m25634b("color").m25632a((Animator) objectAnimator);
            list.add(objectAnimator);
        }
    }

    /* renamed from: d */
    private void m25441d(View view, View view2, boolean z, boolean z2, C0138a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup a;
        ObjectAnimator objectAnimator;
        if (view2 instanceof ViewGroup) {
            if ((!(view2 instanceof CircularRevealWidget) || CircularRevealHelper.f908a != 0) && (a = m25457a(view2)) != null) {
                if (z) {
                    if (!z2) {
                        ChildrenAlphaProperty.f828a.set(a, Float.valueOf(0.0f));
                    }
                    objectAnimator = ObjectAnimator.ofFloat(a, ChildrenAlphaProperty.f828a, 1.0f);
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(a, ChildrenAlphaProperty.f828a, 0.0f);
                }
                aVar.f1033a.m25634b("contentFade").m25632a((Animator) objectAnimator);
                list.add(objectAnimator);
            }
        }
    }

    /* renamed from: a */
    private float m25452a(View view, View view2, Positioning jVar) {
        float f;
        RectF rectF = this.f1019b;
        RectF rectF2 = this.f1020c;
        m25454a(view, rectF);
        m25454a(view2, rectF2);
        int i = jVar.f841a & 7;
        if (i == 1) {
            f = rectF2.centerX() - rectF.centerX();
        } else if (i != 3) {
            f = i != 5 ? 0.0f : rectF2.right - rectF.right;
        } else {
            f = rectF2.left - rectF.left;
        }
        return f + jVar.f842b;
    }

    /* renamed from: b */
    private float m25447b(View view, View view2, Positioning jVar) {
        float f;
        RectF rectF = this.f1019b;
        RectF rectF2 = this.f1020c;
        m25454a(view, rectF);
        m25454a(view2, rectF2);
        int i = jVar.f841a & 112;
        if (i == 16) {
            f = rectF2.centerY() - rectF.centerY();
        } else if (i != 48) {
            f = i != 80 ? 0.0f : rectF2.bottom - rectF.bottom;
        } else {
            f = rectF2.top - rectF.top;
        }
        return f + jVar.f843c;
    }

    /* renamed from: a */
    private void m25454a(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f1021d;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: c */
    private float m25444c(View view, View view2, Positioning jVar) {
        RectF rectF = this.f1019b;
        RectF rectF2 = this.f1020c;
        m25454a(view, rectF);
        m25454a(view2, rectF2);
        rectF2.offset(-m25452a(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: d */
    private float m25442d(View view, View view2, Positioning jVar) {
        RectF rectF = this.f1019b;
        RectF rectF2 = this.f1020c;
        m25454a(view, rectF);
        m25454a(view2, rectF2);
        rectF2.offset(0.0f, -m25447b(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    /* renamed from: a */
    private void m25453a(View view, C0138a aVar, MotionTiming iVar, MotionTiming iVar2, float f, float f2, float f3, float f4, RectF rectF) {
        float a = m25458a(aVar, iVar, f, f3);
        float a2 = m25458a(aVar, iVar2, f2, f4);
        Rect rect = this.f1018a;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f1019b;
        rectF2.set(rect);
        RectF rectF3 = this.f1020c;
        m25454a(view, rectF3);
        rectF3.offset(a, a2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: a */
    private float m25458a(C0138a aVar, MotionTiming iVar, float f, float f2) {
        long a = iVar.m25633a();
        long b = iVar.m25630b();
        MotionTiming b2 = aVar.f1033a.m25634b("expansion");
        return AnimationUtils.m25652a(f, f2, iVar.m25628c().getInterpolation(((float) (((b2.m25633a() + b2.m25630b()) + 17) - a)) / ((float) b)));
    }

    /* renamed from: a */
    private ViewGroup m25457a(View view) {
        View findViewById = view.findViewById(C0101a.C0106e.mtrl_child_content_container);
        if (findViewById != null) {
            return m25448b(findViewById);
        }
        if ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) {
            return m25448b(((ViewGroup) view).getChildAt(0));
        }
        return m25448b(view);
    }

    /* renamed from: b */
    private ViewGroup m25448b(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* renamed from: c */
    private int m25445c(View view) {
        ColorStateList s = ViewCompat.m23655s(view);
        if (s != null) {
            return s.getColorForState(view.getDrawableState(), s.getDefaultColor());
        }
        return 0;
    }

    /* renamed from: a */
    private void m25456a(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21 && j > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j);
            list.add(createCircularReveal);
        }
    }

    /* renamed from: a */
    private void m25455a(View view, long j, long j2, long j3, int i, int i2, float f, List<Animator> list) {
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
