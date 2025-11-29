package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.l;
import com.transitionseverywhere.utils.m;
import com.transitionseverywhere.utils.n;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeBounds extends Transition {
    private static com.transitionseverywhere.utils.i A1 = null;
    private static final String n1 = "android:changeBounds:bounds";
    private static final String o1 = "android:changeBounds:clip";
    private static final String p1 = "android:changeBounds:parent";
    private static final String q1 = "android:changeBounds:windowX";
    private static final String r1 = "android:changeBounds:windowY";
    private static final String[] s1 = {n1, o1, p1, q1, r1};
    private static final com.transitionseverywhere.utils.h<Drawable> t1;
    private static final com.transitionseverywhere.utils.h<j> u1;
    private static final com.transitionseverywhere.utils.h<j> v1;
    private static final com.transitionseverywhere.utils.h<View> w1;
    private static final com.transitionseverywhere.utils.h<View> x1;
    private static final com.transitionseverywhere.utils.h<View> y1;
    private static final String z1 = "ChangeBounds";
    int[] k1;
    boolean l1;
    boolean m1;

    /* loaded from: classes2.dex */
    static class b extends com.transitionseverywhere.utils.h<j> {
        b() {
        }

        /* renamed from: a */
        public void set(j jVar, PointF pointF) {
            jVar.b(pointF);
        }
    }

    /* loaded from: classes2.dex */
    static class c extends com.transitionseverywhere.utils.h<j> {
        c() {
        }

        /* renamed from: a */
        public void set(j jVar, PointF pointF) {
            jVar.a(pointF);
        }
    }

    /* loaded from: classes2.dex */
    static class d extends com.transitionseverywhere.utils.h<View> {
        d() {
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            n.a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* loaded from: classes2.dex */
    static class e extends com.transitionseverywhere.utils.h<View> {
        e() {
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            n.a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* loaded from: classes2.dex */
    static class f extends com.transitionseverywhere.utils.h<View> {
        f() {
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            n.a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* loaded from: classes2.dex */
    class g extends AnimatorListenerAdapter {
        private boolean o0;
        final /* synthetic */ View p0;
        final /* synthetic */ Rect q0;
        final /* synthetic */ int r0;
        final /* synthetic */ int s0;
        final /* synthetic */ int t0;
        final /* synthetic */ int u0;

        g(View view, Rect rect, int i, int i2, int i3, int i4) {
            this.p0 = view;
            this.q0 = rect;
            this.r0 = i;
            this.s0 = i2;
            this.t0 = i3;
            this.u0 = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.o0 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.o0) {
                n.a(this.p0, this.q0);
                n.a(this.p0, this.r0, this.s0, this.t0, this.u0);
            }
        }
    }

    /* loaded from: classes2.dex */
    class h extends Transition.g {
        boolean o0 = false;
        final /* synthetic */ ViewGroup p0;

        h(ViewGroup viewGroup) {
            this.p0 = viewGroup;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void a(Transition transition) {
            l.a(this.p0, false);
            this.o0 = true;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            if (!this.o0) {
                l.a(this.p0, false);
            }
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void c(Transition transition) {
            l.a(this.p0, false);
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void e(Transition transition) {
            l.a(this.p0, true);
        }
    }

    /* loaded from: classes2.dex */
    class i extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup o0;
        final /* synthetic */ BitmapDrawable p0;
        final /* synthetic */ View q0;
        final /* synthetic */ float r0;

        i(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            this.o0 = viewGroup;
            this.p0 = bitmapDrawable;
            this.q0 = view;
            this.r0 = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m.b(this.o0, this.p0);
            this.q0.setAlpha(this.r0);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            t1 = new a();
            u1 = new b();
            v1 = new c();
            w1 = new d();
            x1 = new e();
            y1 = new f();
            return;
        }
        t1 = null;
        u1 = null;
        v1 = null;
        w1 = null;
        x1 = null;
        y1 = null;
    }

    public ChangeBounds() {
        this.k1 = new int[2];
        this.l1 = false;
        this.m1 = false;
    }

    public boolean A() {
        return this.l1;
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        d(nVar);
    }

    public void c(boolean z) {
        this.m1 = z;
    }

    public void d(boolean z) {
        this.l1 = z;
    }

    @Override // com.transitionseverywhere.Transition
    public String[] s() {
        return s1;
    }

    private boolean a(View view, View view2) {
        if (!this.m1) {
            return true;
        }
        n c2 = c(view, true);
        if (c2 == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == c2.f9679a) {
            return true;
        }
        return false;
    }

    private void d(n nVar) {
        View view = nVar.f9679a;
        if (n.a(view, false) || view.getWidth() != 0 || view.getHeight() != 0) {
            nVar.f9680b.put(n1, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            nVar.f9680b.put(p1, nVar.f9679a.getParent());
            if (this.m1) {
                nVar.f9679a.getLocationInWindow(this.k1);
                nVar.f9680b.put(q1, Integer.valueOf(this.k1[0]));
                nVar.f9680b.put(r1, Integer.valueOf(this.k1[1]));
            }
            if (this.l1) {
                nVar.f9680b.put(o1, n.a(view));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        d(nVar);
    }

    /* loaded from: classes2.dex */
    static class a extends com.transitionseverywhere.utils.h<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        private Rect f9638a = new Rect();

        a() {
        }

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f9638a);
            this.f9638a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f9638a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f9638a);
            Rect rect = this.f9638a;
            return new PointF(rect.left, rect.top);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class j extends AnimatorListenerAdapter {
        private int o0;
        private int p0;
        private int q0;
        private int r0;
        private boolean s0;
        private boolean t0;
        private View u0;

        public j(View view) {
            this.u0 = view;
        }

        public void a(PointF pointF) {
            this.q0 = Math.round(pointF.x);
            this.r0 = Math.round(pointF.y);
            this.t0 = true;
            if (this.s0) {
                a();
            }
        }

        public void b(PointF pointF) {
            this.o0 = Math.round(pointF.x);
            this.p0 = Math.round(pointF.y);
            this.s0 = true;
            if (this.t0) {
                a();
            }
        }

        private void a() {
            n.a(this.u0, this.o0, this.p0, this.q0, this.r0);
            this.s0 = false;
            this.t0 = false;
        }
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k1 = new int[2];
        this.l1 = false;
        this.m1 = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ChangeBounds);
        boolean z = obtainStyledAttributes.getBoolean(R.styleable.ChangeBounds_resizeClip, false);
        obtainStyledAttributes.recycle();
        d(z);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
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
        if (nVar == null || nVar2 == null) {
            return null;
        }
        if (A1 == null) {
            A1 = new com.transitionseverywhere.utils.i();
        }
        Map<String, Object> map = nVar.f9680b;
        Map<String, Object> map2 = nVar2.f9680b;
        ViewGroup viewGroup2 = (ViewGroup) map.get(p1);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(p1);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = nVar2.f9679a;
        if (a(viewGroup2, viewGroup3)) {
            Rect rect = (Rect) nVar.f9680b.get(n1);
            Rect rect2 = (Rect) nVar2.f9680b.get(n1);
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
            Rect rect3 = (Rect) nVar.f9680b.get(o1);
            Rect rect4 = (Rect) nVar2.f9680b.get(o1);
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
            if (!this.l1 || (rect3 == null && rect4 == null)) {
                n.a(view2, i8, i10, i12, i14);
                if (i2 != 2) {
                    view = view2;
                    z = true;
                    if (i8 == i9 && i10 == i11) {
                        animator = com.transitionseverywhere.utils.a.a(view, w1, k(), i12, i14, i13, i15);
                    } else {
                        animator = com.transitionseverywhere.utils.a.a(view, x1, k(), i8, i10, i9, i11);
                    }
                } else if (i16 == i18 && i17 == i19) {
                    view = view2;
                    z = true;
                    animator = com.transitionseverywhere.utils.a.a(view2, y1, k(), i8, i10, i9, i11);
                } else {
                    view = view2;
                    z = true;
                    j jVar = new j(view);
                    Animator a2 = com.transitionseverywhere.utils.a.a(jVar, u1, k(), i8, i10, i9, i11);
                    Animator a3 = com.transitionseverywhere.utils.a.a(jVar, v1, k(), i12, i14, i13, i15);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(a2, a3);
                    animatorSet.addListener(jVar);
                    animator = animatorSet;
                }
            } else {
                n.a(view2, i8, i10, Math.max(i16, i18) + i8, Math.max(i17, i19) + i10);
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
                    animator2 = com.transitionseverywhere.utils.a.a(view2, y1, k(), i8, i10, i9, i11);
                }
                if (rect3 == null) {
                    i7 = 0;
                    rect3 = new Rect(0, 0, i6, i17);
                } else {
                    i7 = 0;
                }
                Rect rect5 = rect4 == null ? new Rect(i7, i7, i18, i19) : rect4;
                if (!rect3.equals(rect5)) {
                    n.a(view2, rect3);
                    Property<View, Rect> property = ChangeClipBounds.o1;
                    com.transitionseverywhere.utils.i iVar = A1;
                    Rect[] rectArr = new Rect[2];
                    rectArr[i7] = rect3;
                    rectArr[1] = rect5;
                    objectAnimator = ObjectAnimator.ofObject(view2, (Property<View, V>) property, (TypeEvaluator) iVar, (Object[]) rectArr);
                    view = view2;
                    objectAnimator.addListener(new g(view2, rect4, i3, i4, i5, i15));
                } else {
                    view = view2;
                    objectAnimator = null;
                }
                animator = m.a(animator2, objectAnimator);
                z = true;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                l.a(viewGroup4, z);
                a(new h(viewGroup4));
            }
            return animator;
        }
        viewGroup.getLocationInWindow(this.k1);
        int intValue = ((Integer) nVar.f9680b.get(q1)).intValue() - this.k1[0];
        int intValue2 = ((Integer) nVar.f9680b.get(r1)).intValue() - this.k1[1];
        int intValue3 = ((Integer) nVar2.f9680b.get(q1)).intValue() - this.k1[0];
        int intValue4 = ((Integer) nVar2.f9680b.get(r1)).intValue() - this.k1[1];
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(viewGroup.getContext().getResources(), createBitmap);
        bitmapDrawable.setBounds(intValue, intValue2, width + intValue, height + intValue2);
        Animator a4 = com.transitionseverywhere.utils.a.a(bitmapDrawable, t1, k(), intValue, intValue2, intValue3, intValue4);
        if (a4 != null) {
            float alpha = view2.getAlpha();
            view2.setAlpha(0.0f);
            m.a(viewGroup, bitmapDrawable);
            a4.addListener(new i(viewGroup, bitmapDrawable, view2, alpha));
        }
        return a4;
    }
}
