package com.google.android.exoplayer2.upstream.p324n0;

import com.google.android.exoplayer2.upstream.AbstractC4518m;
import com.google.android.exoplayer2.upstream.C4558r;
import com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2428f0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.d */
/* loaded from: classes.dex */
public final class C4528d implements AbstractC4518m {

    /* renamed from: a */
    private final AbstractC4525c f17419a;

    /* renamed from: b */
    private final long f17420b;

    /* renamed from: c */
    private final int f17421c;

    /* renamed from: d */
    private C4558r f17422d;

    /* renamed from: e */
    private long f17423e;

    /* renamed from: f */
    private File f17424f;

    /* renamed from: g */
    private OutputStream f17425g;

    /* renamed from: h */
    private long f17426h;

    /* renamed from: i */
    private long f17427i;

    /* renamed from: j */
    private C2428f0 f17428j;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.d$a */
    /* loaded from: classes.dex */
    public static final class C4529a extends AbstractC4525c.C4526a {
        public C4529a(IOException iOException) {
            super(iOException);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.d$b */
    /* loaded from: classes.dex */
    public static final class C4530b implements AbstractC4518m.AbstractC4519a {

        /* renamed from: a */
        private AbstractC4525c f17429a;

        /* renamed from: b */
        private long f17430b = 5242880;

        /* renamed from: c */
        private int f17431c = 20480;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4518m.AbstractC4519a
        /* renamed from: a */
        public AbstractC4518m mo15768a() {
            return new C4528d((AbstractC4525c) C2427f.m11766e(this.f17429a), this.f17430b, this.f17431c);
        }

        /* renamed from: b */
        public C4530b mo15787b(AbstractC4525c abstractC4525c) {
            this.f17429a = abstractC4525c;
            return this;
        }
    }

    public C4528d(AbstractC4525c abstractC4525c, long j, int i) {
        C2427f.m11768g(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        if (i2 != 0 && j < 2097152) {
            C2467u.m12054h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f17419a = (AbstractC4525c) C2427f.m11766e(abstractC4525c);
        this.f17420b = i2 == 0 ? Long.MAX_VALUE : j;
        this.f17421c = i;
    }

    /* renamed from: b */
    private void m19557b() {
        OutputStream outputStream = this.f17425g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            C2458p0.m11972n(this.f17425g);
            this.f17425g = null;
            this.f17424f = null;
            this.f17419a.mo15779i((File) C2458p0.m11962i(this.f17424f), this.f17426h);
        } catch (Throwable th) {
            C2458p0.m11972n(this.f17425g);
            this.f17425g = null;
            this.f17424f = null;
            ((File) C2458p0.m11962i(this.f17424f)).delete();
            throw th;
        }
    }

    /* renamed from: c */
    private void m19558c(C4558r c4558r) {
        long j = c4558r.f17535h;
        long j2 = -1;
        if (j != -1) {
            j2 = Math.min(j - this.f17427i, this.f17423e);
        }
        this.f17424f = this.f17419a.mo15771a((String) C2458p0.m11962i(c4558r.f17536i), c4558r.f17534g + this.f17427i, j2);
        OutputStream fileOutputStream = new FileOutputStream(this.f17424f);
        if (this.f17421c > 0) {
            C2428f0 c2428f0 = this.f17428j;
            if (c2428f0 == null) {
                this.f17428j = new C2428f0(fileOutputStream, this.f17421c);
            } else {
                c2428f0.mo8908b(fileOutputStream);
            }
            fileOutputStream = this.f17428j;
        }
        this.f17425g = fileOutputStream;
        this.f17426h = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4518m
    /* renamed from: a */
    public void mo15765a(C4558r c4558r) {
        C2427f.m11766e(c4558r.f17536i);
        if (c4558r.f17535h == -1 && c4558r.mo15862d(2)) {
            this.f17422d = null;
            return;
        }
        this.f17422d = c4558r;
        this.f17423e = c4558r.mo15862d(4) ? this.f17420b : Long.MAX_VALUE;
        this.f17427i = 0L;
        try {
            m19558c(c4558r);
        } catch (IOException e) {
            throw new C4529a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4518m
    public void close() {
        if (this.f17422d == null) {
            return;
        }
        try {
            m19557b();
        } catch (IOException e) {
            throw new C4529a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4518m
    public void write(byte[] bArr, int i, int i2) {
        C4558r c4558r = this.f17422d;
        if (c4558r == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.f17426h == this.f17423e) {
                    m19557b();
                    m19558c(c4558r);
                }
                int min = (int) Math.min(i2 - i3, this.f17423e - this.f17426h);
                ((OutputStream) C2458p0.m11962i(this.f17425g)).write(bArr, i + i3, min);
                i3 += min;
                long j = min;
                this.f17426h += j;
                this.f17427i += j;
            } catch (IOException e) {
                throw new C4529a(e);
            }
        }
    }
}
