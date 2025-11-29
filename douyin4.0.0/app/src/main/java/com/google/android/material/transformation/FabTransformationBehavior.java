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
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.C4209R;
import com.google.android.material.circularreveal.CircularRevealCompat;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.p222a.AnimatorSetCompat;
import com.google.android.material.p222a.ArgbEvaluatorCompat;
import com.google.android.material.p222a.C4213a;
import com.google.android.material.p222a.ChildrenAlphaProperty;
import com.google.android.material.p222a.DrawableAlphaProperty;
import com.google.android.material.p222a.MotionSpec;
import com.google.android.material.p222a.MotionTiming;
import com.google.android.material.p222a.Positioning;
import com.google.android.material.p226e.C4269a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: a */
    private final Rect f24839a;

    /* renamed from: b */
    private final RectF f24840b;

    /* renamed from: c */
    private final RectF f24841c;

    /* renamed from: d */
    private final int[] f24842d;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    /* loaded from: classes2.dex */
    public static class C4363a {

        /* renamed from: a */
        public MotionSpec f24854a;

        /* renamed from: b */
        public Positioning f24855b;
    }

    /* renamed from: a */
    protected abstract C4363a mo16895a(Context context, boolean z);

    public FabTransformationBehavior() {
        this.f24839a = new Rect();
        this.f24840b = new RectF();
        this.f24841c = new RectF();
        this.f24842d = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24839a = new Rect();
        this.f24840b = new RectF();
        this.f24841c = new RectF();
        this.f24842d = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: a */
    public boolean mo6087a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: a */
    public void mo16909a(@NonNull CoordinatorLayout.C0437c cVar) {
        if (cVar.f4038h == 0) {
            cVar.f4038h = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    /* renamed from: b */
    protected AnimatorSet mo16897b(final View view, final View view2, final boolean z, boolean z2) {
        C4363a a = mo16895a(view2.getContext(), z);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            m16912a(view, view2, z, z2, a, arrayList, arrayList2);
        }
        RectF rectF = this.f24840b;
        m16911a(view, view2, z, z2, a, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        m16905b(view, view2, z, z2, a, arrayList, arrayList2);
        m16913a(view, view2, z, z2, a, width, height, arrayList, arrayList2);
        m16902c(view, view2, z, z2, a, arrayList, arrayList2);
        m16899d(view, view2, z, z2, a, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m18108a(animatorSet, arrayList);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.1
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
    private void m16912a(View view, View view2, boolean z, boolean z2, C4363a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        float P = ViewCompat.m39102P(view2) - ViewCompat.m39102P(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-P);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -P);
        }
        aVar.f24854a.m18091b("elevation").m18089a((Animator) objectAnimator);
        list.add(objectAnimator);
    }

    /* renamed from: a */
    private void m16911a(View view, View view2, boolean z, boolean z2, C4363a aVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        MotionTiming iVar;
        MotionTiming iVar2;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        int i;
        float a = m16914a(view, view2, aVar.f24855b);
        float b = m16906b(view, view2, aVar.f24855b);
        if (a == 0.0f || b == 0.0f) {
            iVar2 = aVar.f24854a.m18091b("translationXLinear");
            iVar = aVar.f24854a.m18091b("translationYLinear");
        } else if ((!z || b >= 0.0f) && (z || i <= 0)) {
            iVar2 = aVar.f24854a.m18091b("translationXCurveDownwards");
            iVar = aVar.f24854a.m18091b("translationYCurveDownwards");
        } else {
            iVar2 = aVar.f24854a.m18091b("translationXCurveUpwards");
            iVar = aVar.f24854a.m18091b("translationYCurveUpwards");
        }
        if (z) {
            if (!z2) {
                view2.setTranslationX(-a);
                view2.setTranslationY(-b);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            m16910a(view2, aVar, iVar2, iVar, -a, -b, 0.0f, 0.0f, rectF);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -a);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -b);
        }
        iVar2.m18089a((Animator) objectAnimator2);
        iVar.m18089a((Animator) objectAnimator);
        list.add(objectAnimator2);
        list.add(objectAnimator);
    }

    /* renamed from: b */
    private void m16905b(View view, final View view2, boolean z, boolean z2, C4363a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if ((view2 instanceof CircularRevealWidget) && (view instanceof ImageView)) {
            final CircularRevealWidget bVar = (CircularRevealWidget) view2;
            final Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f23710a, 0);
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f23710a, 255);
                }
                objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.transformation.FabTransformationBehavior.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        view2.invalidate();
                    }
                });
                aVar.f24854a.m18091b("iconFade").m18089a((Animator) objectAnimator);
                list.add(objectAnimator);
                list2.add(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        bVar.setCircularRevealOverlayDrawable(drawable);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        bVar.setCircularRevealOverlayDrawable(null);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    private void m16913a(View view, View view2, boolean z, boolean z2, C4363a aVar, float f, float f2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (view2 instanceof CircularRevealWidget) {
            final CircularRevealWidget bVar = (CircularRevealWidget) view2;
            float c = m16903c(view, view2, aVar.f24855b);
            float d = m16900d(view, view2, aVar.f24855b);
            ((FloatingActionButton) view).m17537a(this.f24839a);
            float width = this.f24839a.width() / 2.0f;
            MotionTiming b = aVar.f24854a.m18091b("expansion");
            if (z) {
                if (!z2) {
                    bVar.setRevealInfo(new CircularRevealWidget.C4268d(c, d, width));
                }
                if (z2) {
                    width = bVar.getRevealInfo().f24171d;
                }
                animator = CircularRevealCompat.m17584a(bVar, c, d, C4269a.m17561a(c, d, 0.0f, 0.0f, f, f2));
                animator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.4
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        CircularRevealWidget.C4268d revealInfo = bVar.getRevealInfo();
                        revealInfo.f24171d = Float.MAX_VALUE;
                        bVar.setRevealInfo(revealInfo);
                    }
                });
                m16917a(view2, b.m18090a(), (int) c, (int) d, width, list);
            } else {
                float f3 = bVar.getRevealInfo().f24171d;
                Animator a = CircularRevealCompat.m17584a(bVar, c, d, width);
                int i = (int) c;
                int i2 = (int) d;
                m16917a(view2, b.m18090a(), i, i2, f3, list);
                m16916a(view2, b.m18090a(), b.m18087b(), aVar.f24854a.m18098a(), i, i2, width, list);
                animator = a;
            }
            b.m18089a(animator);
            list.add(animator);
            list2.add(CircularRevealCompat.m17585a(bVar));
        }
    }

    /* renamed from: c */
    private void m16902c(View view, View view2, boolean z, boolean z2, C4363a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof CircularRevealWidget) {
            CircularRevealWidget bVar = (CircularRevealWidget) view2;
            int d = m16901d(view);
            int i = 16777215 & d;
            if (z) {
                if (!z2) {
                    bVar.setCircularRevealScrimColor(d);
                }
                objectAnimator = ObjectAnimator.ofInt(bVar, CircularRevealWidget.C4267c.f24167a, i);
            } else {
                objectAnimator = ObjectAnimator.ofInt(bVar, CircularRevealWidget.C4267c.f24167a, d);
            }
            objectAnimator.setEvaluator(ArgbEvaluatorCompat.m18107a());
            aVar.f24854a.m18091b(TtmlNode.f19485z).m18089a((Animator) objectAnimator);
            list.add(objectAnimator);
        }
    }

    /* renamed from: d */
    private void m16899d(View view, View view2, boolean z, boolean z2, C4363a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup b;
        ObjectAnimator objectAnimator;
        if (view2 instanceof ViewGroup) {
            if ((!(view2 instanceof CircularRevealWidget) || CircularRevealHelper.f24149d != 0) && (b = m16907b(view2)) != null) {
                if (z) {
                    if (!z2) {
                        ChildrenAlphaProperty.f23709a.set(b, Float.valueOf(0.0f));
                    }
                    objectAnimator = ObjectAnimator.ofFloat(b, ChildrenAlphaProperty.f23709a, 1.0f);
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(b, ChildrenAlphaProperty.f23709a, 0.0f);
                }
                aVar.f24854a.m18091b("contentFade").m18089a((Animator) objectAnimator);
                list.add(objectAnimator);
            }
        }
    }

    /* renamed from: a */
    private float m16914a(View view, View view2, Positioning jVar) {
        float f;
        RectF rectF = this.f24840b;
        RectF rectF2 = this.f24841c;
        m16915a(view, rectF);
        m16915a(view2, rectF2);
        int i = jVar.f23723a & 7;
        if (i == 1) {
            f = rectF2.centerX() - rectF.centerX();
        } else if (i != 3) {
            f = i != 5 ? 0.0f : rectF2.right - rectF.right;
        } else {
            f = rectF2.left - rectF.left;
        }
        return f + jVar.f23724b;
    }

    /* renamed from: b */
    private float m16906b(View view, View view2, Positioning jVar) {
        float f;
        RectF rectF = this.f24840b;
        RectF rectF2 = this.f24841c;
        m16915a(view, rectF);
        m16915a(view2, rectF2);
        int i = jVar.f23723a & 112;
        if (i == 16) {
            f = rectF2.centerY() - rectF.centerY();
        } else if (i != 48) {
            f = i != 80 ? 0.0f : rectF2.bottom - rectF.bottom;
        } else {
            f = rectF2.top - rectF.top;
        }
        return f + jVar.f23725c;
    }

    /* renamed from: a */
    private void m16915a(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f24842d;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: c */
    private float m16903c(View view, View view2, Positioning jVar) {
        RectF rectF = this.f24840b;
        RectF rectF2 = this.f24841c;
        m16915a(view, rectF);
        m16915a(view2, rectF2);
        rectF2.offset(-m16914a(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: d */
    private float m16900d(View view, View view2, Positioning jVar) {
        RectF rectF = this.f24840b;
        RectF rectF2 = this.f24841c;
        m16915a(view, rectF);
        m16915a(view2, rectF2);
        rectF2.offset(0.0f, -m16906b(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    /* renamed from: a */
    private void m16910a(View view, C4363a aVar, MotionTiming iVar, MotionTiming iVar2, float f, float f2, float f3, float f4, RectF rectF) {
        float a = m16908a(aVar, iVar, f, f3);
        float a2 = m16908a(aVar, iVar2, f2, f4);
        Rect rect = this.f24839a;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f24840b;
        rectF2.set(rect);
        RectF rectF3 = this.f24841c;
        m16915a(view, rectF3);
        rectF3.offset(a, a2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: a */
    private float m16908a(C4363a aVar, MotionTiming iVar, float f, float f2) {
        long a = iVar.m18090a();
        long b = iVar.m18087b();
        MotionTiming b2 = aVar.f24854a.m18091b("expansion");
        return C4213a.m18110a(f, f2, iVar.m18085c().getInterpolation(((float) (((b2.m18090a() + b2.m18087b()) + 17) - a)) / ((float) b)));
    }

    @Nullable
    /* renamed from: b */
    private ViewGroup m16907b(View view) {
        View findViewById = view.findViewById(C4209R.C4211id.mtrl_child_content_container);
        if (findViewById != null) {
            return m16904c(findViewById);
        }
        if ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) {
            return m16904c(((ViewGroup) view).getChildAt(0));
        }
        return m16904c(view);
    }

    @Nullable
    /* renamed from: c */
    private ViewGroup m16904c(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* renamed from: d */
    private int m16901d(View view) {
        ColorStateList aa = ViewCompat.m39041aa(view);
        if (aa != null) {
            return aa.getColorForState(view.getDrawableState(), aa.getDefaultColor());
        }
        return 0;
    }

    /* renamed from: a */
    private void m16917a(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21 && j > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j);
            list.add(createCircularReveal);
        }
    }

    /* renamed from: a */
    private void m16916a(View view, long j, long j2, long j3, int i, int i2, float f, List<Animator> list) {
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
