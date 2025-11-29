package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k;
import com.google.android.exoplayer2.source.hls.p325v.C4422g;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4653r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p153m2.C2264l;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2302b;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2306e;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2315k;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2318n;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2428e;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2498o0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import p063c.p120j.p184b.p186b.C2775v;
import p063c.p120j.p184b.p188d.C2788c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.i */
/* loaded from: classes.dex */
public class C4388i {

    /* renamed from: a */
    private final AbstractC4395k f16358a;

    /* renamed from: b */
    private final AbstractC4649o f16359b;

    /* renamed from: c */
    private final AbstractC4649o f16360c;

    /* renamed from: d */
    private final C4411t f16361d;

    /* renamed from: e */
    private final Uri[] f16362e;

    /* renamed from: f */
    private final C2545v0[] f16363f;

    /* renamed from: g */
    private final AbstractC4434k f16364g;

    /* renamed from: h */
    private final C2286r0 f16365h;

    /* renamed from: i */
    private final List<C2545v0> f16366i;

    /* renamed from: k */
    private boolean f16368k;

    /* renamed from: m */
    private IOException f16370m;

    /* renamed from: n */
    private Uri f16371n;

    /* renamed from: o */
    private boolean f16372o;

    /* renamed from: p */
    private AbstractC2441h f16373p;

    /* renamed from: r */
    private boolean f16375r;

    /* renamed from: j */
    private final C4386h f16367j = new C4386h(4);

    /* renamed from: l */
    private byte[] f16369l = C2500p0.f10505f;

    /* renamed from: q */
    private long f16374q = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$a */
    /* loaded from: classes.dex */
    public static final class C4389a extends AbstractC2315k {

        /* renamed from: l */
        private byte[] f16376l;

