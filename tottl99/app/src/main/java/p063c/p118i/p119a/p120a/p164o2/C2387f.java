package p063c.p118i.p119a.p120a.p164o2;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C2484r1;
import p063c.p118i.p119a.p120a.C2498t1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2403j;
import p063c.p118i.p119a.p120a.p164o2.C2383d;
import p063c.p118i.p119a.p120a.p164o2.C2407m;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2684i0;
import p063c.p118i.p182b.p184b.AbstractC2697l;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p063c.p118i.p182b.p186d.C2746c;

/* renamed from: c.i.a.a.o2.f */
/* loaded from: classes.dex */
public class C2387f extends AbstractC2403j {

    /* renamed from: d */
    private static final int[] f10240d = new int[0];

    /* renamed from: e */
    private static final AbstractC2684i0<Integer> f10241e = AbstractC2684i0.m13198a(C2382c.f10212a);

    /* renamed from: f */
    private static final AbstractC2684i0<Integer> f10242f = AbstractC2684i0.m13198a(C2381b.f10211a);

    /* renamed from: g */
    private final AbstractC2399h.AbstractC2401b f10243g;

    /* renamed from: h */
    private final AtomicReference<C2391d> f10244h;

    /* renamed from: c.i.a.a.o2.f$b */
    /* loaded from: classes.dex */
    public static final class C2389b implements Comparable<C2389b> {

        /* renamed from: a */
        public final boolean f10245a;

        /* renamed from: b */
        private final String f10246b;

        /* renamed from: c */
        private final C2391d f10247c;

        /* renamed from: d */
        private final boolean f10248d;

        /* renamed from: e */
        private final int f10249e;

        /* renamed from: f */
        private final int f10250f;

        /* renamed from: g */
        private final int f10251g;

        /* renamed from: h */
        private final int f10252h;

        /* renamed from: i */
        private final int f10253i;

        /* renamed from: j */
        private final boolean f10254j;

        /* renamed from: k */
        private final int f10255k;

        /* renamed from: l */
        private final int f10256l;

        /* renamed from: m */
        private final int f10257m;

        /* renamed from: n */
        private final int f10258n;

        public C2389b(C2503v0 c2503v0, C2391d c2391d, int i) {
            int i2;
            int i3;
            int i4;
            this.f10247c = c2391d;
            this.f10246b = C2387f.m11557A(c2503v0.f10653c);
            int i5 = 0;
            this.f10248d = C2387f.m11570u(i, false);
            int i6 = 0;
            while (true) {
                int size = c2391d.f10360c.size();
                i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                if (i6 >= size) {
                    i6 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    i3 = 0;
                    break;
                }
                i3 = C2387f.m11567q(c2503v0, c2391d.f10360c.get(i6), false);
                if (i3 > 0) {
                    break;
                }
                i6++;
            }
            this.f10250f = i6;
            this.f10249e = i3;
            this.f10251g = Integer.bitCount(c2503v0.f10655e & c2391d.f10361d);
            boolean z = true;
            this.f10254j = (c2503v0.f10654d & 1) != 0;
            int i7 = c2503v0.f10675y;
            this.f10255k = i7;
            this.f10256l = c2503v0.f10676z;
            int i8 = c2503v0.f10658h;
            this.f10257m = i8;
            if ((i8 != -1 && i8 > c2391d.f10290z) || (i7 != -1 && i7 > c2391d.f10289y)) {
                z = false;
            }
            this.f10245a = z;
            String[] m11955e0 = C2458p0.m11955e0();
            int i9 = 0;
            while (true) {
                if (i9 >= m11955e0.length) {
                    i9 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    i4 = 0;
                    break;
                }
                i4 = C2387f.m11567q(c2503v0, m11955e0[i9], false);
                if (i4 > 0) {
                    break;
                }
                i9++;
            }
            this.f10252h = i9;
            this.f10253i = i4;
            while (true) {
                if (i5 < c2391d.f10266G.size()) {
                    String str = c2503v0.f10662l;
                    if (str != null && str.equals(c2391d.f10266G.get(i5))) {
                        i2 = i5;
                        break;
                    }
                    i5++;
                } else {
                    break;
                }
            }
            this.f10258n = i2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2389b c2389b) {
            AbstractC2684i0 mo9629f = (!this.f10245a || !this.f10248d) ? C2387f.f10241e.mo9629f() : C2387f.f10241e;
            AbstractC2697l mo9691f = AbstractC2697l.m13251j().mo9692g(this.f10248d, c2389b.f10248d).mo9691f(Integer.valueOf(this.f10250f), Integer.valueOf(c2389b.f10250f), AbstractC2684i0.m13199c().mo9629f()).mo9689d(this.f10249e, c2389b.f10249e).mo9689d(this.f10251g, c2389b.f10251g).mo9692g(this.f10245a, c2389b.f10245a).mo9691f(Integer.valueOf(this.f10258n), Integer.valueOf(c2389b.f10258n), AbstractC2684i0.m13199c().mo9629f()).mo9691f(Integer.valueOf(this.f10257m), Integer.valueOf(c2389b.f10257m), this.f10247c.f10267H ? C2387f.f10241e.mo9629f() : C2387f.f10242f).mo9692g(this.f10254j, c2389b.f10254j).mo9691f(Integer.valueOf(this.f10252h), Integer.valueOf(c2389b.f10252h), AbstractC2684i0.m13199c().mo9629f()).mo9689d(this.f10253i, c2389b.f10253i).mo9691f(Integer.valueOf(this.f10255k), Integer.valueOf(c2389b.f10255k), mo9629f).mo9691f(Integer.valueOf(this.f10256l), Integer.valueOf(c2389b.f10256l), mo9629f);
            Integer valueOf = Integer.valueOf(this.f10257m);
            Integer valueOf2 = Integer.valueOf(c2389b.f10257m);
            if (!C2458p0.m11948b(this.f10246b, c2389b.f10246b)) {
                mo9629f = C2387f.f10242f;
            }
            return mo9691f.mo9691f(valueOf, valueOf2, mo9629f).mo9694i();
        }
    }

    /* renamed from: c.i.a.a.o2.f$c */
    /* loaded from: classes.dex */
    public static final class C2390c implements Comparable<C2390c> {

        /* renamed from: a */
        private final boolean f10259a;

        /* renamed from: b */
        private final boolean f10260b;

        public C2390c(C2503v0 c2503v0, int i) {
            this.f10259a = (c2503v0.f10654d & 1) == 0 ? false : true;
            this.f10260b = C2387f.m11570u(i, false);
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2390c c2390c) {
            return AbstractC2697l.m13251j().mo9692g(this.f10260b, c2390c.f10260b).mo9692g(this.f10259a, c2390c.f10259a).mo9694i();
        }
    }

    /* renamed from: c.i.a.a.o2.f$d */
    /* loaded from: classes.dex */
    public static final class C2391d extends C2407m {

        /* renamed from: A */
        public final boolean f10262A;

        /* renamed from: B */
        public final boolean f10263B;

        /* renamed from: C */
        public final boolean f10264C;

        /* renamed from: D */
        public final boolean f10265D;

        /* renamed from: G */
        public final AbstractC2716q<String> f10266G;

