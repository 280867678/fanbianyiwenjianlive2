package com.google.android.exoplayer2.source;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.C6583v;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.C6745a;
import com.google.android.exoplayer2.util.C6836r;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.google.android.exoplayer2.source.w */
/* loaded from: classes4.dex */
public final class C6585w implements AbstractC6234o {

    /* renamed from: a */
    public static final int f21063a = -1;

    /* renamed from: b */
    private static final int f21064b = 32;

    /* renamed from: c */
    private final AbstractC6750b f21065c;

    /* renamed from: d */
    private final int f21066d;

    /* renamed from: e */
    private final C6583v f21067e = new C6583v();

    /* renamed from: f */
    private final C6583v.C6584a f21068f = new C6583v.C6584a();

    /* renamed from: g */
    private final C6836r f21069g = new C6836r(32);

    /* renamed from: h */
    private C6586a f21070h;

    /* renamed from: i */
    private C6586a f21071i;

    /* renamed from: j */
    private C6586a f21072j;

    /* renamed from: k */
    private Format f21073k;

    /* renamed from: l */
    private boolean f21074l;

    /* renamed from: m */
    private Format f21075m;

    /* renamed from: n */
    private long f21076n;

    /* renamed from: o */
    private long f21077o;

    /* renamed from: p */
    private boolean f21078p;

    /* renamed from: q */
    private AbstractC6587b f21079q;

