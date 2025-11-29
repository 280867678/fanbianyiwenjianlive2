package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: okhttp3.d */
/* loaded from: classes2.dex */
public final class CacheControl {

    /* renamed from: a */
    public static final CacheControl f32971a = new C6430a().m1755a().m1747f();

    /* renamed from: b */
    public static final CacheControl f32972b = new C6430a().m1751c().m1752b(Integer.MAX_VALUE, TimeUnit.SECONDS).m1747f();
    @Nullable

    /* renamed from: c */
    String f32973c;

    /* renamed from: d */
    private final boolean f32974d;

    /* renamed from: e */
    private final boolean f32975e;

    /* renamed from: f */
    private final int f32976f;

    /* renamed from: g */
    private final int f32977g;

    /* renamed from: h */
    private final boolean f32978h;

    /* renamed from: i */
    private final boolean f32979i;

    /* renamed from: j */
    private final boolean f32980j;

    /* renamed from: k */
    private final int f32981k;

    /* renamed from: l */
    private final int f32982l;

    /* renamed from: m */
    private final boolean f32983m;

    /* renamed from: n */
    private final boolean f32984n;

    /* renamed from: o */
    private final boolean f32985o;

    private CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f32974d = z;
        this.f32975e = z2;
        this.f32976f = i;
        this.f32977g = i2;
        this.f32978h = z3;
        this.f32979i = z4;
        this.f32980j = z5;
        this.f32981k = i3;
        this.f32982l = i4;
        this.f32983m = z6;
        this.f32984n = z7;
        this.f32985o = z8;
        this.f32973c = str;
    }

    CacheControl(C6430a aVar) {
        this.f32974d = aVar.f32986a;
        this.f32975e = aVar.f32987b;
        this.f32976f = aVar.f32988c;
        this.f32977g = -1;
        this.f32978h = false;
        this.f32979i = false;
        this.f32980j = false;
        this.f32981k = aVar.f32989d;
        this.f32982l = aVar.f32990e;
        this.f32983m = aVar.f32991f;
        this.f32984n = aVar.f32992g;
        this.f32985o = aVar.f32993h;
    }

    /* renamed from: a */
    public boolean m1769a() {
        return this.f32974d;
    }

    /* renamed from: b */
    public boolean m1767b() {
        return this.f32975e;
    }

    /* renamed from: c */
    public int m1766c() {
        return this.f32976f;
    }

    /* renamed from: d */
    public int m1765d() {
        return this.f32977g;
    }

    /* renamed from: e */
    public boolean m1764e() {
        return this.f32978h;
    }

    /* renamed from: f */
    public boolean m1763f() {
        return this.f32979i;
    }

    /* renamed from: g */
    public boolean m1762g() {
        return this.f32980j;
    }

    /* renamed from: h */
    public int m1761h() {
        return this.f32981k;
    }

    /* renamed from: i */
    public int m1760i() {
        return this.f32982l;
    }

    /* renamed from: j */
    public boolean m1759j() {
        return this.f32983m;
    }

    /* renamed from: k */
    public boolean m1758k() {
        return this.f32984n;
    }

    /* renamed from: l */
    public boolean m1757l() {
        return this.f32985o;
    }

    /* renamed from: a */
    public static CacheControl m1768a(C6512u uVar) {
        String str;
        C6512u uVar2 = uVar;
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
                int a3 = okhttp3.internal.p322c.HttpHeaders.m1599a(b, i6, "=,;");
                String trim = b.substring(i6, a3).trim();
                if (a3 == b.length() || b.charAt(a3) == ',' || b.charAt(a3) == ';') {
                    i6 = a3 + 1;
                    str = null;
                } else {
                    int a4 = okhttp3.internal.p322c.HttpHeaders.m1600a(b, a3 + 1);
                    if (a4 >= b.length() || b.charAt(a4) != '\"') {
                        i6 = okhttp3.internal.p322c.HttpHeaders.m1599a(b, a4, ",;");
                        str = b.substring(a4, i6).trim();
                    } else {
                        int i7 = a4 + 1;
                        int a5 = okhttp3.internal.p322c.HttpHeaders.m1599a(b, i7, "\"");
                        str = b.substring(i7, a5);
                        i6 = a5 + 1;
                    }
                }
                if ("no-cache".equalsIgnoreCase(trim)) {
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(trim)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(trim)) {
                    i2 = okhttp3.internal.p322c.HttpHeaders.m1589b(str, -1);
                } else if ("s-maxage".equalsIgnoreCase(trim)) {
                    i3 = okhttp3.internal.p322c.HttpHeaders.m1589b(str, -1);
                } else if ("private".equalsIgnoreCase(trim)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(trim)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(trim)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(trim)) {
                    i4 = okhttp3.internal.p322c.HttpHeaders.m1589b(str, Integer.MAX_VALUE);
                } else if ("min-fresh".equalsIgnoreCase(trim)) {
                    i5 = okhttp3.internal.p322c.HttpHeaders.m1589b(str, -1);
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
        String str = this.f32973c;
        if (str != null) {
            return str;
        }
        String m = m1756m();
        this.f32973c = m;
        return m;
    }

    /* renamed from: m */
    private String m1756m() {
        StringBuilder sb = new StringBuilder();
        if (this.f32974d) {
            sb.append("no-cache, ");
        }
        if (this.f32975e) {
            sb.append("no-store, ");
        }
        if (this.f32976f != -1) {
            sb.append("max-age=");
            sb.append(this.f32976f);
            sb.append(", ");
        }
        if (this.f32977g != -1) {
            sb.append("s-maxage=");
            sb.append(this.f32977g);
            sb.append(", ");
        }
        if (this.f32978h) {
            sb.append("private, ");
        }
        if (this.f32979i) {
            sb.append("public, ");
        }
        if (this.f32980j) {
            sb.append("must-revalidate, ");
        }
        if (this.f32981k != -1) {
            sb.append("max-stale=");
            sb.append(this.f32981k);
            sb.append(", ");
        }
        if (this.f32982l != -1) {
            sb.append("min-fresh=");
            sb.append(this.f32982l);
            sb.append(", ");
        }
        if (this.f32983m) {
            sb.append("only-if-cached, ");
        }
        if (this.f32984n) {
            sb.append("no-transform, ");
        }
        if (this.f32985o) {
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
    public static final class C6430a {

        /* renamed from: a */
        boolean f32986a;

        /* renamed from: b */
        boolean f32987b;

        /* renamed from: c */
        int f32988c = -1;

        /* renamed from: d */
        int f32989d = -1;

        /* renamed from: e */
        int f32990e = -1;

        /* renamed from: f */
        boolean f32991f;

        /* renamed from: g */
        boolean f32992g;

        /* renamed from: h */
        boolean f32993h;

        /* renamed from: a */
        public C6430a m1755a() {
            this.f32986a = true;
            return this;
        }

        /* renamed from: b */
        public C6430a m1753b() {
            this.f32987b = true;
            return this;
        }

        /* renamed from: a */
        public C6430a m1754a(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f32988c = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxAge < 0: " + i);
        }

        /* renamed from: b */
        public C6430a m1752b(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f32989d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        /* renamed from: c */
        public C6430a m1750c(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f32990e = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("minFresh < 0: " + i);
        }

        /* renamed from: c */
        public C6430a m1751c() {
            this.f32991f = true;
            return this;
        }

        /* renamed from: d */
        public C6430a m1749d() {
            this.f32992g = true;
            return this;
        }

        /* renamed from: e */
        public C6430a m1748e() {
            this.f32993h = true;
            return this;
        }

        /* renamed from: f */
        public CacheControl m1747f() {
            return new CacheControl(this);
        }
    }
}
