package g.k0.f;

import com.duoduo.util.t;
import g.c0;
import g.e0;
import g.k0.i.d;
import g.k0.i.e;
import g.u;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: CacheStrategy.java */
/* loaded from: classes.dex */
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final c0 f11897a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final e0 f11898b;

    c(c0 c0Var, e0 e0Var) {
        this.f11897a = c0Var;
        this.f11898b = e0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        if (r3.A().b() == false) goto L_0x0059;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(g.e0 r3, g.c0 r4) {
        /*
            int r0 = r3.D()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L_0x005a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L_0x0031
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L_0x005a
            switch(r0) {
                case 300: goto L_0x005a;
                case 301: goto L_0x005a;
                case 302: goto L_0x0031;
                default: goto L_0x0030;
            }
        L_0x0030:
            goto L_0x0059
        L_0x0031:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.e(r0)
            if (r0 != 0) goto L_0x005a
            g.d r0 = r3.A()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L_0x005a
            g.d r0 = r3.A()
            boolean r0 = r0.c()
            if (r0 != 0) goto L_0x005a
            g.d r0 = r3.A()
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            return r2
        L_0x005a:
            g.d r3 = r3.A()
            boolean r3 = r3.i()
            if (r3 != 0) goto L_0x006f
            g.d r3 = r4.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L_0x006f
            r2 = 1
        L_0x006f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: g.k0.f.c.a(g.e0, g.c0):boolean");
    }

    /* compiled from: CacheStrategy.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final long f11899a;

        /* renamed from: b  reason: collision with root package name */
        final c0 f11900b;

        /* renamed from: c  reason: collision with root package name */
        final e0 f11901c;

        /* renamed from: d  reason: collision with root package name */
        private Date f11902d;

        /* renamed from: e  reason: collision with root package name */
        private String f11903e;

        /* renamed from: f  reason: collision with root package name */
        private Date f11904f;

        /* renamed from: g  reason: collision with root package name */
        private String f11905g;

        /* renamed from: h  reason: collision with root package name */
        private Date f11906h;

        /* renamed from: i  reason: collision with root package name */
        private long f11907i;

        /* renamed from: j  reason: collision with root package name */
        private long f11908j;

        /* renamed from: k  reason: collision with root package name */
        private String f11909k;
        private int l;

        public a(long j2, c0 c0Var, e0 e0Var) {
            this.l = -1;
            this.f11899a = j2;
            this.f11900b = c0Var;
            this.f11901c = e0Var;
            if (e0Var != null) {
                this.f11907i = e0Var.P();
                this.f11908j = e0Var.N();
                u F = e0Var.F();
                int d2 = F.d();
                for (int i2 = 0; i2 < d2; i2++) {
                    String a2 = F.a(i2);
                    String b2 = F.b(i2);
                    if ("Date".equalsIgnoreCase(a2)) {
                        this.f11902d = d.a(b2);
                        this.f11903e = b2;
                    } else if ("Expires".equalsIgnoreCase(a2)) {
                        this.f11906h = d.a(b2);
                    } else if ("Last-Modified".equalsIgnoreCase(a2)) {
                        this.f11904f = d.a(b2);
                        this.f11905g = b2;
                    } else if ("ETag".equalsIgnoreCase(a2)) {
                        this.f11909k = b2;
                    } else if ("Age".equalsIgnoreCase(a2)) {
                        this.l = e.a(b2, -1);
                    }
                }
            }
        }

        private long b() {
            Date date = this.f11902d;
            long j2 = 0;
            if (date != null) {
                j2 = Math.max(0L, this.f11908j - date.getTime());
            }
            int i2 = this.l;
            if (i2 != -1) {
                j2 = Math.max(j2, TimeUnit.SECONDS.toMillis(i2));
            }
            long j3 = this.f11908j;
            return j2 + (j3 - this.f11907i) + (this.f11899a - j3);
        }

        private long c() {
            long j2;
            long j3;
            g.d A = this.f11901c.A();
            if (A.d() != -1) {
                return TimeUnit.SECONDS.toMillis(A.d());
            }
            if (this.f11906h != null) {
                Date date = this.f11902d;
                if (date != null) {
                    j3 = date.getTime();
                } else {
                    j3 = this.f11908j;
                }
                long time = this.f11906h.getTime() - j3;
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f11904f == null || this.f11901c.O().h().o() != null) {
                return 0L;
            } else {
                Date date2 = this.f11902d;
                if (date2 != null) {
                    j2 = date2.getTime();
                } else {
                    j2 = this.f11907i;
                }
                long time2 = j2 - this.f11904f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        private c d() {
            if (this.f11901c == null) {
                return new c(this.f11900b, null);
            }
            if (this.f11900b.d() && this.f11901c.E() == null) {
                return new c(this.f11900b, null);
            }
            if (!c.a(this.f11901c, this.f11900b)) {
                return new c(this.f11900b, null);
            }
            g.d b2 = this.f11900b.b();
            if (b2.h() || a(this.f11900b)) {
                return new c(this.f11900b, null);
            }
            g.d A = this.f11901c.A();
            long b3 = b();
            long c2 = c();
            if (b2.d() != -1) {
                c2 = Math.min(c2, TimeUnit.SECONDS.toMillis(b2.d()));
            }
            long j2 = 0;
            long millis = b2.f() != -1 ? TimeUnit.SECONDS.toMillis(b2.f()) : 0L;
            if (!A.g() && b2.e() != -1) {
                j2 = TimeUnit.SECONDS.toMillis(b2.e());
            }
            if (!A.h()) {
                long j3 = millis + b3;
                if (j3 < j2 + c2) {
                    e0.a K = this.f11901c.K();
                    if (j3 >= c2) {
                        K.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (b3 > t.T_MS_DAY && e()) {
                        K.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, K.a());
                }
            }
            String str = this.f11909k;
            String str2 = "If-Modified-Since";
            if (str != null) {
                str2 = "If-None-Match";
            } else if (this.f11904f != null) {
                str = this.f11905g;
            } else if (this.f11902d == null) {
                return new c(this.f11900b, null);
            } else {
                str = this.f11903e;
            }
            u.a c3 = this.f11900b.c().c();
            g.k0.a.instance.a(c3, str2, str);
            return new c(this.f11900b.f().a(c3.a()).a(), this.f11901c);
        }

        private boolean e() {
            return this.f11901c.A().d() == -1 && this.f11906h == null;
        }

        public c a() {
            c d2 = d();
            return (d2.f11897a == null || !this.f11900b.b().k()) ? d2 : new c(null, null);
        }

        private static boolean a(c0 c0Var) {
            return (c0Var.a("If-Modified-Since") == null && c0Var.a("If-None-Match") == null) ? false : true;
        }
    }
}
