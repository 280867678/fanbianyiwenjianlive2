package okhttp3.logging;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;

/* loaded from: classes3.dex */
public final class HttpLoggingInterceptor implements Interceptor {

    /* renamed from: a */
    public static final Charset f42154a = Charset.forName("UTF-8");

    /* renamed from: b */
    public final Logger f42155b;

    /* renamed from: c */
    public volatile Level f42156c;

    /* loaded from: classes3.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* loaded from: classes3.dex */
    public interface Logger {

        /* renamed from: a */
        public static final Logger f42162a = new Logger() { // from class: okhttp3.logging.HttpLoggingInterceptor.Logger.1
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            /* renamed from: a */
            public void mo2567a(String str) {
                Platform.m2614d().mo2632a(4, str, (Throwable) null);
            }
        };

        /* renamed from: a */
        void mo2567a(String str);
    }

    public HttpLoggingInterceptor() {
        this(Logger.f42162a);
    }

    /* renamed from: a */
    public HttpLoggingInterceptor m2569a(Level level) {
        if (level != null) {
            this.f42156c = level;
            return this;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        boolean z;
        long j;
        String str;
        char c;
        Long l;
        Throwable th;
        GzipSource gzipSource;
        boolean z2;
        Level level = this.f42156c;
        Request y = chain.mo2856y();
        if (level == Level.NONE) {
            return chain.mo2863a(y);
        }
        boolean z3 = true;
        boolean z4 = level == Level.BODY;
        boolean z5 = z4 || level == Level.HEADERS;
        RequestBody a = y.m3165a();
        if (a == null) {
            z3 = false;
        }
        Connection a2 = chain.mo2864a();
        StringBuilder sb = new StringBuilder();
        sb.append("--> ");
        sb.append(y.m3158e());
        sb.append(' ');
        sb.append(y.m3156g());
        sb.append(a2 != null ? " " + a2.mo2949a() : "");
        String sb2 = sb.toString();
        if (!z5 && z3) {
            sb2 = sb2 + " (" + a.mo189a() + "-byte body)";
        }
        this.f42155b.mo2567a(sb2);
        if (z5) {
            if (z3) {
                if (a.mo187b() != null) {
                    this.f42155b.mo2567a("Content-Type: " + a.mo187b());
                }
                if (a.mo189a() != -1) {
                    this.f42155b.mo2567a("Content-Length: " + a.mo189a());
                }
            }
            Headers c2 = y.m3160c();
            int b = c2.m3300b();
            int i = 0;
            while (i < b) {
                String a3 = c2.m3305a(i);
                b = b;
                if ("Content-Type".equalsIgnoreCase(a3) || "Content-Length".equalsIgnoreCase(a3)) {
                    z2 = z5;
                } else {
                    z2 = z5;
                    this.f42155b.mo2567a(a3 + ": " + c2.m3299b(i));
                }
                i++;
                z5 = z2;
            }
            z = z5;
            if (!z4 || !z3) {
                this.f42155b.mo2567a("--> END " + y.m3158e());
            } else if (m2570a(y.m3160c())) {
                this.f42155b.mo2567a("--> END " + y.m3158e() + " (encoded body omitted)");
            } else {
                Buffer buffer = new Buffer();
                a.mo188a(buffer);
                Charset charset = f42154a;
                MediaType b2 = a.mo187b();
                if (b2 != null) {
                    charset = b2.m3231a(f42154a);
                }
                this.f42155b.mo2567a("");
                if (m2568a(buffer)) {
                    this.f42155b.mo2567a(buffer.mo2475a(charset));
                    this.f42155b.mo2567a("--> END " + y.m3158e() + " (" + a.mo189a() + "-byte body)");
                } else {
                    this.f42155b.mo2567a("--> END " + y.m3158e() + " (binary " + a.mo189a() + "-byte body omitted)");
                }
            }
        } else {
            z = z5;
        }
        long nanoTime = System.nanoTime();
        try {
            Response a4 = chain.mo2863a(y);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            ResponseBody a5 = a4.m3134a();
            long e = a5.mo224e();
            String str2 = e != -1 ? e + "-byte" : "unknown-length";
            Logger logger = this.f42155b;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("<-- ");
            sb3.append(a4.m3130c());
            if (a4.m3126g().isEmpty()) {
                j = e;
                str = "";
                c = ' ';
            } else {
                StringBuilder sb4 = new StringBuilder();
                j = e;
                c = ' ';
                sb4.append(' ');
                sb4.append(a4.m3126g());
                str = sb4.toString();
            }
            sb3.append(str);
            sb3.append(c);
            sb3.append(a4.m3136U().m3156g());
            sb3.append(" (");
            sb3.append(millis);
            sb3.append("ms");
            sb3.append(!z ? ", " + str2 + " body" : "");
            sb3.append(')');
            logger.mo2567a(sb3.toString());
            if (z) {
                Headers e2 = a4.m3128e();
                int b3 = e2.m3300b();
                for (int i2 = 0; i2 < b3; i2++) {
                    this.f42155b.mo2567a(e2.m3305a(i2) + ": " + e2.m3299b(i2));
                }
                if (!z4 || !HttpHeaders.m2874b(a4)) {
                    this.f42155b.mo2567a("<-- END HTTP");
                } else if (m2570a(a4.m3128e())) {
                    this.f42155b.mo2567a("<-- END HTTP (encoded body omitted)");
                } else {
                    BufferedSource g = a5.mo222g();
                    g.mo2471c(Long.MAX_VALUE);
                    Buffer k = g.mo2466k();
                    GzipSource gzipSource2 = null;
                    if ("gzip".equalsIgnoreCase(e2.m3298b("Content-Encoding"))) {
                        l = Long.valueOf(k.size());
                        try {
                            gzipSource = new GzipSource(k.clone());
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            k = new Buffer();
                            k.mo2484a(gzipSource);
                            gzipSource.close();
                        } catch (Throwable th3) {
                            th = th3;
                            gzipSource2 = gzipSource;
                            if (gzipSource2 != null) {
                                gzipSource2.close();
                            }
                            throw th;
                        }
                    } else {
                        l = null;
                    }
                    Charset charset2 = f42154a;
                    MediaType f = a5.mo223f();
                    if (f != null) {
                        charset2 = f.m3231a(f42154a);
                    }
                    if (!m2568a(k)) {
                        this.f42155b.mo2567a("");
                        this.f42155b.mo2567a("<-- END HTTP (binary " + k.size() + "-byte body omitted)");
                        return a4;
                    }
                    if (j != 0) {
                        this.f42155b.mo2567a("");
                        this.f42155b.mo2567a(k.clone().mo2475a(charset2));
                    }
                    if (l != null) {
                        this.f42155b.mo2567a("<-- END HTTP (" + k.size() + "-byte, " + l + "-gzipped-byte body)");
                    } else {
                        this.f42155b.mo2567a("<-- END HTTP (" + k.size() + "-byte body)");
                    }
                }
            }
            return a4;
        } catch (Exception e3) {
            this.f42155b.mo2567a("<-- HTTP FAILED: " + e3);
            throw e3;
        }
    }

    public HttpLoggingInterceptor(Logger logger) {
        this.f42156c = Level.NONE;
        this.f42155b = logger;
    }

    /* renamed from: a */
    public static boolean m2568a(Buffer buffer) {
        try {
            Buffer buffer2 = new Buffer();
            buffer.m2544a(buffer2, 0L, buffer.size() < 64 ? buffer.size() : 64L);
            for (int i = 0; i < 16; i++) {
                if (buffer2.mo2461s()) {
                    return true;
                }
                int f = buffer2.m2535f();
                if (Character.isISOControl(f) && !Character.isWhitespace(f)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m2570a(Headers headers) {
        String b = headers.m3298b("Content-Encoding");
        return b != null && !b.equalsIgnoreCase("identity") && !b.equalsIgnoreCase("gzip");
    }
}
