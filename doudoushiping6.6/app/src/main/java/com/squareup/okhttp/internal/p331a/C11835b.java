package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.C11819d;
import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.eclipse.jetty.http.C20552k;

/* renamed from: com.squareup.okhttp.internal.a.b */
/* loaded from: classes5.dex */
public final class C11835b {

    /* renamed from: a */
    public final C11952s f40176a;

    /* renamed from: b */
    public final C11958u f40177b;

    private C11835b(C11952s sVar, C11958u uVar) {
        this.f40176a = sVar;
        this.f40177b = uVar;
    }

    /* renamed from: a */
    public static boolean m32644a(C11958u uVar, C11952s sVar) {
        int c = uVar.m31936c();
        if (c != 200 && c != 203 && c != 300 && c != 301 && c != 410) {
            return false;
        }
        C11819d o = uVar.m31916o();
        return (sVar.m31986a("Authorization") == null || o.m32708e() || o.m32707f() || o.m32709d() != -1) && !o.m32711b();
    }

    /* renamed from: com.squareup.okhttp.internal.a.b$a */
    /* loaded from: classes5.dex */
    public static class C11837a {

        /* renamed from: a */
        final long f40178a;

        /* renamed from: b */
        final C11952s f40179b;

        /* renamed from: c */
        final C11958u f40180c;

        /* renamed from: d */
        private Date f40181d;

        /* renamed from: e */
        private String f40182e;

        /* renamed from: f */
        private Date f40183f;

        /* renamed from: g */
        private String f40184g;

        /* renamed from: h */
        private Date f40185h;

        /* renamed from: i */
        private long f40186i;

        /* renamed from: j */
        private long f40187j;

        /* renamed from: k */
        private String f40188k;

        /* renamed from: l */
        private int f40189l;

        public C11837a(long j, C11952s sVar, C11958u uVar) {
            this.f40189l = -1;
            this.f40178a = j;
            this.f40179b = sVar;
            this.f40180c = uVar;
            if (uVar != null) {
                for (int i = 0; i < uVar.m31928g().m32080a(); i++) {
                    String a = uVar.m31928g().m32079a(i);
                    String b = uVar.m31928g().m32074b(i);
                    if ("Date".equalsIgnoreCase(a)) {
                        this.f40181d = C11847e.m32592a(b);
                        this.f40182e = b;
                    } else if ("Expires".equalsIgnoreCase(a)) {
                        this.f40185h = C11847e.m32592a(b);
                    } else if ("Last-Modified".equalsIgnoreCase(a)) {
                        this.f40183f = C11847e.m32592a(b);
                        this.f40184g = b;
                    } else if ("ETag".equalsIgnoreCase(a)) {
                        this.f40188k = b;
                    } else if (C20552k.f63474W.equalsIgnoreCase(a)) {
                        this.f40189l = C11838c.m32629a(b);
                    } else if (C11853i.f40259b.equalsIgnoreCase(a)) {
                        this.f40186i = Long.parseLong(b);
                    } else if (C11853i.f40260c.equalsIgnoreCase(a)) {
                        this.f40187j = Long.parseLong(b);
                    }
                }
            }
        }

        /* renamed from: a */
        public C11835b m32635a() {
            C11835b b = m32633b();
            return (b.f40176a == null || !this.f40179b.m31972i().m32704i()) ? b : new C11835b(null, null);
        }

        /* renamed from: b */
        private C11835b m32633b() {
            if (this.f40180c == null) {
                return new C11835b(this.f40179b, null);
            }
            if (this.f40179b.m31971j() && this.f40180c.m31930f() == null) {
                return new C11835b(this.f40179b, null);
            }
            if (!C11835b.m32644a(this.f40180c, this.f40179b)) {
                return new C11835b(this.f40179b, null);
            }
            C11819d i = this.f40179b.m31972i();
            if (i.m32713a() || m32634a(this.f40179b)) {
                return new C11835b(this.f40179b, null);
            }
            long d = m32631d();
            long c = m32632c();
            if (i.m32710c() != -1) {
                c = Math.min(c, TimeUnit.SECONDS.toMillis(i.m32710c()));
            }
            long j = 0;
            long millis = i.m32705h() != -1 ? TimeUnit.SECONDS.toMillis(i.m32705h()) : 0L;
            C11819d o = this.f40180c.m31916o();
            if (!o.m32707f() && i.m32706g() != -1) {
                j = TimeUnit.SECONDS.toMillis(i.m32706g());
            }
            if (!o.m32713a()) {
                long j2 = millis + d;
                if (j2 < j + c) {
                    C11958u.C11960a i2 = this.f40180c.m31924i();
                    if (j2 >= c) {
                        i2.m31900b(C20552k.f63620j, "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (d > 86400000 && m32630e()) {
                        i2.m31900b(C20552k.f63620j, "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new C11835b(null, i2.m31915a());
                }
            }
            C11952s.C11954a h = this.f40179b.m31973h();
            if (this.f40183f != null) {
                h.m31963a("If-Modified-Since", this.f40184g);
            } else if (this.f40181d != null) {
                h.m31963a("If-Modified-Since", this.f40182e);
            }
            String str = this.f40188k;
            if (str != null) {
                h.m31963a("If-None-Match", str);
            }
            C11952s d2 = h.m31953d();
            return m32634a(d2) ? new C11835b(d2, this.f40180c) : new C11835b(d2, null);
        }

        /* renamed from: c */
        private long m32632c() {
            C11819d o = this.f40180c.m31916o();
            if (o.m32710c() != -1) {
                return TimeUnit.SECONDS.toMillis(o.m32710c());
            }
            if (this.f40185h != null) {
                Date date = this.f40181d;
                long time = this.f40185h.getTime() - (date != null ? date.getTime() : this.f40187j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f40183f == null || this.f40180c.m31943a().m31988a().getQuery() != null) {
                return 0L;
            } else {
                Date date2 = this.f40181d;
                long time2 = (date2 != null ? date2.getTime() : this.f40186i) - this.f40183f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        /* renamed from: d */
        private long m32631d() {
            Date date = this.f40181d;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f40187j - date.getTime());
            }
            if (this.f40189l != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(this.f40189l));
            }
            long j2 = this.f40187j;
            return j + (j2 - this.f40186i) + (this.f40178a - j2);
        }

        /* renamed from: e */
        private boolean m32630e() {
            return this.f40180c.m31916o().m32710c() == -1 && this.f40185h == null;
        }

        /* renamed from: a */
        private static boolean m32634a(C11952s sVar) {
            return (sVar.m31986a("If-Modified-Since") == null && sVar.m31986a("If-None-Match") == null) ? false : true;
        }
    }
}
