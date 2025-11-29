package com.lzy.okgo.interceptor;

import com.google.android.exoplayer2.util.MimeTypes;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.p262f.IOUtils;
import com.lzy.okgo.p262f.OkLogger;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.C6525c;

/* loaded from: classes2.dex */
public class HttpLoggingInterceptor implements Interceptor {

    /* renamed from: a */
    private static final Charset f26172a = Charset.forName("UTF-8");

    /* renamed from: b */
    private volatile Level f26173b = Level.NONE;

    /* renamed from: c */
    private java.util.logging.Level f26174c;

    /* renamed from: d */
    private Logger f26175d;

    /* loaded from: classes2.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public HttpLoggingInterceptor(String str) {
        this.f26175d = Logger.getLogger(str);
    }

    /* renamed from: a */
    public void m10125a(Level level) {
        if (level != null) {
            this.f26173b = level;
            return;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    /* renamed from: a */
    public void m10123a(java.util.logging.Level level) {
        this.f26174c = level;
    }

    /* renamed from: a */
    private void m10124a(String str) {
        this.f26175d.log(this.f26174c, str);
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        C6410ab a = aVar.mo951a();
        if (this.f26173b == Level.NONE) {
            return aVar.mo949a(a);
        }
        m10121a(a, aVar.mo948b());
        long nanoTime = System.nanoTime();
        try {
            return m10120a(aVar.mo949a(a), TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime));
        } catch (Exception e) {
            m10124a("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    /* renamed from: a */
    private void m10121a(C6410ab abVar, Connection jVar) throws IOException {
        StringBuilder sb;
        boolean z = true;
        boolean z2 = this.f26173b == Level.BODY;
        boolean z3 = this.f26173b == Level.BODY || this.f26173b == Level.HEADERS;
        RequestBody d = abVar.m1886d();
        if (d == null) {
            z = false;
        }
        Protocol d2 = jVar != null ? jVar.mo1182d() : Protocol.HTTP_1_1;
        try {
            try {
                m10124a("--> " + abVar.m1889b() + ' ' + abVar.m1892a() + ' ' + d2);
                if (z3) {
                    if (z) {
                        if (d.mo935a() != null) {
                            m10124a("\tContent-Type: " + d.mo935a());
                        }
                        if (d.mo930b() != -1) {
                            m10124a("\tContent-Length: " + d.mo930b());
                        }
                    }
                    C6512u c = abVar.m1887c();
                    int a = c.m1065a();
                    for (int i = 0; i < a; i++) {
                        String a2 = c.m1064a(i);
                        if (!HttpHeaders.HEAD_KEY_CONTENT_TYPE.equalsIgnoreCase(a2) && !HttpHeaders.HEAD_KEY_CONTENT_LENGTH.equalsIgnoreCase(a2)) {
                            m10124a("\t" + a2 + ": " + c.m1057b(i));
                        }
                    }
                    m10124a(" ");
                    if (z2 && z) {
                        if (m10118b(d.mo935a())) {
                            m10122a(abVar);
                        } else {
                            m10124a("\tbody: maybe [binary body], omitted!");
                        }
                    }
                }
                sb = new StringBuilder();
            } catch (Exception e) {
                OkLogger.m10135a(e);
                sb = new StringBuilder();
            }
            sb.append("--> END ");
            sb.append(abVar.m1889b());
            m10124a(sb.toString());
        } catch (Throwable th) {
            m10124a("--> END " + abVar.m1889b());
            throw th;
        }
    }

    /* renamed from: a */
    private C6415ad m10120a(C6415ad adVar, long j) {
        C6415ad a = adVar.m1845i().m1836a();
        ResponseBody h = a.m1846h();
        boolean z = true;
        boolean z2 = this.f26173b == Level.BODY;
        if (!(this.f26173b == Level.BODY || this.f26173b == Level.HEADERS)) {
            z = false;
        }
        try {
            try {
                m10124a("<-- " + a.m1851c() + ' ' + a.m1849e() + ' ' + a.m1857a().m1892a() + " (" + j + "ms）");
                if (z) {
                    C6512u g = a.m1847g();
                    int a2 = g.m1065a();
                    for (int i = 0; i < a2; i++) {
                        m10124a("\t" + g.m1064a(i) + ": " + g.m1057b(i));
                    }
                    m10124a(" ");
                    if (z2 && okhttp3.internal.p322c.HttpHeaders.m1582d(a)) {
                        if (h == null) {
                            return adVar;
                        }
                        if (m10118b(h.mo1571a())) {
                            byte[] c = IOUtils.m10154c(h.m1813e());
                            String str = new String(c, m10119a(h.mo1571a()));
                            m10124a("\tbody:" + str);
                            return adVar.m1845i().m1827a(ResponseBody.m1815a(h.mo1571a(), c)).m1836a();
                        }
                        m10124a("\tbody: maybe [binary body], omitted!");
                    }
                }
            } catch (Exception e) {
                OkLogger.m10135a(e);
            }
            return adVar;
        } finally {
            m10124a("<-- END HTTP");
        }
    }

    /* renamed from: a */
    private static Charset m10119a(MediaType xVar) {
        Charset a = xVar != null ? xVar.m939a(f26172a) : f26172a;
        return a == null ? f26172a : a;
    }

    /* renamed from: b */
    private static boolean m10118b(MediaType xVar) {
        if (xVar == null) {
            return false;
        }
        if (xVar.m941a() != null && xVar.m941a().equals(MimeTypes.f18429c)) {
            return true;
        }
        String b = xVar.m938b();
        if (b != null) {
            String lowerCase = b.toLowerCase();
            if (lowerCase.contains("x-www-form-urlencoded") || lowerCase.contains("json") || lowerCase.contains("xml") || lowerCase.contains("html")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m10122a(C6410ab abVar) {
        try {
            RequestBody d = abVar.m1884f().m1864d().m1886d();
            if (d != null) {
                C6525c cVar = new C6525c();
                d.mo932a(cVar);
                Charset a = m10119a(d.mo935a());
                m10124a("\tbody:" + cVar.mo664a(a));
            }
        } catch (Exception e) {
            OkLogger.m10135a(e);
        }
    }
}
