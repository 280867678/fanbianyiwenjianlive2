package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: okhttp3.d */
/* loaded from: classes2.dex */
public final class CacheControl {

    /* renamed from: a */
    public static final CacheControl f36489a = new C7498a().m1755a().m1747f();

    /* renamed from: b */
    public static final CacheControl f36490b = new C7498a().m1751c().m1752b(Integer.MAX_VALUE, TimeUnit.SECONDS).m1747f();
    @Nullable

    /* renamed from: c */
    String f36491c;

    /* renamed from: d */
    private final boolean f36492d;

    /* renamed from: e */
    private final boolean f36493e;

    /* renamed from: f */
    private final int f36494f;

    /* renamed from: g */
    private final int f36495g;

    /* renamed from: h */
    private final boolean f36496h;

    /* renamed from: i */
    private final boolean f36497i;

    /* renamed from: j */
    private final boolean f36498j;

    /* renamed from: k */
    private final int f36499k;

    /* renamed from: l */
    private final int f36500l;

    /* renamed from: m */
    private final boolean f36501m;

    /* renamed from: n */
    private final boolean f36502n;

    /* renamed from: o */
    private final boolean f36503o;

    private CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f36492d = z;
        this.f36493e = z2;
        this.f36494f = i;
        this.f36495g = i2;
        this.f36496h = z3;
        this.f36497i = z4;
        this.f36498j = z5;
        this.f36499k = i3;
        this.f36500l = i4;
        this.f36501m = z6;
        this.f36502n = z7;
        this.f36503o = z8;
        this.f36491c = str;
    }

    CacheControl(C7498a aVar) {
        this.f36492d = aVar.f36504a;
        this.f36493e = aVar.f36505b;
        this.f36494f = aVar.f36506c;
        this.f36495g = -1;
        this.f36496h = false;
        this.f36497i = false;
        this.f36498j = false;
        this.f36499k = aVar.f36507d;
        this.f36500l = aVar.f36508e;
        this.f36501m = aVar.f36509f;
        this.f36502n = aVar.f36510g;
        this.f36503o = aVar.f36511h;
    }

    /* renamed from: a */
    public boolean m1769a() {
        return this.f36492d;
    }

    /* renamed from: b */
    public boolean m1767b() {
        return this.f36493e;
    }

    /* renamed from: c */
    public int m1766c() {
        return this.f36494f;
    }

    /* renamed from: d */
    public int m1765d() {
        return this.f36495g;
    }

    /* renamed from: e */
    public boolean m1764e() {
        return this.f36496h;
    }

    /* renamed from: f */
    public boolean m1763f() {
        return this.f36497i;
    }

    /* renamed from: g */
    public boolean m1762g() {
        return this.f36498j;
    }

    /* renamed from: h */
    public int m1761h() {
        return this.f36499k;
    }

    /* renamed from: i */
    public int m1760i() {
        return this.f36500l;
    }

    /* renamed from: j */
    public boolean m1759j() {
        return this.f36501m;
    }

    /* renamed from: k */
    public boolean m1758k() {
        return this.f36502n;
    }

    /* renamed from: l */
    public boolean m1757l() {
        return this.f36503o;
    }

    /* renamed from: a */
    public static CacheControl m1768a(C7580u uVar) {
        String str;
        C7580u uVar2 = uVar;
        int a = uVar.m1065a();
        int i = 0;
        boolean z = true;
        String str2 = null;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = -1;
        int i3 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i4 = -1;
        int i5 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i < a) {
            String a2 = uVar2.m1064a(i);
            String b = uVar2.m1057b(i);
            if (a2.equalsIgnoreCase(HttpHeaders.HEAD_KEY_CACHE_CONTROL)) {
                if (str2 != null) {
                    z = false;
                } else {
                    str2 = b;
                }
            } else if (a2.equalsIgnoreCase(HttpHeaders.HEAD_KEY_PRAGMA)) {
                z = false;
            } else {
                i++;
                uVar2 = uVar;
            }
            int i6 = 0;
            while (i6 < b.length()) {
                int a3 = okhttp3.internal.p349c.HttpHeaders.m1599a(b, i6, "=,;");
                String trim = b.substring(i6, a3).trim();
                if (a3 == b.length() || b.charAt(a3) == ',' || b.charAt(a3) == ';') {
                    i6 = a3 + 1;
                    str = null;
                } else {
                    int a4 = okhttp3.internal.p349c.HttpHeaders.m1600a(b, a3 + 1);
                    if (a4 >= b.length() || b.charAt(a4) != '\"') {
                        i6 = okhttp3.internal.p349c.HttpHeaders.m1599a(b, a4, ",;");
                        str = b.substring(a4, i6).trim();
                    } else {
                        int i7 = a4 + 1;
                        int a5 = okhttp3.internal.p349c.HttpHeaders.m1599a(b, i7, "\"");
                        str = b.substring(i7, a5);
                        i6 = a5 + 1;
                    }
                }
                if ("no-cache".equalsIgnoreCase(trim)) {
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(trim)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(trim)) {
                    i2 = okhttp3.internal.p349c.HttpHeaders.m1589b(str, -1);
                } else if ("s-maxage".equalsIgnoreCase(trim)) {
                    i3 = okhttp3.internal.p349c.HttpHeaders.m1589b(str, -1);
                } else if ("private".equalsIgnoreCase(trim)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(trim)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(trim)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(trim)) {
                    i4 = okhttp3.internal.p349c.HttpHeaders.m1589b(str, Integer.MAX_VALUE);
                } else if ("min-fresh".equalsIgnoreCase(trim)) {
                    i5 = okhttp3.internal.p349c.HttpHeaders.m1589b(str, -1);
                } else if ("only-if-cached".equalsIgnoreCase(trim)) {
                    z7 = true;
                } else if ("no-transform".equalsIgnoreCase(trim)) {
                    z8 = true;
                } else if ("immutable".equalsIgnoreCase(trim)) {
                    z9 = true;
                }
            }
            i++;
            uVar2 = uVar;
        }
        return new CacheControl(z2, z3, i2, i3, z4, z5, z6, i4, i5, z7, z8, z9, !z ? null : str2);
    }

    public String toString() {
        String str = this.f36491c;
        if (str != null) {
            return str;
        }
        String m = m1756m();
        this.f36491c = m;
        return m;
    }

    /* renamed from: m */
    private String m1756m() {
        StringBuilder sb = new StringBuilder();
        if (this.f36492d) {
            sb.append("no-cache, ");
        }
        if (this.f36493e) {
            sb.append("no-store, ");
        }
        if (this.f36494f != -1) {
            sb.append("max-age=");
            sb.append(this.f36494f);
            sb.append(", ");
        }
        if (this.f36495g != -1) {
            sb.append("s-maxage=");
            sb.append(this.f36495g);
            sb.append(", ");
        }
        if (this.f36496h) {
            sb.append("private, ");
        }
        if (this.f36497i) {
            sb.append("public, ");
        }
        if (this.f36498j) {
            sb.append("must-revalidate, ");
        }
        if (this.f36499k != -1) {
            sb.append("max-stale=");
            sb.append(this.f36499k);
            sb.append(", ");
        }
        if (this.f36500l != -1) {
            sb.append("min-fresh=");
            sb.append(this.f36500l);
            sb.append(", ");
        }
        if (this.f36501m) {
            sb.append("only-if-cached, ");
        }
        if (this.f36502n) {
            sb.append("no-transform, ");
        }
        if (this.f36503o) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* compiled from: CacheControl.java */
    /* renamed from: okhttp3.d$a */
    /* loaded from: classes2.dex */
    public static final class C7498a {

        /* renamed from: a */
        boolean f36504a;

        /* renamed from: b */
        boolean f36505b;

        /* renamed from: c */
        int f36506c = -1;

        /* renamed from: d */
        int f36507d = -1;

        /* renamed from: e */
        int f36508e = -1;

        /* renamed from: f */
        boolean f36509f;

        /* renamed from: g */
        boolean f36510g;

        /* renamed from: h */
        boolean f36511h;

        /* renamed from: a */
        public C7498a m1755a() {
            this.f36504a = true;
            return this;
        }

        /* renamed from: b */
        public C7498a m1753b() {
            this.f36505b = true;
            return this;
        }

        /* renamed from: a */
        public C7498a m1754a(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f36506c = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxAge < 0: " + i);
        }

        /* renamed from: b */
        public C7498a m1752b(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f36507d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        /* renamed from: c */
        public C7498a m1750c(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f36508e = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("minFresh < 0: " + i);
        }

        /* renamed from: c */
        public C7498a m1751c() {
            this.f36509f = true;
            return this;
        }

        /* renamed from: d */
        public C7498a m1749d() {
            this.f36510g = true;
            return this;
        }

        /* renamed from: e */
        public C7498a m1748e() {
            this.f36511h = true;
            return this;
        }

        /* renamed from: f */
        public CacheControl m1747f() {
            return new CacheControl(this);
        }
    }
}
