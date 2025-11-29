package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k;
import com.google.android.exoplayer2.source.hls.p320v.C4349g;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4580r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p151m2.C2240l;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2278b;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2282e;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2291k;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2294n;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2404e;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2474o0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import p063c.p118i.p182b.p184b.C2751v;
import p063c.p118i.p182b.p186d.C2764c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.i */
/* loaded from: classes.dex */
public class C4315i {

    /* renamed from: a */
    private final AbstractC4322k f16185a;

    /* renamed from: b */
    private final AbstractC4576o f16186b;

    /* renamed from: c */
    private final AbstractC4576o f16187c;

    /* renamed from: d */
    private final C4338t f16188d;

    /* renamed from: e */
    private final Uri[] f16189e;

    /* renamed from: f */
    private final C2521v0[] f16190f;

    /* renamed from: g */
    private final AbstractC4361k f16191g;

    /* renamed from: h */
    private final C2262r0 f16192h;

    /* renamed from: i */
    private final List<C2521v0> f16193i;

    /* renamed from: k */
    private boolean f16195k;

    /* renamed from: m */
    private IOException f16197m;

    /* renamed from: n */
    private Uri f16198n;

    /* renamed from: o */
    private boolean f16199o;

    /* renamed from: p */
    private AbstractC2417h f16200p;

    /* renamed from: r */
    private boolean f16202r;

    /* renamed from: j */
    private final C4313h f16194j = new C4313h(4);

    /* renamed from: l */
    private byte[] f16196l = C2476p0.f10477f;

    /* renamed from: q */
    private long f16201q = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$a */
    /* loaded from: classes.dex */
    public static final class C4316a extends AbstractC2291k {

        /* renamed from: l */
        private byte[] f16203l;

