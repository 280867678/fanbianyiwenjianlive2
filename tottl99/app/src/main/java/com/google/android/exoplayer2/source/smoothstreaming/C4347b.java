package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.source.smoothstreaming.AbstractC4350c;
import com.google.android.exoplayer2.source.smoothstreaming.p322e.C4353a;
import com.google.android.exoplayer2.upstream.AbstractC4501g0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4558r;
import java.io.IOException;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1929i;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1940o;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1941p;
import p063c.p118i.p119a.p120a.p151m2.C2222l;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2260b;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2264e;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2276n;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2262d;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2267g;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2272j;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b */
/* loaded from: classes.dex */
public class C4347b implements AbstractC4350c {

    /* renamed from: a */
    private final AbstractC4501g0 f16520a;

    /* renamed from: b */
    private final int f16521b;

    /* renamed from: c */
    private final AbstractC2265f[] f16522c;

    /* renamed from: d */
    private final AbstractC4554o f16523d;

    /* renamed from: e */
    private AbstractC2399h f16524e;

    /* renamed from: f */
    private C4353a f16525f;

    /* renamed from: g */
    private int f16526g;

    /* renamed from: h */
    private IOException f16527h;

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b$a */
    /* loaded from: classes.dex */
    public static final class C4348a implements AbstractC4350c.AbstractC4351a {

        /* renamed from: a */
        private final AbstractC4554o.AbstractC4555a f16528a;

