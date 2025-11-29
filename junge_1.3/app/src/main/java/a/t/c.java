package a.t;

import a.h.j.m;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class c extends j {
    public int[] y = new int[2];
    public static final String[] z = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property<Drawable, PointF> A = new a(PointF.class, "boundsOrigin");
    public static final Property<i, PointF> B = new b(PointF.class, "topLeft");
    public static final Property<i, PointF> C = new C0030c(PointF.class, "bottomRight");
    public static final Property<View, PointF> D = new d(PointF.class, "bottomRight");
    public static final Property<View, PointF> E = new e(PointF.class, "topLeft");
    public static final Property<View, PointF> F = new f(PointF.class, "position");
    public static a.t.h G = new a.t.h();

    /* loaded from: classes.dex */
    public static class a extends Property<Drawable, PointF> {

        /* renamed from: a  reason: collision with root package name */
        public Rect f1374a = new Rect();

        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f1374a);
            Rect rect = this.f1374a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            drawable2.copyBounds(this.f1374a);
            this.f1374a.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(this.f1374a);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends Property<i, PointF> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f1378a = Math.round(pointF2.x);
            int round = Math.round(pointF2.y);
            iVar2.f1379b = round;
            int i = iVar2.f1383f + 1;
            iVar2.f1383f = i;
            if (i == iVar2.f1384g) {
                a0.c(iVar2.f1382e, iVar2.f1378a, round, iVar2.f1380c, iVar2.f1381d);
                iVar2.f1383f = 0;
                iVar2.f1384g = 0;
            }
        }
    }

    /* renamed from: a.t.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0030c extends Property<i, PointF> {
        public C0030c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f1380c = Math.round(pointF2.x);
            int round = Math.round(pointF2.y);
            iVar2.f1381d = round;
            int i = iVar2.f1384g + 1;
            iVar2.f1384g = i;
            if (iVar2.f1383f == i) {
                a0.c(iVar2.f1382e, iVar2.f1378a, iVar2.f1379b, iVar2.f1380c, round);
                iVar2.f1383f = 0;
                iVar2.f1384g = 0;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d extends Property<View, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            a0.c(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    /* loaded from: classes.dex */
    public static class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            a0.c(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    /* loaded from: classes.dex */
    public static class f extends Property<View, PointF> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int round = Math.round(pointF2.x);
            int round2 = Math.round(pointF2.y);
            a0.c(view2, round, round2, view2.getWidth() + round, view2.getHeight() + round2);
        }
    }

    /* loaded from: classes.dex */
    public class g extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ i f1375a;
        private i mViewBounds;

        public g(c cVar, i iVar) {
            this.f1375a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* loaded from: classes.dex */
    public class h extends m {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1376a = false;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewGroup f1377b;

        public h(c cVar, ViewGroup viewGroup) {
            this.f1377b = viewGroup;
        }

        @Override // a.t.m, a.t.j.d
        public void a(j jVar) {
            w.b(this.f1377b, false);
        }

        @Override // a.t.m, a.t.j.d
        public void b(j jVar) {
            w.b(this.f1377b, true);
        }

        @Override // a.t.m, a.t.j.d
        public void d(j jVar) {
            w.b(this.f1377b, false);
            this.f1376a = true;
        }

        @Override // a.t.j.d
        public void e(j jVar) {
            if (!this.f1376a) {
                w.b(this.f1377b, false);
            }
            jVar.v(this);
        }
    }

    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public int f1378a;

        /* renamed from: b  reason: collision with root package name */
        public int f1379b;

        /* renamed from: c  reason: collision with root package name */
        public int f1380c;

        /* renamed from: d  reason: collision with root package name */
        public int f1381d;

        /* renamed from: e  reason: collision with root package name */
        public View f1382e;

        /* renamed from: f  reason: collision with root package name */
        public int f1383f;

        /* renamed from: g  reason: collision with root package name */
        public int f1384g;

        public i(View view) {
            this.f1382e = view;
        }
    }

    public final void H(r rVar) {
        View view = rVar.f1454b;
        if (m.m(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            rVar.f1453a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            rVar.f1453a.put("android:changeBounds:parent", rVar.f1454b.getParent());
        }
    }

    @Override // a.t.j
    public void d(r rVar) {
        H(rVar);
    }

    @Override // a.t.j
    public void g(r rVar) {
        H(rVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114  */
    @Override // a.t.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator k(android.view.ViewGroup r19, a.t.r r20, a.t.r r21) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.t.c.k(android.view.ViewGroup, a.t.r, a.t.r):android.animation.Animator");
    }

    @Override // a.t.j
    public String[] p() {
        return z;
    }
}
