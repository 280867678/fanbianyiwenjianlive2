package com.google.android.material.transformation;

import a.h.j.m;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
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
import b.b.a.a.c.g;
import b.b.a.a.c.h;
import b.b.a.a.c.i;
import b.b.a.a.d0.c;
import b.b.a.a.d0.e;
import b.b.a.a.m.d;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.junge.algorithmAide.R;
import java.util.ArrayList;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c  reason: collision with root package name */
    public final Rect f2849c;

    /* renamed from: d  reason: collision with root package name */
    public final RectF f2850d;

    /* renamed from: e  reason: collision with root package name */
    public final RectF f2851e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f2852f;

    /* renamed from: g  reason: collision with root package name */
    public float f2853g;
    public float h;

    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f2854a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f2855b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ View f2856c;

        public a(FabTransformationBehavior fabTransformationBehavior, boolean z, View view, View view2) {
            this.f2854a = z;
            this.f2855b = view;
            this.f2856c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f2854a) {
                this.f2855b.setVisibility(4);
                this.f2856c.setAlpha(1.0f);
                this.f2856c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f2854a) {
                this.f2855b.setVisibility(0);
                this.f2856c.setAlpha(0.0f);
                this.f2856c.setVisibility(4);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public g f2857a;

        /* renamed from: b  reason: collision with root package name */
        public i f2858b;
    }

    public FabTransformationBehavior() {
        this.f2849c = new Rect();
        this.f2850d = new RectF();
        this.f2851e = new RectF();
        this.f2852f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2849c = new Rect();
        this.f2850d = new RectF();
        this.f2851e = new RectF();
        this.f2852f = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet D(View view, View view2, boolean z, boolean z2) {
        b bVar;
        d dVar;
        h hVar;
        Animator animator;
        ObjectAnimator objectAnimator;
        int i = Build.VERSION.SDK_INT;
        b O = O(view2.getContext(), z);
        if (z) {
            this.f2853g = view.getTranslationX();
            this.h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (i >= 21) {
            L(view, view2, z, z2, O, arrayList);
        }
        RectF rectF = this.f2850d;
        N(view, view2, z, z2, O, arrayList, rectF);
        float width = rectF.width();
        float height = rectF.height();
        float F = F(view, view2, O.f2858b);
        float G = G(view, view2, O.f2858b);
        Pair<h, h> E = E(F, G, z, O);
        h hVar2 = (h) E.first;
        h hVar3 = (h) E.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            F = this.f2853g;
        }
        fArr[0] = F;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            G = this.h;
        }
        fArr2[0] = G;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        hVar2.a(ofFloat);
        hVar3.a(ofFloat2);
        arrayList.add(ofFloat);
        arrayList.add(ofFloat2);
        boolean z3 = view2 instanceof d;
        if (z3 && (view instanceof ImageView)) {
            d dVar2 = (d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    objectAnimator = ObjectAnimator.ofInt(drawable, b.b.a.a.c.d.f2036b, 0);
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, b.b.a.a.c.d.f2036b, 255);
                }
                objectAnimator.addUpdateListener(new b.b.a.a.d0.a(this, view2));
                O.f2857a.d("iconFade").a(objectAnimator);
                arrayList.add(objectAnimator);
                arrayList2.add(new b.b.a.a.d0.b(this, dVar2, drawable));
            }
        }
        if (!z3) {
            bVar = O;
        } else {
            d dVar3 = (d) view2;
            i iVar = O.f2858b;
            RectF rectF2 = this.f2850d;
            RectF rectF3 = this.f2851e;
            I(view, rectF2);
            rectF2.offset(this.f2853g, this.h);
            I(view2, rectF3);
            rectF3.offset(-F(view, view2, iVar), 0.0f);
            float centerX = rectF2.centerX() - rectF3.left;
            i iVar2 = O.f2858b;
            RectF rectF4 = this.f2850d;
            RectF rectF5 = this.f2851e;
            I(view, rectF4);
            rectF4.offset(this.f2853g, this.h);
            I(view2, rectF5);
            rectF5.offset(0.0f, -G(view, view2, iVar2));
            float centerY = rectF4.centerY() - rectF5.top;
            ((FloatingActionButton) view).g(this.f2849c);
            float width2 = this.f2849c.width() / 2.0f;
            h d2 = O.f2857a.d("expansion");
            if (z) {
                if (!z2) {
                    dVar3.setRevealInfo(new d.e(centerX, centerY, width2));
                }
                if (z2) {
                    width2 = dVar3.getRevealInfo().f2140c;
                }
                float q = b.b.a.a.a.q(centerX, centerY, 0.0f, 0.0f);
                float q2 = b.b.a.a.a.q(centerX, centerY, width, 0.0f);
                float q3 = b.b.a.a.a.q(centerX, centerY, width, height);
                float q4 = b.b.a.a.a.q(centerX, centerY, 0.0f, height);
                if (q <= q2 || q <= q3 || q <= q4) {
                    q = (q2 <= q3 || q2 <= q4) ? q3 > q4 ? q3 : q4 : q2;
                }
                Animator m = b.b.a.a.a.m(dVar3, centerX, centerY, q);
                m.addListener(new c(this, dVar3));
                hVar = d2;
                M(view2, d2.f2044a, (int) centerX, (int) centerY, width2, arrayList);
                dVar = dVar3;
                bVar = O;
                animator = m;
            } else {
                hVar = d2;
                float f2 = dVar3.getRevealInfo().f2140c;
                animator = b.b.a.a.a.m(dVar3, centerX, centerY, width2);
                int i2 = (int) centerX;
                int i3 = (int) centerY;
                M(view2, hVar.f2044a, i2, i3, f2, arrayList);
                long j = hVar.f2044a;
                long j2 = hVar.f2045b;
                g gVar = O.f2857a;
                int i4 = gVar.f2042a.f601d;
                long j3 = 0;
                int i5 = 0;
                while (i5 < i4) {
                    h k = gVar.f2042a.k(i5);
                    j3 = Math.max(j3, k.f2044a + k.f2045b);
                    i5++;
                    i4 = i4;
                    O = O;
                    dVar3 = dVar3;
                    gVar = gVar;
                }
                dVar = dVar3;
                bVar = O;
                if (i >= 21) {
                    long j4 = j + j2;
                    if (j4 < j3) {
                        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i2, i3, width2, width2);
                        createCircularReveal.setStartDelay(j4);
                        createCircularReveal.setDuration(j3 - j4);
                        arrayList.add(createCircularReveal);
                    }
                }
            }
            hVar.a(animator);
            arrayList.add(animator);
            arrayList2.add(new b.b.a.a.m.a(dVar));
        }
        K(view, view2, z, z2, bVar, arrayList);
        J(view2, z, z2, bVar, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        b.b.a.a.a.J(animatorSet, arrayList);
        animatorSet.addListener(new a(this, z, view2, view));
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i6));
        }
        return animatorSet;
    }

    public final Pair<h, h> E(float f2, float f3, boolean z, b bVar) {
        String str;
        g gVar;
        h hVar;
        if (f2 == 0.0f || f3 == 0.0f) {
            hVar = bVar.f2857a.d("translationXLinear");
            gVar = bVar.f2857a;
            str = "translationYLinear";
        } else if ((!z || f3 >= 0.0f) && (z || f3 <= 0.0f)) {
            hVar = bVar.f2857a.d("translationXCurveDownwards");
            gVar = bVar.f2857a;
            str = "translationYCurveDownwards";
        } else {
            hVar = bVar.f2857a.d("translationXCurveUpwards");
            gVar = bVar.f2857a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(hVar, gVar.d(str));
    }

    public final float F(View view, View view2, i iVar) {
        RectF rectF = this.f2850d;
        RectF rectF2 = this.f2851e;
        I(view, rectF);
        rectF.offset(this.f2853g, this.h);
        I(view2, rectF2);
        iVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float G(View view, View view2, i iVar) {
        RectF rectF = this.f2850d;
        RectF rectF2 = this.f2851e;
        I(view, rectF);
        rectF.offset(this.f2853g, this.h);
        I(view2, rectF2);
        iVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final float H(b bVar, h hVar, float f2, float f3) {
        long j = hVar.f2044a;
        long j2 = hVar.f2045b;
        h d2 = bVar.f2857a.d("expansion");
        float interpolation = hVar.b().getInterpolation(((float) (((d2.f2044a + d2.f2045b) + 17) - j)) / ((float) j2));
        TimeInterpolator timeInterpolator = b.b.a.a.c.a.f2029a;
        return ((f3 - f2) * interpolation) + f2;
    }

    public final void I(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f2852f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public final void J(View view, boolean z, boolean z2, b bVar, List list) {
        ViewGroup viewGroup;
        ObjectAnimator objectAnimator;
        if (view instanceof ViewGroup) {
            if (!(view instanceof d) || b.b.a.a.m.c.f2133a != 0) {
                View findViewById = view.findViewById(R.id.mtrl_child_content_container);
                if (findViewById != null) {
                    viewGroup = P(findViewById);
                } else {
                    if ((view instanceof e) || (view instanceof b.b.a.a.d0.d)) {
                        view = ((ViewGroup) view).getChildAt(0);
                    }
                    viewGroup = P(view);
                }
                if (viewGroup != null) {
                    if (z) {
                        if (!z2) {
                            b.b.a.a.c.c.f2035a.set(viewGroup, Float.valueOf(0.0f));
                        }
                        objectAnimator = ObjectAnimator.ofFloat(viewGroup, b.b.a.a.c.c.f2035a, 1.0f);
                    } else {
                        objectAnimator = ObjectAnimator.ofFloat(viewGroup, b.b.a.a.c.c.f2035a, 0.0f);
                    }
                    bVar.f2857a.d("contentFade").a(objectAnimator);
                    list.add(objectAnimator);
                }
            }
        }
    }

    public final void K(View view, View view2, boolean z, boolean z2, b bVar, List list) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof d) {
            d dVar = (d) view2;
            ColorStateList h = m.h(view);
            int colorForState = h != null ? h.getColorForState(view.getDrawableState(), h.getDefaultColor()) : 0;
            int i = 16777215 & colorForState;
            if (z) {
                if (!z2) {
                    dVar.setCircularRevealScrimColor(colorForState);
                }
                objectAnimator = ObjectAnimator.ofInt(dVar, d.C0041d.f2137a, i);
            } else {
                objectAnimator = ObjectAnimator.ofInt(dVar, d.C0041d.f2137a, colorForState);
            }
            objectAnimator.setEvaluator(b.b.a.a.c.b.f2034a);
            bVar.f2857a.d("color").a(objectAnimator);
            list.add(objectAnimator);
        }
    }

    @TargetApi(21)
    public final void L(View view, View view2, boolean z, boolean z2, b bVar, List list) {
        ObjectAnimator objectAnimator;
        float i = m.i(view2) - m.i(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-i);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -i);
        }
        bVar.f2857a.d("elevation").a(objectAnimator);
        list.add(objectAnimator);
    }

    public final void M(View view, long j, int i, int i2, float f2, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21 && j > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f2, f2);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j);
            list.add(createCircularReveal);
        }
    }

    public final void N(View view, View view2, boolean z, boolean z2, b bVar, List list, RectF rectF) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        float F = F(view, view2, bVar.f2858b);
        float G = G(view, view2, bVar.f2858b);
        Pair<h, h> E = E(F, G, z, bVar);
        h hVar = (h) E.first;
        h hVar2 = (h) E.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-F);
                view2.setTranslationY(-G);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            float H = H(bVar, hVar, -F, 0.0f);
            float H2 = H(bVar, hVar2, -G, 0.0f);
            Rect rect = this.f2849c;
            view2.getWindowVisibleDisplayFrame(rect);
            RectF rectF2 = this.f2850d;
            rectF2.set(rect);
            RectF rectF3 = this.f2851e;
            I(view2, rectF3);
            rectF3.offset(H, H2);
            rectF3.intersect(rectF2);
            rectF.set(rectF3);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -F);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -G);
        }
        hVar.a(objectAnimator2);
        hVar2.a(objectAnimator);
        list.add(objectAnimator2);
        list.add(objectAnimator);
    }

    public abstract b O(Context context, boolean z);

    public final ViewGroup P(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void f(CoordinatorLayout.f fVar) {
        if (fVar.h == 0) {
            fVar.h = 80;
        }
    }
}
