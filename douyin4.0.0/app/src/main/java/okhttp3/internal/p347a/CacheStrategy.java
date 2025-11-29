package okhttp3.internal.p347a;

import com.lzy.okgo.model.HttpHeaders;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.CacheControl;
import okhttp3.internal.Internal;
import okhttp3.internal.p349c.HttpDate;

/* renamed from: okhttp3.internal.a.c */
/* loaded from: classes2.dex */
public final class CacheStrategy {
    @Nullable

    /* renamed from: a */
    public final C7478ab f36652a;
    @Nullable

    /* renamed from: b */
    public final C7483ad f36653b;

    CacheStrategy(C7478ab abVar, C7483ad adVar) {
        this.f36652a = abVar;
        this.f36653b = adVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (r3.m1839o().m1764e() == false) goto L_0x0046;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m1709a(okhttp3.C7483ad r3, okhttp3.C7478ab r4) {
        /*
            int r0 = r3.m1851c()
            r1 = 0
            switch(r0) {
                case 200: goto L_0x0030;
                case 203: goto L_0x0030;
                case 204: goto L_0x0030;
                case 300: goto L_0x0030;
                case 301: goto L_0x0030;
                case 302: goto L_0x0009;
                case 307: goto L_0x0009;
                case 308: goto L_0x0030;
                case 404: goto L_0x0030;
                case 405: goto L_0x0030;
                case 410: goto L_0x0030;
                case 414: goto L_0x0030;
                case 501: goto L_0x0030;
                default: goto L_0x0008;
            }
        L_0x0008:
            goto L_0x0046
        L_0x0009:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.m1852b(r0)
            if (r0 != 0) goto L_0x0030
            okhttp3.d r0 = r3.m1839o()
            int r0 = r0.m1766c()
            r2 = -1
            if (r0 != r2) goto L_0x0030
            okhttp3.d r0 = r3.m1839o()
            boolean r0 = r0.m1763f()
            if (r0 != 0) goto L_0x0030
            okhttp3.d r0 = r3.m1839o()
            boolean r0 = r0.m1764e()
            if (r0 == 0) goto L_0x0046
        L_0x0030:
            okhttp3.d r3 = r3.m1839o()
            boolean r3 = r3.m1767b()
            if (r3 != 0) goto L_0x0045
            okhttp3.d r3 = r4.m1883g()
            boolean r3 = r3.m1767b()
            if (r3 != 0) goto L_0x0045
            r1 = 1
        L_0x0045:
            return r1
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p347a.CacheStrategy.m1709a(okhttp3.ad, okhttp3.ab):boolean");
    }

    /* compiled from: CacheStrategy.java */
    /* renamed from: okhttp3.internal.a.c$a */
    /* loaded from: classes2.dex */
    public static class C7506a {

        /* renamed from: a */
        final long f36654a;

        /* renamed from: b */
        final C7478ab f36655b;

        /* renamed from: c */
        final C7483ad f36656c;

        /* renamed from: d */
        private Date f36657d;

        /* renamed from: e */
        private String f36658e;

        /* renamed from: f */
        private Date f36659f;

        /* renamed from: g */
        private String f36660g;

        /* renamed from: h */
        private Date f36661h;

        /* renamed from: i */
        private long f36662i;

        /* renamed from: j */
        private long f36663j;

        /* renamed from: k */
        private String f36664k;

        /* renamed from: l */
        private int f36665l;

        public C7506a(long j, C7478ab abVar, C7483ad adVar) {
            this.f36665l = -1;
            this.f36654a = j;
            this.f36655b = abVar;
            this.f36656c = adVar;
            if (adVar != null) {
                this.f36662i = adVar.m1838p();
                this.f36663j = adVar.m1837q();
                C7580u g = adVar.m1847g();
                int a = g.m1065a();
                for (int i = 0; i < a; i++) {
                    String a2 = g.m1064a(i);
                    String b = g.m1057b(i);
                    if (HttpHeaders.HEAD_KEY_DATE.equalsIgnoreCase(a2)) {
                        this.f36657d = HttpDate.m1605a(b);
                        this.f36658e = b;
                    } else if (HttpHeaders.HEAD_KEY_EXPIRES.equalsIgnoreCase(a2)) {
                        this.f36661h = HttpDate.m1605a(b);
                    } else if (HttpHeaders.HEAD_KEY_LAST_MODIFIED.equalsIgnoreCase(a2)) {
                        this.f36659f = HttpDate.m1605a(b);
                        this.f36660g = b;
                    } else if (HttpHeaders.HEAD_KEY_E_TAG.equalsIgnoreCase(a2)) {
                        this.f36664k = b;
                    } else if ("Age".equalsIgnoreCase(a2)) {
                        this.f36665l = okhttp3.internal.p349c.HttpHeaders.m1589b(b, -1);
                    }
                }
            }
        }

        /* renamed from: a */
        public CacheStrategy m1708a() {
            CacheStrategy b = m1706b();
            return (b.f36652a == null || !this.f36655b.m1883g().m1759j()) ? b : new CacheStrategy(null, null);
        }

        /* renamed from: b */
        private CacheStrategy m1706b() {
            String str;
            if (this.f36656c == null) {
                return new CacheStrategy(this.f36655b, null);
            }
            if (this.f36655b.m1882h() && this.f36656c.m1848f() == null) {
                return new CacheStrategy(this.f36655b, null);
            }
            if (!CacheStrategy.m1709a(this.f36656c, this.f36655b)) {
                return new CacheStrategy(this.f36655b, null);
            }
            CacheControl g = this.f36655b.m1883g();
            if (g.m1769a() || m1707a(this.f36655b)) {
                return new CacheStrategy(this.f36655b, null);
            }
            CacheControl o = this.f36656c.m1839o();
            long d = m1704d();
            long c = m1705c();
            if (g.m1766c() != -1) {
                c = Math.min(c, TimeUnit.SECONDS.toMillis(g.m1766c()));
            }
            long j = 0;
            long millis = g.m1760i() != -1 ? TimeUnit.SECONDS.toMillis(g.m1760i()) : 0L;
            if (!o.m1762g() && g.m1761h() != -1) {
                j = TimeUnit.SECONDS.toMillis(g.m1761h());
            }
            if (!o.m1769a()) {
                long j2 = millis + d;
                if (j2 < j + c) {
                    C7483ad.C7484a i = this.f36656c.m1845i();
                    if (j2 >= c) {
                        i.m1822b("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (d > 86400000 && m1703e()) {
                        i.m1822b("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new CacheStrategy(null, i.m1836a());
                }
            }
            String str2 = this.f36664k;
            if (str2 != null) {
                str = HttpHeaders.HEAD_KEY_IF_NONE_MATCH;
            } else if (this.f36659f != null) {
                str = HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE;
                str2 = this.f36660g;
            } else if (this.f36657d == null) {
                return new CacheStrategy(this.f36655b, null);
            } else {
                str = HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE;
                str2 = this.f36658e;
            }
            C7580u.C7581a d2 = this.f36655b.m1887c().m1053d();
            Internal.f36645a.mo870a(d2, str, str2);
            return new CacheStrategy(this.f36655b.m1884f().m1872a(d2.m1050a()).m1864d(), this.f36656c);
        }

        /* renamed from: c */
        private long m1705c() {
            long j;
            long j2;
            CacheControl o = this.f36656c.m1839o();
            if (o.m1766c() != -1) {
                return TimeUnit.SECONDS.toMillis(o.m1766c());
            }
            if (this.f36661h != null) {
                Date date = this.f36657d;
                if (date != null) {
                    j2 = date.getTime();
                } else {
                    j2 = this.f36663j;
                }
                long time = this.f36661h.getTime() - j2;
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f36659f == null || this.f36656c.m1857a().m1892a().m1000p() != null) {
                return 0L;
            } else {
                Date date2 = this.f36657d;
                if (date2 != null) {
                    j = date2.getTime();
                } else {
                    j = this.f36662i;
                }
                long time2 = j - this.f36659f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        /* renamed from: d */
        private long m1704d() {
            Date date = this.f36657d;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f36663j - date.getTime());
            }
            if (this.f36665l != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(this.f36665l));
            }
            long j2 = this.f36663j;
            return j + (j2 - this.f36662i) + (this.f36654a - j2);
        }

        /* renamed from: e */
        private boolean m1703e() {
            return this.f36656c.m1839o().m1766c() == -1 && this.f36661h == null;
        }

        /* renamed from: a */
        private static boolean m1707a(C7478ab abVar) {
            return (abVar.m1890a(HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE) == null && abVar.m1890a(HttpHeaders.HEAD_KEY_IF_NONE_MATCH) == null) ? false : true;
        }
    }
}
