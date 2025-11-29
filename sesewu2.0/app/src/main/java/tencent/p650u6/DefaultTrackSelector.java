package tencent.p650u6;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ComparisonChain;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.NaturalOrdering;
import tencent.p092c9.Ordering;
import tencent.p092c9.RegularImmutableList;
import tencent.p092c9.ReverseNaturalOrdering;
import tencent.p650u6.AdaptiveTrackSelection;
import tencent.p650u6.ExoTrackSelection;
import tencent.p650u6.TrackSelectionParameters;
import tencent.p650u6.TrackSelector;
import tencent.p679v4.C5768v0;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;
import tencent.p774y6.SystemHandlerWrapper;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.u6.f */
/* loaded from: classes.dex */
public class DefaultTrackSelector extends MappingTrackSelector {

    /* renamed from: f */
    public static final int[] f21078f = new int[0];

    /* renamed from: g */
    public static final Ordering<Integer> f21079g = Ordering.m9451a(C5563c.f21055a);

    /* renamed from: h */
    public static final Ordering<Integer> f21080h = Ordering.m9451a(C5562b.f21054a);

    /* renamed from: d */
    public final ExoTrackSelection.AbstractC5577b f21081d;

    /* renamed from: e */
    public final AtomicReference<C5569d> f21082e;

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: tencent.u6.f$b */
    /* loaded from: classes.dex */
    public static final class C5567b implements Comparable<C5567b> {

        /* renamed from: a */
        public final boolean f21083a;

        /* renamed from: b */
        public final String f21084b;

        /* renamed from: c */
        public final C5569d f21085c;

        /* renamed from: d */
        public final boolean f21086d;

        /* renamed from: e */
        public final int f21087e;

        /* renamed from: f */
        public final int f21088f;

        /* renamed from: g */
        public final int f21089g;

        /* renamed from: h */
        public final int f21090h;

        /* renamed from: i */
        public final int f21091i;

        /* renamed from: j */
        public final boolean f21092j;

        /* renamed from: k */
        public final int f21093k;

        /* renamed from: l */
        public final int f21094l;

        /* renamed from: m */
        public final int f21095m;

        /* renamed from: n */
        public final int f21096n;

        public C5567b(Format y0Var, C5569d dVar, int i) {
            int i2;
            int i3;
            String str;
            String[] strArr;
            int i4;
            this.f21085c = dVar;
            this.f21084b = DefaultTrackSelector.m3117i(y0Var.f22196c);
            int i5 = 0;
            this.f21086d = DefaultTrackSelector.m3119g(i, false);
            int i6 = 0;
            while (true) {
                i2 = Integer.MAX_VALUE;
                if (i6 >= dVar.f21193a.size()) {
                    i3 = 0;
                    i6 = Integer.MAX_VALUE;
                    break;
                }
                i3 = DefaultTrackSelector.m3122d(y0Var, dVar.f21193a.get(i6), false);
                if (i3 > 0) {
                    break;
                }
                i6++;
            }
            this.f21088f = i6;
            this.f21087e = i3;
            this.f21089g = Integer.bitCount(y0Var.f22198e & dVar.f21194b);
            this.f21092j = (y0Var.f22197d & 1) != 0;
            int i7 = y0Var.f22218y;
            this.f21093k = i7;
            this.f21094l = y0Var.f22219z;
            int i8 = y0Var.f22201h;
            this.f21095m = i8;
            this.f21083a = (i8 == -1 || i8 <= dVar.f21126x) && (i7 == -1 || i7 <= dVar.f21125w);
            int i9 = C6958m0.f26345a;
            Configuration configuration = Resources.getSystem().getConfiguration();
            int i10 = C6958m0.f26345a;
            if (i10 >= 24) {
                strArr = C6958m0.m635R(configuration.getLocales().toLanguageTags(), ",");
            } else {
                String[] strArr2 = new String[1];
                Locale locale = configuration.locale;
                if (i10 >= 21) {
                    str = locale.toLanguageTag();
                } else {
                    str = locale.toString();
                }
                strArr2[0] = str;
                strArr = strArr2;
            }
            for (int i11 = 0; i11 < strArr.length; i11++) {
                strArr[i11] = C6958m0.m642K(strArr[i11]);
            }
            int i12 = 0;
            while (true) {
                if (i12 >= strArr.length) {
                    i4 = 0;
                    i12 = Integer.MAX_VALUE;
                    break;
                }
                i4 = DefaultTrackSelector.m3122d(y0Var, strArr[i12], false);
                if (i4 > 0) {
                    break;
                }
                i12++;
            }
            this.f21090h = i12;
            this.f21091i = i4;
            while (true) {
                if (i5 >= dVar.f21102C.size()) {
                    break;
                }
                String str2 = y0Var.f22205l;
                if (str2 != null && str2.equals(dVar.f21102C.get(i5))) {
                    i2 = i5;
                    break;
                }
                i5++;
            }
            this.f21096n = i2;
        }