    /* renamed from: com.google.android.exoplayer2.source.w$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6587b {
        /* renamed from: a */
        void mo48776a(Format format);
    }

    public C6585w(AbstractC6750b bVar) {
        this.f21065c = bVar;
        this.f21066d = bVar.mo47895d();
        this.f21070h = new C6586a(0L, this.f21066d);
        C6586a aVar = this.f21070h;
        this.f21071i = aVar;
        this.f21072j = aVar;
    }

    /* renamed from: a */
    public void m48815a() {
        m48800a(false);
    }

    /* renamed from: a */
    public void m48800a(boolean z) {
        this.f21067e.m48834a(z);
        m48803a(this.f21070h);
        this.f21070h = new C6586a(0L, this.f21066d);
        C6586a aVar = this.f21070h;
        this.f21071i = aVar;
        this.f21072j = aVar;
        this.f21077o = 0L;
        this.f21065c.mo47897b();
    }

    /* renamed from: a */
    public void m48814a(int i) {
        this.f21067e.m48832b(i);
    }

    /* renamed from: b */
    public void m48799b() {
        this.f21078p = true;
    }

    /* renamed from: c */
    public int m48795c() {
        return this.f21067e.m48842a();
    }

    /* renamed from: b */
    public void m48798b(int i) {
        this.f21077o = this.f21067e.m48841a(i);
        long j = this.f21077o;
        if (j == 0 || j == this.f21070h.f21080a) {
            m48803a(this.f21070h);
            this.f21070h = new C6586a(this.f21077o, this.f21066d);
            C6586a aVar = this.f21070h;
            this.f21071i = aVar;
            this.f21072j = aVar;
            return;
        }
        C6586a aVar2 = this.f21070h;
        while (this.f21077o > aVar2.f21081b) {
            aVar2 = aVar2.f21084e;
        }
        C6586a aVar3 = aVar2.f21084e;
        m48803a(aVar3);
        aVar2.f21084e = new C6586a(aVar2.f21081b, this.f21066d);
        this.f21072j = this.f21077o == aVar2.f21081b ? aVar2.f21084e : aVar2;
        if (this.f21071i == aVar3) {
            this.f21071i = aVar2.f21084e;
        }
    }

    /* renamed from: d */
    public boolean m48792d() {
        return this.f21067e.m48825e();
    }

    /* renamed from: e */
    public int m48790e() {
        return this.f21067e.m48833b();
    }

    /* renamed from: f */
    public int m48788f() {
        return this.f21067e.m48829c();
    }

    /* renamed from: g */
    public int m48787g() {
        return this.f21067e.m48827d();
    }

    /* renamed from: h */
    public Format m48786h() {
        return this.f21067e.m48823f();
    }

    /* renamed from: i */
    public long m48785i() {
        return this.f21067e.m48821g();
    }

    /* renamed from: j */
    public long m48784j() {
        return this.f21067e.m48820h();
    }

    /* renamed from: k */
    public void m48783k() {
        this.f21067e.m48819i();
        this.f21071i = this.f21070h;
    }

    /* renamed from: a */
    public void m48810a(long j, boolean z, boolean z2) {
        m48793c(this.f21067e.m48830b(j, z, z2));
    }

    /* renamed from: l */
    public void m48782l() {
        m48793c(this.f21067e.m48817k());
    }

    /* renamed from: m */
    public void m48781m() {
        m48793c(this.f21067e.m48816l());
    }

    /* renamed from: n */
    public int m48780n() {
        return this.f21067e.m48818j();
    }

    /* renamed from: b */
    public int m48796b(long j, boolean z, boolean z2) {
        return this.f21067e.m48837a(j, z, z2);
    }

    /* renamed from: c */
    public boolean m48794c(int i) {
        return this.f21067e.m48828c(i);
    }

    /* renamed from: a */
    public int m48804a(C6300n nVar, C6033e eVar, boolean z, boolean z2, long j) {
        int a = this.f21067e.m48835a(nVar, eVar, z, z2, this.f21073k, this.f21068f);
        if (a == -5) {
            this.f21073k = nVar.f19675a;
            return -5;
        } else if (a == -4) {
            if (!eVar.m50779c()) {
                if (eVar.f17826f < j) {
                    eVar.m50780b(Integer.MIN_VALUE);
                }
                if (eVar.m50761g()) {
                    m48806a(eVar, this.f21068f);
                }
                eVar.m50764e(this.f21068f.f21060a);
                m48811a(this.f21068f.f21061b, eVar.f17825e, this.f21068f.f21060a);
            }
            return -4;
        } else if (a == -3) {
            return -3;
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m48806a(C6033e eVar, C6583v.C6584a aVar) {
        int i;
        long j = aVar.f21061b;
        this.f21069g.m47605a(1);
        m48809a(j, this.f21069g.f22633a, 1);
        long j2 = j + 1;
        byte b = this.f21069g.f22633a[0];
        boolean z = (b & C19592n.f60139a) != 0;
        int i2 = b & C19592n.f60140b;
        if (eVar.f17824d.f17800a == null) {
            eVar.f17824d.f17800a = new byte[16];
        }
        m48809a(j2, eVar.f17824d.f17800a, i2);
        long j3 = j2 + i2;
        if (z) {
            this.f21069g.m47605a(2);
            m48809a(j3, this.f21069g.f22633a, 2);
            j3 += 2;
            i = this.f21069g.m47587i();
        } else {
            i = 1;
        }
        int[] iArr = eVar.f17824d.f17803d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = eVar.f17824d.f17804e;
        if (iArr3 == null || iArr3.length < i) {
            iArr3 = new int[i];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i * 6;
            this.f21069g.m47605a(i3);
            m48809a(j3, this.f21069g.f22633a, i3);
            j3 += i3;
            this.f21069g.m47596c(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = this.f21069g.m47587i();
                iArr4[i4] = this.f21069g.m47571y();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar.f21060a - ((int) (j3 - aVar.f21061b));
        }
        AbstractC6234o.C6235a aVar2 = aVar.f21062c;
        eVar.f17824d.m50772a(i, iArr2, iArr4, aVar2.f19296b, eVar.f17824d.f17800a, aVar2.f19295a, aVar2.f19297c, aVar2.f19298d);
        int i5 = (int) (j3 - aVar.f21061b);
        aVar.f21061b += i5;
        aVar.f21060a -= i5;
    }

    /* renamed from: a */
    private void m48811a(long j, ByteBuffer byteBuffer, int i) {
        m48797b(j);
        while (i > 0) {
            int min = Math.min(i, (int) (this.f21071i.f21081b - j));
            byteBuffer.put(this.f21071i.f21083d.f22203a, this.f21071i.m48778a(j), min);
            i -= min;
            j += min;
            if (j == this.f21071i.f21081b) {
                this.f21071i = this.f21071i.f21084e;
            }
        }
    }

    /* renamed from: a */
    private void m48809a(long j, byte[] bArr, int i) {
        m48797b(j);
        long j2 = j;
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.f21071i.f21081b - j2));
            System.arraycopy(this.f21071i.f21083d.f22203a, this.f21071i.m48778a(j2), bArr, i - i2, min);
            i2 -= min;
            j2 += min;
            if (j2 == this.f21071i.f21081b) {
                this.f21071i = this.f21071i.f21084e;
            }
        }
    }

    /* renamed from: b */
    private void m48797b(long j) {
        while (j >= this.f21071i.f21081b) {
            this.f21071i = this.f21071i.f21084e;
        }
    }

    /* renamed from: c */
    private void m48793c(long j) {
        if (j != -1) {
            while (j >= this.f21070h.f21081b) {
                this.f21065c.mo47899a(this.f21070h.f21083d);
                this.f21070h = this.f21070h.m48779a();
            }
            if (this.f21071i.f21080a < this.f21070h.f21080a) {
                this.f21071i = this.f21070h;
            }
        }
    }

    /* renamed from: a */
    public void m48802a(AbstractC6587b bVar) {
        this.f21079q = bVar;
    }

    /* renamed from: a */
    public void m48813a(long j) {
        if (this.f21076n != j) {
            this.f21076n = j;
            this.f21074l = true;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
    /* renamed from: a */
    public void mo48808a(Format format) {
        Format a = m48807a(format, this.f21076n);
        boolean a2 = this.f21067e.m48836a(a);
        this.f21075m = format;
        this.f21074l = false;
        AbstractC6587b bVar = this.f21079q;
        if (bVar != null && a2) {
            bVar.mo48776a(a);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
    /* renamed from: a */
    public int mo48805a(AbstractC6140f fVar, int i, boolean z) throws IOException, InterruptedException {
        int a = fVar.mo50443a(this.f21072j.f21083d.f22203a, this.f21072j.m48778a(this.f21077o), m48791d(i));
        if (a != -1) {
            m48789e(a);
            return a;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
    /* renamed from: a */
    public void mo48801a(C6836r rVar, int i) {
        while (i > 0) {
            int d = m48791d(i);
            rVar.m47600a(this.f21072j.f21083d.f22203a, this.f21072j.m48778a(this.f21077o), d);
            i -= d;
            m48789e(d);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
    /* renamed from: a */
    public void mo48812a(long j, int i, int i2, int i3, AbstractC6234o.C6235a aVar) {
        if (this.f21074l) {
            mo48808a(this.f21075m);
        }
        if (this.f21078p) {
            if ((i & 1) != 0 && this.f21067e.m48831b(j)) {
                this.f21078p = false;
            } else {
                return;
            }
        }
        this.f21067e.m48838a(j + this.f21076n, i, (this.f21077o - i2) - i3, i2, aVar);
    }

    /* renamed from: a */
    private void m48803a(C6586a aVar) {
        if (aVar.f21082c) {
            C6745a[] aVarArr = new C6745a[(this.f21072j.f21082c ? 1 : 0) + (((int) (this.f21072j.f21080a - aVar.f21080a)) / this.f21066d)];
            for (int i = 0; i < aVarArr.length; i++) {
                aVarArr[i] = aVar.f21083d;
                aVar = aVar.m48779a();
            }
            this.f21065c.mo47898a(aVarArr);
        }
    }

    /* renamed from: d */
    private int m48791d(int i) {
        if (!this.f21072j.f21082c) {
            this.f21072j.m48777a(this.f21065c.mo47901a(), new C6586a(this.f21072j.f21081b, this.f21066d));
        }
        return Math.min(i, (int) (this.f21072j.f21081b - this.f21077o));
    }

    /* renamed from: e */
    private void m48789e(int i) {
        this.f21077o += i;
        if (this.f21077o == this.f21072j.f21081b) {
            this.f21072j = this.f21072j.f21084e;
        }
    }

    /* renamed from: a */
    private static Format m48807a(Format format, long j) {
        if (format == null) {
            return null;
        }
        return (j == 0 || format.f17203l == Long.MAX_VALUE) ? format : format.m51143a(format.f17203l + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.w$a */
    /* loaded from: classes4.dex */
    public static final class C6586a {

        /* renamed from: a */
        public final long f21080a;

        /* renamed from: b */
        public final long f21081b;

        /* renamed from: c */
        public boolean f21082c;
        @AbstractC0209ag

        /* renamed from: d */
        public C6745a f21083d;
        @AbstractC0209ag

        /* renamed from: e */
        public C6586a f21084e;

        public C6586a(long j, int i) {
            this.f21080a = j;
            this.f21081b = j + i;
        }

        /* renamed from: a */
        public void m48777a(C6745a aVar, C6586a aVar2) {
            this.f21083d = aVar;
            this.f21084e = aVar2;
            this.f21082c = true;
        }

        /* renamed from: a */
        public int m48778a(long j) {
            return ((int) (j - this.f21080a)) + this.f21083d.f22204b;
        }

        /* renamed from: a */
        public C6586a m48779a() {
            this.f21083d = null;
            C6586a aVar = this.f21084e;
            this.f21084e = null;
            return aVar;
        }
    }
}
