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
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C2502r1;
import p063c.p118i.p119a.p120a.C2516t1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2421j;
import p063c.p118i.p119a.p120a.p164o2.C2401d;
import p063c.p118i.p119a.p120a.p164o2.C2425m;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2702i0;
import p063c.p118i.p182b.p184b.AbstractC2715l;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import p063c.p118i.p182b.p186d.C2764c;

/* renamed from: c.i.a.a.o2.f */
/* loaded from: classes.dex */
public class C2405f extends AbstractC2421j {

    /* renamed from: d */
    private static final int[] f10246d = new int[0];

    /* renamed from: e */
    private static final AbstractC2702i0<Integer> f10247e = AbstractC2702i0.m16280a(C2400c.f10218a);

    /* renamed from: f */
    private static final AbstractC2702i0<Integer> f10248f = AbstractC2702i0.m16280a(C2399b.f10217a);

    /* renamed from: g */
    private final AbstractC2417h.AbstractC2419b f10249g;

    /* renamed from: h */
    private final AtomicReference<C2409d> f10250h;

    /* renamed from: c.i.a.a.o2.f$b */
    /* loaded from: classes.dex */
    public static final class C2407b implements Comparable<C2407b> {

        /* renamed from: a */
        public final boolean f10251a;

        /* renamed from: b */
        private final String f10252b;

        /* renamed from: c */
        private final C2409d f10253c;

        /* renamed from: d */
        private final boolean f10254d;

        /* renamed from: e */
        private final int f10255e;

        /* renamed from: f */
        private final int f10256f;

        /* renamed from: g */
        private final int f10257g;

        /* renamed from: h */
        private final int f10258h;

        /* renamed from: i */
        private final int f10259i;

        /* renamed from: j */
        private final boolean f10260j;

        /* renamed from: k */
        private final int f10261k;

        /* renamed from: l */
        private final int f10262l;

        /* renamed from: m */
        private final int f10263m;

        /* renamed from: n */
        private final int f10264n;

        public C2407b(C2521v0 c2521v0, C2409d c2409d, int i) {
            int i2;
            int i3;
            int i4;
            this.f10253c = c2409d;
            this.f10252b = C2405f.m17754A(c2521v0.f10659c);
            int i5 = 0;
            this.f10254d = C2405f.m17733u(i, false);
            int i6 = 0;
            while (true) {
                int size = c2409d.f10366c.size();
                i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                if (i6 >= size) {
                    i6 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    i3 = 0;
                    break;
                }
                i3 = C2405f.m17737q(c2521v0, c2409d.f10366c.get(i6), false);
                if (i3 > 0) {
                    break;
                }
                i6++;
            }
            this.f10256f = i6;
            this.f10255e = i3;
            this.f10257g = Integer.bitCount(c2521v0.f10661e & c2409d.f10367d);
            boolean z = true;
            this.f10260j = (c2521v0.f10660d & 1) != 0;
            int i7 = c2521v0.f10681y;
            this.f10261k = i7;
            this.f10262l = c2521v0.f10682z;
            int i8 = c2521v0.f10664h;
            this.f10263m = i8;
            if ((i8 != -1 && i8 > c2409d.f10296z) || (i7 != -1 && i7 > c2409d.f10295y)) {
                z = false;
            }
            this.f10251a = z;
            String[] m17394e0 = C2476p0.m17394e0();
            int i9 = 0;
            while (true) {
                if (i9 >= m17394e0.length) {
                    i9 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    i4 = 0;
                    break;
                }
                i4 = C2405f.m17737q(c2521v0, m17394e0[i9], false);
                if (i4 > 0) {
                    break;
                }
                i9++;
            }
            this.f10258h = i9;
            this.f10259i = i4;
            while (true) {
                if (i5 < c2409d.f10272G.size()) {
                    String str = c2521v0.f10668l;
                    if (str != null && str.equals(c2409d.f10272G.get(i5))) {
                        i2 = i5;
                        break;
                    }
                    i5++;
                } else {
                    break;
                }
            }
            this.f10264n = i2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2407b c2407b) {
            AbstractC2702i0 mo16214f = (!this.f10251a || !this.f10254d) ? C2405f.f10247e.mo16214f() : C2405f.f10247e;
            AbstractC2715l mo16232f = AbstractC2715l.m16236j().mo16231g(this.f10254d, c2407b.f10254d).mo16232f(Integer.valueOf(this.f10256f), Integer.valueOf(c2407b.f10256f), AbstractC2702i0.m16278c().mo16214f()).mo16234d(this.f10255e, c2407b.f10255e).mo16234d(this.f10257g, c2407b.f10257g).mo16231g(this.f10251a, c2407b.f10251a).mo16232f(Integer.valueOf(this.f10264n), Integer.valueOf(c2407b.f10264n), AbstractC2702i0.m16278c().mo16214f()).mo16232f(Integer.valueOf(this.f10263m), Integer.valueOf(c2407b.f10263m), this.f10253c.f10273H ? C2405f.f10247e.mo16214f() : C2405f.f10248f).mo16231g(this.f10260j, c2407b.f10260j).mo16232f(Integer.valueOf(this.f10258h), Integer.valueOf(c2407b.f10258h), AbstractC2702i0.m16278c().mo16214f()).mo16234d(this.f10259i, c2407b.f10259i).mo16232f(Integer.valueOf(this.f10261k), Integer.valueOf(c2407b.f10261k), mo16214f).mo16232f(Integer.valueOf(this.f10262l), Integer.valueOf(c2407b.f10262l), mo16214f);
            Integer valueOf = Integer.valueOf(this.f10263m);
            Integer valueOf2 = Integer.valueOf(c2407b.f10263m);
            if (!C2476p0.m17401b(this.f10252b, c2407b.f10252b)) {
                mo16214f = C2405f.f10248f;
            }
            return mo16232f.mo16232f(valueOf, valueOf2, mo16214f).mo16229i();
        }
    }

    /* renamed from: c.i.a.a.o2.f$c */
    /* loaded from: classes.dex */
    public static final class C2408c implements Comparable<C2408c> {

        /* renamed from: a */
        private final boolean f10265a;

        /* renamed from: b */
        private final boolean f10266b;

        public C2408c(C2521v0 c2521v0, int i) {
            this.f10265a = (c2521v0.f10660d & 1) == 0 ? false : true;
            this.f10266b = C2405f.m17733u(i, false);
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2408c c2408c) {
            return AbstractC2715l.m16236j().mo16231g(this.f10266b, c2408c.f10266b).mo16231g(this.f10265a, c2408c.f10265a).mo16229i();
        }
    }

    /* renamed from: c.i.a.a.o2.f$d */
    /* loaded from: classes.dex */
    public static final class C2409d extends C2425m {

        /* renamed from: A */
        public final boolean f10268A;

        /* renamed from: B */
        public final boolean f10269B;

        /* renamed from: C */
        public final boolean f10270C;

        /* renamed from: D */
        public final boolean f10271D;

        /* renamed from: G */
        public final AbstractC2734q<String> f10272G;

