package com.google.android.exoplayer2.upstream.p328n0;

import com.google.android.exoplayer2.upstream.AbstractC4613m;
import com.google.android.exoplayer2.upstream.C4653r;
import com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2470f0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.d */
/* loaded from: classes.dex */
public final class C4623d implements AbstractC4613m {

    /* renamed from: a */
    private final AbstractC4620c f17605a;

    /* renamed from: b */
    private final long f17606b;

    /* renamed from: c */
    private final int f17607c;

    /* renamed from: d */
    private C4653r f17608d;

    /* renamed from: e */
    private long f17609e;

    /* renamed from: f */
    private File f17610f;

    /* renamed from: g */
    private OutputStream f17611g;

    /* renamed from: h */
    private long f17612h;

    /* renamed from: i */
    private long f17613i;

    /* renamed from: j */
    private C2470f0 f17614j;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.d$a */
    /* loaded from: classes.dex */
    public static final class C4624a extends AbstractC4620c.C4621a {
        public C4624a(IOException iOException) {
            super(iOException);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.d$b */
    /* loaded from: classes.dex */
    public static final class C4625b implements AbstractC4613m.AbstractC4614a {

        /* renamed from: a */
        private AbstractC4620c f17615a;

        /* renamed from: b */
        private long f17616b = 5242880;

        /* renamed from: c */
        private int f17617c = 20480;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4613m.AbstractC4614a
        /* renamed from: a */
        public AbstractC4613m mo12090a() {
            return new C4623d((AbstractC4620c) C2469f.m18567e(this.f17615a), this.f17616b, this.f17617c);
        }

        /* renamed from: b */
        public C4625b m12089b(AbstractC4620c abstractC4620c) {
            this.f17615a = abstractC4620c;
            return this;
        }
    }

    public C4623d(AbstractC4620c abstractC4620c, long j, int i) {
        C2469f.m18565g(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        if (i2 != 0 && j < 2097152) {
            C2509u.m18303h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f17605a = (AbstractC4620c) C2469f.m18567e(abstractC4620c);
        this.f17606b = i2 == 0 ? Long.MAX_VALUE : j;
        this.f17607c = i;
    }

    /* renamed from: b */
    private void m12092b() {
        OutputStream outputStream = this.f17611g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            C2500p0.m18384n(this.f17611g);
            this.f17611g = null;
            this.f17610f = null;
            this.f17605a.mo11962i((File) C2500p0.m18394i(this.f17610f), this.f17612h);
        } catch (Throwable th) {
            C2500p0.m18384n(this.f17611g);
            this.f17611g = null;
            this.f17610f = null;
            ((File) C2500p0.m18394i(this.f17610f)).delete();
            throw th;
        }
    }

    /* renamed from: c */
    private void m12091c(C4653r c4653r) {
        long j = c4653r.f17721h;
        long j2 = -1;
        if (j != -1) {
            j2 = Math.min(j - this.f17613i, this.f17609e);
        }
        this.f17610f = this.f17605a.mo11970a((String) C2500p0.m18394i(c4653r.f17722i), c4653r.f17720g + this.f17613i, j2);
        OutputStream fileOutputStream = new FileOutputStream(this.f17610f);
        if (this.f17607c > 0) {
            C2470f0 c2470f0 = this.f17614j;
            if (c2470f0 == null) {
                this.f17614j = new C2470f0(fileOutputStream, this.f17607c);
            } else {
                c2470f0.m18562b(fileOutputStream);
            }
            fileOutputStream = this.f17614j;
        }
        this.f17611g = fileOutputStream;
        this.f17612h = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4613m
    /* renamed from: a */
    public void mo12093a(C4653r c4653r) {
        C2469f.m18567e(c4653r.f17722i);
        if (c4653r.f17721h == -1 && c4653r.m11931d(2)) {
            this.f17608d = null;
            return;
        }
        this.f17608d = c4653r;
        this.f17609e = c4653r.m11931d(4) ? this.f17606b : Long.MAX_VALUE;
        this.f17613i = 0L;
        try {
            m12091c(c4653r);
        } catch (IOException e) {
            throw new C4624a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4613m
    public void close() {
        if (this.f17608d == null) {
            return;
        }
        try {
            m12092b();
        } catch (IOException e) {
            throw new C4624a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4613m
    public void write(byte[] bArr, int i, int i2) {
        C4653r c4653r = this.f17608d;
        if (c4653r == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.f17612h == this.f17609e) {
                    m12092b();
                    m12091c(c4653r);
                }
                int min = (int) Math.min(i2 - i3, this.f17609e - this.f17612h);
                ((OutputStream) C2500p0.m18394i(this.f17611g)).write(bArr, i + i3, min);
                i3 += min;
                long j = min;
                this.f17612h += j;
                this.f17613i += j;
            } catch (IOException e) {
                throw new C4624a(e);
            }
        }
    }
}