        public C4316a(AbstractC4576o abstractC4576o, C4580r c4580r, C2521v0 c2521v0, int i, Object obj, byte[] bArr) {
            super(abstractC4576o, c4580r, 3, c2521v0, i, obj, bArr);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2291k
        /* renamed from: g */
        protected void mo11983g(byte[] bArr, int i) {
            this.f16203l = Arrays.copyOf(bArr, i);
        }

        /* renamed from: j */
        public byte[] m11982j() {
            return this.f16203l;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.i$b */
    /* loaded from: classes.dex */
    public static final class C4317b {

        /* renamed from: a */
        public AbstractC2282e f16204a;

        /* renamed from: b */
        public boolean f16205b;

        /* renamed from: c */
        public Uri f16206c;

        public C4317b() {
            m11981a();
        }

        /* renamed from: a */
        public void m11981a() {
            this.f16204a = null;
            this.f16205b = false;
            this.f16206c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$c */
    /* loaded from: classes.dex */
    public static final class C4318c extends AbstractC2278b {

        /* renamed from: e */
        private final List<C4349g.C4354e> f16207e;

        /* renamed from: f */
        private final long f16208f;

        /* renamed from: g */
        private final String f16209g;

        public C4318c(String str, long j, List<C4349g.C4354e> list) {
            super(0L, list.size() - 1);
            this.f16209g = str;
            this.f16208f = j;
            this.f16207e = list;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.i$d */
    /* loaded from: classes.dex */
    private static final class C4319d extends AbstractC2404e {

        /* renamed from: g */
        private int f16210g;

        public C4319d(C2262r0 c2262r0, int[] iArr) {
            super(c2262r0, iArr);
            this.f16210g = mo17666k(c2262r0.m18264l(iArr[0]));
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
        /* renamed from: b */
        public int mo11980b() {
            return this.f16210g;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
        /* renamed from: l */
        public void mo11979l(long j, long j2, long j3, List<? extends AbstractC2293m> list, AbstractC2294n[] abstractC2294nArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (!m17756u(this.f16210g, elapsedRealtime)) {
                return;
            }
            for (int i = this.f10241b - 1; i >= 0; i--) {
                if (!m17756u(i, elapsedRealtime)) {
                    this.f16210g = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
        /* renamed from: o */
        public int mo11978o() {
            return 0;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
        /* renamed from: q */
        public Object mo11977q() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$e */
    /* loaded from: classes.dex */
    public static final class C4320e {

        /* renamed from: a */
        public final C4349g.C4354e f16211a;

        /* renamed from: b */
        public final long f16212b;

        /* renamed from: c */
        public final int f16213c;

        /* renamed from: d */
        public final boolean f16214d;

        public C4320e(C4349g.C4354e c4354e, long j, int i) {
            this.f16211a = c4354e;
            this.f16212b = j;
            this.f16213c = i;
            this.f16214d = (c4354e instanceof C4349g.C4351b) && ((C4349g.C4351b) c4354e).f16420m;
        }
    }

    public C4315i(AbstractC4322k abstractC4322k, AbstractC4361k abstractC4361k, Uri[] uriArr, C2521v0[] c2521v0Arr, AbstractC4321j abstractC4321j, AbstractC4539l0 abstractC4539l0, C4338t c4338t, List<C2521v0> list) {
        this.f16185a = abstractC4322k;
        this.f16191g = abstractC4361k;
        this.f16189e = uriArr;
        this.f16190f = c2521v0Arr;
        this.f16188d = c4338t;
        this.f16193i = list;
        AbstractC4576o mo11976a = abstractC4321j.mo11976a(1);
        this.f16186b = mo11976a;
        if (abstractC4539l0 != null) {
            mo11976a.mo10947d(abstractC4539l0);
        }
        this.f16187c = abstractC4321j.mo11976a(3);
        this.f16192h = new C2262r0(c2521v0Arr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((c2521v0Arr[i].f10661e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.f16200p = new C4319d(this.f16192h, C2764c.m16101h(arrayList));
    }

    /* renamed from: c */
    private static Uri m12002c(C4349g c4349g, C4349g.C4354e c4354e) {
        String str;
        if (c4354e == null || (str = c4354e.f16432g) == null) {
            return null;
        }
        return C2474o0.m17459d(c4349g.f16442a, str);
    }

    /* renamed from: e */
    private Pair<Long, Integer> m12000e(C4324m c4324m, boolean z, C4349g c4349g, long j, long j2) {
        int i = -1;
        if (c4324m != null && !z) {
            if (!c4324m.mo11974h()) {
                return new Pair<>(Long.valueOf(c4324m.f9741j), Integer.valueOf(c4324m.f16235p));
            }
            Long valueOf = Long.valueOf(c4324m.f16235p == -1 ? c4324m.mo18196g() : c4324m.f9741j);
            int i2 = c4324m.f16235p;
            if (i2 != -1) {
                i = i2 + 1;
            }
            return new Pair<>(valueOf, Integer.valueOf(i));
        }
        long j3 = c4349g.f16417s + j;
        if (c4324m != null && !this.f16199o) {
            j2 = c4324m.f9696g;
        }
        if (!c4349g.f16411m && j2 >= j3) {
            return new Pair<>(Long.valueOf(c4349g.f16407i + c4349g.f16414p.size()), -1);
        }
        long j4 = j2 - j;
        int i3 = 0;
        int m17393f = C2476p0.m17393f(c4349g.f16414p, Long.valueOf(j4), true, !this.f16191g.isLive() || c4324m == null);
        long j5 = m17393f + c4349g.f16407i;
        if (m17393f >= 0) {
            C4349g.C4353d c4353d = c4349g.f16414p.get(m17393f);
            List<C4349g.C4351b> list = j4 < c4353d.f16430e + c4353d.f16428c ? c4353d.f16425m : c4349g.f16415q;
            while (true) {
                if (i3 >= list.size()) {
                    break;
                }
                C4349g.C4351b c4351b = list.get(i3);
                if (j4 >= c4351b.f16430e + c4351b.f16428c) {
                    i3++;
                } else if (c4351b.f16419l) {
                    j5 += list == c4349g.f16415q ? 1L : 0L;
                    i = i3;
                }
            }
        }
        return new Pair<>(Long.valueOf(j5), Integer.valueOf(i));
    }

    /* renamed from: f */
    private static C4320e m11999f(C4349g c4349g, long j, int i) {
        int i2 = (int) (j - c4349g.f16407i);
        if (i2 == c4349g.f16414p.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i >= c4349g.f16415q.size()) {
                return null;
            }
            return new C4320e(c4349g.f16415q.get(i), j, i);
        }
        C4349g.C4353d c4353d = c4349g.f16414p.get(i2);
        if (i == -1) {
            return new C4320e(c4353d, j, -1);
        }
        if (i < c4353d.f16425m.size()) {
            return new C4320e(c4353d.f16425m.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < c4349g.f16414p.size()) {
            return new C4320e(c4349g.f16414p.get(i3), j + 1, -1);
        }
        if (c4349g.f16415q.isEmpty()) {
            return null;
        }
        return new C4320e(c4349g.f16415q.get(0), j + 1, 0);
    }

    /* renamed from: h */
    static List<C4349g.C4354e> m11997h(C4349g c4349g, long j, int i) {
        int i2 = (int) (j - c4349g.f16407i);
        if (i2 < 0 || c4349g.f16414p.size() < i2) {
            return AbstractC2734q.m16199p();
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        if (i2 < c4349g.f16414p.size()) {
            if (i != -1) {
                C4349g.C4353d c4353d = c4349g.f16414p.get(i2);
                if (i == 0) {
                    arrayList.add(c4353d);
                } else if (i < c4353d.f16425m.size()) {
                    List<C4349g.C4351b> list = c4353d.f16425m;
                    arrayList.addAll(list.subList(i, list.size()));
                }
                i2++;
            }
            List<C4349g.C4353d> list2 = c4349g.f16414p;
            arrayList.addAll(list2.subList(i2, list2.size()));
            i = 0;
        }
        if (c4349g.f16410l != -9223372036854775807L) {
            if (i != -1) {
                i3 = i;
            }
            if (i3 < c4349g.f16415q.size()) {
                List<C4349g.C4351b> list3 = c4349g.f16415q;
                arrayList.addAll(list3.subList(i3, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: k */
    private AbstractC2282e m11994k(Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] m12005c = this.f16194j.m12005c(uri);
        if (m12005c != null) {
            this.f16194j.m12006b(uri, m12005c);
            return null;
        }
        return new C4316a(this.f16187c, new C4580r.C4582b().m11010i(uri).m11017b(1).m11018a(), this.f16190f[i], this.f16200p.mo11978o(), this.f16200p.mo11977q(), this.f16196l);
    }

    /* renamed from: q */
    private long m11988q(long j) {
        long j2 = this.f16201q;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    /* renamed from: u */
    private void m11984u(C4349g c4349g) {
        this.f16201q = c4349g.f16411m ? -9223372036854775807L : c4349g.m11801e() - this.f16191g.mo11762d();
    }

    /* renamed from: a */
    public AbstractC2294n[] m12004a(C4324m c4324m, long j) {
        int i;
        int m18265C = c4324m == null ? -1 : this.f16192h.m18265C(c4324m.f9693d);
        int length = this.f16200p.length();
        AbstractC2294n[] abstractC2294nArr = new AbstractC2294n[length];
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            int mo17667i = this.f16200p.mo17667i(i2);
            Uri uri = this.f16189e[mo17667i];
            if (!this.f16191g.mo11765a(uri)) {
                abstractC2294nArr[i2] = AbstractC2294n.f9742a;
                i = i2;
            } else {
                C4349g mo11756j = this.f16191g.mo11756j(uri, z);
                C2445f.m17560e(mo11756j);
                long mo11762d = mo11756j.f16404f - this.f16191g.mo11762d();
                i = i2;
                Pair<Long, Integer> m12000e = m12000e(c4324m, mo17667i != m18265C, mo11756j, mo11762d, j);
                abstractC2294nArr[i] = new C4318c(mo11756j.f16442a, mo11762d, m11997h(mo11756j, ((Long) m12000e.first).longValue(), ((Integer) m12000e.second).intValue()));
            }
            i2 = i + 1;
            z = false;
        }
        return abstractC2294nArr;
    }

    /* renamed from: b */
    public int m12003b(C4324m c4324m) {
        if (c4324m.f16235p == -1) {
            return 1;
        }
        C4349g c4349g = (C4349g) C2445f.m17560e(this.f16191g.mo11756j(this.f16189e[this.f16192h.m18265C(c4324m.f9693d)], false));
        int i = (int) (c4324m.f9741j - c4349g.f16407i);
        if (i < 0) {
            return 1;
        }
        List<C4349g.C4351b> list = i < c4349g.f16414p.size() ? c4349g.f16414p.get(i).f16425m : c4349g.f16415q;
        if (c4324m.f16235p >= list.size()) {
            return 2;
        }
        C4349g.C4351b c4351b = list.get(c4324m.f16235p);
        if (c4351b.f16420m) {
            return 0;
        }
        return C2476p0.m17401b(Uri.parse(C2474o0.m17460c(c4349g.f16442a, c4351b.f16426a)), c4324m.f9691b.f17541a) ? 1 : 2;
    }

    /* renamed from: d */
    public void m12001d(long j, long j2, List<C4324m> list, boolean z, C4317b c4317b) {
        long j3;
        Uri uri;
        C4324m c4324m = list.isEmpty() ? null : (C4324m) C2751v.m16135b(list);
        int m18265C = c4324m == null ? -1 : this.f16192h.m18265C(c4324m.f9693d);
        long j4 = j2 - j;
        long m11988q = m11988q(j);
        if (c4324m != null && !this.f16199o) {
            long m18238d = c4324m.m18238d();
            j4 = Math.max(0L, j4 - m18238d);
            if (m11988q != -9223372036854775807L) {
                m11988q = Math.max(0L, m11988q - m18238d);
            }
        }
        this.f16200p.mo11979l(j, j4, m11988q, list, m12004a(c4324m, j2));
        int mo17687m = this.f16200p.mo17687m();
        boolean z2 = m18265C != mo17687m;
        Uri uri2 = this.f16189e[mo17687m];
        if (!this.f16191g.mo11765a(uri2)) {
            c4317b.f16206c = uri2;
            this.f16202r &= uri2.equals(this.f16198n);
            this.f16198n = uri2;
            return;
        }
        C4349g mo11756j = this.f16191g.mo11756j(uri2, true);
        C2445f.m17560e(mo11756j);
        this.f16199o = mo11756j.f16444c;
        m11984u(mo11756j);
        long mo11762d = mo11756j.f16404f - this.f16191g.mo11762d();
        Pair<Long, Integer> m12000e = m12000e(c4324m, z2, mo11756j, mo11762d, j2);
        long longValue = ((Long) m12000e.first).longValue();
        int intValue = ((Integer) m12000e.second).intValue();
        if (longValue >= mo11756j.f16407i || c4324m == null || !z2) {
            j3 = mo11762d;
            uri = uri2;
            m18265C = mo17687m;
        } else {
            Uri uri3 = this.f16189e[m18265C];
            C4349g mo11756j2 = this.f16191g.mo11756j(uri3, true);
            C2445f.m17560e(mo11756j2);
            j3 = mo11756j2.f16404f - this.f16191g.mo11762d();
            Pair<Long, Integer> m12000e2 = m12000e(c4324m, false, mo11756j2, j3, j2);
            longValue = ((Long) m12000e2.first).longValue();
            intValue = ((Integer) m12000e2.second).intValue();
            uri = uri3;
            mo11756j = mo11756j2;
        }
        if (longValue < mo11756j.f16407i) {
            this.f16197m = new C2240l();
            return;
        }
        C4320e m11999f = m11999f(mo11756j, longValue, intValue);
        if (m11999f == null) {
            if (!mo11756j.f16411m) {
                c4317b.f16206c = uri;
                this.f16202r &= uri.equals(this.f16198n);
                this.f16198n = uri;
                return;
            } else if (z || mo11756j.f16414p.isEmpty()) {
                c4317b.f16205b = true;
                return;
            } else {
                m11999f = new C4320e((C4349g.C4354e) C2751v.m16135b(mo11756j.f16414p), (mo11756j.f16407i + mo11756j.f16414p.size()) - 1, -1);
            }
        }
        this.f16202r = false;
        this.f16198n = null;
        Uri m12002c = m12002c(mo11756j, m11999f.f16211a.f16427b);
        AbstractC2282e m11994k = m11994k(m12002c, m18265C);
        c4317b.f16204a = m11994k;
        if (m11994k != null) {
            return;
        }
        Uri m12002c2 = m12002c(mo11756j, m11999f.f16211a);
        AbstractC2282e m11994k2 = m11994k(m12002c2, m18265C);
        c4317b.f16204a = m11994k2;
        if (m11994k2 != null) {
            return;
        }
        c4317b.f16204a = C4324m.m11972j(this.f16185a, this.f16186b, this.f16190f[m18265C], j3, mo11756j, m11999f, uri, this.f16193i, this.f16200p.mo11978o(), this.f16200p.mo11977q(), this.f16195k, this.f16188d, c4324m, this.f16194j.m12007a(m12002c2), this.f16194j.m12007a(m12002c));
    }

    /* renamed from: g */
    public int m11998g(long j, List<? extends AbstractC2293m> list) {
        return (this.f16197m != null || this.f16200p.length() < 2) ? list.size() : this.f16200p.mo17688j(j, list);
    }

    /* renamed from: i */
    public C2262r0 m11996i() {
        return this.f16192h;
    }

    /* renamed from: j */
    public AbstractC2417h m11995j() {
        return this.f16200p;
    }

    /* renamed from: l */
    public boolean m11993l(AbstractC2282e abstractC2282e, long j) {
        AbstractC2417h abstractC2417h = this.f16200p;
        return abstractC2417h.mo17693c(abstractC2417h.mo17665t(this.f16192h.m18265C(abstractC2282e.f9693d)), j);
    }

    /* renamed from: m */
    public void m11992m() {
        IOException iOException = this.f16197m;
        if (iOException == null) {
            Uri uri = this.f16198n;
            if (uri == null || !this.f16202r) {
                return;
            }
            this.f16191g.mo11763c(uri);
            return;
        }
        throw iOException;
    }

    /* renamed from: n */
    public void m11991n(AbstractC2282e abstractC2282e) {
        if (abstractC2282e instanceof C4316a) {
            C4316a c4316a = (C4316a) abstractC2282e;
            this.f16196l = c4316a.m18199h();
            this.f16194j.m12006b(c4316a.f9691b.f17541a, (byte[]) C2445f.m17560e(c4316a.m11982j()));
        }
    }

    /* renamed from: o */
    public boolean m11990o(Uri uri, long j) {
        int mo17665t;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.f16189e;
            if (i >= uriArr.length) {
                i = -1;
                break;
            } else if (uriArr[i].equals(uri)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1 || (mo17665t = this.f16200p.mo17665t(i)) == -1) {
            return true;
        }
        this.f16202r = uri.equals(this.f16198n) | this.f16202r;
        return j == -9223372036854775807L || this.f16200p.mo17693c(mo17665t, j);
    }

    /* renamed from: p */
    public void m11989p() {
        this.f16197m = null;
    }

    /* renamed from: r */
    public void m11987r(boolean z) {
        this.f16195k = z;
    }

    /* renamed from: s */
    public void m11986s(AbstractC2417h abstractC2417h) {
        this.f16200p = abstractC2417h;
    }

    /* renamed from: t */
    public boolean m11985t(long j, AbstractC2282e abstractC2282e, List<? extends AbstractC2293m> list) {
        if (this.f16197m != null) {
            return false;
        }
        return this.f16200p.mo17692d(j, abstractC2282e, list);
    }
}