        public C4389a(AbstractC4649o abstractC4649o, C4653r c4653r, C2545v0 c2545v0, int i, Object obj, byte[] bArr) {
            super(abstractC4649o, c4653r, 3, c2545v0, i, obj, bArr);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2315k
        /* renamed from: g */
        protected void mo12893g(byte[] bArr, int i) {
            this.f16376l = Arrays.copyOf(bArr, i);
        }

        /* renamed from: j */
        public byte[] m12892j() {
            return this.f16376l;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.i$b */
    /* loaded from: classes.dex */
    public static final class C4390b {

        /* renamed from: a */
        public AbstractC2306e f16377a;

        /* renamed from: b */
        public boolean f16378b;

        /* renamed from: c */
        public Uri f16379c;

        public C4390b() {
            m12891a();
        }

        /* renamed from: a */
        public void m12891a() {
            this.f16377a = null;
            this.f16378b = false;
            this.f16379c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$c */
    /* loaded from: classes.dex */
    public static final class C4391c extends AbstractC2302b {

        /* renamed from: e */
        private final List<C4422g.C4427e> f16380e;

        /* renamed from: f */
        private final long f16381f;

        /* renamed from: g */
        private final String f16382g;

        public C4391c(String str, long j, List<C4422g.C4427e> list) {
            super(0L, list.size() - 1);
            this.f16382g = str;
            this.f16381f = j;
            this.f16380e = list;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.i$d */
    /* loaded from: classes.dex */
    private static final class C4392d extends AbstractC2428e {

        /* renamed from: g */
        private int f16383g;

        public C4392d(C2286r0 c2286r0, int[] iArr) {
            super(c2286r0, iArr);
            this.f16383g = mo18673k(c2286r0.m19271n(iArr[0]));
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
        /* renamed from: b */
        public int mo12890b() {
            return this.f16383g;
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
        /* renamed from: l */
        public void mo12889l(long j, long j2, long j3, List<? extends AbstractC2317m> list, AbstractC2318n[] abstractC2318nArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (!m18763u(this.f16383g, elapsedRealtime)) {
                return;
            }
            for (int i = this.f10269b - 1; i >= 0; i--) {
                if (!m18763u(i, elapsedRealtime)) {
                    this.f16383g = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
        /* renamed from: o */
        public int mo12888o() {
            return 0;
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
        /* renamed from: q */
        public Object mo12887q() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.hls.i$e */
    /* loaded from: classes.dex */
    public static final class C4393e {

        /* renamed from: a */
        public final C4422g.C4427e f16384a;

        /* renamed from: b */
        public final long f16385b;

        /* renamed from: c */
        public final int f16386c;

        /* renamed from: d */
        public final boolean f16387d;

        public C4393e(C4422g.C4427e c4427e, long j, int i) {
            this.f16384a = c4427e;
            this.f16385b = j;
            this.f16386c = i;
            this.f16387d = (c4427e instanceof C4422g.C4424b) && ((C4422g.C4424b) c4427e).f16593m;
        }
    }

    public C4388i(AbstractC4395k abstractC4395k, AbstractC4434k abstractC4434k, Uri[] uriArr, C2545v0[] c2545v0Arr, AbstractC4394j abstractC4394j, AbstractC4612l0 abstractC4612l0, C4411t c4411t, List<C2545v0> list) {
        this.f16358a = abstractC4395k;
        this.f16364g = abstractC4434k;
        this.f16362e = uriArr;
        this.f16363f = c2545v0Arr;
        this.f16361d = c4411t;
        this.f16366i = list;
        AbstractC4649o mo12886a = abstractC4394j.mo12886a(1);
        this.f16359b = mo12886a;
        if (abstractC4612l0 != null) {
            mo12886a.mo11857d(abstractC4612l0);
        }
        this.f16360c = abstractC4394j.mo12886a(3);
        this.f16365h = new C2286r0(c2545v0Arr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((c2545v0Arr[i].f10689e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.f16373p = new C4392d(this.f16365h, C2788c.m17108h(arrayList));
    }

    /* renamed from: c */
    private static Uri m12912c(C4422g c4422g, C4422g.C4427e c4427e) {
        String str;
        if (c4427e == null || (str = c4427e.f16605g) == null) {
            return null;
        }
        return C2498o0.m18466d(c4422g.f16615a, str);
    }

    /* renamed from: e */
    private Pair<Long, Integer> m12910e(C4397m c4397m, boolean z, C4422g c4422g, long j, long j2) {
        int i = -1;
        if (c4397m != null && !z) {
            if (!c4397m.mo12884h()) {
                return new Pair<>(Long.valueOf(c4397m.f9769j), Integer.valueOf(c4397m.f16408p));
            }
            Long valueOf = Long.valueOf(c4397m.f16408p == -1 ? c4397m.mo19203g() : c4397m.f9769j);
            int i2 = c4397m.f16408p;
            if (i2 != -1) {
                i = i2 + 1;
            }
            return new Pair<>(valueOf, Integer.valueOf(i));
        }
        long j3 = c4422g.f16590s + j;
        if (c4397m != null && !this.f16372o) {
            j2 = c4397m.f9724g;
        }
        if (!c4422g.f16584m && j2 >= j3) {
            return new Pair<>(Long.valueOf(c4422g.f16580i + c4422g.f16587p.size()), -1);
        }
        long j4 = j2 - j;
        int i3 = 0;
        int m18400f = C2500p0.m18400f(c4422g.f16587p, Long.valueOf(j4), true, !this.f16364g.isLive() || c4397m == null);
        long j5 = m18400f + c4422g.f16580i;
        if (m18400f >= 0) {
            C4422g.C4426d c4426d = c4422g.f16587p.get(m18400f);
            List<C4422g.C4424b> list = j4 < c4426d.f16603e + c4426d.f16601c ? c4426d.f16598m : c4422g.f16588q;
            while (true) {
                if (i3 >= list.size()) {
                    break;
                }
                C4422g.C4424b c4424b = list.get(i3);
                if (j4 >= c4424b.f16603e + c4424b.f16601c) {
                    i3++;
                } else if (c4424b.f16592l) {
                    j5 += list == c4422g.f16588q ? 1L : 0L;
                    i = i3;
                }
            }
        }
        return new Pair<>(Long.valueOf(j5), Integer.valueOf(i));
    }

    /* renamed from: f */
    private static C4393e m12909f(C4422g c4422g, long j, int i) {
        int i2 = (int) (j - c4422g.f16580i);
        if (i2 == c4422g.f16587p.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i >= c4422g.f16588q.size()) {
                return null;
            }
            return new C4393e(c4422g.f16588q.get(i), j, i);
        }
        C4422g.C4426d c4426d = c4422g.f16587p.get(i2);
        if (i == -1) {
            return new C4393e(c4426d, j, -1);
        }
        if (i < c4426d.f16598m.size()) {
            return new C4393e(c4426d.f16598m.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < c4422g.f16587p.size()) {
            return new C4393e(c4422g.f16587p.get(i3), j + 1, -1);
        }
        if (c4422g.f16588q.isEmpty()) {
            return null;
        }
        return new C4393e(c4422g.f16588q.get(0), j + 1, 0);
    }

    /* renamed from: h */
    static List<C4422g.C4427e> m12907h(C4422g c4422g, long j, int i) {
        int i2 = (int) (j - c4422g.f16580i);
        if (i2 < 0 || c4422g.f16587p.size() < i2) {
            return AbstractC2758q.m17206p();
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        if (i2 < c4422g.f16587p.size()) {
            if (i != -1) {
                C4422g.C4426d c4426d = c4422g.f16587p.get(i2);
                if (i == 0) {
                    arrayList.add(c4426d);
                } else if (i < c4426d.f16598m.size()) {
                    List<C4422g.C4424b> list = c4426d.f16598m;
                    arrayList.addAll(list.subList(i, list.size()));
                }
                i2++;
            }
            List<C4422g.C4426d> list2 = c4422g.f16587p;
            arrayList.addAll(list2.subList(i2, list2.size()));
            i = 0;
        }
        if (c4422g.f16583l != -9223372036854775807L) {
            if (i != -1) {
                i3 = i;
            }
            if (i3 < c4422g.f16588q.size()) {
                List<C4422g.C4424b> list3 = c4422g.f16588q;
                arrayList.addAll(list3.subList(i3, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: k */
    private AbstractC2306e m12904k(Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] m12915c = this.f16367j.m12915c(uri);
        if (m12915c != null) {
            this.f16367j.m12916b(uri, m12915c);
            return null;
        }
        return new C4389a(this.f16360c, new C4653r.C4655b().m11920i(uri).m11927b(1).m11928a(), this.f16363f[i], this.f16373p.mo12888o(), this.f16373p.mo12887q(), this.f16369l);
    }

    /* renamed from: q */
    private long m12898q(long j) {
        long j2 = this.f16374q;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    /* renamed from: u */
    private void m12894u(C4422g c4422g) {
        this.f16374q = c4422g.f16584m ? -9223372036854775807L : c4422g.m12711e() - this.f16364g.mo12672d();
    }

    /* renamed from: a */
    public AbstractC2318n[] m12914a(C4397m c4397m, long j) {
        int i;
        int m19272C = c4397m == null ? -1 : this.f16365h.m19272C(c4397m.f9721d);
        int length = this.f16373p.length();
        AbstractC2318n[] abstractC2318nArr = new AbstractC2318n[length];
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            int mo18674i = this.f16373p.mo18674i(i2);
            Uri uri = this.f16362e[mo18674i];
            if (!this.f16364g.mo12675a(uri)) {
                abstractC2318nArr[i2] = AbstractC2318n.f9770a;
                i = i2;
            } else {
                C4422g mo12666j = this.f16364g.mo12666j(uri, z);
                C2469f.m18567e(mo12666j);
                long mo12672d = mo12666j.f16577f - this.f16364g.mo12672d();
                i = i2;
                Pair<Long, Integer> m12910e = m12910e(c4397m, mo18674i != m19272C, mo12666j, mo12672d, j);
                abstractC2318nArr[i] = new C4391c(mo12666j.f16615a, mo12672d, m12907h(mo12666j, ((Long) m12910e.first).longValue(), ((Integer) m12910e.second).intValue()));
            }
            i2 = i + 1;
            z = false;
        }
        return abstractC2318nArr;
    }

    /* renamed from: b */
    public int m12913b(C4397m c4397m) {
        if (c4397m.f16408p == -1) {
            return 1;
        }
        C4422g c4422g = (C4422g) C2469f.m18567e(this.f16364g.mo12666j(this.f16362e[this.f16365h.m19272C(c4397m.f9721d)], false));
        int i = (int) (c4397m.f9769j - c4422g.f16580i);
        if (i < 0) {
            return 1;
        }
        List<C4422g.C4424b> list = i < c4422g.f16587p.size() ? c4422g.f16587p.get(i).f16598m : c4422g.f16588q;
        if (c4397m.f16408p >= list.size()) {
            return 2;
        }
        C4422g.C4424b c4424b = list.get(c4397m.f16408p);
        if (c4424b.f16593m) {
            return 0;
        }
        return C2500p0.m18408b(Uri.parse(C2498o0.m18467c(c4422g.f16615a, c4424b.f16599a)), c4397m.f9719b.f17714a) ? 1 : 2;
    }

    /* renamed from: d */
    public void m12911d(long j, long j2, List<C4397m> list, boolean z, C4390b c4390b) {
        long j3;
        Uri uri;
        C4397m c4397m = list.isEmpty() ? null : (C4397m) C2775v.m17142b(list);
        int m19272C = c4397m == null ? -1 : this.f16365h.m19272C(c4397m.f9721d);
        long j4 = j2 - j;
        long m12898q = m12898q(j);
        if (c4397m != null && !this.f16372o) {
            long m19245d = c4397m.m19245d();
            j4 = Math.max(0L, j4 - m19245d);
            if (m12898q != -9223372036854775807L) {
                m12898q = Math.max(0L, m12898q - m19245d);
            }
        }
        this.f16373p.mo12889l(j, j4, m12898q, list, m12914a(c4397m, j2));
        int mo18694m = this.f16373p.mo18694m();
        boolean z2 = m19272C != mo18694m;
        Uri uri2 = this.f16362e[mo18694m];
        if (!this.f16364g.mo12675a(uri2)) {
            c4390b.f16379c = uri2;
            this.f16375r &= uri2.equals(this.f16371n);
            this.f16371n = uri2;
            return;
        }
        C4422g mo12666j = this.f16364g.mo12666j(uri2, true);
        C2469f.m18567e(mo12666j);
        this.f16372o = mo12666j.f16617c;
        m12894u(mo12666j);
        long mo12672d = mo12666j.f16577f - this.f16364g.mo12672d();
        Pair<Long, Integer> m12910e = m12910e(c4397m, z2, mo12666j, mo12672d, j2);
        long longValue = ((Long) m12910e.first).longValue();
        int intValue = ((Integer) m12910e.second).intValue();
        if (longValue >= mo12666j.f16580i || c4397m == null || !z2) {
            j3 = mo12672d;
            uri = uri2;
            m19272C = mo18694m;
        } else {
            Uri uri3 = this.f16362e[m19272C];
            C4422g mo12666j2 = this.f16364g.mo12666j(uri3, true);
            C2469f.m18567e(mo12666j2);
            j3 = mo12666j2.f16577f - this.f16364g.mo12672d();
            Pair<Long, Integer> m12910e2 = m12910e(c4397m, false, mo12666j2, j3, j2);
            longValue = ((Long) m12910e2.first).longValue();
            intValue = ((Integer) m12910e2.second).intValue();
            uri = uri3;
            mo12666j = mo12666j2;
        }
        if (longValue < mo12666j.f16580i) {
            this.f16370m = new C2264l();
            return;
        }
        C4393e m12909f = m12909f(mo12666j, longValue, intValue);
        if (m12909f == null) {
            if (!mo12666j.f16584m) {
                c4390b.f16379c = uri;
                this.f16375r &= uri.equals(this.f16371n);
                this.f16371n = uri;
                return;
            } else if (z || mo12666j.f16587p.isEmpty()) {
                c4390b.f16378b = true;
                return;
            } else {
                m12909f = new C4393e((C4422g.C4427e) C2775v.m17142b(mo12666j.f16587p), (mo12666j.f16580i + mo12666j.f16587p.size()) - 1, -1);
            }
        }
        this.f16375r = false;
        this.f16371n = null;
        Uri m12912c = m12912c(mo12666j, m12909f.f16384a.f16600b);
        AbstractC2306e m12904k = m12904k(m12912c, m19272C);
        c4390b.f16377a = m12904k;
        if (m12904k != null) {
            return;
        }
        Uri m12912c2 = m12912c(mo12666j, m12909f.f16384a);
        AbstractC2306e m12904k2 = m12904k(m12912c2, m19272C);
        c4390b.f16377a = m12904k2;
        if (m12904k2 != null) {
            return;
        }
        c4390b.f16377a = C4397m.m12882j(this.f16358a, this.f16359b, this.f16363f[m19272C], j3, mo12666j, m12909f, uri, this.f16366i, this.f16373p.mo12888o(), this.f16373p.mo12887q(), this.f16368k, this.f16361d, c4397m, this.f16367j.m12917a(m12912c2), this.f16367j.m12917a(m12912c));
    }

    /* renamed from: g */
    public int m12908g(long j, List<? extends AbstractC2317m> list) {
        return (this.f16370m != null || this.f16373p.length() < 2) ? list.size() : this.f16373p.mo18695j(j, list);
    }

    /* renamed from: i */
    public C2286r0 m12906i() {
        return this.f16365h;
    }

    /* renamed from: j */
    public AbstractC2441h m12905j() {
        return this.f16373p;
    }

    /* renamed from: l */
    public boolean m12903l(AbstractC2306e abstractC2306e, long j) {
        AbstractC2441h abstractC2441h = this.f16373p;
        return abstractC2441h.mo18700c(abstractC2441h.mo18672t(this.f16365h.m19272C(abstractC2306e.f9721d)), j);
    }

    /* renamed from: m */
    public void m12902m() {
        IOException iOException = this.f16370m;
        if (iOException == null) {
            Uri uri = this.f16371n;
            if (uri == null || !this.f16375r) {
                return;
            }
            this.f16364g.mo12673c(uri);
            return;
        }
        throw iOException;
    }

    /* renamed from: n */
    public void m12901n(AbstractC2306e abstractC2306e) {
        if (abstractC2306e instanceof C4389a) {
            C4389a c4389a = (C4389a) abstractC2306e;
            this.f16369l = c4389a.m19206h();
            this.f16367j.m12916b(c4389a.f9719b.f17714a, (byte[]) C2469f.m18567e(c4389a.m12892j()));
        }
    }

    /* renamed from: o */
    public boolean m12900o(Uri uri, long j) {
        int mo18672t;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.f16362e;
            if (i >= uriArr.length) {
                i = -1;
                break;
            } else if (uriArr[i].equals(uri)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1 || (mo18672t = this.f16373p.mo18672t(i)) == -1) {
            return true;
        }
        this.f16375r = uri.equals(this.f16371n) | this.f16375r;
        return j == -9223372036854775807L || this.f16373p.mo18700c(mo18672t, j);
    }

    /* renamed from: p */
    public void m12899p() {
        this.f16370m = null;
    }

    /* renamed from: r */
    public void m12897r(boolean z) {
        this.f16368k = z;
    }

    /* renamed from: s */
    public void m12896s(AbstractC2441h abstractC2441h) {
        this.f16373p = abstractC2441h;
    }

    /* renamed from: t */
    public boolean m12895t(long j, AbstractC2306e abstractC2306e, List<? extends AbstractC2317m> list) {
        if (this.f16370m != null) {
            return false;
        }
        return this.f16373p.mo18699d(j, abstractC2306e, list);
    }
}
