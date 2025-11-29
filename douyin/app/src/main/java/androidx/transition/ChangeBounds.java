package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ChangeBounds extends Transition {
    private static final String n1 = "android:changeBounds:bounds";
    private static final String o1 = "android:changeBounds:clip";
    private static final String p1 = "android:changeBounds:parent";
    private static final String q1 = "android:changeBounds:windowX";
    private static final String r1 = "android:changeBounds:windowY";
    private static final String[] s1 = {n1, o1, p1, q1, r1};
    private static final Property<Drawable, PointF> t1 = new b(PointF.class, "boundsOrigin");
    private static final Property<k, PointF> u1 = new c(PointF.class, "topLeft");
    private static final Property<k, PointF> v1 = new d(PointF.class, "bottomRight");
    private static final Property<View, PointF> w1 = new e(PointF.class, "bottomRight");
    private static final Property<View, PointF> x1 = new f(PointF.class, "topLeft");
    private static final Property<View, PointF> y1 = new g(PointF.class, "position");
    private static n z1 = new n();
    private int[] k1;
    private boolean l1;
    private boolean m1;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup o0;
        final /* synthetic */ BitmapDrawable p0;
        final /* synthetic */ View q0;
        final /* synthetic */ float r0;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            this.o0 = viewGroup;
            this.p0 = bitmapDrawable;
            this.q0 = view;
            this.r0 = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i0.b(this.o0).b(this.p0);
            i0.a(this.q0, this.r0);
        }
    }

    /* loaded from: classes.dex */
    static class c extends Property<k, PointF> {
        c(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        /* renamed from: a */
        public void set(k kVar, PointF pointF) {
            kVar.b(pointF);
        }
    }

    /* loaded from: classes.dex */
    static class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        /* renamed from: a */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* loaded from: classes.dex */
    static class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            i0.a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* loaded from: classes.dex */
    static class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            i0.a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* loaded from: classes.dex */
    static class g extends Property<View, PointF> {
        g(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            i0.a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* loaded from: classes.dex */
    class h extends AnimatorListenerAdapter {
        private k mViewBounds;
        final /* synthetic */ k o0;

        h(k kVar) {
            this.o0 = kVar;
            this.mViewBounds = this.o0;
        }
    }

    /* loaded from: classes.dex */
    class i extends AnimatorListenerAdapter {
        private boolean o0;
        final /* synthetic */ View p0;
        final /* synthetic */ Rect q0;
        final /* synthetic */ int r0;
        final /* synthetic */ int s0;
        final /* synthetic */ int t0;
        final /* synthetic */ int u0;

        i(View view, Rect rect, int i, int i2, int i3, int i4) {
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
                ViewCompat.a(this.p0, this.q0);
                i0.a(this.p0, this.r0, this.s0, this.t0, this.u0);
            }
        }
    }

    /* loaded from: classes.dex */
    class j extends s {
        boolean o0 = false;
        final /* synthetic */ ViewGroup p0;

        j(ViewGroup viewGroup) {
            this.p0 = viewGroup;
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void b(@NonNull Transition transition) {
            c0.a(this.p0, false);
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            if (!this.o0) {
                c0.a(this.p0, false);
            }
            transition.b(this);
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void d(@NonNull Transition transition) {
            c0.a(this.p0, false);
            this.o0 = true;
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void e(@NonNull Transition transition) {
            c0.a(this.p0, true);
        }
    }

    public ChangeBounds() {
        this.k1 = new int[2];
        this.l1 = false;
        this.m1 = false;
    }

    private void d(w wVar) {
        View view = wVar.f2070b;
        if (ViewCompat.q0(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            wVar.f2069a.put(n1, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            wVar.f2069a.put(p1, wVar.f2070b.getParent());
            if (this.m1) {
                wVar.f2070b.getLocationInWindow(this.k1);
                wVar.f2069a.put(q1, Integer.valueOf(this.k1[0]));
                wVar.f2069a.put(r1, Integer.valueOf(this.k1[1]));
            }
            if (this.l1) {
                wVar.f2069a.put(o1, ViewCompat.q(view));
            }
        }
    }

    @Override // androidx.transition.Transition
    public void a(@NonNull w wVar) {
        d(wVar);
    }

    public void c(boolean z) {
        this.l1 = z;
    }

    @Override // androidx.transition.Transition
    @Nullable
    public String[] p() {
        return s1;
    }

    public boolean s() {
        return this.l1;
    }

    private boolean a(View view, View view2) {
        if (!this.m1) {
            return true;
        }
        w c2 = c(view, true);
        if (c2 == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == c2.f2070b) {
            return true;
        }
        return false;
    }

    @Override // androidx.transition.Transition
    public void c(@NonNull w wVar) {
        d(wVar);
    }

    /* loaded from: classes.dex */
    static class b extends Property<Drawable, PointF> {

        /* renamed from: a  reason: collision with root package name */
        private Rect f1961a = new Rect();

        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f1961a);
            this.f1961a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f1961a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f1961a);
            Rect rect = this.f1961a;
            return new PointF(rect.left, rect.top);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: a  reason: collision with root package name */
        private int f1962a;

        /* renamed from: b  reason: collision with root package name */
        private int f1963b;

        /* renamed from: c  reason: collision with root package name */
        private int f1964c;

        /* renamed from: d  reason: collision with root package name */
        private int f1965d;
        private View e;
        private int f;
        private int g;

        k(View view) {
            this.e = view;
        }

        void a(PointF pointF) {
            this.f1964c = Math.round(pointF.x);
            this.f1965d = Math.round(pointF.y);
            this.g++;
            if (this.f == this.g) {
                a();
            }
        }

        void b(PointF pointF) {
            this.f1962a = Math.round(pointF.x);
            this.f1963b = Math.round(pointF.y);
            this.f++;
            if (this.f == this.g) {
                a();
            }
        }

        private void a() {
            i0.a(this.e, this.f1962a, this.f1963b, this.f1964c, this.f1965d);
            this.f = 0;
            this.g = 0;
        }
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k1 = new int[2];
        this.l1 = false;
        this.m1 = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f2032d);
        boolean a2 = androidx.core.content.res.g.a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        c(a2);
    }

    @Override // androidx.transition.Transition
    @Nullable
    public Animator a(@NonNull ViewGroup viewGroup, @Nullable w wVar, @Nullable w wVar2) {
        int i2;
        View view;
        Animator animator;
        int i3;
        Rect rect;
        ObjectAnimator objectAnimator;
        if (wVar == null || wVar2 == null) {
            return null;
        }
        Map<String, Object> map = wVar.f2069a;
        Map<String, Object> map2 = wVar2.f2069a;
        ViewGroup viewGroup2 = (ViewGroup) map.get(p1);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(p1);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = wVar2.f2070b;
        if (a(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) wVar.f2069a.get(n1);
            Rect rect3 = (Rect) wVar2.f2069a.get(n1);
            int i4 = rect2.left;
            int i5 = rect3.left;
            int i6 = rect2.top;
            int i7 = rect3.top;
            int i8 = rect2.right;
            int i9 = rect3.right;
            int i10 = rect2.bottom;
            int i11 = rect3.bottom;
            int i12 = i8 - i4;
            int i13 = i10 - i6;
            int i14 = i9 - i5;
            int i15 = i11 - i7;
            Rect rect4 = (Rect) wVar.f2069a.get(o1);
            Rect rect5 = (Rect) wVar2.f2069a.get(o1);
            if ((i12 == 0 || i13 == 0) && (i14 == 0 || i15 == 0)) {
                i2 = 0;
            } else {
                i2 = (i4 == i5 && i6 == i7) ? 0 : 1;
                if (!(i8 == i9 && i10 == i11)) {
                    i2++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i2++;
            }
            if (i2 <= 0) {
                return null;
            }
            if (!this.l1) {
                view = view2;
                i0.a(view, i4, i6, i8, i10);
                if (i2 == 2) {
                    if (i12 == i14 && i13 == i15) {
                        animator = androidx.transition.k.a(view, y1, i().a(i4, i6, i5, i7));
                    } else {
                        k kVar = new k(view);
                        ObjectAnimator a2 = androidx.transition.k.a(kVar, u1, i().a(i4, i6, i5, i7));
                        ObjectAnimator a3 = androidx.transition.k.a(kVar, v1, i().a(i8, i10, i9, i11));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(a2, a3);
                        animatorSet.addListener(new h(kVar));
                        animator = animatorSet;
                    }
                } else if (i4 == i5 && i6 == i7) {
                    animator = androidx.transition.k.a(view, w1, i().a(i8, i10, i9, i11));
                } else {
                    animator = androidx.transition.k.a(view, x1, i().a(i4, i6, i5, i7));
                }
            } else {
                view = view2;
                i0.a(view, i4, i6, Math.max(i12, i14) + i4, Math.max(i13, i15) + i6);
                ObjectAnimator a4 = (i4 == i5 && i6 == i7) ? null : androidx.transition.k.a(view, y1, i().a(i4, i6, i5, i7));
                if (rect4 == null) {
                    i3 = 0;
                    rect = new Rect(0, 0, i12, i13);
                } else {
                    i3 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i3, i3, i14, i15) : rect5;
                if (!rect.equals(rect6)) {
                    ViewCompat.a(view, rect);
                    n nVar = z1;
                    Object[] objArr = new Object[2];
                    objArr[i3] = rect;
                    objArr[1] = rect6;
                    objectAnimator = ObjectAnimator.ofObject(view, "clipBounds", nVar, objArr);
                    objectAnimator.addListener(new i(view, rect5, i5, i7, i9, i11));
                } else {
                    objectAnimator = null;
                }
                animator = v.a(a4, objectAnimator);
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                c0.a(viewGroup4, true);
                a(new j(viewGroup4));
            }
            return animator;
        }
        int intValue = ((Integer) wVar.f2069a.get(q1)).intValue();
        int intValue2 = ((Integer) wVar.f2069a.get(r1)).intValue();
        int intValue3 = ((Integer) wVar2.f2069a.get(q1)).intValue();
        int intValue4 = ((Integer) wVar2.f2069a.get(r1)).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.k1);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        float c2 = i0.c(view2);
        i0.a(view2, 0.0f);
        i0.b(viewGroup).a(bitmapDrawable);
        PathMotion i16 = i();
        int[] iArr = this.k1;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, m.a(t1, i16.a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
        ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c2));
        return ofPropertyValuesHolder;
    }
}
