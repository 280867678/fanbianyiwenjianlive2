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
import e.v.g.k;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeBounds extends Transition {
    public static final String[] L = {android.support.transition.ChangeBounds.PROPNAME_BOUNDS, android.support.transition.ChangeBounds.PROPNAME_CLIP, android.support.transition.ChangeBounds.PROPNAME_PARENT, android.support.transition.ChangeBounds.PROPNAME_WINDOW_X, android.support.transition.ChangeBounds.PROPNAME_WINDOW_Y};
    public static final e.v.g.e<Drawable> M;
    public static final e.v.g.e<j> N;
    public static final e.v.g.e<j> O;
    public static final e.v.g.e<View> P;
    public static final e.v.g.e<View> Q;
    public static final e.v.g.e<View> R;
    public static e.v.g.f S;
    public int[] I = new int[2];
    public boolean J = false;
    public boolean K = false;

    /* loaded from: classes2.dex */
    public static class b extends e.v.g.e<j> {
        /* renamed from: a */
        public void set(j jVar, PointF pointF) {
            jVar.b(pointF);
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends e.v.g.e<j> {
        /* renamed from: a */
        public void set(j jVar, PointF pointF) {
            jVar.a(pointF);
        }
    }

    /* loaded from: classes2.dex */
    public static class d extends e.v.g.e<View> {
        /* renamed from: a */
        public void set(View view, PointF pointF) {
            k.a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* loaded from: classes2.dex */
    public static class e extends e.v.g.e<View> {
        /* renamed from: a */
        public void set(View view, PointF pointF) {
            k.a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* loaded from: classes2.dex */
    public static class f extends e.v.g.e<View> {
        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            k.a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* loaded from: classes2.dex */
    public class g extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public boolean f7401b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ View f7402c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Rect f7403d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ int f7404e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ int f7405f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ int f7406g;

        /* renamed from: h  reason: collision with root package name */
        public final /* synthetic */ int f7407h;

        public g(ChangeBounds changeBounds, View view, Rect rect, int i2, int i3, int i4, int i5) {
            this.f7402c = view;
            this.f7403d = rect;
            this.f7404e = i2;
            this.f7405f = i3;
            this.f7406g = i4;
            this.f7407h = i5;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7401b = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f7401b) {
                k.a(this.f7402c, this.f7403d);
                k.a(this.f7402c, this.f7404e, this.f7405f, this.f7406g, this.f7407h);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h extends Transition.e {

        /* renamed from: b  reason: collision with root package name */
        public boolean f7408b = false;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ViewGroup f7409c;

        public h(ChangeBounds changeBounds, ViewGroup viewGroup) {
            this.f7409c = viewGroup;
        }

        @Override // com.transitionseverywhere.Transition.d
        public void a(Transition transition) {
            if (!this.f7408b) {
                e.v.g.i.a(this.f7409c, false);
            }
        }

        @Override // com.transitionseverywhere.Transition.e, com.transitionseverywhere.Transition.d
        public void b(Transition transition) {
            e.v.g.i.a(this.f7409c, false);
        }

        @Override // com.transitionseverywhere.Transition.e, com.transitionseverywhere.Transition.d
        public void d(Transition transition) {
            e.v.g.i.a(this.f7409c, true);
        }
    }

    /* loaded from: classes2.dex */
    public class i extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewGroup f7410b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ BitmapDrawable f7411c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ View f7412d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ float f7413e;

        public i(ChangeBounds changeBounds, ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f2) {
            this.f7410b = viewGroup;
            this.f7411c = bitmapDrawable;
            this.f7412d = view;
            this.f7413e = f2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.v.g.j.b(this.f7410b, this.f7411c);
            this.f7412d.setAlpha(this.f7413e);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            M = new a();
            N = new b();
            O = new c();
            P = new d();
            Q = new e();
            R = new f();
            return;
        }
        M = null;
        N = null;
        O = null;
        P = null;
        Q = null;
        R = null;
    }

    @Override // com.transitionseverywhere.Transition
    public void a(e.v.e eVar) {
        d(eVar);
    }

    @Override // com.transitionseverywhere.Transition
    public void c(e.v.e eVar) {
        d(eVar);
    }

    public final void d(e.v.e eVar) {
        View view = eVar.f14165a;
        if (k.a(view, false) || view.getWidth() != 0 || view.getHeight() != 0) {
            eVar.f14166b.put(android.support.transition.ChangeBounds.PROPNAME_BOUNDS, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            eVar.f14166b.put(android.support.transition.ChangeBounds.PROPNAME_PARENT, eVar.f14165a.getParent());
            if (this.K) {
                eVar.f14165a.getLocationInWindow(this.I);
                eVar.f14166b.put(android.support.transition.ChangeBounds.PROPNAME_WINDOW_X, Integer.valueOf(this.I[0]));
                eVar.f14166b.put(android.support.transition.ChangeBounds.PROPNAME_WINDOW_Y, Integer.valueOf(this.I[1]));
            }
            if (this.J) {
                eVar.f14166b.put(android.support.transition.ChangeBounds.PROPNAME_CLIP, k.a(view));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    public String[] g() {
        return L;
    }

    public final boolean a(View view, View view2) {
        if (!this.K) {
            return true;
        }
        e.v.e b2 = b(view, true);
        if (b2 == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == b2.f14165a) {
            return true;
        }
        return false;
    }

    /* loaded from: classes2.dex */
    public static class a extends e.v.g.e<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public Rect f7400a = new Rect();

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f7400a);
            this.f7400a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f7400a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f7400a);
            Rect rect = this.f7400a;
            return new PointF(rect.left, rect.top);
        }
    }

    /* loaded from: classes2.dex */
    public static class j extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public int f7414b;

        /* renamed from: c  reason: collision with root package name */
        public int f7415c;

        /* renamed from: d  reason: collision with root package name */
        public int f7416d;

        /* renamed from: e  reason: collision with root package name */
        public int f7417e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f7418f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f7419g;

        /* renamed from: h  reason: collision with root package name */
        public View f7420h;

        public j(View view) {
            this.f7420h = view;
        }

        public void a(PointF pointF) {
            this.f7416d = Math.round(pointF.x);
            this.f7417e = Math.round(pointF.y);
            this.f7419g = true;
            if (this.f7418f) {
                a();
            }
        }

        public void b(PointF pointF) {
            this.f7414b = Math.round(pointF.x);
            this.f7415c = Math.round(pointF.y);
            this.f7418f = true;
            if (this.f7419g) {
                a();
            }
        }

        public final void a() {
            k.a(this.f7420h, this.f7414b, this.f7415c, this.f7416d, this.f7417e);
            this.f7418f = false;
            this.f7419g = false;
        }
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, e.v.e eVar, e.v.e eVar2) {
        int i2;
        boolean z;
        View view;
        Animator animator;
        int i3;
        int i4;
        Animator animator2;
        int i5;
        int i6;
        int i7;
        ObjectAnimator objectAnimator;
        if (eVar == null || eVar2 == null) {
            return null;
        }
        if (S == null) {
            S = new e.v.g.f();
        }
        Map<String, Object> map = eVar.f14166b;
        Map<String, Object> map2 = eVar2.f14166b;
        ViewGroup viewGroup2 = (ViewGroup) map.get(android.support.transition.ChangeBounds.PROPNAME_PARENT);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(android.support.transition.ChangeBounds.PROPNAME_PARENT);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = eVar2.f14165a;
        if (a(viewGroup2, viewGroup3)) {
            Rect rect = (Rect) eVar.f14166b.get(android.support.transition.ChangeBounds.PROPNAME_BOUNDS);
            Rect rect2 = (Rect) eVar2.f14166b.get(android.support.transition.ChangeBounds.PROPNAME_BOUNDS);
            int i8 = rect.left;
            int i9 = rect2.left;
            int i10 = rect.top;
            int i11 = rect2.top;
            int i12 = rect.right;
            int i13 = rect2.right;
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            int i16 = i12 - i8;
            int i17 = i14 - i10;
            int i18 = i13 - i9;
            int i19 = i15 - i11;
            Rect rect3 = (Rect) eVar.f14166b.get(android.support.transition.ChangeBounds.PROPNAME_CLIP);
            Rect rect4 = (Rect) eVar2.f14166b.get(android.support.transition.ChangeBounds.PROPNAME_CLIP);
            if ((i16 == 0 || i17 == 0) && (i18 == 0 || i19 == 0)) {
                i2 = 0;
            } else {
                i2 = (i8 == i9 && i10 == i11) ? 0 : 1;
                if (!(i12 == i13 && i14 == i15)) {
                    i2++;
                }
            }
            if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                i2++;
            }
            if (i2 <= 0) {
                return null;
            }
            if (!this.J || (rect3 == null && rect4 == null)) {
                k.a(view2, i8, i10, i12, i14);
                if (i2 != 2) {
                    view = view2;
                    z = true;
                    if (i8 == i9 && i10 == i11) {
                        animator = e.v.g.a.a(view, P, e(), i12, i14, i13, i15);
                    } else {
                        animator = e.v.g.a.a(view, Q, e(), i8, i10, i9, i11);
                    }
                } else if (i16 == i18 && i17 == i19) {
                    view = view2;
                    z = true;
                    animator = e.v.g.a.a(view2, R, e(), i8, i10, i9, i11);
                } else {
                    view = view2;
                    z = true;
                    j jVar = new j(view);
                    Animator a2 = e.v.g.a.a(jVar, N, e(), i8, i10, i9, i11);
                    Animator a3 = e.v.g.a.a(jVar, O, e(), i12, i14, i13, i15);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(a2, a3);
                    animatorSet.addListener(jVar);
                    animator = animatorSet;
                }
            } else {
                k.a(view2, i8, i10, Math.max(i16, i18) + i8, Math.max(i17, i19) + i10);
                if (i8 == i9 && i10 == i11) {
                    i6 = i16;
                    i5 = i13;
                    i4 = i11;
                    i3 = i9;
                    animator2 = null;
                } else {
                    i6 = i16;
                    i5 = i13;
                    i4 = i11;
                    i3 = i9;
                    animator2 = e.v.g.a.a(view2, R, e(), i8, i10, i9, i11);
                }
                if (rect3 == null) {
                    i7 = 0;
                    rect3 = new Rect(0, 0, i6, i17);
                } else {
                    i7 = 0;
                }
                Rect rect5 = rect4 == null ? new Rect(i7, i7, i18, i19) : rect4;
                if (!rect3.equals(rect5)) {
                    k.a(view2, rect3);
                    Property<View, Rect> property = ChangeClipBounds.I;
                    e.v.g.f fVar = S;
                    Rect[] rectArr = new Rect[2];
                    rectArr[i7] = rect3;
                    rectArr[1] = rect5;
                    objectAnimator = ObjectAnimator.ofObject(view2, (Property<View, V>) property, (TypeEvaluator) fVar, (Object[]) rectArr);
                    view = view2;
                    objectAnimator.addListener(new g(this, view2, rect4, i3, i4, i5, i15));
                } else {
                    view = view2;
                    objectAnimator = null;
                }
                animator = e.v.d.a(animator2, objectAnimator);
                z = true;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                e.v.g.i.a(viewGroup4, z);
                a(new h(this, viewGroup4));
            }
            return animator;
        }
        viewGroup.getLocationInWindow(this.I);
        int intValue = ((Integer) eVar.f14166b.get(android.support.transition.ChangeBounds.PROPNAME_WINDOW_X)).intValue() - this.I[0];
        int intValue2 = ((Integer) eVar.f14166b.get(android.support.transition.ChangeBounds.PROPNAME_WINDOW_Y)).intValue() - this.I[1];
        int intValue3 = ((Integer) eVar2.f14166b.get(android.support.transition.ChangeBounds.PROPNAME_WINDOW_X)).intValue() - this.I[0];
        int intValue4 = ((Integer) eVar2.f14166b.get(android.support.transition.ChangeBounds.PROPNAME_WINDOW_Y)).intValue() - this.I[1];
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(viewGroup.getContext().getResources(), createBitmap);
        bitmapDrawable.setBounds(intValue, intValue2, width + intValue, height + intValue2);
        Animator a4 = e.v.g.a.a(bitmapDrawable, M, e(), intValue, intValue2, intValue3, intValue4);
        if (a4 != null) {
            float alpha = view2.getAlpha();
            view2.setAlpha(0.0f);
            e.v.g.j.a(viewGroup, bitmapDrawable);
            a4.addListener(new i(this, viewGroup, bitmapDrawable, view2, alpha));
        }
        return a4;
    }
}
