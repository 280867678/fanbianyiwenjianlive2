package okhttp3.internal.p530e;

import android.support.p019v4.media.session.PlaybackStateCompat;
import com.alipay.sdk.util.C2794j;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19979ae;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.C20156v;
import okhttp3.C20164z;
import okhttp3.internal.AbstractC20008a;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20034c;
import okhttp3.internal.connection.C20039f;
import okhttp3.internal.p529d.AbstractC20045c;
import okhttp3.internal.p529d.C20048e;
import okhttp3.internal.p529d.C20051h;
import okhttp3.internal.p529d.C20052i;
import okhttp3.internal.p529d.C20054k;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.C20173c;
import okio.C20182i;
import okio.C20188o;
import okio.C20205x;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* renamed from: okhttp3.internal.e.a */
/* loaded from: classes3.dex */
public final class C20056a implements AbstractC20045c {

    /* renamed from: g */
    private static final int f61802g = 0;

    /* renamed from: h */
    private static final int f61803h = 1;

    /* renamed from: i */
    private static final int f61804i = 2;

    /* renamed from: j */
    private static final int f61805j = 3;

    /* renamed from: k */
    private static final int f61806k = 4;

    /* renamed from: l */
    private static final int f61807l = 5;

    /* renamed from: m */
    private static final int f61808m = 6;

    /* renamed from: n */
    private static final int f61809n = 262144;

    /* renamed from: b */
    final C20164z f61810b;

    /* renamed from: c */
    final C20039f f61811c;

    /* renamed from: d */
    final AbstractC20178e f61812d;

    /* renamed from: e */
    final AbstractC20177d f61813e;

    /* renamed from: f */
    int f61814f = 0;

