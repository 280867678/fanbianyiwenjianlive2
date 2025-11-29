package p446h.p447i0.p449d;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7308c0;
import p446h.C7310d;
import p446h.C7320e0;
import p446h.C7550v;
import p446h.p447i0.C7340b;
import p446h.p447i0.p452g.C7397c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.i0.d.c */
/* loaded from: classes2.dex */
public final class C7349c {

    /* renamed from: a */
    public static final C7350a f29573a = new C7350a(null);

    /* renamed from: b */
    private final C7308c0 f29574b;

    /* renamed from: c */
    private final C7320e0 f29575c;

    /* renamed from: h.i0.d.c$a */
    /* loaded from: classes2.dex */
    public static final class C7350a {
        private C7350a() {
        }

        public /* synthetic */ C7350a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final boolean m1476a(C7320e0 c7320e0, C7308c0 c7308c0) {
            C7261l.m1863e(c7320e0, "response");
            C7261l.m1863e(c7308c0, "request");
            int m1620C = c7320e0.m1620C();
            if (m1620C != 200 && m1620C != 410 && m1620C != 414 && m1620C != 501 && m1620C != 203 && m1620C != 204) {
                if (m1620C != 307) {
                    if (m1620C != 308 && m1620C != 404 && m1620C != 405) {
                        switch (m1620C) {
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
                if (C7320e0.m1615H(c7320e0, "Expires", null, 2, null) == null && c7320e0.m1603d().m1650c() == -1 && !c7320e0.m1603d().m1651b() && !c7320e0.m1603d().m1652a()) {
                    return false;
                }
            }
            return !c7320e0.m1603d().m1645h() && !c7308c0.m1672b().m1645h();
        }
    }

    /* renamed from: h.i0.d.c$b */
    /* loaded from: classes2.dex */
    public static final class C7351b {

        /* renamed from: a */
        private Date f29576a;

        /* renamed from: b */
        private String f29577b;

        /* renamed from: c */
        private Date f29578c;

        /* renamed from: d */
        private String f29579d;

        /* renamed from: e */
        private Date f29580e;

        /* renamed from: f */
        private long f29581f;

        /* renamed from: g */
        private long f29582g;

        /* renamed from: h */
        private String f29583h;

        /* renamed from: i */
        private int f29584i;

        /* renamed from: j */
        private final long f29585j;

        /* renamed from: k */
        private final C7308c0 f29586k;

        /* renamed from: l */
        private final C7320e0 f29587l;

        public C7351b(long j, C7308c0 c7308c0, C7320e0 c7320e0) {
            boolean m2145m;
            boolean m2145m2;
            boolean m2145m3;
            boolean m2145m4;
            boolean m2145m5;
            C7261l.m1863e(c7308c0, "request");
            this.f29585j = j;
            this.f29586k = c7308c0;
            this.f29587l = c7320e0;
            this.f29584i = -1;
            if (c7320e0 != null) {
                this.f29581f = c7320e0.m1605R();
                this.f29582g = c7320e0.m1607P();
                C7550v m1614I = c7320e0.m1614I();
                int size = m1614I.size();
                for (int i = 0; i < size; i++) {
                    String m800c = m1614I.m800c(i);
                    String m797f = m1614I.m797f(i);
                    m2145m = C7122p.m2145m(m800c, "Date", true);
                    if (m2145m) {
                        this.f29576a = C7397c.m1247a(m797f);
                        this.f29577b = m797f;
                    } else {
                        m2145m2 = C7122p.m2145m(m800c, "Expires", true);
                        if (m2145m2) {
                            this.f29580e = C7397c.m1247a(m797f);
                        } else {
                            m2145m3 = C7122p.m2145m(m800c, "Last-Modified", true);
                            if (m2145m3) {
                                this.f29578c = C7397c.m1247a(m797f);
                                this.f29579d = m797f;
                            } else {
                                m2145m4 = C7122p.m2145m(m800c, "ETag", true);
                                if (m2145m4) {
                                    this.f29583h = m797f;
                                } else {
                                    m2145m5 = C7122p.m2145m(m800c, "Age", true);
                                    if (m2145m5) {
                                        this.f29584i = C7340b.m1520R(m797f, -1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        private final long m1475a() {
            Date date = this.f29576a;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f29582g - date.getTime());
            }
            int i = this.f29584i;
            if (i != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(i));
            }
            long j2 = this.f29582g;
            return j + (j2 - this.f29581f) + (this.f29585j - j2);
        }

        /* renamed from: c */
        private final C7349c m1473c() {
            if (this.f29587l == null) {
                return new C7349c(this.f29586k, null);
            }
            if ((!this.f29586k.m1667g() || this.f29587l.m1618E() != null) && C7349c.f29573a.m1476a(this.f29587l, this.f29586k)) {
                C7310d m1672b = this.f29586k.m1672b();
                if (m1672b.m1646g() || m1471e(this.f29586k)) {
                    return new C7349c(this.f29586k, null);
                }
                C7310d m1603d = this.f29587l.m1603d();
                long m1475a = m1475a();
                long m1472d = m1472d();
                if (m1672b.m1650c() != -1) {
                    m1472d = Math.min(m1472d, TimeUnit.SECONDS.toMillis(m1672b.m1650c()));
                }
                long j = 0;
                long millis = m1672b.m1648e() != -1 ? TimeUnit.SECONDS.toMillis(m1672b.m1648e()) : 0L;
                if (!m1603d.m1647f() && m1672b.m1649d() != -1) {
                    j = TimeUnit.SECONDS.toMillis(m1672b.m1649d());
                }
                if (!m1603d.m1646g()) {
                    long j2 = millis + m1475a;
                    if (j2 < j + m1472d) {
                        C7320e0.C7321a m1610M = this.f29587l.m1610M();
                        if (j2 >= m1472d) {
                            m1610M.m1601a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (m1475a > 86400000 && m1470f()) {
                            m1610M.m1601a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new C7349c(null, m1610M.m1599c());
                    }
                }
                String str = this.f29583h;
                String str2 = "If-Modified-Since";
                if (str != null) {
                    str2 = "If-None-Match";
                } else if (this.f29578c != null) {
                    str = this.f29579d;
                } else if (this.f29576a == null) {
                    return new C7349c(this.f29586k, null);
                } else {
                    str = this.f29577b;
                }
                C7550v.C7551a m799d = this.f29586k.m1668f().m799d();
                C7261l.m1865c(str);
                m799d.m792d(str2, str);
                return new C7349c(this.f29586k.m1665i().m1659d(m799d.m790f()).m1662a(), this.f29587l);
            }
            return new C7349c(this.f29586k, null);
        }

        /* renamed from: d */
        private final long m1472d() {
            C7320e0 c7320e0 = this.f29587l;
            C7261l.m1865c(c7320e0);
            C7310d m1603d = c7320e0.m1603d();
            if (m1603d.m1650c() != -1) {
                return TimeUnit.SECONDS.toMillis(m1603d.m1650c());
            }
            Date date = this.f29580e;
            if (date != null) {
                Date date2 = this.f29576a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f29582g);
                if (time <= 0) {
                    return 0L;
                }
                return time;
            } else if (this.f29578c == null || this.f29587l.m1606Q().m1663k().m764o() != null) {
                return 0L;
            } else {
                Date date3 = this.f29576a;
                long time2 = date3 != null ? date3.getTime() : this.f29581f;
                Date date4 = this.f29578c;
                C7261l.m1865c(date4);
                long time3 = time2 - date4.getTime();
                if (time3 <= 0) {
                    return 0L;
                }
                return time3 / 10;
            }
        }

        /* renamed from: e */
        private final boolean m1471e(C7308c0 c7308c0) {
            return (c7308c0.m1670d("If-Modified-Since") == null && c7308c0.m1670d("If-None-Match") == null) ? false : true;
        }

        /* renamed from: f */
        private final boolean m1470f() {
            C7320e0 c7320e0 = this.f29587l;
            C7261l.m1865c(c7320e0);
            return c7320e0.m1603d().m1650c() == -1 && this.f29580e == null;
        }

        /* renamed from: b */
        public final C7349c m1474b() {
            C7349c m1473c = m1473c();
            return (m1473c.m1477b() == null || !this.f29586k.m1672b().m1644i()) ? m1473c : new C7349c(null, null);
        }
    }

    public C7349c(C7308c0 c7308c0, C7320e0 c7320e0) {
        this.f29574b = c7308c0;
        this.f29575c = c7320e0;
    }

    /* renamed from: a */
    public final C7320e0 m1478a() {
        return this.f29575c;
    }

    /* renamed from: b */
    public final C7308c0 m1477b() {
        return this.f29574b;
    }
}
