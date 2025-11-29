package okhttp3.logging;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC20132j;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.C20160x;
import okhttp3.Protocol;
import okhttp3.internal.p529d.C20048e;
import okhttp3.internal.p532g.C20075f;
import okio.AbstractC20178e;
import okio.C20173c;

/* loaded from: classes.dex */
public final class HttpLoggingInterceptor implements AbstractC20158w {

    /* renamed from: a */
    private static final Charset f62212a = Charset.forName("UTF-8");

    /* renamed from: b */
    private final AbstractC20137a f62213b;

    /* renamed from: c */
    private volatile Level f62214c;

    /* loaded from: classes.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* renamed from: okhttp3.logging.HttpLoggingInterceptor$a */
    /* loaded from: classes.dex */
    public interface AbstractC20137a {

        /* renamed from: a */
        public static final AbstractC20137a f62216a = new AbstractC20137a() { // from class: okhttp3.logging.HttpLoggingInterceptor.a.1
            @Override // okhttp3.logging.HttpLoggingInterceptor.AbstractC20137a
            /* renamed from: a */
            public void mo7843a(String str) {
                C20075f.m8134c().mo8150a(4, str, (Throwable) null);
            }
        };

        /* renamed from: a */
        void mo7843a(String str);
    }

    public HttpLoggingInterceptor() {
        this(AbstractC20137a.f62216a);
    }

    public HttpLoggingInterceptor(AbstractC20137a aVar) {
        this.f62214c = Level.NONE;
        this.f62213b = aVar;
    }

    /* renamed from: a */
    public HttpLoggingInterceptor m7846a(Level level) {
        if (level != null) {
            this.f62214c = level;
            return this;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    /* renamed from: a */
    public Level m7847a() {
        return this.f62214c;
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        boolean z;
        C20154u g;
        boolean z2;
        Level level = this.f62214c;
        C19971ab a = aVar.mo7636a();
        if (level == Level.NONE) {
            return aVar.mo7634a(a);
        }
        boolean z3 = true;
        boolean z4 = level == Level.BODY;
        boolean z5 = z4 || level == Level.HEADERS;
        AbstractC19973ac d = a.m8566d();
        if (d == null) {
            z3 = false;
        }
        AbstractC20132j b = aVar.mo7633b();
        String str = "--> " + a.m8569b() + ' ' + a.m8572a() + ' ' + (b != null ? b.mo7872d() : Protocol.HTTP_1_1);
        if (!z5 && z3) {
            str = str + " (" + d.contentLength() + "-byte body)";
        }
        this.f62213b.mo7843a(str);
        if (z5) {
            if (z3) {
                if (d.contentType() != null) {
                    this.f62213b.mo7843a("Content-Type: " + d.contentType());
                }
                if (d.contentLength() != -1) {
                    this.f62213b.mo7843a("Content-Length: " + d.contentLength());
                }
            }
            C20154u c = a.m8567c();
            int a2 = c.m7750a();
            int i = 0;
            while (i < a2) {
                String a3 = c.m7749a(i);
                a2 = a2;
                if ("Content-Type".equalsIgnoreCase(a3) || "Content-Length".equalsIgnoreCase(a3)) {
                    z2 = z5;
                } else {
                    z2 = z5;
                    this.f62213b.mo7843a(a3 + ": " + c.m7742b(i));
                }
                i++;
                z5 = z2;
            }
            z = z5;
            if (!z4 || !z3) {
                this.f62213b.mo7843a("--> END " + a.m8569b());
            } else if (m7845a(a.m8567c())) {
                this.f62213b.mo7843a("--> END " + a.m8569b() + " (encoded body omitted)");
            } else {
                C20173c cVar = new C20173c();
                d.writeTo(cVar);
                Charset charset = f62212a;
                C20160x contentType = d.contentType();
                if (contentType != null) {
                    charset = contentType.m7624a(f62212a);
                }
                this.f62213b.mo7843a("");
                if (m7844a(cVar)) {
                    this.f62213b.mo7843a(cVar.mo7358a(charset));
                    this.f62213b.mo7843a("--> END " + a.m8569b() + " (" + d.contentLength() + "-byte body)");
                } else {
                    this.f62213b.mo7843a("--> END " + a.m8569b() + " (binary " + d.contentLength() + "-byte body omitted)");
                }
            }
        } else {
            z = z5;
        }
        long nanoTime = System.nanoTime();
        try {
            C19977ad a4 = aVar.mo7634a(a);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            AbstractC19979ae h = a4.m8531h();
            long b2 = h.mo343b();
            String str2 = b2 != -1 ? b2 + "-byte" : "unknown-length";
            AbstractC20137a aVar2 = this.f62213b;
            StringBuilder sb = new StringBuilder();
            sb.append("<-- ");
            sb.append(a4.m8536c());
            sb.append(' ');
            sb.append(a4.m8534e());
            sb.append(' ');
            sb.append(a4.m8542a().m8572a());
            sb.append(" (");
            sb.append(millis);
            sb.append("ms");
            sb.append(!z ? ", " + str2 + " body" : "");
            sb.append(')');
            aVar2.mo7843a(sb.toString());
            if (z) {
                int a5 = a4.m8532g().m7750a();
                for (int i2 = 0; i2 < a5; i2++) {
                    this.f62213b.mo7843a(g.m7749a(i2) + ": " + g.m7742b(i2));
                }
                if (!z4 || !C20048e.m8215d(a4)) {
                    this.f62213b.mo7843a("<-- END HTTP");
                } else if (m7845a(a4.m8532g())) {
                    this.f62213b.mo7843a("<-- END HTTP (encoded body omitted)");
                } else {
                    AbstractC20178e c2 = h.mo342c();
                    c2.mo7350b(Long.MAX_VALUE);
                    C20173c b3 = c2.mo7351b();
                    Charset charset2 = f62212a;
                    C20160x a6 = h.mo344a();
                    if (a6 != null) {
                        try {
                            charset2 = a6.m7624a(f62212a);
                        } catch (UnsupportedCharsetException unused) {
                            this.f62213b.mo7843a("");
                            this.f62213b.mo7843a("Couldn't decode the response body; charset is likely malformed.");
                            this.f62213b.mo7843a("<-- END HTTP");
                            return a4;
                        }
                    }
                    if (!m7844a(b3)) {
                        this.f62213b.mo7843a("");
                        this.f62213b.mo7843a("<-- END HTTP (binary " + b3.m7488a() + "-byte body omitted)");
                        return a4;
                    }
                    if (b2 != 0) {
                        this.f62213b.mo7843a("");
                        this.f62213b.mo7843a(b3.clone().mo7358a(charset2));
                    }
                    this.f62213b.mo7843a("<-- END HTTP (" + b3.m7488a() + "-byte body)");
                }
            }
            return a4;
        } catch (Exception e) {
            this.f62213b.mo7843a("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    /* renamed from: a */
    static boolean m7844a(C20173c cVar) {
        try {
            C20173c cVar2 = new C20173c();
            cVar.m7473a(cVar2, 0L, cVar.m7488a() < 64 ? cVar.m7488a() : 64L);
            for (int i = 0; i < 16; i++) {
                if (cVar2.mo7343f()) {
                    return true;
                }
                int v = cVar2.mo7325v();
                if (Character.isISOControl(v) && !Character.isWhitespace(v)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private boolean m7845a(C20154u uVar) {
        String a = uVar.m7748a("Content-Encoding");
        return a != null && !a.equalsIgnoreCase("identity");
    }
}