        /* renamed from: H */
        public final boolean f10273H;

        /* renamed from: I */
        public final boolean f10274I;

        /* renamed from: J */
        public final boolean f10275J;

        /* renamed from: K */
        public final boolean f10276K;

        /* renamed from: L */
        public final boolean f10277L;

        /* renamed from: M */
        private final SparseArray<Map<C2265s0, C2412f>> f10278M;

        /* renamed from: N */
        private final SparseBooleanArray f10279N;

        /* renamed from: j */
        public final int f10280j;

        /* renamed from: k */
        public final int f10281k;

        /* renamed from: l */
        public final int f10282l;

        /* renamed from: m */
        public final int f10283m;

        /* renamed from: n */
        public final int f10284n;

        /* renamed from: o */
        public final int f10285o;

        /* renamed from: p */
        public final int f10286p;

        /* renamed from: q */
        public final int f10287q;

        /* renamed from: r */
        public final boolean f10288r;

        /* renamed from: s */
        public final boolean f10289s;

        /* renamed from: t */
        public final boolean f10290t;

        /* renamed from: u */
        public final int f10291u;

        /* renamed from: v */
        public final int f10292v;

        /* renamed from: w */
        public final boolean f10293w;

        /* renamed from: x */
        public final AbstractC2734q<String> f10294x;

        /* renamed from: y */
        public final int f10295y;

        /* renamed from: z */
        public final int f10296z;

        /* renamed from: i */
        public static final C2409d f10267i = new C2411e().mo17661a();
        public static final Parcelable.Creator<C2409d> CREATOR = new C2410a();

        /* renamed from: c.i.a.a.o2.f$d$a */
        /* loaded from: classes.dex */
        class C2410a implements Parcelable.Creator<C2409d> {
            C2410a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2409d createFromParcel(Parcel parcel) {
                return new C2409d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2409d[] newArray(int i) {
                return new C2409d[i];
            }
        }

        C2409d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, int i9, int i10, boolean z4, AbstractC2734q<String> abstractC2734q, AbstractC2734q<String> abstractC2734q2, int i11, int i12, int i13, boolean z5, boolean z6, boolean z7, boolean z8, AbstractC2734q<String> abstractC2734q3, AbstractC2734q<String> abstractC2734q4, int i14, boolean z9, int i15, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, SparseArray<Map<C2265s0, C2412f>> sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(abstractC2734q2, i11, abstractC2734q4, i14, z9, i15);
            this.f10280j = i;
            this.f10281k = i2;
            this.f10282l = i3;
            this.f10283m = i4;
            this.f10284n = i5;
            this.f10285o = i6;
            this.f10286p = i7;
            this.f10287q = i8;
            this.f10288r = z;
            this.f10289s = z2;
            this.f10290t = z3;
            this.f10291u = i9;
            this.f10292v = i10;
            this.f10293w = z4;
            this.f10294x = abstractC2734q;
            this.f10295y = i12;
            this.f10296z = i13;
            this.f10268A = z5;
            this.f10269B = z6;
            this.f10270C = z7;
            this.f10271D = z8;
            this.f10272G = abstractC2734q3;
            this.f10273H = z10;
            this.f10274I = z11;
            this.f10275J = z12;
            this.f10276K = z13;
            this.f10277L = z14;
            this.f10278M = sparseArray;
            this.f10279N = sparseBooleanArray;
        }

        C2409d(Parcel parcel) {
            super(parcel);
            this.f10280j = parcel.readInt();
            this.f10281k = parcel.readInt();
            this.f10282l = parcel.readInt();
            this.f10283m = parcel.readInt();
            this.f10284n = parcel.readInt();
            this.f10285o = parcel.readInt();
            this.f10286p = parcel.readInt();
            this.f10287q = parcel.readInt();
            this.f10288r = C2476p0.m17442G0(parcel);
            this.f10289s = C2476p0.m17442G0(parcel);
            this.f10290t = C2476p0.m17442G0(parcel);
            this.f10291u = parcel.readInt();
            this.f10292v = parcel.readInt();
            this.f10293w = C2476p0.m17442G0(parcel);
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, null);
            this.f10294x = AbstractC2734q.m16202m(arrayList);
            this.f10295y = parcel.readInt();
            this.f10296z = parcel.readInt();
            this.f10268A = C2476p0.m17442G0(parcel);
            this.f10269B = C2476p0.m17442G0(parcel);
            this.f10270C = C2476p0.m17442G0(parcel);
            this.f10271D = C2476p0.m17442G0(parcel);
            ArrayList arrayList2 = new ArrayList();
            parcel.readList(arrayList2, null);
            this.f10272G = AbstractC2734q.m16202m(arrayList2);
            this.f10273H = C2476p0.m17442G0(parcel);
            this.f10274I = C2476p0.m17442G0(parcel);
            this.f10275J = C2476p0.m17442G0(parcel);
            this.f10276K = C2476p0.m17442G0(parcel);
            this.f10277L = C2476p0.m17442G0(parcel);
            this.f10278M = m17716L(parcel);
            this.f10279N = (SparseBooleanArray) C2476p0.m17387i(parcel.readSparseBooleanArray());
        }

