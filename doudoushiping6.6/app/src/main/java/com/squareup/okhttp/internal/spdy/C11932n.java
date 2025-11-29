package com.squareup.okhttp.internal.spdy;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;
import okio.AbstractC20178e;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.C20167a;
import okio.C20173c;
import okio.C20205x;

/* renamed from: com.squareup.okhttp.internal.spdy.n */
/* loaded from: classes5.dex */
public final class C11932n {

    /* renamed from: d */
    static final /* synthetic */ boolean f40601d = !C11932n.class.desiredAssertionStatus();

    /* renamed from: b */
    long f40603b;

    /* renamed from: c */
    final C11934a f40604c;

    /* renamed from: e */
    private final int f40605e;

    /* renamed from: f */
    private final C11920m f40606f;

    /* renamed from: h */
    private final List<C11897c> f40608h;

    /* renamed from: i */
    private List<C11897c> f40609i;

    /* renamed from: j */
    private final C11935b f40610j;

    /* renamed from: a */
    long f40602a = 0;

    /* renamed from: g */
    private long f40607g = 0;

    /* renamed from: k */
    private final C11936c f40611k = new C11936c();

    /* renamed from: l */
    private final C11936c f40612l = new C11936c();

    /* renamed from: m */
    private ErrorCode f40613m = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C11932n(int i, C11920m mVar, boolean z, boolean z2, List<C11897c> list) {
        if (mVar == null) {
            throw new NullPointerException("connection == null");
        } else if (list != null) {
            this.f40605e = i;
            this.f40606f = mVar;
            this.f40603b = mVar.f40546f.m32250j(65536);
            this.f40610j = new C11935b(mVar.f40545e.m32250j(65536));
            this.f40604c = new C11934a();
            this.f40610j.f40624g = z2;
            this.f40604c.f40617d = z;
            this.f40608h = list;
        } else {
            throw new NullPointerException("requestHeaders == null");
        }
    }

    /* renamed from: a */
    public int m32145a() {
        return this.f40605e;
    }

