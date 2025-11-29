package okhttp3.internal.cache;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Internal;
import okhttp3.internal.http.HttpDate;
import okhttp3.internal.http.HttpHeaders;

/* loaded from: classes3.dex */
public final class CacheStrategy {

    /* renamed from: a */
    public final Request f41709a;

    /* renamed from: b */
    public final Response f41710b;

    public CacheStrategy(Request request, Response response) {
        this.f41709a = request;
        this.f41710b = response;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        if (r3.m3131b().m3407b() == false) goto L31;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m3029a(okhttp3.Response r3, okhttp3.Request r4) {
        /*
            int r0 = r3.m3130c()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.m3133a(r0)
            if (r0 != 0) goto L5a
            okhttp3.CacheControl r0 = r3.m3131b()
            int r0 = r0.m3405d()
            r1 = -1
            if (r0 != r1) goto L5a
            okhttp3.CacheControl r0 = r3.m3131b()
            boolean r0 = r0.m3406c()
            if (r0 != 0) goto L5a
            okhttp3.CacheControl r0 = r3.m3131b()
            boolean r0 = r0.m3407b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            okhttp3.CacheControl r3 = r3.m3131b()
            boolean r3 = r3.m3400i()
            if (r3 != 0) goto L6f
            okhttp3.CacheControl r3 = r4.m3162b()
            boolean r3 = r3.m3400i()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.m3029a(okhttp3.Response, okhttp3.Request):boolean");
    }

    /* loaded from: classes3.dex */
    public static class Factory {

        /* renamed from: a */
        public final long f41711a;

        /* renamed from: b */
        public final Request f41712b;

        /* renamed from: c */
        public final Response f41713c;

        /* renamed from: d */
        public Date f41714d;

        /* renamed from: e */
        public String f41715e;

        /* renamed from: f */
        public Date f41716f;

        /* renamed from: g */
        public String f41717g;

        /* renamed from: h */
        public Date f41718h;

        /* renamed from: i */
        public long f41719i;

        /* renamed from: j */
        public long f41720j;

        /* renamed from: k */
        public String f41721k;

        /* renamed from: l */
        public int f41722l;

        public Factory(long j, Request request, Response response) {
            this.f41722l = -1;
            this.f41711a = j;
            this.f41712b = request;
            this.f41713c = response;
            if (response != null) {
                this.f41719i = response.m3135V();
                this.f41720j = response.m3137T();
                Headers e = response.m3128e();
                int b = e.m3300b();
                for (int i = 0; i < b; i++) {
                    String a = e.m3305a(i);
                    String b2 = e.m3299b(i);
                    if ("Date".equalsIgnoreCase(a)) {
                        this.f41714d = HttpDate.m2886a(b2);
                        this.f41715e = b2;
                    } else if ("Expires".equalsIgnoreCase(a)) {
                        this.f41718h = HttpDate.m2886a(b2);
                    } else if ("Last-Modified".equalsIgnoreCase(a)) {
                        this.f41716f = HttpDate.m2886a(b2);
                        this.f41717g = b2;
                    } else if ("ETag".equalsIgnoreCase(a)) {
                        this.f41721k = b2;
                    } else if ("Age".equalsIgnoreCase(a)) {
                        this.f41722l = HttpHeaders.m2883a(b2, -1);
                    }
                }
            }
        }

        /* renamed from: a */
        public final long m3028a() {
            Date date = this.f41714d;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f41720j - date.getTime());
            }
            int i = this.f41722l;
            if (i != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(i));
            }
            long j2 = this.f41720j;
            return j + (j2 - this.f41719i) + (this.f41711a - j2);
        }

        /* renamed from: b */
        public final long m3026b() {
            long j;
            long j2;
            CacheControl b = this.f41713c.m3131b();
            if (b.m3405d() != -1) {
                return TimeUnit.SECONDS.toMillis(b.m3405d());
            }
            if (this.f41718h != null) {
                Date date = this.f41714d;
                if (date != null) {
                    j2 = date.getTime();
                } else {
                    j2 = this.f41720j;
                }
                long time = this.f41718h.getTime() - j2;
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f41716f == null || this.f41713c.m3136U().m3156g().m3259l() != null) {
                return 0L;
            } else {
                Date date2 = this.f41714d;
                if (date2 != null) {
                    j = date2.getTime();
                } else {
                    j = this.f41719i;
                }
                long time2 = j - this.f41716f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        /* renamed from: c */
        public CacheStrategy m3025c() {
            CacheStrategy d = m3024d();
            return (d.f41709a == null || !this.f41712b.m3162b().m3399j()) ? d : new CacheStrategy(null, null);
        }

        /* renamed from: d */
        public final CacheStrategy m3024d() {
            if (this.f41713c == null) {
                return new CacheStrategy(this.f41712b, null);
            }
            if (this.f41712b.m3159d() && this.f41713c.m3129d() == null) {
                return new CacheStrategy(this.f41712b, null);
            }
            if (!CacheStrategy.m3029a(this.f41713c, this.f41712b)) {
                return new CacheStrategy(this.f41712b, null);
            }
            CacheControl b = this.f41712b.m3162b();
            if (b.m3401h() || m3027a(this.f41712b)) {
                return new CacheStrategy(this.f41712b, null);
            }
            CacheControl b2 = this.f41713c.m3131b();
            long a = m3028a();
            long b3 = m3026b();
            if (b.m3405d() != -1) {
                b3 = Math.min(b3, TimeUnit.SECONDS.toMillis(b.m3405d()));
            }
            long j = 0;
            long millis = b.m3403f() != -1 ? TimeUnit.SECONDS.toMillis(b.m3403f()) : 0L;
            if (!b2.m3402g() && b.m3404e() != -1) {
                j = TimeUnit.SECONDS.toMillis(b.m3404e());
            }
            if (!b2.m3401h()) {
                long j2 = millis + a;
                if (j2 < j + b3) {
                    Response.Builder i = this.f41713c.m3124i();
                    if (j2 >= b3) {
                        i.m3118a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (a > 86400000 && m3023e()) {
                        i.m3118a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new CacheStrategy(null, i.m3122a());
                }
            }
            String str = this.f41721k;
            String str2 = "If-Modified-Since";
            if (str != null) {
                str2 = "If-None-Match";
            } else if (this.f41716f != null) {
                str = this.f41717g;
            } else if (this.f41714d == null) {
                return new CacheStrategy(this.f41712b, null);
            } else {
                str = this.f41715e;
            }
            Headers.Builder a2 = this.f41712b.m3160c().m3306a();
            Internal.f41690a.mo3078a(a2, str2, str);
            return new CacheStrategy(this.f41712b.m3157f().m3149a(a2.m3296a()).m3155a(), this.f41713c);
        }

        /* renamed from: e */
        public final boolean m3023e() {
            return this.f41713c.m3131b().m3405d() == -1 && this.f41718h == null;
        }

        /* renamed from: a */
        public static boolean m3027a(Request request) {
            return (request.m3163a("If-Modified-Since") == null && request.m3163a("If-None-Match") == null) ? false : true;
        }
    }
}