        public C4348a(AbstractC4554o.AbstractC4555a abstractC4555a) {
            this.f16528a = abstractC4555a;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.AbstractC4350c.AbstractC4351a
        /* renamed from: a */
        public AbstractC4350c mo15317a(AbstractC4501g0 abstractC4501g0, C4353a c4353a, int i, AbstractC2399h abstractC2399h, AbstractC4517l0 abstractC4517l0) {
            AbstractC4554o mo33091createDataSource = this.f16528a.mo33091createDataSource();
            if (abstractC4517l0 != null) {
                mo33091createDataSource.mo8484d(abstractC4517l0);
            }
            return new C4347b(abstractC4501g0, c4353a, i, abstractC2399h, mo33091createDataSource);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b$b */
    /* loaded from: classes.dex */
    private static final class C4349b extends AbstractC2260b {

        /* renamed from: e */
        private final C4353a.C4355b f16529e;

        /* renamed from: f */
        private final int f16530f;

        public C4349b(C4353a.C4355b c4355b, int i, int i2) {
            super(i2, c4355b.f16566k - 1);
            this.f16529e = c4355b;
            this.f16530f = i;
        }
    }

    public C4347b(AbstractC4501g0 abstractC4501g0, C4353a c4353a, int i, AbstractC2399h abstractC2399h, AbstractC4554o abstractC4554o) {
        this.f16520a = abstractC4501g0;
        this.f16525f = c4353a;
        this.f16521b = i;
        this.f16524e = abstractC2399h;
        this.f16523d = abstractC4554o;
        C4353a.C4355b c4355b = c4353a.f16550f[i];
        this.f16522c = new AbstractC2265f[abstractC2399h.length()];
        int i2 = 0;
        while (i2 < this.f16522c.length) {
            int mo8749i = abstractC2399h.mo8749i(i2);
            C2503v0 c2503v0 = c4355b.f16565j[mo8749i];
            C1941p[] c1941pArr = c2503v0.f10665o != null ? ((C4353a.C4354a) C2427f.m11766e(c4353a.f16549e)).f16555c : null;
            int i3 = c4355b.f16556a;
            int i4 = i2;
            this.f16522c[i4] = new C2262d(new C1929i(3, null, new C1940o(mo8749i, i3, c4355b.f16558c, -9223372036854775807L, c4353a.f16551g, c2503v0, 0, c1941pArr, i3 == 2 ? 4 : 0, null, null)), c4355b.f16556a, c2503v0);
            i2 = i4 + 1;
        }
    }

    /* renamed from: k */
    private static AbstractC2275m m18894k(C2503v0 c2503v0, AbstractC4554o abstractC4554o, Uri uri, int i, long j, long j2, long j3, int i2, Object obj, AbstractC2265f abstractC2265f) {
        return new C2272j(abstractC4554o, new C4558r(uri), c2503v0, i2, obj, j, j2, j3, -9223372036854775807L, i, 1, j, abstractC2265f);
    }

    /* renamed from: l */
    private long m18895l(long j) {
        C4353a c4353a = this.f16525f;
        if (!c4353a.f16548d) {
            return -9223372036854775807L;
        }
        C4353a.C4355b c4355b = c4353a.f16550f[this.f16521b];
        int i = c4355b.f16566k - 1;
        return (c4355b.mo15326e(i) + c4355b.mo15324c(i)) - j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: a */
    public void mo8517a() {
        IOException iOException = this.f16527h;
        if (iOException == null) {
            this.f16520a.mo15042a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.AbstractC4350c
    /* renamed from: b */
    public void mo15315b(AbstractC2399h abstractC2399h) {
        this.f16524e = abstractC2399h;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: c */
    public boolean mo8518c(long j, AbstractC2264e abstractC2264e, List<? extends AbstractC2275m> list) {
        if (this.f16527h != null) {
            return false;
        }
        return this.f16524e.mo8744d(j, abstractC2264e, list);
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.AbstractC4350c
    /* renamed from: d */
    public void mo15316d(C4353a c4353a) {
        C4353a.C4355b[] c4355bArr = this.f16525f.f16550f;
        int i = this.f16521b;
        C4353a.C4355b c4355b = c4355bArr[i];
        int i2 = c4355b.f16566k;
        C4353a.C4355b c4355b2 = c4353a.f16550f[i];
        if (i2 != 0 && c4355b2.f16566k != 0) {
            int i3 = i2 - 1;
            long mo15326e = c4355b.mo15326e(i3) + c4355b.mo15324c(i3);
            long mo15326e2 = c4355b2.mo15326e(0);
            if (mo15326e > mo15326e2) {
                this.f16526g += c4355b.mo15325d(mo15326e2);
                this.f16525f = c4353a;
            }
        }
        this.f16526g += i2;
        this.f16525f = c4353a;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: e */
    public long mo8519e(long j, C2506v1 c2506v1) {
        C4353a.C4355b c4355b = this.f16525f.f16550f[this.f16521b];
        int mo15325d = c4355b.mo15325d(j);
        long mo15326e = c4355b.mo15326e(mo15325d);
        return c2506v1.mo9082a(j, mo15326e, (mo15326e >= j || mo15325d >= c4355b.f16566k + (-1)) ? mo15326e : c4355b.mo15326e(mo15325d + 1));
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: f */
    public boolean mo8520f(AbstractC2264e abstractC2264e, boolean z, Exception exc, long j) {
        if (z && j != -9223372036854775807L) {
            AbstractC2399h abstractC2399h = this.f16524e;
            if (abstractC2399h.mo8743c(abstractC2399h.mo8750k(abstractC2264e.f9687d), j)) {
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: h */
    public int mo8521h(long j, List<? extends AbstractC2275m> list) {
        return (this.f16527h != null || this.f16524e.length() < 2) ? list.size() : this.f16524e.mo8732j(j, list);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: i */
    public void mo8522i(AbstractC2264e abstractC2264e) {
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    /* renamed from: j */
    public final void mo8523j(long j, long j2, List<? extends AbstractC2275m> list, C2267g c2267g) {
        int mo8525g;
        long j3 = j2;
        if (this.f16527h != null) {
            return;
        }
        C4353a c4353a = this.f16525f;
        C4353a.C4355b c4355b = c4353a.f16550f[this.f16521b];
        if (c4355b.f16566k == 0) {
            c2267g.f9694b = !c4353a.f16548d;
            return;
        }
        if (list.isEmpty()) {
            mo8525g = c4355b.mo15325d(j3);
        } else {
            mo8525g = (int) (list.get(list.size() - 1).mo8525g() - this.f16526g);
            if (mo8525g < 0) {
                this.f16527h = new C2222l();
                return;
            }
        }
        if (mo8525g >= c4355b.f16566k) {
            c2267g.f9694b = !this.f16525f.f16548d;
            return;
        }
        long j4 = j3 - j;
        long m18895l = m18895l(j);
        int length = this.f16524e.length();
        AbstractC2276n[] abstractC2276nArr = new AbstractC2276n[length];
        for (int i = 0; i < length; i++) {
            abstractC2276nArr[i] = new C4349b(c4355b, this.f16524e.mo8749i(i), mo8525g);
        }
        this.f16524e.mo8733l(j, j4, m18895l, list, abstractC2276nArr);
        long mo15326e = c4355b.mo15326e(mo8525g);
        long mo15324c = mo15326e + c4355b.mo15324c(mo8525g);
        if (!list.isEmpty()) {
            j3 = -9223372036854775807L;
        }
        long j5 = j3;
        int i2 = mo8525g + this.f16526g;
        int mo8729b = this.f16524e.mo8729b();
        AbstractC2265f abstractC2265f = this.f16522c[mo8729b];
        c2267g.f9693a = m18894k(this.f16524e.mo8753n(), this.f16523d, c4355b.mo15322a(this.f16524e.mo8749i(mo8729b), mo8525g), i2, mo15326e, mo15324c, j5, this.f16524e.mo8734o(), this.f16524e.mo8736q(), abstractC2265f);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i
    public void release() {
        for (AbstractC2265f abstractC2265f : this.f16522c) {
            abstractC2265f.release();
        }
    }
}
