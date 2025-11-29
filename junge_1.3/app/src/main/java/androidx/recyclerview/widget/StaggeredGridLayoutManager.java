package androidx.recyclerview.widget;

import a.h.j.w.b;
import a.r.c.m;
import a.r.c.n;
import a.r.c.o;
import a.r.c.t;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.l implements RecyclerView.v.b {
    public BitSet A;
    public boolean F;
    public boolean G;
    public e H;
    public int I;
    public int[] M;
    public int r;
    public f[] s;
    public t t;
    public t u;
    public int v;
    public int w;
    public final n x;
    public boolean y;
    public boolean z = false;
    public int B = -1;
    public int C = Integer.MIN_VALUE;
    public d D = new d();
    public int E = 2;
    public final Rect J = new Rect();
    public final b K = new b();
    public boolean L = true;
    public final Runnable N = new a();

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.Z0();
        }
    }

    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public int f1912a;

        /* renamed from: b  reason: collision with root package name */
        public int f1913b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1914c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1915d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f1916e;

        /* renamed from: f  reason: collision with root package name */
        public int[] f1917f;

        public b() {
            b();
        }

        public void a() {
            this.f1913b = this.f1914c ? StaggeredGridLayoutManager.this.t.g() : StaggeredGridLayoutManager.this.t.k();
        }

        public void b() {
            this.f1912a = -1;
            this.f1913b = Integer.MIN_VALUE;
            this.f1914c = false;
            this.f1915d = false;
            this.f1916e = false;
            int[] iArr = this.f1917f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends RecyclerView.m {

        /* renamed from: e  reason: collision with root package name */
        public f f1919e;

        public c(int i, int i2) {
            super(i, i2);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public int[] f1920a;

        /* renamed from: b  reason: collision with root package name */
        public List<a> f1921b;

        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0035a();

            /* renamed from: b  reason: collision with root package name */
            public int f1922b;

            /* renamed from: c  reason: collision with root package name */
            public int f1923c;

            /* renamed from: d  reason: collision with root package name */
            public int[] f1924d;

            /* renamed from: e  reason: collision with root package name */
            public boolean f1925e;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static class C0035a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public a[] newArray(int i) {
                    return new a[i];
                }
            }

            public a() {
            }

            public a(Parcel parcel) {
                this.f1922b = parcel.readInt();
                this.f1923c = parcel.readInt();
                this.f1925e = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f1924d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                StringBuilder i = b.a.a.a.a.i("FullSpanItem{mPosition=");
                i.append(this.f1922b);
                i.append(", mGapDir=");
                i.append(this.f1923c);
                i.append(", mHasUnwantedGapAfter=");
                i.append(this.f1925e);
                i.append(", mGapPerSpan=");
                i.append(Arrays.toString(this.f1924d));
                i.append('}');
                return i.toString();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f1922b);
                parcel.writeInt(this.f1923c);
                parcel.writeInt(this.f1925e ? 1 : 0);
                int[] iArr = this.f1924d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f1924d);
            }
        }

        public void a() {
            int[] iArr = this.f1920a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f1921b = null;
        }

        public void b(int i) {
            int[] iArr = this.f1920a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f1920a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int length = iArr.length;
                while (length <= i) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f1920a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f1920a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public a c(int i) {
            List<a> list = this.f1921b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1921b.get(size);
                if (aVar.f1922b == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int d(int r5) {
            /*
                r4 = this;
                int[] r0 = r4.f1920a
                r1 = -1
                if (r0 != 0) goto L_0x0006
                return r1
            L_0x0006:
                int r0 = r0.length
                if (r5 < r0) goto L_0x000a
                return r1
            L_0x000a:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r4.f1921b
                if (r0 != 0) goto L_0x0010
            L_0x000e:
                r0 = -1
                goto L_0x0046
            L_0x0010:
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r0 = r4.c(r5)
                if (r0 == 0) goto L_0x001b
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r2 = r4.f1921b
                r2.remove(r0)
            L_0x001b:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r4.f1921b
                int r0 = r0.size()
                r2 = 0
            L_0x0022:
                if (r2 >= r0) goto L_0x0034
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r3 = r4.f1921b
                java.lang.Object r3 = r3.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.d.a) r3
                int r3 = r3.f1922b
                if (r3 < r5) goto L_0x0031
                goto L_0x0035
            L_0x0031:
                int r2 = r2 + 1
                goto L_0x0022
            L_0x0034:
                r2 = -1
            L_0x0035:
                if (r2 == r1) goto L_0x000e
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r4.f1921b
                java.lang.Object r0 = r0.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.d.a) r0
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r3 = r4.f1921b
                r3.remove(r2)
                int r0 = r0.f1922b
            L_0x0046:
                if (r0 != r1) goto L_0x0052
                int[] r0 = r4.f1920a
                int r2 = r0.length
                java.util.Arrays.fill(r0, r5, r2, r1)
                int[] r5 = r4.f1920a
                int r5 = r5.length
                return r5
            L_0x0052:
                int[] r2 = r4.f1920a
                int r0 = r0 + 1
                java.util.Arrays.fill(r2, r5, r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.d.d(int):int");
        }

        public void e(int i, int i2) {
            int[] iArr = this.f1920a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                b(i3);
                int[] iArr2 = this.f1920a;
                System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
                Arrays.fill(this.f1920a, i, i3, -1);
                List<a> list = this.f1921b;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        a aVar = this.f1921b.get(size);
                        int i4 = aVar.f1922b;
                        if (i4 >= i) {
                            aVar.f1922b = i4 + i2;
                        }
                    }
                }
            }
        }

        public void f(int i, int i2) {
            int[] iArr = this.f1920a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                b(i3);
                int[] iArr2 = this.f1920a;
                System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
                int[] iArr3 = this.f1920a;
                Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
                List<a> list = this.f1921b;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        a aVar = this.f1921b.get(size);
                        int i4 = aVar.f1922b;
                        if (i4 >= i) {
                            if (i4 < i3) {
                                this.f1921b.remove(size);
                            } else {
                                aVar.f1922b = i4 - i2;
                            }
                        }
                    }
                }
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public int f1926b;

        /* renamed from: c  reason: collision with root package name */
        public int f1927c;

        /* renamed from: d  reason: collision with root package name */
        public int f1928d;

        /* renamed from: e  reason: collision with root package name */
        public int[] f1929e;

        /* renamed from: f  reason: collision with root package name */
        public int f1930f;

        /* renamed from: g  reason: collision with root package name */
        public int[] f1931g;
        public List<d.a> h;
        public boolean i;
        public boolean j;
        public boolean k;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i) {
                return new e[i];
            }
        }

        public e() {
        }

        public e(Parcel parcel) {
            this.f1926b = parcel.readInt();
            this.f1927c = parcel.readInt();
            int readInt = parcel.readInt();
            this.f1928d = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f1929e = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f1930f = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f1931g = iArr2;
                parcel.readIntArray(iArr2);
            }
            boolean z = false;
            this.i = parcel.readInt() == 1;
            this.j = parcel.readInt() == 1;
            this.k = parcel.readInt() == 1 ? true : z;
            this.h = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f1928d = eVar.f1928d;
            this.f1926b = eVar.f1926b;
            this.f1927c = eVar.f1927c;
            this.f1929e = eVar.f1929e;
            this.f1930f = eVar.f1930f;
            this.f1931g = eVar.f1931g;
            this.i = eVar.i;
            this.j = eVar.j;
            this.k = eVar.k;
            this.h = eVar.h;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f1926b);
            parcel.writeInt(this.f1927c);
            parcel.writeInt(this.f1928d);
            if (this.f1928d > 0) {
                parcel.writeIntArray(this.f1929e);
            }
            parcel.writeInt(this.f1930f);
            if (this.f1930f > 0) {
                parcel.writeIntArray(this.f1931g);
            }
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeList(this.h);
        }
    }

    /* loaded from: classes.dex */
    public class f {

        /* renamed from: a  reason: collision with root package name */
        public ArrayList<View> f1932a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        public int f1933b = Integer.MIN_VALUE;

        /* renamed from: c  reason: collision with root package name */
        public int f1934c = Integer.MIN_VALUE;

        /* renamed from: d  reason: collision with root package name */
        public int f1935d = 0;

        /* renamed from: e  reason: collision with root package name */
        public final int f1936e;

        public f(int i) {
            this.f1936e = i;
        }

        public void a(View view) {
            c j = j(view);
            j.f1919e = this;
            this.f1932a.add(view);
            this.f1934c = Integer.MIN_VALUE;
            if (this.f1932a.size() == 1) {
                this.f1933b = Integer.MIN_VALUE;
            }
            if (j.c() || j.b()) {
                this.f1935d = StaggeredGridLayoutManager.this.t.c(view) + this.f1935d;
            }
        }

        public void b() {
            ArrayList<View> arrayList = this.f1932a;
            View view = arrayList.get(arrayList.size() - 1);
            c j = j(view);
            this.f1934c = StaggeredGridLayoutManager.this.t.b(view);
            j.getClass();
        }

        public void c() {
            View view = this.f1932a.get(0);
            c j = j(view);
            this.f1933b = StaggeredGridLayoutManager.this.t.e(view);
            j.getClass();
        }

        public void d() {
            this.f1932a.clear();
            this.f1933b = Integer.MIN_VALUE;
            this.f1934c = Integer.MIN_VALUE;
            this.f1935d = 0;
        }

        public int e() {
            int i;
            int i2;
            if (StaggeredGridLayoutManager.this.y) {
                i2 = this.f1932a.size() - 1;
                i = -1;
            } else {
                i2 = 0;
                i = this.f1932a.size();
            }
            return g(i2, i, true);
        }

        public int f() {
            int i;
            int i2;
            if (StaggeredGridLayoutManager.this.y) {
                i2 = 0;
                i = this.f1932a.size();
            } else {
                i2 = this.f1932a.size() - 1;
                i = -1;
            }
            return g(i2, i, true);
        }

        public int g(int i, int i2, boolean z) {
            int k = StaggeredGridLayoutManager.this.t.k();
            int g2 = StaggeredGridLayoutManager.this.t.g();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f1932a.get(i);
                int e2 = StaggeredGridLayoutManager.this.t.e(view);
                int b2 = StaggeredGridLayoutManager.this.t.b(view);
                boolean z2 = false;
                boolean z3 = !z ? e2 < g2 : e2 <= g2;
                if (!z ? b2 > k : b2 >= k) {
                    z2 = true;
                }
                if (z3 && z2 && (e2 < k || b2 > g2)) {
                    return StaggeredGridLayoutManager.this.Q(view);
                }
                i += i3;
            }
            return -1;
        }

        public int h(int i) {
            int i2 = this.f1934c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f1932a.size() == 0) {
                return i;
            }
            b();
            return this.f1934c;
        }

        public View i(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f1932a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f1932a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.y && staggeredGridLayoutManager.Q(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.y && staggeredGridLayoutManager2.Q(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f1932a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f1932a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.y && staggeredGridLayoutManager3.Q(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.y && staggeredGridLayoutManager4.Q(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        public c j(View view) {
            return (c) view.getLayoutParams();
        }

        public int k(int i) {
            int i2 = this.f1933b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f1932a.size() == 0) {
                return i;
            }
            c();
            return this.f1933b;
        }

        public void l() {
            int size = this.f1932a.size();
            View remove = this.f1932a.remove(size - 1);
            c j = j(remove);
            j.f1919e = null;
            if (j.c() || j.b()) {
                this.f1935d -= StaggeredGridLayoutManager.this.t.c(remove);
            }
            if (size == 1) {
                this.f1933b = Integer.MIN_VALUE;
            }
            this.f1934c = Integer.MIN_VALUE;
        }

        public void m() {
            View remove = this.f1932a.remove(0);
            c j = j(remove);
            j.f1919e = null;
            if (this.f1932a.size() == 0) {
                this.f1934c = Integer.MIN_VALUE;
            }
            if (j.c() || j.b()) {
                this.f1935d -= StaggeredGridLayoutManager.this.t.c(remove);
            }
            this.f1933b = Integer.MIN_VALUE;
        }

        public void n(View view) {
            c j = j(view);
            j.f1919e = this;
            this.f1932a.add(0, view);
            this.f1933b = Integer.MIN_VALUE;
            if (this.f1932a.size() == 1) {
                this.f1934c = Integer.MIN_VALUE;
            }
            if (j.c() || j.b()) {
                this.f1935d = StaggeredGridLayoutManager.this.t.c(view) + this.f1935d;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.r = -1;
        this.y = false;
        RecyclerView.l.d R = RecyclerView.l.R(context, attributeSet, i, i2);
        int i3 = R.f1854a;
        if (i3 == 0 || i3 == 1) {
            d(null);
            if (i3 != this.v) {
                this.v = i3;
                t tVar = this.t;
                this.t = this.u;
                this.u = tVar;
                J0();
            }
            int i4 = R.f1855b;
            d(null);
            if (i4 != this.r) {
                this.D.a();
                J0();
                this.r = i4;
                this.A = new BitSet(this.r);
                this.s = new f[this.r];
                for (int i5 = 0; i5 < this.r; i5++) {
                    this.s[i5] = new f(i5);
                }
                J0();
            }
            boolean z = R.f1856c;
            d(null);
            e eVar = this.H;
            if (!(eVar == null || eVar.i == z)) {
                eVar.i = z;
            }
            this.y = z;
            J0();
            this.x = new n();
            this.t = t.a(this, this.v);
            this.u = t.a(this, 1 - this.v);
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int A(RecyclerView.r rVar, RecyclerView.w wVar) {
        return this.v == 1 ? this.r : super.A(rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void A0(int i) {
        if (i == 0) {
            Z0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A1(int r5, androidx.recyclerview.widget.RecyclerView.w r6) {
        /*
            r4 = this;
            a.r.c.n r0 = r4.x
            r1 = 0
            r0.f1342b = r1
            r0.f1343c = r5
            androidx.recyclerview.widget.RecyclerView$v r0 = r4.f1851g
            r2 = 1
            if (r0 == 0) goto L_0x0012
            boolean r0 = r0.f1881e
            if (r0 == 0) goto L_0x0012
            r0 = 1
            goto L_0x0013
        L_0x0012:
            r0 = 0
        L_0x0013:
            if (r0 == 0) goto L_0x0033
            int r6 = r6.f1891a
            r0 = -1
            if (r6 == r0) goto L_0x0033
            boolean r0 = r4.z
            if (r6 >= r5) goto L_0x0020
            r5 = 1
            goto L_0x0021
        L_0x0020:
            r5 = 0
        L_0x0021:
            if (r0 != r5) goto L_0x002a
            a.r.c.t r5 = r4.t
            int r5 = r5.l()
            goto L_0x0034
        L_0x002a:
            a.r.c.t r5 = r4.t
            int r5 = r5.l()
            r6 = r5
            r5 = 0
            goto L_0x0035
        L_0x0033:
            r5 = 0
        L_0x0034:
            r6 = 0
        L_0x0035:
            androidx.recyclerview.widget.RecyclerView r0 = r4.f1846b
            if (r0 == 0) goto L_0x003f
            boolean r0 = r0.h
            if (r0 == 0) goto L_0x003f
            r0 = 1
            goto L_0x0040
        L_0x003f:
            r0 = 0
        L_0x0040:
            if (r0 == 0) goto L_0x0059
            a.r.c.n r0 = r4.x
            a.r.c.t r3 = r4.t
            int r3 = r3.k()
            int r3 = r3 - r6
            r0.f1346f = r3
            a.r.c.n r6 = r4.x
            a.r.c.t r0 = r4.t
            int r0 = r0.g()
            int r0 = r0 + r5
            r6.f1347g = r0
            goto L_0x0069
        L_0x0059:
            a.r.c.n r0 = r4.x
            a.r.c.t r3 = r4.t
            int r3 = r3.f()
            int r3 = r3 + r5
            r0.f1347g = r3
            a.r.c.n r5 = r4.x
            int r6 = -r6
            r5.f1346f = r6
        L_0x0069:
            a.r.c.n r5 = r4.x
            r5.h = r1
            r5.f1341a = r2
            a.r.c.t r6 = r4.t
            int r6 = r6.i()
            if (r6 != 0) goto L_0x0080
            a.r.c.t r6 = r4.t
            int r6 = r6.f()
            if (r6 != 0) goto L_0x0080
            r1 = 1
        L_0x0080:
            r5.i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.A1(int, androidx.recyclerview.widget.RecyclerView$w):void");
    }

    public final void B1(f fVar, int i, int i2) {
        int i3 = fVar.f1935d;
        if (i == -1) {
            int i4 = fVar.f1933b;
            if (i4 == Integer.MIN_VALUE) {
                fVar.c();
                i4 = fVar.f1933b;
            }
            if (i4 + i3 > i2) {
                return;
            }
        } else {
            int i5 = fVar.f1934c;
            if (i5 == Integer.MIN_VALUE) {
                fVar.b();
                i5 = fVar.f1934c;
            }
            if (i5 - i3 < i2) {
                return;
            }
        }
        this.A.set(fVar.f1936e, false);
    }

    public final int C1(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int K0(int i, RecyclerView.r rVar, RecyclerView.w wVar) {
        return x1(i, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void L0(int i) {
        e eVar = this.H;
        if (!(eVar == null || eVar.f1926b == i)) {
            eVar.f1929e = null;
            eVar.f1928d = 0;
            eVar.f1926b = -1;
            eVar.f1927c = -1;
        }
        this.B = i;
        this.C = Integer.MIN_VALUE;
        J0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int M0(int i, RecyclerView.r rVar, RecyclerView.w wVar) {
        return x1(i, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void P0(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int O = O() + N();
        int M = M() + P();
        if (this.v == 1) {
            i4 = RecyclerView.l.h(i2, rect.height() + M, K());
            i3 = RecyclerView.l.h(i, (this.w * this.r) + O, L());
        } else {
            i3 = RecyclerView.l.h(i, rect.width() + O, L());
            i4 = RecyclerView.l.h(i2, (this.w * this.r) + M, K());
        }
        this.f1846b.setMeasuredDimension(i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int S(RecyclerView.r rVar, RecyclerView.w wVar) {
        return this.v == 0 ? this.r : super.S(rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean V() {
        return this.E != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void V0(RecyclerView recyclerView, RecyclerView.w wVar, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.f1877a = i;
        W0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean X0() {
        return this.H == null;
    }

    public final int Y0(int i) {
        if (y() == 0) {
            return this.z ? 1 : -1;
        }
        return (i < i1()) != this.z ? -1 : 1;
    }

    public boolean Z0() {
        int i;
        if (!(y() == 0 || this.E == 0 || !this.i)) {
            if (this.z) {
                i = j1();
                i1();
            } else {
                i = i1();
                j1();
            }
            if (i == 0 && n1() != null) {
                this.D.a();
                this.h = true;
                J0();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.v.b
    public PointF a(int i) {
        int Y0 = Y0(i);
        PointF pointF = new PointF();
        if (Y0 == 0) {
            return null;
        }
        if (this.v == 0) {
            pointF.x = Y0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = Y0;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void a0(int i) {
        super.a0(i);
        for (int i2 = 0; i2 < this.r; i2++) {
            f fVar = this.s[i2];
            int i3 = fVar.f1933b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.f1933b = i3 + i;
            }
            int i4 = fVar.f1934c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.f1934c = i4 + i;
            }
        }
    }

    public final int a1(RecyclerView.w wVar) {
        if (y() == 0) {
            return 0;
        }
        return a.r.a.a(wVar, this.t, f1(!this.L), e1(!this.L), this, this.L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void b0(int i) {
        super.b0(i);
        for (int i2 = 0; i2 < this.r; i2++) {
            f fVar = this.s[i2];
            int i3 = fVar.f1933b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.f1933b = i3 + i;
            }
            int i4 = fVar.f1934c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.f1934c = i4 + i;
            }
        }
    }

    public final int b1(RecyclerView.w wVar) {
        if (y() == 0) {
            return 0;
        }
        return a.r.a.b(wVar, this.t, f1(!this.L), e1(!this.L), this, this.L, this.z);
    }

    public final int c1(RecyclerView.w wVar) {
        if (y() == 0) {
            return 0;
        }
        return a.r.a.c(wVar, this.t, f1(!this.L), e1(!this.L), this, this.L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.H == null && (recyclerView = this.f1846b) != null) {
            recyclerView.i(str);
        }
    }

    public final int d1(RecyclerView.r rVar, n nVar, RecyclerView.w wVar) {
        f fVar;
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z3 = false;
        this.A.set(0, this.r, true);
        int i13 = this.x.i ? nVar.f1345e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : nVar.f1345e == 1 ? nVar.f1347g + nVar.f1342b : nVar.f1346f - nVar.f1342b;
        z1(nVar.f1345e, i13);
        int g2 = this.z ? this.t.g() : this.t.k();
        boolean z4 = false;
        while (true) {
            int i14 = nVar.f1343c;
            if (!(i14 >= 0 && i14 < wVar.b()) || (!this.x.i && this.A.isEmpty())) {
                break;
            }
            View view = rVar.k(nVar.f1343c, z3, Long.MAX_VALUE).f1904a;
            nVar.f1343c += nVar.f1344d;
            c cVar = (c) view.getLayoutParams();
            int a2 = cVar.a();
            int[] iArr = this.D.f1920a;
            int i15 = (iArr == null || a2 >= iArr.length) ? -1 : iArr[a2];
            if (i15 == -1) {
                if (r1(nVar.f1345e)) {
                    i12 = this.r - 1;
                    i11 = -1;
                    i10 = -1;
                } else {
                    i11 = this.r;
                    i12 = 0;
                    i10 = 1;
                }
                fVar = null;
                if (nVar.f1345e == 1) {
                    int k = this.t.k();
                    int i16 = Integer.MAX_VALUE;
                    while (i12 != i11) {
                        f fVar2 = this.s[i12];
                        int h = fVar2.h(k);
                        if (h < i16) {
                            fVar = fVar2;
                            i16 = h;
                        }
                        i12 += i10;
                    }
                } else {
                    int g3 = this.t.g();
                    int i17 = Integer.MIN_VALUE;
                    while (i12 != i11) {
                        f fVar3 = this.s[i12];
                        int k2 = fVar3.k(g3);
                        if (k2 > i17) {
                            fVar = fVar3;
                            i17 = k2;
                        }
                        i12 += i10;
                    }
                }
                d dVar = this.D;
                dVar.b(a2);
                dVar.f1920a[a2] = fVar.f1936e;
            } else {
                fVar = this.s[i15];
            }
            cVar.f1919e = fVar;
            if (nVar.f1345e == 1) {
                z = false;
                c(view, -1, false);
            } else {
                z = false;
                c(view, 0, false);
            }
            if (this.v == 1) {
                int i18 = this.w;
                int i19 = this.n;
                int i20 = ((ViewGroup.MarginLayoutParams) cVar).width;
                int i21 = z ? 1 : 0;
                int i22 = z ? 1 : 0;
                i2 = RecyclerView.l.z(i18, i19, i21, i20, z);
                i = RecyclerView.l.z(this.q, this.o, M() + P(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
                z2 = false;
            } else {
                i2 = RecyclerView.l.z(this.p, this.n, O() + N(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
                z2 = false;
                i = RecyclerView.l.z(this.w, this.o, 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            }
            p1(view, i2, i, z2);
            if (nVar.f1345e == 1) {
                i4 = fVar.h(g2);
                i3 = this.t.c(view) + i4;
            } else {
                i3 = fVar.k(g2);
                i4 = i3 - this.t.c(view);
            }
            int i23 = nVar.f1345e;
            f fVar4 = cVar.f1919e;
            if (i23 == 1) {
                fVar4.a(view);
            } else {
                fVar4.n(view);
            }
            if (!o1() || this.v != 1) {
                i5 = this.u.k() + (fVar.f1936e * this.w);
                i6 = this.u.c(view) + i5;
            } else {
                i6 = this.u.g() - (((this.r - 1) - fVar.f1936e) * this.w);
                i5 = i6 - this.u.c(view);
            }
            if (this.v == 1) {
                i8 = i6;
                i7 = i3;
                i9 = i5;
                i5 = i4;
            } else {
                i7 = i6;
                i8 = i3;
                i9 = i4;
            }
            Z(view, i9, i5, i8, i7);
            B1(fVar, this.x.f1345e, i13);
            t1(rVar, this.x);
            if (this.x.h && view.hasFocusable()) {
                this.A.set(fVar.f1936e, false);
            }
            z4 = true;
            z3 = false;
        }
        if (!z4) {
            t1(rVar, this.x);
        }
        int k3 = this.x.f1345e == -1 ? this.t.k() - l1(this.t.k()) : k1(this.t.g()) - this.t.g();
        if (k3 > 0) {
            return Math.min(nVar.f1342b, k3);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean e() {
        return this.v == 0;
    }

    public View e1(boolean z) {
        int k = this.t.k();
        int g2 = this.t.g();
        View view = null;
        for (int y = y() - 1; y >= 0; y--) {
            View x = x(y);
            int e2 = this.t.e(x);
            int b2 = this.t.b(x);
            if (b2 > k && e2 < g2) {
                if (b2 <= g2 || !z) {
                    return x;
                }
                if (view == null) {
                    view = x;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean f() {
        return this.v == 1;
    }

    public View f1(boolean z) {
        int k = this.t.k();
        int g2 = this.t.g();
        int y = y();
        View view = null;
        for (int i = 0; i < y; i++) {
            View x = x(i);
            int e2 = this.t.e(x);
            if (this.t.b(x) > k && e2 < g2) {
                if (e2 >= k || !z) {
                    return x;
                }
                if (view == null) {
                    view = x;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean g(RecyclerView.m mVar) {
        return mVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void g0(RecyclerView recyclerView, RecyclerView.r rVar) {
        f0();
        Runnable runnable = this.N;
        RecyclerView recyclerView2 = this.f1846b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(runnable);
        }
        for (int i = 0; i < this.r; i++) {
            this.s[i].d();
        }
        recyclerView.requestLayout();
    }

    public final void g1(RecyclerView.r rVar, RecyclerView.w wVar, boolean z) {
        int g2;
        int k1 = k1(Integer.MIN_VALUE);
        if (k1 != Integer.MIN_VALUE && (g2 = this.t.g() - k1) > 0) {
            int i = g2 - (-x1(-g2, rVar, wVar));
            if (z && i > 0) {
                this.t.p(i);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0038, code lost:
        if (r8.v == 1) goto L_0x005c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
        if (r8.v == 0) goto L_0x005c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
        if (o1() == false) goto L_0x005a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0058, code lost:
        if (o1() == false) goto L_0x005c;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View h0(android.view.View r9, int r10, androidx.recyclerview.widget.RecyclerView.r r11, androidx.recyclerview.widget.RecyclerView.w r12) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.h0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.RecyclerView$w):android.view.View");
    }

    public final void h1(RecyclerView.r rVar, RecyclerView.w wVar, boolean z) {
        int k;
        int l1 = l1(Integer.MAX_VALUE);
        if (l1 != Integer.MAX_VALUE && (k = l1 - this.t.k()) > 0) {
            int x1 = k - x1(k, rVar, wVar);
            if (z && x1 > 0) {
                this.t.p(-x1);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void i(int i, int i2, RecyclerView.w wVar, RecyclerView.l.c cVar) {
        int i3;
        int i4;
        if (this.v != 0) {
            i = i2;
        }
        if (!(y() == 0 || i == 0)) {
            s1(i, wVar);
            int[] iArr = this.M;
            if (iArr == null || iArr.length < this.r) {
                this.M = new int[this.r];
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.r; i6++) {
                n nVar = this.x;
                if (nVar.f1344d == -1) {
                    i4 = nVar.f1346f;
                    i3 = this.s[i6].k(i4);
                } else {
                    i4 = this.s[i6].h(nVar.f1347g);
                    i3 = this.x.f1347g;
                }
                int i7 = i4 - i3;
                if (i7 >= 0) {
                    this.M[i5] = i7;
                    i5++;
                }
            }
            Arrays.sort(this.M, 0, i5);
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = this.x.f1343c;
                if (i9 >= 0 && i9 < wVar.b()) {
                    ((m.b) cVar).a(this.x.f1343c, this.M[i8]);
                    n nVar2 = this.x;
                    nVar2.f1343c += nVar2.f1344d;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void i0(AccessibilityEvent accessibilityEvent) {
        RecyclerView.r rVar = this.f1846b.f1827c;
        j0(accessibilityEvent);
        if (y() > 0) {
            View f1 = f1(false);
            View e1 = e1(false);
            if (f1 != null && e1 != null) {
                int Q = Q(f1);
                int Q2 = Q(e1);
                if (Q < Q2) {
                    accessibilityEvent.setFromIndex(Q);
                    accessibilityEvent.setToIndex(Q2);
                    return;
                }
                accessibilityEvent.setFromIndex(Q2);
                accessibilityEvent.setToIndex(Q);
            }
        }
    }

    public int i1() {
        if (y() == 0) {
            return 0;
        }
        return Q(x(0));
    }

    public int j1() {
        int y = y();
        if (y == 0) {
            return 0;
        }
        return Q(x(y - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int k(RecyclerView.w wVar) {
        return a1(wVar);
    }

    public final int k1(int i) {
        int h = this.s[0].h(i);
        for (int i2 = 1; i2 < this.r; i2++) {
            int h2 = this.s[i2].h(i);
            if (h2 > h) {
                h = h2;
            }
        }
        return h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int l(RecyclerView.w wVar) {
        return b1(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void l0(RecyclerView.r rVar, RecyclerView.w wVar, View view, a.h.j.w.b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            k0(view, bVar);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.v == 0) {
            f fVar = cVar.f1919e;
            i4 = fVar == null ? -1 : fVar.f1936e;
            i3 = 1;
            i2 = -1;
            i = -1;
        } else {
            f fVar2 = cVar.f1919e;
            i2 = fVar2 == null ? -1 : fVar2.f1936e;
            i4 = -1;
            i3 = -1;
            i = 1;
        }
        bVar.o(b.c.a(i4, i3, i2, i, false, false));
    }

    public final int l1(int i) {
        int k = this.s[0].k(i);
        for (int i2 = 1; i2 < this.r; i2++) {
            int k2 = this.s[i2].k(i);
            if (k2 < k) {
                k = k2;
            }
        }
        return k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int m(RecyclerView.w wVar) {
        return c1(wVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.z
            if (r0 == 0) goto L_0x0009
            int r0 = r6.j1()
            goto L_0x000d
        L_0x0009:
            int r0 = r6.i1()
        L_0x000d:
            r1 = 8
            if (r9 != r1) goto L_0x001a
            if (r7 >= r8) goto L_0x0016
            int r2 = r8 + 1
            goto L_0x001c
        L_0x0016:
            int r2 = r7 + 1
            r3 = r8
            goto L_0x001d
        L_0x001a:
            int r2 = r7 + r8
        L_0x001c:
            r3 = r7
        L_0x001d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r4 = r6.D
            r4.d(r3)
            r4 = 1
            if (r9 == r4) goto L_0x003c
            r5 = 2
            if (r9 == r5) goto L_0x0036
            if (r9 == r1) goto L_0x002b
            goto L_0x0041
        L_0x002b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.D
            r9.f(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r7 = r6.D
            r7.e(r8, r4)
            goto L_0x0041
        L_0x0036:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.D
            r9.f(r7, r8)
            goto L_0x0041
        L_0x003c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.D
            r9.e(r7, r8)
        L_0x0041:
            if (r2 > r0) goto L_0x0044
            return
        L_0x0044:
            boolean r7 = r6.z
            if (r7 == 0) goto L_0x004d
            int r7 = r6.i1()
            goto L_0x0051
        L_0x004d:
            int r7 = r6.j1()
        L_0x0051:
            if (r3 > r7) goto L_0x0056
            r6.J0()
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m1(int, int, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int n(RecyclerView.w wVar) {
        return a1(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void n0(RecyclerView recyclerView, int i, int i2) {
        m1(i, i2, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b3, code lost:
        if (r10 == r11) goto L_0x00c7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c5, code lost:
        if (r10 == r11) goto L_0x00c7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c9, code lost:
        r10 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View n1() {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.n1():android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int o(RecyclerView.w wVar) {
        return b1(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void o0(RecyclerView recyclerView) {
        this.D.a();
        J0();
    }

    public boolean o1() {
        return J() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int p(RecyclerView.w wVar) {
        return c1(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void p0(RecyclerView recyclerView, int i, int i2, int i3) {
        m1(i, i2, 8);
    }

    public final void p1(View view, int i, int i2, boolean z) {
        Rect rect = this.J;
        RecyclerView recyclerView = this.f1846b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.L(view));
        }
        c cVar = (c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect2 = this.J;
        int C1 = C1(i, i3 + rect2.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect2.right);
        int i4 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect3 = this.J;
        int C12 = C1(i2, i4 + rect3.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect3.bottom);
        if (z ? U0(view, C1, C12, cVar) : S0(view, C1, C12, cVar)) {
            view.measure(C1, C12);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void q0(RecyclerView recyclerView, int i, int i2) {
        m1(i, i2, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x03f9, code lost:
        if (Z0() != false) goto L_0x03fd;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q1(androidx.recyclerview.widget.RecyclerView.r r12, androidx.recyclerview.widget.RecyclerView.w r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 1051
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.q1(androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.RecyclerView$w, boolean):void");
    }

    public final boolean r1(int i) {
        if (this.v == 0) {
            return (i == -1) != this.z;
        }
        return ((i == -1) == this.z) == o1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void s0(RecyclerView recyclerView, int i, int i2, Object obj) {
        m1(i, i2, 4);
    }

    public void s1(int i, RecyclerView.w wVar) {
        int i2;
        int i3;
        if (i > 0) {
            i3 = j1();
            i2 = 1;
        } else {
            i3 = i1();
            i2 = -1;
        }
        this.x.f1341a = true;
        A1(i3, wVar);
        y1(i2);
        n nVar = this.x;
        nVar.f1343c = i3 + nVar.f1344d;
        nVar.f1342b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void t0(RecyclerView.r rVar, RecyclerView.w wVar) {
        q1(rVar, wVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
        if (r6.f1345e == (-1)) goto L_0x0013;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t1(androidx.recyclerview.widget.RecyclerView.r r5, a.r.c.n r6) {
        /*
            r4 = this;
            boolean r0 = r6.f1341a
            if (r0 == 0) goto L_0x007c
            boolean r0 = r6.i
            if (r0 == 0) goto L_0x000a
            goto L_0x007c
        L_0x000a:
            int r0 = r6.f1342b
            r1 = -1
            if (r0 != 0) goto L_0x001f
            int r0 = r6.f1345e
            if (r0 != r1) goto L_0x0019
        L_0x0013:
            int r6 = r6.f1347g
        L_0x0015:
            r4.u1(r5, r6)
            goto L_0x007c
        L_0x0019:
            int r6 = r6.f1346f
        L_0x001b:
            r4.v1(r5, r6)
            goto L_0x007c
        L_0x001f:
            int r0 = r6.f1345e
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L_0x0050
            int r0 = r6.f1346f
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r1 = r4.s
            r1 = r1[r2]
            int r1 = r1.k(r0)
        L_0x002f:
            int r2 = r4.r
            if (r3 >= r2) goto L_0x0041
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r2 = r4.s
            r2 = r2[r3]
            int r2 = r2.k(r0)
            if (r2 <= r1) goto L_0x003e
            r1 = r2
        L_0x003e:
            int r3 = r3 + 1
            goto L_0x002f
        L_0x0041:
            int r0 = r0 - r1
            if (r0 >= 0) goto L_0x0045
            goto L_0x0013
        L_0x0045:
            int r1 = r6.f1347g
            int r6 = r6.f1342b
            int r6 = java.lang.Math.min(r0, r6)
            int r6 = r1 - r6
            goto L_0x0015
        L_0x0050:
            int r0 = r6.f1347g
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r1 = r4.s
            r1 = r1[r2]
            int r1 = r1.h(r0)
        L_0x005a:
            int r2 = r4.r
            if (r3 >= r2) goto L_0x006c
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r2 = r4.s
            r2 = r2[r3]
            int r2 = r2.h(r0)
            if (r2 >= r1) goto L_0x0069
            r1 = r2
        L_0x0069:
            int r3 = r3 + 1
            goto L_0x005a
        L_0x006c:
            int r0 = r6.f1347g
            int r1 = r1 - r0
            if (r1 >= 0) goto L_0x0072
            goto L_0x0019
        L_0x0072:
            int r0 = r6.f1346f
            int r6 = r6.f1342b
            int r6 = java.lang.Math.min(r1, r6)
            int r6 = r6 + r0
            goto L_0x001b
        L_0x007c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.t1(androidx.recyclerview.widget.RecyclerView$r, a.r.c.n):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m u() {
        return this.v == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void u0(RecyclerView.w wVar) {
        this.B = -1;
        this.C = Integer.MIN_VALUE;
        this.H = null;
        this.K.b();
    }

    public final void u1(RecyclerView.r rVar, int i) {
        for (int y = y() - 1; y >= 0; y--) {
            View x = x(y);
            if (this.t.e(x) >= i && this.t.o(x) >= i) {
                c cVar = (c) x.getLayoutParams();
                cVar.getClass();
                if (cVar.f1919e.f1932a.size() != 1) {
                    cVar.f1919e.l();
                    F0(x, rVar);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m v(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    public final void v1(RecyclerView.r rVar, int i) {
        while (y() > 0) {
            View x = x(0);
            if (this.t.b(x) <= i && this.t.n(x) <= i) {
                c cVar = (c) x.getLayoutParams();
                cVar.getClass();
                if (cVar.f1919e.f1932a.size() != 1) {
                    cVar.f1919e.m();
                    F0(x, rVar);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m w(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public final void w1() {
        this.z = (this.v == 1 || !o1()) ? this.y : !this.y;
    }

    public int x1(int i, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        s1(i, wVar);
        int d1 = d1(rVar, this.x, wVar);
        if (this.x.f1342b >= d1) {
            i = i < 0 ? -d1 : d1;
        }
        this.t.p(-i);
        this.F = this.z;
        n nVar = this.x;
        nVar.f1342b = 0;
        t1(rVar, nVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void y0(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.H = (e) parcelable;
            J0();
        }
    }

    public final void y1(int i) {
        n nVar = this.x;
        nVar.f1345e = i;
        int i2 = 1;
        if (this.z != (i == -1)) {
            i2 = -1;
        }
        nVar.f1344d = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public Parcelable z0() {
        int i;
        int i2;
        int[] iArr;
        e eVar = this.H;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.i = this.y;
        eVar2.j = this.F;
        eVar2.k = this.G;
        d dVar = this.D;
        if (dVar == null || (iArr = dVar.f1920a) == null) {
            eVar2.f1930f = 0;
        } else {
            eVar2.f1931g = iArr;
            eVar2.f1930f = iArr.length;
            eVar2.h = dVar.f1921b;
        }
        int i3 = -1;
        if (y() > 0) {
            eVar2.f1926b = this.F ? j1() : i1();
            View e1 = this.z ? e1(true) : f1(true);
            if (e1 != null) {
                i3 = Q(e1);
            }
            eVar2.f1927c = i3;
            int i4 = this.r;
            eVar2.f1928d = i4;
            eVar2.f1929e = new int[i4];
            for (int i5 = 0; i5 < this.r; i5++) {
                if (this.F) {
                    i = this.s[i5].h(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i2 = this.t.g();
                        i -= i2;
                        eVar2.f1929e[i5] = i;
                    } else {
                        eVar2.f1929e[i5] = i;
                    }
                } else {
                    i = this.s[i5].k(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i2 = this.t.k();
                        i -= i2;
                        eVar2.f1929e[i5] = i;
                    } else {
                        eVar2.f1929e[i5] = i;
                    }
                }
            }
        } else {
            eVar2.f1926b = -1;
            eVar2.f1927c = -1;
            eVar2.f1928d = 0;
        }
        return eVar2;
    }

    public final void z1(int i, int i2) {
        for (int i3 = 0; i3 < this.r; i3++) {
            if (!this.s[i3].f1932a.isEmpty()) {
                B1(this.s[i3], i, i2);
            }
        }
    }
}
