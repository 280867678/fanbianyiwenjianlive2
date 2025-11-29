package p451h.p452k0.p454d;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7651c0;
import p451h.C7653d;
import p451h.C7663e0;
import p451h.C7914v;
import p451h.p452k0.C7687b;
import p451h.p452k0.p457g.C7745c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.k0.d.c */
/* loaded from: classes2.dex */
public final class C7696c {

    /* renamed from: a */
    public static final C7697a f30333a = new C7697a(null);

    /* renamed from: b */
    private final C7651c0 f30334b;

    /* renamed from: c */
    private final C7663e0 f30335c;

    /* renamed from: h.k0.d.c$a */
    /* loaded from: classes2.dex */
    public static final class C7697a {
        private C7697a() {
        }

        public /* synthetic */ C7697a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final boolean m1578a(C7663e0 c7663e0, C7651c0 c7651c0) {
            C7603l.m1980e(c7663e0, "response");
            C7603l.m1980e(c7651c0, "request");
            int m1731E = c7663e0.m1731E();
            if (m1731E != 200 && m1731E != 410 && m1731E != 414 && m1731E != 501 && m1731E != 203 && m1731E != 204) {
                if (m1731E != 307) {
                    if (m1731E != 308 && m1731E != 404 && m1731E != 405) {
                        switch (m1731E) {
                            case IjkMediaCodecInfo.RANK_SECURE /* 300 */:
                            case 301:
                                break;
                            case 302:
                                break;
                            default:
                                return false;
                        }
                    }
                }
                if (C7663e0.m1726J(c7663e0, "Expires", null, 2, null) == null && c7663e0.m1714d().m1764c() == -1 && !c7663e0.m1714d().m1765b() && !c7663e0.m1714d().m1766a()) {
                    return false;
                }
            }
            return !c7663e0.m1714d().m1759h() && !c7651c0.m1786b().m1759h();
        }
    }

    /* renamed from: h.k0.d.c$b */
    /* loaded from: classes2.dex */
    public static final class C7698b {

        /* renamed from: a */
        private Date f30336a;

        /* renamed from: b */
        private String f30337b;

        /* renamed from: c */
        private Date f30338c;

        /* renamed from: d */
        private String f30339d;

        /* renamed from: e */
        private Date f30340e;

        /* renamed from: f */
        private long f30341f;

        /* renamed from: g */
        private long f30342g;

        /* renamed from: h */
        private String f30343h;

        /* renamed from: i */
        private int f30344i;

        /* renamed from: j */
        private final long f30345j;

        /* renamed from: k */
        private final C7651c0 f30346k;

        /* renamed from: l */
        private final C7663e0 f30347l;

