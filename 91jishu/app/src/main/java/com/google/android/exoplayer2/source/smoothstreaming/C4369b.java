package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.source.smoothstreaming.AbstractC4372c;
import com.google.android.exoplayer2.source.smoothstreaming.p321e.C4375a;
import com.google.android.exoplayer2.upstream.AbstractC4523g0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4580r;
import java.io.IOException;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1947i;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1958o;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1959p;
import p063c.p118i.p119a.p120a.p151m2.C2240l;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2278b;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2282e;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2294n;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2280d;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2285g;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2290j;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b */
/* loaded from: classes.dex */
public class C4369b implements AbstractC4372c {

    /* renamed from: a */
    private final AbstractC4523g0 f16533a;

    /* renamed from: b */
    private final int f16534b;

    /* renamed from: c */
    private final AbstractC2283f[] f16535c;

    /* renamed from: d */
    private final AbstractC4576o f16536d;

    /* renamed from: e */
    private AbstractC2417h f16537e;

    /* renamed from: f */
    private C4375a f16538f;

    /* renamed from: g */
    private int f16539g;

    /* renamed from: h */
    private IOException f16540h;

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b$a */
    /* loaded from: classes.dex */
    public static final class C4370a implements AbstractC4372c.AbstractC4373a {

        /* renamed from: a */
        private final AbstractC4576o.AbstractC4577a f16541a;

