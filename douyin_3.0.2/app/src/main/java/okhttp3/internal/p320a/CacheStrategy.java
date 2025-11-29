package okhttp3.internal.p320a;

import com.lzy.okgo.model.HttpHeaders;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.CacheControl;
import okhttp3.internal.Internal;
import okhttp3.internal.p322c.HttpDate;

/* renamed from: okhttp3.internal.a.c */
/* loaded from: classes2.dex */
public final class CacheStrategy {
    @Nullable

    /* renamed from: a */
    public final C6410ab f33134a;
    @Nullable

    /* renamed from: b */
    public final C6415ad f33135b;

    CacheStrategy(C6410ab abVar, C6415ad adVar) {
        this.f33134a = abVar;
        this.f33135b = adVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (r3.m1839o().m1764e() == false) goto L_0x0046;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m1709a(okhttp3.C6415ad r3, okhttp3.C6410ab r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p320a.CacheStrategy.m1709a(okhttp3.ad, okhttp3.ab):boolean");
    }

    /* compiled from: CacheStrategy.java */
    /* renamed from: okhttp3.internal.a.c$a */
    /* loaded from: classes2.dex */
    public static class C6438a {

        /* renamed from: a */
        final long f33136a;

        /* renamed from: b */
        final C6410ab f33137b;

        /* renamed from: c */
        final C6415ad f33138c;

        /* renamed from: d */
        private Date f33139d;

        /* renamed from: e */
        private String f33140e;

        /* renamed from: f */
        private Date f33141f;

        /* renamed from: g */
        private String f33142g;

        /* renamed from: h */
        private Date f33143h;

        /* renamed from: i */
        private long f33144i;

        /* renamed from: j */
        private long f33145j;

        /* renamed from: k */
        private String f33146k;

        /* renamed from: l */
        private int f33147l;

        public C6438a(long j, C6410ab abVar, C6415ad adVar) {
            this.f33147l = -1;
            this.f33136a = j;
            this.f33137b = abVar;
            this.f33138c = adVar;
            if (adVar != null) {
                this.f33144i = adVar.m1838p();
                this.f33145j = adVar.m1837q();
                C6512u g = adVar.m1847g();
                int a = g.m1065a();
                for (int i = 0; i < a; i++) {
                    String a2 = g.m1064a(i);
                    String b = g.m1057b(i);
                    if (HttpHeaders.HEAD_KEY_DATE.equalsIgnoreCase(a2)) {
                        this.f33139d = HttpDate.m1605a(b);
                        this.f33140e = b;
                    } else if (HttpHeaders.HEAD_KEY_EXPIRES.equalsIgnoreCase(a2)) {
                        this.f33143h = HttpDate.m1605a(b);
                    } else if (HttpHeaders.HEAD_KEY_LAST_MODIFIED.equalsIgnoreCase(a2)) {
                        this.f33141f = HttpDate.m1605a(b);
                        this.f33142g = b;
                    } else if (HttpHeaders.HEAD_KEY_E_TAG.equalsIgnoreCase(a2)) {
                        this.f33146k = b;
                    } else if ("Age".equalsIgnoreCase(a2)) {
                        this.f33147l = okhttp3.internal.p322c.HttpHeaders.m1589b(b, -1);
                    }
                }
            }
        }

        /* renamed from: a */
        public CacheStrategy m1708a() {
            CacheStrategy b = m1706b();
            return (b.f33134a == null || !this.f33137b.m1883g().m1759j()) ? b : new CacheStrategy(null, null);
        }

        /* renamed from: b */
        private CacheStrategy m1706b() {
            String str;
            if (this.f33138c == null) {
                return new CacheStrategy(this.f33137b, null);
            }
            if (this.f33137b.m1882h() && this.f33138c.m1848f() == null) {
                return new CacheStrategy(this.f33137b, null);
            }
            if (!CacheStrategy.m1709a(this.f33138c, this.f33137b)) {
                return new CacheStrategy(this.f33137b, null);
            }
            CacheControl g = this.f33137b.m1883g();
            if (g.m1769a() || m1707a(this.f33137b)) {
                return new CacheStrategy(this.f33137b, null);
            }
            CacheControl o = this.f33138c.m1839o();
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
                    C6415ad.C6416a i = this.f33138c.m1845i();
                    if (j2 >= c) {
                        i.m1822b("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (d > 86400000 && m1703e()) {
                        i.m1822b("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new CacheStrategy(null, i.m1836a());
                }
            }
            String str2 = this.f33146k;
            if (str2 != null) {
                str = HttpHeaders.HEAD_KEY_IF_NONE_MATCH;
            } else if (this.f33141f != null) {
                str = HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE;
                str2 = this.f33142g;
            } else if (this.f33139d == null) {
                return new CacheStrategy(this.f33137b, null);
            } else {
                str = HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE;
                str2 = this.f33140e;
            }
            C6512u.C6513a d2 = this.f33137b.m1887c().m1053d();
            Internal.f33127a.mo870a(d2, str, str2);
            return new CacheStrategy(this.f33137b.m1884f().m1872a(d2.m1050a()).m1864d(), this.f33138c);
        }

        /* renamed from: c */
        private long m1705c() {
            long j;
            long j2;
            CacheControl o = this.f33138c.m1839o();
            if (o.m1766c() != -1) {
                return TimeUnit.SECONDS.toMillis(o.m1766c());
            }
            if (this.f33143h != null) {
                Date date = this.f33139d;
                if (date != null) {
                    j2 = date.getTime();
                } else {
                    j2 = this.f33145j;
                }
                long time = this.f33143h.getTime() - j2;
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f33141f == null || this.f33138c.m1857a().m1892a().m1000p() != null) {
                return 0L;
            } else {
                Date date2 = this.f33139d;
                if (date2 != null) {
                    j = date2.getTime();
                } else {
                    j = this.f33144i;
                }
                long time2 = j - this.f33141f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        /* renamed from: d */
        private long m1704d() {
            Date date = this.f33139d;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f33145j - date.getTime());
            }
            if (this.f33147l != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(this.f33147l));
            }
            long j2 = this.f33145j;
            return j + (j2 - this.f33144i) + (this.f33136a - j2);
        }

        /* renamed from: e */
        private boolean m1703e() {
            return this.f33138c.m1839o().m1766c() == -1 && this.f33143h == null;
        }

        /* renamed from: a */
        private static boolean m1707a(C6410ab abVar) {
            return (abVar.m1890a(HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE) == null && abVar.m1890a(HttpHeaders.HEAD_KEY_IF_NONE_MATCH) == null) ? false : true;
        }
    }
}
