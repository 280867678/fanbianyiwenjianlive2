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
import com.google.android.material.R;
import com.google.android.material.a.h;
import com.google.android.material.a.i;
import com.google.android.material.a.j;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.b;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    private final Rect f;
    private final RectF g;
    private final RectF h;
    private final int[] i;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ boolean o0;
        final /* synthetic */ View p0;
        final /* synthetic */ View q0;

        a(boolean z, View view, View view2) {
            this.o0 = z;
            this.p0 = view;
            this.q0 = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.o0) {
                this.p0.setVisibility(4);
                this.q0.setAlpha(1.0f);
                this.q0.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.o0) {
                this.p0.setVisibility(0);
                this.q0.setAlpha(0.0f);
                this.q0.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View o0;

        b(View view) {
            this.o0 = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.o0.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        final /* synthetic */ com.google.android.material.circularreveal.b o0;
        final /* synthetic */ Drawable p0;

        c(com.google.android.material.circularreveal.b bVar, Drawable drawable) {
            this.o0 = bVar;
            this.p0 = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.o0.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.o0.setCircularRevealOverlayDrawable(this.p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {
        final /* synthetic */ com.google.android.material.circularreveal.b o0;

        d(com.google.android.material.circularreveal.b bVar) {
            this.o0 = bVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.e revealInfo = this.o0.getRevealInfo();
            revealInfo.f6844c = Float.MAX_VALUE;
            this.o0.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public h f6974a;

        /* renamed from: b  reason: collision with root package name */
        public j f6975b;
    }

    public FabTransformationBehavior() {
        this.f = new Rect();
        this.g = new RectF();
        this.h = new RectF();
        this.i = new int[2];
    }

    @TargetApi(21)
    private void c(View view, View view2, boolean z, boolean z2, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        float s = ViewCompat.s(view2) - ViewCompat.s(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-s);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -s);
        }
        eVar.f6974a.a("elevation").a((Animator) objectAnimator);
        list.add(objectAnimator);
    }

    private void d(View view, View view2, boolean z, boolean z2, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if ((view2 instanceof com.google.android.material.circularreveal.b) && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    objectAnimator = ObjectAnimator.ofInt(drawable, com.google.android.material.a.e.f6762b, 0);
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, com.google.android.material.a.e.f6762b, 255);
                }
                objectAnimator.addUpdateListener(new b(view2));
                eVar.f6974a.a("iconFade").a((Animator) objectAnimator);
                list.add(objectAnimator);
                list2.add(new c(bVar, drawable));
            }
        }
    }

    protected abstract e a(Context context, boolean z);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    public boolean a(CoordinatorLayout coordinatorLayout, View view, View view2) {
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
    protected AnimatorSet b(View view, View view2, boolean z, boolean z2) {
        e a2 = a(view2.getContext(), z);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            c(view, view2, z, z2, a2, arrayList, arrayList2);
        }
        RectF rectF = this.g;
        a(view, view2, z, z2, a2, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        d(view, view2, z, z2, a2, arrayList, arrayList2);
        a(view, view2, z, z2, a2, width, height, arrayList, arrayList2);
        b(view, view2, z, z2, a2, arrayList, arrayList2);
        a(view, view2, z, z2, a2, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        com.google.android.material.a.b.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener(arrayList2.get(i));
        }
        return animatorSet;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = new Rect();
        this.g = new RectF();
        this.h = new RectF();
        this.i = new int[2];
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    public void a(@NonNull CoordinatorLayout.d dVar) {
        if (dVar.h == 0) {
            dVar.h = 80;
        }
    }

    private float c(View view, View view2, j jVar) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        RectF rectF2 = this.h;
        a(view, rectF);
        a(view2, rectF2);
        int i = jVar.f6774a & 7;
        if (i == 1) {
            f3 = rectF2.centerX();
            f2 = rectF.centerX();
        } else if (i == 3) {
            f3 = rectF2.left;
            f2 = rectF.left;
        } else if (i != 5) {
            f = 0.0f;
            return f + jVar.f6775b;
        } else {
            f3 = rectF2.right;
            f2 = rectF.right;
        }
        f = f3 - f2;
        return f + jVar.f6775b;
    }

    private void a(View view, View view2, boolean z, boolean z2, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        i iVar;
        i iVar2;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        int i;
        float c2 = c(view, view2, eVar.f6975b);
        float d2 = d(view, view2, eVar.f6975b);
        if (c2 == 0.0f || d2 == 0.0f) {
            iVar2 = eVar.f6974a.a("translationXLinear");
            iVar = eVar.f6974a.a("translationYLinear");
        } else if ((!z || d2 >= 0.0f) && (z || i <= 0)) {
            iVar2 = eVar.f6974a.a("translationXCurveDownwards");
            iVar = eVar.f6974a.a("translationYCurveDownwards");
        } else {
            iVar2 = eVar.f6974a.a("translationXCurveUpwards");
            iVar = eVar.f6974a.a("translationYCurveUpwards");
        }
        if (z) {
            if (!z2) {
                view2.setTranslationX(-c2);
                view2.setTranslationY(-d2);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            a(view2, eVar, iVar2, iVar, -c2, -d2, 0.0f, 0.0f, rectF);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -c2);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -d2);
        }
        iVar2.a((Animator) objectAnimator2);
        iVar.a((Animator) objectAnimator);
        list.add(objectAnimator2);
        list.add(objectAnimator);
    }

    private float d(View view, View view2, j jVar) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        RectF rectF2 = this.h;
        a(view, rectF);
        a(view2, rectF2);
        int i = jVar.f6774a & 112;
        if (i == 16) {
            f3 = rectF2.centerY();
            f2 = rectF.centerY();
        } else if (i == 48) {
            f3 = rectF2.top;
            f2 = rectF.top;
        } else if (i != 80) {
            f = 0.0f;
            return f + jVar.f6776c;
        } else {
            f3 = rectF2.bottom;
            f2 = rectF.bottom;
        }
        f = f3 - f2;
        return f + jVar.f6776c;
    }

    private int c(View view) {
        ColorStateList o = ViewCompat.o(view);
        if (o != null) {
            return o.getColorForState(view.getDrawableState(), o.getDefaultColor());
        }
        return 0;
    }

    private void b(View view, View view2, boolean z, boolean z2, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof com.google.android.material.circularreveal.b) {
            com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view2;
            int c2 = c(view);
            int i = 16777215 & c2;
            if (z) {
                if (!z2) {
                    bVar.setCircularRevealScrimColor(c2);
                }
                objectAnimator = ObjectAnimator.ofInt(bVar, b.d.f6840a, i);
            } else {
                objectAnimator = ObjectAnimator.ofInt(bVar, b.d.f6840a, c2);
            }
            objectAnimator.setEvaluator(com.google.android.material.a.c.a());
            eVar.f6974a.a(com.google.android.exoplayer2.text.ttml.b.K).a((Animator) objectAnimator);
            list.add(objectAnimator);
        }
    }

    @Nullable
    private ViewGroup d(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    private void a(View view, View view2, boolean z, boolean z2, e eVar, float f, float f2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (view2 instanceof com.google.android.material.circularreveal.b) {
            com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view2;
            float a2 = a(view, view2, eVar.f6975b);
            float b2 = b(view, view2, eVar.f6975b);
            ((FloatingActionButton) view).a(this.f);
            float width = this.f.width() / 2.0f;
            i a3 = eVar.f6974a.a("expansion");
            if (z) {
                if (!z2) {
                    bVar.setRevealInfo(new b.e(a2, b2, width));
                }
                if (z2) {
                    width = bVar.getRevealInfo().f6844c;
                }
                animator = com.google.android.material.circularreveal.a.a(bVar, a2, b2, com.google.android.material.e.a.a(a2, b2, 0.0f, 0.0f, f, f2));
                animator.addListener(new d(bVar));
                a(view2, a3.a(), (int) a2, (int) b2, width, list);
            } else {
                float f3 = bVar.getRevealInfo().f6844c;
                Animator a4 = com.google.android.material.circularreveal.a.a(bVar, a2, b2, width);
                int i = (int) a2;
                int i2 = (int) b2;
                a(view2, a3.a(), i, i2, f3, list);
                a(view2, a3.a(), a3.b(), eVar.f6974a.a(), i, i2, width, list);
                animator = a4;
            }
            a3.a(animator);
            list.add(animator);
            list2.add(com.google.android.material.circularreveal.a.a(bVar));
        }
    }

    private float b(View view, View view2, j jVar) {
        RectF rectF = this.g;
        RectF rectF2 = this.h;
        a(view, rectF);
        a(view2, rectF2);
        rectF2.offset(0.0f, -d(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    @Nullable
    private ViewGroup b(View view) {
        View findViewById = view.findViewById(R.id.mtrl_child_content_container);
        if (findViewById != null) {
            return d(findViewById);
        }
        if ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) {
            return d(((ViewGroup) view).getChildAt(0));
        }
        return d(view);
    }

    private void a(View view, View view2, boolean z, boolean z2, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup b2;
        ObjectAnimator objectAnimator;
        if (view2 instanceof ViewGroup) {
            if ((!(view2 instanceof com.google.android.material.circularreveal.b) || CircularRevealHelper.o != 0) && (b2 = b(view2)) != null) {
                if (z) {
                    if (!z2) {
                        com.google.android.material.a.d.f6761a.set(b2, Float.valueOf(0.0f));
                    }
                    objectAnimator = ObjectAnimator.ofFloat(b2, com.google.android.material.a.d.f6761a, 1.0f);
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(b2, com.google.android.material.a.d.f6761a, 0.0f);
                }
                eVar.f6974a.a("contentFade").a((Animator) objectAnimator);
                list.add(objectAnimator);
            }
        }
    }

    private void a(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.i;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private float a(View view, View view2, j jVar) {
        RectF rectF = this.g;
        RectF rectF2 = this.h;
        a(view, rectF);
        a(view2, rectF2);
        rectF2.offset(-c(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private void a(View view, e eVar, i iVar, i iVar2, float f, float f2, float f3, float f4, RectF rectF) {
        float a2 = a(eVar, iVar, f, f3);
        float a3 = a(eVar, iVar2, f2, f4);
        Rect rect = this.f;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.g;
        rectF2.set(rect);
        RectF rectF3 = this.h;
        a(view, rectF3);
        rectF3.offset(a2, a3);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private float a(e eVar, i iVar, float f, float f2) {
        long a2 = iVar.a();
        long b2 = iVar.b();
        i a3 = eVar.f6974a.a("expansion");
        return com.google.android.material.a.a.a(f, f2, iVar.c().getInterpolation(((float) (((a3.a() + a3.b()) + 17) - a2)) / ((float) b2)));
    }

    private void a(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21 && j > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j);
            list.add(createCircularReveal);
        }
    }

    private void a(View view, long j, long j2, long j3, int i, int i2, float f, List<Animator> list) {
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
