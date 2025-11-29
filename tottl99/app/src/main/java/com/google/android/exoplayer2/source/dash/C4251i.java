package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.AbstractC4243c;
import com.google.android.exoplayer2.source.dash.C4256k;
import com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i;
import com.google.android.exoplayer2.source.dash.p320l.C4260a;
import com.google.android.exoplayer2.source.dash.p320l.C4261b;
import com.google.android.exoplayer2.source.dash.p320l.C4268h;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.AbstractC4501g0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.C1859e;
import p063c.p118i.p119a.p120a.p129i2.p134i0.C1892e;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1929i;
import p063c.p118i.p119a.p120a.p129i2.p138m0.C1964a;
import p063c.p118i.p119a.p120a.p151m2.C2222l;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2260b;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2264e;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2276n;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2262d;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2267g;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2272j;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2274l;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2278o;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2470x;

/* renamed from: com.google.android.exoplayer2.source.dash.i */
/* loaded from: classes.dex */
public class C4251i implements AbstractC4243c {

    /* renamed from: a */
    private final AbstractC4501g0 f15987a;

    /* renamed from: b */
    private final int[] f15988b;

    /* renamed from: c */
    private final int f15989c;

    /* renamed from: d */
    private final AbstractC4554o f15990d;

    /* renamed from: e */
    private final long f15991e;

    /* renamed from: f */
    private final int f15992f;

    /* renamed from: g */
    private final C4256k.C4259c f15993g;

    /* renamed from: h */
    protected final C4253b[] f15994h;

    /* renamed from: i */
    private AbstractC2399h f15995i;

    /* renamed from: j */
    private C4261b f15996j;

    /* renamed from: k */
    private int f15997k;

    /* renamed from: l */
    private IOException f15998l;

    /* renamed from: m */
    private boolean f15999m;

    /* renamed from: com.google.android.exoplayer2.source.dash.i$a */
    /* loaded from: classes.dex */
    public static final class C4252a implements AbstractC4243c.AbstractC4244a {

        /* renamed from: a */
        private final AbstractC4554o.AbstractC4555a f16000a;

        /* renamed from: b */
        private final int f16001b;

        public C4252a(AbstractC4554o.AbstractC4555a abstractC4555a) {
            this(abstractC4555a, 1);
        }

