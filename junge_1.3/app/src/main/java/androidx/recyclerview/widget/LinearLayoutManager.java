package androidx.recyclerview.widget;

import a.r.c.m;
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
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.l implements RecyclerView.v.b {
    public int A;
    public d B;
    public final a C;
    public final b D;
    public int E;
    public int[] F;
    public int r;
    public c s;
    public t t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public t f1807a;

        /* renamed from: b  reason: collision with root package name */
        public int f1808b;

        /* renamed from: c  reason: collision with root package name */
        public int f1809c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1810d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f1811e;

        public a() {
            d();
        }

        public void a() {
            this.f1809c = this.f1810d ? this.f1807a.g() : this.f1807a.k();
        }

        public void b(View view, int i) {
            if (this.f1810d) {
                this.f1809c = this.f1807a.m() + this.f1807a.b(view);
            } else {
                this.f1809c = this.f1807a.e(view);
            }
            this.f1808b = i;
        }

        public void c(View view, int i) {
            int i2;
            int m = this.f1807a.m();
            if (m >= 0) {
                b(view, i);
                return;
            }
            this.f1808b = i;
            if (this.f1810d) {
                int g2 = (this.f1807a.g() - m) - this.f1807a.b(view);
                this.f1809c = this.f1807a.g() - g2;
                if (g2 > 0) {
                    int c2 = this.f1809c - this.f1807a.c(view);
                    int k = this.f1807a.k();
                    int min = c2 - (Math.min(this.f1807a.e(view) - k, 0) + k);
                    if (min < 0) {
                        i2 = Math.min(g2, -min) + this.f1809c;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                int e2 = this.f1807a.e(view);
                int k2 = e2 - this.f1807a.k();
                this.f1809c = e2;
                if (k2 > 0) {
                    int g3 = (this.f1807a.g() - Math.min(0, (this.f1807a.g() - m) - this.f1807a.b(view))) - (this.f1807a.c(view) + e2);
                    if (g3 < 0) {
                        i2 = this.f1809c - Math.min(k2, -g3);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f1809c = i2;
        }

        public void d() {
            this.f1808b = -1;
            this.f1809c = Integer.MIN_VALUE;
            this.f1810d = false;
            this.f1811e = false;
        }

        public String toString() {
            StringBuilder i = b.a.a.a.a.i("AnchorInfo{mPosition=");
            i.append(this.f1808b);
            i.append(", mCoordinate=");
            i.append(this.f1809c);
            i.append(", mLayoutFromEnd=");
            i.append(this.f1810d);
            i.append(", mValid=");
            i.append(this.f1811e);
            i.append('}');
            return i.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f1812a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1813b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1814c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1815d;
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: b  reason: collision with root package name */
        public int f1817b;

        /* renamed from: c  reason: collision with root package name */
        public int f1818c;

        /* renamed from: d  reason: collision with root package name */
        public int f1819d;

        /* renamed from: e  reason: collision with root package name */
        public int f1820e;

        /* renamed from: f  reason: collision with root package name */
        public int f1821f;

        /* renamed from: g  reason: collision with root package name */
        public int f1822g;
        public int j;
        public boolean l;

        /* renamed from: a  reason: collision with root package name */
        public boolean f1816a = true;
        public int h = 0;
        public int i = 0;
        public List<RecyclerView.z> k = null;

        public void a(View view) {
            int a2;
            int size = this.k.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.k.get(i2).f1904a;
                RecyclerView.m mVar = (RecyclerView.m) view3.getLayoutParams();
                if (view3 != view && !mVar.c() && (a2 = (mVar.a() - this.f1819d) * this.f1820e) >= 0 && a2 < i) {
                    view2 = view3;
                    if (a2 == 0) {
                        break;
                    }
                    i = a2;
                }
            }
            this.f1819d = view2 == null ? -1 : ((RecyclerView.m) view2.getLayoutParams()).a();
        }

        public boolean b(RecyclerView.w wVar) {
            int i = this.f1819d;
            return i >= 0 && i < wVar.b();
        }

        public View c(RecyclerView.r rVar) {
            List<RecyclerView.z> list = this.k;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    View view = this.k.get(i).f1904a;
                    RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
                    if (!mVar.c() && this.f1819d == mVar.a()) {
                        a(view);
                        return view;
                    }
                }
                return null;
            }
            View view2 = rVar.k(this.f1819d, false, Long.MAX_VALUE).f1904a;
            this.f1819d += this.f1820e;
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public int f1823b;

        /* renamed from: c  reason: collision with root package name */
        public int f1824c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1825d;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public d[] newArray(int i) {
                return new d[i];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f1823b = parcel.readInt();
            this.f1824c = parcel.readInt();
            this.f1825d = parcel.readInt() != 1 ? false : true;
        }

        public d(d dVar) {
            this.f1823b = dVar.f1823b;
            this.f1824c = dVar.f1824c;
            this.f1825d = dVar.f1825d;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean f() {
            return this.f1823b >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f1823b);
            parcel.writeInt(this.f1824c);
            parcel.writeInt(this.f1825d ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i, boolean z) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.B = null;
        this.C = new a();
        this.D = new b();
        this.E = 2;
        this.F = new int[2];
        B1(i);
        d(null);
        if (z != this.v) {
            this.v = z;
            J0();
        }
    }

    public int A1(int i, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        e1();
        this.s.f1816a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        D1(i2, abs, true, wVar);
        c cVar = this.s;
        int f1 = f1(rVar, cVar, wVar, false) + cVar.f1822g;
        if (f1 < 0) {
            return 0;
        }
        if (abs > f1) {
            i = i2 * f1;
        }
        this.t.p(-i);
        this.s.j = i;
        return i;
    }

    public void B1(int i) {
        if (i == 0 || i == 1) {
            d(null);
            if (i != this.r || this.t == null) {
                t a2 = t.a(this, i);
                this.t = a2;
                this.C.f1807a = a2;
                this.r = i;
                J0();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(b.a.a.a.a.b("invalid orientation:", i));
    }

    public void C1(boolean z) {
        d(null);
        if (this.x != z) {
            this.x = z;
            J0();
        }
    }

    public final void D1(int i, int i2, boolean z, RecyclerView.w wVar) {
        int i3;
        this.s.l = y1();
        this.s.f1821f = i;
        int[] iArr = this.F;
        boolean z2 = false;
        iArr[0] = 0;
        int i4 = 1;
        iArr[1] = 0;
        Y0(wVar, iArr);
        int max = Math.max(0, this.F[0]);
        int max2 = Math.max(0, this.F[1]);
        if (i == 1) {
            z2 = true;
        }
        c cVar = this.s;
        int i5 = z2 ? max2 : max;
        cVar.h = i5;
        if (!z2) {
            max = max2;
        }
        cVar.i = max;
        if (z2) {
            cVar.h = this.t.h() + i5;
            View r1 = r1();
            c cVar2 = this.s;
            if (this.w) {
                i4 = -1;
            }
            cVar2.f1820e = i4;
            int Q = Q(r1);
            c cVar3 = this.s;
            cVar2.f1819d = Q + cVar3.f1820e;
            cVar3.f1817b = this.t.b(r1);
            i3 = this.t.b(r1) - this.t.g();
        } else {
            View s1 = s1();
            c cVar4 = this.s;
            cVar4.h = this.t.k() + cVar4.h;
            c cVar5 = this.s;
            if (!this.w) {
                i4 = -1;
            }
            cVar5.f1820e = i4;
            int Q2 = Q(s1);
            c cVar6 = this.s;
            cVar5.f1819d = Q2 + cVar6.f1820e;
            cVar6.f1817b = this.t.e(s1);
            i3 = (-this.t.e(s1)) + this.t.k();
        }
        c cVar7 = this.s;
        cVar7.f1818c = i2;
        if (z) {
            cVar7.f1818c = i2 - i3;
        }
        cVar7.f1822g = i3;
    }

    public final void E1(int i, int i2) {
        this.s.f1818c = this.t.g() - i2;
        c cVar = this.s;
        cVar.f1820e = this.w ? -1 : 1;
        cVar.f1819d = i;
        cVar.f1821f = 1;
        cVar.f1817b = i2;
        cVar.f1822g = Integer.MIN_VALUE;
    }

    public final void F1(int i, int i2) {
        this.s.f1818c = i2 - this.t.k();
        c cVar = this.s;
        cVar.f1819d = i;
        cVar.f1820e = this.w ? 1 : -1;
        cVar.f1821f = -1;
        cVar.f1817b = i2;
        cVar.f1822g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int K0(int i, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.r == 1) {
            return 0;
        }
        return A1(i, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void L0(int i) {
        this.z = i;
        this.A = Integer.MIN_VALUE;
        d dVar = this.B;
        if (dVar != null) {
            dVar.f1823b = -1;
        }
        J0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int M0(int i, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.r == 0) {
            return 0;
        }
        return A1(i, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean T0() {
        boolean z;
        if (!(this.o == 1073741824 || this.n == 1073741824)) {
            int y = y();
            int i = 0;
            while (true) {
                if (i >= y) {
                    z = false;
                    break;
                }
                ViewGroup.LayoutParams layoutParams = x(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean V() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void V0(RecyclerView recyclerView, RecyclerView.w wVar, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.f1877a = i;
        W0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean X0() {
        return this.B == null && this.u == this.x;
    }

    public void Y0(RecyclerView.w wVar, int[] iArr) {
        int i;
        int l = wVar.f1891a != -1 ? this.t.l() : 0;
        if (this.s.f1821f == -1) {
            i = 0;
        } else {
            i = l;
            l = 0;
        }
        iArr[0] = l;
        iArr[1] = i;
    }

    public void Z0(RecyclerView.w wVar, c cVar, RecyclerView.l.c cVar2) {
        int i = cVar.f1819d;
        if (i >= 0 && i < wVar.b()) {
            ((m.b) cVar2).a(i, Math.max(0, cVar.f1822g));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.v.b
    public PointF a(int i) {
        if (y() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < Q(x(0))) {
            z = true;
        }
        if (z != this.w) {
            i2 = -1;
        }
        return this.r == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final int a1(RecyclerView.w wVar) {
        if (y() == 0) {
            return 0;
        }
        e1();
        return a.r.a.a(wVar, this.t, i1(!this.y, true), h1(!this.y, true), this, this.y);
    }

    public final int b1(RecyclerView.w wVar) {
        if (y() == 0) {
            return 0;
        }
        e1();
        return a.r.a.b(wVar, this.t, i1(!this.y, true), h1(!this.y, true), this, this.y, this.w);
    }

    public final int c1(RecyclerView.w wVar) {
        if (y() == 0) {
            return 0;
        }
        e1();
        return a.r.a.c(wVar, this.t, i1(!this.y, true), h1(!this.y, true), this, this.y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.B == null && (recyclerView = this.f1846b) != null) {
            recyclerView.i(str);
        }
    }

    public int d1(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.r == 1) ? 1 : Integer.MIN_VALUE : this.r == 0 ? 1 : Integer.MIN_VALUE : this.r == 1 ? -1 : Integer.MIN_VALUE : this.r == 0 ? -1 : Integer.MIN_VALUE : (this.r != 1 && t1()) ? -1 : 1 : (this.r != 1 && t1()) ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean e() {
        return this.r == 0;
    }

    public void e1() {
        if (this.s == null) {
            this.s = new c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean f() {
        return this.r == 1;
    }

    public int f1(RecyclerView.r rVar, c cVar, RecyclerView.w wVar, boolean z) {
        int i = cVar.f1818c;
        int i2 = cVar.f1822g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.f1822g = i2 + i;
            }
            w1(rVar, cVar);
        }
        int i3 = cVar.f1818c + cVar.h;
        b bVar = this.D;
        while (true) {
            if ((!cVar.l && i3 <= 0) || !cVar.b(wVar)) {
                break;
            }
            bVar.f1812a = 0;
            bVar.f1813b = false;
            bVar.f1814c = false;
            bVar.f1815d = false;
            u1(rVar, wVar, cVar, bVar);
            if (!bVar.f1813b) {
                int i4 = cVar.f1817b;
                int i5 = bVar.f1812a;
                cVar.f1817b = (cVar.f1821f * i5) + i4;
                if (!bVar.f1814c || cVar.k != null || !wVar.f1897g) {
                    cVar.f1818c -= i5;
                    i3 -= i5;
                }
                int i6 = cVar.f1822g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    cVar.f1822g = i7;
                    int i8 = cVar.f1818c;
                    if (i8 < 0) {
                        cVar.f1822g = i7 + i8;
                    }
                    w1(rVar, cVar);
                }
                if (z && bVar.f1815d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f1818c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void g0(RecyclerView recyclerView, RecyclerView.r rVar) {
        f0();
    }

    public final View g1(RecyclerView.r rVar, RecyclerView.w wVar) {
        return o1(rVar, wVar, 0, y(), wVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public View h0(View view, int i, RecyclerView.r rVar, RecyclerView.w wVar) {
        int d1;
        View view2;
        z1();
        if (y() == 0 || (d1 = d1(i)) == Integer.MIN_VALUE) {
            return null;
        }
        e1();
        D1(d1, (int) (this.t.l() * 0.33333334f), false, wVar);
        c cVar = this.s;
        cVar.f1822g = Integer.MIN_VALUE;
        cVar.f1816a = false;
        f1(rVar, cVar, wVar, true);
        if (d1 == -1) {
            if (this.w) {
                view2 = m1(y() - 1, -1);
            } else {
                view2 = m1(0, y());
            }
        } else if (this.w) {
            view2 = m1(0, y());
        } else {
            view2 = m1(y() - 1, -1);
        }
        View s1 = d1 == -1 ? s1() : r1();
        if (!s1.hasFocusable()) {
            return view2;
        }
        if (view2 == null) {
            return null;
        }
        return s1;
    }

    public View h1(boolean z, boolean z2) {
        int y;
        int i;
        if (this.w) {
            y = 0;
            i = y();
        } else {
            y = y() - 1;
            i = -1;
        }
        return n1(y, i, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void i(int i, int i2, RecyclerView.w wVar, RecyclerView.l.c cVar) {
        if (this.r != 0) {
            i = i2;
        }
        if (y() != 0 && i != 0) {
            e1();
            D1(i > 0 ? 1 : -1, Math.abs(i), true, wVar);
            Z0(wVar, this.s, cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void i0(AccessibilityEvent accessibilityEvent) {
        RecyclerView.r rVar = this.f1846b.f1827c;
        j0(accessibilityEvent);
        if (y() > 0) {
            accessibilityEvent.setFromIndex(j1());
            accessibilityEvent.setToIndex(l1());
        }
    }

    public View i1(boolean z, boolean z2) {
        int i;
        int y;
        if (this.w) {
            i = y() - 1;
            y = -1;
        } else {
            i = 0;
            y = y();
        }
        return n1(i, y, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void j(int i, RecyclerView.l.c cVar) {
        boolean z;
        int i2;
        d dVar = this.B;
        int i3 = -1;
        if (dVar == null || !dVar.f()) {
            z1();
            z = this.w;
            i2 = this.z;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            d dVar2 = this.B;
            z = dVar2.f1825d;
            i2 = dVar2.f1823b;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.E && i2 >= 0 && i2 < i; i4++) {
            ((m.b) cVar).a(i2, 0);
            i2 += i3;
        }
    }

    public int j1() {
        View n1 = n1(0, y(), false, true);
        if (n1 == null) {
            return -1;
        }
        return Q(n1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int k(RecyclerView.w wVar) {
        return a1(wVar);
    }

    public final View k1(RecyclerView.r rVar, RecyclerView.w wVar) {
        return o1(rVar, wVar, y() - 1, -1, wVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int l(RecyclerView.w wVar) {
        return b1(wVar);
    }

    public int l1() {
        View n1 = n1(y() - 1, -1, false, true);
        if (n1 == null) {
            return -1;
        }
        return Q(n1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int m(RecyclerView.w wVar) {
        return c1(wVar);
    }

    public View m1(int i, int i2) {
        int i3;
        int i4;
        e1();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return x(i);
        }
        if (this.t.e(x(i)) < this.t.k()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = 4097;
        }
        return (this.r == 0 ? this.f1849e : this.f1850f).a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int n(RecyclerView.w wVar) {
        return a1(wVar);
    }

    public View n1(int i, int i2, boolean z, boolean z2) {
        e1();
        int i3 = 320;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return (this.r == 0 ? this.f1849e : this.f1850f).a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int o(RecyclerView.w wVar) {
        return b1(wVar);
    }

    public View o1(RecyclerView.r rVar, RecyclerView.w wVar, int i, int i2, int i3) {
        e1();
        int k = this.t.k();
        int g2 = this.t.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View x = x(i);
            int Q = Q(x);
            if (Q >= 0 && Q < i3) {
                if (((RecyclerView.m) x.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = x;
                    }
                } else if (this.t.e(x) < g2 && this.t.b(x) >= k) {
                    return x;
                } else {
                    if (view == null) {
                        view = x;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int p(RecyclerView.w wVar) {
        return c1(wVar);
    }

    public final int p1(int i, RecyclerView.r rVar, RecyclerView.w wVar, boolean z) {
        int g2;
        int g3 = this.t.g() - i;
        if (g3 <= 0) {
            return 0;
        }
        int i2 = -A1(-g3, rVar, wVar);
        int i3 = i + i2;
        if (!z || (g2 = this.t.g() - i3) <= 0) {
            return i2;
        }
        this.t.p(g2);
        return g2 + i2;
    }

    public final int q1(int i, RecyclerView.r rVar, RecyclerView.w wVar, boolean z) {
        int k;
        int k2 = i - this.t.k();
        if (k2 <= 0) {
            return 0;
        }
        int i2 = -A1(k2, rVar, wVar);
        int i3 = i + i2;
        if (!z || (k = i3 - this.t.k()) <= 0) {
            return i2;
        }
        this.t.p(-k);
        return i2 - k;
    }

    public final View r1() {
        return x(this.w ? 0 : y() - 1);
    }

    public final View s1() {
        return x(this.w ? y() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public View t(int i) {
        int y = y();
        if (y == 0) {
            return null;
        }
        int Q = i - Q(x(0));
        if (Q >= 0 && Q < y) {
            View x = x(Q);
            if (Q(x) == i) {
                return x;
            }
        }
        return super.t(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0175  */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t0(androidx.recyclerview.widget.RecyclerView.r r17, androidx.recyclerview.widget.RecyclerView.w r18) {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.t0(androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.RecyclerView$w):void");
    }

    public boolean t1() {
        return J() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m u() {
        return new RecyclerView.m(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void u0(RecyclerView.w wVar) {
        this.B = null;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.C.d();
    }

    public void u1(RecyclerView.r rVar, RecyclerView.w wVar, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View c2 = cVar.c(rVar);
        if (c2 == null) {
            bVar.f1813b = true;
            return;
        }
        RecyclerView.m mVar = (RecyclerView.m) c2.getLayoutParams();
        if (cVar.k == null) {
            if (this.w == (cVar.f1821f == -1)) {
                c(c2, -1, false);
            } else {
                c(c2, 0, false);
            }
        } else {
            if (this.w == (cVar.f1821f == -1)) {
                c(c2, -1, true);
            } else {
                c(c2, 0, true);
            }
        }
        RecyclerView.m mVar2 = (RecyclerView.m) c2.getLayoutParams();
        Rect L = this.f1846b.L(c2);
        int z = RecyclerView.l.z(this.p, this.n, O() + N() + ((ViewGroup.MarginLayoutParams) mVar2).leftMargin + ((ViewGroup.MarginLayoutParams) mVar2).rightMargin + L.left + L.right + 0, ((ViewGroup.MarginLayoutParams) mVar2).width, e());
        int z2 = RecyclerView.l.z(this.q, this.o, M() + P() + ((ViewGroup.MarginLayoutParams) mVar2).topMargin + ((ViewGroup.MarginLayoutParams) mVar2).bottomMargin + L.top + L.bottom + 0, ((ViewGroup.MarginLayoutParams) mVar2).height, f());
        if (S0(c2, z, z2, mVar2)) {
            c2.measure(z, z2);
        }
        bVar.f1812a = this.t.c(c2);
        if (this.r == 1) {
            if (t1()) {
                i5 = this.p - O();
                i4 = i5 - this.t.d(c2);
            } else {
                i4 = N();
                i5 = this.t.d(c2) + i4;
            }
            int i6 = cVar.f1821f;
            int i7 = cVar.f1817b;
            if (i6 == -1) {
                i3 = i7 - bVar.f1812a;
                i = i7;
                i2 = i5;
            } else {
                i = bVar.f1812a + i7;
                i3 = i7;
                i2 = i5;
            }
        } else {
            int P = P();
            int d2 = this.t.d(c2) + P;
            int i8 = cVar.f1821f;
            int i9 = cVar.f1817b;
            if (i8 == -1) {
                i4 = i9 - bVar.f1812a;
                i2 = i9;
                i3 = P;
                i = d2;
            } else {
                i2 = bVar.f1812a + i9;
                i3 = P;
                i = d2;
                i4 = i9;
            }
        }
        Z(c2, i4, i3, i2, i);
        if (mVar.c() || mVar.b()) {
            bVar.f1814c = true;
        }
        bVar.f1815d = c2.hasFocusable();
    }

    public void v1(RecyclerView.r rVar, RecyclerView.w wVar, a aVar, int i) {
    }

    public final void w1(RecyclerView.r rVar, c cVar) {
        if (cVar.f1816a && !cVar.l) {
            int i = cVar.f1822g;
            int i2 = cVar.i;
            if (cVar.f1821f == -1) {
                int y = y();
                if (i >= 0) {
                    int f2 = (this.t.f() - i) + i2;
                    if (this.w) {
                        for (int i3 = 0; i3 < y; i3++) {
                            View x = x(i3);
                            if (this.t.e(x) < f2 || this.t.o(x) < f2) {
                                x1(rVar, 0, i3);
                                return;
                            }
                        }
                        return;
                    }
                    int i4 = y - 1;
                    for (int i5 = i4; i5 >= 0; i5--) {
                        View x2 = x(i5);
                        if (this.t.e(x2) < f2 || this.t.o(x2) < f2) {
                            x1(rVar, i4, i5);
                            return;
                        }
                    }
                }
            } else if (i >= 0) {
                int i6 = i - i2;
                int y2 = y();
                if (this.w) {
                    int i7 = y2 - 1;
                    for (int i8 = i7; i8 >= 0; i8--) {
                        View x3 = x(i8);
                        if (this.t.b(x3) > i6 || this.t.n(x3) > i6) {
                            x1(rVar, i7, i8);
                            return;
                        }
                    }
                    return;
                }
                for (int i9 = 0; i9 < y2; i9++) {
                    View x4 = x(i9);
                    if (this.t.b(x4) > i6 || this.t.n(x4) > i6) {
                        x1(rVar, 0, i9);
                        return;
                    }
                }
            }
        }
    }

    public final void x1(RecyclerView.r rVar, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    G0(i3, rVar);
                }
                return;
            }
            while (i > i2) {
                G0(i, rVar);
                i--;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void y0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.B = (d) parcelable;
            J0();
        }
    }

    public boolean y1() {
        return this.t.i() == 0 && this.t.f() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public Parcelable z0() {
        d dVar = this.B;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (y() > 0) {
            e1();
            boolean z = this.u ^ this.w;
            dVar2.f1825d = z;
            if (z) {
                View r1 = r1();
                dVar2.f1824c = this.t.g() - this.t.b(r1);
                dVar2.f1823b = Q(r1);
            } else {
                View s1 = s1();
                dVar2.f1823b = Q(s1);
                dVar2.f1824c = this.t.e(s1) - this.t.k();
            }
        } else {
            dVar2.f1823b = -1;
        }
        return dVar2;
    }

    public final void z1() {
        this.w = (this.r == 1 || !t1()) ? this.v : !this.v;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.B = null;
        this.C = new a();
        this.D = new b();
        this.E = 2;
        this.F = new int[2];
        RecyclerView.l.d R = RecyclerView.l.R(context, attributeSet, i, i2);
        B1(R.f1854a);
        boolean z = R.f1856c;
        d(null);
        if (z != this.v) {
            this.v = z;
            J0();
        }
        C1(R.f1857d);
    }
}
