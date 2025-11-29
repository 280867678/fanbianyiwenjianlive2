package p448h.p449i0.p451d;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7281c0;
import p448h.C7283d;
import p448h.C7293e0;
import p448h.C7523v;
import p448h.p449i0.C7313b;
import p448h.p449i0.p454g.C7370c;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.i0.d.c */
/* loaded from: classes2.dex */
public final class C7322c {

    /* renamed from: a */
    public static final C7323a f26724a = new C7323a(null);

    /* renamed from: b */
    private final C7281c0 f26725b;

    /* renamed from: c */
    private final C7293e0 f26726c;

    /* renamed from: h.i0.d.c$a */
    /* loaded from: classes2.dex */
    public static final class C7323a {
        private C7323a() {
        }

        public /* synthetic */ C7323a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final boolean mo25337a(C7293e0 c7293e0, C7281c0 c7281c0) {
            C7234l.m30617e(c7293e0, "response");
            C7234l.m30617e(c7281c0, "request");
            int mo25238C = c7293e0.mo25238C();
            if (mo25238C != 200 && mo25238C != 410 && mo25238C != 414 && mo25238C != 501 && mo25238C != 203 && mo25238C != 204) {
                if (mo25238C != 307) {
                    if (mo25238C != 308 && mo25238C != 404 && mo25238C != 405) {
                        switch (mo25238C) {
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
                if (C7293e0.m30890H(c7293e0, "Expires", null, 2, null) == null && c7293e0.mo25255d().mo25207c() == -1 && !c7293e0.mo25255d().mo25206b() && !c7293e0.mo25255d().mo25205a()) {
                    return false;
                }
            }
            return !c7293e0.mo25255d().mo25212h() && !c7281c0.mo25184b().mo25212h();
        }
    }

    /* renamed from: h.i0.d.c$b */
    /* loaded from: classes2.dex */
    public static final class C7324b {

        /* renamed from: a */
        private Date f26727a;

        /* renamed from: b */
        private String f26728b;

        /* renamed from: c */
        private Date f26729c;

        /* renamed from: d */
        private String f26730d;

        /* renamed from: e */
        private Date f26731e;

        /* renamed from: f */
        private long f26732f;

        /* renamed from: g */
        private long f26733g;

        /* renamed from: h */
        private String f26734h;

        /* renamed from: i */
        private int f26735i;

        /* renamed from: j */
        private final long f26736j;

        /* renamed from: k */
        private final C7281c0 f26737k;

        /* renamed from: l */
        private final C7293e0 f26738l;

        public C7324b(long j, C7281c0 c7281c0, C7293e0 c7293e0) {
            boolean m30315m;
            boolean m30315m2;
            boolean m30315m3;
            boolean m30315m4;
            boolean m30315m5;
            C7234l.m30617e(c7281c0, "request");
            this.f26736j = j;
            this.f26737k = c7281c0;
            this.f26738l = c7293e0;
            this.f26735i = -1;
            if (c7293e0 != null) {
                this.f26732f = c7293e0.mo25252R();
                this.f26733g = c7293e0.mo25250P();
                C7523v mo25243I = c7293e0.mo25243I();
                int size = mo25243I.size();
                for (int i = 0; i < size; i++) {
                    String mo25865c = mo25243I.mo25865c(i);
                    String mo25868f = mo25243I.mo25868f(i);
                    m30315m = C7095p.m30315m(mo25865c, "Date", true);
                    if (m30315m) {
                        this.f26727a = C7370c.m31287a(mo25868f);
                        this.f26728b = mo25868f;
                    } else {
                        m30315m2 = C7095p.m30315m(mo25865c, "Expires", true);
                        if (m30315m2) {
                            this.f26731e = C7370c.m31287a(mo25868f);
                        } else {
                            m30315m3 = C7095p.m30315m(mo25865c, "Last-Modified", true);
                            if (m30315m3) {
                                this.f26729c = C7370c.m31287a(mo25868f);
                                this.f26730d = mo25868f;
                            } else {
                                m30315m4 = C7095p.m30315m(mo25865c, "ETag", true);
                                if (m30315m4) {
                                    this.f26734h = mo25868f;
                                } else {
                                    m30315m5 = C7095p.m30315m(mo25865c, "Age", true);
                                    if (m30315m5) {
                                        this.f26735i = C7313b.m30994R(mo25868f, -1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        private final long m31041a() {
            Date date = this.f26727a;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.f26733g - date.getTime());
            }
            int i = this.f26735i;
            if (i != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(i));
            }
            long j2 = this.f26733g;
            return j + (j2 - this.f26732f) + (this.f26736j - j2);
        }

        /* renamed from: c */
        private final C7322c m31042c() {
            if (this.f26738l == null) {
                return new C7322c(this.f26737k, null);
            }
            if ((!this.f26737k.mo25189g() || this.f26738l.mo25240E() != null) && C7322c.f26724a.mo25337a(this.f26738l, this.f26737k)) {
                C7283d mo25184b = this.f26737k.mo25184b();
                if (mo25184b.mo25211g() || m31044e(this.f26737k)) {
                    return new C7322c(this.f26737k, null);
                }
                C7283d mo25255d = this.f26738l.mo25255d();
                long m31041a = m31041a();
                long m31043d = m31043d();
                if (mo25184b.mo25207c() != -1) {
                    m31043d = Math.min(m31043d, TimeUnit.SECONDS.toMillis(mo25184b.mo25207c()));
                }
                long j = 0;
                long millis = mo25184b.mo25209e() != -1 ? TimeUnit.SECONDS.toMillis(mo25184b.mo25209e()) : 0L;
                if (!mo25255d.mo25210f() && mo25184b.mo25208d() != -1) {
                    j = TimeUnit.SECONDS.toMillis(mo25184b.mo25208d());
                }
                if (!mo25255d.mo25211g()) {
                    long j2 = millis + m31041a;
                    if (j2 < j + m31043d) {
                        C7293e0.C7294a mo25247M = this.f26738l.mo25247M();
                        if (j2 >= m31043d) {
                            mo25247M.mo25258a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (m31041a > 86400000 && m31045f()) {
                            mo25247M.mo25258a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new C7322c(null, mo25247M.mo25260c());
                    }
                }
                String str = this.f26734h;
                String str2 = "If-Modified-Since";
                if (str != null) {
                    str2 = "If-None-Match";
                } else if (this.f26729c != null) {
                    str = this.f26730d;
                } else if (this.f26727a == null) {
                    return new C7322c(this.f26737k, null);
                } else {
                    str = this.f26728b;
                }
                C7523v.C7524a mo25866d = this.f26737k.mo25188f().mo25866d();
                C7234l.m30615c(str);
                mo25866d.mo25877d(str2, str);
                return new C7322c(this.f26737k.mo25191i().mo25198d(mo25866d.mo25879f()).mo25195a(), this.f26738l);
            }
            return new C7322c(this.f26737k, null);
        }

        /* renamed from: d */
        private final long m31043d() {
            C7293e0 c7293e0 = this.f26738l;
            C7234l.m30615c(c7293e0);
            C7283d mo25255d = c7293e0.mo25255d();
            if (mo25255d.mo25207c() != -1) {
                return TimeUnit.SECONDS.toMillis(mo25255d.mo25207c());
            }
            Date date = this.f26731e;
            if (date != null) {
                Date date2 = this.f26727a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f26733g);
                if (time <= 0) {
                    return 0L;
                }
                return time;
            } else if (this.f26729c == null || this.f26738l.mo25251Q().mo25193k().mo25899o() != null) {
                return 0L;
            } else {
                Date date3 = this.f26727a;
                long time2 = date3 != null ? date3.getTime() : this.f26732f;
                Date date4 = this.f26729c;
                C7234l.m30615c(date4);
                long time3 = time2 - date4.getTime();
                if (time3 <= 0) {
                    return 0L;
                }
                return time3 / 10;
            }
        }

        /* renamed from: e */
        private final boolean m31044e(C7281c0 c7281c0) {
            return (c7281c0.mo25186d("If-Modified-Since") == null && c7281c0.mo25186d("If-None-Match") == null) ? false : true;
        }

        /* renamed from: f */
        private final boolean m31045f() {
            C7293e0 c7293e0 = this.f26738l;
            C7234l.m30615c(c7293e0);
            return c7293e0.mo25255d().mo25207c() == -1 && this.f26731e == null;
        }

        /* renamed from: b */
        public final C7322c mo25338b() {
            C7322c m31042c = m31042c();
            return (m31042c.mo25336b() == null || !this.f26737k.mo25184b().mo25213i()) ? m31042c : new C7322c(null, null);
        }
    }

    public C7322c(C7281c0 c7281c0, C7293e0 c7293e0) {
        this.f26725b = c7281c0;
        this.f26726c = c7293e0;
    }

    /* renamed from: a */
    public final C7293e0 mo25335a() {
        return this.f26726c;
    }

    /* renamed from: b */
    public final C7281c0 mo25336b() {
        return this.f26725b;
    }
}
