package p063c.p120j.p121a.p122a.p166o2;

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
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C2526r1;
import p063c.p120j.p121a.p122a.C2540t1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2445j;
import p063c.p120j.p121a.p122a.p166o2.C2425d;
import p063c.p120j.p121a.p122a.p166o2.C2449m;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2726i0;
import p063c.p120j.p184b.p186b.AbstractC2739l;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import p063c.p120j.p184b.p188d.C2788c;

/* renamed from: c.j.a.a.o2.f */
/* loaded from: classes.dex */
public class C2429f extends AbstractC2445j {

    /* renamed from: d */
    private static final int[] f10274d = new int[0];

    /* renamed from: e */
    private static final AbstractC2726i0<Integer> f10275e = AbstractC2726i0.m17287a(C2424c.f10246a);

    /* renamed from: f */
    private static final AbstractC2726i0<Integer> f10276f = AbstractC2726i0.m17287a(C2423b.f10245a);

    /* renamed from: g */
    private final AbstractC2441h.AbstractC2443b f10277g;

    /* renamed from: h */
    private final AtomicReference<C2433d> f10278h;

    /* renamed from: c.j.a.a.o2.f$b */
    /* loaded from: classes.dex */
    public static final class C2431b implements Comparable<C2431b> {

        /* renamed from: a */
        public final boolean f10279a;

        /* renamed from: b */
        private final String f10280b;

        /* renamed from: c */
        private final C2433d f10281c;

        /* renamed from: d */
        private final boolean f10282d;

        /* renamed from: e */
        private final int f10283e;

        /* renamed from: f */
        private final int f10284f;

        /* renamed from: g */
        private final int f10285g;

        /* renamed from: h */
        private final int f10286h;

        /* renamed from: i */
        private final int f10287i;

        /* renamed from: j */
        private final boolean f10288j;

        /* renamed from: k */
        private final int f10289k;

        /* renamed from: l */
        private final int f10290l;

        /* renamed from: m */
        private final int f10291m;

        /* renamed from: n */
        private final int f10292n;

        public C2431b(C2545v0 c2545v0, C2433d c2433d, int i) {
            int i2;
            int i3;
            int i4;
            this.f10281c = c2433d;
            this.f10280b = C2429f.m18761A(c2545v0.f10687c);
            int i5 = 0;
            this.f10282d = C2429f.m18740u(i, false);
            int i6 = 0;
            while (true) {
                int size = c2433d.f10394c.size();
                i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                if (i6 >= size) {
                    i6 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    i3 = 0;
                    break;
                }
                i3 = C2429f.m18744q(c2545v0, c2433d.f10394c.get(i6), false);
                if (i3 > 0) {
                    break;
                }
                i6++;
            }
            this.f10284f = i6;
            this.f10283e = i3;
            this.f10285g = Integer.bitCount(c2545v0.f10689e & c2433d.f10395d);
            boolean z = true;
            this.f10288j = (c2545v0.f10688d & 1) != 0;
            int i7 = c2545v0.f10709y;
            this.f10289k = i7;
            this.f10290l = c2545v0.f10710z;
            int i8 = c2545v0.f10692h;
            this.f10291m = i8;
            if ((i8 != -1 && i8 > c2433d.f10324z) || (i7 != -1 && i7 > c2433d.f10323y)) {
                z = false;
            }
            this.f10279a = z;
            String[] m18401e0 = C2500p0.m18401e0();
            int i9 = 0;
            while (true) {
                if (i9 >= m18401e0.length) {
                    i9 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    i4 = 0;
                    break;
                }
                i4 = C2429f.m18744q(c2545v0, m18401e0[i9], false);
                if (i4 > 0) {
                    break;
                }
                i9++;
            }
            this.f10286h = i9;
            this.f10287i = i4;
            while (true) {
                if (i5 < c2433d.f10300G.size()) {
                    String str = c2545v0.f10696l;
                    if (str != null && str.equals(c2433d.f10300G.get(i5))) {
                        i2 = i5;
                        break;
                    }
                    i5++;
                } else {
                    break;
                }
            }
            this.f10292n = i2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2431b c2431b) {
            AbstractC2726i0 mo17221f = (!this.f10279a || !this.f10282d) ? C2429f.f10275e.mo17221f() : C2429f.f10275e;
            AbstractC2739l mo17239f = AbstractC2739l.m17243j().mo17238g(this.f10282d, c2431b.f10282d).mo17239f(Integer.valueOf(this.f10284f), Integer.valueOf(c2431b.f10284f), AbstractC2726i0.m17285c().mo17221f()).mo17241d(this.f10283e, c2431b.f10283e).mo17241d(this.f10285g, c2431b.f10285g).mo17238g(this.f10279a, c2431b.f10279a).mo17239f(Integer.valueOf(this.f10292n), Integer.valueOf(c2431b.f10292n), AbstractC2726i0.m17285c().mo17221f()).mo17239f(Integer.valueOf(this.f10291m), Integer.valueOf(c2431b.f10291m), this.f10281c.f10301H ? C2429f.f10275e.mo17221f() : C2429f.f10276f).mo17238g(this.f10288j, c2431b.f10288j).mo17239f(Integer.valueOf(this.f10286h), Integer.valueOf(c2431b.f10286h), AbstractC2726i0.m17285c().mo17221f()).mo17241d(this.f10287i, c2431b.f10287i).mo17239f(Integer.valueOf(this.f10289k), Integer.valueOf(c2431b.f10289k), mo17221f).mo17239f(Integer.valueOf(this.f10290l), Integer.valueOf(c2431b.f10290l), mo17221f);
            Integer valueOf = Integer.valueOf(this.f10291m);
            Integer valueOf2 = Integer.valueOf(c2431b.f10291m);
            if (!C2500p0.m18408b(this.f10280b, c2431b.f10280b)) {
                mo17221f = C2429f.f10276f;
            }
            return mo17239f.mo17239f(valueOf, valueOf2, mo17221f).mo17236i();
        }
    }

    /* renamed from: c.j.a.a.o2.f$c */
    /* loaded from: classes.dex */
    public static final class C2432c implements Comparable<C2432c> {

        /* renamed from: a */
        private final boolean f10293a;

        /* renamed from: b */
        private final boolean f10294b;

        public C2432c(C2545v0 c2545v0, int i) {
            this.f10293a = (c2545v0.f10688d & 1) == 0 ? false : true;
            this.f10294b = C2429f.m18740u(i, false);
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2432c c2432c) {
            return AbstractC2739l.m17243j().mo17238g(this.f10294b, c2432c.f10294b).mo17238g(this.f10293a, c2432c.f10293a).mo17236i();
        }
    }

    /* renamed from: c.j.a.a.o2.f$d */
    /* loaded from: classes.dex */
    public static final class C2433d extends C2449m {

        /* renamed from: A */
        public final boolean f10296A;

        /* renamed from: B */
        public final boolean f10297B;

        /* renamed from: C */
        public final boolean f10298C;

        /* renamed from: D */
        public final boolean f10299D;

