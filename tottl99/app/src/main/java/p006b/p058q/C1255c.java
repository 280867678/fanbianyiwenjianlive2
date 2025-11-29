package p006b.p058q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import p006b.p028g.p038l.C1132w;

/* renamed from: b.q.c */
/* loaded from: classes.dex */
public class C1255c extends AbstractC1297m {

    /* renamed from: M */
    private static final String[] f6131M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: N */
    private static final Property<Drawable, PointF> f6132N = new C1257b(PointF.class, "boundsOrigin");

    /* renamed from: O */
    private static final Property<C1266k, PointF> f6133O = new C1258c(PointF.class, "topLeft");

    /* renamed from: P */
    private static final Property<C1266k, PointF> f6134P = new C1259d(PointF.class, "bottomRight");

    /* renamed from: Q */
    private static final Property<View, PointF> f6135Q = new C1260e(PointF.class, "bottomRight");

    /* renamed from: R */
    private static final Property<View, PointF> f6136R = new C1261f(PointF.class, "topLeft");

    /* renamed from: S */
    private static final Property<View, PointF> f6137S = new C1262g(PointF.class, "position");

    /* renamed from: T */
    private static C1293k f6138T = new C1293k();

    /* renamed from: U */
    private int[] f6139U = new int[2];

    /* renamed from: V */
    private boolean f6140V = false;

    /* renamed from: W */
    private boolean f6141W = false;

    /* renamed from: b.q.c$a */
    /* loaded from: classes.dex */
    class C1256a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f6142a;

        /* renamed from: b */
        final /* synthetic */ BitmapDrawable f6143b;

        /* renamed from: c */
        final /* synthetic */ View f6144c;

        /* renamed from: d */
        final /* synthetic */ float f6145d;

