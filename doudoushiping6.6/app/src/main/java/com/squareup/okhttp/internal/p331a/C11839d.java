package com.squareup.okhttp.internal.p331a;

import com.alipay.sdk.util.C2794j;
import com.squareup.okhttp.C11826h;
import com.squareup.okhttp.C11827i;
import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.internal.AbstractC11883d;
import com.squareup.okhttp.internal.C11892i;
import java.io.IOException;
import java.io.OutputStream;
import java.net.CacheRequest;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.C20173c;
import okio.C20188o;
import okio.C20205x;

/* renamed from: com.squareup.okhttp.internal.a.d */
/* loaded from: classes5.dex */
public final class C11839d {

    /* renamed from: a */
    private static final int f40190a = 0;

    /* renamed from: b */
    private static final int f40191b = 1;

    /* renamed from: c */
    private static final int f40192c = 2;

    /* renamed from: d */
    private static final int f40193d = 3;

    /* renamed from: e */
    private static final int f40194e = 4;

    /* renamed from: f */
    private static final int f40195f = 5;

    /* renamed from: g */
    private static final int f40196g = 6;

    /* renamed from: h */
    private static final int f40197h = 0;

    /* renamed from: i */
    private static final int f40198i = 1;

    /* renamed from: j */
    private static final int f40199j = 2;

    /* renamed from: r */
    private static final String f40200r = "\r\n";

    /* renamed from: s */
    private static final byte[] f40201s = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: t */
    private static final byte[] f40202t = {48, 13, 10, 13, 10};

    /* renamed from: k */
    private final C11827i f40203k;

    /* renamed from: l */
    private final C11826h f40204l;

    /* renamed from: m */
    private final Socket f40205m;

    /* renamed from: n */
    private final AbstractC20178e f40206n;

    /* renamed from: o */
    private final AbstractC20177d f40207o;

    /* renamed from: p */
    private int f40208p = 0;

    /* renamed from: q */
    private int f40209q = 0;

    public C11839d(C11827i iVar, C11826h hVar, Socket socket) throws IOException {
        this.f40203k = iVar;
        this.f40204l = hVar;
        this.f40205m = socket;
        this.f40206n = C20188o.m7401a(C20188o.m7399b(socket));
        this.f40207o = C20188o.m7402a(C20188o.m7404a(socket));
    }