        /* renamed from: H */
        public final boolean f10267H;

        /* renamed from: I */
        public final boolean f10268I;

        /* renamed from: J */
        public final boolean f10269J;

        /* renamed from: K */
        public final boolean f10270K;

        /* renamed from: L */
        public final boolean f10271L;

        /* renamed from: M */
        private final SparseArray<Map<C2247s0, C2394f>> f10272M;

        /* renamed from: N */
        private final SparseBooleanArray f10273N;

        /* renamed from: j */
        public final int f10274j;

        /* renamed from: k */
        public final int f10275k;

        /* renamed from: l */
        public final int f10276l;

        /* renamed from: m */
        public final int f10277m;

        /* renamed from: n */
        public final int f10278n;

        /* renamed from: o */
        public final int f10279o;

        /* renamed from: p */
        public final int f10280p;

        /* renamed from: q */
        public final int f10281q;

        /* renamed from: r */
        public final boolean f10282r;

        /* renamed from: s */
        public final boolean f10283s;

        /* renamed from: t */
        public final boolean f10284t;

        /* renamed from: u */
        public final int f10285u;

        /* renamed from: v */
        public final int f10286v;

        /* renamed from: w */
        public final boolean f10287w;

        /* renamed from: x */
        public final AbstractC2716q<String> f10288x;

        /* renamed from: y */
        public final int f10289y;

        /* renamed from: z */
        public final int f10290z;

        /* renamed from: i */
        public static final C2391d f10261i = new C2393e().mo8783a();
        public static final Parcelable.Creator<C2391d> CREATOR = new C2392a();

        /* renamed from: c.i.a.a.o2.f$d$a */
        /* loaded from: classes.dex */
        class C2392a implements Parcelable.Creator<C2391d> {
            C2392a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2391d createFromParcel(Parcel parcel) {
                return new C2391d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2391d[] newArray(int i) {
                return new C2391d[i];
            }
        }

        C2391d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, int i9, int i10, boolean z4, AbstractC2716q<String> abstractC2716q, AbstractC2716q<String> abstractC2716q2, int i11, int i12, int i13, boolean z5, boolean z6, boolean z7, boolean z8, AbstractC2716q<String> abstractC2716q3, AbstractC2716q<String> abstractC2716q4, int i14, boolean z9, int i15, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, SparseArray<Map<C2247s0, C2394f>> sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(abstractC2716q2, i11, abstractC2716q4, i14, z9, i15);
            this.f10274j = i;
            this.f10275k = i2;
            this.f10276l = i3;
            this.f10277m = i4;
            this.f10278n = i5;
            this.f10279o = i6;
            this.f10280p = i7;
            this.f10281q = i8;
            this.f10282r = z;
            this.f10283s = z2;
            this.f10284t = z3;
            this.f10285u = i9;
            this.f10286v = i10;
            this.f10287w = z4;
            this.f10288x = abstractC2716q;
            this.f10289y = i12;
            this.f10290z = i13;
            this.f10262A = z5;
            this.f10263B = z6;
            this.f10264C = z7;
            this.f10265D = z8;
            this.f10266G = abstractC2716q3;
            this.f10267H = z10;
            this.f10268I = z11;
            this.f10269J = z12;
            this.f10270K = z13;
            this.f10271L = z14;
            this.f10272M = sparseArray;
            this.f10273N = sparseBooleanArray;
        }

        C2391d(Parcel parcel) {
            super(parcel);
            this.f10274j = parcel.readInt();
            this.f10275k = parcel.readInt();
            this.f10276l = parcel.readInt();
            this.f10277m = parcel.readInt();
            this.f10278n = parcel.readInt();
            this.f10279o = parcel.readInt();
            this.f10280p = parcel.readInt();
            this.f10281q = parcel.readInt();
            this.f10282r = C2458p0.m11907G0(parcel);
            this.f10283s = C2458p0.m11907G0(parcel);
            this.f10284t = C2458p0.m11907G0(parcel);
            this.f10285u = parcel.readInt();
            this.f10286v = parcel.readInt();
            this.f10287w = C2458p0.m11907G0(parcel);
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, null);
            this.f10288x = AbstractC2716q.m13327m(arrayList);
            this.f10289y = parcel.readInt();
            this.f10290z = parcel.readInt();
            this.f10262A = C2458p0.m11907G0(parcel);
            this.f10263B = C2458p0.m11907G0(parcel);
            this.f10264C = C2458p0.m11907G0(parcel);
            this.f10265D = C2458p0.m11907G0(parcel);
            ArrayList arrayList2 = new ArrayList();
            parcel.readList(arrayList2, null);
            this.f10266G = AbstractC2716q.m13327m(arrayList2);
            this.f10267H = C2458p0.m11907G0(parcel);
            this.f10268I = C2458p0.m11907G0(parcel);
            this.f10269J = C2458p0.m11907G0(parcel);
            this.f10270K = C2458p0.m11907G0(parcel);
            this.f10271L = C2458p0.m11907G0(parcel);
            this.f10272M = m11592L(parcel);
            this.f10273N = (SparseBooleanArray) C2458p0.m11962i(parcel.readSparseBooleanArray());
        }