        public C7698b(long j, C7651c0 c7651c0, C7663e0 c7663e0) {
            boolean m2271m;
            boolean m2271m2;
            boolean m2271m3;
            boolean m2271m4;
            boolean m2271m5;
            C7603l.m1980e(c7651c0, "request");
            this.f30345j = j;
            this.f30346k = c7651c0;
            this.f30347l = c7663e0;
            this.f30344i = -1;
            if (c7663e0 != null) {
                this.f30341f = c7663e0.m1716T();
                this.f30342g = c7663e0.m1718R();
                C7914v m1725K = c7663e0.m1725K();
                int size = m1725K.size();
                for (int i = 0; i < size; i++) {
                    String m848c = m1725K.m848c(i);
                    String m845f = m1725K.m845f(i);
                    m2271m = C7464p.m2271m(m848c, "Date", true);
                    if (m2271m) {
                        this.f30336a = C7745c.m1346a(m845f);
                        this.f30337b = m845f;
                    } else {
                        m2271m2 = C7464p.m2271m(m848c, "Expires", true);
                        if (m2271m2) {
                            this.f30340e = C7745c.m1346a(m845f);
                        } else {
                            m2271m3 = C7464p.m2271m(m848c, "Last-Modified", true);
                            if (m2271m3) {
                                this.f30338c = C7745c.m1346a(m845f);
                                this.f30339d = m845f;
                            } else {
                                m2271m4 = C7464p.m2271m(m848c, "ETag", true);
                                if (m2271m4) {
                                    this.f30343h = m845f;
                                } else {
                                    m2271m5 = C7464p.m2271m(m848c, "Age", true);
                                    if (m2271m5) {
                                        this.f30344i = C7687b.m1622T(m845f, -1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        private final long m1577a() {
            Date date = this.f30336a;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f30342g - date.getTime());
            }
            int i = this.f30344i;
            if (i != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(i));
            }
            long j2 = this.f30342g;
            return j + (j2 - this.f30341f) + (this.f30345j - j2);
        }

        /* renamed from: c */
        private final C7696c m1575c() {
            if (this.f30347l == null) {
                return new C7696c(this.f30346k, null);
            }
            if ((!this.f30346k.m1781g() || this.f30347l.m1729G() != null) && C7696c.f30333a.m1578a(this.f30347l, this.f30346k)) {
                C7653d m1786b = this.f30346k.m1786b();
                if (m1786b.m1760g() || m1573e(this.f30346k)) {
                    return new C7696c(this.f30346k, null);
                }
                C7653d m1714d = this.f30347l.m1714d();
                long m1577a = m1577a();
                long m1574d = m1574d();
                if (m1786b.m1764c() != -1) {
                    m1574d = Math.min(m1574d, TimeUnit.SECONDS.toMillis(m1786b.m1764c()));
                }
                long j = 0;
                long millis = m1786b.m1762e() != -1 ? TimeUnit.SECONDS.toMillis(m1786b.m1762e()) : 0L;
                if (!m1714d.m1761f() && m1786b.m1763d() != -1) {
                    j = TimeUnit.SECONDS.toMillis(m1786b.m1763d());
                }
                if (!m1714d.m1760g()) {
                    long j2 = millis + m1577a;
                    if (j2 < j + m1574d) {
                        C7663e0.C7664a m1721O = this.f30347l.m1721O();
                        if (j2 >= m1574d) {
                            m1721O.m1712a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (m1577a > 86400000 && m1572f()) {
                            m1721O.m1712a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new C7696c(null, m1721O.m1710c());
                    }
                }
                String str = this.f30343h;
                String str2 = "If-Modified-Since";
                if (str != null) {
                    str2 = "If-None-Match";
                } else if (this.f30338c != null) {
                    str = this.f30339d;
                } else if (this.f30336a == null) {
                    return new C7696c(this.f30346k, null);
                } else {
                    str = this.f30337b;
                }
                C7914v.C7915a m847d = this.f30346k.m1782f().m847d();
                C7603l.m1982c(str);
                m847d.m840d(str2, str);
                return new C7696c(this.f30346k.m1779i().m1773d(m847d.m838f()).m1776a(), this.f30347l);
            }
            return new C7696c(this.f30346k, null);
        }

        /* renamed from: d */
        private final long m1574d() {
            C7663e0 c7663e0 = this.f30347l;
            C7603l.m1982c(c7663e0);
            C7653d m1714d = c7663e0.m1714d();
            if (m1714d.m1764c() != -1) {
                return TimeUnit.SECONDS.toMillis(m1714d.m1764c());
            }
            Date date = this.f30340e;
            if (date != null) {
                Date date2 = this.f30336a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f30342g);
                if (time <= 0) {
                    return 0L;
                }
                return time;
            } else if (this.f30338c == null || this.f30347l.m1717S().m1777k().m812o() != null) {
                return 0L;
            } else {
                Date date3 = this.f30336a;
                long time2 = date3 != null ? date3.getTime() : this.f30341f;
                Date date4 = this.f30338c;
                C7603l.m1982c(date4);
                long time3 = time2 - date4.getTime();
                if (time3 <= 0) {
                    return 0L;
                }
                return time3 / 10;
            }
        }

        /* renamed from: e */
        private final boolean m1573e(C7651c0 c7651c0) {
            return (c7651c0.m1784d("If-Modified-Since") == null && c7651c0.m1784d("If-None-Match") == null) ? false : true;
        }

        /* renamed from: f */
        private final boolean m1572f() {
            C7663e0 c7663e0 = this.f30347l;
            C7603l.m1982c(c7663e0);
            return c7663e0.m1714d().m1764c() == -1 && this.f30340e == null;
        }

        /* renamed from: b */
        public final C7696c m1576b() {
            C7696c m1575c = m1575c();
            return (m1575c.m1579b() == null || !this.f30346k.m1786b().m1758i()) ? m1575c : new C7696c(null, null);
        }
    }

    public C7696c(C7651c0 c7651c0, C7663e0 c7663e0) {
        this.f30334b = c7651c0;
        this.f30335c = c7663e0;
    }

    /* renamed from: a */
    public final C7663e0 m1580a() {
        return this.f30335c;
    }

    /* renamed from: b */
    public final C7651c0 m1579b() {
        return this.f30334b;
    }
}
