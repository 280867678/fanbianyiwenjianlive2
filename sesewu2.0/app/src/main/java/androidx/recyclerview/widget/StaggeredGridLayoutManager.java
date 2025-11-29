package androidx.recyclerview.widget;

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
import tencent.p148e1.C1685a;
import tencent.p180f1.AbstractC1819p;
import tencent.p180f1.GapWorker;
import tencent.p180f1.LayoutState;
import tencent.p180f1.LinearSmoothScroller;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC0169o implements RecyclerView.AbstractC0186z.AbstractC0188b {

    /* renamed from: a */
    public int f1067a;

    /* renamed from: b */
    public C0197f[] f1068b;

    /* renamed from: c */
    public AbstractC1819p f1069c;

    /* renamed from: d */
    public AbstractC1819p f1070d;

    /* renamed from: e */
    public int f1071e;

    /* renamed from: f */
    public int f1072f;

    /* renamed from: g */
    public final LayoutState f1073g;

    /* renamed from: h */
    public boolean f1074h;

    /* renamed from: i */
    public boolean f1075i;

    /* renamed from: j */
    public BitSet f1076j;

    /* renamed from: k */
    public int f1077k;

    /* renamed from: l */
    public int f1078l;

    /* renamed from: m */
    public C0192d f1079m;

    /* renamed from: n */
    public int f1080n;

    /* renamed from: o */
    public boolean f1081o;

    /* renamed from: p */
    public boolean f1082p;

    /* renamed from: q */
    public C0195e f1083q;

    /* renamed from: r */
    public int f1084r;

    /* renamed from: s */
    public final Rect f1085s;

    /* renamed from: t */
    public final C0190b f1086t;

    /* renamed from: u */
    public boolean f1087u;

    /* renamed from: v */
    public boolean f1088v;

    /* renamed from: w */
    public int[] f1089w;

    /* renamed from: x */
    public final Runnable f1090x;

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* loaded from: classes.dex */
    public class RunnableC0189a implements Runnable {
        public RunnableC0189a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m12200b();
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    /* loaded from: classes.dex */
    public class C0190b {

        /* renamed from: a */
        public int f1091a;

        /* renamed from: b */
        public int f1092b;

        /* renamed from: c */
        public boolean f1093c;

        /* renamed from: d */
        public boolean f1094d;

        /* renamed from: e */
        public boolean f1095e;

        /* renamed from: f */
        public int[] f1096f;

        public C0190b() {
            m12174b();
        }

        /* renamed from: a */
        public void m12175a() {
            this.f1092b = this.f1093c ? StaggeredGridLayoutManager.this.f1069c.mo8783g() : StaggeredGridLayoutManager.this.f1069c.mo8779k();
        }

        /* renamed from: b */
        public void m12174b() {
            this.f1091a = -1;
            this.f1092b = Integer.MIN_VALUE;
            this.f1093c = false;
            this.f1094d = false;
            this.f1095e = false;
            int[] iArr = this.f1096f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0191c extends RecyclerView.C0174p {

        /* renamed from: e */
        public C0197f f1097e;

        /* renamed from: f */
        public boolean f1098f;

        public C0191c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: d */
        public final int m12173d() {
            C0197f fVar = this.f1097e;
            if (fVar == null) {
                return -1;
            }
            return fVar.f1119e;
        }

        public C0191c(int i, int i2) {
            super(i, i2);
        }

        public C0191c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0191c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e */
    /* loaded from: classes.dex */
    public static class C0195e implements Parcelable {
        public static final Parcelable.Creator<C0195e> CREATOR = new C0196a();

        /* renamed from: a */
        public int f1105a;

        /* renamed from: b */
        public int f1106b;

        /* renamed from: c */
        public int f1107c;

        /* renamed from: d */
        public int[] f1108d;

        /* renamed from: e */
        public int f1109e;

        /* renamed from: f */
        public int[] f1110f;

        /* renamed from: g */
        public List<C0192d.C0193a> f1111g;

        /* renamed from: h */
        public boolean f1112h;

        /* renamed from: i */
        public boolean f1113i;

        /* renamed from: j */
        public boolean f1114j;

        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e$a */
        /* loaded from: classes.dex */
        public static class C0196a implements Parcelable.Creator<C0195e> {
            @Override // android.os.Parcelable.Creator
            public C0195e createFromParcel(Parcel parcel) {
                return new C0195e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0195e[] newArray(int i) {
                return new C0195e[i];
            }
        }

        public C0195e() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f1105a);
            parcel.writeInt(this.f1106b);
            parcel.writeInt(this.f1107c);
            if (this.f1107c > 0) {
                parcel.writeIntArray(this.f1108d);
            }
            parcel.writeInt(this.f1109e);
            if (this.f1109e > 0) {
                parcel.writeIntArray(this.f1110f);
            }
            parcel.writeInt(this.f1112h ? 1 : 0);
            parcel.writeInt(this.f1113i ? 1 : 0);
            parcel.writeInt(this.f1114j ? 1 : 0);
            parcel.writeList(this.f1111g);
        }

        public C0195e(Parcel parcel) {
            this.f1105a = parcel.readInt();
            this.f1106b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f1107c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f1108d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f1109e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f1110f = iArr2;
                parcel.readIntArray(iArr2);
            }
            boolean z = false;
            this.f1112h = parcel.readInt() == 1;
            this.f1113i = parcel.readInt() == 1;
            this.f1114j = parcel.readInt() == 1 ? true : z;
            this.f1111g = parcel.readArrayList(C0192d.C0193a.class.getClassLoader());
        }

        public C0195e(C0195e eVar) {
            this.f1107c = eVar.f1107c;
            this.f1105a = eVar.f1105a;
            this.f1106b = eVar.f1106b;
            this.f1108d = eVar.f1108d;
            this.f1109e = eVar.f1109e;
            this.f1110f = eVar.f1110f;
            this.f1112h = eVar.f1112h;
            this.f1113i = eVar.f1113i;
            this.f1114j = eVar.f1114j;
            this.f1111g = eVar.f1111g;
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$f */
    /* loaded from: classes.dex */
    public class C0197f {

        /* renamed from: a */
        public ArrayList<View> f1115a = new ArrayList<>();

        /* renamed from: b */
        public int f1116b = Integer.MIN_VALUE;

        /* renamed from: c */
        public int f1117c = Integer.MIN_VALUE;

        /* renamed from: d */
        public int f1118d = 0;

        /* renamed from: e */
        public final int f1119e;

        public C0197f(int i) {
            this.f1119e = i;
        }

        /* renamed from: a */
        public void m12163a(View view) {
            C0191c k = m12153k(view);
            k.f1097e = this;
            this.f1115a.add(view);
            this.f1117c = Integer.MIN_VALUE;
            if (this.f1115a.size() == 1) {
                this.f1116b = Integer.MIN_VALUE;
            }
            if (k.m12221c() || k.m12222b()) {
                this.f1118d = StaggeredGridLayoutManager.this.f1069c.mo8787c(view) + this.f1118d;
            }
        }

        /* renamed from: b */
        public void m12162b() {
            C0192d.C0193a f;
            ArrayList<View> arrayList = this.f1115a;
            View view = arrayList.get(arrayList.size() - 1);
            C0191c k = m12153k(view);
            this.f1117c = StaggeredGridLayoutManager.this.f1069c.mo8788b(view);
            if (k.f1098f && (f = StaggeredGridLayoutManager.this.f1079m.m12167f(k.m12223a())) != null && f.f1102b == 1) {
                int i = this.f1117c;
                int i2 = this.f1119e;
                int[] iArr = f.f1103c;
                this.f1117c = i + (iArr == null ? 0 : iArr[i2]);
            }
        }

        /* renamed from: c */
        public void m12161c() {
            C0192d.C0193a f;
            int i = 0;
            View view = this.f1115a.get(0);
            C0191c k = m12153k(view);
            this.f1116b = StaggeredGridLayoutManager.this.f1069c.mo8785e(view);
            if (k.f1098f && (f = StaggeredGridLayoutManager.this.f1079m.m12167f(k.m12223a())) != null && f.f1102b == -1) {
                int i2 = this.f1116b;
                int i3 = this.f1119e;
                int[] iArr = f.f1103c;
                if (iArr != null) {
                    i = iArr[i3];
                }
                this.f1116b = i2 - i;
            }
        }

        /* renamed from: d */
        public void m12160d() {
            this.f1115a.clear();
            this.f1116b = Integer.MIN_VALUE;
            this.f1117c = Integer.MIN_VALUE;
            this.f1118d = 0;
        }

        /* renamed from: e */
        public int m12159e() {
            if (StaggeredGridLayoutManager.this.f1074h) {
                return m12156h(this.f1115a.size() - 1, -1, true);
            }
            return m12156h(0, this.f1115a.size(), true);
        }

        /* renamed from: f */
        public int m12158f() {
            if (StaggeredGridLayoutManager.this.f1074h) {
                return m12156h(0, this.f1115a.size(), true);
            }
            return m12156h(this.f1115a.size() - 1, -1, true);
        }

        /* renamed from: g */
        public int m12157g(int i, int i2, boolean z, boolean z2, boolean z3) {
            int k = StaggeredGridLayoutManager.this.f1069c.mo8779k();
            int g = StaggeredGridLayoutManager.this.f1069c.mo8783g();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f1115a.get(i);
                int e = StaggeredGridLayoutManager.this.f1069c.mo8785e(view);
                int b = StaggeredGridLayoutManager.this.f1069c.mo8788b(view);
                boolean z4 = false;
                boolean z5 = !z3 ? e < g : e <= g;
                if (!z3 ? b > k : b >= k) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (e < k || b > g) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else if (e >= k && b <= g) {
                        return StaggeredGridLayoutManager.this.getPosition(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* renamed from: h */
        public int m12156h(int i, int i2, boolean z) {
            return m12157g(i, i2, false, false, z);
        }

        /* renamed from: i */
        public int m12155i(int i) {
            int i2 = this.f1117c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f1115a.size() == 0) {
                return i;
            }
            m12162b();
            return this.f1117c;
        }

        /* renamed from: j */
        public View m12154j(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f1115a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f1115a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f1074h && staggeredGridLayoutManager.getPosition(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f1074h && staggeredGridLayoutManager2.getPosition(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f1115a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f1115a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f1074h && staggeredGridLayoutManager3.getPosition(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f1074h && staggeredGridLayoutManager4.getPosition(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        /* renamed from: k */
        public C0191c m12153k(View view) {
            return (C0191c) view.getLayoutParams();
        }

        /* renamed from: l */
        public int m12152l(int i) {
            int i2 = this.f1116b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f1115a.size() == 0) {
                return i;
            }
            m12161c();
            return this.f1116b;
        }

        /* renamed from: m */
        public void m12151m() {
            int size = this.f1115a.size();
            View remove = this.f1115a.remove(size - 1);
            C0191c k = m12153k(remove);
            k.f1097e = null;
            if (k.m12221c() || k.m12222b()) {
                this.f1118d -= StaggeredGridLayoutManager.this.f1069c.mo8787c(remove);
            }
            if (size == 1) {
                this.f1116b = Integer.MIN_VALUE;
            }
            this.f1117c = Integer.MIN_VALUE;
        }

        /* renamed from: n */
        public void m12150n() {
            View remove = this.f1115a.remove(0);
            C0191c k = m12153k(remove);
            k.f1097e = null;
            if (this.f1115a.size() == 0) {
                this.f1117c = Integer.MIN_VALUE;
            }
            if (k.m12221c() || k.m12222b()) {
                this.f1118d -= StaggeredGridLayoutManager.this.f1069c.mo8787c(remove);
            }
            this.f1116b = Integer.MIN_VALUE;
        }

        /* renamed from: o */
        public void m12149o(View view) {
            C0191c k = m12153k(view);
            k.f1097e = this;
            this.f1115a.add(0, view);
            this.f1116b = Integer.MIN_VALUE;
            if (this.f1115a.size() == 1) {
                this.f1117c = Integer.MIN_VALUE;
            }
            if (k.m12221c() || k.m12222b()) {
                this.f1118d = StaggeredGridLayoutManager.this.f1069c.mo8787c(view) + this.f1118d;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1067a = -1;
        this.f1074h = false;
        this.f1075i = false;
        this.f1077k = -1;
        this.f1078l = Integer.MIN_VALUE;
        this.f1079m = new C0192d();
        this.f1080n = 2;
        this.f1085s = new Rect();
        this.f1086t = new C0190b();
        this.f1087u = false;
        this.f1088v = true;
        this.f1090x = new RunnableC0189a();
        RecyclerView.AbstractC0169o.C0173d properties = RecyclerView.AbstractC0169o.getProperties(context, attributeSet, i, i2);
        int i3 = properties.f1038a;
        if (i3 == 0 || i3 == 1) {
            assertNotInLayoutOrScroll(null);
            if (i3 != this.f1071e) {
                this.f1071e = i3;
                AbstractC1819p pVar = this.f1069c;
                this.f1069c = this.f1070d;
                this.f1070d = pVar;
                requestLayout();
            }
            m12180v(properties.f1039b);
            boolean z = properties.f1040c;
            assertNotInLayoutOrScroll(null);
            C0195e eVar = this.f1083q;
            if (!(eVar == null || eVar.f1112h == z)) {
                eVar.f1112h = z;
            }
            this.f1074h = z;
            requestLayout();
            this.f1073g = new LayoutState();
            this.f1069c = AbstractC1819p.m8789a(this, this.f1071e);
            this.f1070d = AbstractC1819p.m8789a(this, 1 - this.f1071e);
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    /* renamed from: a */
    public final int m12201a(int i) {
        if (getChildCount() == 0) {
            return this.f1075i ? 1 : -1;
        }
        return (i < m12194h()) != this.f1075i ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f1083q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* renamed from: b */
    public boolean m12200b() {
        int i;
        int i2;
        if (getChildCount() == 0 || this.f1080n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f1075i) {
            i2 = m12193i();
            i = m12194h();
        } else {
            i2 = m12194h();
            i = m12193i();
        }
        if (i2 == 0 && m12189m() != null) {
            this.f1079m.m12171b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        } else if (!this.f1087u) {
            return false;
        } else {
            int i3 = this.f1075i ? -1 : 1;
            int i4 = i + 1;
            C0192d.C0193a e = this.f1079m.m12168e(i2, i4, i3, true);
            if (e == null) {
                this.f1087u = false;
                this.f1079m.m12169d(i4);
                return false;
            }
            C0192d.C0193a e2 = this.f1079m.m12168e(i2, e.f1101a, i3 * (-1), true);
            if (e2 == null) {
                this.f1079m.m12169d(e.f1101a);
            } else {
                this.f1079m.m12169d(e2.f1101a + 1);
            }
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0370  */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v83, types: [int] */
    /* JADX WARN: Type inference failed for: r1v85, types: [int] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m12199c(androidx.recyclerview.widget.RecyclerView.C0181v r19, tencent.p180f1.LayoutState r20, androidx.recyclerview.widget.RecyclerView.C0149a0 r21) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m12199c(androidx.recyclerview.widget.RecyclerView$v, tencent.f1.k, androidx.recyclerview.widget.RecyclerView$a0):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean canScrollHorizontally() {
        return this.f1071e == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean canScrollVertically() {
        return this.f1071e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean checkLayoutParams(RecyclerView.C0174p pVar) {
        return pVar instanceof C0191c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.C0149a0 a0Var, RecyclerView.AbstractC0169o.AbstractC0172c cVar) {
        int i3;
        int i4;
        if (this.f1071e != 0) {
            i = i2;
        }
        if (!(getChildCount() == 0 || i == 0)) {
            m12185q(i, a0Var);
            int[] iArr = this.f1089w;
            if (iArr == null || iArr.length < this.f1067a) {
                this.f1089w = new int[this.f1067a];
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.f1067a; i6++) {
                LayoutState kVar = this.f1073g;
                if (kVar.f8712d == -1) {
                    i4 = kVar.f8714f;
                    i3 = this.f1068b[i6].m12152l(i4);
                } else {
                    i4 = this.f1068b[i6].m12155i(kVar.f8715g);
                    i3 = this.f1073g.f8715g;
                }
                int i7 = i4 - i3;
                if (i7 >= 0) {
                    this.f1089w[i5] = i7;
                    i5++;
                }
            }
            Arrays.sort(this.f1089w, 0, i5);
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = this.f1073g.f8711c;
                if (i9 >= 0 && i9 < a0Var.m12246b()) {
                    ((GapWorker.C1815b) cVar).m8792a(this.f1073g.f8711c, this.f1089w[i8]);
                    LayoutState kVar2 = this.f1073g;
                    kVar2.f8711c += kVar2.f8712d;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeHorizontalScrollExtent(RecyclerView.C0149a0 a0Var) {
        return computeScrollExtent(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeHorizontalScrollOffset(RecyclerView.C0149a0 a0Var) {
        return computeScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeHorizontalScrollRange(RecyclerView.C0149a0 a0Var) {
        return computeScrollRange(a0Var);
    }

    public final int computeScrollExtent(RecyclerView.C0149a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C1685a.m8975a(a0Var, this.f1069c, m12197e(!this.f1088v), m12198d(!this.f1088v), this, this.f1088v);
    }

    public final int computeScrollOffset(RecyclerView.C0149a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C1685a.m8974b(a0Var, this.f1069c, m12197e(!this.f1088v), m12198d(!this.f1088v), this, this.f1088v, this.f1075i);
    }

    public final int computeScrollRange(RecyclerView.C0149a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C1685a.m8973c(a0Var, this.f1069c, m12197e(!this.f1088v), m12198d(!this.f1088v), this, this.f1088v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0186z.AbstractC0188b
    public PointF computeScrollVectorForPosition(int i) {
        int a = m12201a(i);
        PointF pointF = new PointF();
        if (a == 0) {
            return null;
        }
        if (this.f1071e == 0) {
            pointF.x = a;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = a;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeVerticalScrollExtent(RecyclerView.C0149a0 a0Var) {
        return computeScrollExtent(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeVerticalScrollOffset(RecyclerView.C0149a0 a0Var) {
        return computeScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeVerticalScrollRange(RecyclerView.C0149a0 a0Var) {
        return computeScrollRange(a0Var);
    }

    /* renamed from: d */
    public View m12198d(boolean z) {
        int k = this.f1069c.mo8779k();
        int g = this.f1069c.mo8783g();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int e = this.f1069c.mo8785e(childAt);
            int b = this.f1069c.mo8788b(childAt);
            if (b > k && e < g) {
                if (b <= g || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: e */
    public View m12197e(boolean z) {
        int k = this.f1069c.mo8779k();
        int g = this.f1069c.mo8783g();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int e = this.f1069c.mo8785e(childAt);
            if (this.f1069c.mo8788b(childAt) > k && e < g) {
                if (e >= k || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: f */
    public final void m12196f(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, boolean z) {
        int g;
        int j = m12192j(Integer.MIN_VALUE);
        if (j != Integer.MIN_VALUE && (g = this.f1069c.mo8783g() - j) > 0) {
            int i = g - (-scrollBy(-g, vVar, a0Var));
            if (z && i > 0) {
                this.f1069c.mo8774p(i);
            }
        }
    }

    /* renamed from: g */
    public final void m12195g(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, boolean z) {
        int k;
        int k2 = m12191k(Integer.MAX_VALUE);
        if (k2 != Integer.MAX_VALUE && (k = k2 - this.f1069c.mo8779k()) > 0) {
            int scrollBy = k - scrollBy(k, vVar, a0Var);
            if (z && scrollBy > 0) {
                this.f1069c.mo8774p(-scrollBy);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public RecyclerView.C0174p generateDefaultLayoutParams() {
        if (this.f1071e == 0) {
            return new C0191c(-2, -1);
        }
        return new C0191c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public RecyclerView.C0174p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C0191c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int getColumnCountForAccessibility(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (this.f1071e == 1) {
            return this.f1067a;
        }
        return super.getColumnCountForAccessibility(vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int getRowCountForAccessibility(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (this.f1071e == 0) {
            return this.f1067a;
        }
        return super.getRowCountForAccessibility(vVar, a0Var);
    }

    /* renamed from: h */
    public int m12194h() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* renamed from: i */
    public int m12193i() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean isAutoMeasureEnabled() {
        return this.f1080n != 0;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: j */
    public final int m12192j(int i) {
        int i2 = this.f1068b[0].m12155i(i);
        for (int i3 = 1; i3 < this.f1067a; i3++) {
            int i4 = this.f1068b[i3].m12155i(i);
            if (i4 > i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    /* renamed from: k */
    public final int m12191k(int i) {
        int l = this.f1068b[0].m12152l(i);
        for (int i2 = 1; i2 < this.f1067a; i2++) {
            int l2 = this.f1068b[i2].m12152l(i);
            if (l2 < l) {
                l = l2;
            }
        }
        return l;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12190l(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f1075i
            if (r0 == 0) goto L9
            int r0 = r6.m12193i()
            goto Ld
        L9:
            int r0 = r6.m12194h()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1a
            if (r7 >= r8) goto L16
            int r2 = r8 + 1
            goto L1c
        L16:
            int r2 = r7 + 1
            r3 = r8
            goto L1d
        L1a:
            int r2 = r7 + r8
        L1c:
            r3 = r7
        L1d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r4 = r6.f1079m
            r4.m12166g(r3)
            r4 = 1
            if (r9 == r4) goto L3c
            r5 = 2
            if (r9 == r5) goto L36
            if (r9 == r1) goto L2b
            goto L41
        L2b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.f1079m
            r9.m12164i(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r7 = r6.f1079m
            r7.m12165h(r8, r4)
            goto L41
        L36:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.f1079m
            r9.m12164i(r7, r8)
            goto L41
        L3c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.f1079m
            r9.m12165h(r7, r8)
        L41:
            if (r2 > r0) goto L44
            return
        L44:
            boolean r7 = r6.f1075i
            if (r7 == 0) goto L4d
            int r7 = r6.m12194h()
            goto L51
        L4d:
            int r7 = r6.m12193i()
        L51:
            if (r3 > r7) goto L56
            r6.requestLayout()
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m12190l(int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c1, code lost:
        if (r11 == r12) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d3, code lost:
        if (r11 == r12) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d7, code lost:
        r11 = false;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m12189m() {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m12189m():android.view.View");
    }

    /* renamed from: n */
    public final void m12188n(View view, int i, int i2, boolean z) {
        boolean z2;
        calculateItemDecorationsForChild(view, this.f1085s);
        C0191c cVar = (C0191c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f1085s;
        int z3 = m12176z(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f1085s;
        int z4 = m12176z(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z) {
            z2 = shouldReMeasureChild(view, z3, z4, cVar);
        } else {
            z2 = shouldMeasureChild(view, z3, z4, cVar);
        }
        if (z2) {
            view.measure(z3, z4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:238:0x041e, code lost:
        if (m12200b() != false) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b9  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12187o(androidx.recyclerview.widget.RecyclerView.C0181v r12, androidx.recyclerview.widget.RecyclerView.C0149a0 r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m12187o(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.f1067a; i2++) {
            C0197f fVar = this.f1068b[i2];
            int i3 = fVar.f1116b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.f1116b = i3 + i;
            }
            int i4 = fVar.f1117c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.f1117c = i4 + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.f1067a; i2++) {
            C0197f fVar = this.f1068b[i2];
            int i3 = fVar.f1116b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.f1116b = i3 + i;
            }
            int i4 = fVar.f1117c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.f1117c = i4 + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C0181v vVar) {
        super.onDetachedFromWindow(recyclerView, vVar);
        removeCallbacks(this.f1090x);
        for (int i = 0; i < this.f1067a; i++) {
            this.f1068b[i].m12160d();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003b, code lost:
        if (r9.f1071e == 1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0041, code lost:
        if (r9.f1071e == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x004d, code lost:
        if (isLayoutRTL() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0059, code lost:
        if (isLayoutRTL() == false) goto L28;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r10, int r11, androidx.recyclerview.widget.RecyclerView.C0181v r12, androidx.recyclerview.widget.RecyclerView.C0149a0 r13) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View e = m12197e(false);
            View d = m12198d(false);
            if (e != null && d != null) {
                int position = getPosition(e);
                int position2 = getPosition(d);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                    return;
                }
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, View view, AccessibilityNodeInfoCompat bVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0191c)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, bVar);
            return;
        }
        C0191c cVar = (C0191c) layoutParams;
        int i = 1;
        if (this.f1071e == 0) {
            int d = cVar.m12173d();
            if (cVar.f1098f) {
                i = this.f1067a;
            }
            bVar.m5040t(AccessibilityNodeInfoCompat.C4259c.m5035a(d, i, -1, -1, false, false));
            return;
        }
        int d2 = cVar.m12173d();
        if (cVar.f1098f) {
            i = this.f1067a;
        }
        bVar.m5040t(AccessibilityNodeInfoCompat.C4259c.m5035a(-1, -1, d2, i, false, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        m12190l(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f1079m.m12171b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        m12190l(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        m12190l(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        m12190l(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onLayoutChildren(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        m12187o(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onLayoutCompleted(RecyclerView.C0149a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.f1077k = -1;
        this.f1078l = Integer.MIN_VALUE;
        this.f1083q = null;
        this.f1086t.m12174b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof C0195e) {
            this.f1083q = (C0195e) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public Parcelable onSaveInstanceState() {
        int i;
        int i2;
        int[] iArr;
        C0195e eVar = this.f1083q;
        if (eVar != null) {
            return new C0195e(eVar);
        }
        C0195e eVar2 = new C0195e();
        eVar2.f1112h = this.f1074h;
        eVar2.f1113i = this.f1081o;
        eVar2.f1114j = this.f1082p;
        C0192d dVar = this.f1079m;
        if (dVar == null || (iArr = dVar.f1099a) == null) {
            eVar2.f1109e = 0;
        } else {
            eVar2.f1110f = iArr;
            eVar2.f1109e = iArr.length;
            eVar2.f1111g = dVar.f1100b;
        }
        int i3 = -1;
        if (getChildCount() > 0) {
            eVar2.f1105a = this.f1081o ? m12193i() : m12194h();
            View d = this.f1075i ? m12198d(true) : m12197e(true);
            if (d != null) {
                i3 = getPosition(d);
            }
            eVar2.f1106b = i3;
            int i4 = this.f1067a;
            eVar2.f1107c = i4;
            eVar2.f1108d = new int[i4];
            for (int i5 = 0; i5 < this.f1067a; i5++) {
                if (this.f1081o) {
                    i = this.f1068b[i5].m12155i(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i2 = this.f1069c.mo8783g();
                        i -= i2;
                        eVar2.f1108d[i5] = i;
                    } else {
                        eVar2.f1108d[i5] = i;
                    }
                } else {
                    i = this.f1068b[i5].m12152l(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i2 = this.f1069c.mo8779k();
                        i -= i2;
                        eVar2.f1108d[i5] = i;
                    } else {
                        eVar2.f1108d[i5] = i;
                    }
                }
            }
        } else {
            eVar2.f1105a = -1;
            eVar2.f1106b = -1;
            eVar2.f1107c = 0;
        }
        return eVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            m12200b();
        }
    }

    /* renamed from: p */
    public final boolean m12186p(int i) {
        if (this.f1071e == 0) {
            return (i == -1) != this.f1075i;
        }
        return ((i == -1) == this.f1075i) == isLayoutRTL();
    }

    /* renamed from: q */
    public void m12185q(int i, RecyclerView.C0149a0 a0Var) {
        int i2;
        int i3;
        if (i > 0) {
            i3 = m12193i();
            i2 = 1;
        } else {
            i2 = -1;
            i3 = m12194h();
        }
        this.f1073g.f8709a = true;
        m12178x(i3, a0Var);
        m12181u(i2);
        LayoutState kVar = this.f1073g;
        kVar.f8711c = i3 + kVar.f8712d;
        kVar.f8710b = Math.abs(i);
    }

    /* renamed from: r */
    public final void m12184r(RecyclerView.C0181v vVar, LayoutState kVar) {
        int i;
        int i2;
        if (kVar.f8709a && !kVar.f8717i) {
            if (kVar.f8710b != 0) {
                int i3 = 1;
                if (kVar.f8713e == -1) {
                    int i4 = kVar.f8714f;
                    int l = this.f1068b[0].m12152l(i4);
                    while (i3 < this.f1067a) {
                        int l2 = this.f1068b[i3].m12152l(i4);
                        if (l2 > l) {
                            l = l2;
                        }
                        i3++;
                    }
                    int i5 = i4 - l;
                    if (i5 < 0) {
                        i2 = kVar.f8715g;
                    } else {
                        i2 = kVar.f8715g - Math.min(i5, kVar.f8710b);
                    }
                    m12183s(vVar, i2);
                    return;
                }
                int i6 = kVar.f8715g;
                int i7 = this.f1068b[0].m12155i(i6);
                while (i3 < this.f1067a) {
                    int i8 = this.f1068b[i3].m12155i(i6);
                    if (i8 < i7) {
                        i7 = i8;
                    }
                    i3++;
                }
                int i9 = i7 - kVar.f8715g;
                if (i9 < 0) {
                    i = kVar.f8714f;
                } else {
                    i = Math.min(i9, kVar.f8710b) + kVar.f8714f;
                }
                m12182t(vVar, i);
            } else if (kVar.f8713e == -1) {
                m12183s(vVar, kVar.f8715g);
            } else {
                m12182t(vVar, kVar.f8714f);
            }
        }
    }

    public final void resolveShouldLayoutReverse() {
        if (this.f1071e == 1 || !isLayoutRTL()) {
            this.f1075i = this.f1074h;
        } else {
            this.f1075i = !this.f1074h;
        }
    }

    /* renamed from: s */
    public final void m12183s(RecyclerView.C0181v vVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f1069c.mo8785e(childAt) >= i && this.f1069c.mo8775o(childAt) >= i) {
                C0191c cVar = (C0191c) childAt.getLayoutParams();
                if (cVar.f1098f) {
                    for (int i2 = 0; i2 < this.f1067a; i2++) {
                        if (this.f1068b[i2].f1115a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f1067a; i3++) {
                        this.f1068b[i3].m12151m();
                    }
                } else if (cVar.f1097e.f1115a.size() != 1) {
                    cVar.f1097e.m12151m();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, vVar);
            } else {
                return;
            }
        }
    }

    public int scrollBy(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m12185q(i, a0Var);
        int c = m12199c(vVar, this.f1073g, a0Var);
        if (this.f1073g.f8710b >= c) {
            i = i < 0 ? -c : c;
        }
        this.f1069c.mo8774p(-i);
        this.f1081o = this.f1075i;
        LayoutState kVar = this.f1073g;
        kVar.f8710b = 0;
        m12184r(vVar, kVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int scrollHorizontallyBy(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        return scrollBy(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void scrollToPosition(int i) {
        C0195e eVar = this.f1083q;
        if (!(eVar == null || eVar.f1105a == i)) {
            eVar.f1108d = null;
            eVar.f1107c = 0;
            eVar.f1105a = -1;
            eVar.f1106b = -1;
        }
        this.f1077k = i;
        this.f1078l = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int scrollVerticallyBy(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        return scrollBy(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f1071e == 1) {
            i4 = RecyclerView.AbstractC0169o.chooseSize(i2, rect.height() + paddingBottom, getMinimumHeight());
            i3 = RecyclerView.AbstractC0169o.chooseSize(i, (this.f1072f * this.f1067a) + paddingRight, getMinimumWidth());
        } else {
            i3 = RecyclerView.AbstractC0169o.chooseSize(i, rect.width() + paddingRight, getMinimumWidth());
            i4 = RecyclerView.AbstractC0169o.chooseSize(i2, (this.f1072f * this.f1067a) + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0149a0 a0Var, int i) {
        LinearSmoothScroller lVar = new LinearSmoothScroller(recyclerView.getContext());
        lVar.setTargetPosition(i);
        startSmoothScroll(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean supportsPredictiveItemAnimations() {
        return this.f1083q == null;
    }

    /* renamed from: t */
    public final void m12182t(RecyclerView.C0181v vVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f1069c.mo8788b(childAt) <= i && this.f1069c.mo8776n(childAt) <= i) {
                C0191c cVar = (C0191c) childAt.getLayoutParams();
                if (cVar.f1098f) {
                    for (int i2 = 0; i2 < this.f1067a; i2++) {
                        if (this.f1068b[i2].f1115a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f1067a; i3++) {
                        this.f1068b[i3].m12150n();
                    }
                } else if (cVar.f1097e.f1115a.size() != 1) {
                    cVar.f1097e.m12150n();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, vVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: u */
    public final void m12181u(int i) {
        LayoutState kVar = this.f1073g;
        kVar.f8713e = i;
        int i2 = 1;
        if (this.f1075i != (i == -1)) {
            i2 = -1;
        }
        kVar.f8712d = i2;
    }

    /* renamed from: v */
    public void m12180v(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.f1067a) {
            this.f1079m.m12171b();
            requestLayout();
            this.f1067a = i;
            this.f1076j = new BitSet(this.f1067a);
            this.f1068b = new C0197f[this.f1067a];
            for (int i2 = 0; i2 < this.f1067a; i2++) {
                this.f1068b[i2] = new C0197f(i2);
            }
            requestLayout();
        }
    }

    /* renamed from: w */
    public final void m12179w(int i, int i2) {
        for (int i3 = 0; i3 < this.f1067a; i3++) {
            if (!this.f1068b[i3].f1115a.isEmpty()) {
                m12177y(this.f1068b[i3], i, i2);
            }
        }
    }

    /* renamed from: x */
    public final void m12178x(int i, RecyclerView.C0149a0 a0Var) {
        int i2;
        int i3;
        int i4;
        LayoutState kVar = this.f1073g;
        boolean z = false;
        kVar.f8710b = 0;
        kVar.f8711c = i;
        if (!isSmoothScrolling() || (i4 = a0Var.f1010a) == -1) {
            i3 = 0;
            i2 = 0;
        } else {
            if (this.f1075i == (i4 < i)) {
                i3 = this.f1069c.mo8778l();
                i2 = 0;
            } else {
                i2 = this.f1069c.mo8778l();
                i3 = 0;
            }
        }
        if (getClipToPadding()) {
            this.f1073g.f8714f = this.f1069c.mo8779k() - i2;
            this.f1073g.f8715g = this.f1069c.mo8783g() + i3;
        } else {
            this.f1073g.f8715g = this.f1069c.mo8784f() + i3;
            this.f1073g.f8714f = -i2;
        }
        LayoutState kVar2 = this.f1073g;
        kVar2.f8716h = false;
        kVar2.f8709a = true;
        if (this.f1069c.mo8781i() == 0 && this.f1069c.mo8784f() == 0) {
            z = true;
        }
        kVar2.f8717i = z;
    }

    /* renamed from: y */
    public final void m12177y(C0197f fVar, int i, int i2) {
        int i3 = fVar.f1118d;
        if (i == -1) {
            int i4 = fVar.f1116b;
            if (i4 == Integer.MIN_VALUE) {
                fVar.m12161c();
                i4 = fVar.f1116b;
            }
            if (i4 + i3 <= i2) {
                this.f1076j.set(fVar.f1119e, false);
                return;
            }
            return;
        }
        int i5 = fVar.f1117c;
        if (i5 == Integer.MIN_VALUE) {
            fVar.m12162b();
            i5 = fVar.f1117c;
        }
        if (i5 - i3 >= i2) {
            this.f1076j.set(fVar.f1119e, false);
        }
    }

    /* renamed from: z */
    public final int m12176z(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public RecyclerView.C0174p generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0191c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0191c(layoutParams);
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C0192d {

        /* renamed from: a */
        public int[] f1099a;

        /* renamed from: b */
        public List<C0193a> f1100b;

        /* renamed from: a */
        public void m12172a(C0193a aVar) {
            if (this.f1100b == null) {
                this.f1100b = new ArrayList();
            }
            int size = this.f1100b.size();
            for (int i = 0; i < size; i++) {
                C0193a aVar2 = this.f1100b.get(i);
                if (aVar2.f1101a == aVar.f1101a) {
                    this.f1100b.remove(i);
                }
                if (aVar2.f1101a >= aVar.f1101a) {
                    this.f1100b.add(i, aVar);
                    return;
                }
            }
            this.f1100b.add(aVar);
        }

        /* renamed from: b */
        public void m12171b() {
            int[] iArr = this.f1099a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f1100b = null;
        }

        /* renamed from: c */
        public void m12170c(int i) {
            int[] iArr = this.f1099a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f1099a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int length = iArr.length;
                while (length <= i) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f1099a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f1099a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* renamed from: d */
        public int m12169d(int i) {
            List<C0193a> list = this.f1100b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f1100b.get(size).f1101a >= i) {
                        this.f1100b.remove(size);
                    }
                }
            }
            return m12166g(i);
        }

        /* renamed from: e */
        public C0193a m12168e(int i, int i2, int i3, boolean z) {
            List<C0193a> list = this.f1100b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0193a aVar = this.f1100b.get(i4);
                int i5 = aVar.f1101a;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || aVar.f1102b == i3 || (z && aVar.f1104d))) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: f */
        public C0193a m12167f(int i) {
            List<C0193a> list = this.f1100b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                C0193a aVar = this.f1100b.get(size);
                if (aVar.f1101a == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int m12166g(int r5) {
            /*
                r4 = this;
                int[] r0 = r4.f1099a
                r1 = -1
                if (r0 != 0) goto L6
                return r1
            L6:
                int r0 = r0.length
                if (r5 < r0) goto La
                return r1
            La:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r4.f1100b
                if (r0 != 0) goto L10
            Le:
                r0 = r1
                goto L46
            L10:
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r0 = r4.m12167f(r5)
                if (r0 == 0) goto L1b
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r2 = r4.f1100b
                r2.remove(r0)
            L1b:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r4.f1100b
                int r0 = r0.size()
                r2 = 0
            L22:
                if (r2 >= r0) goto L34
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r3 = r4.f1100b
                java.lang.Object r3 = r3.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.C0192d.C0193a) r3
                int r3 = r3.f1101a
                if (r3 < r5) goto L31
                goto L35
            L31:
                int r2 = r2 + 1
                goto L22
            L34:
                r2 = r1
            L35:
                if (r2 == r1) goto Le
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r4.f1100b
                java.lang.Object r0 = r0.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.C0192d.C0193a) r0
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r3 = r4.f1100b
                r3.remove(r2)
                int r0 = r0.f1101a
            L46:
                if (r0 != r1) goto L52
                int[] r0 = r4.f1099a
                int r2 = r0.length
                java.util.Arrays.fill(r0, r5, r2, r1)
                int[] r5 = r4.f1099a
                int r5 = r5.length
                return r5
            L52:
                int[] r2 = r4.f1099a
                int r0 = r0 + 1
                java.util.Arrays.fill(r2, r5, r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.C0192d.m12166g(int):int");
        }

        /* renamed from: h */
        public void m12165h(int i, int i2) {
            int[] iArr = this.f1099a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m12170c(i3);
                int[] iArr2 = this.f1099a;
                System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
                Arrays.fill(this.f1099a, i, i3, -1);
                List<C0193a> list = this.f1100b;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        C0193a aVar = this.f1100b.get(size);
                        int i4 = aVar.f1101a;
                        if (i4 >= i) {
                            aVar.f1101a = i4 + i2;
                        }
                    }
                }
            }
        }

        /* renamed from: i */
        public void m12164i(int i, int i2) {
            int[] iArr = this.f1099a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m12170c(i3);
                int[] iArr2 = this.f1099a;
                System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
                int[] iArr3 = this.f1099a;
                Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
                List<C0193a> list = this.f1100b;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        C0193a aVar = this.f1100b.get(size);
                        int i4 = aVar.f1101a;
                        if (i4 >= i) {
                            if (i4 < i3) {
                                this.f1100b.remove(size);
                            } else {
                                aVar.f1101a = i4 - i2;
                            }
                        }
                    }
                }
            }
        }

        @SuppressLint({"BanParcelableUsage"})
        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a */
        /* loaded from: classes.dex */
        public static class C0193a implements Parcelable {
            public static final Parcelable.Creator<C0193a> CREATOR = new C0194a();

            /* renamed from: a */
            public int f1101a;

            /* renamed from: b */
            public int f1102b;

            /* renamed from: c */
            public int[] f1103c;

            /* renamed from: d */
            public boolean f1104d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a */
            /* loaded from: classes.dex */
            public static class C0194a implements Parcelable.Creator<C0193a> {
                @Override // android.os.Parcelable.Creator
                public C0193a createFromParcel(Parcel parcel) {
                    return new C0193a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public C0193a[] newArray(int i) {
                    return new C0193a[i];
                }
            }

            public C0193a(Parcel parcel) {
                this.f1101a = parcel.readInt();
                this.f1102b = parcel.readInt();
                this.f1104d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f1103c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                StringBuilder T = outline.m3646T("FullSpanItem{mPosition=");
                T.append(this.f1101a);
                T.append(", mGapDir=");
                T.append(this.f1102b);
                T.append(", mHasUnwantedGapAfter=");
                T.append(this.f1104d);
                T.append(", mGapPerSpan=");
                T.append(Arrays.toString(this.f1103c));
                T.append('}');
                return T.toString();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f1101a);
                parcel.writeInt(this.f1102b);
                parcel.writeInt(this.f1104d ? 1 : 0);
                int[] iArr = this.f1103c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f1103c);
            }

            public C0193a() {
            }
        }
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.f1067a = -1;
        this.f1074h = false;
        this.f1075i = false;
        this.f1077k = -1;
        this.f1078l = Integer.MIN_VALUE;
        this.f1079m = new C0192d();
        this.f1080n = 2;
        this.f1085s = new Rect();
        this.f1086t = new C0190b();
        this.f1087u = false;
        this.f1088v = true;
        this.f1090x = new RunnableC0189a();
        this.f1071e = i2;
        m12180v(i);
        this.f1073g = new LayoutState();
        this.f1069c = AbstractC1819p.m8789a(this, this.f1071e);
        this.f1070d = AbstractC1819p.m8789a(this, 1 - this.f1071e);
    }
}
