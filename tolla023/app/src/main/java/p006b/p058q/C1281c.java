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
import p006b.p028g.p038l.C1158w;

/* renamed from: b.q.c */
/* loaded from: classes.dex */
public class C1281c extends AbstractC1323m {

    /* renamed from: M */
    private static final String[] f6124M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: N */
    private static final Property<Drawable, PointF> f6125N = new C1283b(PointF.class, "boundsOrigin");

    /* renamed from: O */
    private static final Property<C1292k, PointF> f6126O = new C1284c(PointF.class, "topLeft");

    /* renamed from: P */
    private static final Property<C1292k, PointF> f6127P = new C1285d(PointF.class, "bottomRight");

    /* renamed from: Q */
    private static final Property<View, PointF> f6128Q = new C1286e(PointF.class, "bottomRight");

    /* renamed from: R */
    private static final Property<View, PointF> f6129R = new C1287f(PointF.class, "topLeft");

    /* renamed from: S */
    private static final Property<View, PointF> f6130S = new C1288g(PointF.class, "position");

    /* renamed from: T */
    private static C1319k f6131T = new C1319k();

    /* renamed from: U */
    private int[] f6132U = new int[2];

    /* renamed from: V */
    private boolean f6133V = false;

    /* renamed from: W */
    private boolean f6134W = false;

    /* renamed from: b.q.c$a */
    /* loaded from: classes.dex */
    class C1282a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f6135a;

        /* renamed from: b */
        final /* synthetic */ BitmapDrawable f6136b;

        /* renamed from: c */
        final /* synthetic */ View f6137c;

        /* renamed from: d */
        final /* synthetic */ float f6138d;

