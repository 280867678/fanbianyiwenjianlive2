package p054c.p055a.p056a;

import cn.jiguang.internal.JConstants;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import p054c.CacheControl;
import p054c.Headers;
import p054c.Request;
import p054c.Response;
import p054c.p055a.Internal;
import p054c.p055a.p058c.HttpDate;
import p054c.p055a.p058c.HttpHeaders;

/* renamed from: c.a.a.c */
/* loaded from: classes.dex */
public final class CacheStrategy {
    @Nullable

    /* renamed from: a */
    public final Request f4432a;
    @Nullable

    /* renamed from: b */
    public final Response f4433b;

    CacheStrategy(Request aaVar, Response acVar) {
        this.f4432a = aaVar;
        this.f4433b = acVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (r3.m21165i().m21126d() == false) goto L_0x0046;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m21557a(p054c.Response r3, p054c.Request r4) {
        /*
            int r0 = r3.m21172b()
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
            java.lang.String r0 = r3.m21174a(r0)
            if (r0 != 0) goto L_0x0030
            c.d r0 = r3.m21165i()
            int r0 = r0.m21127c()
            r2 = -1
            if (r0 != r2) goto L_0x0030
            c.d r0 = r3.m21165i()
            boolean r0 = r0.m21125e()
            if (r0 != 0) goto L_0x0030
            c.d r0 = r3.m21165i()
            boolean r0 = r0.m21126d()
            if (r0 == 0) goto L_0x0046
        L_0x0030:
            c.d r3 = r3.m21165i()
            boolean r3 = r3.m21128b()
            if (r3 != 0) goto L_0x0045
            c.d r3 = r4.m21189g()
            boolean r3 = r3.m21128b()
            if (r3 != 0) goto L_0x0045
            r1 = 1
        L_0x0045:
            return r1
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p054c.p055a.p056a.CacheStrategy.m21557a(c.ac, c.aa):boolean");
    }

    /* compiled from: CacheStrategy.java */
    /* renamed from: c.a.a.c$a */
    /* loaded from: classes.dex */
    public static class C0828a {

        /* renamed from: a */
        final long f4434a;

        /* renamed from: b */
        final Request f4435b;

        /* renamed from: c */
        final Response f4436c;

        /* renamed from: d */
        private Date f4437d;

        /* renamed from: e */
        private String f4438e;

        /* renamed from: f */
        private Date f4439f;

        /* renamed from: g */
        private String f4440g;

        /* renamed from: h */
        private Date f4441h;

        /* renamed from: i */
        private long f4442i;

        /* renamed from: j */
        private long f4443j;

        /* renamed from: k */
        private String f4444k;

        /* renamed from: l */
        private int f4445l;

        public C0828a(long j, Request aaVar, Response acVar) {
            this.f4445l = -1;
            this.f4434a = j;
            this.f4435b = aaVar;
            this.f4436c = acVar;
            if (acVar != null) {
                this.f4442i = acVar.m21164j();
                this.f4443j = acVar.m21163k();
                Headers f = acVar.m21168f();
                int a = f.m21048a();
                for (int i = 0; i < a; i++) {
                    String a2 = f.m21047a(i);
                    String b = f.m21042b(i);
                    if (HttpConstants.Header.DATE.equalsIgnoreCase(a2)) {
                        this.f4437d = HttpDate.m21455a(b);
                        this.f4438e = b;
                    } else if (COSRequestHeaderKey.EXPIRES.equalsIgnoreCase(a2)) {
                        this.f4441h = HttpDate.m21455a(b);
                    } else if ("Last-Modified".equalsIgnoreCase(a2)) {
                        this.f4439f = HttpDate.m21455a(b);
                        this.f4440g = b;
                    } else if ("ETag".equalsIgnoreCase(a2)) {
                        this.f4444k = b;
                    } else if ("Age".equalsIgnoreCase(a2)) {
                        this.f4445l = HttpHeaders.m21445b(b, -1);
                    }
                }
            }
        }

        /* renamed from: a */
        public CacheStrategy m21556a() {
            CacheStrategy b = m21554b();
            return (b.f4432a == null || !this.f4435b.m21189g().m21121i()) ? b : new CacheStrategy(null, null);
        }

        /* renamed from: b */
        private CacheStrategy m21554b() {
            String str;
            if (this.f4436c == null) {
                return new CacheStrategy(this.f4435b, null);
            }
            if (this.f4435b.m21188h() && this.f4436c.m21169e() == null) {
                return new CacheStrategy(this.f4435b, null);
            }
            if (!CacheStrategy.m21557a(this.f4436c, this.f4435b)) {
                return new CacheStrategy(this.f4435b, null);
            }
            CacheControl g = this.f4435b.m21189g();
            if (g.m21130a() || m21555a(this.f4435b)) {
                return new CacheStrategy(this.f4435b, null);
            }
            long d = m21552d();
            long c = m21553c();
            if (g.m21127c() != -1) {
                c = Math.min(c, TimeUnit.SECONDS.toMillis(g.m21127c()));
            }
            long j = 0;
            long millis = g.m21122h() != -1 ? TimeUnit.SECONDS.toMillis(g.m21122h()) : 0L;
            CacheControl i = this.f4436c.m21165i();
            if (!i.m21124f() && g.m21123g() != -1) {
                j = TimeUnit.SECONDS.toMillis(g.m21123g());
            }
            if (!i.m21130a()) {
                long j2 = millis + d;
                if (j2 < j + c) {
                    Response.C0876a h = this.f4436c.m21166h();
                    if (j2 >= c) {
                        h.m21151a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (d > JConstants.DAY && m21551e()) {
                        h.m21151a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new CacheStrategy(null, h.m21162a());
                }
            }
            String str2 = this.f4444k;
            if (str2 != null) {
                str = COSRequestHeaderKey.IF_NONE_MATCH;
            } else if (this.f4439f != null) {
                str = COSRequestHeaderKey.IF_MODIFIED_SINCE;
                str2 = this.f4440g;
            } else if (this.f4437d == null) {
                return new CacheStrategy(this.f4435b, null);
            } else {
                str = COSRequestHeaderKey.IF_MODIFIED_SINCE;
                str2 = this.f4438e;
            }
            Headers.C0892a b = this.f4435b.m21193c().m21043b();
            Internal.f4425a.mo20919a(b, str, str2);
            return new CacheStrategy(this.f4435b.m21190f().m21184a(b.m21039a()).m21178b(), this.f4436c);
        }

        /* renamed from: c */
        private long m21553c() {
            long j;
            long j2;
            CacheControl i = this.f4436c.m21165i();
            if (i.m21127c() != -1) {
                return TimeUnit.SECONDS.toMillis(i.m21127c());
            }
            if (this.f4441h != null) {
                Date date = this.f4437d;
                if (date != null) {
                    j2 = date.getTime();
                } else {
                    j2 = this.f4443j;
                }
                long time = this.f4441h.getTime() - j2;
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f4439f == null || this.f4436c.m21175a().m21196a().m21004l() != null) {
                return 0L;
            } else {
                Date date2 = this.f4437d;
                if (date2 != null) {
                    j = date2.getTime();
                } else {
                    j = this.f4442i;
                }
                long time2 = j - this.f4439f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        /* renamed from: d */
        private long m21552d() {
            Date date = this.f4437d;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f4443j - date.getTime());
            }
            if (this.f4445l != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(this.f4445l));
            }
            long j2 = this.f4443j;
            return j + (j2 - this.f4442i) + (this.f4434a - j2);
        }

        /* renamed from: e */
        private boolean m21551e() {
            return this.f4436c.m21165i().m21127c() == -1 && this.f4441h == null;
        }

        /* renamed from: a */
        private static boolean m21555a(Request aaVar) {
            return (aaVar.m21195a(COSRequestHeaderKey.IF_MODIFIED_SINCE) == null && aaVar.m21195a(COSRequestHeaderKey.IF_NONE_MATCH) == null) ? false : true;
        }
    }
}