        C1256a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            C1255c.this = r1;
            this.f6142a = viewGroup;
            this.f6143b = bitmapDrawable;
            this.f6144c = view;
            this.f6145d = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1267c0.m6856b(this.f6142a).mo6369b(this.f6143b);
            C1267c0.m6861g(this.f6144c, this.f6145d);
        }
    }

    /* renamed from: b.q.c$b */
    /* loaded from: classes.dex */
    static class C1257b extends Property<Drawable, PointF> {

        /* renamed from: a */
        private Rect f6147a = new Rect();

        C1257b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f6147a);
            Rect rect = this.f6147a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f6147a);
            this.f6147a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f6147a);
        }
    }

    /* renamed from: b.q.c$c */
    /* loaded from: classes.dex */
    static class C1258c extends Property<C1266k, PointF> {
        C1258c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(C1266k c1266k) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C1266k c1266k, PointF pointF) {
            c1266k.mo6406c(pointF);
        }
    }

    /* renamed from: b.q.c$d */
    /* loaded from: classes.dex */
    static class C1259d extends Property<C1266k, PointF> {
        C1259d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(C1266k c1266k) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C1266k c1266k, PointF pointF) {
            c1266k.mo6405a(pointF);
        }
    }

    /* renamed from: b.q.c$e */
    /* loaded from: classes.dex */
    static class C1260e extends Property<View, PointF> {
        C1260e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            C1267c0.m6860f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* renamed from: b.q.c$f */
    /* loaded from: classes.dex */
    static class C1261f extends Property<View, PointF> {
        C1261f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            C1267c0.m6860f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: b.q.c$g */
    /* loaded from: classes.dex */
    static class C1262g extends Property<View, PointF> {
        C1262g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            C1267c0.m6860f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* renamed from: b.q.c$h */
    /* loaded from: classes.dex */
    class C1263h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C1266k f6148a;
        private C1266k mViewBounds;

        C1263h(C1266k c1266k) {
            C1255c.this = r1;
            this.f6148a = c1266k;
            this.mViewBounds = c1266k;
        }
    }

    /* renamed from: b.q.c$i */
    /* loaded from: classes.dex */
    class C1264i extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f6150a;

        /* renamed from: b */
        final /* synthetic */ View f6151b;

        /* renamed from: c */
        final /* synthetic */ Rect f6152c;

        /* renamed from: d */
        final /* synthetic */ int f6153d;

        /* renamed from: e */
        final /* synthetic */ int f6154e;

        /* renamed from: f */
        final /* synthetic */ int f6155f;

        /* renamed from: g */
        final /* synthetic */ int f6156g;

        C1264i(View view, Rect rect, int i, int i2, int i3, int i4) {
            C1255c.this = r1;
            this.f6151b = view;
            this.f6152c = rect;
            this.f6153d = i;
            this.f6154e = i2;
            this.f6155f = i3;
            this.f6156g = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6150a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f6150a) {
                C1132w.m6333u0(this.f6151b, this.f6152c);
                C1267c0.m6860f(this.f6151b, this.f6153d, this.f6154e, this.f6155f, this.f6156g);
            }
        }
    }

    /* renamed from: b.q.c$j */
    /* loaded from: classes.dex */
    class C1265j extends C1305n {

        /* renamed from: a */
        boolean f6158a = false;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f6159b;

        C1265j(ViewGroup viewGroup) {
            C1255c.this = r1;
            this.f6159b = viewGroup;
        }

        @Override // p006b.p058q.C1305n, p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: b */
        public void mo6401b(AbstractC1297m abstractC1297m) {
            C1319x.m7072c(this.f6159b, false);
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: c */
        public void mo6402c(AbstractC1297m abstractC1297m) {
            if (!this.f6158a) {
                C1319x.m7072c(this.f6159b, false);
            }
            abstractC1297m.mo6455P(this);
        }

        @Override // p006b.p058q.C1305n, p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: d */
        public void mo6403d(AbstractC1297m abstractC1297m) {
            C1319x.m7072c(this.f6159b, false);
            this.f6158a = true;
        }

        @Override // p006b.p058q.C1305n, p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: e */
        public void mo6404e(AbstractC1297m abstractC1297m) {
            C1319x.m7072c(this.f6159b, true);
        }
    }

    /* renamed from: b.q.c$k */
    /* loaded from: classes.dex */
    public static class C1266k {

        /* renamed from: a */
        private int f6161a;

        /* renamed from: b */
        private int f6162b;

        /* renamed from: c */
        private int f6163c;

        /* renamed from: d */
        private int f6164d;

        /* renamed from: e */
        private View f6165e;

        /* renamed from: f */
        private int f6166f;

        /* renamed from: g */
        private int f6167g;

        C1266k(View view) {
            this.f6165e = view;
        }

        /* renamed from: b */
        private void m6852b() {
            C1267c0.m6860f(this.f6165e, this.f6161a, this.f6162b, this.f6163c, this.f6164d);
            this.f6166f = 0;
            this.f6167g = 0;
        }

        /* renamed from: a */
        void mo6405a(PointF pointF) {
            this.f6163c = Math.round(pointF.x);
            this.f6164d = Math.round(pointF.y);
            int i = this.f6167g + 1;
            this.f6167g = i;
            if (this.f6166f == i) {
                m6852b();
            }
        }

        /* renamed from: c */
        void mo6406c(PointF pointF) {
            this.f6161a = Math.round(pointF.x);
            this.f6162b = Math.round(pointF.y);
            int i = this.f6166f + 1;
            this.f6166f = i;
            if (i == this.f6167g) {
                m6852b();
            }
        }
    }

    /* renamed from: h0 */
    private void m6830h0(C1314s c1314s) {
        View view = c1314s.f6294b;
        if (!C1132w.m6283S(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c1314s.f6293a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c1314s.f6293a.put("android:changeBounds:parent", c1314s.f6294b.getParent());
        if (this.f6141W) {
            c1314s.f6294b.getLocationInWindow(this.f6139U);
            c1314s.f6293a.put("android:changeBounds:windowX", Integer.valueOf(this.f6139U[0]));
            c1314s.f6293a.put("android:changeBounds:windowY", Integer.valueOf(this.f6139U[1]));
        }
        if (!this.f6140V) {
            return;
        }
        c1314s.f6293a.put("android:changeBounds:clip", C1132w.m6332u(view));
    }

    /* renamed from: i0 */
    private boolean m6831i0(View view, View view2) {
        if (this.f6141W) {
            C1314s mo6481t = mo6481t(view, true);
            if (mo6481t == null) {
                if (view == view2) {
                    return true;
                }
            } else if (view2 == mo6481t.f6294b) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: D */
    public String[] mo6370D() {
        return f6131M;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: f */
    public void mo6371f(C1314s c1314s) {
        m6830h0(c1314s);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: i */
    public void mo6372i(C1314s c1314s) {
        m6830h0(c1314s);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: n */
    public Animator mo6373n(ViewGroup viewGroup, C1314s c1314s, C1314s c1314s2) {
        int i;
        View view;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator m7060c;
        Path mo6427a;
        Property<View, PointF> property;
        if (c1314s == null || c1314s2 == null) {
            return null;
        }
        Map<String, Object> map = c1314s.f6293a;
        Map<String, Object> map2 = c1314s2.f6293a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = c1314s2.f6294b;
        if (!m6831i0(viewGroup2, viewGroup3)) {
            int intValue = ((Integer) c1314s.f6293a.get("android:changeBounds:windowX")).intValue();
            int intValue2 = ((Integer) c1314s.f6293a.get("android:changeBounds:windowY")).intValue();
            int intValue3 = ((Integer) c1314s2.f6293a.get("android:changeBounds:windowX")).intValue();
            int intValue4 = ((Integer) c1314s2.f6293a.get("android:changeBounds:windowY")).intValue();
            if (intValue == intValue3 && intValue2 == intValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.f6139U);
            Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(createBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
            float m6857c = C1267c0.m6857c(view2);
            C1267c0.m6861g(view2, 0.0f);
            C1267c0.m6856b(viewGroup).mo6368a(bitmapDrawable);
            AbstractC1282g mo6484v = mo6484v();
            int[] iArr = this.f6139U;
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C1286i.m6917a(f6132N, mo6484v.mo6427a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
            ofPropertyValuesHolder.addListener(new C1256a(viewGroup, bitmapDrawable, view2, m6857c));
            return ofPropertyValuesHolder;
        }
        Rect rect2 = (Rect) c1314s.f6293a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c1314s2.f6293a.get("android:changeBounds:bounds");
        int i3 = rect2.left;
        int i4 = rect3.left;
        int i5 = rect2.top;
        int i6 = rect3.top;
        int i7 = rect2.right;
        int i8 = rect3.right;
        int i9 = rect2.bottom;
        int i10 = rect3.bottom;
        int i11 = i7 - i3;
        int i12 = i9 - i5;
        int i13 = i8 - i4;
        int i14 = i10 - i6;
        Rect rect4 = (Rect) c1314s.f6293a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c1314s2.f6293a.get("android:changeBounds:clip");
        if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
            i = 0;
        } else {
            i = (i3 == i4 && i5 == i6) ? 0 : 1;
            if (i7 != i8 || i9 != i10) {
                i++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i++;
        }
        if (i <= 0) {
            return null;
        }
        if (!this.f6140V) {
            view = view2;
            C1267c0.m6860f(view, i3, i5, i7, i9);
            if (i == 2) {
                if (i11 == i13 && i12 == i14) {
                    mo6427a = mo6484v().mo6427a(i3, i5, i4, i6);
                    property = f6137S;
                } else {
                    C1266k c1266k = new C1266k(view);
                    ObjectAnimator m6905a = C1280f.m6905a(c1266k, f6133O, mo6484v().mo6427a(i3, i5, i4, i6));
                    ObjectAnimator m6905a2 = C1280f.m6905a(c1266k, f6134P, mo6484v().mo6427a(i7, i9, i8, i10));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(m6905a, m6905a2);
                    animatorSet.addListener(new C1263h(c1266k));
                    m7060c = animatorSet;
                }
            } else if (i3 == i4 && i5 == i6) {
                mo6427a = mo6484v().mo6427a(i7, i9, i8, i10);
                property = f6135Q;
            } else {
                mo6427a = mo6484v().mo6427a(i3, i5, i4, i6);
                property = f6136R;
            }
            m7060c = C1280f.m6905a(view, property, mo6427a);
        } else {
            view = view2;
            C1267c0.m6860f(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
            ObjectAnimator m6905a3 = (i3 == i4 && i5 == i6) ? null : C1280f.m6905a(view, f6137S, mo6484v().mo6427a(i3, i5, i4, i6));
            if (rect4 == null) {
                i2 = 0;
                rect = new Rect(0, 0, i11, i12);
            } else {
                i2 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
            if (!rect.equals(rect6)) {
                C1132w.m6333u0(view, rect);
                C1293k c1293k = f6138T;
                Object[] objArr = new Object[2];
                objArr[i2] = rect;
                objArr[1] = rect6;
                ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", c1293k, objArr);
                ofObject.addListener(new C1264i(view, rect5, i4, i6, i8, i10));
                objectAnimator = ofObject;
            } else {
                objectAnimator = null;
            }
            m7060c = C1313r.m7060c(m6905a3, objectAnimator);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C1319x.m7072c(viewGroup4, true);
            mo6460a(new C1265j(viewGroup4));
        }
        return m7060c;
    }
}
