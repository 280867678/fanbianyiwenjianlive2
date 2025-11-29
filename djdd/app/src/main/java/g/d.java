package g;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: CacheControl.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f11793a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f11794b;

    /* renamed from: c  reason: collision with root package name */
    private final int f11795c;

    /* renamed from: d  reason: collision with root package name */
    private final int f11796d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f11797e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f11798f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f11799g;

    /* renamed from: h  reason: collision with root package name */
    private final int f11800h;

    /* renamed from: i  reason: collision with root package name */
    private final int f11801i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f11802j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f11803k;
    private final boolean l;
    @Nullable
    String m;
    public static final d FORCE_NETWORK = new a().c().a();
    public static final d FORCE_CACHE = new a().f().b(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* compiled from: CacheControl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f11804a;

        /* renamed from: b  reason: collision with root package name */
        boolean f11805b;

        /* renamed from: c  reason: collision with root package name */
        int f11806c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f11807d = -1;

        /* renamed from: e  reason: collision with root package name */
        int f11808e = -1;

        /* renamed from: f  reason: collision with root package name */
        boolean f11809f;

        /* renamed from: g  reason: collision with root package name */
        boolean f11810g;

        /* renamed from: h  reason: collision with root package name */
        boolean f11811h;

        public a a(int i2, TimeUnit timeUnit) {
            if (i2 >= 0) {
                long seconds = timeUnit.toSeconds(i2);
                this.f11806c = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxAge < 0: " + i2);
        }

        public a b(int i2, TimeUnit timeUnit) {
            if (i2 >= 0) {
                long seconds = timeUnit.toSeconds(i2);
                this.f11807d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i2);
        }

        public a c() {
            this.f11804a = true;
            return this;
        }

        public a d() {
            this.f11805b = true;
            return this;
        }

        public a e() {
            this.f11810g = true;
            return this;
        }

        public a f() {
            this.f11809f = true;
            return this;
        }

        public a c(int i2, TimeUnit timeUnit) {
            if (i2 >= 0) {
                long seconds = timeUnit.toSeconds(i2);
                this.f11808e = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("minFresh < 0: " + i2);
        }

        public d a() {
            return new d(this);
        }

        public a b() {
            this.f11811h = true;
            return this;
        }
    }

    private d(boolean z, boolean z2, int i2, int i3, boolean z3, boolean z4, boolean z5, int i4, int i5, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f11793a = z;
        this.f11794b = z2;
        this.f11795c = i2;
        this.f11796d = i3;
        this.f11797e = z3;
        this.f11798f = z4;
        this.f11799g = z5;
        this.f11800h = i4;
        this.f11801i = i5;
        this.f11802j = z6;
        this.f11803k = z7;
        this.l = z8;
        this.m = str;
    }

    private String m() {
        StringBuilder sb = new StringBuilder();
        if (this.f11793a) {
            sb.append("no-cache, ");
        }
        if (this.f11794b) {
            sb.append("no-store, ");
        }
        if (this.f11795c != -1) {
            sb.append("max-age=");
            sb.append(this.f11795c);
            sb.append(", ");
        }
        if (this.f11796d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f11796d);
            sb.append(", ");
        }
        if (this.f11797e) {
            sb.append("private, ");
        }
        if (this.f11798f) {
            sb.append("public, ");
        }
        if (this.f11799g) {
            sb.append("must-revalidate, ");
        }
        if (this.f11800h != -1) {
            sb.append("max-stale=");
            sb.append(this.f11800h);
            sb.append(", ");
        }
        if (this.f11801i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f11801i);
            sb.append(", ");
        }
        if (this.f11802j) {
            sb.append("only-if-cached, ");
        }
        if (this.f11803k) {
            sb.append("no-transform, ");
        }
        if (this.l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    public boolean a() {
        return this.l;
    }

    public boolean b() {
        return this.f11797e;
    }

    public boolean c() {
        return this.f11798f;
    }

    public int d() {
        return this.f11795c;
    }

    public int e() {
        return this.f11800h;
    }

    public int f() {
        return this.f11801i;
    }

    public boolean g() {
        return this.f11799g;
    }

    public boolean h() {
        return this.f11793a;
    }

    public boolean i() {
        return this.f11794b;
    }

    public boolean j() {
        return this.f11803k;
    }

    public boolean k() {
        return this.f11802j;
    }

    public int l() {
        return this.f11796d;
    }

    public String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        String m = m();
        this.m = m;
        return m;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static g.d a(g.u r22) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.d.a(g.u):g.d");
    }

    d(a aVar) {
        this.f11793a = aVar.f11804a;
        this.f11794b = aVar.f11805b;
        this.f11795c = aVar.f11806c;
        this.f11796d = -1;
        this.f11797e = false;
        this.f11798f = false;
        this.f11799g = false;
        this.f11800h = aVar.f11807d;
        this.f11801i = aVar.f11808e;
        this.f11802j = aVar.f11809f;
        this.f11803k = aVar.f11810g;
        this.l = aVar.f11811h;
    }
}
