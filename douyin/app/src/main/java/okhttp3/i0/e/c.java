package okhttp3.i0.e;

import com.lzy.okgo.model.HttpHeaders;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.i0.g.d;
import okhttp3.i0.g.e;
import okhttp3.u;

/* compiled from: CacheStrategy.java */
/* loaded from: classes2.dex */
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final b0 f10353a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final d0 f10354b;

    c(b0 b0Var, d0 d0Var) {
        this.f10353a = b0Var;
        this.f10354b = d0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        if (r3.R().b() == false) goto L_0x0059;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(okhttp3.d0 r3, okhttp3.b0 r4) {
        /*
            int r0 = r3.U()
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
            okhttp3.d r0 = r3.R()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L_0x005a
            okhttp3.d r0 = r3.R()
            boolean r0 = r0.c()
            if (r0 != 0) goto L_0x005a
            okhttp3.d r0 = r3.R()
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            return r2
        L_0x005a:
            okhttp3.d r3 = r3.R()
            boolean r3 = r3.i()
            if (r3 != 0) goto L_0x006f
            okhttp3.d r3 = r4.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L_0x006f
            r2 = 1
        L_0x006f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.i0.e.c.a(okhttp3.d0, okhttp3.b0):boolean");
    }

    /* compiled from: CacheStrategy.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final long f10355a;

        /* renamed from: b  reason: collision with root package name */
        final b0 f10356b;

        /* renamed from: c  reason: collision with root package name */
        final d0 f10357c;

        /* renamed from: d  reason: collision with root package name */
        private Date f10358d;
        private String e;
        private Date f;
        private String g;
        private Date h;
        private long i;
        private long j;
        private String k;
        private int l;

        public a(long j, b0 b0Var, d0 d0Var) {
            this.l = -1;
            this.f10355a = j;
            this.f10356b = b0Var;
            this.f10357c = d0Var;
            if (d0Var != null) {
                this.i = d0Var.g0();
                this.j = d0Var.e0();
                u W = d0Var.W();
                int d2 = W.d();
                for (int i = 0; i < d2; i++) {
                    String a2 = W.a(i);
                    String b2 = W.b(i);
                    if (HttpHeaders.HEAD_KEY_DATE.equalsIgnoreCase(a2)) {
                        this.f10358d = d.a(b2);
                        this.e = b2;
                    } else if (HttpHeaders.HEAD_KEY_EXPIRES.equalsIgnoreCase(a2)) {
                        this.h = d.a(b2);
                    } else if (HttpHeaders.HEAD_KEY_LAST_MODIFIED.equalsIgnoreCase(a2)) {
                        this.f = d.a(b2);
                        this.g = b2;
                    } else if (HttpHeaders.HEAD_KEY_E_TAG.equalsIgnoreCase(a2)) {
                        this.k = b2;
                    } else if ("Age".equalsIgnoreCase(a2)) {
                        this.l = e.a(b2, -1);
                    }
                }
            }
        }

        private long b() {
            Date date = this.f10358d;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.j - date.getTime());
            }
            int i = this.l;
            if (i != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(i));
            }
            long j2 = this.j;
            return j + (j2 - this.i) + (this.f10355a - j2);
        }

        private long c() {
            long j;
            long j2;
            okhttp3.d R = this.f10357c.R();
            if (R.d() != -1) {
                return TimeUnit.SECONDS.toMillis(R.d());
            }
            if (this.h != null) {
                Date date = this.f10358d;
                if (date != null) {
                    j2 = date.getTime();
                } else {
                    j2 = this.j;
                }
                long time = this.h.getTime() - j2;
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f == null || this.f10357c.f0().h().o() != null) {
                return 0L;
            } else {
                Date date2 = this.f10358d;
                if (date2 != null) {
                    j = date2.getTime();
                } else {
                    j = this.i;
                }
                long time2 = j - this.f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        private c d() {
            if (this.f10357c == null) {
                return new c(this.f10356b, null);
            }
            if (this.f10356b.d() && this.f10357c.V() == null) {
                return new c(this.f10356b, null);
            }
            if (!c.a(this.f10357c, this.f10356b)) {
                return new c(this.f10356b, null);
            }
            okhttp3.d b2 = this.f10356b.b();
            if (b2.h() || a(this.f10356b)) {
                return new c(this.f10356b, null);
            }
            okhttp3.d R = this.f10357c.R();
            long b3 = b();
            long c2 = c();
            if (b2.d() != -1) {
                c2 = Math.min(c2, TimeUnit.SECONDS.toMillis(b2.d()));
            }
            long j = 0;
            long millis = b2.f() != -1 ? TimeUnit.SECONDS.toMillis(b2.f()) : 0L;
            if (!R.g() && b2.e() != -1) {
                j = TimeUnit.SECONDS.toMillis(b2.e());
            }
            if (!R.h()) {
                long j2 = millis + b3;
                if (j2 < j + c2) {
                    d0.a b0 = this.f10357c.b0();
                    if (j2 >= c2) {
                        b0.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (b3 > 86400000 && e()) {
                        b0.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, b0.a());
                }
            }
            String str = this.k;
            String str2 = HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE;
            if (str != null) {
                str2 = HttpHeaders.HEAD_KEY_IF_NONE_MATCH;
            } else if (this.f != null) {
                str = this.g;
            } else if (this.f10358d == null) {
                return new c(this.f10356b, null);
            } else {
                str = this.e;
            }
            u.a c3 = this.f10356b.c().c();
            okhttp3.i0.a.f10347a.a(c3, str2, str);
            return new c(this.f10356b.f().a(c3.a()).a(), this.f10357c);
        }

        private boolean e() {
            return this.f10357c.R().d() == -1 && this.h == null;
        }

        public c a() {
            c d2 = d();
            return (d2.f10353a == null || !this.f10356b.b().k()) ? d2 : new c(null, null);
        }

        private static boolean a(b0 b0Var) {
            return (b0Var.a(HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE) == null && b0Var.a(HttpHeaders.HEAD_KEY_IF_NONE_MATCH) == null) ? false : true;
        }
    }
}