        /* renamed from: D */
        private static boolean m11588D(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: E */
        private static boolean m11589E(SparseArray<Map<C2247s0, C2394f>> sparseArray, SparseArray<Map<C2247s0, C2394f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !m11590F(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        /* renamed from: F */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static boolean m11590F(Map<C2247s0, C2394f> map, Map<C2247s0, C2394f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<C2247s0, C2394f> entry : map.entrySet()) {
                C2247s0 key = entry.getKey();
                if (!map2.containsKey(key) || !C2458p0.m11948b(entry.getValue(), map2.get(key))) {
                    return false;
                }
                while (r4.hasNext()) {
                }
            }
            return true;
        }

        /* renamed from: H */
        public static C2391d m11591H(Context context) {
            return new C2393e(context).mo8783a();
        }

        /* renamed from: L */
        private static SparseArray<Map<C2247s0, C2394f>> m11592L(Parcel parcel) {
            int readInt = parcel.readInt();
            SparseArray<Map<C2247s0, C2394f>> sparseArray = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                HashMap hashMap = new HashMap(readInt3);
                for (int i2 = 0; i2 < readInt3; i2++) {
                    hashMap.put((C2247s0) C2427f.m11766e((C2247s0) parcel.readParcelable(C2247s0.class.getClassLoader())), (C2394f) parcel.readParcelable(C2394f.class.getClassLoader()));
                }
                sparseArray.put(readInt2, hashMap);
            }
            return sparseArray;
        }

        /* renamed from: M */
        private static void m11593M(Parcel parcel, SparseArray<Map<C2247s0, C2394f>> sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                Map<C2247s0, C2394f> valueAt = sparseArray.valueAt(i);
                int size2 = valueAt.size();
                parcel.writeInt(keyAt);
                parcel.writeInt(size2);
                for (Map.Entry<C2247s0, C2394f> entry : valueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        /* renamed from: G */
        public C2393e mo8771G() {
            return new C2393e(this);
        }

        /* renamed from: I */
        public final boolean mo8772I(int i) {
            return this.f10273N.get(i);
        }

        /* renamed from: J */
        public final C2394f mo8773J(int i, C2247s0 c2247s0) {
            Map<C2247s0, C2394f> map = this.f10272M.get(i);
            if (map != null) {
                return map.get(c2247s0);
            }
            return null;
        }

        /* renamed from: K */
        public final boolean mo8774K(int i, C2247s0 c2247s0) {
            Map<C2247s0, C2394f> map = this.f10272M.get(i);
            return map != null && map.containsKey(c2247s0);
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2407m, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2407m
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2391d.class != obj.getClass()) {
                return false;
            }
            C2391d c2391d = (C2391d) obj;
            return super.equals(obj) && this.f10274j == c2391d.f10274j && this.f10275k == c2391d.f10275k && this.f10276l == c2391d.f10276l && this.f10277m == c2391d.f10277m && this.f10278n == c2391d.f10278n && this.f10279o == c2391d.f10279o && this.f10280p == c2391d.f10280p && this.f10281q == c2391d.f10281q && this.f10282r == c2391d.f10282r && this.f10283s == c2391d.f10283s && this.f10284t == c2391d.f10284t && this.f10287w == c2391d.f10287w && this.f10285u == c2391d.f10285u && this.f10286v == c2391d.f10286v && this.f10288x.equals(c2391d.f10288x) && this.f10289y == c2391d.f10289y && this.f10290z == c2391d.f10290z && this.f10262A == c2391d.f10262A && this.f10263B == c2391d.f10263B && this.f10264C == c2391d.f10264C && this.f10265D == c2391d.f10265D && this.f10266G.equals(c2391d.f10266G) && this.f10267H == c2391d.f10267H && this.f10268I == c2391d.f10268I && this.f10269J == c2391d.f10269J && this.f10270K == c2391d.f10270K && this.f10271L == c2391d.f10271L && m11588D(this.f10273N, c2391d.f10273N) && m11589E(this.f10272M, c2391d.f10272M);
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2407m
        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.f10274j) * 31) + this.f10275k) * 31) + this.f10276l) * 31) + this.f10277m) * 31) + this.f10278n) * 31) + this.f10279o) * 31) + this.f10280p) * 31) + this.f10281q) * 31) + (this.f10282r ? 1 : 0)) * 31) + (this.f10283s ? 1 : 0)) * 31) + (this.f10284t ? 1 : 0)) * 31) + (this.f10287w ? 1 : 0)) * 31) + this.f10285u) * 31) + this.f10286v) * 31) + this.f10288x.hashCode()) * 31) + this.f10289y) * 31) + this.f10290z) * 31) + (this.f10262A ? 1 : 0)) * 31) + (this.f10263B ? 1 : 0)) * 31) + (this.f10264C ? 1 : 0)) * 31) + (this.f10265D ? 1 : 0)) * 31) + this.f10266G.hashCode()) * 31) + (this.f10267H ? 1 : 0)) * 31) + (this.f10268I ? 1 : 0)) * 31) + (this.f10269J ? 1 : 0)) * 31) + (this.f10270K ? 1 : 0)) * 31) + (this.f10271L ? 1 : 0);
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2407m, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f10274j);
            parcel.writeInt(this.f10275k);
            parcel.writeInt(this.f10276l);
            parcel.writeInt(this.f10277m);
            parcel.writeInt(this.f10278n);
            parcel.writeInt(this.f10279o);
            parcel.writeInt(this.f10280p);
            parcel.writeInt(this.f10281q);
            C2458p0.m11945Z0(parcel, this.f10282r);
            C2458p0.m11945Z0(parcel, this.f10283s);
            C2458p0.m11945Z0(parcel, this.f10284t);
            parcel.writeInt(this.f10285u);
            parcel.writeInt(this.f10286v);
            C2458p0.m11945Z0(parcel, this.f10287w);
            parcel.writeList(this.f10288x);
            parcel.writeInt(this.f10289y);
            parcel.writeInt(this.f10290z);
            C2458p0.m11945Z0(parcel, this.f10262A);
            C2458p0.m11945Z0(parcel, this.f10263B);
            C2458p0.m11945Z0(parcel, this.f10264C);
            C2458p0.m11945Z0(parcel, this.f10265D);
            parcel.writeList(this.f10266G);
            C2458p0.m11945Z0(parcel, this.f10267H);
            C2458p0.m11945Z0(parcel, this.f10268I);
            C2458p0.m11945Z0(parcel, this.f10269J);
            C2458p0.m11945Z0(parcel, this.f10270K);
            C2458p0.m11945Z0(parcel, this.f10271L);
            m11593M(parcel, this.f10272M);
            parcel.writeSparseBooleanArray(this.f10273N);
        }
    }

    /* renamed from: c.i.a.a.o2.f$e */
    /* loaded from: classes.dex */
    public static final class C2393e extends C2407m.C2409b {

        /* renamed from: A */
        private boolean f10291A;

        /* renamed from: B */
        private AbstractC2716q<String> f10292B;

        /* renamed from: C */
        private boolean f10293C;

        /* renamed from: D */
        private boolean f10294D;

        /* renamed from: E */
        private boolean f10295E;

        /* renamed from: F */
        private boolean f10296F;

        /* renamed from: G */
        private boolean f10297G;

        /* renamed from: H */
        private final SparseArray<Map<C2247s0, C2394f>> f10298H;

        /* renamed from: I */
        private final SparseBooleanArray f10299I;

        /* renamed from: g */
        private int f10300g;

        /* renamed from: h */
        private int f10301h;

        /* renamed from: i */
        private int f10302i;

        /* renamed from: j */
        private int f10303j;

        /* renamed from: k */
        private int f10304k;

        /* renamed from: l */
        private int f10305l;

        /* renamed from: m */
        private int f10306m;

        /* renamed from: n */
        private int f10307n;

        /* renamed from: o */
        private boolean f10308o;

        /* renamed from: p */
        private boolean f10309p;

        /* renamed from: q */
        private boolean f10310q;

        /* renamed from: r */
        private int f10311r;

        /* renamed from: s */
        private int f10312s;

        /* renamed from: t */
        private boolean f10313t;

        /* renamed from: u */
        private AbstractC2716q<String> f10314u;

        /* renamed from: v */
        private int f10315v;

        /* renamed from: w */
        private int f10316w;

        /* renamed from: x */
        private boolean f10317x;

        /* renamed from: y */
        private boolean f10318y;

        /* renamed from: z */
        private boolean f10319z;

        @Deprecated
        public C2393e() {
            m11602g();
            this.f10298H = new SparseArray<>();
            this.f10299I = new SparseBooleanArray();
        }

        public C2393e(Context context) {
            super(context);
            m11602g();
            this.f10298H = new SparseArray<>();
            this.f10299I = new SparseBooleanArray();
            mo8791l(context, true);
        }

        private C2393e(C2391d c2391d) {
            super(c2391d);
            this.f10300g = c2391d.f10274j;
            this.f10301h = c2391d.f10275k;
            this.f10302i = c2391d.f10276l;
            this.f10303j = c2391d.f10277m;
            this.f10304k = c2391d.f10278n;
            this.f10305l = c2391d.f10279o;
            this.f10306m = c2391d.f10280p;
            this.f10307n = c2391d.f10281q;
            this.f10308o = c2391d.f10282r;
            this.f10309p = c2391d.f10283s;
            this.f10310q = c2391d.f10284t;
            this.f10311r = c2391d.f10285u;
            this.f10312s = c2391d.f10286v;
            this.f10313t = c2391d.f10287w;
            this.f10314u = c2391d.f10288x;
            this.f10315v = c2391d.f10289y;
            this.f10316w = c2391d.f10290z;
            this.f10317x = c2391d.f10262A;
            this.f10318y = c2391d.f10263B;
            this.f10319z = c2391d.f10264C;
            this.f10291A = c2391d.f10265D;
            this.f10292B = c2391d.f10266G;
            this.f10293C = c2391d.f10267H;
            this.f10294D = c2391d.f10268I;
            this.f10295E = c2391d.f10269J;
            this.f10296F = c2391d.f10270K;
            this.f10297G = c2391d.f10271L;
            this.f10298H = m11601f(c2391d.f10272M);
            this.f10299I = c2391d.f10273N.clone();
        }

        /* renamed from: f */
        private static SparseArray<Map<C2247s0, C2394f>> m11601f(SparseArray<Map<C2247s0, C2394f>> sparseArray) {
            SparseArray<Map<C2247s0, C2394f>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }

        @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioMimeTypes"})
        /* renamed from: g */
        private void m11602g() {
            this.f10300g = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10301h = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10302i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10303j = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10308o = true;
            this.f10309p = false;
            this.f10310q = true;
            this.f10311r = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10312s = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10313t = true;
            this.f10314u = AbstractC2716q.m13328p();
            this.f10315v = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10316w = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10317x = true;
            this.f10318y = false;
            this.f10319z = false;
            this.f10291A = false;
            this.f10292B = AbstractC2716q.m13328p();
            this.f10293C = false;
            this.f10294D = false;
            this.f10295E = true;
            this.f10296F = false;
            this.f10297G = true;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2407m.C2409b
        /* renamed from: d */
        public C2391d mo8783a() {
            return new C2391d(this.f10300g, this.f10301h, this.f10302i, this.f10303j, this.f10304k, this.f10305l, this.f10306m, this.f10307n, this.f10308o, this.f10309p, this.f10310q, this.f10311r, this.f10312s, this.f10313t, this.f10314u, this.f10366a, this.f10367b, this.f10315v, this.f10316w, this.f10317x, this.f10318y, this.f10319z, this.f10291A, this.f10292B, this.f10368c, this.f10369d, this.f10370e, this.f10371f, this.f10293C, this.f10294D, this.f10295E, this.f10296F, this.f10297G, this.f10298H, this.f10299I);
        }

        /* renamed from: e */
        public final C2393e mo8786e(int i) {
            Map<C2247s0, C2394f> map = this.f10298H.get(i);
            if (map != null && !map.isEmpty()) {
                this.f10298H.remove(i);
            }
            return this;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2407m.C2409b
        /* renamed from: h */
        public C2393e mo8784b(Context context) {
            super.mo8784b(context);
            return this;
        }

        /* renamed from: i */
        public final C2393e mo8788i(int i, boolean z) {
            if (this.f10299I.get(i) == z) {
                return this;
            }
            if (z) {
                this.f10299I.put(i, true);
            } else {
                this.f10299I.delete(i);
            }
            return this;
        }

        /* renamed from: j */
        public final C2393e mo8789j(int i, C2247s0 c2247s0, C2394f c2394f) {
            Map<C2247s0, C2394f> map = this.f10298H.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.f10298H.put(i, map);
            }
            if (!map.containsKey(c2247s0) || !C2458p0.m11948b(map.get(c2247s0), c2394f)) {
                map.put(c2247s0, c2394f);
                return this;
            }
            return this;
        }

        /* renamed from: k */
        public C2393e mo8790k(int i, int i2, boolean z) {
            this.f10311r = i;
            this.f10312s = i2;
            this.f10313t = z;
            return this;
        }

        /* renamed from: l */
        public C2393e mo8791l(Context context, boolean z) {
            Point m11918M = C2458p0.m11918M(context);
            return mo8790k(m11918M.x, m11918M.y, z);
        }
    }

    /* renamed from: c.i.a.a.o2.f$f */
    /* loaded from: classes.dex */
    public static final class C2394f implements Parcelable {
        public static final Parcelable.Creator<C2394f> CREATOR = new C2395a();

        /* renamed from: a */
        public final int f10320a;

        /* renamed from: b */
        public final int[] f10321b;

        /* renamed from: c */
        public final int f10322c;

        /* renamed from: d */
        public final int f10323d;

        /* renamed from: e */
        public final int f10324e;

        /* renamed from: c.i.a.a.o2.f$f$a */
        /* loaded from: classes.dex */
        class C2395a implements Parcelable.Creator<C2394f> {
            C2395a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2394f createFromParcel(Parcel parcel) {
                return new C2394f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2394f[] newArray(int i) {
                return new C2394f[i];
            }
        }

        public C2394f(int i, int... iArr) {
            this(i, iArr, 2, 0);
        }

        public C2394f(int i, int[] iArr, int i2, int i3) {
            this.f10320a = i;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f10321b = copyOf;
            this.f10322c = iArr.length;
            this.f10323d = i2;
            this.f10324e = i3;
            Arrays.sort(copyOf);
        }

        C2394f(Parcel parcel) {
            this.f10320a = parcel.readInt();
            int readByte = parcel.readByte();
            this.f10322c = readByte;
            int[] iArr = new int[readByte];
            this.f10321b = iArr;
            parcel.readIntArray(iArr);
            this.f10323d = parcel.readInt();
            this.f10324e = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2394f.class != obj.getClass()) {
                return false;
            }
            C2394f c2394f = (C2394f) obj;
            return this.f10320a == c2394f.f10320a && Arrays.equals(this.f10321b, c2394f.f10321b) && this.f10323d == c2394f.f10323d && this.f10324e == c2394f.f10324e;
        }

        public int hashCode() {
            return (((((this.f10320a * 31) + Arrays.hashCode(this.f10321b)) * 31) + this.f10323d) * 31) + this.f10324e;
        }

        /* renamed from: l */
        public boolean mo8795l(int i) {
            for (int i2 : this.f10321b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f10320a);
            parcel.writeInt(this.f10321b.length);
            parcel.writeIntArray(this.f10321b);
            parcel.writeInt(this.f10323d);
            parcel.writeInt(this.f10324e);
        }
    }

    /* renamed from: c.i.a.a.o2.f$g */
    /* loaded from: classes.dex */
    public static final class C2396g implements Comparable<C2396g> {

        /* renamed from: a */
        public final boolean f10325a;

        /* renamed from: b */
        private final boolean f10326b;

        /* renamed from: c */
        private final boolean f10327c;

        /* renamed from: d */
        private final boolean f10328d;

        /* renamed from: e */
        private final int f10329e;

        /* renamed from: f */
        private final int f10330f;

        /* renamed from: g */
        private final int f10331g;

        /* renamed from: h */
        private final int f10332h;

        /* renamed from: i */
        private final boolean f10333i;

        public C2396g(C2503v0 c2503v0, C2391d c2391d, int i, String str) {
            int i2;
            boolean z = false;
            this.f10326b = C2387f.m11570u(i, false);
            int i3 = c2503v0.f10654d & (~c2391d.f10365h);
            this.f10327c = (i3 & 1) != 0;
            this.f10328d = (i3 & 2) != 0;
            int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            AbstractC2716q<String> m13329q = c2391d.f10362e.isEmpty() ? AbstractC2716q.m13329q("") : c2391d.f10362e;
            int i5 = 0;
            while (true) {
                if (i5 >= m13329q.size()) {
                    i2 = 0;
                    break;
                }
                i2 = C2387f.m11567q(c2503v0, m13329q.get(i5), c2391d.f10364g);
                if (i2 > 0) {
                    i4 = i5;
                    break;
                }
                i5++;
            }
            this.f10329e = i4;
            this.f10330f = i2;
            int bitCount = Integer.bitCount(c2503v0.f10655e & c2391d.f10363f);
            this.f10331g = bitCount;
            this.f10333i = (c2503v0.f10655e & 1088) != 0;
            int m11567q = C2387f.m11567q(c2503v0, str, C2387f.m11557A(str) == null);
            this.f10332h = m11567q;
            if (i2 > 0 || ((c2391d.f10362e.isEmpty() && bitCount > 0) || this.f10327c || (this.f10328d && m11567q > 0))) {
                z = true;
            }
            this.f10325a = z;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2396g c2396g) {
            AbstractC2697l mo9689d = AbstractC2697l.m13251j().mo9692g(this.f10326b, c2396g.f10326b).mo9691f(Integer.valueOf(this.f10329e), Integer.valueOf(c2396g.f10329e), AbstractC2684i0.m13199c().mo9629f()).mo9689d(this.f10330f, c2396g.f10330f).mo9689d(this.f10331g, c2396g.f10331g).mo9692g(this.f10327c, c2396g.f10327c).mo9691f(Boolean.valueOf(this.f10328d), Boolean.valueOf(c2396g.f10328d), this.f10330f == 0 ? AbstractC2684i0.m13199c() : AbstractC2684i0.m13199c().mo9629f()).mo9689d(this.f10332h, c2396g.f10332h);
            if (this.f10331g == 0) {
                mo9689d = mo9689d.mo9693h(this.f10333i, c2396g.f10333i);
            }
            return mo9689d.mo9694i();
        }
    }

    /* renamed from: c.i.a.a.o2.f$h */
    /* loaded from: classes.dex */
    public static final class C2397h implements Comparable<C2397h> {

        /* renamed from: a */
        public final boolean f10334a;

        /* renamed from: b */
        private final C2391d f10335b;

        /* renamed from: c */
        private final boolean f10336c;

        /* renamed from: d */
        private final boolean f10337d;

        /* renamed from: e */
        private final int f10338e;

        /* renamed from: f */
        private final int f10339f;

        /* renamed from: g */
        private final int f10340g;

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0053, code lost:
            if (r10 < r8.f10280p) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
            if (r10 < r8.f10281q) goto L54;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0091 A[EDGE_INSN: B:53:0x0091->B:47:0x0091 ?: BREAK  , SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2397h(C2503v0 c2503v0, C2391d c2391d, int i, boolean z) {
            boolean z2;
            int i2;
            int i3;
            float f;
            int i4;
            int i5;
            int i6;
            int i7;
            this.f10335b = c2391d;
            boolean z3 = true;
            int i8 = 0;
            if (z && (((i5 = c2503v0.f10667q) == -1 || i5 <= c2391d.f10274j) && ((i6 = c2503v0.f10668r) == -1 || i6 <= c2391d.f10275k))) {
                float f2 = c2503v0.f10669s;
                if ((f2 == -1.0f || f2 <= c2391d.f10276l) && ((i7 = c2503v0.f10658h) == -1 || i7 <= c2391d.f10277m)) {
                    z2 = true;
                    this.f10334a = z2;
                    if (z && (((i2 = c2503v0.f10667q) == -1 || i2 >= c2391d.f10278n) && ((i3 = c2503v0.f10668r) == -1 || i3 >= c2391d.f10279o))) {
                        f = c2503v0.f10669s;
                        if (f != -1.0f) {
                        }
                        i4 = c2503v0.f10658h;
                        if (i4 != -1) {
                        }
                        this.f10336c = z3;
                        this.f10337d = C2387f.m11570u(i, false);
                        this.f10338e = c2503v0.f10658h;
                        this.f10339f = c2503v0.mo9037D();
                        int i9 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                        while (true) {
                            if (i8 < c2391d.f10288x.size()) {
                                String str = c2503v0.f10662l;
                                if (str != null && str.equals(c2391d.f10288x.get(i8))) {
                                    i9 = i8;
                                    break;
                                }
                                i8++;
                            } else {
                                break;
                            }
                        }
                        this.f10340g = i9;
                    }
                    z3 = false;
                    this.f10336c = z3;
                    this.f10337d = C2387f.m11570u(i, false);
                    this.f10338e = c2503v0.f10658h;
                    this.f10339f = c2503v0.mo9037D();
                    int i92 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    while (true) {
                        if (i8 < c2391d.f10288x.size()) {
                        }
                        i8++;
                    }
                    this.f10340g = i92;
                }
            }
            z2 = false;
            this.f10334a = z2;
            if (z) {
                f = c2503v0.f10669s;
                if (f != -1.0f) {
                }
                i4 = c2503v0.f10658h;
                if (i4 != -1) {
                }
                this.f10336c = z3;
                this.f10337d = C2387f.m11570u(i, false);
                this.f10338e = c2503v0.f10658h;
                this.f10339f = c2503v0.mo9037D();
                int i922 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                while (true) {
                    if (i8 < c2391d.f10288x.size()) {
                    }
                    i8++;
                }
                this.f10340g = i922;
            }
            z3 = false;
            this.f10336c = z3;
            this.f10337d = C2387f.m11570u(i, false);
            this.f10338e = c2503v0.f10658h;
            this.f10339f = c2503v0.mo9037D();
            int i9222 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            while (true) {
                if (i8 < c2391d.f10288x.size()) {
                }
                i8++;
            }
            this.f10340g = i9222;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2397h c2397h) {
            AbstractC2684i0 mo9629f = (!this.f10334a || !this.f10337d) ? C2387f.f10241e.mo9629f() : C2387f.f10241e;
            return AbstractC2697l.m13251j().mo9692g(this.f10337d, c2397h.f10337d).mo9692g(this.f10334a, c2397h.f10334a).mo9692g(this.f10336c, c2397h.f10336c).mo9691f(Integer.valueOf(this.f10340g), Integer.valueOf(c2397h.f10340g), AbstractC2684i0.m13199c().mo9629f()).mo9691f(Integer.valueOf(this.f10338e), Integer.valueOf(c2397h.f10338e), this.f10335b.f10267H ? C2387f.f10241e.mo9629f() : C2387f.f10242f).mo9691f(Integer.valueOf(this.f10339f), Integer.valueOf(c2397h.f10339f), mo9629f).mo9691f(Integer.valueOf(this.f10338e), Integer.valueOf(c2397h.f10338e), mo9629f).mo9694i();
        }
    }

    @Deprecated
    public C2387f() {
        this(C2391d.f10261i, new C2383d.C2385b());
    }

    public C2387f(Context context) {
        this(context, new C2383d.C2385b());
    }

    public C2387f(Context context, AbstractC2399h.AbstractC2401b abstractC2401b) {
        this(C2391d.m11591H(context), abstractC2401b);
    }

    public C2387f(C2391d c2391d, AbstractC2399h.AbstractC2401b abstractC2401b) {
        this.f10243g = abstractC2401b;
        this.f10244h = new AtomicReference<>(c2391d);
    }

    /* renamed from: A */
    protected static String m11557A(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* renamed from: B */
    private static boolean m11558B(int[][] iArr, C2247s0 c2247s0, AbstractC2399h abstractC2399h) {
        if (abstractC2399h == null) {
            return false;
        }
        int mo8463C = c2247s0.mo8463C(abstractC2399h.mo8742a());
        for (int i = 0; i < abstractC2399h.length(); i++) {
            if (C2484r1.m12208e(iArr[mo8463C][abstractC2399h.mo8749i(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: C */
    private static AbstractC2399h.C2400a m11559C(C2247s0 c2247s0, int[][] iArr, int i, C2391d c2391d) {
        C2247s0 c2247s02 = c2247s0;
        C2391d c2391d2 = c2391d;
        int i2 = c2391d2.f10284t ? 24 : 16;
        boolean z = c2391d2.f10283s && (i & i2) != 0;
        int i3 = 0;
        while (i3 < c2247s02.f9634b) {
            C2244r0 mo8468l = c2247s02.mo8468l(i3);
            int i4 = i3;
            int[] m11566p = m11566p(mo8468l, iArr[i3], z, i2, c2391d2.f10274j, c2391d2.f10275k, c2391d2.f10276l, c2391d2.f10277m, c2391d2.f10278n, c2391d2.f10279o, c2391d2.f10280p, c2391d2.f10281q, c2391d2.f10285u, c2391d2.f10286v, c2391d2.f10287w);
            if (m11566p.length > 0) {
                return new AbstractC2399h.C2400a(mo8468l, m11566p);
            }
            i3 = i4 + 1;
            c2247s02 = c2247s0;
            c2391d2 = c2391d;
        }
        return null;
    }

    /* renamed from: F */
    private static AbstractC2399h.C2400a m11560F(C2247s0 c2247s0, int[][] iArr, C2391d c2391d) {
        int i = -1;
        C2244r0 c2244r0 = null;
        C2397h c2397h = null;
        for (int i2 = 0; i2 < c2247s0.f9634b; i2++) {
            C2244r0 mo8468l = c2247s0.mo8468l(i2);
            List<Integer> m11569t = m11569t(mo8468l, c2391d.f10285u, c2391d.f10286v, c2391d.f10287w);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < mo8468l.f9622a; i3++) {
                C2503v0 mo8457l = mo8468l.mo8457l(i3);
                if ((mo8457l.f10655e & 16384) == 0 && m11570u(iArr2[i3], c2391d.f10269J)) {
                    C2397h c2397h2 = new C2397h(mo8457l, c2391d, iArr2[i3], m11569t.contains(Integer.valueOf(i3)));
                    if ((c2397h2.f10334a || c2391d.f10282r) && (c2397h == null || c2397h2.compareTo(c2397h) > 0)) {
                        c2244r0 = mo8468l;
                        i = i3;
                        c2397h = c2397h2;
                    }
                }
            }
        }
        if (c2244r0 == null) {
            return null;
        }
        return new AbstractC2399h.C2400a(c2244r0, i);
    }

    /* renamed from: m */
    private static void m11563m(C2244r0 c2244r0, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m11572w(c2244r0.mo8457l(intValue), str, iArr[intValue], i, i2, i3, i4, i5, i6, i7, i8, i9)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: n */
    private static int[] m11564n(C2244r0 c2244r0, int[] iArr, int i, int i2, boolean z, boolean z2, boolean z3) {
        C2503v0 mo8457l = c2244r0.mo8457l(i);
        int[] iArr2 = new int[c2244r0.f9622a];
        int i3 = 0;
        for (int i4 = 0; i4 < c2244r0.f9622a; i4++) {
            if (i4 == i || m11571v(c2244r0.mo8457l(i4), iArr[i4], mo8457l, i2, z, z2, z3)) {
                iArr2[i3] = i4;
                i3++;
            }
        }
        return Arrays.copyOf(iArr2, i3);
    }

    /* renamed from: o */
    private static int m11565o(C2244r0 c2244r0, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List<Integer> list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int intValue = list.get(i11).intValue();
            if (m11572w(c2244r0.mo8457l(intValue), str, iArr[intValue], i, i2, i3, i4, i5, i6, i7, i8, i9)) {
                i10++;
            }
        }
        return i10;
    }

    /* renamed from: p */
    private static int[] m11566p(C2244r0 c2244r0, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z2) {
        String str;
        int i12;
        int i13;
        HashSet hashSet;
        if (c2244r0.f9622a < 2) {
            return f10240d;
        }
        List<Integer> m11569t = m11569t(c2244r0, i10, i11, z2);
        if (m11569t.size() < 2) {
            return f10240d;
        }
        if (!z) {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i14 = 0;
            int i15 = 0;
            while (i15 < m11569t.size()) {
                String str3 = c2244r0.mo8457l(m11569t.get(i15).intValue()).f10662l;
                if (hashSet2.add(str3)) {
                    i12 = i14;
                    i13 = i15;
                    hashSet = hashSet2;
                    int m11565o = m11565o(c2244r0, iArr, i, str3, i2, i3, i4, i5, i6, i7, i8, i9, m11569t);
                    if (m11565o > i12) {
                        i14 = m11565o;
                        str2 = str3;
                        i15 = i13 + 1;
                        hashSet2 = hashSet;
                    }
                } else {
                    i12 = i14;
                    i13 = i15;
                    hashSet = hashSet2;
                }
                i14 = i12;
                i15 = i13 + 1;
                hashSet2 = hashSet;
            }
            str = str2;
        } else {
            str = null;
        }
        m11563m(c2244r0, iArr, i, str, i2, i3, i4, i5, i6, i7, i8, i9, m11569t);
        return m11569t.size() < 2 ? f10240d : C2746c.m13439h(m11569t);
    }

    /* renamed from: q */
    protected static int m11567q(C2503v0 c2503v0, String str, boolean z) {
        if (TextUtils.isEmpty(str) || !str.equals(c2503v0.f10653c)) {
            String m11557A = m11557A(str);
            String m11557A2 = m11557A(c2503v0.f10653c);
            if (m11557A2 == null || m11557A == null) {
                return (!z || m11557A2 != null) ? 0 : 1;
            } else if (m11557A2.startsWith(m11557A) || m11557A.startsWith(m11557A2)) {
                return 3;
            } else {
                return C2458p0.m11923O0(m11557A2, "-")[0].equals(C2458p0.m11923O0(m11557A, "-")[0]) ? 2 : 0;
            }
        }
        return 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r1 != r3) goto L8;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Point m11568r(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            boolean z2 = true;
            boolean z3 = i3 > i4;
            if (i <= i2) {
                z2 = false;
            }
        }
        i2 = i;
        i = i2;
        int i5 = i3 * i;
        int i6 = i4 * i2;
        return i5 >= i6 ? new Point(i2, C2458p0.m11966k(i6, i3)) : new Point(C2458p0.m11966k(i5, i4), i);
    }

    /* renamed from: t */
    private static List<Integer> m11569t(C2244r0 c2244r0, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(c2244r0.f9622a);
        for (int i4 = 0; i4 < c2244r0.f9622a; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i5 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i6 = 0; i6 < c2244r0.f9622a; i6++) {
                C2503v0 mo8457l = c2244r0.mo8457l(i6);
                int i7 = mo8457l.f10667q;
                if (i7 > 0 && (i3 = mo8457l.f10668r) > 0) {
                    Point m11568r = m11568r(z, i, i2, i7, i3);
                    int i8 = mo8457l.f10667q;
                    int i9 = mo8457l.f10668r;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (m11568r.x * 0.98f)) && i9 >= ((int) (m11568r.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int mo9037D = c2244r0.mo8457l(((Integer) arrayList.get(size)).intValue()).mo9037D();
                    if (mo9037D == -1 || mo9037D > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: u */
    protected static boolean m11570u(int i, boolean z) {
        int m12207d = C2484r1.m12207d(i);
        return m12207d == 4 || (z && m12207d == 3);
    }

    /* renamed from: v */
    private static boolean m11571v(C2503v0 c2503v0, int i, C2503v0 c2503v02, int i2, boolean z, boolean z2, boolean z3) {
        int i3;
        int i4;
        String str;
        int i5;
        if (!m11570u(i, false) || (i3 = c2503v0.f10658h) == -1 || i3 > i2) {
            return false;
        }
        if (!z3 && ((i5 = c2503v0.f10675y) == -1 || i5 != c2503v02.f10675y)) {
            return false;
        }
        if (!z && ((str = c2503v0.f10662l) == null || !TextUtils.equals(str, c2503v02.f10662l))) {
            return false;
        }
        return z2 || ((i4 = c2503v0.f10676z) != -1 && i4 == c2503v02.f10676z);
    }

    /* renamed from: w */
    private static boolean m11572w(C2503v0 c2503v0, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if ((c2503v0.f10655e & 16384) == 0 && m11570u(i, false) && (i & i2) != 0) {
            if (str != null && !C2458p0.m11948b(c2503v0.f10662l, str)) {
                return false;
            }
            int i11 = c2503v0.f10667q;
            if (i11 != -1 && (i7 > i11 || i11 > i3)) {
                return false;
            }
            int i12 = c2503v0.f10668r;
            if (i12 != -1 && (i8 > i12 || i12 > i4)) {
                return false;
            }
            float f = c2503v0.f10669s;
            if (f != -1.0f && (i9 > f || f > i5)) {
                return false;
            }
            int i13 = c2503v0.f10658h;
            return i13 == -1 || (i10 <= i13 && i13 <= i6);
        }
        return false;
    }

    /* renamed from: x */
    public static /* synthetic */ int m11573x(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        } else if (num2.intValue() != -1) {
            return num.intValue() - num2.intValue();
        } else {
            return 1;
        }
    }

    /* renamed from: y */
    public static /* synthetic */ int m11574y(Integer num, Integer num2) {
        return 0;
    }

    /* renamed from: z */
    private static void m11575z(AbstractC2403j.C2404a c2404a, int[][][] iArr, C2498t1[] c2498t1Arr, AbstractC2399h[] abstractC2399hArr) {
        boolean z;
        boolean z2 = false;
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < c2404a.mo8810c(); i3++) {
            int mo8811d = c2404a.mo8811d(i3);
            AbstractC2399h abstractC2399h = abstractC2399hArr[i3];
            if ((mo8811d == 1 || mo8811d == 2) && abstractC2399h != null && m11558B(iArr[i3], c2404a.mo8812e(i3), abstractC2399h)) {
                if (mo8811d == 1) {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i3;
                } else if (i != -1) {
                    z = false;
                    break;
                } else {
                    i = i3;
                }
            }
        }
        z = true;
        if (i2 != -1 && i != -1) {
            z2 = true;
        }
        if (z && z2) {
            C2498t1 c2498t1 = new C2498t1(true);
            c2498t1Arr[i2] = c2498t1;
            c2498t1Arr[i] = c2498t1;
        }
    }

    /* renamed from: D */
    protected AbstractC2399h.C2400a[] mo8758D(AbstractC2403j.C2404a c2404a, int[][][] iArr, int[] iArr2, C2391d c2391d) {
        int i;
        String str;
        int i2;
        C2389b c2389b;
        String str2;
        int i3;
        int mo8810c = c2404a.mo8810c();
        AbstractC2399h.C2400a[] c2400aArr = new AbstractC2399h.C2400a[mo8810c];
        int i4 = 0;
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 1;
            if (i5 >= mo8810c) {
                break;
            }
            if (2 == c2404a.mo8811d(i5)) {
                if (!z) {
                    c2400aArr[i5] = mo8762I(c2404a.mo8812e(i5), iArr[i5], iArr2[i5], c2391d, true);
                    z = c2400aArr[i5] != null;
                }
                if (c2404a.mo8812e(i5).f9634b <= 0) {
                    i = 0;
                }
                i6 |= i;
            }
            i5++;
        }
        C2389b c2389b2 = null;
        String str3 = null;
        int i7 = -1;
        int i8 = 0;
        while (i8 < mo8810c) {
            if (i == c2404a.mo8811d(i8)) {
                i2 = i7;
                c2389b = c2389b2;
                str2 = str3;
                i3 = i8;
                Pair<AbstractC2399h.C2400a, C2389b> mo8759E = mo8759E(c2404a.mo8812e(i8), iArr[i8], iArr2[i8], c2391d, c2391d.f10271L || i6 == 0);
                if (mo8759E != null && (c2389b == null || ((C2389b) mo8759E.second).compareTo(c2389b) > 0)) {
                    if (i2 != -1) {
                        c2400aArr[i2] = null;
                    }
                    AbstractC2399h.C2400a c2400a = (AbstractC2399h.C2400a) mo8759E.first;
                    c2400aArr[i3] = c2400a;
                    str3 = c2400a.f10341a.mo8457l(c2400a.f10342b[0]).f10653c;
                    c2389b2 = (C2389b) mo8759E.second;
                    i7 = i3;
                    i8 = i3 + 1;
                    i = 1;
                }
            } else {
                i2 = i7;
                c2389b = c2389b2;
                str2 = str3;
                i3 = i8;
            }
            i7 = i2;
            c2389b2 = c2389b;
            str3 = str2;
            i8 = i3 + 1;
            i = 1;
        }
        String str4 = str3;
        C2396g c2396g = null;
        int i9 = -1;
        while (i4 < mo8810c) {
            int mo8811d = c2404a.mo8811d(i4);
            if (mo8811d != 1) {
                if (mo8811d != 2) {
                    if (mo8811d != 3) {
                        c2400aArr[i4] = mo8760G(mo8811d, c2404a.mo8812e(i4), iArr[i4], c2391d);
                    } else {
                        str = str4;
                        Pair<AbstractC2399h.C2400a, C2396g> mo8761H = mo8761H(c2404a.mo8812e(i4), iArr[i4], c2391d, str);
                        if (mo8761H != null && (c2396g == null || ((C2396g) mo8761H.second).compareTo(c2396g) > 0)) {
                            if (i9 != -1) {
                                c2400aArr[i9] = null;
                            }
                            c2400aArr[i4] = (AbstractC2399h.C2400a) mo8761H.first;
                            c2396g = (C2396g) mo8761H.second;
                            i9 = i4;
                        }
                    }
                }
                str = str4;
            } else {
                str = str4;
            }
            i4++;
            str4 = str;
        }
        return c2400aArr;
    }

    /* renamed from: E */
    protected Pair<AbstractC2399h.C2400a, C2389b> mo8759E(C2247s0 c2247s0, int[][] iArr, int i, C2391d c2391d, boolean z) {
        AbstractC2399h.C2400a c2400a = null;
        C2389b c2389b = null;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < c2247s0.f9634b; i4++) {
            C2244r0 mo8468l = c2247s0.mo8468l(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < mo8468l.f9622a; i5++) {
                if (m11570u(iArr2[i5], c2391d.f10269J)) {
                    C2389b c2389b2 = new C2389b(mo8468l.mo8457l(i5), c2391d, iArr2[i5]);
                    if ((c2389b2.f10245a || c2391d.f10262A) && (c2389b == null || c2389b2.compareTo(c2389b) > 0)) {
                        i2 = i4;
                        i3 = i5;
                        c2389b = c2389b2;
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        C2244r0 mo8468l2 = c2247s0.mo8468l(i2);
        if (!c2391d.f10268I && !c2391d.f10267H && z) {
            int[] m11564n = m11564n(mo8468l2, iArr[i2], i3, c2391d.f10290z, c2391d.f10263B, c2391d.f10264C, c2391d.f10265D);
            if (m11564n.length > 1) {
                c2400a = new AbstractC2399h.C2400a(mo8468l2, m11564n);
            }
        }
        if (c2400a == null) {
            c2400a = new AbstractC2399h.C2400a(mo8468l2, i3);
        }
        return Pair.create(c2400a, (C2389b) C2427f.m11766e(c2389b));
    }

    /* renamed from: G */
    protected AbstractC2399h.C2400a mo8760G(int i, C2247s0 c2247s0, int[][] iArr, C2391d c2391d) {
        C2244r0 c2244r0 = null;
        C2390c c2390c = null;
        int i2 = 0;
        for (int i3 = 0; i3 < c2247s0.f9634b; i3++) {
            C2244r0 mo8468l = c2247s0.mo8468l(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < mo8468l.f9622a; i4++) {
                if (m11570u(iArr2[i4], c2391d.f10269J)) {
                    C2390c c2390c2 = new C2390c(mo8468l.mo8457l(i4), iArr2[i4]);
                    if (c2390c == null || c2390c2.compareTo(c2390c) > 0) {
                        c2244r0 = mo8468l;
                        i2 = i4;
                        c2390c = c2390c2;
                    }
                }
            }
        }
        if (c2244r0 == null) {
            return null;
        }
        return new AbstractC2399h.C2400a(c2244r0, i2);
    }

    /* renamed from: H */
    protected Pair<AbstractC2399h.C2400a, C2396g> mo8761H(C2247s0 c2247s0, int[][] iArr, C2391d c2391d, String str) {
        int i = -1;
        C2244r0 c2244r0 = null;
        C2396g c2396g = null;
        for (int i2 = 0; i2 < c2247s0.f9634b; i2++) {
            C2244r0 mo8468l = c2247s0.mo8468l(i2);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < mo8468l.f9622a; i3++) {
                if (m11570u(iArr2[i3], c2391d.f10269J)) {
                    C2396g c2396g2 = new C2396g(mo8468l.mo8457l(i3), c2391d, iArr2[i3], str);
                    if (c2396g2.f10325a && (c2396g == null || c2396g2.compareTo(c2396g) > 0)) {
                        c2244r0 = mo8468l;
                        i = i3;
                        c2396g = c2396g2;
                    }
                }
            }
        }
        if (c2244r0 == null) {
            return null;
        }
        return Pair.create(new AbstractC2399h.C2400a(c2244r0, i), (C2396g) C2427f.m11766e(c2396g));
    }

    /* renamed from: I */
    protected AbstractC2399h.C2400a mo8762I(C2247s0 c2247s0, int[][] iArr, int i, C2391d c2391d, boolean z) {
        AbstractC2399h.C2400a m11559C = (c2391d.f10268I || c2391d.f10267H || !z) ? null : m11559C(c2247s0, iArr, i, c2391d);
        return m11559C == null ? m11560F(c2247s0, iArr, c2391d) : m11559C;
    }

    /* renamed from: J */
    public void mo8763J(C2391d c2391d) {
        C2427f.m11766e(c2391d);
        if (!this.f10244h.getAndSet(c2391d).equals(c2391d)) {
            mo8824c();
        }
    }

    /* renamed from: K */
    public void mo8764K(C2393e c2393e) {
        mo8763J(c2393e.mo8783a());
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2403j
    /* renamed from: j */
    protected final Pair<C2498t1[], AbstractC2399h[]> mo8765j(AbstractC2403j.C2404a c2404a, int[][][] iArr, int[] iArr2, AbstractC2198e0.C2199a c2199a, AbstractC2521y1 abstractC2521y1) {
        C2391d c2391d = this.f10244h.get();
        int mo8810c = c2404a.mo8810c();
        AbstractC2399h.C2400a[] mo8758D = mo8758D(c2404a, iArr, iArr2, c2391d);
        int i = 0;
        while (true) {
            AbstractC2399h.C2400a c2400a = null;
            if (i >= mo8810c) {
                break;
            }
            if (c2391d.mo8772I(i)) {
                mo8758D[i] = null;
            } else {
                C2247s0 mo8812e = c2404a.mo8812e(i);
                if (c2391d.mo8774K(i, mo8812e)) {
                    C2394f mo8773J = c2391d.mo8773J(i, mo8812e);
                    if (mo8773J != null) {
                        c2400a = new AbstractC2399h.C2400a(mo8812e.mo8468l(mo8773J.f10320a), mo8773J.f10321b, mo8773J.f10323d, Integer.valueOf(mo8773J.f10324e));
                    }
                    mo8758D[i] = c2400a;
                }
            }
            i++;
        }
        AbstractC2399h[] mo8740a = this.f10243g.mo8740a(mo8758D, mo8822a(), c2199a, abstractC2521y1);
        C2498t1[] c2498t1Arr = new C2498t1[mo8810c];
        for (int i2 = 0; i2 < mo8810c; i2++) {
            c2498t1Arr[i2] = !c2391d.mo8772I(i2) && (c2404a.mo8811d(i2) == 7 || mo8740a[i2] != null) ? C2498t1.f10639a : null;
        }
        if (c2391d.f10270K) {
            m11575z(c2404a, iArr, c2498t1Arr, mo8740a);
        }
        return Pair.create(c2498t1Arr, mo8740a);
    }

    /* renamed from: s */
    public C2391d mo8766s() {
        return this.f10244h.get();
    }
}