        /* renamed from: G */
        public final AbstractC2758q<String> f10300G;

        /* renamed from: H */
        public final boolean f10301H;

        /* renamed from: I */
        public final boolean f10302I;

        /* renamed from: J */
        public final boolean f10303J;

        /* renamed from: K */
        public final boolean f10304K;

        /* renamed from: L */
        public final boolean f10305L;

        /* renamed from: M */
        private final SparseArray<Map<C2289s0, C2436f>> f10306M;

        /* renamed from: N */
        private final SparseBooleanArray f10307N;

        /* renamed from: j */
        public final int f10308j;

        /* renamed from: k */
        public final int f10309k;

        /* renamed from: l */
        public final int f10310l;

        /* renamed from: m */
        public final int f10311m;

        /* renamed from: n */
        public final int f10312n;

        /* renamed from: o */
        public final int f10313o;

        /* renamed from: p */
        public final int f10314p;

        /* renamed from: q */
        public final int f10315q;

        /* renamed from: r */
        public final boolean f10316r;

        /* renamed from: s */
        public final boolean f10317s;

        /* renamed from: t */
        public final boolean f10318t;

        /* renamed from: u */
        public final int f10319u;

        /* renamed from: v */
        public final int f10320v;

        /* renamed from: w */
        public final boolean f10321w;

        /* renamed from: x */
        public final AbstractC2758q<String> f10322x;

        /* renamed from: y */
        public final int f10323y;

        /* renamed from: z */
        public final int f10324z;

        /* renamed from: i */
        public static final C2433d f10295i = new C2435e().mo18668a();
        public static final Parcelable.Creator<C2433d> CREATOR = new C2434a();

        /* renamed from: c.j.a.a.o2.f$d$a */
        /* loaded from: classes.dex */
        class C2434a implements Parcelable.Creator<C2433d> {
            C2434a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2433d createFromParcel(Parcel parcel) {
                return new C2433d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2433d[] newArray(int i) {
                return new C2433d[i];
            }
        }

        C2433d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, int i9, int i10, boolean z4, AbstractC2758q<String> abstractC2758q, AbstractC2758q<String> abstractC2758q2, int i11, int i12, int i13, boolean z5, boolean z6, boolean z7, boolean z8, AbstractC2758q<String> abstractC2758q3, AbstractC2758q<String> abstractC2758q4, int i14, boolean z9, int i15, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, SparseArray<Map<C2289s0, C2436f>> sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(abstractC2758q2, i11, abstractC2758q4, i14, z9, i15);
            this.f10308j = i;
            this.f10309k = i2;
            this.f10310l = i3;
            this.f10311m = i4;
            this.f10312n = i5;
            this.f10313o = i6;
            this.f10314p = i7;
            this.f10315q = i8;
            this.f10316r = z;
            this.f10317s = z2;
            this.f10318t = z3;
            this.f10319u = i9;
            this.f10320v = i10;
            this.f10321w = z4;
            this.f10322x = abstractC2758q;
            this.f10323y = i12;
            this.f10324z = i13;
            this.f10296A = z5;
            this.f10297B = z6;
            this.f10298C = z7;
            this.f10299D = z8;
            this.f10300G = abstractC2758q3;
            this.f10301H = z10;
            this.f10302I = z11;
            this.f10303J = z12;
            this.f10304K = z13;
            this.f10305L = z14;
            this.f10306M = sparseArray;
            this.f10307N = sparseBooleanArray;
        }

        C2433d(Parcel parcel) {
            super(parcel);
            this.f10308j = parcel.readInt();
            this.f10309k = parcel.readInt();
            this.f10310l = parcel.readInt();
            this.f10311m = parcel.readInt();
            this.f10312n = parcel.readInt();
            this.f10313o = parcel.readInt();
            this.f10314p = parcel.readInt();
            this.f10315q = parcel.readInt();
            this.f10316r = C2500p0.m18449G0(parcel);
            this.f10317s = C2500p0.m18449G0(parcel);
            this.f10318t = C2500p0.m18449G0(parcel);
            this.f10319u = parcel.readInt();
            this.f10320v = parcel.readInt();
            this.f10321w = C2500p0.m18449G0(parcel);
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, null);
            this.f10322x = AbstractC2758q.m17209m(arrayList);
            this.f10323y = parcel.readInt();
            this.f10324z = parcel.readInt();
            this.f10296A = C2500p0.m18449G0(parcel);
            this.f10297B = C2500p0.m18449G0(parcel);
            this.f10298C = C2500p0.m18449G0(parcel);
            this.f10299D = C2500p0.m18449G0(parcel);
            ArrayList arrayList2 = new ArrayList();
            parcel.readList(arrayList2, null);
            this.f10300G = AbstractC2758q.m17209m(arrayList2);
            this.f10301H = C2500p0.m18449G0(parcel);
            this.f10302I = C2500p0.m18449G0(parcel);
            this.f10303J = C2500p0.m18449G0(parcel);
            this.f10304K = C2500p0.m18449G0(parcel);
            this.f10305L = C2500p0.m18449G0(parcel);
            this.f10306M = m18723L(parcel);
            this.f10307N = (SparseBooleanArray) C2500p0.m18394i(parcel.readSparseBooleanArray());
        }