    /* renamed from: a */
    public void m32625a(int i, int i2) {
        if (i != 0) {
            this.f40206n.timeout().mo7306a(i, TimeUnit.MILLISECONDS);
        }
        if (i2 != 0) {
            this.f40207o.timeout().mo7306a(i2, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: a */
    public void m32626a() {
        this.f40209q = 1;
        if (this.f40208p == 0) {
            this.f40209q = 0;
            AbstractC11883d.f40381a.mo32006a(this.f40203k, this.f40204l);
        }
    }

    /* renamed from: b */
    public void m32613b() throws IOException {
        this.f40209q = 2;
        if (this.f40208p == 0) {
            this.f40208p = 6;
            this.f40204l.m32675e().close();
        }
    }

    /* renamed from: c */
    public boolean m32610c() {
        return this.f40208p == 6;
    }

    /* renamed from: a */
    public void m32618a(Object obj) throws IOException {
        AbstractC11883d.f40381a.mo32007a(this.f40204l, obj);
    }

    /* renamed from: d */
    public void m32608d() throws IOException {
        this.f40207o.flush();
    }

    /* renamed from: e */
    public long m32606e() {
        return this.f40206n.mo7351b().m7488a();
    }

    /* renamed from: f */
    public boolean m32604f() {
        try {
            int soTimeout = this.f40205m.getSoTimeout();
            this.f40205m.setSoTimeout(1);
            if (this.f40206n.mo7343f()) {
                this.f40205m.setSoTimeout(soTimeout);
                return false;
            }
            this.f40205m.setSoTimeout(soTimeout);
            return true;
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* renamed from: a */
    public void m32619a(C11942n nVar, String str) throws IOException {
        if (this.f40208p == 0) {
            this.f40207o.mo7384b(str).mo7384b("\r\n");
            for (int i = 0; i < nVar.m32080a(); i++) {
                this.f40207o.mo7384b(nVar.m32079a(i)).mo7384b(": ").mo7384b(nVar.m32074b(i)).mo7384b("\r\n");
            }
            this.f40207o.mo7384b("\r\n");
            this.f40208p = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f40208p);
    }

    /* renamed from: g */
    public C11958u.C11960a m32602g() throws IOException {
        C11860n a;
        C11958u.C11960a a2;
        int i = this.f40208p;
        if (i == 1 || i == 3) {
            do {
                a = C11860n.m32514a(this.f40206n.mo7326u());
                a2 = new C11958u.C11960a().m31913a(a.f40297c).m31914a(a.f40298d).m31906a(a.f40299e);
                C11942n.C11944a aVar = new C11942n.C11944a();
                m32620a(aVar);
                aVar.m32067a(C11853i.f40261d, a.f40297c.toString());
                a2.m31911a(aVar.m32070a());
            } while (a.f40298d == 100);
            this.f40208p = 4;
            return a2;
        }
        throw new IllegalStateException("state: " + this.f40208p);
    }

    /* renamed from: a */
    public void m32620a(C11942n.C11944a aVar) throws IOException {
        while (true) {
            String u = this.f40206n.mo7326u();
            if (u.length() != 0) {
                AbstractC11883d.f40381a.mo32005a(aVar, u);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public boolean m32614a(AbstractC20204w wVar, int i) {
        try {
            int soTimeout = this.f40205m.getSoTimeout();
            this.f40205m.setSoTimeout(i);
            boolean a = C11892i.m32354a(wVar, i);
            this.f40205m.setSoTimeout(soTimeout);
            return a;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: h */
    public AbstractC20203v m32601h() {
        if (this.f40208p == 1) {
            this.f40208p = 2;
            return new C11842b();
        }
        throw new IllegalStateException("state: " + this.f40208p);
    }

    /* renamed from: a */
    public AbstractC20203v m32624a(long j) {
        if (this.f40208p == 1) {
            this.f40208p = 2;
            return new C11844d(j);
        }
        throw new IllegalStateException("state: " + this.f40208p);
    }

    /* renamed from: a */
    public void m32621a(C11856k kVar) throws IOException {
        if (this.f40208p == 1) {
            this.f40208p = 3;
            kVar.m32535a(this.f40207o);
            return;
        }
        throw new IllegalStateException("state: " + this.f40208p);
    }

    /* renamed from: a */
    public AbstractC20204w m32616a(CacheRequest cacheRequest, long j) throws IOException {
        if (this.f40208p == 4) {
            this.f40208p = 5;
            return new C11845e(cacheRequest, j);
        }
        throw new IllegalStateException("state: " + this.f40208p);
    }

    /* renamed from: i */
    public void m32600i() throws IOException {
        m32616a((CacheRequest) null, 0L);
    }

    /* renamed from: a */
    public AbstractC20204w m32615a(CacheRequest cacheRequest, C11849f fVar) throws IOException {
        if (this.f40208p == 4) {
            this.f40208p = 5;
            return new C11843c(cacheRequest, fVar);
        }
        throw new IllegalStateException("state: " + this.f40208p);
    }

    /* renamed from: a */
    public AbstractC20204w m32617a(CacheRequest cacheRequest) throws IOException {
        if (this.f40208p == 4) {
            this.f40208p = 5;
            return new C11846f(cacheRequest);
        }
        throw new IllegalStateException("state: " + this.f40208p);
    }

    /* renamed from: com.squareup.okhttp.internal.a.d$d */
    /* loaded from: classes5.dex */
    private final class C11844d implements AbstractC20203v {

        /* renamed from: b */
        private boolean f40223b;

        /* renamed from: c */
        private long f40224c;

        private C11844d(long j) {
            this.f40224c = j;
        }

        @Override // okio.AbstractC20203v
        public C20205x timeout() {
            return C11839d.this.f40207o.timeout();
        }

        @Override // okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            if (!this.f40223b) {
                C11892i.m32367a(cVar.m7488a(), 0L, j);
                if (j <= this.f40224c) {
                    C11839d.this.f40207o.write(cVar, j);
                    this.f40224c -= j;
                    return;
                }
                throw new ProtocolException("expected " + this.f40224c + " bytes but received " + j);
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.AbstractC20203v, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f40223b) {
                C11839d.this.f40207o.flush();
            }
        }

        @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f40223b) {
                this.f40223b = true;
                if (this.f40224c <= 0) {
                    C11839d.this.f40208p = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }
    }

    /* renamed from: com.squareup.okhttp.internal.a.d$b */
    /* loaded from: classes5.dex */
    private final class C11842b implements AbstractC20203v {

        /* renamed from: b */
        private final byte[] f40215b;

        /* renamed from: c */
        private boolean f40216c;

        private C11842b() {
            this.f40215b = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 13, 10};
        }

        @Override // okio.AbstractC20203v
        public C20205x timeout() {
            return C11839d.this.f40207o.timeout();
        }

        @Override // okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            if (this.f40216c) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                m32594a(j);
                C11839d.this.f40207o.write(cVar, j);
                C11839d.this.f40207o.mo7384b("\r\n");
            }
        }

        @Override // okio.AbstractC20203v, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.f40216c) {
                C11839d.this.f40207o.flush();
            }
        }

        @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.f40216c) {
                this.f40216c = true;
                C11839d.this.f40207o.mo7378d(C11839d.f40202t);
                C11839d.this.f40208p = 3;
            }
        }

        /* renamed from: a */
        private void m32594a(long j) throws IOException {
            int i = 16;
            do {
                i--;
                this.f40215b[i] = C11839d.f40201s[(int) (15 & j)];
                j >>>= 4;
            } while (j != 0);
            AbstractC20177d dVar = C11839d.this.f40207o;
            byte[] bArr = this.f40215b;
            dVar.mo7379c(bArr, i, bArr.length - i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.internal.a.d$a */
    /* loaded from: classes5.dex */
    public class C11841a {

        /* renamed from: a */
        protected final OutputStream f40210a;

        /* renamed from: b */
        protected boolean f40211b;

        /* renamed from: d */
        private final CacheRequest f40213d;

        C11841a(CacheRequest cacheRequest) throws IOException {
            CacheRequest cacheRequest2 = null;
            OutputStream body = cacheRequest != null ? cacheRequest.getBody() : null;
            cacheRequest2 = body != null ? cacheRequest : cacheRequest2;
            this.f40210a = body;
            this.f40213d = cacheRequest2;
        }

        /* renamed from: a */
        protected final void m32596a(C20173c cVar, long j) throws IOException {
            OutputStream outputStream = this.f40210a;
            if (outputStream != null) {
                cVar.m7481a(outputStream, cVar.m7488a() - j, j);
            }
        }

        /* renamed from: a */
        protected final void m32595a(boolean z) throws IOException {
            if (C11839d.this.f40208p == 5) {
                if (this.f40213d != null) {
                    this.f40210a.close();
                }
                C11839d.this.f40208p = 0;
                if (z && C11839d.this.f40209q == 1) {
                    C11839d.this.f40209q = 0;
                    AbstractC11883d.f40381a.mo32006a(C11839d.this.f40203k, C11839d.this.f40204l);
                } else if (C11839d.this.f40209q == 2) {
                    C11839d.this.f40208p = 6;
                    C11839d.this.f40204l.m32675e().close();
                }
            } else {
                throw new IllegalStateException("state: " + C11839d.this.f40208p);
            }
        }

        /* renamed from: a */
        protected final void m32597a() {
            CacheRequest cacheRequest = this.f40213d;
            if (cacheRequest != null) {
                cacheRequest.abort();
            }
            C11892i.m32358a(C11839d.this.f40204l.m32675e());
            C11839d.this.f40208p = 6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.internal.a.d$e */
    /* loaded from: classes5.dex */
    public class C11845e extends C11841a implements AbstractC20204w {

        /* renamed from: e */
        private long f40226e;

        public C11845e(CacheRequest cacheRequest, long j) throws IOException {
            super(cacheRequest);
            this.f40226e = j;
            if (this.f40226e == 0) {
                m32595a(true);
            }
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f40211b) {
                throw new IllegalStateException("closed");
            } else if (this.f40226e == 0) {
                return -1L;
            } else {
                long b = C11839d.this.f40206n.mo345b(cVar, Math.min(this.f40226e, j));
                if (b != -1) {
                    this.f40226e -= b;
                    m32596a(cVar, b);
                    if (this.f40226e == 0) {
                        m32595a(true);
                    }
                    return b;
                }
                m32597a();
                throw new ProtocolException("unexpected end of stream");
            }
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return C11839d.this.f40206n.timeout();
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f40211b) {
                if (this.f40226e != 0 && !C11839d.this.m32614a(this, 100)) {
                    m32597a();
                }
                this.f40211b = true;
            }
        }
    }

    /* renamed from: com.squareup.okhttp.internal.a.d$c */
    /* loaded from: classes5.dex */
    private class C11843c extends C11841a implements AbstractC20204w {

        /* renamed from: e */
        private static final int f40217e = -1;

        /* renamed from: f */
        private int f40219f = -1;

        /* renamed from: g */
        private boolean f40220g = true;

        /* renamed from: h */
        private final C11849f f40221h;

        C11843c(CacheRequest cacheRequest, C11849f fVar) throws IOException {
            super(cacheRequest);
            this.f40221h = fVar;
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f40211b) {
                throw new IllegalStateException("closed");
            } else if (!this.f40220g) {
                return -1L;
            } else {
                int i = this.f40219f;
                if (i == 0 || i == -1) {
                    m32593b();
                    if (!this.f40220g) {
                        return -1L;
                    }
                }
                long b = C11839d.this.f40206n.mo345b(cVar, Math.min(j, this.f40219f));
                if (b != -1) {
                    this.f40219f = (int) (this.f40219f - b);
                    m32596a(cVar, b);
                    return b;
                }
                m32597a();
                throw new IOException("unexpected end of stream");
            }
        }

        /* renamed from: b */
        private void m32593b() throws IOException {
            if (this.f40219f != -1) {
                C11839d.this.f40206n.mo7326u();
            }
            String u = C11839d.this.f40206n.mo7326u();
            int indexOf = u.indexOf(C2794j.f5764b);
            if (indexOf != -1) {
                u = u.substring(0, indexOf);
            }
            try {
                this.f40219f = Integer.parseInt(u.trim(), 16);
                if (this.f40219f == 0) {
                    this.f40220g = false;
                    C11942n.C11944a aVar = new C11942n.C11944a();
                    C11839d.this.m32620a(aVar);
                    this.f40221h.m32587a(aVar.m32070a());
                    m32595a(true);
                }
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Expected a hex chunk size but was " + u);
            }
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return C11839d.this.f40206n.timeout();
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f40211b) {
                if (this.f40220g && !C11839d.this.m32614a(this, 100)) {
                    m32597a();
                }
                this.f40211b = true;
            }
        }
    }

    /* renamed from: com.squareup.okhttp.internal.a.d$f */
    /* loaded from: classes5.dex */
    class C11846f extends C11841a implements AbstractC20204w {

        /* renamed from: e */
        private boolean f40228e;

        C11846f(CacheRequest cacheRequest) throws IOException {
            super(cacheRequest);
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f40211b) {
                throw new IllegalStateException("closed");
            } else if (this.f40228e) {
                return -1L;
            } else {
                long b = C11839d.this.f40206n.mo345b(cVar, j);
                if (b == -1) {
                    this.f40228e = true;
                    m32595a(false);
                    return -1L;
                }
                m32596a(cVar, b);
                return b;
            }
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return C11839d.this.f40206n.timeout();
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f40211b) {
                if (!this.f40228e) {
                    m32597a();
                }
                this.f40211b = true;
            }
        }
    }
}
