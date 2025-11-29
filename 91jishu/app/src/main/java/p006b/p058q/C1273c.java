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
import p006b.p028g.p038l.C1150w;

/* renamed from: b.q.c */
/* loaded from: classes.dex */
public class C1273c extends AbstractC1315m {

    /* renamed from: M */
    private static final String[] f6137M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: N */
    private static final Property<Drawable, PointF> f6138N = new C1275b(PointF.class, "boundsOrigin");

    /* renamed from: O */
    private static final Property<C1284k, PointF> f6139O = new C1276c(PointF.class, "topLeft");

    /* renamed from: P */
    private static final Property<C1284k, PointF> f6140P = new C1277d(PointF.class, "bottomRight");

    /* renamed from: Q */
    private static final Property<View, PointF> f6141Q = new C1278e(PointF.class, "bottomRight");

    /* renamed from: R */
    private static final Property<View, PointF> f6142R = new C1279f(PointF.class, "topLeft");

    /* renamed from: S */
    private static final Property<View, PointF> f6143S = new C1280g(PointF.class, "position");

    /* renamed from: T */
    private static C1311k f6144T = new C1311k();

    /* renamed from: U */
    private int[] f6145U = new int[2];

    /* renamed from: V */
    private boolean f6146V = false;

    /* renamed from: W */
    private boolean f6147W = false;

    /* renamed from: b.q.c$a */
    /* loaded from: classes.dex */
    class C1274a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f6148a;

        /* renamed from: b */
        final /* synthetic */ BitmapDrawable f6149b;

        /* renamed from: c */
        final /* synthetic */ View f6150c;

        /* renamed from: d */
        final /* synthetic */ float f6151d;

