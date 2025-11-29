package com.lzy.okgo.interceptor;

import c.f.a.i.c;
import c.f.a.i.d;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.i0.g.e;
import okhttp3.j;
import okhttp3.u;
import okhttp3.w;
import okhttp3.x;

/* loaded from: classes2.dex */
public class HttpLoggingInterceptor implements w {

    /* renamed from: d  reason: collision with root package name */
    private static final Charset f8134d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    private volatile Level f8135a = Level.NONE;

    /* renamed from: b  reason: collision with root package name */
    private java.util.logging.Level f8136b;

    /* renamed from: c  reason: collision with root package name */
    private Logger f8137c;

    /* loaded from: classes2.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public HttpLoggingInterceptor(String str) {
        this.f8137c = Logger.getLogger(str);
    }

    private static boolean b(x xVar) {
        if (xVar == null) {
            return false;
        }
        if (xVar.c() != null && xVar.c().equals("text")) {
            return true;
        }
        String b2 = xVar.b();
        if (b2 != null) {
            String lowerCase = b2.toLowerCase();
            if (lowerCase.contains("x-www-form-urlencoded") || lowerCase.contains("json") || lowerCase.contains("xml") || lowerCase.contains("html")) {
                return true;
            }
        }
        return false;
    }

    public void a(Level level) {
        if (level != null) {
            this.f8135a = level;
            return;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    public void a(java.util.logging.Level level) {
        this.f8136b = level;
    }

    private void a(String str) {
        this.f8137c.log(this.f8136b, str);
    }

    @Override // okhttp3.w
    public d0 a(w.a aVar) throws IOException {
        b0 x = aVar.x();
        if (this.f8135a == Level.NONE) {
            return aVar.a(x);
        }
        a(x, aVar.c());
        long nanoTime = System.nanoTime();
        try {
            return a(aVar.a(x), TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime));
        } catch (Exception e) {
            a("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    private void a(b0 b0Var, j jVar) throws IOException {
        StringBuilder sb;
        boolean z = true;
        boolean z2 = this.f8135a == Level.BODY;
        boolean z3 = this.f8135a == Level.BODY || this.f8135a == Level.HEADERS;
        c0 a2 = b0Var.a();
        if (a2 == null) {
            z = false;
        }
        Protocol a3 = jVar != null ? jVar.a() : Protocol.HTTP_1_1;
        try {
            try {
                a("--> " + b0Var.e() + ' ' + b0Var.h() + ' ' + a3);
                if (z3) {
                    if (z) {
                        if (a2.b() != null) {
                            a("\tContent-Type: " + a2.b());
                        }
                        if (a2.a() != -1) {
                            a("\tContent-Length: " + a2.a());
                        }
                    }
                    u c2 = b0Var.c();
                    int d2 = c2.d();
                    for (int i = 0; i < d2; i++) {
                        String a4 = c2.a(i);
                        if (!HttpHeaders.HEAD_KEY_CONTENT_TYPE.equalsIgnoreCase(a4) && !HttpHeaders.HEAD_KEY_CONTENT_LENGTH.equalsIgnoreCase(a4)) {
                            a("\t" + a4 + ": " + c2.b(i));
                        }
                    }
                    a(" ");
                    if (z2 && z) {
                        if (b(a2.b())) {
                            a(b0Var);
                        } else {
                            a("\tbody: maybe [binary body], omitted!");
                        }
                    }
                }
                sb = new StringBuilder();
            } catch (Exception e) {
                d.a(e);
                sb = new StringBuilder();
            }
            sb.append("--> END ");
            sb.append(b0Var.e());
            a(sb.toString());
        } catch (Throwable th) {
            a("--> END " + b0Var.e());
            throw th;
        }
    }

    private d0 a(d0 d0Var, long j) {
        d0 a2 = d0Var.b0().a();
        e0 Q = a2.Q();
        boolean z = true;
        boolean z2 = this.f8135a == Level.BODY;
        if (!(this.f8135a == Level.BODY || this.f8135a == Level.HEADERS)) {
            z = false;
        }
        try {
            try {
                a("<-- " + a2.U() + ' ' + a2.Z() + ' ' + a2.f0().h() + " (" + j + "ms）");
                if (z) {
                    u W = a2.W();
                    int d2 = W.d();
                    for (int i = 0; i < d2; i++) {
                        a("\t" + W.a(i) + ": " + W.b(i));
                    }
                    a(" ");
                    if (z2 && e.b(a2)) {
                        if (Q == null) {
                            return d0Var;
                        }
                        if (b(Q.U())) {
                            byte[] c2 = c.c(Q.Q());
                            String str = new String(c2, a(Q.U()));
                            a("\tbody:" + str);
                            return d0Var.b0().a(e0.a(Q.U(), c2)).a();
                        }
                        a("\tbody: maybe [binary body], omitted!");
                    }
                }
            } catch (Exception e) {
                d.a(e);
            }
            return d0Var;
        } finally {
            a("<-- END HTTP");
        }
    }

    private static Charset a(x xVar) {
        Charset a2 = xVar != null ? xVar.a(f8134d) : f8134d;
        return a2 == null ? f8134d : a2;
    }

    private void a(b0 b0Var) {
        try {
            c0 a2 = b0Var.f().a().a();
            if (a2 != null) {
                okio.c cVar = new okio.c();
                a2.a(cVar);
                Charset a3 = a(a2.b());
                a("\tbody:" + cVar.a(a3));
            }
        } catch (Exception e) {
            d.a(e);
        }
    }
}