    /* renamed from: o */
    private long f61815o = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    public C20056a(C20164z zVar, C20039f fVar, AbstractC20178e eVar, AbstractC20177d dVar) {
        this.f61810b = zVar;
        this.f61811c = fVar;
        this.f61812d = eVar;
        this.f61813e = dVar;
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public AbstractC20203v mo8095a(C19971ab abVar, long j) {
        if (C20551j.f63427b.equalsIgnoreCase(abVar.m8570a(C20552k.f63617g))) {
            return m8182f();
        }
        if (j != -1) {
            return m8189a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: c */
    public void mo8089c() {
        C20034c c = this.f61811c.m8247c();
        if (c != null) {
            c.m8275e();
        }
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public void mo8096a(C19971ab abVar) throws IOException {
        m8188a(abVar.m8567c(), C20052i.m8204a(abVar, this.f61811c.m8247c().mo7875a().m8493b().type()));
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public AbstractC19979ae mo8094a(C19977ad adVar) throws IOException {
        this.f61811c.f61752c.m7770f(this.f61811c.f61751b);
        String b = adVar.m8537b("Content-Type");
        if (!C20048e.m8215d(adVar)) {
            return new C20051h(b, 0L, C20188o.m7401a(m8185b(0L)));
        }
        if (C20551j.f63427b.equalsIgnoreCase(adVar.m8537b(C20552k.f63617g))) {
            return new C20051h(b, -1L, C20188o.m7401a(m8187a(adVar.m8542a().m8572a())));
        }
        long a = C20048e.m8230a(adVar);
        if (a != -1) {
            return new C20051h(b, a, C20188o.m7401a(m8185b(a)));
        }
        return new C20051h(b, -1L, C20188o.m7401a(m8181g()));
    }

    /* renamed from: d */
    public boolean m8184d() {
        return this.f61814f == 6;
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public void mo8097a() throws IOException {
        this.f61813e.flush();
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: b */
    public void mo8091b() throws IOException {
        this.f61813e.flush();
    }

    /* renamed from: a */
    public void m8188a(C20154u uVar, String str) throws IOException {
        if (this.f61814f == 0) {
            this.f61813e.mo7384b(str).mo7384b("\r\n");
            int a = uVar.m7750a();
            for (int i = 0; i < a; i++) {
                this.f61813e.mo7384b(uVar.m7749a(i)).mo7384b(": ").mo7384b(uVar.m7742b(i)).mo7384b("\r\n");
            }
            this.f61813e.mo7384b("\r\n");
            this.f61814f = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f61814f);
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public C19977ad.C19978a mo8092a(boolean z) throws IOException {
        int i = this.f61814f;
        if (i == 1 || i == 3) {
            try {
                C20054k a = C20054k.m8191a(m8180h());
                C19977ad.C19978a a2 = new C19977ad.C19978a().m8515a(a.f61799d).m8520a(a.f61800e).m8518a(a.f61801f).m8510a(m8183e());
                if (z && a.f61800e == 100) {
                    return null;
                }
                if (a.f61800e == 100) {
                    this.f61814f = 3;
                    return a2;
                }
                this.f61814f = 4;
                return a2;
            } catch (EOFException e) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f61811c);
                iOException.initCause(e);
                throw iOException;
            }
        } else {
            throw new IllegalStateException("state: " + this.f61814f);
        }
    }

    /* renamed from: h */
    private String m8180h() throws IOException {
        String f = this.f61812d.mo7342f(this.f61815o);
        this.f61815o -= f.length();
        return f;
    }

    /* renamed from: e */
    public C20154u m8183e() throws IOException {
        C20154u.C20155a aVar = new C20154u.C20155a();
        while (true) {
            String h = m8180h();
            if (h.length() == 0) {
                return aVar.m7735a();
            }
            AbstractC20008a.f61594a.mo7559a(aVar, h);
        }
    }

    /* renamed from: f */
    public AbstractC20203v m8182f() {
        if (this.f61814f == 1) {
            this.f61814f = 2;
            return new C20059b();
        }
        throw new IllegalStateException("state: " + this.f61814f);
    }

    /* renamed from: a */
    public AbstractC20203v m8189a(long j) {
        if (this.f61814f == 1) {
            this.f61814f = 2;
            return new C20061d(j);
        }
        throw new IllegalStateException("state: " + this.f61814f);
    }

    /* renamed from: b */
    public AbstractC20204w m8185b(long j) throws IOException {
        if (this.f61814f == 4) {
            this.f61814f = 5;
            return new C20062e(j);
        }
        throw new IllegalStateException("state: " + this.f61814f);
    }

    /* renamed from: a */
    public AbstractC20204w m8187a(C20156v vVar) throws IOException {
        if (this.f61814f == 4) {
            this.f61814f = 5;
            return new C20060c(vVar);
        }
        throw new IllegalStateException("state: " + this.f61814f);
    }

    /* renamed from: g */
    public AbstractC20204w m8181g() throws IOException {
        if (this.f61814f == 4) {
            C20039f fVar = this.f61811c;
            if (fVar != null) {
                this.f61814f = 5;
                fVar.m8245e();
                return new C20063f();
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        throw new IllegalStateException("state: " + this.f61814f);
    }

    /* renamed from: a */
    void m8186a(C20182i iVar) {
        C20205x a = iVar.m7437a();
        iVar.m7436a(C20205x.f62472c);
        a.mo7308f();
        a.mo7312F_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.e.a$d */
    /* loaded from: classes.dex */
    public final class C20061d implements AbstractC20203v {

        /* renamed from: b */
        private final C20182i f61829b;

        /* renamed from: c */
        private boolean f61830c;

        /* renamed from: d */
        private long f61831d;

        C20061d(long j) {
            this.f61829b = new C20182i(C20056a.this.f61813e.timeout());
            this.f61831d = j;
        }

        @Override // okio.AbstractC20203v
        public C20205x timeout() {
            return this.f61829b;
        }

        @Override // okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            if (!this.f61830c) {
                C20026c.m8337a(cVar.m7488a(), 0L, j);
                if (j <= this.f61831d) {
                    C20056a.this.f61813e.write(cVar, j);
                    this.f61831d -= j;
                    return;
                }
                throw new ProtocolException("expected " + this.f61831d + " bytes but received " + j);
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.AbstractC20203v, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f61830c) {
                C20056a.this.f61813e.flush();
            }
        }

        @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f61830c) {
                this.f61830c = true;
                if (this.f61831d <= 0) {
                    C20056a.this.m8186a(this.f61829b);
                    C20056a.this.f61814f = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.e.a$b */
    /* loaded from: classes.dex */
    public final class C20059b implements AbstractC20203v {

        /* renamed from: b */
        private final C20182i f61821b;

        /* renamed from: c */
        private boolean f61822c;

        C20059b() {
            this.f61821b = new C20182i(C20056a.this.f61813e.timeout());
        }

        @Override // okio.AbstractC20203v
        public C20205x timeout() {
            return this.f61821b;
        }

        @Override // okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            if (this.f61822c) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                C20056a.this.f61813e.mo7369n(j);
                C20056a.this.f61813e.mo7384b("\r\n");
                C20056a.this.f61813e.write(cVar, j);
                C20056a.this.f61813e.mo7384b("\r\n");
            }
        }

        @Override // okio.AbstractC20203v, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.f61822c) {
                C20056a.this.f61813e.flush();
            }
        }

        @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.f61822c) {
                this.f61822c = true;
                C20056a.this.f61813e.mo7384b("0\r\n\r\n");
                C20056a.this.m8186a(this.f61821b);
                C20056a.this.f61814f = 3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.e.a$a */
    /* loaded from: classes.dex */
    public abstract class AbstractC20058a implements AbstractC20204w {

        /* renamed from: a */
        protected final C20182i f61816a;

        /* renamed from: b */
        protected boolean f61817b;

        /* renamed from: c */
        protected long f61818c;

        private AbstractC20058a() {
            this.f61816a = new C20182i(C20056a.this.f61812d.timeout());
            this.f61818c = 0L;
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return this.f61816a;
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            try {
                long b = C20056a.this.f61812d.mo345b(cVar, j);
                if (b > 0) {
                    this.f61818c += b;
                }
                return b;
            } catch (IOException e) {
                m8179a(false, e);
                throw e;
            }
        }

        /* renamed from: a */
        protected final void m8179a(boolean z, IOException iOException) throws IOException {
            if (C20056a.this.f61814f != 6) {
                if (C20056a.this.f61814f == 5) {
                    C20056a.this.m8186a(this.f61816a);
                    C20056a aVar = C20056a.this;
                    aVar.f61814f = 6;
                    if (aVar.f61811c != null) {
                        C20056a.this.f61811c.m8251a(!z, C20056a.this, this.f61818c, iOException);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + C20056a.this.f61814f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.e.a$e */
    /* loaded from: classes.dex */
    public class C20062e extends AbstractC20058a {

        /* renamed from: f */
        private long f61833f;

        C20062e(long j) throws IOException {
            super();
            this.f61833f = j;
            if (this.f61833f == 0) {
                m8179a(true, null);
            }
        }

        @Override // okhttp3.internal.p530e.C20056a.AbstractC20058a, okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (!this.f61817b) {
                long j2 = this.f61833f;
                if (j2 == 0) {
                    return -1L;
                }
                long b = super.mo345b(cVar, Math.min(j2, j));
                if (b != -1) {
                    this.f61833f -= b;
                    if (this.f61833f == 0) {
                        m8179a(true, null);
                    }
                    return b;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m8179a(false, protocolException);
                throw protocolException;
            } else {
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f61817b) {
                if (this.f61833f != 0 && !C20026c.m8315a(this, 100, TimeUnit.MILLISECONDS)) {
                    m8179a(false, null);
                }
                this.f61817b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.e.a$c */
    /* loaded from: classes.dex */
    public class C20060c extends AbstractC20058a {

        /* renamed from: f */
        private static final long f61823f = -1;

        /* renamed from: g */
        private final C20156v f61825g;

        /* renamed from: h */
        private long f61826h = -1;

        /* renamed from: i */
        private boolean f61827i = true;

        C20060c(C20156v vVar) {
            super();
            this.f61825g = vVar;
        }

        @Override // okhttp3.internal.p530e.C20056a.AbstractC20058a, okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f61817b) {
                throw new IllegalStateException("closed");
            } else if (!this.f61827i) {
                return -1L;
            } else {
                long j2 = this.f61826h;
                if (j2 == 0 || j2 == -1) {
                    m8178a();
                    if (!this.f61827i) {
                        return -1L;
                    }
                }
                long b = super.mo345b(cVar, Math.min(j, this.f61826h));
                if (b != -1) {
                    this.f61826h -= b;
                    return b;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m8179a(false, protocolException);
                throw protocolException;
            }
        }

        /* renamed from: a */
        private void m8178a() throws IOException {
            if (this.f61826h != -1) {
                C20056a.this.f61812d.mo7326u();
            }
            try {
                this.f61826h = C20056a.this.f61812d.mo7330q();
                String trim = C20056a.this.f61812d.mo7326u().trim();
                if (this.f61826h < 0 || (!trim.isEmpty() && !trim.startsWith(C2794j.f5764b))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f61826h + trim + "\"");
                } else if (this.f61826h == 0) {
                    this.f61827i = false;
                    C20048e.m8228a(C20056a.this.f61810b.m7588h(), this.f61825g, C20056a.this.m8183e());
                    m8179a(true, null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f61817b) {
                if (this.f61827i && !C20026c.m8315a(this, 100, TimeUnit.MILLISECONDS)) {
                    m8179a(false, null);
                }
                this.f61817b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.e.a$f */
    /* loaded from: classes.dex */
    public class C20063f extends AbstractC20058a {

        /* renamed from: f */
        private boolean f61835f;

        C20063f() {
            super();
        }

        @Override // okhttp3.internal.p530e.C20056a.AbstractC20058a, okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f61817b) {
                throw new IllegalStateException("closed");
            } else if (this.f61835f) {
                return -1L;
            } else {
                long b = super.mo345b(cVar, j);
                if (b != -1) {
                    return b;
                }
                this.f61835f = true;
                m8179a(true, null);
                return -1L;
            }
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f61817b) {
                if (!this.f61835f) {
                    m8179a(false, null);
                }
                this.f61817b = true;
            }
        }
    }
}