        C1282a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            C1281c.this = r1;
            this.f6135a = viewGroup;
            this.f6136b = bitmapDrawable;
            this.f6137c = view;
            this.f6138d = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1293c0.m22138b(this.f6135a).mo21993b(this.f6136b);
            C1293c0.m22133g(this.f6137c, this.f6138d);
        }
    }

    /* renamed from: b.q.c$b */
    /* loaded from: classes.dex */
    static class C1283b extends Property<Drawable, PointF> {

        /* renamed from: a */
        private Rect f6140a = new Rect();

        C1283b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f6140a);
            Rect rect = this.f6140a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f6140a);
            this.f6140a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f6140a);
        }
    }

    /* renamed from: b.q.c$c */
    /* loaded from: classes.dex */
    static class C1284c extends Property<C1292k, PointF> {
        C1284c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(C1292k c1292k) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C1292k c1292k, PointF pointF) {
            c1292k.m22140c(pointF);
        }
    }

    /* renamed from: b.q.c$d */
    /* loaded from: classes.dex */
    static class C1285d extends Property<C1292k, PointF> {
        C1285d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(C1292k c1292k) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C1292k c1292k, PointF pointF) {
            c1292k.m22142a(pointF);
        }
    }

    /* renamed from: b.q.c$e */
    /* loaded from: classes.dex */
    static class C1286e extends Property<View, PointF> {
        C1286e(Class cls, String str) {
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
            C1293c0.m22134f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* renamed from: b.q.c$f */
    /* loaded from: classes.dex */
    static class C1287f extends Property<View, PointF> {
        C1287f(Class cls, String str) {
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
            C1293c0.m22134f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: b.q.c$g */
    /* loaded from: classes.dex */
    static class C1288g extends Property<View, PointF> {
        C1288g(Class cls, String str) {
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
            C1293c0.m22134f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* renamed from: b.q.c$h */
    /* loaded from: classes.dex */
    class C1289h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C1292k f6141a;
        private C1292k mViewBounds;

        C1289h(C1292k c1292k) {
            C1281c.this = r1;
            this.f6141a = c1292k;
            this.mViewBounds = c1292k;
        }
    }

    /* renamed from: b.q.c$i */
    /* loaded from: classes.dex */
    class C1290i extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f6143a;

        /* renamed from: b */
        final /* synthetic */ View f6144b;

        /* renamed from: c */
        final /* synthetic */ Rect f6145c;

        /* renamed from: d */
        final /* synthetic */ int f6146d;

        /* renamed from: e */
        final /* synthetic */ int f6147e;

        /* renamed from: f */
        final /* synthetic */ int f6148f;

        /* renamed from: g */
        final /* synthetic */ int f6149g;

        C1290i(View view, Rect rect, int i, int i2, int i3, int i4) {
            C1281c.this = r1;
            this.f6144b = view;
            this.f6145c = rect;
            this.f6146d = i;
            this.f6147e = i2;
            this.f6148f = i3;
            this.f6149g = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6143a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f6143a) {
                C1158w.m22560u0(this.f6144b, this.f6145c);
                C1293c0.m22134f(this.f6144b, this.f6146d, this.f6147e, this.f6148f, this.f6149g);
            }
        }
    }

    /* renamed from: b.q.c$j */
    /* loaded from: classes.dex */
    class C1291j extends C1331n {

        /* renamed from: a */
        boolean f6151a = false;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f6152b;

        C1291j(ViewGroup viewGroup) {
            C1281c.this = r1;
            this.f6152b = viewGroup;
        }

        @Override // p006b.p058q.C1331n, p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: b */
        public void mo22046b(AbstractC1323m abstractC1323m) {
            C1345x.m21997c(this.f6152b, false);
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: c */
        public void mo22006c(AbstractC1323m abstractC1323m) {
            if (!this.f6151a) {
                C1345x.m21997c(this.f6152b, false);
            }
            abstractC1323m.mo22036P(this);
        }

        @Override // p006b.p058q.C1331n, p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: d */
        public void mo22045d(AbstractC1323m abstractC1323m) {
            C1345x.m21997c(this.f6152b, false);
            this.f6151a = true;
        }

        @Override // p006b.p058q.C1331n, p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: e */
        public void mo22044e(AbstractC1323m abstractC1323m) {
            C1345x.m21997c(this.f6152b, true);
        }
    }

    /* renamed from: b.q.c$k */
    /* loaded from: classes.dex */
    public static class C1292k {

        /* renamed from: a */
        private int f6154a;

        /* renamed from: b */
        private int f6155b;

        /* renamed from: c */
        private int f6156c;

        /* renamed from: d */
        private int f6157d;

        /* renamed from: e */
        private View f6158e;

        /* renamed from: f */
        private int f6159f;

        /* renamed from: g */
        private int f6160g;

        C1292k(View view) {
            this.f6158e = view;
        }

        /* renamed from: b */
        private void m22141b() {
            C1293c0.m22134f(this.f6158e, this.f6154a, this.f6155b, this.f6156c, this.f6157d);
            this.f6159f = 0;
            this.f6160g = 0;
        }

        /* renamed from: a */
        void m22142a(PointF pointF) {
            this.f6156c = Math.round(pointF.x);
            this.f6157d = Math.round(pointF.y);
            int i = this.f6160g + 1;
            this.f6160g = i;
            if (this.f6159f == i) {
                m22141b();
            }
        }

        /* renamed from: c */
        void m22140c(PointF pointF) {
            this.f6154a = Math.round(pointF.x);
            this.f6155b = Math.round(pointF.y);
            int i = this.f6159f + 1;
            this.f6159f = i;
            if (i == this.f6160g) {
                m22141b();
            }
        }
    }

    /* renamed from: h0 */
    private void m22156h0(C1340s c1340s) {
        View view = c1340s.f6287b;
        if (!C1158w.m22610S(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c1340s.f6286a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c1340s.f6286a.put("android:changeBounds:parent", c1340s.f6287b.getParent());
        if (this.f6134W) {
            c1340s.f6287b.getLocationInWindow(this.f6132U);
            c1340s.f6286a.put("android:changeBounds:windowX", Integer.valueOf(this.f6132U[0]));
            c1340s.f6286a.put("android:changeBounds:windowY", Integer.valueOf(this.f6132U[1]));
        }
        if (!this.f6133V) {
            return;
        }
        c1340s.f6286a.put("android:changeBounds:clip", C1158w.m22561u(view));
    }

    /* renamed from: i0 */
    private boolean m22155i0(View view, View view2) {
        if (this.f6134W) {
            C1340s m22054t = m22054t(view, true);
            if (m22054t == null) {
                if (view == view2) {
                    return true;
                }
            } else if (view2 == m22054t.f6287b) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: D */
    public String[] mo22077D() {
        return f6124M;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: f */
    public void mo10225f(C1340s c1340s) {
        m22156h0(c1340s);
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: i */
    public void mo10223i(C1340s c1340s) {
        m22156h0(c1340s);
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: m */
    public Animator mo10222m(ViewGroup viewGroup, C1340s c1340s, C1340s c1340s2) {
        int i;
        View view;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator m22003c;
        Path mo22047a;
        Property<View, PointF> property;
        if (c1340s == null || c1340s2 == null) {
            return null;
        }
        Map<String, Object> map = c1340s.f6286a;
        Map<String, Object> map2 = c1340s2.f6286a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = c1340s2.f6287b;
        if (!m22155i0(viewGroup2, viewGroup3)) {
            int intValue = ((Integer) c1340s.f6286a.get("android:changeBounds:windowX")).intValue();
            int intValue2 = ((Integer) c1340s.f6286a.get("android:changeBounds:windowY")).intValue();
            int intValue3 = ((Integer) c1340s2.f6286a.get("android:changeBounds:windowX")).intValue();
            int intValue4 = ((Integer) c1340s2.f6286a.get("android:changeBounds:windowY")).intValue();
            if (intValue == intValue3 && intValue2 == intValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.f6132U);
            Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(createBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
            float m22137c = C1293c0.m22137c(view2);
            C1293c0.m22133g(view2, 0.0f);
            C1293c0.m22138b(viewGroup).mo21994a(bitmapDrawable);
            AbstractC1308g m22052v = m22052v();
            int[] iArr = this.f6132U;
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C1312i.m22103a(f6125N, m22052v.mo22047a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
            ofPropertyValuesHolder.addListener(new C1282a(viewGroup, bitmapDrawable, view2, m22137c));
            return ofPropertyValuesHolder;
        }
        Rect rect2 = (Rect) c1340s.f6286a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c1340s2.f6286a.get("android:changeBounds:bounds");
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
        Rect rect4 = (Rect) c1340s.f6286a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c1340s2.f6286a.get("android:changeBounds:clip");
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
        if (!this.f6133V) {
            view = view2;
            C1293c0.m22134f(view, i3, i5, i7, i9);
            if (i == 2) {
                if (i11 == i13 && i12 == i14) {
                    mo22047a = m22052v().mo22047a(i3, i5, i4, i6);
                    property = f6130S;
                } else {
                    C1292k c1292k = new C1292k(view);
                    ObjectAnimator m22106a = C1306f.m22106a(c1292k, f6126O, m22052v().mo22047a(i3, i5, i4, i6));
                    ObjectAnimator m22106a2 = C1306f.m22106a(c1292k, f6127P, m22052v().mo22047a(i7, i9, i8, i10));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(m22106a, m22106a2);
                    animatorSet.addListener(new C1289h(c1292k));
                    m22003c = animatorSet;
                }
            } else if (i3 == i4 && i5 == i6) {
                mo22047a = m22052v().mo22047a(i7, i9, i8, i10);
                property = f6128Q;
            } else {
                mo22047a = m22052v().mo22047a(i3, i5, i4, i6);
                property = f6129R;
            }
            m22003c = C1306f.m22106a(view, property, mo22047a);
        } else {
            view = view2;
            C1293c0.m22134f(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
            ObjectAnimator m22106a3 = (i3 == i4 && i5 == i6) ? null : C1306f.m22106a(view, f6130S, m22052v().mo22047a(i3, i5, i4, i6));
            if (rect4 == null) {
                i2 = 0;
                rect = new Rect(0, 0, i11, i12);
            } else {
                i2 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
            if (!rect.equals(rect6)) {
                C1158w.m22560u0(view, rect);
                C1319k c1319k = f6131T;
                Object[] objArr = new Object[2];
                objArr[i2] = rect;
                objArr[1] = rect6;
                ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", c1319k, objArr);
                ofObject.addListener(new C1290i(view, rect5, i4, i6, i8, i10));
                objectAnimator = ofObject;
            } else {
                objectAnimator = null;
            }
            m22003c = C1339r.m22003c(m22106a3, objectAnimator);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C1345x.m21997c(viewGroup4, true);
            mo22031a(new C1291j(viewGroup4));
        }
        return m22003c;
    }
}
