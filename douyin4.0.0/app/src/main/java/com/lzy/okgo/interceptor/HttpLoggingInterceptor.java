package com.lzy.okgo.interceptor;

import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.p286f.IOUtils;
import com.lzy.okgo.p286f.OkLogger;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.C7593c;

/* loaded from: classes2.dex */
public class HttpLoggingInterceptor implements Interceptor {

    /* renamed from: a */
    private static final Charset f28356a = Charset.forName("UTF-8");

    /* renamed from: b */
    private volatile Level f28357b = Level.NONE;

    /* renamed from: c */
    private java.util.logging.Level f28358c;

    /* renamed from: d */
    private Logger f28359d;

    /* loaded from: classes2.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public HttpLoggingInterceptor(String str) {
        this.f28359d = Logger.getLogger(str);
    }

    /* renamed from: a */
    public void m12537a(Level level) {
        if (level != null) {
            this.f28357b = level;
            return;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    /* renamed from: a */
    public void m12535a(java.util.logging.Level level) {
        this.f28358c = level;
    }

    /* renamed from: a */
    private void m12536a(String str) {
        this.f28359d.log(this.f28358c, str);
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        C7478ab a = aVar.mo951a();
        if (this.f28357b == Level.NONE) {
            return aVar.mo949a(a);
        }
        m12533a(a, aVar.mo948b());
        long nanoTime = System.nanoTime();
        try {
            return m12532a(aVar.mo949a(a), TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime));
        } catch (Exception e) {
            m12536a("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    /* renamed from: a */
    private void m12533a(C7478ab abVar, Connection jVar) throws IOException {
        StringBuilder sb;
        boolean z = true;
        boolean z2 = this.f28357b == Level.BODY;
        boolean z3 = this.f28357b == Level.BODY || this.f28357b == Level.HEADERS;
        RequestBody d = abVar.m1886d();
        if (d == null) {
            z = false;
        }
        Protocol d2 = jVar != null ? jVar.mo1182d() : Protocol.HTTP_1_1;
        try {
            try {
                m12536a("--> " + abVar.m1889b() + ' ' + abVar.m1892a() + ' ' + d2);
                if (z3) {
                    if (z) {
                        if (d.mo935a() != null) {
                            m12536a("\tContent-Type: " + d.mo935a());
                        }
                        if (d.mo930b() != -1) {
                            m12536a("\tContent-Length: " + d.mo930b());
                        }
                    }
                    C7580u c = abVar.m1887c();
                    int a = c.m1065a();
                    for (int i = 0; i < a; i++) {
                        String a2 = c.m1064a(i);
                        if (!HttpHeaders.HEAD_KEY_CONTENT_TYPE.equalsIgnoreCase(a2) && !HttpHeaders.HEAD_KEY_CONTENT_LENGTH.equalsIgnoreCase(a2)) {
                            m12536a("\t" + a2 + ": " + c.m1057b(i));
                        }
                    }
                    m12536a(" ");
                    if (z2 && z) {
                        if (m12530b(d.mo935a())) {
                            m12534a(abVar);
                        } else {
                            m12536a("\tbody: maybe [binary body], omitted!");
                        }
                    }
                }
                sb = new StringBuilder();
            } catch (Exception e) {
                OkLogger.m12547a(e);
                sb = new StringBuilder();
            }
            sb.append("--> END ");
            sb.append(abVar.m1889b());
            m12536a(sb.toString());
        } catch (Throwable th) {
            m12536a("--> END " + abVar.m1889b());
            throw th;
        }
    }

    /* renamed from: a */
    private C7483ad m12532a(C7483ad adVar, long j) {
        C7483ad a = adVar.m1845i().m1836a();
        ResponseBody h = a.m1846h();
        boolean z = true;
        boolean z2 = this.f28357b == Level.BODY;
        if (!(this.f28357b == Level.BODY || this.f28357b == Level.HEADERS)) {
            z = false;
        }
        try {
            try {
                m12536a("<-- " + a.m1851c() + ' ' + a.m1849e() + ' ' + a.m1857a().m1892a() + " (" + j + "ms）");
                if (z) {
                    C7580u g = a.m1847g();
                    int a2 = g.m1065a();
                    for (int i = 0; i < a2; i++) {
                        m12536a("\t" + g.m1064a(i) + ": " + g.m1057b(i));
                    }
                    m12536a(" ");
                    if (z2 && okhttp3.internal.p349c.HttpHeaders.m1582d(a)) {
                        if (h == null) {
                            return adVar;
                        }
                        if (m12530b(h.mo1571a())) {
                            byte[] c = IOUtils.m12566c(h.m1813e());
                            String str = new String(c, m12531a(h.mo1571a()));
                            m12536a("\tbody:" + str);
                            return adVar.m1845i().m1827a(ResponseBody.m1815a(h.mo1571a(), c)).m1836a();
                        }
                        m12536a("\tbody: maybe [binary body], omitted!");
                    }
                }
            } catch (Exception e) {
                OkLogger.m12547a(e);
            }
            return adVar;
        } finally {
            m12536a("<-- END HTTP");
        }
    }

    /* renamed from: a */
    private static Charset m12531a(MediaType xVar) {
        Charset a = xVar != null ? xVar.m939a(f28356a) : f28356a;
        return a == null ? f28356a : a;
    }

    /* renamed from: b */
    private static boolean m12530b(MediaType xVar) {
        if (xVar == null) {
            return false;
        }
        if (xVar.m941a() != null && xVar.m941a().equals("text")) {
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
    private void m12534a(C7478ab abVar) {
        try {
            RequestBody d = abVar.m1884f().m1864d().m1886d();
            if (d != null) {
                C7593c cVar = new C7593c();
                d.mo932a(cVar);
                Charset a = m12531a(d.mo935a());
                m12536a("\tbody:" + cVar.mo664a(a));
            }
        } catch (Exception e) {
            OkLogger.m12547a(e);
        }
    }
}
