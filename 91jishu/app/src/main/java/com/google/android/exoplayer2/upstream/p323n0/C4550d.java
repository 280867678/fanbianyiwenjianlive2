package com.google.android.exoplayer2.upstream.p323n0;

import com.google.android.exoplayer2.upstream.AbstractC4540m;
import com.google.android.exoplayer2.upstream.C4580r;
import com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2446f0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.d */
/* loaded from: classes.dex */
public final class C4550d implements AbstractC4540m {

    /* renamed from: a */
    private final AbstractC4547c f17432a;

    /* renamed from: b */
    private final long f17433b;

    /* renamed from: c */
    private final int f17434c;

    /* renamed from: d */
    private C4580r f17435d;

    /* renamed from: e */
    private long f17436e;

    /* renamed from: f */
    private File f17437f;

    /* renamed from: g */
    private OutputStream f17438g;

    /* renamed from: h */
    private long f17439h;

    /* renamed from: i */
    private long f17440i;

    /* renamed from: j */
    private C2446f0 f17441j;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.d$a */
    /* loaded from: classes.dex */
    public static final class C4551a extends AbstractC4547c.C4548a {
        public C4551a(IOException iOException) {
            super(iOException);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.d$b */
    /* loaded from: classes.dex */
    public static final class C4552b implements AbstractC4540m.AbstractC4541a {

        /* renamed from: a */
        private AbstractC4547c f17442a;

        /* renamed from: b */
        private long f17443b = 5242880;

        /* renamed from: c */
        private int f17444c = 20480;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4540m.AbstractC4541a
        /* renamed from: a */
        public AbstractC4540m mo11180a() {
            return new C4550d((AbstractC4547c) C2445f.m17560e(this.f17442a), this.f17443b, this.f17444c);
        }

        /* renamed from: b */
        public C4552b m11179b(AbstractC4547c abstractC4547c) {
            this.f17442a = abstractC4547c;
            return this;
        }
    }

    public C4550d(AbstractC4547c abstractC4547c, long j, int i) {
        C2445f.m17558g(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        if (i2 != 0 && j < 2097152) {
            C2485u.m17296h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f17432a = (AbstractC4547c) C2445f.m17560e(abstractC4547c);
        this.f17433b = i2 == 0 ? Long.MAX_VALUE : j;
        this.f17434c = i;
    }

    /* renamed from: b */
    private void m11182b() {
        OutputStream outputStream = this.f17438g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            C2476p0.m17377n(this.f17438g);
            this.f17438g = null;
            this.f17437f = null;
            this.f17432a.mo11052i((File) C2476p0.m17387i(this.f17437f), this.f17439h);
        } catch (Throwable th) {
            C2476p0.m17377n(this.f17438g);
            this.f17438g = null;
            this.f17437f = null;
            ((File) C2476p0.m17387i(this.f17437f)).delete();
            throw th;
        }
    }

    /* renamed from: c */
    private void m11181c(C4580r c4580r) {
        long j = c4580r.f17548h;
        long j2 = -1;
        if (j != -1) {
            j2 = Math.min(j - this.f17440i, this.f17436e);
        }
        this.f17437f = this.f17432a.mo11060a((String) C2476p0.m17387i(c4580r.f17549i), c4580r.f17547g + this.f17440i, j2);
        OutputStream fileOutputStream = new FileOutputStream(this.f17437f);
        if (this.f17434c > 0) {
            C2446f0 c2446f0 = this.f17441j;
            if (c2446f0 == null) {
                this.f17441j = new C2446f0(fileOutputStream, this.f17434c);
            } else {
                c2446f0.m17555b(fileOutputStream);
            }
            fileOutputStream = this.f17441j;
        }
        this.f17438g = fileOutputStream;
        this.f17439h = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4540m
    /* renamed from: a */
    public void mo11183a(C4580r c4580r) {
        C2445f.m17560e(c4580r.f17549i);
        if (c4580r.f17548h == -1 && c4580r.m11021d(2)) {
            this.f17435d = null;
            return;
        }
        this.f17435d = c4580r;
        this.f17436e = c4580r.m11021d(4) ? this.f17433b : Long.MAX_VALUE;
        this.f17440i = 0L;
        try {
            m11181c(c4580r);
        } catch (IOException e) {
            throw new C4551a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4540m
    public void close() {
        if (this.f17435d == null) {
            return;
        }
        try {
            m11182b();
        } catch (IOException e) {
            throw new C4551a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4540m
    public void write(byte[] bArr, int i, int i2) {
        C4580r c4580r = this.f17435d;
        if (c4580r == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.f17439h == this.f17436e) {
                    m11182b();
                    m11181c(c4580r);
                }
                int min = (int) Math.min(i2 - i3, this.f17436e - this.f17439h);
                ((OutputStream) C2476p0.m17387i(this.f17438g)).write(bArr, i + i3, min);
                i3 += min;
                long j = min;
                this.f17439h += j;
                this.f17440i += j;
            } catch (IOException e) {
                throw new C4551a(e);
            }
        }
    }
}