        C1274a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            C1273c.this = r1;
            this.f6148a = viewGroup;
            this.f6149b = bitmapDrawable;
            this.f6150c = view;
            this.f6151d = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1285c0.m21093b(this.f6148a).mo20948b(this.f6149b);
            C1285c0.m21088g(this.f6150c, this.f6151d);
        }
    }

    /* renamed from: b.q.c$b */
    /* loaded from: classes.dex */
    static class C1275b extends Property<Drawable, PointF> {

        /* renamed from: a */
        private Rect f6153a = new Rect();

        C1275b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f6153a);
            Rect rect = this.f6153a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f6153a);
            this.f6153a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f6153a);
        }
    }

    /* renamed from: b.q.c$c */
    /* loaded from: classes.dex */
    static class C1276c extends Property<C1284k, PointF> {
        C1276c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(C1284k c1284k) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C1284k c1284k, PointF pointF) {
            c1284k.m21095c(pointF);
        }
    }

    /* renamed from: b.q.c$d */
    /* loaded from: classes.dex */
    static class C1277d extends Property<C1284k, PointF> {
        C1277d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(C1284k c1284k) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(C1284k c1284k, PointF pointF) {
            c1284k.m21097a(pointF);
        }
    }

    /* renamed from: b.q.c$e */
    /* loaded from: classes.dex */
    static class C1278e extends Property<View, PointF> {
        C1278e(Class cls, String str) {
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
            C1285c0.m21089f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* renamed from: b.q.c$f */
    /* loaded from: classes.dex */
    static class C1279f extends Property<View, PointF> {
        C1279f(Class cls, String str) {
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
            C1285c0.m21089f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: b.q.c$g */
    /* loaded from: classes.dex */
    static class C1280g extends Property<View, PointF> {
        C1280g(Class cls, String str) {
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
            C1285c0.m21089f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* renamed from: b.q.c$h */
    /* loaded from: classes.dex */
    class C1281h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C1284k f6154a;
        private C1284k mViewBounds;

        C1281h(C1284k c1284k) {
            C1273c.this = r1;
            this.f6154a = c1284k;
            this.mViewBounds = c1284k;
        }
    }

    /* renamed from: b.q.c$i */
    /* loaded from: classes.dex */
    class C1282i extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f6156a;

        /* renamed from: b */
        final /* synthetic */ View f6157b;

        /* renamed from: c */
        final /* synthetic */ Rect f6158c;

        /* renamed from: d */
        final /* synthetic */ int f6159d;

        /* renamed from: e */
        final /* synthetic */ int f6160e;

        /* renamed from: f */
        final /* synthetic */ int f6161f;

        /* renamed from: g */
        final /* synthetic */ int f6162g;

        C1282i(View view, Rect rect, int i, int i2, int i3, int i4) {
            C1273c.this = r1;
            this.f6157b = view;
            this.f6158c = rect;
            this.f6159d = i;
            this.f6160e = i2;
            this.f6161f = i3;
            this.f6162g = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6156a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f6156a) {
                C1150w.m21515u0(this.f6157b, this.f6158c);
                C1285c0.m21089f(this.f6157b, this.f6159d, this.f6160e, this.f6161f, this.f6162g);
            }
        }
    }

    /* renamed from: b.q.c$j */
    /* loaded from: classes.dex */
    class C1283j extends C1323n {

        /* renamed from: a */
        boolean f6164a = false;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f6165b;

        C1283j(ViewGroup viewGroup) {
            C1273c.this = r1;
            this.f6165b = viewGroup;
        }

        @Override // p006b.p058q.C1323n, p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: b */
        public void mo21001b(AbstractC1315m abstractC1315m) {
            C1337x.m20952c(this.f6165b, false);
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: c */
        public void mo20961c(AbstractC1315m abstractC1315m) {
            if (!this.f6164a) {
                C1337x.m20952c(this.f6165b, false);
            }
            abstractC1315m.mo20991P(this);
        }

        @Override // p006b.p058q.C1323n, p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: d */
        public void mo21000d(AbstractC1315m abstractC1315m) {
            C1337x.m20952c(this.f6165b, false);
            this.f6164a = true;
        }

        @Override // p006b.p058q.C1323n, p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: e */
        public void mo20999e(AbstractC1315m abstractC1315m) {
            C1337x.m20952c(this.f6165b, true);
        }
    }

    /* renamed from: b.q.c$k */
    /* loaded from: classes.dex */
    public static class C1284k {

        /* renamed from: a */
        private int f6167a;

        /* renamed from: b */
        private int f6168b;

        /* renamed from: c */
        private int f6169c;

        /* renamed from: d */
        private int f6170d;

        /* renamed from: e */
        private View f6171e;

        /* renamed from: f */
        private int f6172f;

        /* renamed from: g */
        private int f6173g;

        C1284k(View view) {
            this.f6171e = view;
        }

        /* renamed from: b */
        private void m21096b() {
            C1285c0.m21089f(this.f6171e, this.f6167a, this.f6168b, this.f6169c, this.f6170d);
            this.f6172f = 0;
            this.f6173g = 0;
        }

        /* renamed from: a */
        void m21097a(PointF pointF) {
            this.f6169c = Math.round(pointF.x);
            this.f6170d = Math.round(pointF.y);
            int i = this.f6173g + 1;
            this.f6173g = i;
            if (this.f6172f == i) {
                m21096b();
            }
        }

        /* renamed from: c */
        void m21095c(PointF pointF) {
            this.f6167a = Math.round(pointF.x);
            this.f6168b = Math.round(pointF.y);
            int i = this.f6172f + 1;
            this.f6172f = i;
            if (i == this.f6173g) {
                m21096b();
            }
        }
    }

    /* renamed from: h0 */
    private void m21111h0(C1332s c1332s) {
        View view = c1332s.f6300b;
        if (!C1150w.m21565S(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c1332s.f6299a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c1332s.f6299a.put("android:changeBounds:parent", c1332s.f6300b.getParent());
        if (this.f6147W) {
            c1332s.f6300b.getLocationInWindow(this.f6145U);
            c1332s.f6299a.put("android:changeBounds:windowX", Integer.valueOf(this.f6145U[0]));
            c1332s.f6299a.put("android:changeBounds:windowY", Integer.valueOf(this.f6145U[1]));
        }
        if (!this.f6146V) {
            return;
        }
        c1332s.f6299a.put("android:changeBounds:clip", C1150w.m21516u(view));
    }

    /* renamed from: i0 */
    private boolean m21110i0(View view, View view2) {
        if (this.f6147W) {
            C1332s m21009t = m21009t(view, true);
            if (m21009t == null) {
                if (view == view2) {
                    return true;
                }
            } else if (view2 == m21009t.f6300b) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: D */
    public String[] mo21032D() {
        return f6137M;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: f */
    public void mo9315f(C1332s c1332s) {
        m21111h0(c1332s);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: i */
    public void mo9313i(C1332s c1332s) {
        m21111h0(c1332s);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: n */
    public Animator mo9312n(ViewGroup viewGroup, C1332s c1332s, C1332s c1332s2) {
        int i;
        View view;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator m20958c;
        Path mo21002a;
        Property<View, PointF> property;
        if (c1332s == null || c1332s2 == null) {
            return null;
        }
        Map<String, Object> map = c1332s.f6299a;
        Map<String, Object> map2 = c1332s2.f6299a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = c1332s2.f6300b;
        if (!m21110i0(viewGroup2, viewGroup3)) {
            int intValue = ((Integer) c1332s.f6299a.get("android:changeBounds:windowX")).intValue();
            int intValue2 = ((Integer) c1332s.f6299a.get("android:changeBounds:windowY")).intValue();
            int intValue3 = ((Integer) c1332s2.f6299a.get("android:changeBounds:windowX")).intValue();
            int intValue4 = ((Integer) c1332s2.f6299a.get("android:changeBounds:windowY")).intValue();
            if (intValue == intValue3 && intValue2 == intValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.f6145U);
            Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(createBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
            float m21092c = C1285c0.m21092c(view2);
            C1285c0.m21088g(view2, 0.0f);
            C1285c0.m21093b(viewGroup).mo20949a(bitmapDrawable);
            AbstractC1300g m21007v = m21007v();
            int[] iArr = this.f6145U;
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C1304i.m21058a(f6138N, m21007v.mo21002a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
            ofPropertyValuesHolder.addListener(new C1274a(viewGroup, bitmapDrawable, view2, m21092c));
            return ofPropertyValuesHolder;
        }
        Rect rect2 = (Rect) c1332s.f6299a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c1332s2.f6299a.get("android:changeBounds:bounds");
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
        Rect rect4 = (Rect) c1332s.f6299a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c1332s2.f6299a.get("android:changeBounds:clip");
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
        if (!this.f6146V) {
            view = view2;
            C1285c0.m21089f(view, i3, i5, i7, i9);
            if (i == 2) {
                if (i11 == i13 && i12 == i14) {
                    mo21002a = m21007v().mo21002a(i3, i5, i4, i6);
                    property = f6143S;
                } else {
                    C1284k c1284k = new C1284k(view);
                    ObjectAnimator m21061a = C1298f.m21061a(c1284k, f6139O, m21007v().mo21002a(i3, i5, i4, i6));
                    ObjectAnimator m21061a2 = C1298f.m21061a(c1284k, f6140P, m21007v().mo21002a(i7, i9, i8, i10));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(m21061a, m21061a2);
                    animatorSet.addListener(new C1281h(c1284k));
                    m20958c = animatorSet;
                }
            } else if (i3 == i4 && i5 == i6) {
                mo21002a = m21007v().mo21002a(i7, i9, i8, i10);
                property = f6141Q;
            } else {
                mo21002a = m21007v().mo21002a(i3, i5, i4, i6);
                property = f6142R;
            }
            m20958c = C1298f.m21061a(view, property, mo21002a);
        } else {
            view = view2;
            C1285c0.m21089f(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
            ObjectAnimator m21061a3 = (i3 == i4 && i5 == i6) ? null : C1298f.m21061a(view, f6143S, m21007v().mo21002a(i3, i5, i4, i6));
            if (rect4 == null) {
                i2 = 0;
                rect = new Rect(0, 0, i11, i12);
            } else {
                i2 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
            if (!rect.equals(rect6)) {
                C1150w.m21515u0(view, rect);
                C1311k c1311k = f6144T;
                Object[] objArr = new Object[2];
                objArr[i2] = rect;
                objArr[1] = rect6;
                ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", c1311k, objArr);
                ofObject.addListener(new C1282i(view, rect5, i4, i6, i8, i10));
                objectAnimator = ofObject;
            } else {
                objectAnimator = null;
            }
            m20958c = C1331r.m20958c(m21061a3, objectAnimator);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C1337x.m20952c(viewGroup4, true);
            mo20986a(new C1283j(viewGroup4));
        }
        return m20958c;
    }
}
