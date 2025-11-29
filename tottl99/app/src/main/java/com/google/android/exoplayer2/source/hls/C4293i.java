package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k;
import com.google.android.exoplayer2.source.hls.p321v.C4327g;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4558r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p151m2.C2222l;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2260b;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2264e;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2273k;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2276n;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2386e;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2456o0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p063c.p118i.p182b.p184b.C2733v;
import p063c.p118i.p182b.p186d.C2746c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.i */
/* loaded from: classes.dex */
public class C4293i {

    /* renamed from: a */
    private final AbstractC4300k f16172a;

    /* renamed from: b */
    private final AbstractC4554o f16173b;

    /* renamed from: c */
    private final AbstractC4554o f16174c;

    /* renamed from: d */
    private final C4316t f16175d;

    /* renamed from: e */
    private final Uri[] f16176e;

    /* renamed from: f */
    private final C2503v0[] f16177f;

    /* renamed from: g */
    private final AbstractC4339k f16178g;

    /* renamed from: h */
    private final C2244r0 f16179h;

    /* renamed from: i */
    private final List<C2503v0> f16180i;

    /* renamed from: k */
    private boolean f16182k;

    /* renamed from: m */
    private IOException f16184m;

    /* renamed from: n */
    private Uri f16185n;

    /* renamed from: o */
    private boolean f16186o;

    /* renamed from: p */
    private AbstractC2399h f16187p;

    /* renamed from: r */
    private boolean f16189r;

    /* renamed from: j */
    private final C4291h f16181j = new C4291h(4);

    /* renamed from: l */
    private byte[] f16183l = C2458p0.f10471f;

    /* renamed from: q */
    private long f16188q = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$a */
    /* loaded from: classes.dex */
    public static final class C4294a extends AbstractC2273k {

        /* renamed from: l */
        private byte[] f16190l;

