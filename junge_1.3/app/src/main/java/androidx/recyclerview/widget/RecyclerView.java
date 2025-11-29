package androidx.recyclerview.widget;

import a.h.j.w.b;
import a.r.c.a;
import a.r.c.a0;
import a.r.c.b;
import a.r.c.b0;
import a.r.c.k;
import a.r.c.m;
import a.r.c.w;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements a.h.j.d {
    public static final Class<?>[] A0;
    public static final Interpolator B0;
    public static final int[] w0 = {16843830};
    public static final boolean x0;
    public static final boolean y0;
    public static final boolean z0;
    public final AccessibilityManager A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public h F;
    public EdgeEffect G;
    public EdgeEffect H;
    public EdgeEffect I;
    public EdgeEffect J;
    public i K;
    public int L;
    public int M;
    public VelocityTracker N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public n T;
    public final int U;
    public final int V;
    public float W;
    public float a0;

    /* renamed from: b  reason: collision with root package name */
    public final t f1826b;
    public boolean b0;

    /* renamed from: c  reason: collision with root package name */
    public final r f1827c;
    public final y c0;

    /* renamed from: d  reason: collision with root package name */
    public u f1828d;
    public a.r.c.m d0;

    /* renamed from: e  reason: collision with root package name */
    public a.r.c.a f1829e;
    public m.b e0;

    /* renamed from: f  reason: collision with root package name */
    public a.r.c.b f1830f;
    public final w f0;

    /* renamed from: g  reason: collision with root package name */
    public final b0 f1831g;
    public p g0;
    public boolean h;
    public List<p> h0;
    public final Rect i;
    public boolean i0;
    public final Rect j;
    public boolean j0;
    public final RectF k;
    public i.b k0;
    public d l;
    public boolean l0;
    public l m;
    public a.r.c.w m0;
    public s n;
    public g n0;
    public final ArrayList<k> o;
    public final int[] o0;
    public final ArrayList<o> p;
    public a.h.j.e p0;
    public o q;
    public final int[] q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final int[] s0;
    public boolean t;
    public final List<z> t0;
    public boolean u;
    public Runnable u0;
    public int v;
    public final b0.b v0;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = RecyclerView.this.K;
            if (iVar != null) {
                a.r.c.k kVar = (a.r.c.k) iVar;
                boolean z = !kVar.h.isEmpty();
                boolean z2 = !kVar.j.isEmpty();
                boolean z3 = !kVar.k.isEmpty();
                boolean z4 = !kVar.i.isEmpty();
                if (z || z2 || z4 || z3) {
                    Iterator<z> it = kVar.h.iterator();
                    while (it.hasNext()) {
                        z next = it.next();
                        View view = next.f1904a;
                        ViewPropertyAnimator animate = view.animate();
                        kVar.q.add(next);
                        animate.setDuration(kVar.f1839d).alpha(0.0f).setListener(new a.r.c.f(kVar, next, animate, view)).start();
                    }
                    kVar.h.clear();
                    if (z2) {
                        ArrayList<k.b> arrayList = new ArrayList<>();
                        arrayList.addAll(kVar.j);
                        kVar.m.add(arrayList);
                        kVar.j.clear();
                        a.r.c.c cVar = new a.r.c.c(kVar, arrayList);
                        if (z) {
                            View view2 = arrayList.get(0).f1309a.f1904a;
                            long j = kVar.f1839d;
                            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
                            view2.postOnAnimationDelayed(cVar, j);
                        } else {
                            cVar.run();
                        }
                    }
                    if (z3) {
                        ArrayList<k.a> arrayList2 = new ArrayList<>();
                        arrayList2.addAll(kVar.k);
                        kVar.n.add(arrayList2);
                        kVar.k.clear();
                        a.r.c.d dVar = new a.r.c.d(kVar, arrayList2);
                        if (z) {
                            View view3 = arrayList2.get(0).f1303a.f1904a;
                            long j2 = kVar.f1839d;
                            WeakHashMap<View, String> weakHashMap2 = a.h.j.m.f910a;
                            view3.postOnAnimationDelayed(dVar, j2);
                        } else {
                            dVar.run();
                        }
                    }
                    if (z4) {
                        ArrayList<z> arrayList3 = new ArrayList<>();
                        arrayList3.addAll(kVar.i);
                        kVar.l.add(arrayList3);
                        kVar.i.clear();
                        a.r.c.e eVar = new a.r.c.e(kVar, arrayList3);
                        if (z || z2 || z3) {
                            long j3 = 0;
                            long j4 = z ? kVar.f1839d : 0L;
                            long j5 = z2 ? kVar.f1840e : 0L;
                            if (z3) {
                                j3 = kVar.f1841f;
                            }
                            View view4 = arrayList3.get(0).f1904a;
                            WeakHashMap<View, String> weakHashMap3 = a.h.j.m.f910a;
                            view4.postOnAnimationDelayed(eVar, Math.max(j5, j3) + j4);
                        } else {
                            eVar.run();
                        }
                    }
                }
            }
            RecyclerView.this.l0 = false;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public class c implements b0.b {
        public c() {
        }

        public void a(z zVar, i.c cVar, i.c cVar2) {
            boolean z;
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.getClass();
            zVar.s(false);
            a.r.c.x xVar = (a.r.c.x) recyclerView.K;
            xVar.getClass();
            if (cVar == null || ((i = cVar.f1842a) == (i2 = cVar2.f1842a) && cVar.f1843b == cVar2.f1843b)) {
                a.r.c.k kVar = (a.r.c.k) xVar;
                kVar.n(zVar);
                zVar.f1904a.setAlpha(0.0f);
                kVar.i.add(zVar);
                z = true;
            } else {
                z = xVar.i(zVar, i, cVar.f1843b, i2, cVar2.f1843b);
            }
            if (z) {
                recyclerView.Z();
            }
        }

        public void b(z zVar, i.c cVar, i.c cVar2) {
            boolean z;
            RecyclerView.this.f1827c.l(zVar);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f(zVar);
            zVar.s(false);
            a.r.c.x xVar = (a.r.c.x) recyclerView.K;
            xVar.getClass();
            int i = cVar.f1842a;
            int i2 = cVar.f1843b;
            View view = zVar.f1904a;
            int left = cVar2 == null ? view.getLeft() : cVar2.f1842a;
            int top = cVar2 == null ? view.getTop() : cVar2.f1843b;
            if (zVar.l() || (i == left && i2 == top)) {
                a.r.c.k kVar = (a.r.c.k) xVar;
                kVar.n(zVar);
                kVar.h.add(zVar);
                z = true;
            } else {
                view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                z = xVar.i(zVar, i, i2, left, top);
            }
            if (z) {
                recyclerView.Z();
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d<VH extends z> {

        /* renamed from: a  reason: collision with root package name */
        public final e f1834a = new e();

        /* renamed from: b  reason: collision with root package name */
        public boolean f1835b = false;

        public abstract int a();

        public long b(int i) {
            return -1L;
        }

        public int c(int i) {
            return 0;
        }

        public abstract void d(VH vh, int i);

        public abstract VH e(ViewGroup viewGroup, int i);

        public void f(VH vh) {
        }
    }

    /* loaded from: classes.dex */
    public static class e extends Observable<f> {
        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((f) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        int a(int i, int i2);
    }

    /* loaded from: classes.dex */
    public static class h {
        public EdgeEffect a(RecyclerView recyclerView) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* loaded from: classes.dex */
    public static abstract class i {

        /* renamed from: a  reason: collision with root package name */
        public b f1836a = null;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<a> f1837b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        public long f1838c = 120;

        /* renamed from: d  reason: collision with root package name */
        public long f1839d = 120;

        /* renamed from: e  reason: collision with root package name */
        public long f1840e = 250;

        /* renamed from: f  reason: collision with root package name */
        public long f1841f = 250;

        /* loaded from: classes.dex */
        public interface a {
            void a();
        }

        /* loaded from: classes.dex */
        public interface b {
        }

        /* loaded from: classes.dex */
        public static class c {

            /* renamed from: a  reason: collision with root package name */
            public int f1842a;

            /* renamed from: b  reason: collision with root package name */
            public int f1843b;
        }

        public static int b(z zVar) {
            int i = zVar.j & 14;
            if (zVar.j()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int i2 = zVar.f1907d;
            RecyclerView recyclerView = zVar.r;
            int H = recyclerView == null ? -1 : recyclerView.H(zVar);
            return (i2 == -1 || H == -1 || i2 == H) ? i : i | 2048;
        }

        public abstract boolean a(z zVar, z zVar2, c cVar, c cVar2);

        public final void c(z zVar) {
            b bVar = this.f1836a;
            if (bVar != null) {
                j jVar = (j) bVar;
                jVar.getClass();
                boolean z = true;
                zVar.s(true);
                if (zVar.h != null && zVar.i == null) {
                    zVar.h = null;
                }
                zVar.i = null;
                if (!((zVar.j & 16) != 0)) {
                    RecyclerView recyclerView = RecyclerView.this;
                    View view = zVar.f1904a;
                    recyclerView.l0();
                    a.r.c.b bVar2 = recyclerView.f1830f;
                    int indexOfChild = ((a.r.c.u) bVar2.f1264a).f1354a.indexOfChild(view);
                    if (indexOfChild == -1) {
                        bVar2.l(view);
                    } else if (bVar2.f1265b.d(indexOfChild)) {
                        bVar2.f1265b.f(indexOfChild);
                        bVar2.l(view);
                        ((a.r.c.u) bVar2.f1264a).c(indexOfChild);
                    } else {
                        z = false;
                    }
                    if (z) {
                        z K = RecyclerView.K(view);
                        recyclerView.f1827c.l(K);
                        recyclerView.f1827c.i(K);
                    }
                    recyclerView.n0(!z);
                    if (!z && zVar.n()) {
                        RecyclerView.this.removeDetachedView(zVar.f1904a, false);
                    }
                }
            }
        }

        public final void d() {
            int size = this.f1837b.size();
            for (int i = 0; i < size; i++) {
                this.f1837b.get(i).a();
            }
            this.f1837b.clear();
        }

        public abstract void e(z zVar);

        public abstract void f();

        public abstract boolean g();

        public c h(z zVar) {
            c cVar = new c();
            View view = zVar.f1904a;
            cVar.f1842a = view.getLeft();
            cVar.f1843b = view.getTop();
            view.getRight();
            view.getBottom();
            return cVar;
        }
    }

    /* loaded from: classes.dex */
    public class j implements i.b {
        public j() {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class k {
        public void d(Canvas canvas, RecyclerView recyclerView, w wVar) {
        }

        public void e(Canvas canvas, RecyclerView recyclerView, w wVar) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class l {

        /* renamed from: a  reason: collision with root package name */
        public a.r.c.b f1845a;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView f1846b;

        /* renamed from: c  reason: collision with root package name */
        public final a0.b f1847c;

        /* renamed from: d  reason: collision with root package name */
        public final a0.b f1848d;

        /* renamed from: e  reason: collision with root package name */
        public a0 f1849e;

        /* renamed from: f  reason: collision with root package name */
        public a0 f1850f;

        /* renamed from: g  reason: collision with root package name */
        public v f1851g;
        public boolean h = false;
        public boolean i = false;
        public boolean j = true;
        public boolean k = true;
        public int l;
        public boolean m;
        public int n;
        public int o;
        public int p;
        public int q;

        /* loaded from: classes.dex */
        public class a implements a0.b {
            public a() {
            }

            @Override // a.r.c.a0.b
            public View a(int i) {
                return l.this.x(i);
            }

            @Override // a.r.c.a0.b
            public int b() {
                l lVar = l.this;
                return lVar.p - lVar.O();
            }

            @Override // a.r.c.a0.b
            public int c() {
                return l.this.N();
            }

            @Override // a.r.c.a0.b
            public int d(View view) {
                return l.this.G(view) + ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).rightMargin;
            }

            @Override // a.r.c.a0.b
            public int e(View view) {
                return l.this.D(view) - ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).leftMargin;
            }
        }

        /* loaded from: classes.dex */
        public class b implements a0.b {
            public b() {
            }

            @Override // a.r.c.a0.b
            public View a(int i) {
                return l.this.x(i);
            }

            @Override // a.r.c.a0.b
            public int b() {
                l lVar = l.this;
                return lVar.q - lVar.M();
            }

            @Override // a.r.c.a0.b
            public int c() {
                return l.this.P();
            }

            @Override // a.r.c.a0.b
            public int d(View view) {
                return l.this.B(view) + ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).bottomMargin;
            }

            @Override // a.r.c.a0.b
            public int e(View view) {
                return l.this.H(view) - ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).topMargin;
            }
        }

        /* loaded from: classes.dex */
        public interface c {
        }

        /* loaded from: classes.dex */
        public static class d {

            /* renamed from: a  reason: collision with root package name */
            public int f1854a;

            /* renamed from: b  reason: collision with root package name */
            public int f1855b;

            /* renamed from: c  reason: collision with root package name */
            public boolean f1856c;

            /* renamed from: d  reason: collision with root package name */
            public boolean f1857d;
        }

        public l() {
            a aVar = new a();
            this.f1847c = aVar;
            b bVar = new b();
            this.f1848d = bVar;
            this.f1849e = new a0(aVar);
            this.f1850f = new a0(bVar);
        }

        public static d R(Context context, AttributeSet attributeSet, int i, int i2) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.r.b.f1247a, i, i2);
            dVar.f1854a = obtainStyledAttributes.getInt(0, 1);
            dVar.f1855b = obtainStyledAttributes.getInt(10, 1);
            dVar.f1856c = obtainStyledAttributes.getBoolean(9, false);
            dVar.f1857d = obtainStyledAttributes.getBoolean(11, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        public static boolean X(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public static int h(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
            if (r5 == 1073741824) goto L_0x0021;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int z(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L_0x001a
                if (r7 < 0) goto L_0x0011
                goto L_0x001c
            L_0x0011:
                if (r7 != r1) goto L_0x002f
                if (r5 == r2) goto L_0x0021
                if (r5 == 0) goto L_0x002f
                if (r5 == r3) goto L_0x0021
                goto L_0x002f
            L_0x001a:
                if (r7 < 0) goto L_0x001f
            L_0x001c:
                r5 = 1073741824(0x40000000, float:2.0)
                goto L_0x0031
            L_0x001f:
                if (r7 != r1) goto L_0x0023
            L_0x0021:
                r7 = r4
                goto L_0x0031
            L_0x0023:
                if (r7 != r0) goto L_0x002f
                if (r5 == r2) goto L_0x002c
                if (r5 != r3) goto L_0x002a
                goto L_0x002c
            L_0x002a:
                r5 = 0
                goto L_0x0021
            L_0x002c:
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L_0x0021
            L_0x002f:
                r5 = 0
                r7 = 0
            L_0x0031:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.l.z(int, int, int, int, boolean):int");
        }

        public int A(r rVar, w wVar) {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView == null || recyclerView.l == null || !e()) {
                return 1;
            }
            return this.f1846b.l.a();
        }

        public void A0(int i) {
        }

        public int B(View view) {
            return view.getBottom() + ((m) view.getLayoutParams()).f1859b.bottom;
        }

        public boolean B0(int i) {
            int i2;
            int i3;
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                i2 = recyclerView.canScrollVertically(1) ? (this.q - P()) - M() : 0;
                if (this.f1846b.canScrollHorizontally(1)) {
                    i3 = (this.p - N()) - O();
                }
                i3 = 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                i2 = recyclerView.canScrollVertically(-1) ? -((this.q - P()) - M()) : 0;
                if (this.f1846b.canScrollHorizontally(-1)) {
                    i3 = -((this.p - N()) - O());
                }
                i3 = 0;
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f1846b.k0(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void C(View view, Rect rect) {
            int[] iArr = RecyclerView.w0;
            m mVar = (m) view.getLayoutParams();
            Rect rect2 = mVar.f1859b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) mVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public boolean C0() {
            return false;
        }

        public int D(View view) {
            return view.getLeft() - ((m) view.getLayoutParams()).f1859b.left;
        }

        public void D0(r rVar) {
            for (int y = y() - 1; y >= 0; y--) {
                if (!RecyclerView.K(x(y)).t()) {
                    G0(y, rVar);
                }
            }
        }

        public int E(View view) {
            Rect rect = ((m) view.getLayoutParams()).f1859b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void E0(r rVar) {
            int size = rVar.f1868a.size();
            for (int i = size - 1; i >= 0; i--) {
                View view = rVar.f1868a.get(i).f1904a;
                z K = RecyclerView.K(view);
                if (!K.t()) {
                    K.s(false);
                    if (K.n()) {
                        this.f1846b.removeDetachedView(view, false);
                    }
                    i iVar = this.f1846b.K;
                    if (iVar != null) {
                        iVar.e(K);
                    }
                    K.s(true);
                    z K2 = RecyclerView.K(view);
                    K2.n = null;
                    K2.o = false;
                    K2.d();
                    rVar.i(K2);
                }
            }
            rVar.f1868a.clear();
            ArrayList<z> arrayList = rVar.f1869b;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (size > 0) {
                this.f1846b.invalidate();
            }
        }

        public int F(View view) {
            Rect rect = ((m) view.getLayoutParams()).f1859b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void F0(View view, r rVar) {
            a.r.c.b bVar = this.f1845a;
            int indexOfChild = ((a.r.c.u) bVar.f1264a).f1354a.indexOfChild(view);
            if (indexOfChild >= 0) {
                if (bVar.f1265b.f(indexOfChild)) {
                    bVar.l(view);
                }
                ((a.r.c.u) bVar.f1264a).c(indexOfChild);
            }
            rVar.h(view);
        }

        public int G(View view) {
            return view.getRight() + ((m) view.getLayoutParams()).f1859b.right;
        }

        public void G0(int i, r rVar) {
            View x = x(i);
            H0(i);
            rVar.h(x);
        }

        public int H(View view) {
            return view.getTop() - ((m) view.getLayoutParams()).f1859b.top;
        }

        public void H0(int i) {
            a.r.c.b bVar;
            int f2;
            View a2;
            if (x(i) != null && (a2 = ((a.r.c.u) bVar.f1264a).a((f2 = (bVar = this.f1845a).f(i)))) != null) {
                if (bVar.f1265b.f(f2)) {
                    bVar.l(a2);
                }
                ((a.r.c.u) bVar.f1264a).c(f2);
            }
        }

        public View I() {
            View focusedChild;
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f1845a.f1266c.contains(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00b8, code lost:
            if (r1 == false) goto L_0x00bf;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean I0(androidx.recyclerview.widget.RecyclerView r19, android.view.View r20, android.graphics.Rect r21, boolean r22, boolean r23) {
            /*
                r18 = this;
                r0 = r18
                r1 = r21
                r2 = 2
                int[] r2 = new int[r2]
                int r3 = r18.N()
                int r4 = r18.P()
                int r5 = r0.p
                int r6 = r18.O()
                int r5 = r5 - r6
                int r6 = r0.q
                int r7 = r18.M()
                int r6 = r6 - r7
                int r7 = r20.getLeft()
                int r8 = r1.left
                int r7 = r7 + r8
                int r8 = r20.getScrollX()
                int r7 = r7 - r8
                int r8 = r20.getTop()
                int r9 = r1.top
                int r8 = r8 + r9
                int r9 = r20.getScrollY()
                int r8 = r8 - r9
                int r9 = r21.width()
                int r9 = r9 + r7
                int r1 = r21.height()
                int r1 = r1 + r8
                int r7 = r7 - r3
                r3 = 0
                int r10 = java.lang.Math.min(r3, r7)
                int r8 = r8 - r4
                int r4 = java.lang.Math.min(r3, r8)
                int r9 = r9 - r5
                int r5 = java.lang.Math.max(r3, r9)
                int r1 = r1 - r6
                int r1 = java.lang.Math.max(r3, r1)
                int r6 = r18.J()
                r11 = 1
                if (r6 != r11) goto L_0x0063
                if (r5 == 0) goto L_0x005e
                goto L_0x006b
            L_0x005e:
                int r5 = java.lang.Math.max(r10, r9)
                goto L_0x006b
            L_0x0063:
                if (r10 == 0) goto L_0x0066
                goto L_0x006a
            L_0x0066:
                int r10 = java.lang.Math.min(r7, r5)
            L_0x006a:
                r5 = r10
            L_0x006b:
                if (r4 == 0) goto L_0x006e
                goto L_0x0072
            L_0x006e:
                int r4 = java.lang.Math.min(r8, r1)
            L_0x0072:
                r2[r3] = r5
                r2[r11] = r4
                r13 = r2[r3]
                r14 = r2[r11]
                if (r23 == 0) goto L_0x00ba
                android.view.View r1 = r19.getFocusedChild()
                if (r1 != 0) goto L_0x0083
                goto L_0x00b7
            L_0x0083:
                int r2 = r18.N()
                int r4 = r18.P()
                int r5 = r0.p
                int r6 = r18.O()
                int r5 = r5 - r6
                int r6 = r0.q
                int r7 = r18.M()
                int r6 = r6 - r7
                androidx.recyclerview.widget.RecyclerView r7 = r0.f1846b
                android.graphics.Rect r7 = r7.i
                r0.C(r1, r7)
                int r1 = r7.left
                int r1 = r1 - r13
                if (r1 >= r5) goto L_0x00b7
                int r1 = r7.right
                int r1 = r1 - r13
                if (r1 <= r2) goto L_0x00b7
                int r1 = r7.top
                int r1 = r1 - r14
                if (r1 >= r6) goto L_0x00b7
                int r1 = r7.bottom
                int r1 = r1 - r14
                if (r1 > r4) goto L_0x00b5
                goto L_0x00b7
            L_0x00b5:
                r1 = 1
                goto L_0x00b8
            L_0x00b7:
                r1 = 0
            L_0x00b8:
                if (r1 == 0) goto L_0x00bf
            L_0x00ba:
                if (r13 != 0) goto L_0x00c0
                if (r14 == 0) goto L_0x00bf
                goto L_0x00c0
            L_0x00bf:
                return r3
            L_0x00c0:
                if (r22 == 0) goto L_0x00c8
                r1 = r19
                r1.scrollBy(r13, r14)
                goto L_0x00d4
            L_0x00c8:
                r1 = r19
                r17 = 0
                r16 = -2147483648(0xffffffff80000000, float:-0.0)
                r15 = 0
                r12 = r19
                r12.k0(r13, r14, r15, r16, r17)
            L_0x00d4:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.l.I0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
        }

        public int J() {
            RecyclerView recyclerView = this.f1846b;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            return recyclerView.getLayoutDirection();
        }

        public void J0() {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int K() {
            RecyclerView recyclerView = this.f1846b;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            return recyclerView.getMinimumHeight();
        }

        public int K0(int i, r rVar, w wVar) {
            return 0;
        }

        public int L() {
            RecyclerView recyclerView = this.f1846b;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            return recyclerView.getMinimumWidth();
        }

        public void L0(int i) {
        }

        public int M() {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int M0(int i, r rVar, w wVar) {
            return 0;
        }

        public int N() {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void N0(RecyclerView recyclerView) {
            O0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public int O() {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public void O0(int i, int i2) {
            this.p = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.n = mode;
            if (mode == 0 && !RecyclerView.y0) {
                this.p = 0;
            }
            this.q = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.o = mode2;
            if (mode2 == 0 && !RecyclerView.y0) {
                this.q = 0;
            }
        }

        public int P() {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public void P0(Rect rect, int i, int i2) {
            int O = O() + N() + rect.width();
            int M = M() + P() + rect.height();
            this.f1846b.setMeasuredDimension(h(i, O, L()), h(i2, M, K()));
        }

        public int Q(View view) {
            return ((m) view.getLayoutParams()).a();
        }

        public void Q0(int i, int i2) {
            int y = y();
            if (y == 0) {
                this.f1846b.o(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < y; i7++) {
                View x = x(i7);
                Rect rect = this.f1846b.i;
                C(x, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.f1846b.i.set(i5, i6, i3, i4);
            P0(this.f1846b.i, i, i2);
        }

        public void R0(RecyclerView recyclerView) {
            int i;
            if (recyclerView == null) {
                this.f1846b = null;
                this.f1845a = null;
                i = 0;
                this.p = 0;
            } else {
                this.f1846b = recyclerView;
                this.f1845a = recyclerView.f1830f;
                this.p = recyclerView.getWidth();
                i = recyclerView.getHeight();
            }
            this.q = i;
            this.n = 1073741824;
            this.o = 1073741824;
        }

        public int S(r rVar, w wVar) {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView == null || recyclerView.l == null || !f()) {
                return 1;
            }
            return this.f1846b.l.a();
        }

        public boolean S0(View view, int i, int i2, m mVar) {
            return view.isLayoutRequested() || !this.j || !X(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) mVar).width) || !X(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) mVar).height);
        }

        public int T() {
            return 0;
        }

        public boolean T0() {
            return false;
        }

        public void U(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((m) view.getLayoutParams()).f1859b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (!(this.f1846b == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
                RectF rectF = this.f1846b.k;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean U0(View view, int i, int i2, m mVar) {
            return !this.j || !X(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) mVar).width) || !X(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) mVar).height);
        }

        public boolean V() {
            return false;
        }

        public void V0(RecyclerView recyclerView, w wVar, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public boolean W() {
            return false;
        }

        public void W0(v vVar) {
            v vVar2 = this.f1851g;
            if (!(vVar2 == null || vVar == vVar2 || !vVar2.f1881e)) {
                vVar2.d();
            }
            this.f1851g = vVar;
            RecyclerView recyclerView = this.f1846b;
            vVar.getClass();
            recyclerView.c0.c();
            if (vVar.h) {
                StringBuilder i = b.a.a.a.a.i("An instance of ");
                i.append(vVar.getClass().getSimpleName());
                i.append(" was started more than once. Each instance of");
                i.append(vVar.getClass().getSimpleName());
                i.append(" is intended to only be used once. You should create a new instance for each use.");
                Log.w("RecyclerView", i.toString());
            }
            vVar.f1878b = recyclerView;
            vVar.f1879c = this;
            int i2 = vVar.f1877a;
            if (i2 != -1) {
                recyclerView.f0.f1891a = i2;
                vVar.f1881e = true;
                vVar.f1880d = true;
                vVar.f1882f = recyclerView.m.t(i2);
                vVar.f1878b.c0.a();
                vVar.h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        public boolean X0() {
            return false;
        }

        public boolean Y(View view, boolean z) {
            boolean z2 = this.f1849e.b(view, 24579) && this.f1850f.b(view, 24579);
            return z ? z2 : !z2;
        }

        public void Z(View view, int i, int i2, int i3, int i4) {
            m mVar = (m) view.getLayoutParams();
            Rect rect = mVar.f1859b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) mVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) mVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) mVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public void a0(int i) {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null) {
                int e2 = recyclerView.f1830f.e();
                for (int i2 = 0; i2 < e2; i2++) {
                    recyclerView.f1830f.d(i2).offsetLeftAndRight(i);
                }
            }
        }

        public void b(View view) {
            c(view, -1, false);
        }

        public void b0(int i) {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null) {
                int e2 = recyclerView.f1830f.e();
                for (int i2 = 0; i2 < e2; i2++) {
                    recyclerView.f1830f.d(i2).offsetTopAndBottom(i);
                }
            }
        }

        public final void c(View view, int i, boolean z) {
            z K = RecyclerView.K(view);
            if (z || K.l()) {
                this.f1846b.f1831g.a(K);
            } else {
                this.f1846b.f1831g.f(K);
            }
            m mVar = (m) view.getLayoutParams();
            if (K.u() || K.m()) {
                if (K.m()) {
                    K.n.l(K);
                } else {
                    K.d();
                }
                this.f1845a.b(view, i, view.getLayoutParams(), false);
            } else {
                int i2 = -1;
                if (view.getParent() == this.f1846b) {
                    int j = this.f1845a.j(view);
                    if (i == -1) {
                        i = this.f1845a.e();
                    }
                    if (j == -1) {
                        StringBuilder i3 = b.a.a.a.a.i("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                        i3.append(this.f1846b.indexOfChild(view));
                        throw new IllegalStateException(b.a.a.a.a.a(this.f1846b, i3));
                    } else if (j != i) {
                        l lVar = this.f1846b.m;
                        View x = lVar.x(j);
                        if (x != null) {
                            lVar.x(j);
                            lVar.r(j);
                            m mVar2 = (m) x.getLayoutParams();
                            z K2 = RecyclerView.K(x);
                            if (K2.l()) {
                                lVar.f1846b.f1831g.a(K2);
                            } else {
                                lVar.f1846b.f1831g.f(K2);
                            }
                            lVar.f1845a.b(x, i, mVar2, K2.l());
                        } else {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + j + lVar.f1846b.toString());
                        }
                    }
                } else {
                    this.f1845a.a(view, i, false);
                    mVar.f1860c = true;
                    v vVar = this.f1851g;
                    if (vVar != null && vVar.f1881e) {
                        vVar.f1878b.getClass();
                        z K3 = RecyclerView.K(view);
                        if (K3 != null) {
                            i2 = K3.e();
                        }
                        if (i2 == vVar.f1877a) {
                            vVar.f1882f = view;
                        }
                    }
                }
            }
            if (mVar.f1861d) {
                K.f1904a.invalidate();
                mVar.f1861d = false;
            }
        }

        public void c0() {
        }

        public void d(String str) {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public boolean d0() {
            return false;
        }

        public boolean e() {
            return false;
        }

        public void e0() {
        }

        public boolean f() {
            return false;
        }

        @Deprecated
        public void f0() {
        }

        public boolean g(m mVar) {
            return mVar != null;
        }

        public void g0(RecyclerView recyclerView, r rVar) {
            f0();
        }

        public View h0(View view, int i, r rVar, w wVar) {
            return null;
        }

        public void i(int i, int i2, w wVar, c cVar) {
        }

        public void i0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f1846b;
            r rVar = recyclerView.f1827c;
            w wVar = recyclerView.f0;
            j0(accessibilityEvent);
        }

        public void j(int i, c cVar) {
        }

        public void j0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z = true;
                if (!recyclerView.canScrollVertically(1) && !this.f1846b.canScrollVertically(-1) && !this.f1846b.canScrollHorizontally(-1) && !this.f1846b.canScrollHorizontally(1)) {
                    z = false;
                }
                accessibilityEvent.setScrollable(z);
                d dVar = this.f1846b.l;
                if (dVar != null) {
                    accessibilityEvent.setItemCount(dVar.a());
                }
            }
        }

        public int k(w wVar) {
            return 0;
        }

        public void k0(View view, a.h.j.w.b bVar) {
            z K = RecyclerView.K(view);
            if (K != null && !K.l() && !this.f1845a.k(K.f1904a)) {
                RecyclerView recyclerView = this.f1846b;
                l0(recyclerView.f1827c, recyclerView.f0, view, bVar);
            }
        }

        public int l(w wVar) {
            return 0;
        }

        public void l0(r rVar, w wVar, View view, a.h.j.w.b bVar) {
            bVar.o(b.c.a(f() ? Q(view) : 0, 1, e() ? Q(view) : 0, 1, false, false));
        }

        public int m(w wVar) {
            return 0;
        }

        public View m0() {
            return null;
        }

        public int n(w wVar) {
            return 0;
        }

        public void n0(RecyclerView recyclerView, int i, int i2) {
        }

        public int o(w wVar) {
            return 0;
        }

        public void o0(RecyclerView recyclerView) {
        }

        public int p(w wVar) {
            return 0;
        }

        public void p0(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public void q(r rVar) {
            int y = y();
            while (true) {
                y--;
                if (y >= 0) {
                    View x = x(y);
                    z K = RecyclerView.K(x);
                    if (!K.t()) {
                        if (!K.j() || K.l() || this.f1846b.l.f1835b) {
                            x(y);
                            r(y);
                            rVar.j(x);
                            this.f1846b.f1831g.f(K);
                        } else {
                            H0(y);
                            rVar.i(K);
                        }
                    }
                } else {
                    return;
                }
            }
        }

        public void q0(RecyclerView recyclerView, int i, int i2) {
        }

        public final void r(int i) {
            this.f1845a.c(i);
        }

        public void r0() {
        }

        public View s(View view) {
            View C;
            RecyclerView recyclerView = this.f1846b;
            if (recyclerView == null || (C = recyclerView.C(view)) == null || this.f1845a.f1266c.contains(C)) {
                return null;
            }
            return C;
        }

        public void s0(RecyclerView recyclerView, int i, int i2, Object obj) {
            r0();
        }

        public View t(int i) {
            int y = y();
            for (int i2 = 0; i2 < y; i2++) {
                View x = x(i2);
                z K = RecyclerView.K(x);
                if (K != null && K.e() == i && !K.t() && (this.f1846b.f0.f1897g || !K.l())) {
                    return x;
                }
            }
            return null;
        }

        public void t0(r rVar, w wVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public abstract m u();

        public void u0(w wVar) {
        }

        public m v(Context context, AttributeSet attributeSet) {
            return new m(context, attributeSet);
        }

        public void v0(int i, int i2) {
            this.f1846b.o(i, i2);
        }

        public m w(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof m ? new m((m) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new m((ViewGroup.MarginLayoutParams) layoutParams) : new m(layoutParams);
        }

        @Deprecated
        public boolean w0(RecyclerView recyclerView) {
            v vVar = this.f1851g;
            return (vVar != null && vVar.f1881e) || recyclerView.O();
        }

        public View x(int i) {
            a.r.c.b bVar = this.f1845a;
            if (bVar == null) {
                return null;
            }
            return ((a.r.c.u) bVar.f1264a).a(bVar.f(i));
        }

        public boolean x0(RecyclerView recyclerView, View view, View view2) {
            return w0(recyclerView);
        }

        public int y() {
            a.r.c.b bVar = this.f1845a;
            if (bVar != null) {
                return bVar.e();
            }
            return 0;
        }

        public void y0(Parcelable parcelable) {
        }

        public Parcelable z0() {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class m extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public z f1858a;

        /* renamed from: b  reason: collision with root package name */
        public final Rect f1859b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        public boolean f1860c = true;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1861d = false;

        public m(int i, int i2) {
            super(i, i2);
        }

        public m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public m(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public m(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public m(m mVar) {
            super((ViewGroup.LayoutParams) mVar);
        }

        public int a() {
            return this.f1858a.e();
        }

        public boolean b() {
            return this.f1858a.o();
        }

        public boolean c() {
            return this.f1858a.l();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class n {
    }

    /* loaded from: classes.dex */
    public interface o {
        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z);
    }

    /* loaded from: classes.dex */
    public static abstract class p {
        public void a(RecyclerView recyclerView, int i) {
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* loaded from: classes.dex */
    public static class q {

        /* renamed from: a  reason: collision with root package name */
        public SparseArray<a> f1862a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        public int f1863b = 0;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public final ArrayList<z> f1864a = new ArrayList<>();

            /* renamed from: b  reason: collision with root package name */
            public int f1865b = 5;

            /* renamed from: c  reason: collision with root package name */
            public long f1866c = 0;

            /* renamed from: d  reason: collision with root package name */
            public long f1867d = 0;
        }

        public final a a(int i) {
            a aVar = this.f1862a.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f1862a.put(i, aVar2);
            return aVar2;
        }

        public long b(long j, long j2) {
            if (j == 0) {
                return j2;
            }
            return (j2 / 4) + ((j / 4) * 3);
        }
    }

    /* loaded from: classes.dex */
    public final class r {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList<z> f1868a;

        /* renamed from: d  reason: collision with root package name */
        public final List<z> f1871d;

        /* renamed from: g  reason: collision with root package name */
        public q f1874g;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<z> f1869b = null;

        /* renamed from: c  reason: collision with root package name */
        public final ArrayList<z> f1870c = new ArrayList<>();

        /* renamed from: e  reason: collision with root package name */
        public int f1872e = 2;

        /* renamed from: f  reason: collision with root package name */
        public int f1873f = 2;

        public r() {
            ArrayList<z> arrayList = new ArrayList<>();
            this.f1868a = arrayList;
            this.f1871d = Collections.unmodifiableList(arrayList);
        }

        public void a(z zVar, boolean z) {
            RecyclerView.k(zVar);
            View view = zVar.f1904a;
            a.r.c.w wVar = RecyclerView.this.m0;
            if (wVar != null) {
                w.a aVar = wVar.f1357e;
                a.h.j.m.v(view, aVar instanceof w.a ? aVar.f1359e.remove(view) : null);
            }
            if (z) {
                s sVar = RecyclerView.this.n;
                if (sVar != null) {
                    sVar.a(zVar);
                }
                d dVar = RecyclerView.this.l;
                if (dVar != null) {
                    dVar.f(zVar);
                }
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f0 != null) {
                    recyclerView.f1831g.g(zVar);
                }
            }
            zVar.r = null;
            q d2 = d();
            d2.getClass();
            int i = zVar.f1909f;
            ArrayList<z> arrayList = d2.a(i).f1864a;
            if (d2.f1862a.get(i).f1865b > arrayList.size()) {
                zVar.q();
                arrayList.add(zVar);
            }
        }

        public void b() {
            this.f1868a.clear();
            f();
        }

        public int c(int i) {
            if (i < 0 || i >= RecyclerView.this.f0.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append("invalid position ");
                sb.append(i);
                sb.append(". State item count is ");
                sb.append(RecyclerView.this.f0.b());
                throw new IndexOutOfBoundsException(b.a.a.a.a.a(RecyclerView.this, sb));
            }
            RecyclerView recyclerView = RecyclerView.this;
            return !recyclerView.f0.f1897g ? i : recyclerView.f1829e.f(i, 0);
        }

        public q d() {
            if (this.f1874g == null) {
                this.f1874g = new q();
            }
            return this.f1874g;
        }

        public final void e(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    e((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                    return;
                }
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }

        public void f() {
            for (int size = this.f1870c.size() - 1; size >= 0; size--) {
                g(size);
            }
            this.f1870c.clear();
            if (RecyclerView.z0) {
                m.b bVar = RecyclerView.this.e0;
                int[] iArr = bVar.f1334c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                bVar.f1335d = 0;
            }
        }

        public void g(int i) {
            a(this.f1870c.get(i), true);
            this.f1870c.remove(i);
        }

        public void h(View view) {
            z K = RecyclerView.K(view);
            if (K.n()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (K.m()) {
                K.n.l(K);
            } else if (K.u()) {
                K.d();
            }
            i(K);
            if (RecyclerView.this.K != null && !K.k()) {
                RecyclerView.this.K.e(K);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00a2 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:62:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void i(androidx.recyclerview.widget.RecyclerView.z r6) {
            /*
                Method dump skipped, instructions count: 257
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.r.i(androidx.recyclerview.widget.RecyclerView$z):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void j(android.view.View r5) {
            /*
                r4 = this;
                androidx.recyclerview.widget.RecyclerView$z r5 = androidx.recyclerview.widget.RecyclerView.K(r5)
                r0 = 12
                boolean r0 = r5.g(r0)
                r1 = 0
                if (r0 != 0) goto L_0x0055
                boolean r0 = r5.o()
                if (r0 == 0) goto L_0x0055
                androidx.recyclerview.widget.RecyclerView r0 = androidx.recyclerview.widget.RecyclerView.this
                androidx.recyclerview.widget.RecyclerView$i r0 = r0.K
                r2 = 1
                if (r0 == 0) goto L_0x003f
                java.util.List r3 = r5.f()
                a.r.c.k r0 = (a.r.c.k) r0
                boolean r3 = r3.isEmpty()
                if (r3 == 0) goto L_0x0039
                boolean r0 = r0.f1360g
                if (r0 == 0) goto L_0x0033
                boolean r0 = r5.j()
                if (r0 == 0) goto L_0x0031
                goto L_0x0033
            L_0x0031:
                r0 = 0
                goto L_0x0034
            L_0x0033:
                r0 = 1
            L_0x0034:
                if (r0 == 0) goto L_0x0037
                goto L_0x0039
            L_0x0037:
                r0 = 0
                goto L_0x003a
            L_0x0039:
                r0 = 1
            L_0x003a:
                if (r0 == 0) goto L_0x003d
                goto L_0x003f
            L_0x003d:
                r0 = 0
                goto L_0x0040
            L_0x003f:
                r0 = 1
            L_0x0040:
                if (r0 == 0) goto L_0x0043
                goto L_0x0055
            L_0x0043:
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$z> r0 = r4.f1869b
                if (r0 != 0) goto L_0x004e
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r4.f1869b = r0
            L_0x004e:
                r5.n = r4
                r5.o = r2
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$z> r0 = r4.f1869b
                goto L_0x0082
            L_0x0055:
                boolean r0 = r5.j()
                if (r0 == 0) goto L_0x007c
                boolean r0 = r5.l()
                if (r0 != 0) goto L_0x007c
                androidx.recyclerview.widget.RecyclerView r0 = androidx.recyclerview.widget.RecyclerView.this
                androidx.recyclerview.widget.RecyclerView$d r0 = r0.l
                boolean r0 = r0.f1835b
                if (r0 == 0) goto L_0x006a
                goto L_0x007c
            L_0x006a:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool."
                java.lang.StringBuilder r0 = b.a.a.a.a.i(r0)
                androidx.recyclerview.widget.RecyclerView r1 = androidx.recyclerview.widget.RecyclerView.this
                java.lang.String r0 = b.a.a.a.a.a(r1, r0)
                r5.<init>(r0)
                throw r5
            L_0x007c:
                r5.n = r4
                r5.o = r1
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$z> r0 = r4.f1868a
            L_0x0082:
                r0.add(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.r.j(android.view.View):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:162:0x02ff, code lost:
            r7 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:233:0x0457, code lost:
            if (r7.j() == false) goto L_0x048d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:242:0x048b, code lost:
            if ((r10 == 0 || r10 + r8 < r20) == false) goto L_0x048d;
         */
        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:126:0x024b  */
        /* JADX WARN: Removed duplicated region for block: B:219:0x041f  */
        /* JADX WARN: Removed duplicated region for block: B:227:0x0449  */
        /* JADX WARN: Removed duplicated region for block: B:236:0x0474  */
        /* JADX WARN: Removed duplicated region for block: B:246:0x049d  */
        /* JADX WARN: Removed duplicated region for block: B:249:0x04b8  */
        /* JADX WARN: Removed duplicated region for block: B:252:0x04cb  */
        /* JADX WARN: Removed duplicated region for block: B:260:0x04fb  */
        /* JADX WARN: Removed duplicated region for block: B:274:0x0531  */
        /* JADX WARN: Removed duplicated region for block: B:278:0x053c  */
        /* JADX WARN: Removed duplicated region for block: B:279:0x0543  */
        /* JADX WARN: Removed duplicated region for block: B:286:0x055f A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x01bc  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.recyclerview.widget.RecyclerView.z k(int r18, boolean r19, long r20) {
            /*
                Method dump skipped, instructions count: 1432
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.r.k(int, boolean, long):androidx.recyclerview.widget.RecyclerView$z");
        }

        public void l(z zVar) {
            (zVar.o ? this.f1869b : this.f1868a).remove(zVar);
            zVar.n = null;
            zVar.o = false;
            zVar.d();
        }

        public void m() {
            l lVar = RecyclerView.this.m;
            this.f1873f = this.f1872e + (lVar != null ? lVar.l : 0);
            for (int size = this.f1870c.size() - 1; size >= 0 && this.f1870c.size() > this.f1873f; size--) {
                g(size);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface s {
        void a(z zVar);
    }

    /* loaded from: classes.dex */
    public class t extends f {
        public t() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public void a() {
            RecyclerView.this.i(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f0.f1896f = true;
            recyclerView.b0(true);
            if (!RecyclerView.this.f1829e.g()) {
                RecyclerView.this.requestLayout();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class u extends a.j.a.a {
        public static final Parcelable.Creator<u> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        public Parcelable f1876d;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<u> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new u(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new u[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public u createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new u(parcel, classLoader);
            }
        }

        public u(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1876d = parcel.readParcelable(classLoader == null ? l.class.getClassLoader() : classLoader);
        }

        public u(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // a.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f980b, i);
            parcel.writeParcelable(this.f1876d, 0);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class v {

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView f1878b;

        /* renamed from: c  reason: collision with root package name */
        public l f1879c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1880d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f1881e;

        /* renamed from: f  reason: collision with root package name */
        public View f1882f;
        public boolean h;

        /* renamed from: a  reason: collision with root package name */
        public int f1877a = -1;

        /* renamed from: g  reason: collision with root package name */
        public final a f1883g = new a(0, 0);

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public int f1884a;

            /* renamed from: b  reason: collision with root package name */
            public int f1885b;

            /* renamed from: d  reason: collision with root package name */
            public int f1887d = -1;

            /* renamed from: f  reason: collision with root package name */
            public boolean f1889f = false;

            /* renamed from: g  reason: collision with root package name */
            public int f1890g = 0;

            /* renamed from: c  reason: collision with root package name */
            public int f1886c = Integer.MIN_VALUE;

            /* renamed from: e  reason: collision with root package name */
            public Interpolator f1888e = null;

            public a(int i, int i2) {
                this.f1884a = i;
                this.f1885b = i2;
            }

            public void a(RecyclerView recyclerView) {
                int i = this.f1887d;
                if (i >= 0) {
                    this.f1887d = -1;
                    recyclerView.P(i);
                    this.f1889f = false;
                } else if (this.f1889f) {
                    Interpolator interpolator = this.f1888e;
                    if (interpolator == null || this.f1886c >= 1) {
                        int i2 = this.f1886c;
                        if (i2 >= 1) {
                            recyclerView.c0.b(this.f1884a, this.f1885b, i2, interpolator);
                            int i3 = this.f1890g + 1;
                            this.f1890g = i3;
                            if (i3 > 10) {
                                Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                            }
                            this.f1889f = false;
                            return;
                        }
                        throw new IllegalStateException("Scroll duration must be a positive number");
                    }
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                } else {
                    this.f1890g = 0;
                }
            }

            public void b(int i, int i2, int i3, Interpolator interpolator) {
                this.f1884a = i;
                this.f1885b = i2;
                this.f1886c = i3;
                this.f1888e = interpolator;
                this.f1889f = true;
            }
        }

        /* loaded from: classes.dex */
        public interface b {
            PointF a(int i);
        }

        public PointF a(int i) {
            l lVar = this.f1879c;
            if (lVar instanceof b) {
                return ((b) lVar).a(i);
            }
            StringBuilder i2 = b.a.a.a.a.i("You should override computeScrollVectorForPosition when the LayoutManager does not implement ");
            i2.append(b.class.getCanonicalName());
            Log.w("RecyclerView", i2.toString());
            return null;
        }

        public void b(int i, int i2) {
            PointF a2;
            RecyclerView recyclerView = this.f1878b;
            int i3 = -1;
            if (this.f1877a == -1 || recyclerView == null) {
                d();
            }
            if (this.f1880d && this.f1882f == null && this.f1879c != null && (a2 = a(this.f1877a)) != null) {
                float f2 = a2.x;
                if (!(f2 == 0.0f && a2.y == 0.0f)) {
                    recyclerView.h0((int) Math.signum(f2), (int) Math.signum(a2.y), null);
                }
            }
            boolean z = false;
            this.f1880d = false;
            View view = this.f1882f;
            if (view != null) {
                this.f1878b.getClass();
                z K = RecyclerView.K(view);
                if (K != null) {
                    i3 = K.e();
                }
                if (i3 == this.f1877a) {
                    c(this.f1882f, recyclerView.f0, this.f1883g);
                    this.f1883g.a(recyclerView);
                    d();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f1882f = null;
                }
            }
            if (this.f1881e) {
                w wVar = recyclerView.f0;
                a aVar = this.f1883g;
                a.r.c.o oVar = (a.r.c.o) this;
                if (oVar.f1878b.m.y() == 0) {
                    oVar.d();
                } else {
                    int i4 = oVar.o;
                    int i5 = i4 - i;
                    if (i4 * i5 <= 0) {
                        i5 = 0;
                    }
                    oVar.o = i5;
                    int i6 = oVar.p;
                    int i7 = i6 - i2;
                    if (i6 * i7 <= 0) {
                        i7 = 0;
                    }
                    oVar.p = i7;
                    if (i5 == 0 && i7 == 0) {
                        PointF a3 = oVar.a(oVar.f1877a);
                        if (a3 != null) {
                            float f3 = a3.x;
                            if (!(f3 == 0.0f && a3.y == 0.0f)) {
                                float f4 = a3.y;
                                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                                float f5 = a3.x / sqrt;
                                a3.x = f5;
                                float f6 = a3.y / sqrt;
                                a3.y = f6;
                                oVar.k = a3;
                                oVar.o = (int) (f5 * 10000.0f);
                                oVar.p = (int) (f6 * 10000.0f);
                                aVar.b((int) (oVar.o * 1.2f), (int) (oVar.p * 1.2f), (int) (oVar.g(10000) * 1.2f), oVar.i);
                            }
                        }
                        aVar.f1887d = oVar.f1877a;
                        oVar.d();
                    }
                }
                a aVar2 = this.f1883g;
                if (aVar2.f1887d >= 0) {
                    z = true;
                }
                aVar2.a(recyclerView);
                if (z && this.f1881e) {
                    this.f1880d = true;
                    recyclerView.c0.a();
                }
            }
        }

        public abstract void c(View view, w wVar, a aVar);

        public final void d() {
            if (this.f1881e) {
                this.f1881e = false;
                a.r.c.o oVar = (a.r.c.o) this;
                oVar.p = 0;
                oVar.o = 0;
                oVar.k = null;
                this.f1878b.f0.f1891a = -1;
                this.f1882f = null;
                this.f1877a = -1;
                this.f1880d = false;
                l lVar = this.f1879c;
                if (lVar.f1851g == this) {
                    lVar.f1851g = null;
                }
                this.f1879c = null;
                this.f1878b = null;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class w {

        /* renamed from: a  reason: collision with root package name */
        public int f1891a = -1;

        /* renamed from: b  reason: collision with root package name */
        public int f1892b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f1893c = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f1894d = 1;

        /* renamed from: e  reason: collision with root package name */
        public int f1895e = 0;

        /* renamed from: f  reason: collision with root package name */
        public boolean f1896f = false;

        /* renamed from: g  reason: collision with root package name */
        public boolean f1897g = false;
        public boolean h = false;
        public boolean i = false;
        public boolean j = false;
        public boolean k = false;
        public int l;
        public long m;
        public int n;

        public void a(int i) {
            if ((this.f1894d & i) == 0) {
                StringBuilder i2 = b.a.a.a.a.i("Layout state should be one of ");
                i2.append(Integer.toBinaryString(i));
                i2.append(" but it is ");
                i2.append(Integer.toBinaryString(this.f1894d));
                throw new IllegalStateException(i2.toString());
            }
        }

        public int b() {
            return this.f1897g ? this.f1892b - this.f1893c : this.f1895e;
        }

        public String toString() {
            StringBuilder i = b.a.a.a.a.i("State{mTargetPosition=");
            i.append(this.f1891a);
            i.append(", mData=");
            i.append((Object) null);
            i.append(", mItemCount=");
            i.append(this.f1895e);
            i.append(", mIsMeasuring=");
            i.append(this.i);
            i.append(", mPreviousLayoutItemCount=");
            i.append(this.f1892b);
            i.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            i.append(this.f1893c);
            i.append(", mStructureChanged=");
            i.append(this.f1896f);
            i.append(", mInPreLayout=");
            i.append(this.f1897g);
            i.append(", mRunSimpleAnimations=");
            i.append(this.j);
            i.append(", mRunPredictiveAnimations=");
            i.append(this.k);
            i.append('}');
            return i.toString();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class x {
    }

    /* loaded from: classes.dex */
    public class y implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public int f1898b;

        /* renamed from: c  reason: collision with root package name */
        public int f1899c;

        /* renamed from: d  reason: collision with root package name */
        public OverScroller f1900d;

        /* renamed from: e  reason: collision with root package name */
        public Interpolator f1901e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f1902f = false;

        /* renamed from: g  reason: collision with root package name */
        public boolean f1903g = false;

        public y() {
            Interpolator interpolator = RecyclerView.B0;
            this.f1901e = interpolator;
            this.f1900d = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public void a() {
            if (this.f1902f) {
                this.f1903g = true;
                return;
            }
            RecyclerView.this.removeCallbacks(this);
            RecyclerView recyclerView = RecyclerView.this;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            recyclerView.postOnAnimation(this);
        }

        public void b(int i, int i2, int i3, Interpolator interpolator) {
            int i4;
            if (i3 == Integer.MIN_VALUE) {
                int abs = Math.abs(i);
                int abs2 = Math.abs(i2);
                boolean z = abs > abs2;
                int sqrt = (int) Math.sqrt(0);
                int sqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
                RecyclerView recyclerView = RecyclerView.this;
                int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
                int i5 = width / 2;
                float f2 = width;
                float f3 = i5;
                float sin = (((float) Math.sin((Math.min(1.0f, (sqrt2 * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f3) + f3;
                if (sqrt > 0) {
                    i4 = Math.round(Math.abs(sin / sqrt) * 1000.0f) * 4;
                } else {
                    if (!z) {
                        abs = abs2;
                    }
                    i4 = (int) (((abs / f2) + 1.0f) * 300.0f);
                }
                i3 = Math.min(i4, 2000);
            }
            if (interpolator == null) {
                interpolator = RecyclerView.B0;
            }
            if (this.f1901e != interpolator) {
                this.f1901e = interpolator;
                this.f1900d = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f1899c = 0;
            this.f1898b = 0;
            RecyclerView.this.setScrollState(2);
            this.f1900d.startScroll(0, 0, i, i2, i3);
            if (Build.VERSION.SDK_INT < 23) {
                this.f1900d.computeScrollOffset();
            }
            a();
        }

        public void c() {
            RecyclerView.this.removeCallbacks(this);
            this.f1900d.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.m == null) {
                c();
                return;
            }
            this.f1903g = false;
            this.f1902f = true;
            recyclerView.n();
            OverScroller overScroller = this.f1900d;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.f1898b;
                int i4 = currY - this.f1899c;
                this.f1898b = currX;
                this.f1899c = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.s0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.t(i3, i4, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.s0;
                    i3 -= iArr2[0];
                    i4 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m(i3, i4);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.l != null) {
                    int[] iArr3 = recyclerView3.s0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.h0(i3, i4, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.s0;
                    i = iArr4[0];
                    i2 = iArr4[1];
                    i3 -= i;
                    i4 -= i2;
                    v vVar = recyclerView4.m.f1851g;
                    if (vVar != null && !vVar.f1880d && vVar.f1881e) {
                        int b2 = recyclerView4.f0.b();
                        if (b2 == 0) {
                            vVar.d();
                        } else {
                            if (vVar.f1877a >= b2) {
                                vVar.f1877a = b2 - 1;
                            }
                            vVar.b(i, i2);
                        }
                    }
                } else {
                    i2 = 0;
                    i = 0;
                }
                if (!RecyclerView.this.o.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.s0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.u(i, i2, i3, i4, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.s0;
                int i5 = i3 - iArr6[0];
                int i6 = i4 - iArr6[1];
                if (!(i == 0 && i2 == 0)) {
                    recyclerView6.v(i, i2);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i5 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i6 != 0));
                RecyclerView recyclerView7 = RecyclerView.this;
                v vVar2 = recyclerView7.m.f1851g;
                if ((vVar2 != null && vVar2.f1880d) || !z) {
                    a();
                    RecyclerView recyclerView8 = RecyclerView.this;
                    a.r.c.m mVar = recyclerView8.d0;
                    if (mVar != null) {
                        mVar.a(recyclerView8, i, i2);
                    }
                } else {
                    if (recyclerView7.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i7 = i5 < 0 ? -currVelocity : i5 > 0 ? currVelocity : 0;
                        if (i6 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i6 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView recyclerView9 = RecyclerView.this;
                        recyclerView9.getClass();
                        if (i7 < 0) {
                            recyclerView9.x();
                            if (recyclerView9.G.isFinished()) {
                                recyclerView9.G.onAbsorb(-i7);
                            }
                        } else if (i7 > 0) {
                            recyclerView9.y();
                            if (recyclerView9.I.isFinished()) {
                                recyclerView9.I.onAbsorb(i7);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView9.z();
                            if (recyclerView9.H.isFinished()) {
                                recyclerView9.H.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView9.w();
                            if (recyclerView9.J.isFinished()) {
                                recyclerView9.J.onAbsorb(currVelocity);
                            }
                        }
                        if (!(i7 == 0 && currVelocity == 0)) {
                            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
                            recyclerView9.postInvalidateOnAnimation();
                        }
                    }
                    if (RecyclerView.z0) {
                        m.b bVar = RecyclerView.this.e0;
                        int[] iArr7 = bVar.f1334c;
                        if (iArr7 != null) {
                            Arrays.fill(iArr7, -1);
                        }
                        bVar.f1335d = 0;
                    }
                }
            }
            v vVar3 = RecyclerView.this.m.f1851g;
            if (vVar3 != null && vVar3.f1880d) {
                vVar3.b(0, 0);
            }
            this.f1902f = false;
            if (this.f1903g) {
                RecyclerView.this.removeCallbacks(this);
                RecyclerView recyclerView10 = RecyclerView.this;
                WeakHashMap<View, String> weakHashMap2 = a.h.j.m.f910a;
                recyclerView10.postOnAnimation(this);
                return;
            }
            RecyclerView.this.setScrollState(0);
            RecyclerView.this.o0(1);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class z {
        public static final List<Object> s = Collections.emptyList();

        /* renamed from: a  reason: collision with root package name */
        public final View f1904a;

        /* renamed from: b  reason: collision with root package name */
        public WeakReference<RecyclerView> f1905b;
        public int j;
        public RecyclerView r;

        /* renamed from: c  reason: collision with root package name */
        public int f1906c = -1;

        /* renamed from: d  reason: collision with root package name */
        public int f1907d = -1;

        /* renamed from: e  reason: collision with root package name */
        public long f1908e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f1909f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f1910g = -1;
        public z h = null;
        public z i = null;
        public List<Object> k = null;
        public List<Object> l = null;
        public int m = 0;
        public r n = null;
        public boolean o = false;
        public int p = 0;
        public int q = -1;

        public z(View view) {
            if (view != null) {
                this.f1904a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        public void a(Object obj) {
            if (obj == null) {
                b(1024);
            } else if ((1024 & this.j) == 0) {
                if (this.k == null) {
                    ArrayList arrayList = new ArrayList();
                    this.k = arrayList;
                    this.l = Collections.unmodifiableList(arrayList);
                }
                this.k.add(obj);
            }
        }

        public void b(int i) {
            this.j = i | this.j;
        }

        public void c() {
            this.f1907d = -1;
            this.f1910g = -1;
        }

        public void d() {
            this.j &= -33;
        }

        public final int e() {
            int i = this.f1910g;
            return i == -1 ? this.f1906c : i;
        }

        public List<Object> f() {
            if ((this.j & 1024) != 0) {
                return s;
            }
            List<Object> list = this.k;
            return (list == null || list.size() == 0) ? s : this.l;
        }

        public boolean g(int i) {
            return (i & this.j) != 0;
        }

        public boolean h() {
            return (this.f1904a.getParent() == null || this.f1904a.getParent() == this.r) ? false : true;
        }

        public boolean i() {
            return (this.j & 1) != 0;
        }

        public boolean j() {
            return (this.j & 4) != 0;
        }

        public final boolean k() {
            if ((this.j & 16) == 0) {
                View view = this.f1904a;
                WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
                if (!view.hasTransientState()) {
                    return true;
                }
            }
            return false;
        }

        public boolean l() {
            return (this.j & 8) != 0;
        }

        public boolean m() {
            return this.n != null;
        }

        public boolean n() {
            return (this.j & 256) != 0;
        }

        public boolean o() {
            return (this.j & 2) != 0;
        }

        public void p(int i, boolean z) {
            if (this.f1907d == -1) {
                this.f1907d = this.f1906c;
            }
            if (this.f1910g == -1) {
                this.f1910g = this.f1906c;
            }
            if (z) {
                this.f1910g += i;
            }
            this.f1906c += i;
            if (this.f1904a.getLayoutParams() != null) {
                ((m) this.f1904a.getLayoutParams()).f1860c = true;
            }
        }

        public void q() {
            this.j = 0;
            this.f1906c = -1;
            this.f1907d = -1;
            this.f1908e = -1L;
            this.f1910g = -1;
            this.m = 0;
            this.h = null;
            this.i = null;
            List<Object> list = this.k;
            if (list != null) {
                list.clear();
            }
            this.j &= -1025;
            this.p = 0;
            this.q = -1;
            RecyclerView.k(this);
        }

        public void r(int i, int i2) {
            this.j = (i & i2) | (this.j & (i2 ^ (-1)));
        }

        public final void s(boolean z) {
            int i;
            int i2 = this.m;
            int i3 = z ? i2 - 1 : i2 + 1;
            this.m = i3;
            if (i3 < 0) {
                this.m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i3 == 1) {
                i = this.j | 16;
            } else if (z && i3 == 0) {
                i = this.j & (-17);
            } else {
                return;
            }
            this.j = i;
        }

        public boolean t() {
            return (this.j & 128) != 0;
        }

        public String toString() {
            String simpleName = getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName();
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.f1906c + " id=" + this.f1908e + ", oldPos=" + this.f1907d + ", pLpos:" + this.f1910g);
            if (m()) {
                sb.append(" scrap ");
                sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (j()) {
                sb.append(" invalid");
            }
            if (!i()) {
                sb.append(" unbound");
            }
            boolean z = false;
            if ((this.j & 2) != 0) {
                sb.append(" update");
            }
            if (l()) {
                sb.append(" removed");
            }
            if (t()) {
                sb.append(" ignored");
            }
            if (n()) {
                sb.append(" tmpDetached");
            }
            if (!k()) {
                StringBuilder i = b.a.a.a.a.i(" not recyclable(");
                i.append(this.m);
                i.append(")");
                sb.append(i.toString());
            }
            if ((this.j & 512) != 0 || j()) {
                z = true;
            }
            if (z) {
                sb.append(" undefined adapter position");
            }
            if (this.f1904a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public boolean u() {
            return (this.j & 32) != 0;
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        x0 = i2 == 18 || i2 == 19 || i2 == 20;
        y0 = i2 >= 23;
        z0 = i2 >= 21;
        Class<?> cls = Integer.TYPE;
        A0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        B0 = new b();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.recyclerViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(1:53)(11:54|(1:57)|56|101|59|(1:61)(1:62)|63|97|64|65|69)|101|59|(0)(0)|63|97|64|65|69) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x027c, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x027f, code lost:
        r0 = r5.getConstructor(new java.lang.Class[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0293, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0294, code lost:
        r0.initCause(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02b4, code lost:
        throw new java.lang.IllegalStateException(r22.getPositionDescription() + ": Error creating LayoutManager " + r0, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0248 A[Catch: ClassCastException -> 0x02b5, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, ClassNotFoundException -> 0x032d, TryCatch #4 {ClassCastException -> 0x02b5, ClassNotFoundException -> 0x032d, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, blocks: (B:59:0x0242, B:61:0x0248, B:62:0x0251, B:63:0x0255, B:64:0x0260, B:68:0x027f, B:69:0x0285, B:71:0x0294, B:72:0x02b4), top: B:101:0x0242 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0251 A[Catch: ClassCastException -> 0x02b5, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, ClassNotFoundException -> 0x032d, TryCatch #4 {ClassCastException -> 0x02b5, ClassNotFoundException -> 0x032d, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, blocks: (B:59:0x0242, B:61:0x0248, B:62:0x0251, B:63:0x0255, B:64:0x0260, B:68:0x027f, B:69:0x0285, B:71:0x0294, B:72:0x02b4), top: B:101:0x0242 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RecyclerView(android.content.Context r21, android.util.AttributeSet r22, int r23) {
        /*
            Method dump skipped, instructions count: 887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public static RecyclerView F(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView F = F(viewGroup.getChildAt(i2));
            if (F != null) {
                return F;
            }
        }
        return null;
    }

    public static z K(View view) {
        if (view == null) {
            return null;
        }
        return ((m) view.getLayoutParams()).f1858a;
    }

    private a.h.j.e getScrollingChildHelper() {
        if (this.p0 == null) {
            this.p0 = new a.h.j.e(this);
        }
        return this.p0;
    }

    public static void k(z zVar) {
        WeakReference<RecyclerView> weakReference = zVar.f1905b;
        if (weakReference != null) {
            ViewParent viewParent = weakReference.get();
            while (true) {
                for (View view = (View) viewParent; view != null; view = null) {
                    if (view != zVar.f1904a) {
                        viewParent = view.getParent();
                        if (viewParent instanceof View) {
                            break;
                        }
                    } else {
                        return;
                    }
                }
                zVar.f1905b = null;
                return;
            }
        }
    }

    public String A() {
        StringBuilder i2 = b.a.a.a.a.i(" ");
        i2.append(super.toString());
        i2.append(", adapter:");
        i2.append(this.l);
        i2.append(", layout:");
        i2.append(this.m);
        i2.append(", context:");
        i2.append(getContext());
        return i2.toString();
    }

    public final void B(w wVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.c0.f1900d;
            overScroller.getFinalX();
            overScroller.getCurrX();
            wVar.getClass();
            overScroller.getFinalY();
            overScroller.getCurrY();
            return;
        }
        wVar.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View C(android.view.View r3) {
        /*
            r2 = this;
        L_0x0000:
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto L_0x0010
            if (r0 == r2) goto L_0x0010
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L_0x0010
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            goto L_0x0000
        L_0x0010:
            if (r0 != r2) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r3 = 0
        L_0x0014:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.C(android.view.View):android.view.View");
    }

    public final boolean D(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            o oVar = this.p.get(i2);
            if (oVar.a(this, motionEvent) && action != 3) {
                this.q = oVar;
                return true;
            }
        }
        return false;
    }

    public final void E(int[] iArr) {
        int e2 = this.f1830f.e();
        if (e2 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < e2; i4++) {
            z K = K(this.f1830f.d(i4));
            if (!K.t()) {
                int e3 = K.e();
                if (e3 < i2) {
                    i2 = e3;
                }
                if (e3 > i3) {
                    i3 = e3;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public z G(int i2) {
        z zVar = null;
        if (this.B) {
            return null;
        }
        int h2 = this.f1830f.h();
        for (int i3 = 0; i3 < h2; i3++) {
            z K = K(this.f1830f.g(i3));
            if (K != null && !K.l() && H(K) == i2) {
                if (!this.f1830f.k(K.f1904a)) {
                    return K;
                }
                zVar = K;
            }
        }
        return zVar;
    }

    public int H(z zVar) {
        if (zVar.g(524) || !zVar.i()) {
            return -1;
        }
        a.r.c.a aVar = this.f1829e;
        int i2 = zVar.f1906c;
        int size = aVar.f1249b.size();
        for (int i3 = 0; i3 < size; i3++) {
            a.b bVar = aVar.f1249b.get(i3);
            int i4 = bVar.f1253a;
            if (i4 != 1) {
                if (i4 == 2) {
                    int i5 = bVar.f1254b;
                    if (i5 <= i2) {
                        int i6 = bVar.f1256d;
                        if (i5 + i6 > i2) {
                            return -1;
                        }
                        i2 -= i6;
                    } else {
                        continue;
                    }
                } else if (i4 == 8) {
                    int i7 = bVar.f1254b;
                    if (i7 == i2) {
                        i2 = bVar.f1256d;
                    } else {
                        if (i7 < i2) {
                            i2--;
                        }
                        if (bVar.f1256d <= i2) {
                            i2++;
                        }
                    }
                }
            } else if (bVar.f1254b <= i2) {
                i2 += bVar.f1256d;
            }
        }
        return i2;
    }

    public long I(z zVar) {
        if (this.l.f1835b) {
            return zVar.f1908e;
        }
        return zVar.f1906c;
    }

    public z J(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return K(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public Rect L(View view) {
        m mVar = (m) view.getLayoutParams();
        if (!mVar.f1860c) {
            return mVar.f1859b;
        }
        if (this.f0.f1897g && (mVar.b() || mVar.f1858a.j())) {
            return mVar.f1859b;
        }
        Rect rect = mVar.f1859b;
        rect.set(0, 0, 0, 0);
        int size = this.o.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.i.set(0, 0, 0, 0);
            Rect rect2 = this.i;
            this.o.get(i2).getClass();
            ((m) view.getLayoutParams()).a();
            rect2.set(0, 0, 0, 0);
            int i3 = rect.left;
            Rect rect3 = this.i;
            rect.left = i3 + rect3.left;
            rect.top += rect3.top;
            rect.right += rect3.right;
            rect.bottom += rect3.bottom;
        }
        mVar.f1860c = false;
        return rect;
    }

    public boolean M() {
        return !this.u || this.B || this.f1829e.g();
    }

    public void N() {
        this.J = null;
        this.H = null;
        this.I = null;
        this.G = null;
    }

    public boolean O() {
        return this.D > 0;
    }

    public void P(int i2) {
        if (this.m != null) {
            setScrollState(2);
            this.m.L0(i2);
            awakenScrollBars();
        }
    }

    public void Q() {
        int h2 = this.f1830f.h();
        for (int i2 = 0; i2 < h2; i2++) {
            ((m) this.f1830f.g(i2).getLayoutParams()).f1860c = true;
        }
        r rVar = this.f1827c;
        int size = rVar.f1870c.size();
        for (int i3 = 0; i3 < size; i3++) {
            m mVar = (m) rVar.f1870c.get(i3).f1904a.getLayoutParams();
            if (mVar != null) {
                mVar.f1860c = true;
            }
        }
    }

    public void R(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int h2 = this.f1830f.h();
        for (int i5 = 0; i5 < h2; i5++) {
            z K = K(this.f1830f.g(i5));
            if (K != null && !K.t()) {
                int i6 = K.f1906c;
                if (i6 >= i4) {
                    K.p(-i3, z2);
                } else if (i6 >= i2) {
                    K.b(8);
                    K.p(-i3, z2);
                    K.f1906c = i2 - 1;
                }
                this.f0.f1896f = true;
            }
        }
        r rVar = this.f1827c;
        int size = rVar.f1870c.size();
        while (true) {
            size--;
            if (size >= 0) {
                z zVar = rVar.f1870c.get(size);
                if (zVar != null) {
                    int i7 = zVar.f1906c;
                    if (i7 >= i4) {
                        zVar.p(-i3, z2);
                    } else if (i7 >= i2) {
                        zVar.b(8);
                        rVar.g(size);
                    }
                }
            } else {
                requestLayout();
                return;
            }
        }
    }

    public void S() {
    }

    public void T() {
    }

    public void U() {
        this.D++;
    }

    public void V(boolean z2) {
        int i2;
        boolean z3 = true;
        int i3 = this.D - 1;
        this.D = i3;
        if (i3 < 1) {
            this.D = 0;
            if (z2) {
                int i4 = this.z;
                this.z = 0;
                if (i4 != 0) {
                    AccessibilityManager accessibilityManager = this.A;
                    if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                        z3 = false;
                    }
                    if (z3) {
                        AccessibilityEvent obtain = AccessibilityEvent.obtain();
                        obtain.setEventType(2048);
                        if (Build.VERSION.SDK_INT >= 19) {
                            obtain.setContentChangeTypes(i4);
                        }
                        sendAccessibilityEventUnchecked(obtain);
                    }
                }
                for (int size = this.t0.size() - 1; size >= 0; size--) {
                    z zVar = this.t0.get(size);
                    if (zVar.f1904a.getParent() == this && !zVar.t() && (i2 = zVar.q) != -1) {
                        a.h.j.m.z(zVar.f1904a, i2);
                        zVar.q = -1;
                    }
                }
                this.t0.clear();
            }
        }
    }

    public final void W(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.M) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.M = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.Q = x2;
            this.O = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.R = y2;
            this.P = y2;
        }
    }

    public void X() {
    }

    public void Y() {
    }

    public void Z() {
        if (!this.l0 && this.r) {
            Runnable runnable = this.u0;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            postOnAnimation(runnable);
            this.l0 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x007d, code lost:
        if ((r6.K != null && r6.m.X0()) != false) goto L_0x0081;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a0() {
        /*
            r6 = this;
            boolean r0 = r6.B
            if (r0 == 0) goto L_0x0019
            a.r.c.a r0 = r6.f1829e
            java.util.ArrayList<a.r.c.a$b> r1 = r0.f1249b
            r0.l(r1)
            java.util.ArrayList<a.r.c.a$b> r1 = r0.f1250c
            r0.l(r1)
            boolean r0 = r6.C
            if (r0 == 0) goto L_0x0019
            androidx.recyclerview.widget.RecyclerView$l r0 = r6.m
            r0.o0(r6)
        L_0x0019:
            androidx.recyclerview.widget.RecyclerView$i r0 = r6.K
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0029
            androidx.recyclerview.widget.RecyclerView$l r0 = r6.m
            boolean r0 = r0.X0()
            if (r0 == 0) goto L_0x0029
            r0 = 1
            goto L_0x002a
        L_0x0029:
            r0 = 0
        L_0x002a:
            if (r0 == 0) goto L_0x0032
            a.r.c.a r0 = r6.f1829e
            r0.j()
            goto L_0x0037
        L_0x0032:
            a.r.c.a r0 = r6.f1829e
            r0.c()
        L_0x0037:
            boolean r0 = r6.i0
            if (r0 != 0) goto L_0x0042
            boolean r0 = r6.j0
            if (r0 == 0) goto L_0x0040
            goto L_0x0042
        L_0x0040:
            r0 = 0
            goto L_0x0043
        L_0x0042:
            r0 = 1
        L_0x0043:
            androidx.recyclerview.widget.RecyclerView$w r3 = r6.f0
            boolean r4 = r6.u
            if (r4 == 0) goto L_0x0063
            androidx.recyclerview.widget.RecyclerView$i r4 = r6.K
            if (r4 == 0) goto L_0x0063
            boolean r4 = r6.B
            if (r4 != 0) goto L_0x0059
            if (r0 != 0) goto L_0x0059
            androidx.recyclerview.widget.RecyclerView$l r5 = r6.m
            boolean r5 = r5.h
            if (r5 == 0) goto L_0x0063
        L_0x0059:
            if (r4 == 0) goto L_0x0061
            androidx.recyclerview.widget.RecyclerView$d r4 = r6.l
            boolean r4 = r4.f1835b
            if (r4 == 0) goto L_0x0063
        L_0x0061:
            r4 = 1
            goto L_0x0064
        L_0x0063:
            r4 = 0
        L_0x0064:
            r3.j = r4
            if (r4 == 0) goto L_0x0080
            if (r0 == 0) goto L_0x0080
            boolean r0 = r6.B
            if (r0 != 0) goto L_0x0080
            androidx.recyclerview.widget.RecyclerView$i r0 = r6.K
            if (r0 == 0) goto L_0x007c
            androidx.recyclerview.widget.RecyclerView$l r0 = r6.m
            boolean r0 = r0.X0()
            if (r0 == 0) goto L_0x007c
            r0 = 1
            goto L_0x007d
        L_0x007c:
            r0 = 0
        L_0x007d:
            if (r0 == 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r1 = 0
        L_0x0081:
            r3.k = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.a0():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        l lVar = this.m;
        if (lVar == null || !lVar.d0()) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    public void b0(boolean z2) {
        this.C = z2 | this.C;
        this.B = true;
        int h2 = this.f1830f.h();
        for (int i2 = 0; i2 < h2; i2++) {
            z K = K(this.f1830f.g(i2));
            if (K != null && !K.t()) {
                K.b(6);
            }
        }
        Q();
        r rVar = this.f1827c;
        int size = rVar.f1870c.size();
        for (int i3 = 0; i3 < size; i3++) {
            z zVar = rVar.f1870c.get(i3);
            if (zVar != null) {
                zVar.b(6);
                zVar.a(null);
            }
        }
        d dVar = RecyclerView.this.l;
        if (dVar == null || !dVar.f1835b) {
            rVar.f();
        }
    }

    public void c0(z zVar, i.c cVar) {
        zVar.r(0, 8192);
        if (this.f0.h && zVar.o() && !zVar.l() && !zVar.t()) {
            this.f1831g.f1270b.g(I(zVar), zVar);
        }
        this.f1831g.c(zVar, cVar);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof m) && this.m.g((m) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        l lVar = this.m;
        if (lVar != null && lVar.e()) {
            return this.m.k(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        l lVar = this.m;
        if (lVar != null && lVar.e()) {
            return this.m.l(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        l lVar = this.m;
        if (lVar != null && lVar.e()) {
            return this.m.m(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        l lVar = this.m;
        if (lVar != null && lVar.f()) {
            return this.m.n(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        l lVar = this.m;
        if (lVar != null && lVar.f()) {
            return this.m.o(this.f0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        l lVar = this.m;
        if (lVar != null && lVar.f()) {
            return this.m.p(this.f0);
        }
        return 0;
    }

    public void d0() {
        i iVar = this.K;
        if (iVar != null) {
            iVar.f();
        }
        l lVar = this.m;
        if (lVar != null) {
            lVar.D0(this.f1827c);
            this.m.E0(this.f1827c);
        }
        this.f1827c.b();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().e(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z2;
        float f2;
        float f3;
        super.draw(canvas);
        int size = this.o.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.o.get(i2).e(canvas, this, this.f0);
        }
        EdgeEffect edgeEffect = this.G;
        boolean z4 = true;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.G;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.H;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.H;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.I;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.I;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.J;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.h) {
                f3 = getPaddingRight() + (-getWidth());
                f2 = getPaddingBottom() + (-getHeight());
            } else {
                f3 = -getWidth();
                f2 = -getHeight();
            }
            canvas.translate(f3, f2);
            EdgeEffect edgeEffect8 = this.J;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(save4);
        }
        if (z2 || this.K == null || this.o.size() <= 0 || !this.K.g()) {
            z4 = z2;
        }
        if (z4) {
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public final void e0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.i.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof m) {
            m mVar = (m) layoutParams;
            if (!mVar.f1860c) {
                Rect rect = mVar.f1859b;
                Rect rect2 = this.i;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.i);
            offsetRectIntoDescendantCoords(view, this.i);
        }
        this.m.I0(this, view, this.i, !this.u, view2 == null);
    }

    public final void f(z zVar) {
        View view = zVar.f1904a;
        boolean z2 = view.getParent() == this;
        this.f1827c.l(J(view));
        if (zVar.n()) {
            this.f1830f.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        a.r.c.b bVar = this.f1830f;
        if (!z2) {
            bVar.a(view, -1, true);
            return;
        }
        int indexOfChild = ((a.r.c.u) bVar.f1264a).f1354a.indexOfChild(view);
        if (indexOfChild >= 0) {
            bVar.f1265b.h(indexOfChild);
            bVar.i(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    public final void f0() {
        VelocityTracker velocityTracker = this.N;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z2 = false;
        o0(0);
        EdgeEffect edgeEffect = this.G;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z2 = this.G.isFinished();
        }
        EdgeEffect edgeEffect2 = this.H;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z2 |= this.H.isFinished();
        }
        EdgeEffect edgeEffect3 = this.I;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z2 |= this.I.isFinished();
        }
        EdgeEffect edgeEffect4 = this.J;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z2 |= this.J.isFinished();
        }
        if (z2) {
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0169, code lost:
        if (r3 > 0) goto L_0x019d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0183, code lost:
        if (r6 > 0) goto L_0x019d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0186, code lost:
        if (r3 < 0) goto L_0x019d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0189, code lost:
        if (r6 < 0) goto L_0x019d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0192, code lost:
        if ((r6 * r1) < 0) goto L_0x019f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x019b, code lost:
        if ((r6 * r1) > 0) goto L_0x019f;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0075  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View focusSearch(android.view.View r14, int r15) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public void g(k kVar) {
        l lVar = this.m;
        if (lVar != null) {
            lVar.d("Cannot add item decoration during a scroll  or layout");
        }
        if (this.o.isEmpty()) {
            setWillNotDraw(false);
        }
        this.o.add(kVar);
        Q();
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g0(int r18, int r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.g0(int, int, android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        l lVar = this.m;
        if (lVar != null) {
            return lVar.u();
        }
        throw new IllegalStateException(b.a.a.a.a.a(this, b.a.a.a.a.i("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        l lVar = this.m;
        if (lVar != null) {
            return lVar.v(getContext(), attributeSet);
        }
        throw new IllegalStateException(b.a.a.a.a.a(this, b.a.a.a.a.i("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        l lVar = this.m;
        if (lVar != null) {
            return lVar.w(layoutParams);
        }
        throw new IllegalStateException(b.a.a.a.a.a(this, b.a.a.a.a.i("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public d getAdapter() {
        return this.l;
    }

    @Override // android.view.View
    public int getBaseline() {
        l lVar = this.m;
        if (lVar == null) {
            return super.getBaseline();
        }
        lVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        g gVar = this.n0;
        return gVar == null ? super.getChildDrawingOrder(i2, i3) : gVar.a(i2, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.h;
    }

    public a.r.c.w getCompatAccessibilityDelegate() {
        return this.m0;
    }

    public h getEdgeEffectFactory() {
        return this.F;
    }

    public i getItemAnimator() {
        return this.K;
    }

    public int getItemDecorationCount() {
        return this.o.size();
    }

    public l getLayoutManager() {
        return this.m;
    }

    public int getMaxFlingVelocity() {
        return this.V;
    }

    public int getMinFlingVelocity() {
        return this.U;
    }

    public long getNanoTime() {
        if (z0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public n getOnFlingListener() {
        return this.T;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.b0;
    }

    public q getRecycledViewPool() {
        return this.f1827c.d();
    }

    public int getScrollState() {
        return this.L;
    }

    public void h(p pVar) {
        if (this.h0 == null) {
            this.h0 = new ArrayList();
        }
        this.h0.add(pVar);
    }

    public void h0(int i2, int i3, int[] iArr) {
        z zVar;
        l0();
        U();
        a.h.f.a.a("RV Scroll");
        B(this.f0);
        int K0 = i2 != 0 ? this.m.K0(i2, this.f1827c, this.f0) : 0;
        int M0 = i3 != 0 ? this.m.M0(i3, this.f1827c, this.f0) : 0;
        a.h.f.a.b();
        int e2 = this.f1830f.e();
        for (int i4 = 0; i4 < e2; i4++) {
            View d2 = this.f1830f.d(i4);
            z J = J(d2);
            if (!(J == null || (zVar = J.i) == null)) {
                View view = zVar.f1904a;
                int left = d2.getLeft();
                int top = d2.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        V(true);
        n0(false);
        if (iArr != null) {
            iArr[0] = K0;
            iArr[1] = M0;
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().h(0);
    }

    public void i(String str) {
        if (O()) {
            if (str == null) {
                throw new IllegalStateException(b.a.a.a.a.a(this, b.a.a.a.a.i("Cannot call this method while RecyclerView is computing a layout or scrolling")));
            }
            throw new IllegalStateException(str);
        } else if (this.E > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(b.a.a.a.a.a(this, b.a.a.a.a.i(""))));
        }
    }

    public void i0(int i2) {
        if (!this.x) {
            p0();
            l lVar = this.m;
            if (lVar == null) {
                Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            lVar.L0(i2);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.r;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.x;
    }

    @Override // android.view.View, a.h.j.d
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f903d;
    }

    public final void j() {
        f0();
        setScrollState(0);
    }

    public boolean j0(z zVar, int i2) {
        if (O()) {
            zVar.q = i2;
            this.t0.add(zVar);
            return false;
        }
        a.h.j.m.z(zVar.f1904a, i2);
        return true;
    }

    public void k0(int i2, int i3, Interpolator interpolator, int i4, boolean z2) {
        l lVar = this.m;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.x) {
            int i5 = 0;
            if (!lVar.e()) {
                i2 = 0;
            }
            if (!this.m.f()) {
                i3 = 0;
            }
            if (i2 != 0 || i3 != 0) {
                if (i4 == Integer.MIN_VALUE || i4 > 0) {
                    if (z2) {
                        if (i2 != 0) {
                            i5 = 1;
                        }
                        if (i3 != 0) {
                            i5 |= 2;
                        }
                        m0(i5, 1);
                    }
                    this.c0.b(i2, i3, i4, interpolator);
                    return;
                }
                scrollBy(i2, i3);
            }
        }
    }

    public void l() {
        int h2 = this.f1830f.h();
        for (int i2 = 0; i2 < h2; i2++) {
            z K = K(this.f1830f.g(i2));
            if (!K.t()) {
                K.c();
            }
        }
        r rVar = this.f1827c;
        int size = rVar.f1870c.size();
        for (int i3 = 0; i3 < size; i3++) {
            rVar.f1870c.get(i3).c();
        }
        int size2 = rVar.f1868a.size();
        for (int i4 = 0; i4 < size2; i4++) {
            rVar.f1868a.get(i4).c();
        }
        ArrayList<z> arrayList = rVar.f1869b;
        if (arrayList != null) {
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                rVar.f1869b.get(i5).c();
            }
        }
    }

    public void l0() {
        int i2 = this.v + 1;
        this.v = i2;
        if (i2 == 1 && !this.x) {
            this.w = false;
        }
    }

    public void m(int i2, int i3) {
        boolean z2;
        EdgeEffect edgeEffect = this.G;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            z2 = false;
        } else {
            this.G.onRelease();
            z2 = this.G.isFinished();
        }
        EdgeEffect edgeEffect2 = this.I;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.I.onRelease();
            z2 |= this.I.isFinished();
        }
        EdgeEffect edgeEffect3 = this.H;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.H.onRelease();
            z2 |= this.H.isFinished();
        }
        EdgeEffect edgeEffect4 = this.J;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.J.onRelease();
            z2 |= this.J.isFinished();
        }
        if (z2) {
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            postInvalidateOnAnimation();
        }
    }

    public boolean m0(int i2, int i3) {
        return getScrollingChildHelper().j(i2, i3);
    }

    public void n() {
        if (!this.u || this.B) {
            a.h.f.a.a("RV FullInvalidate");
            q();
            a.h.f.a.b();
        } else if (this.f1829e.g()) {
            this.f1829e.getClass();
            if (this.f1829e.g()) {
                a.h.f.a.a("RV FullInvalidate");
                q();
                a.h.f.a.b();
            }
        }
    }

    public void n0(boolean z2) {
        if (this.v < 1) {
            this.v = 1;
        }
        if (!z2 && !this.x) {
            this.w = false;
        }
        if (this.v == 1) {
            if (z2 && this.w && !this.x && this.m != null && this.l != null) {
                q();
            }
            if (!this.x) {
                this.w = false;
            }
        }
        this.v--;
    }

    public void o(int i2, int i3) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
        setMeasuredDimension(l.h(i2, paddingRight, getMinimumWidth()), l.h(i3, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void o0(int i2) {
        getScrollingChildHelper().k(i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.D = 0;
        this.r = true;
        this.u = this.u && !isLayoutRequested();
        l lVar = this.m;
        if (lVar != null) {
            lVar.i = true;
            lVar.e0();
        }
        this.l0 = false;
        if (z0) {
            ThreadLocal<a.r.c.m> threadLocal = a.r.c.m.f1326f;
            a.r.c.m mVar = threadLocal.get();
            this.d0 = mVar;
            if (mVar == null) {
                this.d0 = new a.r.c.m();
                WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
                Display display = getDisplay();
                float f2 = 60.0f;
                if (!isInEditMode() && display != null) {
                    float refreshRate = display.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f2 = refreshRate;
                    }
                }
                a.r.c.m mVar2 = this.d0;
                mVar2.f1330d = 1.0E9f / f2;
                threadLocal.set(mVar2);
            }
            this.d0.f1328b.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        a.r.c.m mVar;
        super.onDetachedFromWindow();
        i iVar = this.K;
        if (iVar != null) {
            iVar.f();
        }
        p0();
        this.r = false;
        l lVar = this.m;
        if (lVar != null) {
            r rVar = this.f1827c;
            lVar.i = false;
            lVar.g0(this, rVar);
        }
        this.t0.clear();
        removeCallbacks(this.u0);
        this.f1831g.getClass();
        do {
        } while (b0.a.f1271d.a() != null);
        if (z0 && (mVar = this.d0) != null) {
            mVar.f1328b.remove(this);
            this.d0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.o.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.o.get(i2).d(canvas, this, this.f0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$l r0 = r5.m
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            boolean r0 = r5.x
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L_0x0077
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L_0x003c
            androidx.recyclerview.widget.RecyclerView$l r0 = r5.m
            boolean r0 = r0.f()
            if (r0 == 0) goto L_0x002c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L_0x002d
        L_0x002c:
            r0 = 0
        L_0x002d:
            androidx.recyclerview.widget.RecyclerView$l r3 = r5.m
            boolean r3 = r3.e()
            if (r3 == 0) goto L_0x0061
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L_0x0062
        L_0x003c:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L_0x0060
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$l r3 = r5.m
            boolean r3 = r3.f()
            if (r3 == 0) goto L_0x0055
            float r0 = -r0
            goto L_0x0061
        L_0x0055:
            androidx.recyclerview.widget.RecyclerView$l r3 = r5.m
            boolean r3 = r3.e()
            if (r3 == 0) goto L_0x0060
            r3 = r0
            r0 = 0
            goto L_0x0062
        L_0x0060:
            r0 = 0
        L_0x0061:
            r3 = 0
        L_0x0062:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x006a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0077
        L_0x006a:
            float r2 = r5.W
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.a0
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.g0(r2, r0, r6)
        L_0x0077:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (this.x) {
            return false;
        }
        this.q = null;
        if (D(motionEvent)) {
            j();
            return true;
        }
        l lVar = this.m;
        if (lVar == null) {
            return false;
        }
        boolean e2 = lVar.e();
        boolean f2 = this.m.f();
        if (this.N == null) {
            this.N = VelocityTracker.obtain();
        }
        this.N.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.y) {
                this.y = false;
            }
            this.M = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.Q = x2;
            this.O = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.R = y2;
            this.P = y2;
            if (this.L == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                o0(1);
            }
            int[] iArr = this.r0;
            iArr[1] = 0;
            iArr[0] = 0;
            if (f2) {
                boolean z3 = e2 ? 1 : 0;
                char c2 = e2 ? 1 : 0;
                e2 = z3 | true;
            }
            int i2 = e2 ? 1 : 0;
            int i3 = e2 ? 1 : 0;
            m0(i2, 0);
        } else if (actionMasked == 1) {
            this.N.clear();
            o0(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.M);
            if (findPointerIndex < 0) {
                StringBuilder i4 = b.a.a.a.a.i("Error processing scroll; pointer index for id ");
                i4.append(this.M);
                i4.append(" not found. Did any MotionEvents get skipped?");
                Log.e("RecyclerView", i4.toString());
                return false;
            }
            int x3 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.L != 1) {
                int i5 = x3 - this.O;
                int i6 = y3 - this.P;
                if (!e2 || Math.abs(i5) <= this.S) {
                    z2 = false;
                } else {
                    this.Q = x3;
                    z2 = true;
                }
                if (f2 && Math.abs(i6) > this.S) {
                    this.R = y3;
                    z2 = true;
                }
                if (z2) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            j();
        } else if (actionMasked == 5) {
            this.M = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.Q = x4;
            this.O = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.R = y4;
            this.P = y4;
        } else if (actionMasked == 6) {
            W(motionEvent);
        }
        return this.L == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        a.h.f.a.a("RV OnLayout");
        q();
        a.h.f.a.b();
        this.u = true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        l lVar = this.m;
        if (lVar == null) {
            o(i2, i3);
            return;
        }
        boolean z2 = false;
        if (lVar.V()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.m.v0(i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            if (!z2 && this.l != null) {
                if (this.f0.f1894d == 1) {
                    r();
                }
                this.m.O0(i2, i3);
                this.f0.i = true;
                s();
                this.m.Q0(i2, i3);
                if (this.m.T0()) {
                    this.m.O0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    this.f0.i = true;
                    s();
                    this.m.Q0(i2, i3);
                }
            }
        } else if (this.s) {
            this.m.v0(i2, i3);
        } else {
            w wVar = this.f0;
            if (wVar.k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            d dVar = this.l;
            if (dVar != null) {
                wVar.f1895e = dVar.a();
            } else {
                wVar.f1895e = 0;
            }
            l0();
            this.m.v0(i2, i3);
            n0(false);
            this.f0.f1897g = false;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (O()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof u)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        u uVar = (u) parcelable;
        this.f1828d = uVar;
        super.onRestoreInstanceState(uVar.f980b);
        l lVar = this.m;
        if (lVar != null && (parcelable2 = this.f1828d.f1876d) != null) {
            lVar.y0(parcelable2);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        u uVar = new u(super.onSaveInstanceState());
        u uVar2 = this.f1828d;
        if (uVar2 != null) {
            uVar.f1876d = uVar2.f1876d;
        } else {
            l lVar = this.m;
            uVar.f1876d = lVar != null ? lVar.z0() : null;
        }
        return uVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4 || i3 != i5) {
            N();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x02dc, code lost:
        if (r3 == false) goto L_0x02df;
     */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p(View view) {
        z K = K(view);
        T();
        d dVar = this.l;
        if (dVar != null && K != null) {
            dVar.getClass();
        }
    }

    public void p0() {
        v vVar;
        setScrollState(0);
        this.c0.c();
        l lVar = this.m;
        if (lVar != null && (vVar = lVar.f1851g) != null) {
            vVar.d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x02f5, code lost:
        if (r15.f1830f.k(getFocusedChild()) == false) goto L_0x03b9;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q() {
        /*
            Method dump skipped, instructions count: 963
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.q():void");
    }

    public final void r() {
        int i2;
        View view;
        int id;
        View C;
        this.f0.a(1);
        B(this.f0);
        this.f0.i = false;
        l0();
        b0 b0Var = this.f1831g;
        b0Var.f1269a.clear();
        b0Var.f1270b.b();
        U();
        a0();
        View focusedChild = (!this.b0 || !hasFocus() || this.l == null) ? null : getFocusedChild();
        z J = (focusedChild == null || (C = C(focusedChild)) == null) ? null : J(C);
        long j2 = -1;
        if (J == null) {
            w wVar = this.f0;
            wVar.m = -1L;
            wVar.l = -1;
            wVar.n = -1;
        } else {
            w wVar2 = this.f0;
            if (this.l.f1835b) {
                j2 = J.f1908e;
            }
            wVar2.m = j2;
            if (!this.B) {
                if (J.l()) {
                    i2 = J.f1907d;
                } else {
                    RecyclerView recyclerView = J.r;
                    if (recyclerView != null) {
                        i2 = recyclerView.H(J);
                    }
                }
                wVar2.l = i2;
                w wVar3 = this.f0;
                view = J.f1904a;
                loop0: while (true) {
                    id = view.getId();
                    while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                        view = ((ViewGroup) view).getFocusedChild();
                        if (view.getId() != -1) {
                            break;
                        }
                    }
                }
                wVar3.n = id;
            }
            i2 = -1;
            wVar2.l = i2;
            w wVar32 = this.f0;
            view = J.f1904a;
            loop0: while (true) {
                id = view.getId();
                while (!view.isFocused()) {
                    view = ((ViewGroup) view).getFocusedChild();
                    if (view.getId() != -1) {
                        break;
                    }
                }
            }
            wVar32.n = id;
        }
        w wVar4 = this.f0;
        wVar4.h = wVar4.j && this.j0;
        this.j0 = false;
        this.i0 = false;
        wVar4.f1897g = wVar4.k;
        wVar4.f1895e = this.l.a();
        E(this.o0);
        if (this.f0.j) {
            int e2 = this.f1830f.e();
            for (int i3 = 0; i3 < e2; i3++) {
                z K = K(this.f1830f.d(i3));
                if (!K.t() && (!K.j() || this.l.f1835b)) {
                    i iVar = this.K;
                    i.b(K);
                    K.f();
                    this.f1831g.c(K, iVar.h(K));
                    if (this.f0.h && K.o() && !K.l() && !K.t() && !K.j()) {
                        this.f1831g.f1270b.g(I(K), K);
                    }
                }
            }
        }
        if (this.f0.k) {
            int h2 = this.f1830f.h();
            for (int i4 = 0; i4 < h2; i4++) {
                z K2 = K(this.f1830f.g(i4));
                if (!K2.t() && K2.f1907d == -1) {
                    K2.f1907d = K2.f1906c;
                }
            }
            w wVar5 = this.f0;
            boolean z2 = wVar5.f1896f;
            wVar5.f1896f = false;
            this.m.t0(this.f1827c, wVar5);
            this.f0.f1896f = z2;
            for (int i5 = 0; i5 < this.f1830f.e(); i5++) {
                z K3 = K(this.f1830f.d(i5));
                if (!K3.t()) {
                    b0.a orDefault = this.f1831g.f1269a.getOrDefault(K3, null);
                    if (!((orDefault == null || (orDefault.f1272a & 4) == 0) ? false : true)) {
                        i.b(K3);
                        boolean g2 = K3.g(8192);
                        i iVar2 = this.K;
                        K3.f();
                        i.c h3 = iVar2.h(K3);
                        if (g2) {
                            c0(K3, h3);
                        } else {
                            b0 b0Var2 = this.f1831g;
                            b0.a orDefault2 = b0Var2.f1269a.getOrDefault(K3, null);
                            if (orDefault2 == null) {
                                orDefault2 = b0.a.a();
                                b0Var2.f1269a.put(K3, orDefault2);
                            }
                            orDefault2.f1272a |= 2;
                            orDefault2.f1273b = h3;
                        }
                    }
                }
            }
        }
        l();
        V(true);
        n0(false);
        this.f0.f1894d = 2;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z2) {
        z K = K(view);
        if (K != null) {
            if (K.n()) {
                K.j &= -257;
            } else if (!K.t()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(K);
                throw new IllegalArgumentException(b.a.a.a.a.a(this, sb));
            }
        }
        view.clearAnimation();
        p(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.m.x0(this, view, view2) && view2 != null) {
            e0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.m.I0(this, view, rect, z2, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.p.get(i2).c(z2);
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.v != 0 || this.x) {
            this.w = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        l0();
        U();
        this.f0.a(6);
        this.f1829e.c();
        this.f0.f1895e = this.l.a();
        w wVar = this.f0;
        wVar.f1893c = 0;
        wVar.f1897g = false;
        this.m.t0(this.f1827c, wVar);
        w wVar2 = this.f0;
        wVar2.f1896f = false;
        this.f1828d = null;
        wVar2.j = wVar2.j && this.K != null;
        wVar2.f1894d = 4;
        V(true);
        n0(false);
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        l lVar = this.m;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.x) {
            boolean e2 = lVar.e();
            boolean f2 = this.m.f();
            if (e2 || f2) {
                if (!e2) {
                    i2 = 0;
                }
                if (!f2) {
                    i3 = 0;
                }
                g0(i2, i3, null);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i2 = 0;
        if (O()) {
            int contentChangeTypes = (accessibilityEvent == null || Build.VERSION.SDK_INT < 19) ? 0 : accessibilityEvent.getContentChangeTypes();
            if (contentChangeTypes != 0) {
                i2 = contentChangeTypes;
            }
            this.z |= i2;
            i2 = 1;
        }
        if (i2 == 0) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }

    public void setAccessibilityDelegateCompat(a.r.c.w wVar) {
        this.m0 = wVar;
        a.h.j.m.v(this, wVar);
    }

    public void setAdapter(d dVar) {
        setLayoutFrozen(false);
        d dVar2 = this.l;
        if (dVar2 != null) {
            dVar2.f1834a.unregisterObserver(this.f1826b);
            this.l.getClass();
        }
        d0();
        a.r.c.a aVar = this.f1829e;
        aVar.l(aVar.f1249b);
        aVar.l(aVar.f1250c);
        d dVar3 = this.l;
        this.l = dVar;
        if (dVar != null) {
            dVar.f1834a.registerObserver(this.f1826b);
        }
        l lVar = this.m;
        if (lVar != null) {
            lVar.c0();
        }
        r rVar = this.f1827c;
        d dVar4 = this.l;
        rVar.b();
        q d2 = rVar.d();
        d2.getClass();
        if (dVar3 != null) {
            d2.f1863b--;
        }
        if (d2.f1863b == 0) {
            for (int i2 = 0; i2 < d2.f1862a.size(); i2++) {
                d2.f1862a.valueAt(i2).f1864a.clear();
            }
        }
        if (dVar4 != null) {
            d2.f1863b++;
        }
        this.f0.f1896f = true;
        b0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(g gVar) {
        if (gVar != this.n0) {
            this.n0 = gVar;
            setChildrenDrawingOrderEnabled(gVar != null);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.h) {
            N();
        }
        this.h = z2;
        super.setClipToPadding(z2);
        if (this.u) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(h hVar) {
        hVar.getClass();
        this.F = hVar;
        N();
    }

    public void setHasFixedSize(boolean z2) {
        this.s = z2;
    }

    public void setItemAnimator(i iVar) {
        i iVar2 = this.K;
        if (iVar2 != null) {
            iVar2.f();
            this.K.f1836a = null;
        }
        this.K = iVar;
        if (iVar != null) {
            iVar.f1836a = this.k0;
        }
    }

    public void setItemViewCacheSize(int i2) {
        r rVar = this.f1827c;
        rVar.f1872e = i2;
        rVar.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(l lVar) {
        if (lVar != this.m) {
            p0();
            if (this.m != null) {
                i iVar = this.K;
                if (iVar != null) {
                    iVar.f();
                }
                this.m.D0(this.f1827c);
                this.m.E0(this.f1827c);
                this.f1827c.b();
                if (this.r) {
                    l lVar2 = this.m;
                    r rVar = this.f1827c;
                    lVar2.i = false;
                    lVar2.g0(this, rVar);
                }
                this.m.R0(null);
                this.m = null;
            } else {
                this.f1827c.b();
            }
            a.r.c.b bVar = this.f1830f;
            b.a aVar = bVar.f1265b;
            aVar.f1267a = 0L;
            b.a aVar2 = aVar.f1268b;
            if (aVar2 != null) {
                aVar2.g();
            }
            int size = bVar.f1266c.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                a.r.c.u uVar = (a.r.c.u) bVar.f1264a;
                uVar.getClass();
                z K = K(bVar.f1266c.get(size));
                if (K != null) {
                    uVar.f1354a.j0(K, K.p);
                    K.p = 0;
                }
                bVar.f1266c.remove(size);
            }
            a.r.c.u uVar2 = (a.r.c.u) bVar.f1264a;
            int b2 = uVar2.b();
            for (int i2 = 0; i2 < b2; i2++) {
                View a2 = uVar2.a(i2);
                uVar2.f1354a.p(a2);
                a2.clearAnimation();
            }
            uVar2.f1354a.removeAllViews();
            this.m = lVar;
            if (lVar != null) {
                if (lVar.f1846b == null) {
                    lVar.R0(this);
                    if (this.r) {
                        l lVar3 = this.m;
                        lVar3.i = true;
                        lVar3.e0();
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("LayoutManager ");
                    sb.append(lVar);
                    sb.append(" is already attached to a RecyclerView:");
                    throw new IllegalArgumentException(b.a.a.a.a.a(lVar.f1846b, sb));
                }
            }
            this.f1827c.m();
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        getScrollingChildHelper().i(z2);
    }

    public void setOnFlingListener(n nVar) {
        this.T = nVar;
    }

    @Deprecated
    public void setOnScrollListener(p pVar) {
        this.g0 = pVar;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.b0 = z2;
    }

    public void setRecycledViewPool(q qVar) {
        q qVar2;
        r rVar = this.f1827c;
        if (rVar.f1874g != null) {
            qVar2.f1863b--;
        }
        rVar.f1874g = qVar;
        if (qVar != null && RecyclerView.this.getAdapter() != null) {
            rVar.f1874g.f1863b++;
        }
    }

    public void setRecyclerListener(s sVar) {
        this.n = sVar;
    }

    public void setScrollState(int i2) {
        v vVar;
        if (i2 != this.L) {
            this.L = i2;
            if (i2 != 2) {
                this.c0.c();
                l lVar = this.m;
                if (!(lVar == null || (vVar = lVar.f1851g) == null)) {
                    vVar.d();
                }
            }
            l lVar2 = this.m;
            if (lVar2 != null) {
                lVar2.A0(i2);
            }
            X();
            p pVar = this.g0;
            if (pVar != null) {
                pVar.a(this, i2);
            }
            List<p> list = this.h0;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        this.h0.get(size).a(this, i2);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i2) {
        int i3;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
            } else {
                i3 = viewConfiguration.getScaledPagingTouchSlop();
                this.S = i3;
            }
        }
        i3 = viewConfiguration.getScaledTouchSlop();
        this.S = i3;
    }

    public void setViewCacheExtension(x xVar) {
        this.f1827c.getClass();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().j(i2, 0);
    }

    @Override // android.view.View, a.h.j.d
    public void stopNestedScroll() {
        getScrollingChildHelper().k(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        if (z2 != this.x) {
            i("Do not suppressLayout in layout or scroll");
            if (!z2) {
                this.x = false;
                if (!(!this.w || this.m == null || this.l == null)) {
                    requestLayout();
                }
                this.w = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.x = true;
            this.y = true;
            p0();
        }
    }

    public boolean t(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().c(i2, i3, iArr, null, i4);
    }

    public final void u(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().f(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    public void v(int i2, int i3) {
        this.E++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        Y();
        p pVar = this.g0;
        if (pVar != null) {
            pVar.b(this, i2, i3);
        }
        List<p> list = this.h0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.h0.get(size).b(this, i2, i3);
            }
        }
        this.E--;
    }

    public void w() {
        int i2;
        int i3;
        if (this.J == null) {
            EdgeEffect a2 = this.F.a(this);
            this.J = a2;
            if (this.h) {
                i3 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                i2 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            } else {
                i3 = getMeasuredWidth();
                i2 = getMeasuredHeight();
            }
            a2.setSize(i3, i2);
        }
    }

    public void x() {
        int i2;
        int i3;
        if (this.G == null) {
            EdgeEffect a2 = this.F.a(this);
            this.G = a2;
            if (this.h) {
                i3 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
                i2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            } else {
                i3 = getMeasuredHeight();
                i2 = getMeasuredWidth();
            }
            a2.setSize(i3, i2);
        }
    }

    public void y() {
        int i2;
        int i3;
        if (this.I == null) {
            EdgeEffect a2 = this.F.a(this);
            this.I = a2;
            if (this.h) {
                i3 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
                i2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            } else {
                i3 = getMeasuredHeight();
                i2 = getMeasuredWidth();
            }
            a2.setSize(i3, i2);
        }
    }

    public void z() {
        int i2;
        int i3;
        if (this.H == null) {
            EdgeEffect a2 = this.F.a(this);
            this.H = a2;
            if (this.h) {
                i3 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                i2 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            } else {
                i3 = getMeasuredWidth();
                i2 = getMeasuredHeight();
            }
            a2.setSize(i3, i2);
        }
    }
}