        /* renamed from: D */
        private static boolean m17724D(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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
        private static boolean m17723E(SparseArray<Map<C2265s0, C2412f>> sparseArray, SparseArray<Map<C2265s0, C2412f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !m17722F(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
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
        private static boolean m17722F(Map<C2265s0, C2412f> map, Map<C2265s0, C2412f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<C2265s0, C2412f> entry : map.entrySet()) {
                C2265s0 key = entry.getKey();
                if (!map2.containsKey(key) || !C2476p0.m17401b(entry.getValue(), map2.get(key))) {
                    return false;
                }
                while (r4.hasNext()) {
                }
            }
            return true;
        }

        /* renamed from: H */
        public static C2409d m17720H(Context context) {
            return new C2411e(context).mo17661a();
        }

        /* renamed from: L */
        private static SparseArray<Map<C2265s0, C2412f>> m17716L(Parcel parcel) {
            int readInt = parcel.readInt();
            SparseArray<Map<C2265s0, C2412f>> sparseArray = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                HashMap hashMap = new HashMap(readInt3);
                for (int i2 = 0; i2 < readInt3; i2++) {
                    hashMap.put((C2265s0) C2445f.m17560e((C2265s0) parcel.readParcelable(C2265s0.class.getClassLoader())), (C2412f) parcel.readParcelable(C2412f.class.getClassLoader()));
                }
                sparseArray.put(readInt2, hashMap);
            }
            return sparseArray;
        }

        /* renamed from: M */
        private static void m17715M(Parcel parcel, SparseArray<Map<C2265s0, C2412f>> sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                Map<C2265s0, C2412f> valueAt = sparseArray.valueAt(i);
                int size2 = valueAt.size();
                parcel.writeInt(keyAt);
                parcel.writeInt(size2);
                for (Map.Entry<C2265s0, C2412f> entry : valueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        /* renamed from: G */
        public C2411e m17721G() {
            return new C2411e(this);
        }

        /* renamed from: I */
        public final boolean m17719I(int i) {
            return this.f10279N.get(i);
        }

        /* renamed from: J */
        public final C2412f m17718J(int i, C2265s0 c2265s0) {
            Map<C2265s0, C2412f> map = this.f10278M.get(i);
            if (map != null) {
                return map.get(c2265s0);
            }
            return null;
        }

        /* renamed from: K */
        public final boolean m17717K(int i, C2265s0 c2265s0) {
            Map<C2265s0, C2412f> map = this.f10278M.get(i);
            return map != null && map.containsKey(c2265s0);
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2425m, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2425m
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2409d.class != obj.getClass()) {
                return false;
            }
            C2409d c2409d = (C2409d) obj;
            return super.equals(obj) && this.f10280j == c2409d.f10280j && this.f10281k == c2409d.f10281k && this.f10282l == c2409d.f10282l && this.f10283m == c2409d.f10283m && this.f10284n == c2409d.f10284n && this.f10285o == c2409d.f10285o && this.f10286p == c2409d.f10286p && this.f10287q == c2409d.f10287q && this.f10288r == c2409d.f10288r && this.f10289s == c2409d.f10289s && this.f10290t == c2409d.f10290t && this.f10293w == c2409d.f10293w && this.f10291u == c2409d.f10291u && this.f10292v == c2409d.f10292v && this.f10294x.equals(c2409d.f10294x) && this.f10295y == c2409d.f10295y && this.f10296z == c2409d.f10296z && this.f10268A == c2409d.f10268A && this.f10269B == c2409d.f10269B && this.f10270C == c2409d.f10270C && this.f10271D == c2409d.f10271D && this.f10272G.equals(c2409d.f10272G) && this.f10273H == c2409d.f10273H && this.f10274I == c2409d.f10274I && this.f10275J == c2409d.f10275J && this.f10276K == c2409d.f10276K && this.f10277L == c2409d.f10277L && m17724D(this.f10279N, c2409d.f10279N) && m17723E(this.f10278M, c2409d.f10278M);
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2425m
        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.f10280j) * 31) + this.f10281k) * 31) + this.f10282l) * 31) + this.f10283m) * 31) + this.f10284n) * 31) + this.f10285o) * 31) + this.f10286p) * 31) + this.f10287q) * 31) + (this.f10288r ? 1 : 0)) * 31) + (this.f10289s ? 1 : 0)) * 31) + (this.f10290t ? 1 : 0)) * 31) + (this.f10293w ? 1 : 0)) * 31) + this.f10291u) * 31) + this.f10292v) * 31) + this.f10294x.hashCode()) * 31) + this.f10295y) * 31) + this.f10296z) * 31) + (this.f10268A ? 1 : 0)) * 31) + (this.f10269B ? 1 : 0)) * 31) + (this.f10270C ? 1 : 0)) * 31) + (this.f10271D ? 1 : 0)) * 31) + this.f10272G.hashCode()) * 31) + (this.f10273H ? 1 : 0)) * 31) + (this.f10274I ? 1 : 0)) * 31) + (this.f10275J ? 1 : 0)) * 31) + (this.f10276K ? 1 : 0)) * 31) + (this.f10277L ? 1 : 0);
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2425m, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f10280j);
            parcel.writeInt(this.f10281k);
            parcel.writeInt(this.f10282l);
            parcel.writeInt(this.f10283m);
            parcel.writeInt(this.f10284n);
            parcel.writeInt(this.f10285o);
            parcel.writeInt(this.f10286p);
            parcel.writeInt(this.f10287q);
            C2476p0.m17404Z0(parcel, this.f10288r);
            C2476p0.m17404Z0(parcel, this.f10289s);
            C2476p0.m17404Z0(parcel, this.f10290t);
            parcel.writeInt(this.f10291u);
            parcel.writeInt(this.f10292v);
            C2476p0.m17404Z0(parcel, this.f10293w);
            parcel.writeList(this.f10294x);
            parcel.writeInt(this.f10295y);
            parcel.writeInt(this.f10296z);
            C2476p0.m17404Z0(parcel, this.f10268A);
            C2476p0.m17404Z0(parcel, this.f10269B);
            C2476p0.m17404Z0(parcel, this.f10270C);
            C2476p0.m17404Z0(parcel, this.f10271D);
            parcel.writeList(this.f10272G);
            C2476p0.m17404Z0(parcel, this.f10273H);
            C2476p0.m17404Z0(parcel, this.f10274I);
            C2476p0.m17404Z0(parcel, this.f10275J);
            C2476p0.m17404Z0(parcel, this.f10276K);
            C2476p0.m17404Z0(parcel, this.f10277L);
            m17715M(parcel, this.f10278M);
            parcel.writeSparseBooleanArray(this.f10279N);
        }
    }

    /* renamed from: c.i.a.a.o2.f$e */
    /* loaded from: classes.dex */
    public static final class C2411e extends C2425m.C2427b {

        /* renamed from: A */
        private boolean f10297A;

        /* renamed from: B */
        private AbstractC2734q<String> f10298B;

        /* renamed from: C */
        private boolean f10299C;

        /* renamed from: D */
        private boolean f10300D;

        /* renamed from: E */
        private boolean f10301E;

        /* renamed from: F */
        private boolean f10302F;

        /* renamed from: G */
        private boolean f10303G;

        /* renamed from: H */
        private final SparseArray<Map<C2265s0, C2412f>> f10304H;

        /* renamed from: I */
        private final SparseBooleanArray f10305I;

        /* renamed from: g */
        private int f10306g;

        /* renamed from: h */
        private int f10307h;

        /* renamed from: i */
        private int f10308i;

        /* renamed from: j */
        private int f10309j;

        /* renamed from: k */
        private int f10310k;

        /* renamed from: l */
        private int f10311l;

        /* renamed from: m */
        private int f10312m;

        /* renamed from: n */
        private int f10313n;

        /* renamed from: o */
        private boolean f10314o;

        /* renamed from: p */
        private boolean f10315p;

        /* renamed from: q */
        private boolean f10316q;

        /* renamed from: r */
        private int f10317r;

        /* renamed from: s */
        private int f10318s;

        /* renamed from: t */
        private boolean f10319t;

        /* renamed from: u */
        private AbstractC2734q<String> f10320u;

        /* renamed from: v */
        private int f10321v;

        /* renamed from: w */
        private int f10322w;

        /* renamed from: x */
        private boolean f10323x;

        /* renamed from: y */
        private boolean f10324y;

        /* renamed from: z */
        private boolean f10325z;

        @Deprecated
        public C2411e() {
            m17708g();
            this.f10304H = new SparseArray<>();
            this.f10305I = new SparseBooleanArray();
        }

        public C2411e(Context context) {
            super(context);
            m17708g();
            this.f10304H = new SparseArray<>();
            this.f10305I = new SparseBooleanArray();
            m17703l(context, true);
        }

        private C2411e(C2409d c2409d) {
            super(c2409d);
            this.f10306g = c2409d.f10280j;
            this.f10307h = c2409d.f10281k;
            this.f10308i = c2409d.f10282l;
            this.f10309j = c2409d.f10283m;
            this.f10310k = c2409d.f10284n;
            this.f10311l = c2409d.f10285o;
            this.f10312m = c2409d.f10286p;
            this.f10313n = c2409d.f10287q;
            this.f10314o = c2409d.f10288r;
            this.f10315p = c2409d.f10289s;
            this.f10316q = c2409d.f10290t;
            this.f10317r = c2409d.f10291u;
            this.f10318s = c2409d.f10292v;
            this.f10319t = c2409d.f10293w;
            this.f10320u = c2409d.f10294x;
            this.f10321v = c2409d.f10295y;
            this.f10322w = c2409d.f10296z;
            this.f10323x = c2409d.f10268A;
            this.f10324y = c2409d.f10269B;
            this.f10325z = c2409d.f10270C;
            this.f10297A = c2409d.f10271D;
            this.f10298B = c2409d.f10272G;
            this.f10299C = c2409d.f10273H;
            this.f10300D = c2409d.f10274I;
            this.f10301E = c2409d.f10275J;
            this.f10302F = c2409d.f10276K;
            this.f10303G = c2409d.f10277L;
            this.f10304H = m17709f(c2409d.f10278M);
            this.f10305I = c2409d.f10279N.clone();
        }

        /* renamed from: f */
        private static SparseArray<Map<C2265s0, C2412f>> m17709f(SparseArray<Map<C2265s0, C2412f>> sparseArray) {
            SparseArray<Map<C2265s0, C2412f>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }

        @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioMimeTypes"})
        /* renamed from: g */
        private void m17708g() {
            this.f10306g = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10307h = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10308i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10309j = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10314o = true;
            this.f10315p = false;
            this.f10316q = true;
            this.f10317r = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10318s = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10319t = true;
            this.f10320u = AbstractC2734q.m16199p();
            this.f10321v = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10322w = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f10323x = true;
            this.f10324y = false;
            this.f10325z = false;
            this.f10297A = false;
            this.f10298B = AbstractC2734q.m16199p();
            this.f10299C = false;
            this.f10300D = false;
            this.f10301E = true;
            this.f10302F = false;
            this.f10303G = true;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2425m.C2427b
        /* renamed from: d */
        public C2409d mo17661a() {
            return new C2409d(this.f10306g, this.f10307h, this.f10308i, this.f10309j, this.f10310k, this.f10311l, this.f10312m, this.f10313n, this.f10314o, this.f10315p, this.f10316q, this.f10317r, this.f10318s, this.f10319t, this.f10320u, this.f10372a, this.f10373b, this.f10321v, this.f10322w, this.f10323x, this.f10324y, this.f10325z, this.f10297A, this.f10298B, this.f10374c, this.f10375d, this.f10376e, this.f10377f, this.f10299C, this.f10300D, this.f10301E, this.f10302F, this.f10303G, this.f10304H, this.f10305I);
        }

        /* renamed from: e */
        public final C2411e m17710e(int i) {
            Map<C2265s0, C2412f> map = this.f10304H.get(i);
            if (map != null && !map.isEmpty()) {
                this.f10304H.remove(i);
            }
            return this;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.C2425m.C2427b
        /* renamed from: h */
        public C2411e mo17660b(Context context) {
            super.mo17660b(context);
            return this;
        }

        /* renamed from: i */
        public final C2411e m17706i(int i, boolean z) {
            if (this.f10305I.get(i) == z) {
                return this;
            }
            if (z) {
                this.f10305I.put(i, true);
            } else {
                this.f10305I.delete(i);
            }
            return this;
        }

        /* renamed from: j */
        public final C2411e m17705j(int i, C2265s0 c2265s0, C2412f c2412f) {
            Map<C2265s0, C2412f> map = this.f10304H.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.f10304H.put(i, map);
            }
            if (!map.containsKey(c2265s0) || !C2476p0.m17401b(map.get(c2265s0), c2412f)) {
                map.put(c2265s0, c2412f);
                return this;
            }
            return this;
        }

        /* renamed from: k */
        public C2411e m17704k(int i, int i2, boolean z) {
            this.f10317r = i;
            this.f10318s = i2;
            this.f10319t = z;
            return this;
        }

        /* renamed from: l */
        public C2411e m17703l(Context context, boolean z) {
            Point m17431M = C2476p0.m17431M(context);
            return m17704k(m17431M.x, m17431M.y, z);
        }
    }

    /* renamed from: c.i.a.a.o2.f$f */
    /* loaded from: classes.dex */
    public static final class C2412f implements Parcelable {
        public static final Parcelable.Creator<C2412f> CREATOR = new C2413a();

        /* renamed from: a */
        public final int f10326a;

        /* renamed from: b */
        public final int[] f10327b;

        /* renamed from: c */
        public final int f10328c;

        /* renamed from: d */
        public final int f10329d;

        /* renamed from: e */
        public final int f10330e;

        /* renamed from: c.i.a.a.o2.f$f$a */
        /* loaded from: classes.dex */
        class C2413a implements Parcelable.Creator<C2412f> {
            C2413a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2412f createFromParcel(Parcel parcel) {
                return new C2412f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2412f[] newArray(int i) {
                return new C2412f[i];
            }
        }

        public C2412f(int i, int... iArr) {
            this(i, iArr, 2, 0);
        }

        public C2412f(int i, int[] iArr, int i2, int i3) {
            this.f10326a = i;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f10327b = copyOf;
            this.f10328c = iArr.length;
            this.f10329d = i2;
            this.f10330e = i3;
            Arrays.sort(copyOf);
        }

        C2412f(Parcel parcel) {
            this.f10326a = parcel.readInt();
            int readByte = parcel.readByte();
            this.f10328c = readByte;
            int[] iArr = new int[readByte];
            this.f10327b = iArr;
            parcel.readIntArray(iArr);
            this.f10329d = parcel.readInt();
            this.f10330e = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2412f.class != obj.getClass()) {
                return false;
            }
            C2412f c2412f = (C2412f) obj;
            return this.f10326a == c2412f.f10326a && Arrays.equals(this.f10327b, c2412f.f10327b) && this.f10329d == c2412f.f10329d && this.f10330e == c2412f.f10330e;
        }

        public int hashCode() {
            return (((((this.f10326a * 31) + Arrays.hashCode(this.f10327b)) * 31) + this.f10329d) * 31) + this.f10330e;
        }

        /* renamed from: l */
        public boolean m17702l(int i) {
            for (int i2 : this.f10327b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f10326a);
            parcel.writeInt(this.f10327b.length);
            parcel.writeIntArray(this.f10327b);
            parcel.writeInt(this.f10329d);
            parcel.writeInt(this.f10330e);
        }
    }

    /* renamed from: c.i.a.a.o2.f$g */
    /* loaded from: classes.dex */
    public static final class C2414g implements Comparable<C2414g> {

        /* renamed from: a */
        public final boolean f10331a;

        /* renamed from: b */
        private final boolean f10332b;

        /* renamed from: c */
        private final boolean f10333c;

        /* renamed from: d */
        private final boolean f10334d;

        /* renamed from: e */
        private final int f10335e;

        /* renamed from: f */
        private final int f10336f;

        /* renamed from: g */
        private final int f10337g;

        /* renamed from: h */
        private final int f10338h;

        /* renamed from: i */
        private final boolean f10339i;

        public C2414g(C2521v0 c2521v0, C2409d c2409d, int i, String str) {
            int i2;
            boolean z = false;
            this.f10332b = C2405f.m17733u(i, false);
            int i3 = c2521v0.f10660d & (~c2409d.f10371h);
            this.f10333c = (i3 & 1) != 0;
            this.f10334d = (i3 & 2) != 0;
            int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            AbstractC2734q<String> m16198q = c2409d.f10368e.isEmpty() ? AbstractC2734q.m16198q("") : c2409d.f10368e;
            int i5 = 0;
            while (true) {
                if (i5 >= m16198q.size()) {
                    i2 = 0;
                    break;
                }
                i2 = C2405f.m17737q(c2521v0, m16198q.get(i5), c2409d.f10370g);
                if (i2 > 0) {
                    i4 = i5;
                    break;
                }
                i5++;
            }
            this.f10335e = i4;
            this.f10336f = i2;
            int bitCount = Integer.bitCount(c2521v0.f10661e & c2409d.f10369f);
            this.f10337g = bitCount;
            this.f10339i = (c2521v0.f10661e & 1088) != 0;
            int m17737q = C2405f.m17737q(c2521v0, str, C2405f.m17754A(str) == null);
            this.f10338h = m17737q;
            if (i2 > 0 || ((c2409d.f10368e.isEmpty() && bitCount > 0) || this.f10333c || (this.f10334d && m17737q > 0))) {
                z = true;
            }
            this.f10331a = z;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2414g c2414g) {
            AbstractC2715l mo16234d = AbstractC2715l.m16236j().mo16231g(this.f10332b, c2414g.f10332b).mo16232f(Integer.valueOf(this.f10335e), Integer.valueOf(c2414g.f10335e), AbstractC2702i0.m16278c().mo16214f()).mo16234d(this.f10336f, c2414g.f10336f).mo16234d(this.f10337g, c2414g.f10337g).mo16231g(this.f10333c, c2414g.f10333c).mo16232f(Boolean.valueOf(this.f10334d), Boolean.valueOf(c2414g.f10334d), this.f10336f == 0 ? AbstractC2702i0.m16278c() : AbstractC2702i0.m16278c().mo16214f()).mo16234d(this.f10338h, c2414g.f10338h);
            if (this.f10337g == 0) {
                mo16234d = mo16234d.mo16230h(this.f10339i, c2414g.f10339i);
            }
            return mo16234d.mo16229i();
        }
    }

    /* renamed from: c.i.a.a.o2.f$h */
    /* loaded from: classes.dex */
    public static final class C2415h implements Comparable<C2415h> {

        /* renamed from: a */
        public final boolean f10340a;

        /* renamed from: b */
        private final C2409d f10341b;

        /* renamed from: c */
        private final boolean f10342c;

        /* renamed from: d */
        private final boolean f10343d;

        /* renamed from: e */
        private final int f10344e;

        /* renamed from: f */
        private final int f10345f;

        /* renamed from: g */
        private final int f10346g;

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0053, code lost:
            if (r10 < r8.f10286p) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
            if (r10 < r8.f10287q) goto L54;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0091 A[EDGE_INSN: B:53:0x0091->B:47:0x0091 ?: BREAK  , SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2415h(C2521v0 c2521v0, C2409d c2409d, int i, boolean z) {
            boolean z2;
            int i2;
            int i3;
            float f;
            int i4;
            int i5;
            int i6;
            int i7;
            this.f10341b = c2409d;
            boolean z3 = true;
            int i8 = 0;
            if (z && (((i5 = c2521v0.f10673q) == -1 || i5 <= c2409d.f10280j) && ((i6 = c2521v0.f10674r) == -1 || i6 <= c2409d.f10281k))) {
                float f2 = c2521v0.f10675s;
                if ((f2 == -1.0f || f2 <= c2409d.f10282l) && ((i7 = c2521v0.f10664h) == -1 || i7 <= c2409d.f10283m)) {
                    z2 = true;
                    this.f10340a = z2;
                    if (z && (((i2 = c2521v0.f10673q) == -1 || i2 >= c2409d.f10284n) && ((i3 = c2521v0.f10674r) == -1 || i3 >= c2409d.f10285o))) {
                        f = c2521v0.f10675s;
                        if (f != -1.0f) {
                        }
                        i4 = c2521v0.f10664h;
                        if (i4 != -1) {
                        }
                        this.f10342c = z3;
                        this.f10343d = C2405f.m17733u(i, false);
                        this.f10344e = c2521v0.f10664h;
                        this.f10345f = c2521v0.m17049D();
                        int i9 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                        while (true) {
                            if (i8 < c2409d.f10294x.size()) {
                                String str = c2521v0.f10668l;
                                if (str != null && str.equals(c2409d.f10294x.get(i8))) {
                                    i9 = i8;
                                    break;
                                }
                                i8++;
                            } else {
                                break;
                            }
                        }
                        this.f10346g = i9;
                    }
                    z3 = false;
                    this.f10342c = z3;
                    this.f10343d = C2405f.m17733u(i, false);
                    this.f10344e = c2521v0.f10664h;
                    this.f10345f = c2521v0.m17049D();
                    int i92 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                    while (true) {
                        if (i8 < c2409d.f10294x.size()) {
                        }
                        i8++;
                    }
                    this.f10346g = i92;
                }
            }
            z2 = false;
            this.f10340a = z2;
            if (z) {
                f = c2521v0.f10675s;
                if (f != -1.0f) {
                }
                i4 = c2521v0.f10664h;
                if (i4 != -1) {
                }
                this.f10342c = z3;
                this.f10343d = C2405f.m17733u(i, false);
                this.f10344e = c2521v0.f10664h;
                this.f10345f = c2521v0.m17049D();
                int i922 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                while (true) {
                    if (i8 < c2409d.f10294x.size()) {
                    }
                    i8++;
                }
                this.f10346g = i922;
            }
            z3 = false;
            this.f10342c = z3;
            this.f10343d = C2405f.m17733u(i, false);
            this.f10344e = c2521v0.f10664h;
            this.f10345f = c2521v0.m17049D();
            int i9222 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            while (true) {
                if (i8 < c2409d.f10294x.size()) {
                }
                i8++;
            }
            this.f10346g = i9222;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2415h c2415h) {
            AbstractC2702i0 mo16214f = (!this.f10340a || !this.f10343d) ? C2405f.f10247e.mo16214f() : C2405f.f10247e;
            return AbstractC2715l.m16236j().mo16231g(this.f10343d, c2415h.f10343d).mo16231g(this.f10340a, c2415h.f10340a).mo16231g(this.f10342c, c2415h.f10342c).mo16232f(Integer.valueOf(this.f10346g), Integer.valueOf(c2415h.f10346g), AbstractC2702i0.m16278c().mo16214f()).mo16232f(Integer.valueOf(this.f10344e), Integer.valueOf(c2415h.f10344e), this.f10341b.f10273H ? C2405f.f10247e.mo16214f() : C2405f.f10248f).mo16232f(Integer.valueOf(this.f10345f), Integer.valueOf(c2415h.f10345f), mo16214f).mo16232f(Integer.valueOf(this.f10344e), Integer.valueOf(c2415h.f10344e), mo16214f).mo16229i();
        }
    }

    @Deprecated
    public C2405f() {
        this(C2409d.f10267i, new C2401d.C2403b());
    }

    public C2405f(Context context) {
        this(context, new C2401d.C2403b());
    }

    public C2405f(Context context, AbstractC2417h.AbstractC2419b abstractC2419b) {
        this(C2409d.m17720H(context), abstractC2419b);
    }

    public C2405f(C2409d c2409d, AbstractC2417h.AbstractC2419b abstractC2419b) {
        this.f10249g = abstractC2419b;
        this.f10250h = new AtomicReference<>(c2409d);
    }

    /* renamed from: A */
    protected static String m17754A(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* renamed from: B */
    private static boolean m17753B(int[][] iArr, C2265s0 c2265s0, AbstractC2417h abstractC2417h) {
        if (abstractC2417h == null) {
            return false;
        }
        int m18260C = c2265s0.m18260C(abstractC2417h.mo17669a());
        for (int i = 0; i < abstractC2417h.length(); i++) {
            if (C2502r1.m17184e(iArr[m18260C][abstractC2417h.mo17667i(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: C */
    private static AbstractC2417h.C2418a m17752C(C2265s0 c2265s0, int[][] iArr, int i, C2409d c2409d) {
        C2265s0 c2265s02 = c2265s0;
        C2409d c2409d2 = c2409d;
        int i2 = c2409d2.f10290t ? 24 : 16;
        boolean z = c2409d2.f10289s && (i & i2) != 0;
        int i3 = 0;
        while (i3 < c2265s02.f9640b) {
            C2262r0 m18258l = c2265s02.m18258l(i3);
            int i4 = i3;
            int[] m17738p = m17738p(m18258l, iArr[i3], z, i2, c2409d2.f10280j, c2409d2.f10281k, c2409d2.f10282l, c2409d2.f10283m, c2409d2.f10284n, c2409d2.f10285o, c2409d2.f10286p, c2409d2.f10287q, c2409d2.f10291u, c2409d2.f10292v, c2409d2.f10293w);
            if (m17738p.length > 0) {
                return new AbstractC2417h.C2418a(m18258l, m17738p);
            }
            i3 = i4 + 1;
            c2265s02 = c2265s0;
            c2409d2 = c2409d;
        }
        return null;
    }

    /* renamed from: F */
    private static AbstractC2417h.C2418a m17749F(C2265s0 c2265s0, int[][] iArr, C2409d c2409d) {
        int i = -1;
        C2262r0 c2262r0 = null;
        C2415h c2415h = null;
        for (int i2 = 0; i2 < c2265s0.f9640b; i2++) {
            C2262r0 m18258l = c2265s0.m18258l(i2);
            List<Integer> m17734t = m17734t(m18258l, c2409d.f10291u, c2409d.f10292v, c2409d.f10293w);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < m18258l.f9628a; i3++) {
                C2521v0 m18264l = m18258l.m18264l(i3);
                if ((m18264l.f10661e & 16384) == 0 && m17733u(iArr2[i3], c2409d.f10275J)) {
                    C2415h c2415h2 = new C2415h(m18264l, c2409d, iArr2[i3], m17734t.contains(Integer.valueOf(i3)));
                    if ((c2415h2.f10340a || c2409d.f10288r) && (c2415h == null || c2415h2.compareTo(c2415h) > 0)) {
                        c2262r0 = m18258l;
                        i = i3;
                        c2415h = c2415h2;
                    }
                }
            }
        }
        if (c2262r0 == null) {
            return null;
        }
        return new AbstractC2417h.C2418a(c2262r0, i);
    }

    /* renamed from: m */
    private static void m17741m(C2262r0 c2262r0, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m17731w(c2262r0.m18264l(intValue), str, iArr[intValue], i, i2, i3, i4, i5, i6, i7, i8, i9)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: n */
    private static int[] m17740n(C2262r0 c2262r0, int[] iArr, int i, int i2, boolean z, boolean z2, boolean z3) {
        C2521v0 m18264l = c2262r0.m18264l(i);
        int[] iArr2 = new int[c2262r0.f9628a];
        int i3 = 0;
        for (int i4 = 0; i4 < c2262r0.f9628a; i4++) {
            if (i4 == i || m17732v(c2262r0.m18264l(i4), iArr[i4], m18264l, i2, z, z2, z3)) {
                iArr2[i3] = i4;
                i3++;
            }
        }
        return Arrays.copyOf(iArr2, i3);
    }

    /* renamed from: o */
    private static int m17739o(C2262r0 c2262r0, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List<Integer> list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int intValue = list.get(i11).intValue();
            if (m17731w(c2262r0.m18264l(intValue), str, iArr[intValue], i, i2, i3, i4, i5, i6, i7, i8, i9)) {
                i10++;
            }
        }
        return i10;
    }

    /* renamed from: p */
    private static int[] m17738p(C2262r0 c2262r0, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z2) {
        String str;
        int i12;
        int i13;
        HashSet hashSet;
        if (c2262r0.f9628a < 2) {
            return f10246d;
        }
        List<Integer> m17734t = m17734t(c2262r0, i10, i11, z2);
        if (m17734t.size() < 2) {
            return f10246d;
        }
        if (!z) {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i14 = 0;
            int i15 = 0;
            while (i15 < m17734t.size()) {
                String str3 = c2262r0.m18264l(m17734t.get(i15).intValue()).f10668l;
                if (hashSet2.add(str3)) {
                    i12 = i14;
                    i13 = i15;
                    hashSet = hashSet2;
                    int m17739o = m17739o(c2262r0, iArr, i, str3, i2, i3, i4, i5, i6, i7, i8, i9, m17734t);
                    if (m17739o > i12) {
                        i14 = m17739o;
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
        m17741m(c2262r0, iArr, i, str, i2, i3, i4, i5, i6, i7, i8, i9, m17734t);
        return m17734t.size() < 2 ? f10246d : C2764c.m16101h(m17734t);
    }

    /* renamed from: q */
    protected static int m17737q(C2521v0 c2521v0, String str, boolean z) {
        if (TextUtils.isEmpty(str) || !str.equals(c2521v0.f10659c)) {
            String m17754A = m17754A(str);
            String m17754A2 = m17754A(c2521v0.f10659c);
            if (m17754A2 == null || m17754A == null) {
                return (!z || m17754A2 != null) ? 0 : 1;
            } else if (m17754A2.startsWith(m17754A) || m17754A.startsWith(m17754A2)) {
                return 3;
            } else {
                return C2476p0.m17426O0(m17754A2, "-")[0].equals(C2476p0.m17426O0(m17754A, "-")[0]) ? 2 : 0;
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
    private static Point m17736r(boolean z, int i, int i2, int i3, int i4) {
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
        return i5 >= i6 ? new Point(i2, C2476p0.m17383k(i6, i3)) : new Point(C2476p0.m17383k(i5, i4), i);
    }

    /* renamed from: t */
    private static List<Integer> m17734t(C2262r0 c2262r0, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(c2262r0.f9628a);
        for (int i4 = 0; i4 < c2262r0.f9628a; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i5 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i6 = 0; i6 < c2262r0.f9628a; i6++) {
                C2521v0 m18264l = c2262r0.m18264l(i6);
                int i7 = m18264l.f10673q;
                if (i7 > 0 && (i3 = m18264l.f10674r) > 0) {
                    Point m17736r = m17736r(z, i, i2, i7, i3);
                    int i8 = m18264l.f10673q;
                    int i9 = m18264l.f10674r;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (m17736r.x * 0.98f)) && i9 >= ((int) (m17736r.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int m17049D = c2262r0.m18264l(((Integer) arrayList.get(size)).intValue()).m17049D();
                    if (m17049D == -1 || m17049D > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: u */
    protected static boolean m17733u(int i, boolean z) {
        int m17185d = C2502r1.m17185d(i);
        return m17185d == 4 || (z && m17185d == 3);
    }

    /* renamed from: v */
    private static boolean m17732v(C2521v0 c2521v0, int i, C2521v0 c2521v02, int i2, boolean z, boolean z2, boolean z3) {
        int i3;
        int i4;
        String str;
        int i5;
        if (!m17733u(i, false) || (i3 = c2521v0.f10664h) == -1 || i3 > i2) {
            return false;
        }
        if (!z3 && ((i5 = c2521v0.f10681y) == -1 || i5 != c2521v02.f10681y)) {
            return false;
        }
        if (!z && ((str = c2521v0.f10668l) == null || !TextUtils.equals(str, c2521v02.f10668l))) {
            return false;
        }
        return z2 || ((i4 = c2521v0.f10682z) != -1 && i4 == c2521v02.f10682z);
    }

    /* renamed from: w */
    private static boolean m17731w(C2521v0 c2521v0, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if ((c2521v0.f10661e & 16384) == 0 && m17733u(i, false) && (i & i2) != 0) {
            if (str != null && !C2476p0.m17401b(c2521v0.f10668l, str)) {
                return false;
            }
            int i11 = c2521v0.f10673q;
            if (i11 != -1 && (i7 > i11 || i11 > i3)) {
                return false;
            }
            int i12 = c2521v0.f10674r;
            if (i12 != -1 && (i8 > i12 || i12 > i4)) {
                return false;
            }
            float f = c2521v0.f10675s;
            if (f != -1.0f && (i9 > f || f > i5)) {
                return false;
            }
            int i13 = c2521v0.f10664h;
            return i13 == -1 || (i10 <= i13 && i13 <= i6);
        }
        return false;
    }

    /* renamed from: x */
    public static /* synthetic */ int m17730x(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        } else if (num2.intValue() != -1) {
            return num.intValue() - num2.intValue();
        } else {
            return 1;
        }
    }

    /* renamed from: y */
    public static /* synthetic */ int m17729y(Integer num, Integer num2) {
        return 0;
    }

    /* renamed from: z */
    private static void m17728z(AbstractC2421j.C2422a c2422a, int[][][] iArr, C2516t1[] c2516t1Arr, AbstractC2417h[] abstractC2417hArr) {
        boolean z;
        boolean z2 = false;
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < c2422a.m17674c(); i3++) {
            int m17673d = c2422a.m17673d(i3);
            AbstractC2417h abstractC2417h = abstractC2417hArr[i3];
            if ((m17673d == 1 || m17673d == 2) && abstractC2417h != null && m17753B(iArr[i3], c2422a.m17672e(i3), abstractC2417h)) {
                if (m17673d == 1) {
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
            C2516t1 c2516t1 = new C2516t1(true);
            c2516t1Arr[i2] = c2516t1;
            c2516t1Arr[i] = c2516t1;
        }
    }

    /* renamed from: D */
    protected AbstractC2417h.C2418a[] m17751D(AbstractC2421j.C2422a c2422a, int[][][] iArr, int[] iArr2, C2409d c2409d) {
        int i;
        String str;
        int i2;
        C2407b c2407b;
        String str2;
        int i3;
        int m17674c = c2422a.m17674c();
        AbstractC2417h.C2418a[] c2418aArr = new AbstractC2417h.C2418a[m17674c];
        int i4 = 0;
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 1;
            if (i5 >= m17674c) {
                break;
            }
            if (2 == c2422a.m17673d(i5)) {
                if (!z) {
                    c2418aArr[i5] = m17746I(c2422a.m17672e(i5), iArr[i5], iArr2[i5], c2409d, true);
                    z = c2418aArr[i5] != null;
                }
                if (c2422a.m17672e(i5).f9640b <= 0) {
                    i = 0;
                }
                i6 |= i;
            }
            i5++;
        }
        C2407b c2407b2 = null;
        String str3 = null;
        int i7 = -1;
        int i8 = 0;
        while (i8 < m17674c) {
            if (i == c2422a.m17673d(i8)) {
                i2 = i7;
                c2407b = c2407b2;
                str2 = str3;
                i3 = i8;
                Pair<AbstractC2417h.C2418a, C2407b> m17750E = m17750E(c2422a.m17672e(i8), iArr[i8], iArr2[i8], c2409d, c2409d.f10277L || i6 == 0);
                if (m17750E != null && (c2407b == null || ((C2407b) m17750E.second).compareTo(c2407b) > 0)) {
                    if (i2 != -1) {
                        c2418aArr[i2] = null;
                    }
                    AbstractC2417h.C2418a c2418a = (AbstractC2417h.C2418a) m17750E.first;
                    c2418aArr[i3] = c2418a;
                    str3 = c2418a.f10347a.m18264l(c2418a.f10348b[0]).f10659c;
                    c2407b2 = (C2407b) m17750E.second;
                    i7 = i3;
                    i8 = i3 + 1;
                    i = 1;
                }
            } else {
                i2 = i7;
                c2407b = c2407b2;
                str2 = str3;
                i3 = i8;
            }
            i7 = i2;
            c2407b2 = c2407b;
            str3 = str2;
            i8 = i3 + 1;
            i = 1;
        }
        String str4 = str3;
        C2414g c2414g = null;
        int i9 = -1;
        while (i4 < m17674c) {
            int m17673d = c2422a.m17673d(i4);
            if (m17673d != 1) {
                if (m17673d != 2) {
                    if (m17673d != 3) {
                        c2418aArr[i4] = m17748G(m17673d, c2422a.m17672e(i4), iArr[i4], c2409d);
                    } else {
                        str = str4;
                        Pair<AbstractC2417h.C2418a, C2414g> m17747H = m17747H(c2422a.m17672e(i4), iArr[i4], c2409d, str);
                        if (m17747H != null && (c2414g == null || ((C2414g) m17747H.second).compareTo(c2414g) > 0)) {
                            if (i9 != -1) {
                                c2418aArr[i9] = null;
                            }
                            c2418aArr[i4] = (AbstractC2417h.C2418a) m17747H.first;
                            c2414g = (C2414g) m17747H.second;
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
        return c2418aArr;
    }

    /* renamed from: E */
    protected Pair<AbstractC2417h.C2418a, C2407b> m17750E(C2265s0 c2265s0, int[][] iArr, int i, C2409d c2409d, boolean z) {
        AbstractC2417h.C2418a c2418a = null;
        C2407b c2407b = null;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < c2265s0.f9640b; i4++) {
            C2262r0 m18258l = c2265s0.m18258l(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < m18258l.f9628a; i5++) {
                if (m17733u(iArr2[i5], c2409d.f10275J)) {
                    C2407b c2407b2 = new C2407b(m18258l.m18264l(i5), c2409d, iArr2[i5]);
                    if ((c2407b2.f10251a || c2409d.f10268A) && (c2407b == null || c2407b2.compareTo(c2407b) > 0)) {
                        i2 = i4;
                        i3 = i5;
                        c2407b = c2407b2;
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        C2262r0 m18258l2 = c2265s0.m18258l(i2);
        if (!c2409d.f10274I && !c2409d.f10273H && z) {
            int[] m17740n = m17740n(m18258l2, iArr[i2], i3, c2409d.f10296z, c2409d.f10269B, c2409d.f10270C, c2409d.f10271D);
            if (m17740n.length > 1) {
                c2418a = new AbstractC2417h.C2418a(m18258l2, m17740n);
            }
        }
        if (c2418a == null) {
            c2418a = new AbstractC2417h.C2418a(m18258l2, i3);
        }
        return Pair.create(c2418a, (C2407b) C2445f.m17560e(c2407b));
    }

    /* renamed from: G */
    protected AbstractC2417h.C2418a m17748G(int i, C2265s0 c2265s0, int[][] iArr, C2409d c2409d) {
        C2262r0 c2262r0 = null;
        C2408c c2408c = null;
        int i2 = 0;
        for (int i3 = 0; i3 < c2265s0.f9640b; i3++) {
            C2262r0 m18258l = c2265s0.m18258l(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < m18258l.f9628a; i4++) {
                if (m17733u(iArr2[i4], c2409d.f10275J)) {
                    C2408c c2408c2 = new C2408c(m18258l.m18264l(i4), iArr2[i4]);
                    if (c2408c == null || c2408c2.compareTo(c2408c) > 0) {
                        c2262r0 = m18258l;
                        i2 = i4;
                        c2408c = c2408c2;
                    }
                }
            }
        }
        if (c2262r0 == null) {
            return null;
        }
        return new AbstractC2417h.C2418a(c2262r0, i2);
    }

    /* renamed from: H */
    protected Pair<AbstractC2417h.C2418a, C2414g> m17747H(C2265s0 c2265s0, int[][] iArr, C2409d c2409d, String str) {
        int i = -1;
        C2262r0 c2262r0 = null;
        C2414g c2414g = null;
        for (int i2 = 0; i2 < c2265s0.f9640b; i2++) {
            C2262r0 m18258l = c2265s0.m18258l(i2);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < m18258l.f9628a; i3++) {
                if (m17733u(iArr2[i3], c2409d.f10275J)) {
                    C2414g c2414g2 = new C2414g(m18258l.m18264l(i3), c2409d, iArr2[i3], str);
                    if (c2414g2.f10331a && (c2414g == null || c2414g2.compareTo(c2414g) > 0)) {
                        c2262r0 = m18258l;
                        i = i3;
                        c2414g = c2414g2;
                    }
                }
            }
        }
        if (c2262r0 == null) {
            return null;
        }
        return Pair.create(new AbstractC2417h.C2418a(c2262r0, i), (C2414g) C2445f.m17560e(c2414g));
    }

    /* renamed from: I */
    protected AbstractC2417h.C2418a m17746I(C2265s0 c2265s0, int[][] iArr, int i, C2409d c2409d, boolean z) {
        AbstractC2417h.C2418a m17752C = (c2409d.f10274I || c2409d.f10273H || !z) ? null : m17752C(c2265s0, iArr, i, c2409d);
        return m17752C == null ? m17749F(c2265s0, iArr, c2409d) : m17752C;
    }

    /* renamed from: J */
    public void m17745J(C2409d c2409d) {
        C2445f.m17560e(c2409d);
        if (!this.f10250h.getAndSet(c2409d).equals(c2409d)) {
            m17656c();
        }
    }

    /* renamed from: K */
    public void m17744K(C2411e c2411e) {
        m17745J(c2411e.mo17661a());
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2421j
    /* renamed from: j */
    protected final Pair<C2516t1[], AbstractC2417h[]> mo17677j(AbstractC2421j.C2422a c2422a, int[][][] iArr, int[] iArr2, AbstractC2216e0.C2217a c2217a, AbstractC2539y1 abstractC2539y1) {
        C2409d c2409d = this.f10250h.get();
        int m17674c = c2422a.m17674c();
        AbstractC2417h.C2418a[] m17751D = m17751D(c2422a, iArr, iArr2, c2409d);
        int i = 0;
        while (true) {
            AbstractC2417h.C2418a c2418a = null;
            if (i >= m17674c) {
                break;
            }
            if (c2409d.m17719I(i)) {
                m17751D[i] = null;
            } else {
                C2265s0 m17672e = c2422a.m17672e(i);
                if (c2409d.m17717K(i, m17672e)) {
                    C2412f m17718J = c2409d.m17718J(i, m17672e);
                    if (m17718J != null) {
                        c2418a = new AbstractC2417h.C2418a(m17672e.m18258l(m17718J.f10326a), m17718J.f10327b, m17718J.f10329d, Integer.valueOf(m17718J.f10330e));
                    }
                    m17751D[i] = c2418a;
                }
            }
            i++;
        }
        AbstractC2417h[] mo17682a = this.f10249g.mo17682a(m17751D, m17658a(), c2217a, abstractC2539y1);
        C2516t1[] c2516t1Arr = new C2516t1[m17674c];
        for (int i2 = 0; i2 < m17674c; i2++) {
            c2516t1Arr[i2] = !c2409d.m17719I(i2) && (c2422a.m17673d(i2) == 7 || mo17682a[i2] != null) ? C2516t1.f10645a : null;
        }
        if (c2409d.f10276K) {
            m17728z(c2422a, iArr, c2516t1Arr, mo17682a);
        }
        return Pair.create(c2516t1Arr, mo17682a);
    }

    /* renamed from: s */
    public C2409d m17735s() {
        return this.f10250h.get();
    }
}