        public C4294a(AbstractC4554o abstractC4554o, C4558r c4558r, C2503v0 c2503v0, int i, Object obj, byte[] bArr) {
            super(abstractC4554o, c4558r, 3, c2503v0, i, obj, bArr);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2273k
        /* renamed from: g */
        protected void mo8528g(byte[] bArr, int i) {
            this.f16190l = Arrays.copyOf(bArr, i);
        }

        /* renamed from: j */
        public byte[] mo15208j() {
            return this.f16190l;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.i$b */
    /* loaded from: classes.dex */
    public static final class C4295b {

        /* renamed from: a */
        public AbstractC2264e f16191a;

        /* renamed from: b */
        public boolean f16192b;

        /* renamed from: c */
        public Uri f16193c;

        public C4295b() {
            mo15209a();
        }

        /* renamed from: a */
        public void mo15209a() {
            this.f16191a = null;
            this.f16192b = false;
            this.f16193c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$c */
    /* loaded from: classes.dex */
    public static final class C4296c extends AbstractC2260b {

        /* renamed from: e */
        private final List<C4327g.C4332e> f16194e;

        /* renamed from: f */
        private final long f16195f;

        /* renamed from: g */
        private final String f16196g;

        public C4296c(String str, long j, List<C4327g.C4332e> list) {
            super(0L, list.size() - 1);
            this.f16196g = str;
            this.f16195f = j;
            this.f16194e = list;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.i$d */
    /* loaded from: classes.dex */
    private static final class C4297d extends AbstractC2386e {

        /* renamed from: g */
        private int f16197g;

        public C4297d(C2244r0 c2244r0, int[] iArr) {
            super(c2244r0, iArr);
            this.f16197g = mo8750k(c2244r0.mo8457l(iArr[0]));
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
        /* renamed from: b */
        public int mo8729b() {
            return this.f16197g;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
        /* renamed from: l */
        public void mo8733l(long j, long j2, long j3, List<? extends AbstractC2275m> list, AbstractC2276n[] abstractC2276nArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (!mo8757u(this.f16197g, elapsedRealtime)) {
                return;
            }
            for (int i = this.f10235b - 1; i >= 0; i--) {
                if (!mo8757u(i, elapsedRealtime)) {
                    this.f16197g = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
        /* renamed from: o */
        public int mo8734o() {
            return 0;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
        /* renamed from: q */
        public Object mo8736q() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$e */
    /* loaded from: classes.dex */
    public static final class C4298e {

        /* renamed from: a */
        public final C4327g.C4332e f16198a;

        /* renamed from: b */
        public final long f16199b;

        /* renamed from: c */
        public final int f16200c;

        /* renamed from: d */
        public final boolean f16201d;

        public C4298e(C4327g.C4332e c4332e, long j, int i) {
            this.f16198a = c4332e;
            this.f16199b = j;
            this.f16200c = i;
            this.f16201d = (c4332e instanceof C4327g.C4329b) && ((C4327g.C4329b) c4332e).f16407m;
        }
    }

    public C4293i(AbstractC4300k abstractC4300k, AbstractC4339k abstractC4339k, Uri[] uriArr, C2503v0[] c2503v0Arr, AbstractC4299j abstractC4299j, AbstractC4517l0 abstractC4517l0, C4316t c4316t, List<C2503v0> list) {
        this.f16172a = abstractC4300k;
        this.f16178g = abstractC4339k;
        this.f16176e = uriArr;
        this.f16177f = c2503v0Arr;
        this.f16175d = c4316t;
        this.f16180i = list;
        AbstractC4554o mo15187a = abstractC4299j.mo15187a(1);
        this.f16173b = mo15187a;
        if (abstractC4517l0 != null) {
            mo15187a.mo8484d(abstractC4517l0);
        }
        this.f16174c = abstractC4299j.mo15187a(3);
        this.f16179h = new C2244r0(c2503v0Arr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((c2503v0Arr[i].f10655e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.f16187p = new C4297d(this.f16179h, C2746c.m13439h(arrayList));
    }

    /* renamed from: c */
    private static Uri m18571c(C4327g c4327g, C4327g.C4332e c4332e) {
        String str;
        if (c4332e == null || (str = c4332e.f16419g) == null) {
            return null;
        }
        return C2456o0.m11890d(c4327g.f16429a, str);
    }

    /* renamed from: e */
    private Pair<Long, Integer> m18572e(C4302m c4302m, boolean z, C4327g c4327g, long j, long j2) {
        int i = -1;
        if (c4302m != null && !z) {
            if (!c4302m.mo8526h()) {
                return new Pair<>(Long.valueOf(c4302m.f9735j), Integer.valueOf(c4302m.f16222p));
            }
            Long valueOf = Long.valueOf(c4302m.f16222p == -1 ? c4302m.mo8525g() : c4302m.f9735j);
            int i2 = c4302m.f16222p;
            if (i2 != -1) {
                i = i2 + 1;
            }
            return new Pair<>(valueOf, Integer.valueOf(i));
        }
        long j3 = c4327g.f16404s + j;
        if (c4302m != null && !this.f16186o) {
            j2 = c4302m.f9690g;
        }
        if (!c4327g.f16398m && j2 >= j3) {
            return new Pair<>(Long.valueOf(c4327g.f16394i + c4327g.f16401p.size()), -1);
        }
        long j4 = j2 - j;
        int i3 = 0;
        int m11956f = C2458p0.m11956f(c4327g.f16401p, Long.valueOf(j4), true, !this.f16178g.isLive() || c4302m == null);
        long j5 = m11956f + c4327g.f16394i;
        if (m11956f >= 0) {
            C4327g.C4331d c4331d = c4327g.f16401p.get(m11956f);
            List<C4327g.C4329b> list = j4 < c4331d.f16417e + c4331d.f16415c ? c4331d.f16412m : c4327g.f16402q;
            while (true) {
                if (i3 >= list.size()) {
                    break;
                }
                C4327g.C4329b c4329b = list.get(i3);
                if (j4 >= c4329b.f16417e + c4329b.f16415c) {
                    i3++;
                } else if (c4329b.f16406l) {
                    j5 += list == c4327g.f16402q ? 1L : 0L;
                    i = i3;
                }
            }
        }
        return new Pair<>(Long.valueOf(j5), Integer.valueOf(i));
    }

    /* renamed from: f */
    private static C4298e m18573f(C4327g c4327g, long j, int i) {
        int i2 = (int) (j - c4327g.f16394i);
        if (i2 == c4327g.f16401p.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i >= c4327g.f16402q.size()) {
                return null;
            }
            return new C4298e(c4327g.f16402q.get(i), j, i);
        }
        C4327g.C4331d c4331d = c4327g.f16401p.get(i2);
        if (i == -1) {
            return new C4298e(c4331d, j, -1);
        }
        if (i < c4331d.f16412m.size()) {
            return new C4298e(c4331d.f16412m.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < c4327g.f16401p.size()) {
            return new C4298e(c4327g.f16401p.get(i3), j + 1, -1);
        }
        if (c4327g.f16402q.isEmpty()) {
            return null;
        }
        return new C4298e(c4327g.f16402q.get(0), j + 1, 0);
    }

    /* renamed from: h */
    static List<C4327g.C4332e> m18574h(C4327g c4327g, long j, int i) {
        int i2 = (int) (j - c4327g.f16394i);
        if (i2 < 0 || c4327g.f16401p.size() < i2) {
            return AbstractC2716q.m13328p();
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        if (i2 < c4327g.f16401p.size()) {
            if (i != -1) {
                C4327g.C4331d c4331d = c4327g.f16401p.get(i2);
                if (i == 0) {
                    arrayList.add(c4331d);
                } else if (i < c4331d.f16412m.size()) {
                    List<C4327g.C4329b> list = c4331d.f16412m;
                    arrayList.addAll(list.subList(i, list.size()));
                }
                i2++;
            }
            List<C4327g.C4331d> list2 = c4327g.f16401p;
            arrayList.addAll(list2.subList(i2, list2.size()));
            i = 0;
        }
        if (c4327g.f16397l != -9223372036854775807L) {
            if (i != -1) {
                i3 = i;
            }
            if (i3 < c4327g.f16402q.size()) {
                List<C4327g.C4329b> list3 = c4327g.f16402q;
                arrayList.addAll(list3.subList(i3, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: k */
    private AbstractC2264e m18575k(Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] mo15192c = this.f16181j.mo15192c(uri);
        if (mo15192c != null) {
            this.f16181j.mo15191b(uri, mo15192c);
            return null;
        }
        return new C4294a(this.f16174c, new C4558r.C4560b().mo15874i(uri).mo15867b(1).mo15866a(), this.f16177f[i], this.f16187p.mo8734o(), this.f16187p.mo8736q(), this.f16183l);
    }

    /* renamed from: q */
    private long m18576q(long j) {
        long j2 = this.f16188q;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    /* renamed from: u */
    private void m18577u(C4327g c4327g) {
        this.f16188q = c4327g.f16398m ? -9223372036854775807L : c4327g.mo15301e() - this.f16178g.mo15278d();
    }

    /* renamed from: a */
    public AbstractC2276n[] mo15194a(C4302m c4302m, long j) {
        int i;
        int mo8453C = c4302m == null ? -1 : this.f16179h.mo8453C(c4302m.f9687d);
        int length = this.f16187p.length();
        AbstractC2276n[] abstractC2276nArr = new AbstractC2276n[length];
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            int mo8749i = this.f16187p.mo8749i(i2);
            Uri uri = this.f16176e[mo8749i];
            if (!this.f16178g.mo15275a(uri)) {
                abstractC2276nArr[i2] = AbstractC2276n.f9736a;
                i = i2;
            } else {
                C4327g mo15285j = this.f16178g.mo15285j(uri, z);
                C2427f.m11766e(mo15285j);
                long mo15278d = mo15285j.f16391f - this.f16178g.mo15278d();
                i = i2;
                Pair<Long, Integer> m18572e = m18572e(c4302m, mo8749i != mo8453C, mo15285j, mo15278d, j);
                abstractC2276nArr[i] = new C4296c(mo15285j.f16429a, mo15278d, m18574h(mo15285j, ((Long) m18572e.first).longValue(), ((Integer) m18572e.second).intValue()));
            }
            i2 = i + 1;
            z = false;
        }
        return abstractC2276nArr;
    }

    /* renamed from: b */
    public int mo15195b(C4302m c4302m) {
        if (c4302m.f16222p == -1) {
            return 1;
        }
        C4327g c4327g = (C4327g) C2427f.m11766e(this.f16178g.mo15285j(this.f16176e[this.f16179h.mo8453C(c4302m.f9687d)], false));
        int i = (int) (c4302m.f9735j - c4327g.f16394i);
        if (i < 0) {
            return 1;
        }
        List<C4327g.C4329b> list = i < c4327g.f16401p.size() ? c4327g.f16401p.get(i).f16412m : c4327g.f16402q;
        if (c4302m.f16222p >= list.size()) {
            return 2;
        }
        C4327g.C4329b c4329b = list.get(c4302m.f16222p);
        if (c4329b.f16407m) {
            return 0;
        }
        return C2458p0.m11948b(Uri.parse(C2456o0.m11889c(c4327g.f16429a, c4329b.f16413a)), c4302m.f9685b.f17528a) ? 1 : 2;
    }

    /* renamed from: d */
    public void mo15196d(long j, long j2, List<C4302m> list, boolean z, C4295b c4295b) {
        long j3;
        Uri uri;
        C4302m c4302m = list.isEmpty() ? null : (C4302m) C2733v.m13405b(list);
        int mo8453C = c4302m == null ? -1 : this.f16179h.mo8453C(c4302m.f9687d);
        long j4 = j2 - j;
        long m18576q = m18576q(j);
        if (c4302m != null && !this.f16186o) {
            long mo8500d = c4302m.mo8500d();
            j4 = Math.max(0L, j4 - mo8500d);
            if (m18576q != -9223372036854775807L) {
                m18576q = Math.max(0L, m18576q - mo8500d);
            }
        }
        this.f16187p.mo8733l(j, j4, m18576q, list, mo15194a(c4302m, j2));
        int mo8752m = this.f16187p.mo8752m();
        boolean z2 = mo8453C != mo8752m;
        Uri uri2 = this.f16176e[mo8752m];
        if (!this.f16178g.mo15275a(uri2)) {
            c4295b.f16193c = uri2;
            this.f16189r &= uri2.equals(this.f16185n);
            this.f16185n = uri2;
            return;
        }
        C4327g mo15285j = this.f16178g.mo15285j(uri2, true);
        C2427f.m11766e(mo15285j);
        this.f16186o = mo15285j.f16431c;
        m18577u(mo15285j);
        long mo15278d = mo15285j.f16391f - this.f16178g.mo15278d();
        Pair<Long, Integer> m18572e = m18572e(c4302m, z2, mo15285j, mo15278d, j2);
        long longValue = ((Long) m18572e.first).longValue();
        int intValue = ((Integer) m18572e.second).intValue();
        if (longValue >= mo15285j.f16394i || c4302m == null || !z2) {
            j3 = mo15278d;
            uri = uri2;
            mo8453C = mo8752m;
        } else {
            Uri uri3 = this.f16176e[mo8453C];
            C4327g mo15285j2 = this.f16178g.mo15285j(uri3, true);
            C2427f.m11766e(mo15285j2);
            j3 = mo15285j2.f16391f - this.f16178g.mo15278d();
            Pair<Long, Integer> m18572e2 = m18572e(c4302m, false, mo15285j2, j3, j2);
            longValue = ((Long) m18572e2.first).longValue();
            intValue = ((Integer) m18572e2.second).intValue();
            uri = uri3;
            mo15285j = mo15285j2;
        }
        if (longValue < mo15285j.f16394i) {
            this.f16184m = new C2222l();
            return;
        }
        C4298e m18573f = m18573f(mo15285j, longValue, intValue);
        if (m18573f == null) {
            if (!mo15285j.f16398m) {
                c4295b.f16193c = uri;
                this.f16189r &= uri.equals(this.f16185n);
                this.f16185n = uri;
                return;
            } else if (z || mo15285j.f16401p.isEmpty()) {
                c4295b.f16192b = true;
                return;
            } else {
                m18573f = new C4298e((C4327g.C4332e) C2733v.m13405b(mo15285j.f16401p), (mo15285j.f16394i + mo15285j.f16401p.size()) - 1, -1);
            }
        }
        this.f16189r = false;
        this.f16185n = null;
        Uri m18571c = m18571c(mo15285j, m18573f.f16198a.f16414b);
        AbstractC2264e m18575k = m18575k(m18571c, mo8453C);
        c4295b.f16191a = m18575k;
        if (m18575k != null) {
            return;
        }
        Uri m18571c2 = m18571c(mo15285j, m18573f.f16198a);
        AbstractC2264e m18575k2 = m18575k(m18571c2, mo8453C);
        c4295b.f16191a = m18575k2;
        if (m18575k2 != null) {
            return;
        }
        c4295b.f16191a = C4302m.m18602j(this.f16172a, this.f16173b, this.f16177f[mo8453C], j3, mo15285j, m18573f, uri, this.f16180i, this.f16187p.mo8734o(), this.f16187p.mo8736q(), this.f16182k, this.f16175d, c4302m, this.f16181j.mo15190a(m18571c2), this.f16181j.mo15190a(m18571c));
    }

    /* renamed from: g */
    public int mo15197g(long j, List<? extends AbstractC2275m> list) {
        return (this.f16184m != null || this.f16187p.length() < 2) ? list.size() : this.f16187p.mo8732j(j, list);
    }

    /* renamed from: i */
    public C2244r0 mo15198i() {
        return this.f16179h;
    }

    /* renamed from: j */
    public AbstractC2399h mo15199j() {
        return this.f16187p;
    }

    /* renamed from: l */
    public boolean mo15200l(AbstractC2264e abstractC2264e, long j) {
        AbstractC2399h abstractC2399h = this.f16187p;
        return abstractC2399h.mo8743c(abstractC2399h.mo8756t(this.f16179h.mo8453C(abstractC2264e.f9687d)), j);
    }

    /* renamed from: m */
    public void mo15201m() {
        IOException iOException = this.f16184m;
        if (iOException == null) {
            Uri uri = this.f16185n;
            if (uri == null || !this.f16189r) {
                return;
            }
            this.f16178g.mo15277c(uri);
            return;
        }
        throw iOException;
    }

    /* renamed from: n */
    public void mo15202n(AbstractC2264e abstractC2264e) {
        if (abstractC2264e instanceof C4294a) {
            C4294a c4294a = (C4294a) abstractC2264e;
            this.f16183l = c4294a.mo8529h();
            this.f16181j.mo15191b(c4294a.f9685b.f17528a, (byte[]) C2427f.m11766e(c4294a.mo15208j()));
        }
    }

    /* renamed from: o */
    public boolean mo15203o(Uri uri, long j) {
        int mo8756t;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.f16176e;
            if (i >= uriArr.length) {
                i = -1;
                break;
            } else if (uriArr[i].equals(uri)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1 || (mo8756t = this.f16187p.mo8756t(i)) == -1) {
            return true;
        }
        this.f16189r = uri.equals(this.f16185n) | this.f16189r;
        return j == -9223372036854775807L || this.f16187p.mo8743c(mo8756t, j);
    }

    /* renamed from: p */
    public void mo15204p() {
        this.f16184m = null;
    }

    /* renamed from: r */
    public void mo15205r(boolean z) {
        this.f16182k = z;
    }

    /* renamed from: s */
    public void mo15206s(AbstractC2399h abstractC2399h) {
        this.f16187p = abstractC2399h;
    }

    /* renamed from: t */
    public boolean mo15207t(long j, AbstractC2264e abstractC2264e, List<? extends AbstractC2275m> list) {
        if (this.f16184m != null) {
            return false;
        }
        return this.f16187p.mo8744d(j, abstractC2264e, list);
    }
}