        /* renamed from: D */
        private static boolean m18731D(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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
        private static boolean m18730E(SparseArray<Map<C2289s0, C2436f>> sparseArray, SparseArray<Map<C2289s0, C2436f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !m18729F(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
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
        private static boolean m18729F(Map<C2289s0, C2436f> map, Map<C2289s0, C2436f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<C2289s0, C2436f> entry : map.entrySet()) {
                C2289s0 key = entry.getKey();
                if (!map2.containsKey(key) || !C2500p0.m18408b(entry.getValue(), map2.get(key))) {
                    return false;
                }
                while (r4.hasNext()) {
                }
            }
            return true;
        }

        /* renamed from: H */
        public static C2433d m18727H(Context context) {
            return new C2435e(context).mo18668a();
        }

        /* renamed from: L */
        private static SparseArray<Map<C2289s0, C2436f>> m18723L(Parcel parcel) {
            int readInt = parcel.readInt();
            SparseArray<Map<C2289s0, C2436f>> sparseArray = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                HashMap hashMap = new HashMap(readInt3);
                for (int i2 = 0; i2 < readInt3; i2++) {
                    hashMap.put((C2289s0) C2469f.m18567e((C2289s0) parcel.readParcelable(C2289s0.class.getClassLoader())), (C2436f) parcel.readParcelable(C2436f.class.getClassLoader()));
                }
                sparseArray.put(readInt2, hashMap);
            }
            return sparseArray;
        }

        /* renamed from: M */
        private static void m18722M(Parcel parcel, SparseArray<Map<C2289s0, C2436f>> sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                Map<C2289s0, C2436f> valueAt = sparseArray.valueAt(i);
                int size2 = valueAt.size();
                parcel.writeInt(keyAt);
                parcel.writeInt(size2);
                for (Map.Entry<C2289s0, C2436f> entry : valueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        /* renamed from: G */
        public C2435e m18728G() {
            return new C2435e(this);
        }

        /* renamed from: I */
        public final boolean m18726I(int i) {
            return this.f10307N.get(i);
        }

        /* renamed from: J */
        public final C2436f m18725J(int i, C2289s0 c2289s0) {
            Map<C2289s0, C2436f> map = this.f10306M.get(i);
            if (map != null) {
                return map.get(c2289s0);
            }
            return null;
        }

        /* renamed from: K */
        public final boolean m18724K(int i, C2289s0 c2289s0) {
            Map<C2289s0, C2436f> map = this.f10306M.get(i);
            return map != null && map.containsKey(c2289s0);
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.C2449m, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.C2449m
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2433d.class != obj.getClass()) {
                return false;
            }
            C2433d c2433d = (C2433d) obj;
            return super.equals(obj) && this.f10308j == c2433d.f10308j && this.f10309k == c2433d.f10309k && this.f10310l == c2433d.f10310l && this.f10311m == c2433d.f10311m && this.f10312n == c2433d.f10312n && this.f10313o == c2433d.f10313o && this.f10314p == c2433d.f10314p && this.f10315q == c2433d.f10315q && this.f10316r == c2433d.f10316r && this.f10317s == c2433d.f10317s && this.f10318t == c2433d.f10318t && this.f10321w == c2433d.f10321w && this.f10319u == c2433d.f10319u && this.f10320v == c2433d.f10320v && this.f10322x.equals(c2433d.f10322x) && this.f10323y == c2433d.f10323y && this.f10324z == c2433d.f10324z && this.f10296A == c2433d.f10296A && this.f10297B == c2433d.f10297B && this.f10298C == c2433d.f10298C && this.f10299D == c2433d.f10299D && this.f10300G.equals(c2433d.f10300G) && this.f10301H == c2433d.f10301H && this.f10302I == c2433d.f10302I && this.f10303J == c2433d.f10303J && this.f10304K == c2433d.f10304K && this.f10305L == c2433d.f10305L && m18731D(this.f10307N, c2433d.f10307N) && m18730E(this.f10306M, c2433d.f10306M);
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.C2449m
        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.f10308j) * 31) + this.f10309k) * 31) + this.f10310l) * 31) + this.f10311m) * 31) + this.f10312n) * 31) + this.f10313o) * 31) + this.f10314p) * 31) + this.f10315q) * 31) + (this.f10316r ? 1 : 0)) * 31) + (this.f10317s ? 1 : 0)) * 31) + (this.f10318t ? 1 : 0)) * 31) + (this.f10321w ? 1 : 0)) * 31) + this.f10319u) * 31) + this.f10320v) * 31) + this.f10322x.hashCode()) * 31) + this.f10323y) * 31) + this.f10324z) * 31) + (this.f10296A ? 1 : 0)) * 31) + (this.f10297B ? 1 : 0)) * 31) + (this.f10298C ? 1 : 0)) * 31) + (this.f10299D ? 1 : 0)) * 31) + this.f10300G.hashCode()) * 31) + (this.f10301H ? 1 : 0)) * 31) + (this.f10302I ? 1 : 0)) * 31) + (this.f10303J ? 1 : 0)) * 31) + (this.f10304K ? 1 : 0)) * 31) + (this.f10305L ? 1 : 0);
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.C2449m, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f10308j);
            parcel.writeInt(this.f10309k);
            parcel.writeInt(this.f10310l);
            parcel.writeInt(this.f10311m);
            parcel.writeInt(this.f10312n);
            parcel.writeInt(this.f10313o);
            parcel.writeInt(this.f10314p);
            parcel.writeInt(this.f10315q);
            C2500p0.m18411Z0(parcel, this.f10316r);
            C2500p0.m18411Z0(parcel, this.f10317s);
            C2500p0.m18411Z0(parcel, this.f10318t);
            parcel.writeInt(this.f10319u);
            parcel.writeInt(this.f10320v);
            C2500p0.m18411Z0(parcel, this.f10321w);
            parcel.writeList(this.f10322x);
            parcel.writeInt(this.f10323y);
            parcel.writeInt(this.f10324z);
            C2500p0.m18411Z0(parcel, this.f10296A);
            C2500p0.m18411Z0(parcel, this.f10297B);
            C2500p0.m18411Z0(parcel, this.f10298C);
            C2500p0.m18411Z0(parcel, this.f10299D);
            parcel.writeList(this.f10300G);
            C2500p0.m18411Z0(parcel, this.f10301H);
            C2500p0.m18411Z0(parcel, this.f10302I);
            C2500p0.m18411Z0(parcel, this.f10303J);
            C2500p0.m18411Z0(parcel, this.f10304K);
            C2500p0.m18411Z0(parcel, this.f10305L);
            m18722M(parcel, this.f10306M);
            parcel.writeSparseBooleanArray(this.f10307N);
        }
    }

    /* renamed from: c.j.a.a.o2.f$e */
    /* loaded from: classes.dex */
    public static final class C2435e extends C2449m.C2451b {

        /* renamed from: A */
        private boolean f10325A;

        /* renamed from: B */
        private AbstractC2758q<String> f10326B;

        /* renamed from: C */
        private boolean f10327C;

        /* renamed from: D */
        private boolean f10328D;

        /* renamed from: E */
        private boolean f10329E;

        /* renamed from: F */
        private boolean f10330F;

        /* renamed from: G */
        private boolean f10331G;

        /* renamed from: H */
        private final SparseArray<Map<C2289s0, C2436f>> f10332H;

        /* renamed from: I */
        private final SparseBooleanArray f10333I;

        /* renamed from: g */
        private int f10334g;

        /* renamed from: h */
        private int f10335h;

        /* renamed from: i */
        private int f10336i;

        /* renamed from: j */
        private int f10337j;

        /* renamed from: k */
        private int f10338k;

        /* renamed from: l */
        private int f10339l;

        /* renamed from: m */
        private int f10340m;

        /* renamed from: n */
        private int f10341n;

        /* renamed from: o */
        private boolean f10342o;

        /* renamed from: p */
        private boolean f10343p;

        /* renamed from: q */
        private boolean f10344q;

        /* renamed from: r */
        private int f10345r;

        /* renamed from: s */
        private int f10346s;

        /* renamed from: t */
        private boolean f10347t;

        /* renamed from: u */
        private AbstractC2758q<String> f10348u;

        /* renamed from: v */
        private int f10349v;

        /* renamed from: w */
        private int f10350w;

        /* renamed from: x */
        private boolean f10351x;

        /* renamed from: y */
        private boolean f10352y;

        /* renamed from: z */
        private boolean f10353z;

        @Deprecated
        public C2435e() {
            m18715g();
            this.f10332H = new SparseArray<>();
            this.f10333I = new SparseBooleanArray();
        }

        public C2435e(Context context) {
            super(context);
            m18715g();
            this.f10332H = new SparseArray<>();
            this.f10333I = new SparseBooleanArray();
            m18710l(context, true);
        }

        private C2435e(C2433d c2433d) {
            super(c2433d);
            this.f10334g = c2433d.f10308j;
            this.f10335h = c2433d.f10309k;
            this.f10336i = c2433d.f10310l;
            this.f10337j = c2433d.f10311m;
            this.f10338k = c2433d.f10312n;
            this.f10339l = c2433d.f10313o;
            this.f10340m = c2433d.f10314p;
            this.f10341n = c2433d.f10315q;
            this.f10342o = c2433d.f10316r;
            this.f10343p = c2433d.f10317s;
            this.f10344q = c2433d.f10318t;
            this.f10345r = c2433d.f10319u;
            this.f10346s = c2433d.f10320v;
            this.f10347t = c2433d.f10321w;
            this.f10348u = c2433d.f10322x;
            this.f10349v = c2433d.f10323y;
            this.f10350w = c2433d.f10324z;
            this.f10351x = c2433d.f10296A;
            this.f10352y = c2433d.f10297B;
            this.f10353z = c2433d.f10298C;
            this.f10325A = c2433d.f10299D;
            this.f10326B = c2433d.f10300G;
            this.f10327C = c2433d.f10301H;
            this.f10328D = c2433d.f10302I;
            this.f10329E = c2433d.f10303J;
            this.f10330F = c2433d.f10304K;
            this.f10331G = c2433d.f10305L;
            this.f10332H = m18716f(c2433d.f10306M);
            this.f10333I = c2433d.f10307N.clone();
        }

        /* renamed from: f */
        private static SparseArray<Map<C2289s0, C2436f>> m18716f(SparseArray<Map<C2289s0, C2436f>> sparseArray) {
            SparseArray<Map<C2289s0, C2436f>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }

        @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioMimeTypes"})
        /* renamed from: g */
        private void m18715g() {
            this.f10334g = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10335h = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10336i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10337j = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10342o = true;
            this.f10343p = false;
            this.f10344q = true;
            this.f10345r = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10346s = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10347t = true;
            this.f10348u = AbstractC2758q.m17206p();
            this.f10349v = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10350w = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10351x = true;
            this.f10352y = false;
            this.f10353z = false;
            this.f10325A = false;
            this.f10326B = AbstractC2758q.m17206p();
            this.f10327C = false;
            this.f10328D = false;
            this.f10329E = true;
            this.f10330F = false;
            this.f10331G = true;
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.C2449m.C2451b
        /* renamed from: d */
        public C2433d mo18668a() {
            return new C2433d(this.f10334g, this.f10335h, this.f10336i, this.f10337j, this.f10338k, this.f10339l, this.f10340m, this.f10341n, this.f10342o, this.f10343p, this.f10344q, this.f10345r, this.f10346s, this.f10347t, this.f10348u, this.f10400a, this.f10401b, this.f10349v, this.f10350w, this.f10351x, this.f10352y, this.f10353z, this.f10325A, this.f10326B, this.f10402c, this.f10403d, this.f10404e, this.f10405f, this.f10327C, this.f10328D, this.f10329E, this.f10330F, this.f10331G, this.f10332H, this.f10333I);
        }

        /* renamed from: e */
        public final C2435e m18717e(int i) {
            Map<C2289s0, C2436f> map = this.f10332H.get(i);
            if (map != null && !map.isEmpty()) {
                this.f10332H.remove(i);
            }
            return this;
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.C2449m.C2451b
        /* renamed from: h */
        public C2435e mo18667b(Context context) {
            super.mo18667b(context);
            return this;
        }

        /* renamed from: i */
        public final C2435e m18713i(int i, boolean z) {
            if (this.f10333I.get(i) == z) {
                return this;
            }
            if (z) {
                this.f10333I.put(i, true);
            } else {
                this.f10333I.delete(i);
            }
            return this;
        }

        /* renamed from: j */
        public final C2435e m18712j(int i, C2289s0 c2289s0, C2436f c2436f) {
            Map<C2289s0, C2436f> map = this.f10332H.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.f10332H.put(i, map);
            }
            if (!map.containsKey(c2289s0) || !C2500p0.m18408b(map.get(c2289s0), c2436f)) {
                map.put(c2289s0, c2436f);
                return this;
            }
            return this;
        }

        /* renamed from: k */
        public C2435e m18711k(int i, int i2, boolean z) {
            this.f10345r = i;
            this.f10346s = i2;
            this.f10347t = z;
            return this;
        }

        /* renamed from: l */
        public C2435e m18710l(Context context, boolean z) {
            Point m18438M = C2500p0.m18438M(context);
            return m18711k(m18438M.x, m18438M.y, z);
        }
    }

    /* renamed from: c.j.a.a.o2.f$f */
    /* loaded from: classes.dex */
    public static final class C2436f implements Parcelable {
        public static final Parcelable.Creator<C2436f> CREATOR = new C2437a();

        /* renamed from: a */
        public final int f10354a;

        /* renamed from: b */
        public final int[] f10355b;

        /* renamed from: c */
        public final int f10356c;

        /* renamed from: d */
        public final int f10357d;

        /* renamed from: e */
        public final int f10358e;

        /* renamed from: c.j.a.a.o2.f$f$a */
        /* loaded from: classes.dex */
        class C2437a implements Parcelable.Creator<C2436f> {
            C2437a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2436f createFromParcel(Parcel parcel) {
                return new C2436f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2436f[] newArray(int i) {
                return new C2436f[i];
            }
        }

        public C2436f(int i, int... iArr) {
            this(i, iArr, 2, 0);
        }

        public C2436f(int i, int[] iArr, int i2, int i3) {
            this.f10354a = i;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f10355b = copyOf;
            this.f10356c = iArr.length;
            this.f10357d = i2;
            this.f10358e = i3;
            Arrays.sort(copyOf);
        }

        C2436f(Parcel parcel) {
            this.f10354a = parcel.readInt();
            int readByte = parcel.readByte();
            this.f10356c = readByte;
            int[] iArr = new int[readByte];
            this.f10355b = iArr;
            parcel.readIntArray(iArr);
            this.f10357d = parcel.readInt();
            this.f10358e = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2436f.class != obj.getClass()) {
                return false;
            }
            C2436f c2436f = (C2436f) obj;
            return this.f10354a == c2436f.f10354a && Arrays.equals(this.f10355b, c2436f.f10355b) && this.f10357d == c2436f.f10357d && this.f10358e == c2436f.f10358e;
        }

        public int hashCode() {
            return (((((this.f10354a * 31) + Arrays.hashCode(this.f10355b)) * 31) + this.f10357d) * 31) + this.f10358e;
        }

        /* renamed from: n */
        public boolean m18709n(int i) {
            for (int i2 : this.f10355b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f10354a);
            parcel.writeInt(this.f10355b.length);
            parcel.writeIntArray(this.f10355b);
            parcel.writeInt(this.f10357d);
            parcel.writeInt(this.f10358e);
        }
    }

    /* renamed from: c.j.a.a.o2.f$g */
    /* loaded from: classes.dex */
    public static final class C2438g implements Comparable<C2438g> {

        /* renamed from: a */
        public final boolean f10359a;

        /* renamed from: b */
        private final boolean f10360b;

        /* renamed from: c */
        private final boolean f10361c;

        /* renamed from: d */
        private final boolean f10362d;

        /* renamed from: e */
        private final int f10363e;

        /* renamed from: f */
        private final int f10364f;

        /* renamed from: g */
        private final int f10365g;

        /* renamed from: h */
        private final int f10366h;

        /* renamed from: i */
        private final boolean f10367i;

        public C2438g(C2545v0 c2545v0, C2433d c2433d, int i, String str) {
            int i2;
            boolean z = false;
            this.f10360b = C2429f.m18740u(i, false);
            int i3 = c2545v0.f10688d & (~c2433d.f10399h);
            this.f10361c = (i3 & 1) != 0;
            this.f10362d = (i3 & 2) != 0;
            int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            AbstractC2758q<String> m17205q = c2433d.f10396e.isEmpty() ? AbstractC2758q.m17205q("") : c2433d.f10396e;
            int i5 = 0;
            while (true) {
                if (i5 >= m17205q.size()) {
                    i2 = 0;
                    break;
                }
                i2 = C2429f.m18744q(c2545v0, m17205q.get(i5), c2433d.f10398g);
                if (i2 > 0) {
                    i4 = i5;
                    break;
                }
                i5++;
            }
            this.f10363e = i4;
            this.f10364f = i2;
            int bitCount = Integer.bitCount(c2545v0.f10689e & c2433d.f10397f);
            this.f10365g = bitCount;
            this.f10367i = (c2545v0.f10689e & 1088) != 0;
            int m18744q = C2429f.m18744q(c2545v0, str, C2429f.m18761A(str) == null);
            this.f10366h = m18744q;
            if (i2 > 0 || ((c2433d.f10396e.isEmpty() && bitCount > 0) || this.f10361c || (this.f10362d && m18744q > 0))) {
                z = true;
            }
            this.f10359a = z;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2438g c2438g) {
            AbstractC2739l mo17241d = AbstractC2739l.m17243j().mo17238g(this.f10360b, c2438g.f10360b).mo17239f(Integer.valueOf(this.f10363e), Integer.valueOf(c2438g.f10363e), AbstractC2726i0.m17285c().mo17221f()).mo17241d(this.f10364f, c2438g.f10364f).mo17241d(this.f10365g, c2438g.f10365g).mo17238g(this.f10361c, c2438g.f10361c).mo17239f(Boolean.valueOf(this.f10362d), Boolean.valueOf(c2438g.f10362d), this.f10364f == 0 ? AbstractC2726i0.m17285c() : AbstractC2726i0.m17285c().mo17221f()).mo17241d(this.f10366h, c2438g.f10366h);
            if (this.f10365g == 0) {
                mo17241d = mo17241d.mo17237h(this.f10367i, c2438g.f10367i);
            }
            return mo17241d.mo17236i();
        }
    }

    /* renamed from: c.j.a.a.o2.f$h */
    /* loaded from: classes.dex */
    public static final class C2439h implements Comparable<C2439h> {

        /* renamed from: a */
        public final boolean f10368a;

        /* renamed from: b */
        private final C2433d f10369b;

        /* renamed from: c */
        private final boolean f10370c;

        /* renamed from: d */
        private final boolean f10371d;

        /* renamed from: e */
        private final int f10372e;

        /* renamed from: f */
        private final int f10373f;

        /* renamed from: g */
        private final int f10374g;

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0053, code lost:
            if (r10 < r8.f10314p) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
            if (r10 < r8.f10315q) goto L54;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0091 A[EDGE_INSN: B:53:0x0091->B:47:0x0091 ?: BREAK  , SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2439h(C2545v0 c2545v0, C2433d c2433d, int i, boolean z) {
            boolean z2;
            int i2;
            int i3;
            float f;
            int i4;
            int i5;
            int i6;
            int i7;
            this.f10369b = c2433d;
            boolean z3 = true;
            int i8 = 0;
            if (z && (((i5 = c2545v0.f10701q) == -1 || i5 <= c2433d.f10308j) && ((i6 = c2545v0.f10702r) == -1 || i6 <= c2433d.f10309k))) {
                float f2 = c2545v0.f10703s;
                if ((f2 == -1.0f || f2 <= c2433d.f10310l) && ((i7 = c2545v0.f10692h) == -1 || i7 <= c2433d.f10311m)) {
                    z2 = true;
                    this.f10368a = z2;
                    if (z && (((i2 = c2545v0.f10701q) == -1 || i2 >= c2433d.f10312n) && ((i3 = c2545v0.f10702r) == -1 || i3 >= c2433d.f10313o))) {
                        f = c2545v0.f10703s;
                        if (f != -1.0f) {
                        }
                        i4 = c2545v0.f10692h;
                        if (i4 != -1) {
                        }
                        this.f10370c = z3;
                        this.f10371d = C2429f.m18740u(i, false);
                        this.f10372e = c2545v0.f10692h;
                        this.f10373f = c2545v0.m18056D();
                        int i9 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                        while (true) {
                            if (i8 < c2433d.f10322x.size()) {
                                String str = c2545v0.f10696l;
                                if (str != null && str.equals(c2433d.f10322x.get(i8))) {
                                    i9 = i8;
                                    break;
                                }
                                i8++;
                            } else {
                                break;
                            }
                        }
                        this.f10374g = i9;
                    }
                    z3 = false;
                    this.f10370c = z3;
                    this.f10371d = C2429f.m18740u(i, false);
                    this.f10372e = c2545v0.f10692h;
                    this.f10373f = c2545v0.m18056D();
                    int i92 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    while (true) {
                        if (i8 < c2433d.f10322x.size()) {
                        }
                        i8++;
                    }
                    this.f10374g = i92;
                }
            }
            z2 = false;
            this.f10368a = z2;
            if (z) {
                f = c2545v0.f10703s;
                if (f != -1.0f) {
                }
                i4 = c2545v0.f10692h;
                if (i4 != -1) {
                }
                this.f10370c = z3;
                this.f10371d = C2429f.m18740u(i, false);
                this.f10372e = c2545v0.f10692h;
                this.f10373f = c2545v0.m18056D();
                int i922 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                while (true) {
                    if (i8 < c2433d.f10322x.size()) {
                    }
                    i8++;
                }
                this.f10374g = i922;
            }
            z3 = false;
            this.f10370c = z3;
            this.f10371d = C2429f.m18740u(i, false);
            this.f10372e = c2545v0.f10692h;
            this.f10373f = c2545v0.m18056D();
            int i9222 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            while (true) {
                if (i8 < c2433d.f10322x.size()) {
                }
                i8++;
            }
            this.f10374g = i9222;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2439h c2439h) {
            AbstractC2726i0 mo17221f = (!this.f10368a || !this.f10371d) ? C2429f.f10275e.mo17221f() : C2429f.f10275e;
            return AbstractC2739l.m17243j().mo17238g(this.f10371d, c2439h.f10371d).mo17238g(this.f10368a, c2439h.f10368a).mo17238g(this.f10370c, c2439h.f10370c).mo17239f(Integer.valueOf(this.f10374g), Integer.valueOf(c2439h.f10374g), AbstractC2726i0.m17285c().mo17221f()).mo17239f(Integer.valueOf(this.f10372e), Integer.valueOf(c2439h.f10372e), this.f10369b.f10301H ? C2429f.f10275e.mo17221f() : C2429f.f10276f).mo17239f(Integer.valueOf(this.f10373f), Integer.valueOf(c2439h.f10373f), mo17221f).mo17239f(Integer.valueOf(this.f10372e), Integer.valueOf(c2439h.f10372e), mo17221f).mo17236i();
        }
    }

    @Deprecated
    public C2429f() {
        this(C2433d.f10295i, new C2425d.C2427b());
    }

    public C2429f(Context context) {
        this(context, new C2425d.C2427b());
    }

    public C2429f(Context context, AbstractC2441h.AbstractC2443b abstractC2443b) {
        this(C2433d.m18727H(context), abstractC2443b);
    }

    public C2429f(C2433d c2433d, AbstractC2441h.AbstractC2443b abstractC2443b) {
        this.f10277g = abstractC2443b;
        this.f10278h = new AtomicReference<>(c2433d);
    }

    /* renamed from: A */
    protected static String m18761A(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* renamed from: B */
    private static boolean m18760B(int[][] iArr, C2289s0 c2289s0, AbstractC2441h abstractC2441h) {
        if (abstractC2441h == null) {
            return false;
        }
        int m19267C = c2289s0.m19267C(abstractC2441h.mo18676a());
        for (int i = 0; i < abstractC2441h.length(); i++) {
            if (C2526r1.m18191e(iArr[m19267C][abstractC2441h.mo18674i(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: C */
    private static AbstractC2441h.C2442a m18759C(C2289s0 c2289s0, int[][] iArr, int i, C2433d c2433d) {
        C2289s0 c2289s02 = c2289s0;
        C2433d c2433d2 = c2433d;
        int i2 = c2433d2.f10318t ? 24 : 16;
        boolean z = c2433d2.f10317s && (i & i2) != 0;
        int i3 = 0;
        while (i3 < c2289s02.f9668b) {
            C2286r0 m19265n = c2289s02.m19265n(i3);
            int i4 = i3;
            int[] m18745p = m18745p(m19265n, iArr[i3], z, i2, c2433d2.f10308j, c2433d2.f10309k, c2433d2.f10310l, c2433d2.f10311m, c2433d2.f10312n, c2433d2.f10313o, c2433d2.f10314p, c2433d2.f10315q, c2433d2.f10319u, c2433d2.f10320v, c2433d2.f10321w);
            if (m18745p.length > 0) {
                return new AbstractC2441h.C2442a(m19265n, m18745p);
            }
            i3 = i4 + 1;
            c2289s02 = c2289s0;
            c2433d2 = c2433d;
        }
        return null;
    }

    /* renamed from: F */
    private static AbstractC2441h.C2442a m18756F(C2289s0 c2289s0, int[][] iArr, C2433d c2433d) {
        int i = -1;
        C2286r0 c2286r0 = null;
        C2439h c2439h = null;
        for (int i2 = 0; i2 < c2289s0.f9668b; i2++) {
            C2286r0 m19265n = c2289s0.m19265n(i2);
            List<Integer> m18741t = m18741t(m19265n, c2433d.f10319u, c2433d.f10320v, c2433d.f10321w);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < m19265n.f9656a; i3++) {
                C2545v0 m19271n = m19265n.m19271n(i3);
                if ((m19271n.f10689e & 16384) == 0 && m18740u(iArr2[i3], c2433d.f10303J)) {
                    C2439h c2439h2 = new C2439h(m19271n, c2433d, iArr2[i3], m18741t.contains(Integer.valueOf(i3)));
                    if ((c2439h2.f10368a || c2433d.f10316r) && (c2439h == null || c2439h2.compareTo(c2439h) > 0)) {
                        c2286r0 = m19265n;
                        i = i3;
                        c2439h = c2439h2;
                    }
                }
            }
        }
        if (c2286r0 == null) {
            return null;
        }
        return new AbstractC2441h.C2442a(c2286r0, i);
    }

    /* renamed from: m */
    private static void m18748m(C2286r0 c2286r0, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m18738w(c2286r0.m19271n(intValue), str, iArr[intValue], i, i2, i3, i4, i5, i6, i7, i8, i9)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: n */
    private static int[] m18747n(C2286r0 c2286r0, int[] iArr, int i, int i2, boolean z, boolean z2, boolean z3) {
        C2545v0 m19271n = c2286r0.m19271n(i);
        int[] iArr2 = new int[c2286r0.f9656a];
        int i3 = 0;
        for (int i4 = 0; i4 < c2286r0.f9656a; i4++) {
            if (i4 == i || m18739v(c2286r0.m19271n(i4), iArr[i4], m19271n, i2, z, z2, z3)) {
                iArr2[i3] = i4;
                i3++;
            }
        }
        return Arrays.copyOf(iArr2, i3);
    }

    /* renamed from: o */
    private static int m18746o(C2286r0 c2286r0, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List<Integer> list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int intValue = list.get(i11).intValue();
            if (m18738w(c2286r0.m19271n(intValue), str, iArr[intValue], i, i2, i3, i4, i5, i6, i7, i8, i9)) {
                i10++;
            }
        }
        return i10;
    }

    /* renamed from: p */
    private static int[] m18745p(C2286r0 c2286r0, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z2) {
        String str;
        int i12;
        int i13;
        HashSet hashSet;
        if (c2286r0.f9656a < 2) {
            return f10274d;
        }
        List<Integer> m18741t = m18741t(c2286r0, i10, i11, z2);
        if (m18741t.size() < 2) {
            return f10274d;
        }
        if (!z) {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i14 = 0;
            int i15 = 0;
            while (i15 < m18741t.size()) {
                String str3 = c2286r0.m19271n(m18741t.get(i15).intValue()).f10696l;
                if (hashSet2.add(str3)) {
                    i12 = i14;
                    i13 = i15;
                    hashSet = hashSet2;
                    int m18746o = m18746o(c2286r0, iArr, i, str3, i2, i3, i4, i5, i6, i7, i8, i9, m18741t);
                    if (m18746o > i12) {
                        i14 = m18746o;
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
        m18748m(c2286r0, iArr, i, str, i2, i3, i4, i5, i6, i7, i8, i9, m18741t);
        return m18741t.size() < 2 ? f10274d : C2788c.m17108h(m18741t);
    }

    /* renamed from: q */
    protected static int m18744q(C2545v0 c2545v0, String str, boolean z) {
        if (TextUtils.isEmpty(str) || !str.equals(c2545v0.f10687c)) {
            String m18761A = m18761A(str);
            String m18761A2 = m18761A(c2545v0.f10687c);
            if (m18761A2 == null || m18761A == null) {
                return (!z || m18761A2 != null) ? 0 : 1;
            } else if (m18761A2.startsWith(m18761A) || m18761A.startsWith(m18761A2)) {
                return 3;
            } else {
                return C2500p0.m18433O0(m18761A2, "-")[0].equals(C2500p0.m18433O0(m18761A, "-")[0]) ? 2 : 0;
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
    private static Point m18743r(boolean z, int i, int i2, int i3, int i4) {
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
        return i5 >= i6 ? new Point(i2, C2500p0.m18390k(i6, i3)) : new Point(C2500p0.m18390k(i5, i4), i);
    }

    /* renamed from: t */
    private static List<Integer> m18741t(C2286r0 c2286r0, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(c2286r0.f9656a);
        for (int i4 = 0; i4 < c2286r0.f9656a; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i5 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i6 = 0; i6 < c2286r0.f9656a; i6++) {
                C2545v0 m19271n = c2286r0.m19271n(i6);
                int i7 = m19271n.f10701q;
                if (i7 > 0 && (i3 = m19271n.f10702r) > 0) {
                    Point m18743r = m18743r(z, i, i2, i7, i3);
                    int i8 = m19271n.f10701q;
                    int i9 = m19271n.f10702r;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (m18743r.x * 0.98f)) && i9 >= ((int) (m18743r.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int m18056D = c2286r0.m19271n(((Integer) arrayList.get(size)).intValue()).m18056D();
                    if (m18056D == -1 || m18056D > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: u */
    protected static boolean m18740u(int i, boolean z) {
        int m18192d = C2526r1.m18192d(i);
        return m18192d == 4 || (z && m18192d == 3);
    }

    /* renamed from: v */
    private static boolean m18739v(C2545v0 c2545v0, int i, C2545v0 c2545v02, int i2, boolean z, boolean z2, boolean z3) {
        int i3;
        int i4;
        String str;
        int i5;
        if (!m18740u(i, false) || (i3 = c2545v0.f10692h) == -1 || i3 > i2) {
            return false;
        }
        if (!z3 && ((i5 = c2545v0.f10709y) == -1 || i5 != c2545v02.f10709y)) {
            return false;
        }
        if (!z && ((str = c2545v0.f10696l) == null || !TextUtils.equals(str, c2545v02.f10696l))) {
            return false;
        }
        return z2 || ((i4 = c2545v0.f10710z) != -1 && i4 == c2545v02.f10710z);
    }

    /* renamed from: w */
    private static boolean m18738w(C2545v0 c2545v0, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if ((c2545v0.f10689e & 16384) == 0 && m18740u(i, false) && (i & i2) != 0) {
            if (str != null && !C2500p0.m18408b(c2545v0.f10696l, str)) {
                return false;
            }
            int i11 = c2545v0.f10701q;
            if (i11 != -1 && (i7 > i11 || i11 > i3)) {
                return false;
            }
            int i12 = c2545v0.f10702r;
            if (i12 != -1 && (i8 > i12 || i12 > i4)) {
                return false;
            }
            float f = c2545v0.f10703s;
            if (f != -1.0f && (i9 > f || f > i5)) {
                return false;
            }
            int i13 = c2545v0.f10692h;
            return i13 == -1 || (i10 <= i13 && i13 <= i6);
        }
        return false;
    }

    /* renamed from: x */
    public static /* synthetic */ int m18737x(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        } else if (num2.intValue() != -1) {
            return num.intValue() - num2.intValue();
        } else {
            return 1;
        }
    }

    /* renamed from: y */
    public static /* synthetic */ int m18736y(Integer num, Integer num2) {
        return 0;
    }

    /* renamed from: z */
    private static void m18735z(AbstractC2445j.C2446a c2446a, int[][][] iArr, C2540t1[] c2540t1Arr, AbstractC2441h[] abstractC2441hArr) {
        boolean z;
        boolean z2 = false;
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < c2446a.m18681c(); i3++) {
            int m18680d = c2446a.m18680d(i3);
            AbstractC2441h abstractC2441h = abstractC2441hArr[i3];
            if ((m18680d == 1 || m18680d == 2) && abstractC2441h != null && m18760B(iArr[i3], c2446a.m18679e(i3), abstractC2441h)) {
                if (m18680d == 1) {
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
            C2540t1 c2540t1 = new C2540t1(true);
            c2540t1Arr[i2] = c2540t1;
            c2540t1Arr[i] = c2540t1;
        }
    }

    /* renamed from: D */
    protected AbstractC2441h.C2442a[] m18758D(AbstractC2445j.C2446a c2446a, int[][][] iArr, int[] iArr2, C2433d c2433d) {
        int i;
        String str;
        int i2;
        C2431b c2431b;
        String str2;
        int i3;
        int m18681c = c2446a.m18681c();
        AbstractC2441h.C2442a[] c2442aArr = new AbstractC2441h.C2442a[m18681c];
        int i4 = 0;
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 1;
            if (i5 >= m18681c) {
                break;
            }
            if (2 == c2446a.m18680d(i5)) {
                if (!z) {
                    c2442aArr[i5] = m18753I(c2446a.m18679e(i5), iArr[i5], iArr2[i5], c2433d, true);
                    z = c2442aArr[i5] != null;
                }
                if (c2446a.m18679e(i5).f9668b <= 0) {
                    i = 0;
                }
                i6 |= i;
            }
            i5++;
        }
        C2431b c2431b2 = null;
        String str3 = null;
        int i7 = -1;
        int i8 = 0;
        while (i8 < m18681c) {
            if (i == c2446a.m18680d(i8)) {
                i2 = i7;
                c2431b = c2431b2;
                str2 = str3;
                i3 = i8;
                Pair<AbstractC2441h.C2442a, C2431b> m18757E = m18757E(c2446a.m18679e(i8), iArr[i8], iArr2[i8], c2433d, c2433d.f10305L || i6 == 0);
                if (m18757E != null && (c2431b == null || ((C2431b) m18757E.second).compareTo(c2431b) > 0)) {
                    if (i2 != -1) {
                        c2442aArr[i2] = null;
                    }
                    AbstractC2441h.C2442a c2442a = (AbstractC2441h.C2442a) m18757E.first;
                    c2442aArr[i3] = c2442a;
                    str3 = c2442a.f10375a.m19271n(c2442a.f10376b[0]).f10687c;
                    c2431b2 = (C2431b) m18757E.second;
                    i7 = i3;
                    i8 = i3 + 1;
                    i = 1;
                }
            } else {
                i2 = i7;
                c2431b = c2431b2;
                str2 = str3;
                i3 = i8;
            }
            i7 = i2;
            c2431b2 = c2431b;
            str3 = str2;
            i8 = i3 + 1;
            i = 1;
        }
        String str4 = str3;
        C2438g c2438g = null;
        int i9 = -1;
        while (i4 < m18681c) {
            int m18680d = c2446a.m18680d(i4);
            if (m18680d != 1) {
                if (m18680d != 2) {
                    if (m18680d != 3) {
                        c2442aArr[i4] = m18755G(m18680d, c2446a.m18679e(i4), iArr[i4], c2433d);
                    } else {
                        str = str4;
                        Pair<AbstractC2441h.C2442a, C2438g> m18754H = m18754H(c2446a.m18679e(i4), iArr[i4], c2433d, str);
                        if (m18754H != null && (c2438g == null || ((C2438g) m18754H.second).compareTo(c2438g) > 0)) {
                            if (i9 != -1) {
                                c2442aArr[i9] = null;
                            }
                            c2442aArr[i4] = (AbstractC2441h.C2442a) m18754H.first;
                            c2438g = (C2438g) m18754H.second;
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
        return c2442aArr;
    }

    /* renamed from: E */
    protected Pair<AbstractC2441h.C2442a, C2431b> m18757E(C2289s0 c2289s0, int[][] iArr, int i, C2433d c2433d, boolean z) {
        AbstractC2441h.C2442a c2442a = null;
        C2431b c2431b = null;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < c2289s0.f9668b; i4++) {
            C2286r0 m19265n = c2289s0.m19265n(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < m19265n.f9656a; i5++) {
                if (m18740u(iArr2[i5], c2433d.f10303J)) {
                    C2431b c2431b2 = new C2431b(m19265n.m19271n(i5), c2433d, iArr2[i5]);
                    if ((c2431b2.f10279a || c2433d.f10296A) && (c2431b == null || c2431b2.compareTo(c2431b) > 0)) {
                        i2 = i4;
                        i3 = i5;
                        c2431b = c2431b2;
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        C2286r0 m19265n2 = c2289s0.m19265n(i2);
        if (!c2433d.f10302I && !c2433d.f10301H && z) {
            int[] m18747n = m18747n(m19265n2, iArr[i2], i3, c2433d.f10324z, c2433d.f10297B, c2433d.f10298C, c2433d.f10299D);
            if (m18747n.length > 1) {
                c2442a = new AbstractC2441h.C2442a(m19265n2, m18747n);
            }
        }
        if (c2442a == null) {
            c2442a = new AbstractC2441h.C2442a(m19265n2, i3);
        }
        return Pair.create(c2442a, (C2431b) C2469f.m18567e(c2431b));
    }

    /* renamed from: G */
    protected AbstractC2441h.C2442a m18755G(int i, C2289s0 c2289s0, int[][] iArr, C2433d c2433d) {
        C2286r0 c2286r0 = null;
        C2432c c2432c = null;
        int i2 = 0;
        for (int i3 = 0; i3 < c2289s0.f9668b; i3++) {
            C2286r0 m19265n = c2289s0.m19265n(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < m19265n.f9656a; i4++) {
                if (m18740u(iArr2[i4], c2433d.f10303J)) {
                    C2432c c2432c2 = new C2432c(m19265n.m19271n(i4), iArr2[i4]);
                    if (c2432c == null || c2432c2.compareTo(c2432c) > 0) {
                        c2286r0 = m19265n;
                        i2 = i4;
                        c2432c = c2432c2;
                    }
                }
            }
        }
        if (c2286r0 == null) {
            return null;
        }
        return new AbstractC2441h.C2442a(c2286r0, i2);
    }

    /* renamed from: H */
    protected Pair<AbstractC2441h.C2442a, C2438g> m18754H(C2289s0 c2289s0, int[][] iArr, C2433d c2433d, String str) {
        int i = -1;
        C2286r0 c2286r0 = null;
        C2438g c2438g = null;
        for (int i2 = 0; i2 < c2289s0.f9668b; i2++) {
            C2286r0 m19265n = c2289s0.m19265n(i2);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < m19265n.f9656a; i3++) {
                if (m18740u(iArr2[i3], c2433d.f10303J)) {
                    C2438g c2438g2 = new C2438g(m19265n.m19271n(i3), c2433d, iArr2[i3], str);
                    if (c2438g2.f10359a && (c2438g == null || c2438g2.compareTo(c2438g) > 0)) {
                        c2286r0 = m19265n;
                        i = i3;
                        c2438g = c2438g2;
                    }
                }
            }
        }
        if (c2286r0 == null) {
            return null;
        }
        return Pair.create(new AbstractC2441h.C2442a(c2286r0, i), (C2438g) C2469f.m18567e(c2438g));
    }

    /* renamed from: I */
    protected AbstractC2441h.C2442a m18753I(C2289s0 c2289s0, int[][] iArr, int i, C2433d c2433d, boolean z) {
        AbstractC2441h.C2442a m18759C = (c2433d.f10302I || c2433d.f10301H || !z) ? null : m18759C(c2289s0, iArr, i, c2433d);
        return m18759C == null ? m18756F(c2289s0, iArr, c2433d) : m18759C;
    }

    /* renamed from: J */
    public void m18752J(C2433d c2433d) {
        C2469f.m18567e(c2433d);
        if (!this.f10278h.getAndSet(c2433d).equals(c2433d)) {
            m18663c();
        }
    }

    /* renamed from: K */
    public void m18751K(C2435e c2435e) {
        m18752J(c2435e.mo18668a());
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2445j
    /* renamed from: j */
    protected final Pair<C2540t1[], AbstractC2441h[]> mo18684j(AbstractC2445j.C2446a c2446a, int[][][] iArr, int[] iArr2, AbstractC2240e0.C2241a c2241a, AbstractC2563y1 abstractC2563y1) {
        C2433d c2433d = this.f10278h.get();
        int m18681c = c2446a.m18681c();
        AbstractC2441h.C2442a[] m18758D = m18758D(c2446a, iArr, iArr2, c2433d);
        int i = 0;
        while (true) {
            AbstractC2441h.C2442a c2442a = null;
            if (i >= m18681c) {
                break;
            }
            if (c2433d.m18726I(i)) {
                m18758D[i] = null;
            } else {
                C2289s0 m18679e = c2446a.m18679e(i);
                if (c2433d.m18724K(i, m18679e)) {
                    C2436f m18725J = c2433d.m18725J(i, m18679e);
                    if (m18725J != null) {
                        c2442a = new AbstractC2441h.C2442a(m18679e.m19265n(m18725J.f10354a), m18725J.f10355b, m18725J.f10357d, Integer.valueOf(m18725J.f10358e));
                    }
                    m18758D[i] = c2442a;
                }
            }
            i++;
        }
        AbstractC2441h[] mo18689a = this.f10277g.mo18689a(m18758D, m18665a(), c2241a, abstractC2563y1);
        C2540t1[] c2540t1Arr = new C2540t1[m18681c];
        for (int i2 = 0; i2 < m18681c; i2++) {
            c2540t1Arr[i2] = !c2433d.m18726I(i2) && (c2446a.m18680d(i2) == 7 || mo18689a[i2] != null) ? C2540t1.f10673a : null;
        }
        if (c2433d.f10304K) {
            m18735z(c2446a, iArr, c2540t1Arr, mo18689a);
        }
        return Pair.create(c2540t1Arr, mo18689a);
    }

    /* renamed from: s */
    public C2433d m18742s() {
        return this.f10278h.get();
    }
}
