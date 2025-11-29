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
import com.google.android.material.C3846R;
import com.google.android.material.circularreveal.CircularRevealCompat;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.p202a.AnimatorSetCompat;
import com.google.android.material.p202a.ArgbEvaluatorCompat;
import com.google.android.material.p202a.C3850a;
import com.google.android.material.p202a.ChildrenAlphaProperty;
import com.google.android.material.p202a.DrawableAlphaProperty;
import com.google.android.material.p202a.MotionSpec;
import com.google.android.material.p202a.MotionTiming;
import com.google.android.material.p202a.Positioning;
import com.google.android.material.p206e.C3906a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: a */
    private final Rect f22813a;

    /* renamed from: b */
    private final RectF f22814b;

    /* renamed from: c */
    private final RectF f22815c;

    /* renamed from: d */
    private final int[] f22816d;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    /* loaded from: classes.dex */
    public static class C4000a {

        /* renamed from: a */
        public MotionSpec f22828a;

        /* renamed from: b */
        public Positioning f22829b;
    }

    /* renamed from: a */
    protected abstract C4000a mo14310a(Context context, boolean z);

    public FabTransformationBehavior() {
        this.f22813a = new Rect();
        this.f22814b = new RectF();
        this.f22815c = new RectF();
        this.f22816d = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22813a = new Rect();
        this.f22814b = new RectF();
        this.f22815c = new RectF();
        this.f22816d = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: a */
    public boolean mo6158a(CoordinatorLayout coordinatorLayout, View view, View view2) {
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
    public void mo14324a(@NonNull CoordinatorLayout.C0324c cVar) {
        if (cVar.f2710h == 0) {
            cVar.f2710h = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    /* renamed from: b */
    protected AnimatorSet mo14312b(final View view, final View view2, final boolean z, boolean z2) {
        C4000a a = mo14310a(view2.getContext(), z);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            m14327a(view, view2, z, z2, a, arrayList, arrayList2);
        }
        RectF rectF = this.f22814b;
        m14326a(view, view2, z, z2, a, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        m14320b(view, view2, z, z2, a, arrayList, arrayList2);
        m14328a(view, view2, z, z2, a, width, height, arrayList, arrayList2);
        m14317c(view, view2, z, z2, a, arrayList, arrayList2);
        m14314d(view, view2, z, z2, a, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m15523a(animatorSet, arrayList);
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
    private void m14327a(View view, View view2, boolean z, boolean z2, C4000a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        float P = ViewCompat.m35334P(view2) - ViewCompat.m35334P(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-P);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -P);
        }
        aVar.f22828a.m15506b("elevation").m15504a((Animator) objectAnimator);
        list.add(objectAnimator);
    }

    /* renamed from: a */
    private void m14326a(View view, View view2, boolean z, boolean z2, C4000a aVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        MotionTiming iVar;
        MotionTiming iVar2;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        int i;
        float a = m14329a(view, view2, aVar.f22829b);
        float b = m14321b(view, view2, aVar.f22829b);
        if (a == 0.0f || b == 0.0f) {
            iVar2 = aVar.f22828a.m15506b("translationXLinear");
            iVar = aVar.f22828a.m15506b("translationYLinear");
        } else if ((!z || b >= 0.0f) && (z || i <= 0)) {
            iVar2 = aVar.f22828a.m15506b("translationXCurveDownwards");
            iVar = aVar.f22828a.m15506b("translationYCurveDownwards");
        } else {
            iVar2 = aVar.f22828a.m15506b("translationXCurveUpwards");
            iVar = aVar.f22828a.m15506b("translationYCurveUpwards");
        }
        if (z) {
            if (!z2) {
                view2.setTranslationX(-a);
                view2.setTranslationY(-b);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            m14325a(view2, aVar, iVar2, iVar, -a, -b, 0.0f, 0.0f, rectF);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -a);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -b);
        }
        iVar2.m15504a((Animator) objectAnimator2);
        iVar.m15504a((Animator) objectAnimator);
        list.add(objectAnimator2);
        list.add(objectAnimator);
    }

    /* renamed from: b */
    private void m14320b(View view, final View view2, boolean z, boolean z2, C4000a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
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
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f21684a, 0);
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, DrawableAlphaProperty.f21684a, 255);
                }
                objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.transformation.FabTransformationBehavior.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        view2.invalidate();
                    }
                });
                aVar.f22828a.m15506b("iconFade").m15504a((Animator) objectAnimator);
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
    private void m14328a(View view, View view2, boolean z, boolean z2, C4000a aVar, float f, float f2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (view2 instanceof CircularRevealWidget) {
            final CircularRevealWidget bVar = (CircularRevealWidget) view2;
            float c = m14318c(view, view2, aVar.f22829b);
            float d = m14315d(view, view2, aVar.f22829b);
            ((FloatingActionButton) view).m14952a(this.f22813a);
            float width = this.f22813a.width() / 2.0f;
            MotionTiming b = aVar.f22828a.m15506b("expansion");
            if (z) {
                if (!z2) {
                    bVar.setRevealInfo(new CircularRevealWidget.C3905d(c, d, width));
                }
                if (z2) {
                    width = bVar.getRevealInfo().f22145d;
                }
                animator = CircularRevealCompat.m14999a(bVar, c, d, C3906a.m14976a(c, d, 0.0f, 0.0f, f, f2));
                animator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.4
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        CircularRevealWidget.C3905d revealInfo = bVar.getRevealInfo();
                        revealInfo.f22145d = Float.MAX_VALUE;
                        bVar.setRevealInfo(revealInfo);
                    }
                });
                m14332a(view2, b.m15505a(), (int) c, (int) d, width, list);
            } else {
                float f3 = bVar.getRevealInfo().f22145d;
                Animator a = CircularRevealCompat.m14999a(bVar, c, d, width);
                int i = (int) c;
                int i2 = (int) d;
                m14332a(view2, b.m15505a(), i, i2, f3, list);
                m14331a(view2, b.m15505a(), b.m15502b(), aVar.f22828a.m15513a(), i, i2, width, list);
                animator = a;
            }
            b.m15504a(animator);
            list.add(animator);
            list2.add(CircularRevealCompat.m15000a(bVar));
        }
    }

    /* renamed from: c */
    private void m14317c(View view, View view2, boolean z, boolean z2, C4000a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof CircularRevealWidget) {
            CircularRevealWidget bVar = (CircularRevealWidget) view2;
            int d = m14316d(view);
            int i = 16777215 & d;
            if (z) {
                if (!z2) {
                    bVar.setCircularRevealScrimColor(d);
                }
                objectAnimator = ObjectAnimator.ofInt(bVar, CircularRevealWidget.C3904c.f22141a, i);
            } else {
                objectAnimator = ObjectAnimator.ofInt(bVar, CircularRevealWidget.C3904c.f22141a, d);
            }
            objectAnimator.setEvaluator(ArgbEvaluatorCompat.m15522a());
            aVar.f22828a.m15506b(TtmlNode.f17459z).m15504a((Animator) objectAnimator);
            list.add(objectAnimator);
        }
    }

    /* renamed from: d */
    private void m14314d(View view, View view2, boolean z, boolean z2, C4000a aVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup b;
        ObjectAnimator objectAnimator;
        if (view2 instanceof ViewGroup) {
            if ((!(view2 instanceof CircularRevealWidget) || CircularRevealHelper.f22123d != 0) && (b = m14322b(view2)) != null) {
                if (z) {
                    if (!z2) {
                        ChildrenAlphaProperty.f21683a.set(b, Float.valueOf(0.0f));
                    }
                    objectAnimator = ObjectAnimator.ofFloat(b, ChildrenAlphaProperty.f21683a, 1.0f);
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(b, ChildrenAlphaProperty.f21683a, 0.0f);
                }
                aVar.f22828a.m15506b("contentFade").m15504a((Animator) objectAnimator);
                list.add(objectAnimator);
            }
        }
    }

    /* renamed from: a */
    private float m14329a(View view, View view2, Positioning jVar) {
        float f;
        RectF rectF = this.f22814b;
        RectF rectF2 = this.f22815c;
        m14330a(view, rectF);
        m14330a(view2, rectF2);
        int i = jVar.f21697a & 7;
        if (i == 1) {
            f = rectF2.centerX() - rectF.centerX();
        } else if (i != 3) {
            f = i != 5 ? 0.0f : rectF2.right - rectF.right;
        } else {
            f = rectF2.left - rectF.left;
        }
        return f + jVar.f21698b;
    }

    /* renamed from: b */
    private float m14321b(View view, View view2, Positioning jVar) {
        float f;
        RectF rectF = this.f22814b;
        RectF rectF2 = this.f22815c;
        m14330a(view, rectF);
        m14330a(view2, rectF2);
        int i = jVar.f21697a & 112;
        if (i == 16) {
            f = rectF2.centerY() - rectF.centerY();
        } else if (i != 48) {
            f = i != 80 ? 0.0f : rectF2.bottom - rectF.bottom;
        } else {
            f = rectF2.top - rectF.top;
        }
        return f + jVar.f21699c;
    }

    /* renamed from: a */
    private void m14330a(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f22816d;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: c */
    private float m14318c(View view, View view2, Positioning jVar) {
        RectF rectF = this.f22814b;
        RectF rectF2 = this.f22815c;
        m14330a(view, rectF);
        m14330a(view2, rectF2);
        rectF2.offset(-m14329a(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: d */
    private float m14315d(View view, View view2, Positioning jVar) {
        RectF rectF = this.f22814b;
        RectF rectF2 = this.f22815c;
        m14330a(view, rectF);
        m14330a(view2, rectF2);
        rectF2.offset(0.0f, -m14321b(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    /* renamed from: a */
    private void m14325a(View view, C4000a aVar, MotionTiming iVar, MotionTiming iVar2, float f, float f2, float f3, float f4, RectF rectF) {
        float a = m14323a(aVar, iVar, f, f3);
        float a2 = m14323a(aVar, iVar2, f2, f4);
        Rect rect = this.f22813a;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f22814b;
        rectF2.set(rect);
        RectF rectF3 = this.f22815c;
        m14330a(view, rectF3);
        rectF3.offset(a, a2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: a */
    private float m14323a(C4000a aVar, MotionTiming iVar, float f, float f2) {
        long a = iVar.m15505a();
        long b = iVar.m15502b();
        MotionTiming b2 = aVar.f22828a.m15506b("expansion");
        return C3850a.m15525a(f, f2, iVar.m15500c().getInterpolation(((float) (((b2.m15505a() + b2.m15502b()) + 17) - a)) / ((float) b)));
    }

    @Nullable
    /* renamed from: b */
    private ViewGroup m14322b(View view) {
        View findViewById = view.findViewById(C3846R.C3848id.mtrl_child_content_container);
        if (findViewById != null) {
            return m14319c(findViewById);
        }
        if ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) {
            return m14319c(((ViewGroup) view).getChildAt(0));
        }
        return m14319c(view);
    }

    @Nullable
    /* renamed from: c */
    private ViewGroup m14319c(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* renamed from: d */
    private int m14316d(View view) {
        ColorStateList Y = ViewCompat.m35325Y(view);
        if (Y != null) {
            return Y.getColorForState(view.getDrawableState(), Y.getDefaultColor());
        }
        return 0;
    }

    /* renamed from: a */
    private void m14332a(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21 && j > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j);
            list.add(createCircularReveal);
        }
    }

    /* renamed from: a */
    private void m14331a(View view, long j, long j2, long j3, int i, int i2, float f, List<Animator> list) {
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
