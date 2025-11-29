package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import java.util.Map;
import p067e.p471v.TransitionUtils;
import p067e.p471v.TransitionValues;
import p067e.p471v.p472g.AnimatorUtils;
import p067e.p471v.p472g.PointFProperty;
import p067e.p471v.p472g.RectEvaluator;
import p067e.p471v.p472g.ViewGroupUtils;
import p067e.p471v.p472g.ViewOverlayUtils;
import p067e.p471v.p472g.ViewUtils;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeBounds extends Transition {

    /* renamed from: L */
    public static final String[] f11542L = {android.support.transition.ChangeBounds.PROPNAME_BOUNDS, android.support.transition.ChangeBounds.PROPNAME_CLIP, android.support.transition.ChangeBounds.PROPNAME_PARENT, android.support.transition.ChangeBounds.PROPNAME_WINDOW_X, android.support.transition.ChangeBounds.PROPNAME_WINDOW_Y};

    /* renamed from: M */
    public static final PointFProperty<Drawable> f11543M;

    /* renamed from: N */
    public static final PointFProperty<C3854j> f11544N;

    /* renamed from: O */
    public static final PointFProperty<C3854j> f11545O;

    /* renamed from: P */
    public static final PointFProperty<View> f11546P;

    /* renamed from: Q */
    public static final PointFProperty<View> f11547Q;

    /* renamed from: R */
    public static final PointFProperty<View> f11548R;

    /* renamed from: S */
    public static RectEvaluator f11549S;

    /* renamed from: I */
    public int[] f11550I = new int[2];

    /* renamed from: J */
    public boolean f11551J = false;

    /* renamed from: K */
    public boolean f11552K = false;

    /* renamed from: com.transitionseverywhere.ChangeBounds$b */
    /* loaded from: classes2.dex */
    public static class C3846b extends PointFProperty<C3854j> {
        /* renamed from: a */
        public void set(C3854j jVar, PointF pointF) {
            jVar.m11165b(pointF);
        }
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$c */
    /* loaded from: classes2.dex */
    public static class C3847c extends PointFProperty<C3854j> {
        /* renamed from: a */
        public void set(C3854j jVar, PointF pointF) {
            jVar.m11166a(pointF);
        }
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$d */
    /* loaded from: classes2.dex */
    public static class C3848d extends PointFProperty<View> {
        /* renamed from: a */
        public void set(View view, PointF pointF) {
            ViewUtils.m862a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$e */
    /* loaded from: classes2.dex */
    public static class C3849e extends PointFProperty<View> {
        /* renamed from: a */
        public void set(View view, PointF pointF) {
            ViewUtils.m862a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$f */
    /* loaded from: classes2.dex */
    public static class C3850f extends PointFProperty<View> {
        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            ViewUtils.m862a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$g */
    /* loaded from: classes2.dex */
    public class C3851g extends AnimatorListenerAdapter {

        /* renamed from: b */
        public boolean f11554b;

        /* renamed from: c */
        public final /* synthetic */ View f11555c;

        /* renamed from: d */
        public final /* synthetic */ Rect f11556d;

        /* renamed from: e */
        public final /* synthetic */ int f11557e;

        /* renamed from: f */
        public final /* synthetic */ int f11558f;

        /* renamed from: g */
        public final /* synthetic */ int f11559g;

        /* renamed from: h */
        public final /* synthetic */ int f11560h;

        public C3851g(ChangeBounds changeBounds, View view, Rect rect, int i, int i2, int i3, int i4) {
            this.f11555c = view;
            this.f11556d = rect;
            this.f11557e = i;
            this.f11558f = i2;
            this.f11559g = i3;
            this.f11560h = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f11554b = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f11554b) {
                ViewUtils.m860a(this.f11555c, this.f11556d);
                ViewUtils.m862a(this.f11555c, this.f11557e, this.f11558f, this.f11559g, this.f11560h);
            }
        }
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$h */
    /* loaded from: classes2.dex */
    public class C3852h extends Transition.C3863e {

        /* renamed from: b */
        public boolean f11561b = false;

        /* renamed from: c */
        public final /* synthetic */ ViewGroup f11562c;

        public C3852h(ChangeBounds changeBounds, ViewGroup viewGroup) {
            this.f11562c = viewGroup;
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: a */
        public void mo916a(Transition transition) {
            if (!this.f11561b) {
                ViewGroupUtils.m871a(this.f11562c, false);
            }
        }

        @Override // com.transitionseverywhere.Transition.C3863e, com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: b */
        public void mo11105b(Transition transition) {
            ViewGroupUtils.m871a(this.f11562c, false);
        }

        @Override // com.transitionseverywhere.Transition.C3863e, com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: d */
        public void mo11103d(Transition transition) {
            ViewGroupUtils.m871a(this.f11562c, true);
        }
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$i */
    /* loaded from: classes2.dex */
    public class C3853i extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f11563b;

        /* renamed from: c */
        public final /* synthetic */ BitmapDrawable f11564c;

        /* renamed from: d */
        public final /* synthetic */ View f11565d;

        /* renamed from: e */
        public final /* synthetic */ float f11566e;

        public C3853i(ChangeBounds changeBounds, ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            this.f11563b = viewGroup;
            this.f11564c = bitmapDrawable;
            this.f11565d = view;
            this.f11566e = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewOverlayUtils.m867b(this.f11563b, this.f11564c);
            this.f11565d.setAlpha(this.f11566e);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f11543M = new C3845a();
            f11544N = new C3846b();
            f11545O = new C3847c();
            f11546P = new C3848d();
            f11547Q = new C3849e();
            f11548R = new C3850f();
            return;
        }
        f11543M = null;
        f11544N = null;
        f11545O = null;
        f11546P = null;
        f11547Q = null;
        f11548R = null;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo11115a(TransitionValues eVar) {
        m11175d(eVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo11109c(TransitionValues eVar) {
        m11175d(eVar);
    }

    /* renamed from: d */
    public final void m11175d(TransitionValues eVar) {
        View view = eVar.f20428a;
        if (ViewUtils.m858a(view, false) || view.getWidth() != 0 || view.getHeight() != 0) {
            eVar.f20429b.put(android.support.transition.ChangeBounds.PROPNAME_BOUNDS, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            eVar.f20429b.put(android.support.transition.ChangeBounds.PROPNAME_PARENT, eVar.f20428a.getParent());
            if (this.f11552K) {
                eVar.f20428a.getLocationInWindow(this.f11550I);
                eVar.f20429b.put(android.support.transition.ChangeBounds.PROPNAME_WINDOW_X, Integer.valueOf(this.f11550I[0]));
                eVar.f20429b.put(android.support.transition.ChangeBounds.PROPNAME_WINDOW_Y, Integer.valueOf(this.f11550I[1]));
            }
            if (this.f11551J) {
                eVar.f20429b.put(android.support.transition.ChangeBounds.PROPNAME_CLIP, ViewUtils.m864a(view));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: g */
    public String[] mo11108g() {
        return f11542L;
    }

    /* renamed from: a */
    public final boolean m11176a(View view, View view2) {
        if (!this.f11552K) {
            return true;
        }
        TransitionValues b = m11142b(view, true);
        if (b == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == b.f20428a) {
            return true;
        }
        return false;
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$a */
    /* loaded from: classes2.dex */
    public static class C3845a extends PointFProperty<Drawable> {

        /* renamed from: a */
        public Rect f11553a = new Rect();

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f11553a);
            this.f11553a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f11553a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f11553a);
            Rect rect = this.f11553a;
            return new PointF(rect.left, rect.top);
        }
    }

    /* renamed from: com.transitionseverywhere.ChangeBounds$j */
    /* loaded from: classes2.dex */
    public static class C3854j extends AnimatorListenerAdapter {

        /* renamed from: b */
        public int f11567b;

        /* renamed from: c */
        public int f11568c;

        /* renamed from: d */
        public int f11569d;

        /* renamed from: e */
        public int f11570e;

        /* renamed from: f */
        public boolean f11571f;

        /* renamed from: g */
        public boolean f11572g;

        /* renamed from: h */
        public View f11573h;

        public C3854j(View view) {
            this.f11573h = view;
        }

        /* renamed from: a */
        public void m11166a(PointF pointF) {
            this.f11569d = Math.round(pointF.x);
            this.f11570e = Math.round(pointF.y);
            this.f11572g = true;
            if (this.f11571f) {
                m11167a();
            }
        }

        /* renamed from: b */
        public void m11165b(PointF pointF) {
            this.f11567b = Math.round(pointF.x);
            this.f11568c = Math.round(pointF.y);
            this.f11571f = true;
            if (this.f11572g) {
                m11167a();
            }
        }

        /* renamed from: a */
        public final void m11167a() {
            ViewUtils.m862a(this.f11573h, this.f11567b, this.f11568c, this.f11569d, this.f11570e);
            this.f11571f = false;
            this.f11572g = false;
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo11116a(ViewGroup viewGroup, TransitionValues eVar, TransitionValues eVar2) {
        int i;
        boolean z;
        View view;
        Animator animator;
        int i2;
        int i3;
        Animator animator2;
        int i4;
        int i5;
        int i6;
        ObjectAnimator objectAnimator;
        if (eVar == null || eVar2 == null) {
            return null;
        }
        if (f11549S == null) {
            f11549S = new RectEvaluator();
        }
        Map<String, Object> map = eVar.f20429b;
        Map<String, Object> map2 = eVar2.f20429b;
        ViewGroup viewGroup2 = (ViewGroup) map.get(android.support.transition.ChangeBounds.PROPNAME_PARENT);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(android.support.transition.ChangeBounds.PROPNAME_PARENT);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = eVar2.f20428a;
        if (m11176a(viewGroup2, viewGroup3)) {
            Rect rect = (Rect) eVar.f20429b.get(android.support.transition.ChangeBounds.PROPNAME_BOUNDS);
            Rect rect2 = (Rect) eVar2.f20429b.get(android.support.transition.ChangeBounds.PROPNAME_BOUNDS);
            int i7 = rect.left;
            int i8 = rect2.left;
            int i9 = rect.top;
            int i10 = rect2.top;
            int i11 = rect.right;
            int i12 = rect2.right;
            int i13 = rect.bottom;
            int i14 = rect2.bottom;
            int i15 = i11 - i7;
            int i16 = i13 - i9;
            int i17 = i12 - i8;
            int i18 = i14 - i10;
            Rect rect3 = (Rect) eVar.f20429b.get(android.support.transition.ChangeBounds.PROPNAME_CLIP);
            Rect rect4 = (Rect) eVar2.f20429b.get(android.support.transition.ChangeBounds.PROPNAME_CLIP);
            if ((i15 == 0 || i16 == 0) && (i17 == 0 || i18 == 0)) {
                i = 0;
            } else {
                i = (i7 == i8 && i9 == i10) ? 0 : 1;
                if (!(i11 == i12 && i13 == i14)) {
                    i++;
                }
            }
            if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                i++;
            }
            if (i <= 0) {
                return null;
            }
            if (!this.f11551J || (rect3 == null && rect4 == null)) {
                ViewUtils.m862a(view2, i7, i9, i11, i13);
                if (i != 2) {
                    view = view2;
                    z = true;
                    if (i7 == i8 && i9 == i10) {
                        animator = AnimatorUtils.m904a(view, f11546P, m11138e(), i11, i13, i12, i14);
                    } else {
                        animator = AnimatorUtils.m904a(view, f11547Q, m11138e(), i7, i9, i8, i10);
                    }
                } else if (i15 == i17 && i16 == i18) {
                    view = view2;
                    z = true;
                    animator = AnimatorUtils.m904a(view2, f11548R, m11138e(), i7, i9, i8, i10);
                } else {
                    view = view2;
                    z = true;
                    C3854j jVar = new C3854j(view);
                    Animator a = AnimatorUtils.m904a(jVar, f11544N, m11138e(), i7, i9, i8, i10);
                    Animator a2 = AnimatorUtils.m904a(jVar, f11545O, m11138e(), i11, i13, i12, i14);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(a, a2);
                    animatorSet.addListener(jVar);
                    animator = animatorSet;
                }
            } else {
                ViewUtils.m862a(view2, i7, i9, Math.max(i15, i17) + i7, Math.max(i16, i18) + i9);
                if (i7 == i8 && i9 == i10) {
                    i5 = i15;
                    i4 = i12;
                    i3 = i10;
                    i2 = i8;
                    animator2 = null;
                } else {
                    i5 = i15;
                    i4 = i12;
                    i3 = i10;
                    i2 = i8;
                    animator2 = AnimatorUtils.m904a(view2, f11548R, m11138e(), i7, i9, i8, i10);
                }
                if (rect3 == null) {
                    i6 = 0;
                    rect3 = new Rect(0, 0, i5, i16);
                } else {
                    i6 = 0;
                }
                Rect rect5 = rect4 == null ? new Rect(i6, i6, i17, i18) : rect4;
                if (!rect3.equals(rect5)) {
                    ViewUtils.m860a(view2, rect3);
                    Property<View, Rect> property = ChangeClipBounds.f11574I;
                    RectEvaluator fVar = f11549S;
                    Rect[] rectArr = new Rect[2];
                    rectArr[i6] = rect3;
                    rectArr[1] = rect5;
                    objectAnimator = ObjectAnimator.ofObject(view2, (Property<View, V>) property, (TypeEvaluator) fVar, (Object[]) rectArr);
                    view = view2;
                    objectAnimator.addListener(new C3851g(this, view2, rect4, i2, i3, i4, i14));
                } else {
                    view = view2;
                    objectAnimator = null;
                }
                animator = TransitionUtils.m912a(animator2, objectAnimator);
                z = true;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                ViewGroupUtils.m871a(viewGroup4, z);
                mo11130a(new C3852h(this, viewGroup4));
            }
            return animator;
        }
        viewGroup.getLocationInWindow(this.f11550I);
        int intValue = ((Integer) eVar.f20429b.get(android.support.transition.ChangeBounds.PROPNAME_WINDOW_X)).intValue() - this.f11550I[0];
        int intValue2 = ((Integer) eVar.f20429b.get(android.support.transition.ChangeBounds.PROPNAME_WINDOW_Y)).intValue() - this.f11550I[1];
        int intValue3 = ((Integer) eVar2.f20429b.get(android.support.transition.ChangeBounds.PROPNAME_WINDOW_X)).intValue() - this.f11550I[0];
        int intValue4 = ((Integer) eVar2.f20429b.get(android.support.transition.ChangeBounds.PROPNAME_WINDOW_Y)).intValue() - this.f11550I[1];
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(viewGroup.getContext().getResources(), createBitmap);
        bitmapDrawable.setBounds(intValue, intValue2, width + intValue, height + intValue2);
        Animator a3 = AnimatorUtils.m904a(bitmapDrawable, f11543M, m11138e(), intValue, intValue2, intValue3, intValue4);
        if (a3 != null) {
            float alpha = view2.getAlpha();
            view2.setAlpha(0.0f);
            ViewOverlayUtils.m868a(viewGroup, bitmapDrawable);
            a3.addListener(new C3853i(this, viewGroup, bitmapDrawable, view2, alpha));
        }
        return a3;
    }
}
