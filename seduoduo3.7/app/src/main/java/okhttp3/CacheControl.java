package okhttp3;

import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class CacheControl {

    /* renamed from: a */
    public static final CacheControl f41304a = new Builder().m3396b().m3398a();

    /* renamed from: b */
    public static final CacheControl f41305b = new Builder().m3395c().m3397a(Integer.MAX_VALUE, TimeUnit.SECONDS).m3398a();

    /* renamed from: c */
    public final boolean f41306c;

    /* renamed from: d */
    public final boolean f41307d;

    /* renamed from: e */
    public final int f41308e;

    /* renamed from: f */
    public final int f41309f;

    /* renamed from: g */
    public final boolean f41310g;

    /* renamed from: h */
    public final boolean f41311h;

    /* renamed from: i */
    public final boolean f41312i;

    /* renamed from: j */
    public final int f41313j;

    /* renamed from: k */
    public final int f41314k;

    /* renamed from: l */
    public final boolean f41315l;

    /* renamed from: m */
    public final boolean f41316m;

    /* renamed from: n */
    public final boolean f41317n;

    /* renamed from: o */
    public String f41318o;

    public CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f41306c = z;
        this.f41307d = z2;
        this.f41308e = i;
        this.f41309f = i2;
        this.f41310g = z3;
        this.f41311h = z4;
        this.f41312i = z5;
        this.f41313j = i3;
        this.f41314k = i4;
        this.f41315l = z6;
        this.f41316m = z7;
        this.f41317n = z8;
        this.f41318o = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okhttp3.CacheControl m3408a(okhttp3.Headers r22) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.CacheControl.m3408a(okhttp3.Headers):okhttp3.CacheControl");
    }

    /* renamed from: b */
    public boolean m3407b() {
        return this.f41310g;
    }

    /* renamed from: c */
    public boolean m3406c() {
        return this.f41311h;
    }

    /* renamed from: d */
    public int m3405d() {
        return this.f41308e;
    }

    /* renamed from: e */
    public int m3404e() {
        return this.f41313j;
    }

    /* renamed from: f */
    public int m3403f() {
        return this.f41314k;
    }

    /* renamed from: g */
    public boolean m3402g() {
        return this.f41312i;
    }

    /* renamed from: h */
    public boolean m3401h() {
        return this.f41306c;
    }

    /* renamed from: i */
    public boolean m3400i() {
        return this.f41307d;
    }

    /* renamed from: j */
    public boolean m3399j() {
        return this.f41315l;
    }

    public String toString() {
        String str = this.f41318o;
        if (str != null) {
            return str;
        }
        String a = m3409a();
        this.f41318o = a;
        return a;
    }

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public boolean f41319a;

        /* renamed from: b */
        public boolean f41320b;

        /* renamed from: c */
        public int f41321c = -1;

        /* renamed from: d */
        public int f41322d = -1;

        /* renamed from: e */
        public int f41323e = -1;

        /* renamed from: f */
        public boolean f41324f;

        /* renamed from: g */
        public boolean f41325g;

        /* renamed from: h */
        public boolean f41326h;

        /* renamed from: a */
        public Builder m3397a(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f41322d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        /* renamed from: b */
        public Builder m3396b() {
            this.f41319a = true;
            return this;
        }

        /* renamed from: c */
        public Builder m3395c() {
            this.f41324f = true;
            return this;
        }

        /* renamed from: a */
        public CacheControl m3398a() {
            return new CacheControl(this);
        }
    }

    public CacheControl(Builder builder) {
        this.f41306c = builder.f41319a;
        this.f41307d = builder.f41320b;
        this.f41308e = builder.f41321c;
        this.f41309f = -1;
        this.f41310g = false;
        this.f41311h = false;
        this.f41312i = false;
        this.f41313j = builder.f41322d;
        this.f41314k = builder.f41323e;
        this.f41315l = builder.f41324f;
        this.f41316m = builder.f41325g;
        this.f41317n = builder.f41326h;
    }

    /* renamed from: a */
    public final String m3409a() {
        StringBuilder sb = new StringBuilder();
        if (this.f41306c) {
            sb.append("no-cache, ");
        }
        if (this.f41307d) {
            sb.append("no-store, ");
        }
        if (this.f41308e != -1) {
            sb.append("max-age=");
            sb.append(this.f41308e);
            sb.append(", ");
        }
        if (this.f41309f != -1) {
            sb.append("s-maxage=");
            sb.append(this.f41309f);
            sb.append(", ");
        }
        if (this.f41310g) {
            sb.append("private, ");
        }
        if (this.f41311h) {
            sb.append("public, ");
        }
        if (this.f41312i) {
            sb.append("must-revalidate, ");
        }
        if (this.f41313j != -1) {
            sb.append("max-stale=");
            sb.append(this.f41313j);
            sb.append(", ");
        }
        if (this.f41314k != -1) {
            sb.append("min-fresh=");
            sb.append(this.f41314k);
            sb.append(", ");
        }
        if (this.f41315l) {
            sb.append("only-if-cached, ");
        }
        if (this.f41316m) {
            sb.append("no-transform, ");
        }
        if (this.f41317n) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }
}