    /* renamed from: b */
    public synchronized boolean m32138b() {
        if (this.f40613m != null) {
            return false;
        }
        if ((this.f40610j.f40624g || this.f40610j.f40623f) && (this.f40604c.f40617d || this.f40604c.f40616c)) {
            if (this.f40609i != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public boolean m32135c() {
        return this.f40606f.f40542b == ((this.f40605e & 1) == 1);
    }

    /* renamed from: d */
    public C11920m m32132d() {
        return this.f40606f;
    }

    /* renamed from: e */
    public List<C11897c> m32129e() {
        return this.f40608h;
    }

    /* renamed from: f */
    public synchronized List<C11897c> m32127f() throws IOException {
        this.f40611k.m7501c();
        while (this.f40609i == null && this.f40613m == null) {
            m32115o();
        }
        this.f40611k.m32105b();
        if (this.f40609i != null) {
        } else {
            throw new IOException("stream was reset: " + this.f40613m);
        }
        return this.f40609i;
    }

    /* renamed from: g */
    public synchronized ErrorCode m32125g() {
        return this.f40613m;
    }

    /* renamed from: a */
    public void m32140a(List<C11897c> list, boolean z) throws IOException {
        if (f40601d || !Thread.holdsLock(this)) {
            boolean z2 = false;
            synchronized (this) {
                try {
                    if (list == null) {
                        throw new NullPointerException("responseHeaders == null");
                    } else if (this.f40609i == null) {
                        this.f40609i = list;
                        if (!z) {
                            this.f40604c.f40617d = true;
                            z2 = true;
                        }
                    } else {
                        throw new IllegalStateException("reply already sent");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f40606f.m32211a(this.f40605e, z2, list);
            if (z2) {
                this.f40606f.m32175f();
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: h */
    public C20205x m32123h() {
        return this.f40611k;
    }

    /* renamed from: i */
    public C20205x m32121i() {
        return this.f40612l;
    }

    /* renamed from: j */
    public AbstractC20204w m32120j() {
        return this.f40610j;
    }

    /* renamed from: k */
    public AbstractC20203v m32119k() {
        synchronized (this) {
            if (this.f40609i == null && !m32135c()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f40604c;
    }

    /* renamed from: a */
    public void m32143a(ErrorCode errorCode) throws IOException {
        if (m32131d(errorCode)) {
            this.f40606f.m32192b(this.f40605e, errorCode);
        }
    }

    /* renamed from: b */
    public void m32137b(ErrorCode errorCode) {
        if (m32131d(errorCode)) {
            this.f40606f.m32216a(this.f40605e, errorCode);
        }
    }

    /* renamed from: d */
    private boolean m32131d(ErrorCode errorCode) {
        if (f40601d || !Thread.holdsLock(this)) {
            synchronized (this) {
                if (this.f40613m != null) {
                    return false;
                }
                if (this.f40610j.f40624g && this.f40604c.f40617d) {
                    return false;
                }
                this.f40613m = errorCode;
                notifyAll();
                this.f40606f.m32193b(this.f40605e);
                return true;
            }
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32141a(List<C11897c> list, HeadersMode headersMode) {
        if (f40601d || !Thread.holdsLock(this)) {
            ErrorCode errorCode = null;
            boolean z = true;
            synchronized (this) {
                if (this.f40609i == null) {
                    if (headersMode.failIfHeadersAbsent()) {
                        errorCode = ErrorCode.PROTOCOL_ERROR;
                    } else {
                        this.f40609i = list;
                        z = m32138b();
                        notifyAll();
                    }
                } else if (headersMode.failIfHeadersPresent()) {
                    errorCode = ErrorCode.STREAM_IN_USE;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.f40609i);
                    arrayList.addAll(list);
                    this.f40609i = arrayList;
                }
            }
            if (errorCode != null) {
                m32137b(errorCode);
            } else if (!z) {
                this.f40606f.m32193b(this.f40605e);
            }
        } else {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32139a(AbstractC20178e eVar, int i) throws IOException {
        if (f40601d || !Thread.holdsLock(this)) {
            this.f40610j.m32108a(eVar, i);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m32118l() {
        boolean b;
        if (f40601d || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f40610j.f40624g = true;
                b = m32138b();
                notifyAll();
            }
            if (!b) {
                this.f40606f.m32193b(this.f40605e);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized void m32134c(ErrorCode errorCode) {
        if (this.f40613m == null) {
            this.f40613m = errorCode;
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.internal.spdy.n$b */
    /* loaded from: classes5.dex */
    public final class C11935b implements AbstractC20204w {

        /* renamed from: a */
        static final /* synthetic */ boolean f40618a = !C11932n.class.desiredAssertionStatus();

        /* renamed from: c */
        private final C20173c f40620c;

        /* renamed from: d */
        private final C20173c f40621d;

        /* renamed from: e */
        private final long f40622e;

        /* renamed from: f */
        private boolean f40623f;

        /* renamed from: g */
        private boolean f40624g;

        private C11935b(long j) {
            this.f40620c = new C20173c();
            this.f40621d = new C20173c();
            this.f40622e = j;
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            if (j >= 0) {
                synchronized (C11932n.this) {
                    m32111a();
                    m32107b();
                    if (this.f40621d.m7488a() == 0) {
                        return -1L;
                    }
                    long b = this.f40621d.mo345b(cVar, Math.min(j, this.f40621d.m7488a()));
                    C11932n.this.f40602a += b;
                    if (C11932n.this.f40602a >= C11932n.this.f40606f.f40545e.m32250j(65536) / 2) {
                        C11932n.this.f40606f.m32217a(C11932n.this.f40605e, C11932n.this.f40602a);
                        C11932n.this.f40602a = 0L;
                    }
                    synchronized (C11932n.this.f40606f) {
                        C11932n.this.f40606f.f40543c += b;
                        if (C11932n.this.f40606f.f40543c >= C11932n.this.f40606f.f40545e.m32250j(65536) / 2) {
                            C11932n.this.f40606f.m32217a(0, C11932n.this.f40606f.f40543c);
                            C11932n.this.f40606f.f40543c = 0L;
                        }
                    }
                    return b;
                }
            }
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }

        /* renamed from: a */
        private void m32111a() throws IOException {
            C11932n.this.f40611k.m7501c();
            while (this.f40621d.m7488a() == 0 && !this.f40624g && !this.f40623f && C11932n.this.f40613m == null) {
                try {
                    C11932n.this.m32115o();
                } finally {
                    C11932n.this.f40611k.m32105b();
                }
            }
        }

        /* renamed from: a */
        void m32108a(AbstractC20178e eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            if (f40618a || !Thread.holdsLock(C11932n.this)) {
                while (j > 0) {
                    synchronized (C11932n.this) {
                        z = this.f40624g;
                        z2 = true;
                        z3 = this.f40621d.m7488a() + j > this.f40622e;
                    }
                    if (z3) {
                        eVar.mo7338i(j);
                        C11932n.this.m32137b(ErrorCode.FLOW_CONTROL_ERROR);
                        return;
                    } else if (z) {
                        eVar.mo7338i(j);
                        return;
                    } else {
                        long b = eVar.mo345b(this.f40620c, j);
                        if (b != -1) {
                            j -= b;
                            synchronized (C11932n.this) {
                                if (this.f40621d.m7488a() != 0) {
                                    z2 = false;
                                }
                                this.f40621d.mo7386a((AbstractC20204w) this.f40620c);
                                if (z2) {
                                    C11932n.this.notifyAll();
                                }
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                }
                return;
            }
            throw new AssertionError();
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return C11932n.this.f40611k;
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (C11932n.this) {
                this.f40623f = true;
                this.f40621d.m7447x();
                C11932n.this.notifyAll();
            }
            C11932n.this.m32117m();
        }

        /* renamed from: b */
        private void m32107b() throws IOException {
            if (this.f40623f) {
                throw new IOException("stream closed");
            } else if (C11932n.this.f40613m != null) {
                throw new IOException("stream was reset: " + C11932n.this.f40613m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m32117m() throws IOException {
        boolean z;
        boolean b;
        if (f40601d || !Thread.holdsLock(this)) {
            synchronized (this) {
                z = !this.f40610j.f40624g && this.f40610j.f40623f && (this.f40604c.f40617d || this.f40604c.f40616c);
                b = m32138b();
            }
            if (z) {
                m32143a(ErrorCode.CANCEL);
            } else if (!b) {
                this.f40606f.m32193b(this.f40605e);
            }
        } else {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.squareup.okhttp.internal.spdy.n$a */
    /* loaded from: classes5.dex */
    public final class C11934a implements AbstractC20203v {

        /* renamed from: a */
        static final /* synthetic */ boolean f40614a = !C11932n.class.desiredAssertionStatus();

        /* renamed from: c */
        private boolean f40616c;

        /* renamed from: d */
        private boolean f40617d;

        C11934a() {
        }

        @Override // okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            long min;
            if (f40614a || !Thread.holdsLock(C11932n.this)) {
                while (j > 0) {
                    synchronized (C11932n.this) {
                        C11932n.this.f40612l.m7501c();
                        while (C11932n.this.f40603b <= 0 && !this.f40617d && !this.f40616c && C11932n.this.f40613m == null) {
                            C11932n.this.m32115o();
                        }
                        C11932n.this.f40612l.m32105b();
                        C11932n.this.m32116n();
                        min = Math.min(C11932n.this.f40603b, j);
                        C11932n.this.f40603b -= min;
                    }
                    j -= min;
                    C11932n.this.f40606f.m32210a(C11932n.this.f40605e, false, cVar, min);
                }
                return;
            }
            throw new AssertionError();
        }

        @Override // okio.AbstractC20203v, java.io.Flushable
        public void flush() throws IOException {
            if (f40614a || !Thread.holdsLock(C11932n.this)) {
                synchronized (C11932n.this) {
                    C11932n.this.m32116n();
                }
                C11932n.this.f40606f.m32175f();
                return;
            }
            throw new AssertionError();
        }

        @Override // okio.AbstractC20203v
        public C20205x timeout() {
            return C11932n.this.f40612l;
        }

        @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (f40614a || !Thread.holdsLock(C11932n.this)) {
                synchronized (C11932n.this) {
                    if (!this.f40616c) {
                        if (!C11932n.this.f40604c.f40617d) {
                            C11932n.this.f40606f.m32210a(C11932n.this.f40605e, true, (C20173c) null, 0L);
                        }
                        synchronized (C11932n.this) {
                            this.f40616c = true;
                        }
                        C11932n.this.f40606f.m32175f();
                        C11932n.this.m32117m();
                        return;
                    }
                    return;
                }
            }
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32144a(long j) {
        this.f40603b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m32116n() throws IOException {
        if (this.f40604c.f40616c) {
            throw new IOException("stream closed");
        } else if (this.f40604c.f40617d) {
            throw new IOException("stream finished");
        } else if (this.f40613m != null) {
            throw new IOException("stream was reset: " + this.f40613m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m32115o() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.squareup.okhttp.internal.spdy.n$c */
    /* loaded from: classes5.dex */
    public class C11936c extends C20167a {
        C11936c() {
        }

        @Override // okio.C20167a
        /* renamed from: a */
        protected void mo7395a() {
            C11932n.this.m32137b(ErrorCode.CANCEL);
        }

        /* renamed from: b */
        public void m32105b() throws InterruptedIOException {
            if (m7509C_()) {
                throw new InterruptedIOException("timeout");
            }
        }
    }
}