        public C4252a(AbstractC4554o.AbstractC4555a abstractC4555a, int i) {
            this.f16000a = abstractC4555a;
            this.f16001b = i;
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4243c.AbstractC4244a
        /* renamed from: a */
        public AbstractC4243c mo15051a(AbstractC4501g0 abstractC4501g0, C4261b c4261b, int i, int[] iArr, AbstractC2399h abstractC2399h, int i2, long j, boolean z, List<C2503v0> list, C4256k.C4259c c4259c, AbstractC4517l0 abstractC4517l0) {
            AbstractC4554o mo33091createDataSource = this.f16000a.mo33091createDataSource();
            if (abstractC4517l0 != null) {
                mo33091createDataSource.mo8484d(abstractC4517l0);
            }
            return new C4251i(abstractC4501g0, c4261b, i, iArr, abstractC2399h, i2, mo33091createDataSource, j, this.f16001b, z, list, c4259c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$b */
    /* loaded from: classes.dex */
    public static final class C4253b {

        /* renamed from: a */
        final AbstractC2265f f16002a;

        /* renamed from: b */
        public final AbstractC4269i f16003b;

        /* renamed from: c */
        public final AbstractC4248f f16004c;

        /* renamed from: d */
        private final long f16005d;

        /* renamed from: e */
        private final long f16006e;

        C4253b(long j, int i, AbstractC4269i abstractC4269i, boolean z, List<C2503v0> list, AbstractC1849b0 abstractC1849b0) {
            this(j, abstractC4269i, m18351d(i, abstractC4269i, z, list, abstractC1849b0), 0L, abstractC4269i.mo15155l());
        }

        private C4253b(long j, AbstractC4269i abstractC4269i, AbstractC2265f abstractC2265f, long j2, AbstractC4248f abstractC4248f) {
            this.f16005d = j;
            this.f16003b = abstractC4269i;
            this.f16006e = j2;
            this.f16002a = abstractC2265f;
            this.f16004c = abstractC4248f;
        }

        /* renamed from: d */
        private static AbstractC2265f m18351d(int i, AbstractC4269i abstractC4269i, boolean z, List<C2503v0> list, AbstractC1849b0 abstractC1849b0) {
            AbstractC1899j c1929i;
            String str = abstractC4269i.f16088b.f10661k;
            if (C2470x.m12080r(str)) {
                if (!"application/x-rawcc".equals(str)) {
                    return null;
                }
                c1929i = new C1964a(abstractC4269i.f16088b);
            } else if (C2470x.m12079q(str)) {
                c1929i = new C1892e(1);
            } else {
                c1929i = new C1929i(z ? 4 : 0, null, null, list, abstractC1849b0);
            }
            return new C2262d(c1929i, i, abstractC4269i.f16088b);
        }

        /* renamed from: b */
        C4253b mo15067b(long j, AbstractC4269i abstractC4269i) {
            int mo15063i;
            long mo15060f;
            AbstractC4248f mo15155l = this.f16003b.mo15155l();
            AbstractC4248f mo15155l2 = abstractC4269i.mo15155l();
            if (mo15155l == null) {
                return new C4253b(j, abstractC4269i, this.f16002a, this.f16006e, mo15155l);
            }
            if (mo15155l.mo15061g() && (mo15063i = mo15155l.mo15063i(j)) != 0) {
                long mo15062h = mo15155l.mo15062h();
                long mo15055a = mo15155l.mo15055a(mo15062h);
                long j2 = (mo15063i + mo15062h) - 1;
                long mo15062h2 = mo15155l2.mo15062h();
                long mo15055a2 = mo15155l2.mo15055a(mo15062h2);
                long j3 = this.f16006e;
                int i = ((mo15155l.mo15055a(j2) + mo15155l.mo15056b(j2, j)) > mo15055a2 ? 1 : ((mo15155l.mo15055a(j2) + mo15155l.mo15056b(j2, j)) == mo15055a2 ? 0 : -1));
                if (i == 0) {
                    mo15060f = j3 + ((j2 + 1) - mo15062h2);
                } else if (i < 0) {
                    throw new C2222l();
                } else {
                    mo15060f = mo15055a2 < mo15055a ? j3 - (mo15155l2.mo15060f(mo15055a, j) - mo15062h) : (mo15155l.mo15060f(mo15055a2, j) - mo15062h2) + j3;
                }
                return new C4253b(j, abstractC4269i, this.f16002a, mo15060f, mo15155l2);
            }
            return new C4253b(j, abstractC4269i, this.f16002a, this.f16006e, mo15155l2);
        }

        /* renamed from: c */
        C4253b mo15068c(AbstractC4248f abstractC4248f) {
            return new C4253b(this.f16005d, this.f16003b, this.f16002a, this.f16006e, abstractC4248f);
        }

        /* renamed from: e */
        public long mo15069e(long j) {
            return this.f16004c.mo15057c(this.f16005d, j) + this.f16006e;
        }

        /* renamed from: f */
        public long mo15070f() {
            return this.f16004c.mo15062h() + this.f16006e;
        }

        /* renamed from: g */
        public long mo15071g(long j) {
            return (mo15069e(j) + this.f16004c.mo15064j(this.f16005d, j)) - 1;
        }

        /* renamed from: h */
        public int mo15072h() {
            return this.f16004c.mo15063i(this.f16005d);
        }

        /* renamed from: i */
        public long mo15073i(long j) {
            return mo15075k(j) + this.f16004c.mo15056b(j - this.f16006e, this.f16005d);
        }

        /* renamed from: j */
        public long mo15074j(long j) {
            return this.f16004c.mo15060f(j, this.f16005d) + this.f16006e;
        }

        /* renamed from: k */
        public long mo15075k(long j) {
            return this.f16004c.mo15055a(j - this.f16006e);
        }

        /* renamed from: l */
        public C4268h mo15076l(long j) {
            return this.f16004c.mo15059e(j - this.f16006e);
        }

        /* renamed from: m */
        public boolean mo15077m(long j, long j2) {
            return j2 == -9223372036854775807L || mo15073i(j) <= j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.i$c */
    /* loaded from: classes.dex */
    protected static final class C4254c extends AbstractC2260b {

        /* renamed from: e */
        private final C4253b f16007e;

        /* renamed from: f */
        private final long f16008f;

        public C4254c(C4253b c4253b, long j, long j2, long j3) {
            super(j, j2);
            this.f16007e = c4253b;
            this.f16008f = j3;
        }
    }

    public C4251i(AbstractC4501g0 abstractC4501g0, C4261b c4261b, int i, int[] iArr, AbstractC2399h abstractC2399h, int i2, AbstractC4554o abstractC4554o, long j, int i3, boolean z, List<C2503v0> list, C4256k.C4259c c4259c) {
        this.f15987a = abstractC4501g0;
        this.f15996j = c4261b;
        this.f15988b = iArr;
        this.f15995i = abstractC2399h;
        this.f15989c = i2;
        this.f15990d = abstractC4554o;
        this.f15997k = i;
        this.f15991e = j;
        this.f15992f = i3;
        this.f15993g = c4259c;
        long mo15096g = c4261b.mo15096g(i);
        ArrayList<AbstractC4269i> m18336m = m18336m();
        this.f15994h = new C4253b[abstractC2399h.length()];
        for (int i4 = 0; i4 < this.f15994h.length; i4++) {
            this.f15994h[i4] = new C4253b(mo15096g, i2, m18336m.get(abstractC2399h.mo8749i(i4)), z, list, c4259c);
        }
    }

    /* renamed from: k */
    private long m18334k(long j, long j2) {
        if (!this.f15996j.f16043d) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(m18335l(j), this.f15994h[0].mo15073i(this.f15994h[0].mo15071g(j))) - j2);
    }

    /* renamed from: l */
    private long m18335l(long j) {
        C4261b c4261b = this.f15996j;
        long j2 = c4261b.f16040a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - C1838i0.m8817c(j2 + c4261b.mo15093d(this.f15997k).f16074b);
    }

    /* renamed from: m */
    private ArrayList<AbstractC4269i> m18336m() {
        List<C4260a> list = this.f15996j.mo15093d(this.f15997k).f16075c;
        ArrayList<AbstractC4269i> arrayList = new ArrayList<>();
        for (int i : this.f15988b) {
            arrayList.addAll(list.get(i).f16036c);
        }
        return arrayList;
    }

    /* renamed from: n */
    private long m18337n(C4253b c4253b, AbstractC2275m abstractC2275m, long j, long j2, long j3) {
        return abstractC2275m != null ? abstractC2275m.mo8525g() : C2458p0.m11980r(c4253b.mo15074j(j), j2, j3);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: a */
    public void mo8517a() {
        IOException iOException = this.f15998l;
        if (iOException == null) {
            this.f15987a.mo15042a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4243c
    /* renamed from: b */
    public void mo15049b(AbstractC2399h abstractC2399h) {
        this.f15995i = abstractC2399h;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: c */
    public boolean mo8518c(long j, AbstractC2264e abstractC2264e, List<? extends AbstractC2275m> list) {
        if (this.f15998l != null) {
            return false;
        }
        return this.f15995i.mo8744d(j, abstractC2264e, list);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: e */
    public long mo8519e(long j, C2506v1 c2506v1) {
        C4253b[] c4253bArr;
        for (C4253b c4253b : this.f15994h) {
            if (c4253b.f16004c != null) {
                long mo15074j = c4253b.mo15074j(j);
                long mo15075k = c4253b.mo15075k(mo15074j);
                int mo15072h = c4253b.mo15072h();
                return c2506v1.mo9082a(j, mo15075k, (mo15075k >= j || (mo15072h != -1 && mo15074j >= (c4253b.mo15070f() + ((long) mo15072h)) - 1)) ? mo15075k : c4253b.mo15075k(mo15074j + 1));
            }
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: f */
    public boolean mo8520f(AbstractC2264e abstractC2264e, boolean z, Exception exc, long j) {
        C4253b c4253b;
        int mo15072h;
        if (!z) {
            return false;
        }
        C4256k.C4259c c4259c = this.f15993g;
        if (c4259c != null && c4259c.mo15090j(abstractC2264e)) {
            return true;
        }
        if (!this.f15996j.f16043d && (abstractC2264e instanceof AbstractC2275m) && (exc instanceof AbstractC4476c0.C4482f) && ((AbstractC4476c0.C4482f) exc).f17334c == 404 && (mo15072h = (c4253b = this.f15994h[this.f15995i.mo8750k(abstractC2264e.f9687d)]).mo15072h()) != -1 && mo15072h != 0) {
            if (((AbstractC2275m) abstractC2264e).mo8525g() > (c4253b.mo15070f() + mo15072h) - 1) {
                this.f15999m = true;
                return true;
            }
        }
        if (j == -9223372036854775807L) {
            return false;
        }
        AbstractC2399h abstractC2399h = this.f15995i;
        return abstractC2399h.mo8743c(abstractC2399h.mo8750k(abstractC2264e.f9687d), j);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4243c
    /* renamed from: g */
    public void mo15050g(C4261b c4261b, int i) {
        try {
            this.f15996j = c4261b;
            this.f15997k = i;
            long mo15096g = c4261b.mo15096g(i);
            ArrayList<AbstractC4269i> m18336m = m18336m();
            for (int i2 = 0; i2 < this.f15994h.length; i2++) {
                C4253b[] c4253bArr = this.f15994h;
                c4253bArr[i2] = c4253bArr[i2].mo15067b(mo15096g, m18336m.get(this.f15995i.mo8749i(i2)));
            }
        } catch (C2222l e) {
            this.f15998l = e;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: h */
    public int mo8521h(long j, List<? extends AbstractC2275m> list) {
        return (this.f15998l != null || this.f15995i.length() < 2) ? list.size() : this.f15995i.mo8732j(j, list);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: i */
    public void mo8522i(AbstractC2264e abstractC2264e) {
        C1859e mo8496d;
        if (abstractC2264e instanceof C2274l) {
            int mo8750k = this.f15995i.mo8750k(((C2274l) abstractC2264e).f9687d);
            C4253b c4253b = this.f15994h[mo8750k];
            if (c4253b.f16004c == null && (mo8496d = c4253b.f16002a.mo8496d()) != null) {
                this.f15994h[mo8750k] = c4253b.mo15068c(new C4250h(mo8496d, c4253b.f16003b.f16090d));
            }
        }
        C4256k.C4259c c4259c = this.f15993g;
        if (c4259c != null) {
            c4259c.mo15089i(abstractC2264e);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: j */
    public void mo8523j(long j, long j2, List<? extends AbstractC2275m> list, C2267g c2267g) {
        int i;
        int i2;
        AbstractC2276n[] abstractC2276nArr;
        long j3;
        C4251i c4251i = this;
        if (c4251i.f15998l != null) {
            return;
        }
        long j4 = j2 - j;
        long m8817c = C1838i0.m8817c(c4251i.f15996j.f16040a) + C1838i0.m8817c(c4251i.f15996j.mo15093d(c4251i.f15997k).f16074b) + j2;
        C4256k.C4259c c4259c = c4251i.f15993g;
        if (c4259c != null && c4259c.mo15088h(m8817c)) {
            return;
        }
        long m8817c2 = C1838i0.m8817c(C2458p0.m11940X(c4251i.f15991e));
        long m18335l = c4251i.m18335l(m8817c2);
        AbstractC2275m abstractC2275m = list.isEmpty() ? null : list.get(list.size() - 1);
        int length = c4251i.f15995i.length();
        AbstractC2276n[] abstractC2276nArr2 = new AbstractC2276n[length];
        int i3 = 0;
        while (i3 < length) {
            C4253b c4253b = c4251i.f15994h[i3];
            if (c4253b.f16004c == null) {
                abstractC2276nArr2[i3] = AbstractC2276n.f9736a;
                i = i3;
                i2 = length;
                abstractC2276nArr = abstractC2276nArr2;
                j3 = m8817c2;
            } else {
                long mo15069e = c4253b.mo15069e(m8817c2);
                long mo15071g = c4253b.mo15071g(m8817c2);
                i = i3;
                i2 = length;
                abstractC2276nArr = abstractC2276nArr2;
                j3 = m8817c2;
                long m18337n = m18337n(c4253b, abstractC2275m, j2, mo15069e, mo15071g);
                if (m18337n < mo15069e) {
                    abstractC2276nArr[i] = AbstractC2276n.f9736a;
                } else {
                    abstractC2276nArr[i] = new C4254c(c4253b, m18337n, mo15071g, m18335l);
                }
            }
            i3 = i + 1;
            m8817c2 = j3;
            abstractC2276nArr2 = abstractC2276nArr;
            length = i2;
            c4251i = this;
        }
        long j5 = m8817c2;
        c4251i.f15995i.mo8733l(j, j4, c4251i.m18334k(m8817c2, j), list, abstractC2276nArr2);
        C4253b c4253b2 = c4251i.f15994h[c4251i.f15995i.mo8729b()];
        AbstractC2265f abstractC2265f = c4253b2.f16002a;
        if (abstractC2265f != null) {
            AbstractC4269i abstractC4269i = c4253b2.f16003b;
            C4268h mo15157n = abstractC2265f.mo8494b() == null ? abstractC4269i.mo15157n() : null;
            C4268h mo15156m = c4253b2.f16004c == null ? abstractC4269i.mo15156m() : null;
            if (mo15157n != null || mo15156m != null) {
                c2267g.f9693a = mo15065o(c4253b2, c4251i.f15990d, c4251i.f15995i.mo8753n(), c4251i.f15995i.mo8734o(), c4251i.f15995i.mo8736q(), mo15157n, mo15156m);
                return;
            }
        }
        long j6 = c4253b2.f16005d;
        long j7 = -9223372036854775807L;
        int i4 = (j6 > (-9223372036854775807L) ? 1 : (j6 == (-9223372036854775807L) ? 0 : -1));
        boolean z = i4 != 0;
        if (c4253b2.mo15072h() == 0) {
            c2267g.f9694b = z;
            return;
        }
        long mo15069e2 = c4253b2.mo15069e(j5);
        long mo15071g2 = c4253b2.mo15071g(j5);
        boolean z2 = z;
        long m18337n2 = m18337n(c4253b2, abstractC2275m, j2, mo15069e2, mo15071g2);
        if (m18337n2 < mo15069e2) {
            c4251i.f15998l = new C2222l();
            return;
        }
        int i5 = (m18337n2 > mo15071g2 ? 1 : (m18337n2 == mo15071g2 ? 0 : -1));
        if (i5 > 0 || (c4251i.f15999m && i5 >= 0)) {
            c2267g.f9694b = z2;
        } else if (z2 && c4253b2.mo15075k(m18337n2) >= j6) {
            c2267g.f9694b = true;
        } else {
            int min = (int) Math.min(c4251i.f15992f, (mo15071g2 - m18337n2) + 1);
            if (i4 != 0) {
                while (min > 1 && c4253b2.mo15075k((min + m18337n2) - 1) >= j6) {
                    min--;
                }
            }
            int i6 = min;
            if (list.isEmpty()) {
                j7 = j2;
            }
            c2267g.f9693a = mo15066p(c4253b2, c4251i.f15990d, c4251i.f15989c, c4251i.f15995i.mo8753n(), c4251i.f15995i.mo8734o(), c4251i.f15995i.mo8736q(), m18337n2, i6, j7, m18335l);
        }
    }

    /* renamed from: o */
    protected AbstractC2264e mo15065o(C4253b c4253b, AbstractC4554o abstractC4554o, C2503v0 c2503v0, int i, Object obj, C4268h c4268h, C4268h c4268h2) {
        AbstractC4269i abstractC4269i = c4253b.f16003b;
        if (c4268h == null || (c4268h2 = c4268h.mo15148a(c4268h2, abstractC4269i.f16089c)) != null) {
            c4268h = c4268h2;
        }
        return new C2274l(abstractC4554o, C4249g.m18323a(abstractC4269i, c4268h, 0), c2503v0, i, obj, c4253b.f16002a);
    }

    /* renamed from: p */
    protected AbstractC2264e mo15066p(C4253b c4253b, AbstractC4554o abstractC4554o, int i, C2503v0 c2503v0, int i2, Object obj, long j, int i3, long j2, long j3) {
        AbstractC4269i abstractC4269i = c4253b.f16003b;
        long mo15075k = c4253b.mo15075k(j);
        C4268h mo15076l = c4253b.mo15076l(j);
        String str = abstractC4269i.f16089c;
        if (c4253b.f16002a == null) {
            return new C2278o(abstractC4554o, C4249g.m18323a(abstractC4269i, mo15076l, c4253b.mo15077m(j, j3) ? 0 : 8), c2503v0, i2, obj, mo15075k, c4253b.mo15073i(j), j, i, c2503v0);
        }
        int i4 = 1;
        int i5 = 1;
        while (i4 < i3) {
            C4268h mo15148a = mo15076l.mo15148a(c4253b.mo15076l(i4 + j), str);
            if (mo15148a == null) {
                break;
            }
            i5++;
            i4++;
            mo15076l = mo15148a;
        }
        long j4 = (i5 + j) - 1;
        long mo15073i = c4253b.mo15073i(j4);
        long j5 = c4253b.f16005d;
        return new C2272j(abstractC4554o, C4249g.m18323a(abstractC4269i, mo15076l, c4253b.mo15077m(j4, j3) ? 0 : 8), c2503v0, i2, obj, mo15075k, mo15073i, j2, (j5 == -9223372036854775807L || j5 > mo15073i) ? -9223372036854775807L : j5, j, i5, -abstractC4269i.f16090d, c4253b.f16002a);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    public void release() {
        for (C4253b c4253b : this.f15994h) {
            AbstractC2265f abstractC2265f = c4253b.f16002a;
            if (abstractC2265f != null) {
                abstractC2265f.release();
            }
        }
    }
}
