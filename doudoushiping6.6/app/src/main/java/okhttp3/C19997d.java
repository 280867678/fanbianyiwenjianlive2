package okhttp3;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: okhttp3.d */
/* loaded from: classes3.dex */
public final class C19997d {

    /* renamed from: a */
    public static final C19997d f61438a = new C19998a().m8440a().m8432f();

    /* renamed from: b */
    public static final C19997d f61439b = new C19998a().m8436c().m8437b(Integer.MAX_VALUE, TimeUnit.SECONDS).m8432f();
    @Nullable

    /* renamed from: c */
    String f61440c;

    /* renamed from: d */
    private final boolean f61441d;

    /* renamed from: e */
    private final boolean f61442e;

    /* renamed from: f */
    private final int f61443f;

    /* renamed from: g */
    private final int f61444g;

    /* renamed from: h */
    private final boolean f61445h;

    /* renamed from: i */
    private final boolean f61446i;

    /* renamed from: j */
    private final boolean f61447j;

    /* renamed from: k */
    private final int f61448k;

    /* renamed from: l */
    private final int f61449l;

    /* renamed from: m */
    private final boolean f61450m;

    /* renamed from: n */
    private final boolean f61451n;

    /* renamed from: o */
    private final boolean f61452o;

    private C19997d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f61441d = z;
        this.f61442e = z2;
        this.f61443f = i;
        this.f61444g = i2;
        this.f61445h = z3;
        this.f61446i = z4;
        this.f61447j = z5;
        this.f61448k = i3;
        this.f61449l = i4;
        this.f61450m = z6;
        this.f61451n = z7;
        this.f61452o = z8;
        this.f61440c = str;
    }

    C19997d(C19998a aVar) {
        this.f61441d = aVar.f61453a;
        this.f61442e = aVar.f61454b;
        this.f61443f = aVar.f61455c;
        this.f61444g = -1;
        this.f61445h = false;
        this.f61446i = false;
        this.f61447j = false;
        this.f61448k = aVar.f61456d;
        this.f61449l = aVar.f61457e;
        this.f61450m = aVar.f61458f;
        this.f61451n = aVar.f61459g;
        this.f61452o = aVar.f61460h;
    }

    /* renamed from: a */
    public boolean m8454a() {
        return this.f61441d;
    }

    /* renamed from: b */
    public boolean m8452b() {
        return this.f61442e;
    }

    /* renamed from: c */
    public int m8451c() {
        return this.f61443f;
    }

    /* renamed from: d */
    public int m8450d() {
        return this.f61444g;
    }

    /* renamed from: e */
    public boolean m8449e() {
        return this.f61445h;
    }

    /* renamed from: f */
    public boolean m8448f() {
        return this.f61446i;
    }

    /* renamed from: g */
    public boolean m8447g() {
        return this.f61447j;
    }

    /* renamed from: h */
    public int m8446h() {
        return this.f61448k;
    }

    /* renamed from: i */
    public int m8445i() {
        return this.f61449l;
    }

    /* renamed from: j */
    public boolean m8444j() {
        return this.f61450m;
    }

    /* renamed from: k */
    public boolean m8443k() {
        return this.f61451n;
    }

    /* renamed from: l */
    public boolean m8442l() {
        return this.f61452o;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okhttp3.C19997d m8453a(okhttp3.C20154u r22) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.C19997d.m8453a(okhttp3.u):okhttp3.d");
    }

    public String toString() {
        String str = this.f61440c;
        if (str != null) {
            return str;
        }
        String m = m8441m();
        this.f61440c = m;
        return m;
    }

    /* renamed from: m */
    private String m8441m() {
        StringBuilder sb = new StringBuilder();
        if (this.f61441d) {
            sb.append("no-cache, ");
        }
        if (this.f61442e) {
            sb.append("no-store, ");
        }
        if (this.f61443f != -1) {
            sb.append("max-age=");
            sb.append(this.f61443f);
            sb.append(", ");
        }
        if (this.f61444g != -1) {
            sb.append("s-maxage=");
            sb.append(this.f61444g);
            sb.append(", ");
        }
        if (this.f61445h) {
            sb.append("private, ");
        }
        if (this.f61446i) {
            sb.append("public, ");
        }
        if (this.f61447j) {
            sb.append("must-revalidate, ");
        }
        if (this.f61448k != -1) {
            sb.append("max-stale=");
            sb.append(this.f61448k);
            sb.append(", ");
        }
        if (this.f61449l != -1) {
            sb.append("min-fresh=");
            sb.append(this.f61449l);
            sb.append(", ");
        }
        if (this.f61450m) {
            sb.append("only-if-cached, ");
        }
        if (this.f61451n) {
            sb.append("no-transform, ");
        }
        if (this.f61452o) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* renamed from: okhttp3.d$a */
    /* loaded from: classes.dex */
    public static final class C19998a {

        /* renamed from: a */
        boolean f61453a;

        /* renamed from: b */
        boolean f61454b;

        /* renamed from: c */
        int f61455c = -1;

        /* renamed from: d */
        int f61456d = -1;

        /* renamed from: e */
        int f61457e = -1;

        /* renamed from: f */
        boolean f61458f;

        /* renamed from: g */
        boolean f61459g;

        /* renamed from: h */
        boolean f61460h;

        /* renamed from: a */
        public C19998a m8440a() {
            this.f61453a = true;
            return this;
        }

        /* renamed from: b */
        public C19998a m8438b() {
            this.f61454b = true;
            return this;
        }

        /* renamed from: a */
        public C19998a m8439a(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f61455c = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxAge < 0: " + i);
        }

        /* renamed from: b */
        public C19998a m8437b(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f61456d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        /* renamed from: c */
        public C19998a m8435c(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f61457e = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("minFresh < 0: " + i);
        }

        /* renamed from: c */
        public C19998a m8436c() {
            this.f61458f = true;
            return this;
        }

        /* renamed from: d */
        public C19998a m8434d() {
            this.f61459g = true;
            return this;
        }

        /* renamed from: e */
        public C19998a m8433e() {
            this.f61460h = true;
            return this;
        }

        /* renamed from: f */
        public C19997d m8432f() {
            return new C19997d(this);
        }
    }
}