        /* renamed from: a */
        public int compareTo(C5567b bVar) {
            Ordering<Integer> k0Var;
            Ordering<Integer> k0Var2;
            if (!this.f21083a || !this.f21086d) {
                k0Var = DefaultTrackSelector.f21079g.mo9431b();
            } else {
                k0Var = DefaultTrackSelector.f21079g;
            }
            ComparisonChain c = ComparisonChain.f6727a.mo9435c(this.f21086d, bVar.f21086d);
            Integer valueOf = Integer.valueOf(this.f21088f);
            Integer valueOf2 = Integer.valueOf(bVar.f21088f);
            ReverseNaturalOrdering o0Var = ReverseNaturalOrdering.f6738a;
            ComparisonChain b = c.mo9436b(valueOf, valueOf2, o0Var).mo9437a(this.f21087e, bVar.f21087e).mo9437a(this.f21089g, bVar.f21089g).mo9435c(this.f21083a, bVar.f21083a).mo9436b(Integer.valueOf(this.f21096n), Integer.valueOf(bVar.f21096n), o0Var);
            Integer valueOf3 = Integer.valueOf(this.f21095m);
            Integer valueOf4 = Integer.valueOf(bVar.f21095m);
            if (this.f21085c.f21103D) {
                k0Var2 = DefaultTrackSelector.f21079g.mo9431b();
            } else {
                k0Var2 = DefaultTrackSelector.f21080h;
            }
            ComparisonChain b2 = b.mo9436b(valueOf3, valueOf4, k0Var2).mo9435c(this.f21092j, bVar.f21092j).mo9436b(Integer.valueOf(this.f21090h), Integer.valueOf(bVar.f21090h), o0Var).mo9437a(this.f21091i, bVar.f21091i).mo9436b(Integer.valueOf(this.f21093k), Integer.valueOf(bVar.f21093k), k0Var).mo9436b(Integer.valueOf(this.f21094l), Integer.valueOf(bVar.f21094l), k0Var);
            Integer valueOf5 = Integer.valueOf(this.f21095m);
            Integer valueOf6 = Integer.valueOf(bVar.f21095m);
            if (!C6958m0.m628a(this.f21084b, bVar.f21084b)) {
                k0Var = DefaultTrackSelector.f21080h;
            }
            return b2.mo9436b(valueOf5, valueOf6, k0Var).mo9433e();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: tencent.u6.f$c */
    /* loaded from: classes.dex */
    public static final class C5568c implements Comparable<C5568c> {

        /* renamed from: a */
        public final boolean f21097a;

        /* renamed from: b */
        public final boolean f21098b;

        public C5568c(Format y0Var, int i) {
            this.f21097a = (y0Var.f22197d & 1) == 0 ? false : true;
            this.f21098b = DefaultTrackSelector.m3119g(i, false);
        }

        /* renamed from: a */
        public int compareTo(C5568c cVar) {
            return ComparisonChain.f6727a.mo9435c(this.f21098b, cVar.f21098b).mo9435c(this.f21097a, cVar.f21097a).mo9433e();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: tencent.u6.f$g */
    /* loaded from: classes.dex */
    public static final class C5574g implements Comparable<C5574g> {

        /* renamed from: a */
        public final boolean f21162a;

        /* renamed from: b */
        public final boolean f21163b;

        /* renamed from: c */
        public final boolean f21164c;

        /* renamed from: d */
        public final boolean f21165d;

        /* renamed from: e */
        public final int f21166e;

        /* renamed from: f */
        public final int f21167f;

        /* renamed from: g */
        public final int f21168g;

        /* renamed from: h */
        public final int f21169h;

        /* renamed from: i */
        public final boolean f21170i;

        public C5574g(Format y0Var, C5569d dVar, int i, String str) {
            ImmutableList<String> rVar;
            int i2;
            boolean z = false;
            this.f21163b = DefaultTrackSelector.m3119g(i, false);
            int i3 = y0Var.f22197d & (~dVar.f21198f);
            this.f21164c = (i3 & 1) != 0;
            this.f21165d = (i3 & 2) != 0;
            int i4 = Integer.MAX_VALUE;
            if (dVar.f21195c.isEmpty()) {
                rVar = ImmutableList.m9424v("");
            } else {
                rVar = dVar.f21195c;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= rVar.size()) {
                    i2 = 0;
                    break;
                }
                i2 = DefaultTrackSelector.m3122d(y0Var, rVar.get(i5), dVar.f21197e);
                if (i2 > 0) {
                    i4 = i5;
                    break;
                }
                i5++;
            }
            this.f21166e = i4;
            this.f21167f = i2;
            int bitCount = Integer.bitCount(y0Var.f22198e & dVar.f21196d);
            this.f21168g = bitCount;
            this.f21170i = (y0Var.f22198e & 1088) != 0;
            int d = DefaultTrackSelector.m3122d(y0Var, str, DefaultTrackSelector.m3117i(str) == null);
            this.f21169h = d;
            if (i2 > 0 || ((dVar.f21195c.isEmpty() && bitCount > 0) || this.f21164c || (this.f21165d && d > 0))) {
                z = true;
            }
            this.f21162a = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [tencent.c9.o0, java.util.Comparator] */
        /* renamed from: a */
        public int compareTo(C5574g gVar) {
            ComparisonChain c = ComparisonChain.f6727a.mo9435c(this.f21163b, gVar.f21163b);
            Integer valueOf = Integer.valueOf(this.f21166e);
            Integer valueOf2 = Integer.valueOf(gVar.f21166e);
            NaturalOrdering j0Var = NaturalOrdering.f6693a;
            ?? r4 = ReverseNaturalOrdering.f6738a;
            ComparisonChain c2 = c.mo9436b(valueOf, valueOf2, r4).mo9437a(this.f21167f, gVar.f21167f).mo9437a(this.f21168g, gVar.f21168g).mo9435c(this.f21164c, gVar.f21164c);
            Boolean valueOf3 = Boolean.valueOf(this.f21165d);
            Boolean valueOf4 = Boolean.valueOf(gVar.f21165d);
            if (this.f21167f != 0) {
                j0Var = r4;
            }
            ComparisonChain a = c2.mo9436b(valueOf3, valueOf4, j0Var).mo9437a(this.f21169h, gVar.f21169h);
            if (this.f21168g == 0) {
                a = a.mo9434d(this.f21170i, gVar.f21170i);
            }
            return a.mo9433e();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: tencent.u6.f$h */
    /* loaded from: classes.dex */
    public static final class C5575h implements Comparable<C5575h> {

        /* renamed from: a */
        public final boolean f21171a;

        /* renamed from: b */
        public final C5569d f21172b;

        /* renamed from: c */
        public final boolean f21173c;

        /* renamed from: d */
        public final boolean f21174d;

        /* renamed from: e */
        public final int f21175e;

        /* renamed from: f */
        public final int f21176f;

        /* renamed from: g */
        public final int f21177g;

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
            if (r10 < r8.f21116n) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x005b, code lost:
            if (r10 < r8.f21117o) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:34:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0098 A[EDGE_INSN: B:57:0x0098->B:55:0x0098 ?: BREAK  , SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C5575h(tencent.p679v4.Format r7, tencent.p650u6.DefaultTrackSelector.C5569d r8, int r9, boolean r10) {
            /*
                r6 = this;
                r6.<init>()
                r6.f21172b = r8
                r0 = 1
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                r2 = 0
                r3 = -1
                if (r10 == 0) goto L33
                int r4 = r7.f22210q
                if (r4 == r3) goto L14
                int r5 = r8.f21110h
                if (r4 > r5) goto L33
            L14:
                int r4 = r7.f22211r
                if (r4 == r3) goto L1c
                int r5 = r8.f21111i
                if (r4 > r5) goto L33
            L1c:
                float r4 = r7.f22212s
                int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r5 == 0) goto L29
                int r5 = r8.f21112j
                float r5 = (float) r5
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 > 0) goto L33
            L29:
                int r4 = r7.f22201h
                if (r4 == r3) goto L31
                int r5 = r8.f21113k
                if (r4 > r5) goto L33
            L31:
                r4 = r0
                goto L34
            L33:
                r4 = r2
            L34:
                r6.f21171a = r4
                if (r10 == 0) goto L5e
                int r10 = r7.f22210q
                if (r10 == r3) goto L40
                int r4 = r8.f21114l
                if (r10 < r4) goto L5e
            L40:
                int r10 = r7.f22211r
                if (r10 == r3) goto L48
                int r4 = r8.f21115m
                if (r10 < r4) goto L5e
            L48:
                float r10 = r7.f22212s
                int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
                if (r1 == 0) goto L55
                int r1 = r8.f21116n
                float r1 = (float) r1
                int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
                if (r10 < 0) goto L5e
            L55:
                int r10 = r7.f22201h
                if (r10 == r3) goto L5f
                int r1 = r8.f21117o
                if (r10 < r1) goto L5e
                goto L5f
            L5e:
                r0 = r2
            L5f:
                r6.f21173c = r0
                boolean r9 = tencent.p650u6.DefaultTrackSelector.m3119g(r9, r2)
                r6.f21174d = r9
                int r9 = r7.f22201h
                r6.f21175e = r9
                int r9 = r7.f22210q
                if (r9 == r3) goto L76
                int r10 = r7.f22211r
                if (r10 != r3) goto L74
                goto L76
            L74:
                int r3 = r9 * r10
            L76:
                r6.f21176f = r3
                r9 = 2147483647(0x7fffffff, float:NaN)
            L7b:
                tencent.c9.r<java.lang.String> r10 = r8.f21124v
                int r10 = r10.size()
                if (r2 >= r10) goto L98
                java.lang.String r10 = r7.f22205l
                if (r10 == 0) goto L95
                tencent.c9.r<java.lang.String> r0 = r8.f21124v
                java.lang.Object r0 = r0.get(r2)
                boolean r10 = r10.equals(r0)
                if (r10 == 0) goto L95
                r9 = r2
                goto L98
            L95:
                int r2 = r2 + 1
                goto L7b
            L98:
                r6.f21177g = r9
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p650u6.DefaultTrackSelector.C5575h.<init>(tencent.v4.y0, tencent.u6.f$d, int, boolean):void");
        }

        /* renamed from: a */
        public int compareTo(C5575h hVar) {
            Object obj;
            Ordering<Integer> k0Var;
            if (!this.f21171a || !this.f21174d) {
                obj = DefaultTrackSelector.f21079g.mo9431b();
            } else {
                obj = DefaultTrackSelector.f21079g;
            }
            ComparisonChain b = ComparisonChain.f6727a.mo9435c(this.f21174d, hVar.f21174d).mo9435c(this.f21171a, hVar.f21171a).mo9435c(this.f21173c, hVar.f21173c).mo9436b(Integer.valueOf(this.f21177g), Integer.valueOf(hVar.f21177g), ReverseNaturalOrdering.f6738a);
            Integer valueOf = Integer.valueOf(this.f21175e);
            Integer valueOf2 = Integer.valueOf(hVar.f21175e);
            if (this.f21172b.f21103D) {
                k0Var = DefaultTrackSelector.f21079g.mo9431b();
            } else {
                k0Var = DefaultTrackSelector.f21080h;
            }
            return b.mo9436b(valueOf, valueOf2, k0Var).mo9436b(Integer.valueOf(this.f21176f), Integer.valueOf(hVar.f21176f), obj).mo9436b(Integer.valueOf(this.f21175e), Integer.valueOf(hVar.f21175e), obj).mo9433e();
        }
    }

    @Deprecated
    public DefaultTrackSelector() {
        C5569d dVar = C5569d.f21099U;
        this.f21081d = new AdaptiveTrackSelection.C5565b();
        this.f21082e = new AtomicReference<>(dVar);
    }

    /* renamed from: d */
    public static int m3122d(Format y0Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(y0Var.f22196c)) {
            return 4;
        }
        String i = m3117i(str);
        String i2 = m3117i(y0Var.f22196c);
        if (i2 == null || i == null) {
            return (!z || i2 != null) ? 0 : 1;
        }
        if (i2.startsWith(i) || i.startsWith(i2)) {
            return 3;
        }
        int i3 = C6958m0.f26345a;
        return i2.split("-", 2)[0].equals(i.split("-", 2)[0]) ? 2 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.Integer> m3120f(tencent.p804z5.TrackGroup r12, int r13, int r14, boolean r15) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r12.f27205a
            r0.<init>(r1)
            r1 = 0
            r2 = r1
        L9:
            int r3 = r12.f27205a
            if (r2 >= r3) goto L17
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L9
        L17:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r13 == r2) goto Laa
            if (r14 != r2) goto L20
            goto Laa
        L20:
            r3 = r1
            r4 = r2
        L22:
            int r5 = r12.f27205a
            r6 = 1
            if (r3 >= r5) goto L7c
            tencent.v4.y0[] r5 = r12.f27206b
            r5 = r5[r3]
            int r7 = r5.f22210q
            if (r7 <= 0) goto L79
            int r8 = r5.f22211r
            if (r8 <= 0) goto L79
            if (r15 == 0) goto L43
            if (r7 <= r8) goto L39
            r9 = r6
            goto L3a
        L39:
            r9 = r1
        L3a:
            if (r13 <= r14) goto L3d
            goto L3e
        L3d:
            r6 = r1
        L3e:
            if (r9 == r6) goto L43
            r6 = r13
            r9 = r14
            goto L45
        L43:
            r9 = r13
            r6 = r14
        L45:
            int r10 = r7 * r6
            int r11 = r8 * r9
            if (r10 < r11) goto L55
            android.graphics.Point r6 = new android.graphics.Point
            int r7 = tencent.p774y6.C6958m0.m622g(r11, r7)
            r6.<init>(r9, r7)
            goto L5f
        L55:
            android.graphics.Point r7 = new android.graphics.Point
            int r8 = tencent.p774y6.C6958m0.m622g(r10, r8)
            r7.<init>(r8, r6)
            r6 = r7
        L5f:
            int r7 = r5.f22210q
            int r5 = r5.f22211r
            int r8 = r7 * r5
            int r9 = r6.x
            float r9 = (float) r9
            r10 = 1065017672(0x3f7ae148, float:0.98)
            float r9 = r9 * r10
            int r9 = (int) r9
            if (r7 < r9) goto L79
            int r6 = r6.y
            float r6 = (float) r6
            float r6 = r6 * r10
            int r6 = (int) r6
            if (r5 < r6) goto L79
            if (r8 >= r4) goto L79
            r4 = r8
        L79:
            int r3 = r3 + 1
            goto L22
        L7c:
            if (r4 == r2) goto Laa
            int r13 = r0.size()
            int r13 = r13 - r6
        L83:
            if (r13 < 0) goto Laa
            java.lang.Object r14 = r0.get(r13)
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r14 = r14.intValue()
            tencent.v4.y0[] r15 = r12.f27206b
            r14 = r15[r14]
            int r15 = r14.f22210q
            r1 = -1
            if (r15 == r1) goto L9f
            int r14 = r14.f22211r
            if (r14 != r1) goto L9d
            goto L9f
        L9d:
            int r15 = r15 * r14
            goto La0
        L9f:
            r15 = r1
        La0:
            if (r15 == r1) goto La4
            if (r15 <= r4) goto La7
        La4:
            r0.remove(r13)
        La7:
            int r13 = r13 + (-1)
            goto L83
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p650u6.DefaultTrackSelector.m3120f(tencent.z5.q0, int, int, boolean):java.util.List");
    }

    /* renamed from: g */
    public static boolean m3119g(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    /* renamed from: h */
    public static boolean m3118h(Format y0Var, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11;
        if ((y0Var.f22198e & 16384) != 0 || !m3119g(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !C6958m0.m628a(y0Var.f22205l, str)) {
            return false;
        }
        int i12 = y0Var.f22210q;
        if (i12 != -1 && (i7 > i12 || i12 > i3)) {
            return false;
        }
        int i13 = y0Var.f22211r;
        if (i13 != -1 && (i8 > i13 || i13 > i4)) {
            return false;
        }
        float f = y0Var.f22212s;
        return (f == -1.0f || (((float) i9) <= f && f <= ((float) i5))) && (i11 = y0Var.f22201h) != -1 && i10 <= i11 && i11 <= i6;
    }

    /* renamed from: i */
    public static String m3117i(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:387:0x07bf, code lost:
        if (r6 != 2) goto L388;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x016c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0172 A[LOOP:1: B:23:0x0046->B:66:0x0172, LOOP_END] */
    @Override // tencent.p650u6.MappingTrackSelector
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair<tencent.p679v4.RendererConfiguration[], tencent.p650u6.ExoTrackSelection[]> mo3090c(tencent.p650u6.MappingTrackSelector.C5578a r48, int[][][] r49, int[] r50, tencent.p804z5.AbstractC7134d0.C7135a r51, tencent.p679v4.Timeline r52) {
        /*
            Method dump skipped, instructions count: 2076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p650u6.DefaultTrackSelector.mo3090c(tencent.u6.i$a, int[][][], int[], tencent.z5.d0$a, tencent.v4.z1):android.util.Pair");
    }

    /* renamed from: e */
    public C5569d m3121e() {
        return this.f21082e.get();
    }

    /* renamed from: j */
    public void m3116j(C5571e eVar) {
        TrackSelector.AbstractC5581a aVar;
        C5569d b = eVar.m3111b();
        if (!this.f21082e.getAndSet(b).equals(b) && (aVar = this.f21205a) != null) {
            ((SystemHandlerWrapper) ((C5768v0) aVar).f22076g).m669e(10);
        }
    }

    public DefaultTrackSelector(Context context) {
        AdaptiveTrackSelection.C5565b bVar = new AdaptiveTrackSelection.C5565b();
        C5569d dVar = C5569d.f21099U;
        C5569d b = new C5571e(context).m3111b();
        this.f21081d = bVar;
        this.f21082e = new AtomicReference<>(b);
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: tencent.u6.f$f */
    /* loaded from: classes.dex */
    public static final class C5572f implements Parcelable {
        public static final Parcelable.Creator<C5572f> CREATOR = new C5573a();

        /* renamed from: a */
        public final int f21158a;

        /* renamed from: b */
        public final int[] f21159b;

        /* renamed from: c */
        public final int f21160c;

        /* renamed from: d */
        public final int f21161d;

        /* compiled from: DefaultTrackSelector.java */
        /* renamed from: tencent.u6.f$f$a */
        /* loaded from: classes.dex */
        public class C5573a implements Parcelable.Creator<C5572f> {
            @Override // android.os.Parcelable.Creator
            public C5572f createFromParcel(Parcel parcel) {
                return new C5572f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C5572f[] newArray(int i) {
                return new C5572f[i];
            }
        }

        public C5572f(int i, int... iArr) {
            this.f21158a = i;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f21159b = copyOf;
            this.f21160c = iArr.length;
            this.f21161d = 0;
            Arrays.sort(copyOf);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C5572f.class != obj.getClass()) {
                return false;
            }
            C5572f fVar = (C5572f) obj;
            return this.f21158a == fVar.f21158a && Arrays.equals(this.f21159b, fVar.f21159b) && this.f21161d == fVar.f21161d;
        }

        public int hashCode() {
            return ((Arrays.hashCode(this.f21159b) + (this.f21158a * 31)) * 31) + this.f21161d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f21158a);
            parcel.writeInt(this.f21159b.length);
            parcel.writeIntArray(this.f21159b);
            parcel.writeInt(this.f21161d);
        }

        public C5572f(Parcel parcel) {
            this.f21158a = parcel.readInt();
            int readByte = parcel.readByte();
            this.f21160c = readByte;
            int[] iArr = new int[readByte];
            this.f21159b = iArr;
            parcel.readIntArray(iArr);
            this.f21161d = parcel.readInt();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: tencent.u6.f$d */
    /* loaded from: classes.dex */
    public static final class C5569d extends TrackSelectionParameters {

        /* renamed from: A */
        public final boolean f21100A;

        /* renamed from: B */
        public final boolean f21101B;

        /* renamed from: C */
        public final ImmutableList<String> f21102C;

        /* renamed from: D */
        public final boolean f21103D;

        /* renamed from: O */
        public final boolean f21104O;

        /* renamed from: P */
        public final boolean f21105P;

        /* renamed from: Q */
        public final boolean f21106Q;

        /* renamed from: R */
        public final boolean f21107R;

        /* renamed from: S */
        public final SparseArray<Map<TrackGroupArray, C5572f>> f21108S;

        /* renamed from: T */
        public final SparseBooleanArray f21109T;

        /* renamed from: h */
        public final int f21110h;

        /* renamed from: i */
        public final int f21111i;

        /* renamed from: j */
        public final int f21112j;

        /* renamed from: k */
        public final int f21113k;

        /* renamed from: l */
        public final int f21114l;

        /* renamed from: m */
        public final int f21115m;

        /* renamed from: n */
        public final int f21116n;

        /* renamed from: o */
        public final int f21117o;

        /* renamed from: p */
        public final boolean f21118p;

        /* renamed from: q */
        public final boolean f21119q;

        /* renamed from: r */
        public final boolean f21120r;

        /* renamed from: s */
        public final int f21121s;

        /* renamed from: t */
        public final int f21122t;

        /* renamed from: u */
        public final boolean f21123u;

        /* renamed from: v */
        public final ImmutableList<String> f21124v;

        /* renamed from: w */
        public final int f21125w;

        /* renamed from: x */
        public final int f21126x;

        /* renamed from: y */
        public final boolean f21127y;

        /* renamed from: z */
        public final boolean f21128z;

        /* renamed from: U */
        public static final C5569d f21099U = new C5571e().m3111b();
        public static final Parcelable.Creator<C5569d> CREATOR = new C5570a();

        /* compiled from: DefaultTrackSelector.java */
        /* renamed from: tencent.u6.f$d$a */
        /* loaded from: classes.dex */
        public class C5570a implements Parcelable.Creator<C5569d> {
            @Override // android.os.Parcelable.Creator
            public C5569d createFromParcel(Parcel parcel) {
                return new C5569d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C5569d[] newArray(int i) {
                return new C5569d[i];
            }
        }

        public C5569d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, int i9, int i10, boolean z4, ImmutableList<String> rVar, ImmutableList<String> rVar2, int i11, int i12, int i13, boolean z5, boolean z6, boolean z7, boolean z8, ImmutableList<String> rVar3, ImmutableList<String> rVar4, int i14, boolean z9, int i15, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, SparseArray<Map<TrackGroupArray, C5572f>> sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(rVar2, i11, rVar4, i14, z9, i15);
            this.f21110h = i;
            this.f21111i = i2;
            this.f21112j = i3;
            this.f21113k = i4;
            this.f21114l = i5;
            this.f21115m = i6;
            this.f21116n = i7;
            this.f21117o = i8;
            this.f21118p = z;
            this.f21119q = z2;
            this.f21120r = z3;
            this.f21121s = i9;
            this.f21122t = i10;
            this.f21123u = z4;
            this.f21124v = rVar;
            this.f21125w = i12;
            this.f21126x = i13;
            this.f21127y = z5;
            this.f21128z = z6;
            this.f21100A = z7;
            this.f21101B = z8;
            this.f21102C = rVar3;
            this.f21103D = z10;
            this.f21104O = z11;
            this.f21105P = z12;
            this.f21106Q = z13;
            this.f21107R = z14;
            this.f21108S = sparseArray;
            this.f21109T = sparseBooleanArray;
        }

        /* renamed from: a */
        public C5571e m3113a() {
            return new C5571e(this, null);
        }

        /* renamed from: b */
        public final boolean m3112b(int i, TrackGroupArray r0Var) {
            Map<TrackGroupArray, C5572f> map = this.f21108S.get(i);
            return map != null && map.containsKey(r0Var);
        }

        @Override // tencent.p650u6.TrackSelectionParameters, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x00f6 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0150 A[LOOP:1: B:79:0x00f9->B:94:0x0150, LOOP_END] */
        @Override // tencent.p650u6.TrackSelectionParameters
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean equals(java.lang.Object r11) {
            /*
                Method dump skipped, instructions count: 346
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p650u6.DefaultTrackSelector.C5569d.equals(java.lang.Object):boolean");
        }

        @Override // tencent.p650u6.TrackSelectionParameters
        public int hashCode() {
            int hashCode = this.f21124v.hashCode();
            return ((((((((((this.f21102C.hashCode() + ((((((((((((((hashCode + (((((((((((((((((((((((((((((super.hashCode() * 31) + this.f21110h) * 31) + this.f21111i) * 31) + this.f21112j) * 31) + this.f21113k) * 31) + this.f21114l) * 31) + this.f21115m) * 31) + this.f21116n) * 31) + this.f21117o) * 31) + (this.f21118p ? 1 : 0)) * 31) + (this.f21119q ? 1 : 0)) * 31) + (this.f21120r ? 1 : 0)) * 31) + (this.f21123u ? 1 : 0)) * 31) + this.f21121s) * 31) + this.f21122t) * 31)) * 31) + this.f21125w) * 31) + this.f21126x) * 31) + (this.f21127y ? 1 : 0)) * 31) + (this.f21128z ? 1 : 0)) * 31) + (this.f21100A ? 1 : 0)) * 31) + (this.f21101B ? 1 : 0)) * 31)) * 31) + (this.f21103D ? 1 : 0)) * 31) + (this.f21104O ? 1 : 0)) * 31) + (this.f21105P ? 1 : 0)) * 31) + (this.f21106Q ? 1 : 0)) * 31) + (this.f21107R ? 1 : 0);
        }

        @Override // tencent.p650u6.TrackSelectionParameters, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f21110h);
            parcel.writeInt(this.f21111i);
            parcel.writeInt(this.f21112j);
            parcel.writeInt(this.f21113k);
            parcel.writeInt(this.f21114l);
            parcel.writeInt(this.f21115m);
            parcel.writeInt(this.f21116n);
            parcel.writeInt(this.f21117o);
            boolean z = this.f21118p;
            int i2 = C6958m0.f26345a;
            parcel.writeInt(z ? 1 : 0);
            parcel.writeInt(this.f21119q ? 1 : 0);
            parcel.writeInt(this.f21120r ? 1 : 0);
            parcel.writeInt(this.f21121s);
            parcel.writeInt(this.f21122t);
            parcel.writeInt(this.f21123u ? 1 : 0);
            parcel.writeList(this.f21124v);
            parcel.writeInt(this.f21125w);
            parcel.writeInt(this.f21126x);
            parcel.writeInt(this.f21127y ? 1 : 0);
            parcel.writeInt(this.f21128z ? 1 : 0);
            parcel.writeInt(this.f21100A ? 1 : 0);
            parcel.writeInt(this.f21101B ? 1 : 0);
            parcel.writeList(this.f21102C);
            parcel.writeInt(this.f21103D ? 1 : 0);
            parcel.writeInt(this.f21104O ? 1 : 0);
            parcel.writeInt(this.f21105P ? 1 : 0);
            parcel.writeInt(this.f21106Q ? 1 : 0);
            parcel.writeInt(this.f21107R ? 1 : 0);
            SparseArray<Map<TrackGroupArray, C5572f>> sparseArray = this.f21108S;
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = sparseArray.keyAt(i3);
                Map<TrackGroupArray, C5572f> valueAt = sparseArray.valueAt(i3);
                int size2 = valueAt.size();
                parcel.writeInt(keyAt);
                parcel.writeInt(size2);
                for (Map.Entry<TrackGroupArray, C5572f> entry : valueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
            parcel.writeSparseBooleanArray(this.f21109T);
        }

        public C5569d(Parcel parcel) {
            super(parcel);
            this.f21110h = parcel.readInt();
            this.f21111i = parcel.readInt();
            this.f21112j = parcel.readInt();
            this.f21113k = parcel.readInt();
            this.f21114l = parcel.readInt();
            this.f21115m = parcel.readInt();
            this.f21116n = parcel.readInt();
            this.f21117o = parcel.readInt();
            int i = C6958m0.f26345a;
            boolean z = true;
            this.f21118p = parcel.readInt() != 0;
            this.f21119q = parcel.readInt() != 0;
            this.f21120r = parcel.readInt() != 0;
            this.f21121s = parcel.readInt();
            this.f21122t = parcel.readInt();
            this.f21123u = parcel.readInt() != 0;
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, null);
            this.f21124v = ImmutableList.m9427r(arrayList);
            this.f21125w = parcel.readInt();
            this.f21126x = parcel.readInt();
            this.f21127y = parcel.readInt() != 0;
            this.f21128z = parcel.readInt() != 0;
            this.f21100A = parcel.readInt() != 0;
            this.f21101B = parcel.readInt() != 0;
            ArrayList arrayList2 = new ArrayList();
            parcel.readList(arrayList2, null);
            this.f21102C = ImmutableList.m9427r(arrayList2);
            this.f21103D = parcel.readInt() != 0;
            this.f21104O = parcel.readInt() != 0;
            this.f21105P = parcel.readInt() != 0;
            this.f21106Q = parcel.readInt() != 0;
            this.f21107R = parcel.readInt() == 0 ? false : z;
            int readInt = parcel.readInt();
            SparseArray<Map<TrackGroupArray, C5572f>> sparseArray = new SparseArray<>(readInt);
            for (int i2 = 0; i2 < readInt; i2++) {
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                HashMap hashMap = new HashMap(readInt3);
                for (int i3 = 0; i3 < readInt3; i3++) {
                    TrackGroupArray r0Var = (TrackGroupArray) parcel.readParcelable(TrackGroupArray.class.getClassLoader());
                    Objects.requireNonNull(r0Var);
                    hashMap.put(r0Var, (C5572f) parcel.readParcelable(C5572f.class.getClassLoader()));
                }
                sparseArray.put(readInt2, hashMap);
            }
            this.f21108S = sparseArray;
            this.f21109T = parcel.readSparseBooleanArray();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: tencent.u6.f$e */
    /* loaded from: classes.dex */
    public static final class C5571e extends TrackSelectionParameters.C5580b {

        /* renamed from: A */
        public boolean f21129A;

        /* renamed from: B */
        public ImmutableList<String> f21130B;

        /* renamed from: C */
        public boolean f21131C;

        /* renamed from: D */
        public boolean f21132D;

        /* renamed from: E */
        public boolean f21133E;

        /* renamed from: F */
        public boolean f21134F;

        /* renamed from: G */
        public boolean f21135G;

        /* renamed from: H */
        public final SparseArray<Map<TrackGroupArray, C5572f>> f21136H;

        /* renamed from: I */
        public final SparseBooleanArray f21137I;

        /* renamed from: g */
        public int f21138g;

        /* renamed from: h */
        public int f21139h;

        /* renamed from: i */
        public int f21140i;

        /* renamed from: j */
        public int f21141j;

        /* renamed from: k */
        public int f21142k;

        /* renamed from: l */
        public int f21143l;

        /* renamed from: m */
        public int f21144m;

        /* renamed from: n */
        public int f21145n;

        /* renamed from: o */
        public boolean f21146o;

        /* renamed from: p */
        public boolean f21147p;

        /* renamed from: q */
        public boolean f21148q;

        /* renamed from: r */
        public int f21149r;

        /* renamed from: s */
        public int f21150s;

        /* renamed from: t */
        public boolean f21151t;

        /* renamed from: u */
        public ImmutableList<String> f21152u;

        /* renamed from: v */
        public int f21153v;

        /* renamed from: w */
        public int f21154w;

        /* renamed from: x */
        public boolean f21155x;

        /* renamed from: y */
        public boolean f21156y;

        /* renamed from: z */
        public boolean f21157z;

        public C5571e(Context context) {
            Point point;
            String str;
            DisplayManager displayManager;
            mo3082a(context);
            m3109d();
            this.f21136H = new SparseArray<>();
            this.f21137I = new SparseBooleanArray();
            int i = C6958m0.f26345a;
            Display display = (i < 17 || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : displayManager.getDisplay(0);
            if (display == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Objects.requireNonNull(windowManager);
                display = windowManager.getDefaultDisplay();
            }
            if (i <= 29 && display.getDisplayId() == 0 && C6958m0.m643J(context)) {
                if (!"Sony".equals(C6958m0.f26347c) || !C6958m0.f26348d.startsWith("BRAVIA") || !context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                    if (i < 28) {
                        str = C6958m0.m651B("sys.display-size");
                    } else {
                        str = C6958m0.m651B("vendor.display-size");
                    }
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            String[] R = C6958m0.m635R(str.trim(), "x");
                            if (R.length == 2) {
                                int parseInt = Integer.parseInt(R[0]);
                                int parseInt2 = Integer.parseInt(R[1]);
                                if (parseInt > 0 && parseInt2 > 0) {
                                    point = new Point(parseInt, parseInt2);
                                }
                            }
                        } catch (NumberFormatException unused) {
                        }
                        String valueOf = String.valueOf(str);
                        Log.e("Util", valueOf.length() != 0 ? "Invalid display size: ".concat(valueOf) : new String("Invalid display size: "));
                    }
                } else {
                    point = new Point(3840, 2160);
                }
                int i2 = point.x;
                int i3 = point.y;
                this.f21149r = i2;
                this.f21150s = i3;
                this.f21151t = true;
            }
            point = new Point();
            int i4 = C6958m0.f26345a;
            if (i4 >= 23) {
                Display.Mode mode = display.getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            } else if (i4 >= 17) {
                display.getRealSize(point);
            } else {
                display.getSize(point);
            }
            int i22 = point.x;
            int i32 = point.y;
            this.f21149r = i22;
            this.f21150s = i32;
            this.f21151t = true;
        }

        @Override // tencent.p650u6.TrackSelectionParameters.C5580b
        /* renamed from: a */
        public TrackSelectionParameters.C5580b mo3082a(Context context) {
            super.mo3082a(context);
            return this;
        }

        /* renamed from: b */
        public C5569d m3111b() {
            return new C5569d(this.f21138g, this.f21139h, this.f21140i, this.f21141j, this.f21142k, this.f21143l, this.f21144m, this.f21145n, this.f21146o, this.f21147p, this.f21148q, this.f21149r, this.f21150s, this.f21151t, this.f21152u, this.f21199a, this.f21200b, this.f21153v, this.f21154w, this.f21155x, this.f21156y, this.f21157z, this.f21129A, this.f21130B, this.f21201c, this.f21202d, this.f21203e, this.f21204f, this.f21131C, this.f21132D, this.f21133E, this.f21134F, this.f21135G, this.f21136H, this.f21137I);
        }

        /* renamed from: c */
        public final C5571e m3110c(int i) {
            Map<TrackGroupArray, C5572f> map = this.f21136H.get(i);
            if (map != null && !map.isEmpty()) {
                this.f21136H.remove(i);
            }
            return this;
        }

        @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioMimeTypes"})
        /* renamed from: d */
        public final void m3109d() {
            this.f21138g = Integer.MAX_VALUE;
            this.f21139h = Integer.MAX_VALUE;
            this.f21140i = Integer.MAX_VALUE;
            this.f21141j = Integer.MAX_VALUE;
            this.f21146o = true;
            this.f21147p = false;
            this.f21148q = true;
            this.f21149r = Integer.MAX_VALUE;
            this.f21150s = Integer.MAX_VALUE;
            this.f21151t = true;
            AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
            ImmutableList rVar = RegularImmutableList.f6711e;
            this.f21152u = rVar;
            this.f21153v = Integer.MAX_VALUE;
            this.f21154w = Integer.MAX_VALUE;
            this.f21155x = true;
            this.f21156y = false;
            this.f21157z = false;
            this.f21129A = false;
            this.f21130B = rVar;
            this.f21131C = false;
            this.f21132D = false;
            this.f21133E = true;
            this.f21134F = false;
            this.f21135G = true;
        }

        /* renamed from: e */
        public final C5571e m3108e(int i, boolean z) {
            if (this.f21137I.get(i) == z) {
                return this;
            }
            if (z) {
                this.f21137I.put(i, true);
            } else {
                this.f21137I.delete(i);
            }
            return this;
        }

        @Deprecated
        public C5571e() {
            m3109d();
            this.f21136H = new SparseArray<>();
            this.f21137I = new SparseBooleanArray();
        }

        public C5571e(C5569d dVar, C5566a aVar) {
            super(dVar);
            this.f21138g = dVar.f21110h;
            this.f21139h = dVar.f21111i;
            this.f21140i = dVar.f21112j;
            this.f21141j = dVar.f21113k;
            this.f21142k = dVar.f21114l;
            this.f21143l = dVar.f21115m;
            this.f21144m = dVar.f21116n;
            this.f21145n = dVar.f21117o;
            this.f21146o = dVar.f21118p;
            this.f21147p = dVar.f21119q;
            this.f21148q = dVar.f21120r;
            this.f21149r = dVar.f21121s;
            this.f21150s = dVar.f21122t;
            this.f21151t = dVar.f21123u;
            this.f21152u = dVar.f21124v;
            this.f21153v = dVar.f21125w;
            this.f21154w = dVar.f21126x;
            this.f21155x = dVar.f21127y;
            this.f21156y = dVar.f21128z;
            this.f21157z = dVar.f21100A;
            this.f21129A = dVar.f21101B;
            this.f21130B = dVar.f21102C;
            this.f21131C = dVar.f21103D;
            this.f21132D = dVar.f21104O;
            this.f21133E = dVar.f21105P;
            this.f21134F = dVar.f21106Q;
            this.f21135G = dVar.f21107R;
            SparseArray<Map<TrackGroupArray, C5572f>> sparseArray = dVar.f21108S;
            SparseArray<Map<TrackGroupArray, C5572f>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            this.f21136H = sparseArray2;
            this.f21137I = dVar.f21109T.clone();
        }
    }
}