        public C4370a(AbstractC4576o.AbstractC4577a abstractC4577a) {
            this.f16541a = abstractC4577a;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.AbstractC4372c.AbstractC4373a
        /* renamed from: a */
        public AbstractC4372c mo11726a(AbstractC4523g0 abstractC4523g0, C4375a c4375a, int i, AbstractC2417h abstractC2417h, AbstractC4539l0 abstractC4539l0) {
            AbstractC4576o mo26626createDataSource = this.f16541a.mo26626createDataSource();
            if (abstractC4539l0 != null) {
                mo26626createDataSource.mo10947d(abstractC4539l0);
            }
            return new C4369b(abstractC4523g0, c4375a, i, abstractC2417h, mo26626createDataSource);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b$b */
    /* loaded from: classes.dex */
    private static final class C4371b extends AbstractC2278b {

        /* renamed from: e */
        private final C4375a.C4377b f16542e;

        /* renamed from: f */
        private final int f16543f;

        public C4371b(C4375a.C4377b c4377b, int i, int i2) {
            super(i2, c4377b.f16579k - 1);
            this.f16542e = c4377b;
            this.f16543f = i;
        }
    }

    public C4369b(AbstractC4523g0 abstractC4523g0, C4375a c4375a, int i, AbstractC2417h abstractC2417h, AbstractC4576o abstractC4576o) {
        this.f16533a = abstractC4523g0;
        this.f16538f = c4375a;
        this.f16534b = i;
        this.f16537e = abstractC2417h;
        this.f16536d = abstractC4576o;
        C4375a.C4377b c4377b = c4375a.f16563f[i];
        this.f16535c = new AbstractC2283f[abstractC2417h.length()];
        int i2 = 0;
        while (i2 < this.f16535c.length) {
            int mo17667i = abstractC2417h.mo17667i(i2);
            C2521v0 c2521v0 = c4377b.f16578j[mo17667i];
            C1959p[] c1959pArr = c2521v0.f10671o != null ? ((C4375a.C4376a) C2445f.m17560e(c4375a.f16562e)).f16568c : null;
            int i3 = c4377b.f16569a;
            int i4 = i2;
            this.f16535c[i4] = new C2280d(new C1947i(3, null, new C1958o(mo17667i, i3, c4377b.f16571c, -9223372036854775807L, c4375a.f16564g, c2521v0, 0, c1959pArr, i3 == 2 ? 4 : 0, null, null)), c4377b.f16569a, c2521v0);
            i2 = i4 + 1;
        }
    }

    /* renamed from: k */
    private static AbstractC2293m m11730k(C2521v0 c2521v0, AbstractC4576o abstractC4576o, Uri uri, int i, long j, long j2, long j3, int i2, Object obj, AbstractC2283f abstractC2283f) {
        return new C2290j(abstractC4576o, new C4580r(uri), c2521v0, i2, obj, j, j2, j3, -9223372036854775807L, i, 1, j, abstractC2283f);
    }

    /* renamed from: l */
    private long m11729l(long j) {
        C4375a c4375a = this.f16538f;
        if (!c4375a.f16561d) {
            return -9223372036854775807L;
        }
        C4375a.C4377b c4377b = c4375a.f16563f[this.f16534b];
        int i = c4377b.f16579k - 1;
        return (c4377b.m11699e(i) + c4377b.m11701c(i)) - j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: a */
    public void mo11737a() {
        IOException iOException = this.f16540h;
        if (iOException == null) {
            this.f16533a.mo11208a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.AbstractC4372c
    /* renamed from: b */
    public void mo11728b(AbstractC2417h abstractC2417h) {
        this.f16537e = abstractC2417h;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: c */
    public boolean mo11736c(long j, AbstractC2282e abstractC2282e, List<? extends AbstractC2293m> list) {
        if (this.f16540h != null) {
            return false;
        }
        return this.f16537e.mo17692d(j, abstractC2282e, list);
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.AbstractC4372c
    /* renamed from: d */
    public void mo11727d(C4375a c4375a) {
        C4375a.C4377b[] c4377bArr = this.f16538f.f16563f;
        int i = this.f16534b;
        C4375a.C4377b c4377b = c4377bArr[i];
        int i2 = c4377b.f16579k;
        C4375a.C4377b c4377b2 = c4375a.f16563f[i];
        if (i2 != 0 && c4377b2.f16579k != 0) {
            int i3 = i2 - 1;
            long m11699e = c4377b.m11699e(i3) + c4377b.m11701c(i3);
            long m11699e2 = c4377b2.m11699e(0);
            if (m11699e > m11699e2) {
                this.f16539g += c4377b.m11700d(m11699e2);
                this.f16538f = c4375a;
            }
        }
        this.f16539g += i2;
        this.f16538f = c4375a;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: e */
    public long mo11735e(long j, C2524v1 c2524v1) {
        C4375a.C4377b c4377b = this.f16538f.f16563f[this.f16534b];
        int m11700d = c4377b.m11700d(j);
        long m11699e = c4377b.m11699e(m11700d);
        return c2524v1.m16980a(j, m11699e, (m11699e >= j || m11700d >= c4377b.f16579k + (-1)) ? m11699e : c4377b.m11699e(m11700d + 1));
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: f */
    public boolean mo11734f(AbstractC2282e abstractC2282e, boolean z, Exception exc, long j) {
        if (z && j != -9223372036854775807L) {
            AbstractC2417h abstractC2417h = this.f16537e;
            if (abstractC2417h.mo17693c(abstractC2417h.mo17666k(abstractC2282e.f9693d), j)) {
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: h */
    public int mo11733h(long j, List<? extends AbstractC2293m> list) {
        return (this.f16540h != null || this.f16537e.length() < 2) ? list.size() : this.f16537e.mo17688j(j, list);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: i */
    public void mo11732i(AbstractC2282e abstractC2282e) {
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: j */
    public final void mo11731j(long j, long j2, List<? extends AbstractC2293m> list, C2285g c2285g) {
        int mo18196g;
        long j3 = j2;
        if (this.f16540h != null) {
            return;
        }
        C4375a c4375a = this.f16538f;
        C4375a.C4377b c4377b = c4375a.f16563f[this.f16534b];
        if (c4377b.f16579k == 0) {
            c2285g.f9700b = !c4375a.f16561d;
            return;
        }
        if (list.isEmpty()) {
            mo18196g = c4377b.m11700d(j3);
        } else {
            mo18196g = (int) (list.get(list.size() - 1).mo18196g() - this.f16539g);
            if (mo18196g < 0) {
                this.f16540h = new C2240l();
                return;
            }
        }
        if (mo18196g >= c4377b.f16579k) {
            c2285g.f9700b = !this.f16538f.f16561d;
            return;
        }
        long j4 = j3 - j;
        long m11729l = m11729l(j);
        int length = this.f16537e.length();
        AbstractC2294n[] abstractC2294nArr = new AbstractC2294n[length];
        for (int i = 0; i < length; i++) {
            abstractC2294nArr[i] = new C4371b(c4377b, this.f16537e.mo17667i(i), mo18196g);
        }
        this.f16537e.mo11979l(j, j4, m11729l, list, abstractC2294nArr);
        long m11699e = c4377b.m11699e(mo18196g);
        long m11701c = m11699e + c4377b.m11701c(mo18196g);
        if (!list.isEmpty()) {
            j3 = -9223372036854775807L;
        }
        long j5 = j3;
        int i2 = mo18196g + this.f16539g;
        int mo11980b = this.f16537e.mo11980b();
        AbstractC2283f abstractC2283f = this.f16535c[mo11980b];
        c2285g.f9699a = m11730k(this.f16537e.mo17686n(), this.f16536d, c4377b.m11703a(this.f16537e.mo17667i(mo11980b), mo18196g), i2, m11699e, m11701c, j5, this.f16537e.mo11978o(), this.f16537e.mo11977q(), abstractC2283f);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    public void release() {
        for (AbstractC2283f abstractC2283f : this.f16535c) {
            abstractC2283f.release();
        }
    }
}
