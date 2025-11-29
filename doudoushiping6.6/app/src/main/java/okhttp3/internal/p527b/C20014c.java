package okhttp3.internal.p527b;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C19997d;
import okhttp3.C20154u;
import okhttp3.internal.AbstractC20008a;
import okhttp3.internal.p529d.C20046d;
import okhttp3.internal.p529d.C20048e;
import org.eclipse.jetty.http.C20552k;

/* renamed from: okhttp3.internal.b.c */
/* loaded from: classes3.dex */
public final class C20014c {
    @Nullable

    /* renamed from: a */
    public final C19971ab f61602a;
    @Nullable

    /* renamed from: b */
    public final C19977ad f61603b;

    C20014c(C19971ab abVar, C19977ad adVar) {
        this.f61602a = abVar;
        this.f61603b = adVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        if (r3.m8524o().m8449e() == false) goto L31;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m8394a(okhttp3.C19977ad r3, okhttp3.C19971ab r4) {
        /*
            int r0 = r3.m8536c()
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
            java.lang.String r0 = r3.m8537b(r0)
            if (r0 != 0) goto L5a
            okhttp3.d r0 = r3.m8524o()
            int r0 = r0.m8451c()
            r1 = -1
            if (r0 != r1) goto L5a
            okhttp3.d r0 = r3.m8524o()
            boolean r0 = r0.m8448f()
            if (r0 != 0) goto L5a
            okhttp3.d r0 = r3.m8524o()
            boolean r0 = r0.m8449e()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            okhttp3.d r3 = r3.m8524o()
            boolean r3 = r3.m8452b()
            if (r3 != 0) goto L6f
            okhttp3.d r3 = r4.m8563g()
            boolean r3 = r3.m8452b()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p527b.C20014c.m8394a(okhttp3.ad, okhttp3.ab):boolean");
    }

    /* renamed from: okhttp3.internal.b.c$a */
    /* loaded from: classes.dex */
    public static class C20015a {

        /* renamed from: a */
        final long f61604a;

        /* renamed from: b */
        final C19971ab f61605b;

        /* renamed from: c */
        final C19977ad f61606c;

        /* renamed from: d */
        private Date f61607d;

        /* renamed from: e */
        private String f61608e;

        /* renamed from: f */
        private Date f61609f;

        /* renamed from: g */
        private String f61610g;

        /* renamed from: h */
        private Date f61611h;

        /* renamed from: i */
        private long f61612i;

        /* renamed from: j */
        private long f61613j;

        /* renamed from: k */
        private String f61614k;

        /* renamed from: l */
        private int f61615l;

        public C20015a(long j, C19971ab abVar, C19977ad adVar) {
            this.f61615l = -1;
            this.f61604a = j;
            this.f61605b = abVar;
            this.f61606c = adVar;
            if (adVar != null) {
                this.f61612i = adVar.m8523p();
                this.f61613j = adVar.m8522q();
                C20154u g = adVar.m8532g();
                int a = g.m7750a();
                for (int i = 0; i < a; i++) {
                    String a2 = g.m7749a(i);
                    String b = g.m7742b(i);
                    if ("Date".equalsIgnoreCase(a2)) {
                        this.f61607d = C20046d.m8238a(b);
                        this.f61608e = b;
                    } else if ("Expires".equalsIgnoreCase(a2)) {
                        this.f61611h = C20046d.m8238a(b);
                    } else if ("Last-Modified".equalsIgnoreCase(a2)) {
                        this.f61609f = C20046d.m8238a(b);
                        this.f61610g = b;
                    } else if ("ETag".equalsIgnoreCase(a2)) {
                        this.f61614k = b;
                    } else if (C20552k.f63474W.equalsIgnoreCase(a2)) {
                        this.f61615l = C20048e.m8222b(b, -1);
                    }
                }
            }
        }

        /* renamed from: a */
        public C20014c m8393a() {
            C20014c b = m8391b();
            return (b.f61602a == null || !this.f61605b.m8563g().m8444j()) ? b : new C20014c(null, null);
        }

        /* renamed from: b */
        private C20014c m8391b() {
            if (this.f61606c == null) {
                return new C20014c(this.f61605b, null);
            }
            if (this.f61605b.m8562h() && this.f61606c.m8533f() == null) {
                return new C20014c(this.f61605b, null);
            }
            if (!C20014c.m8394a(this.f61606c, this.f61605b)) {
                return new C20014c(this.f61605b, null);
            }
            C19997d g = this.f61605b.m8563g();
            if (g.m8454a() || m8392a(this.f61605b)) {
                return new C20014c(this.f61605b, null);
            }
            C19997d o = this.f61606c.m8524o();
            long d = m8389d();
            long c = m8390c();
            if (g.m8451c() != -1) {
                c = Math.min(c, TimeUnit.SECONDS.toMillis(g.m8451c()));
            }
            long j = 0;
            long millis = g.m8445i() != -1 ? TimeUnit.SECONDS.toMillis(g.m8445i()) : 0L;
            if (!o.m8447g() && g.m8446h() != -1) {
                j = TimeUnit.SECONDS.toMillis(g.m8446h());
            }
            if (!o.m8454a()) {
                long j2 = millis + d;
                if (j2 < j + c) {
                    C19977ad.C19978a i = this.f61606c.m8530i();
                    if (j2 >= c) {
                        i.m8507b(C20552k.f63620j, "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (d > 86400000 && m8388e()) {
                        i.m8507b(C20552k.f63620j, "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new C20014c(null, i.m8521a());
                }
            }
            String str = this.f61614k;
            String str2 = "If-Modified-Since";
            if (str != null) {
                str2 = "If-None-Match";
            } else if (this.f61609f != null) {
                str = this.f61610g;
            } else if (this.f61607d == null) {
                return new C20014c(this.f61605b, null);
            } else {
                str = this.f61608e;
            }
            C20154u.C20155a d2 = this.f61605b.m8567c().m7738d();
            AbstractC20008a.f61594a.mo7558a(d2, str2, str);
            return new C20014c(this.f61605b.m8564f().m8552a(d2.m7735a()).m8544d(), this.f61606c);
        }

        /* renamed from: c */
        private long m8390c() {
            long j;
            long j2;
            C19997d o = this.f61606c.m8524o();
            if (o.m8451c() != -1) {
                return TimeUnit.SECONDS.toMillis(o.m8451c());
            }
            if (this.f61611h != null) {
                Date date = this.f61607d;
                if (date != null) {
                    j2 = date.getTime();
                } else {
                    j2 = this.f61613j;
                }
                long time = this.f61611h.getTime() - j2;
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f61609f == null || this.f61606c.m8542a().m8572a().m7685p() != null) {
                return 0L;
            } else {
                Date date2 = this.f61607d;
                if (date2 != null) {
                    j = date2.getTime();
                } else {
                    j = this.f61612i;
                }
                long time2 = j - this.f61609f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        /* renamed from: d */
        private long m8389d() {
            Date date = this.f61607d;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f61613j - date.getTime());
            }
            if (this.f61615l != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(this.f61615l));
            }
            long j2 = this.f61613j;
            return j + (j2 - this.f61612i) + (this.f61604a - j2);
        }

        /* renamed from: e */
        private boolean m8388e() {
            return this.f61606c.m8524o().m8451c() == -1 && this.f61611h == null;
        }

        /* renamed from: a */
        private static boolean m8392a(C19971ab abVar) {
            return (abVar.m8570a("If-Modified-Since") == null && abVar.m8570a("If-None-Match") == null) ? false : true;
        }
    }
}
