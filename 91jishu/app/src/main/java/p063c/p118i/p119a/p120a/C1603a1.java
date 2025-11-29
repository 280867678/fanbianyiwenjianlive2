package p063c.p118i.p119a.p120a;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1614b1;
import p063c.p118i.p119a.p120a.p150l2.C2197c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.a1 */
/* loaded from: classes.dex */
public final class C1603a1 {

    /* renamed from: a */
    public final String f7137a;

    /* renamed from: b */
    public final C1610g f7138b;

    /* renamed from: c */
    public final C1609f f7139c;

    /* renamed from: d */
    public final C1614b1 f7140d;

    /* renamed from: e */
    public final C1607d f7141e;

    /* renamed from: c.i.a.a.a1$b */
    /* loaded from: classes.dex */
    public static final class C1605b {

        /* renamed from: a */
        public final Uri f7142a;

        /* renamed from: b */
        public final Object f7143b;

        private C1605b(Uri uri, Object obj) {
            this.f7142a = uri;
            this.f7143b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1605b)) {
                return false;
            }
            C1605b c1605b = (C1605b) obj;
            return this.f7142a.equals(c1605b.f7142a) && C2476p0.m17401b(this.f7143b, c1605b.f7143b);
        }

        public int hashCode() {
            int hashCode = this.f7142a.hashCode() * 31;
            Object obj = this.f7143b;
            return hashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* renamed from: c.i.a.a.a1$c */
    /* loaded from: classes.dex */
    public static final class C1606c {

        /* renamed from: A */
        private float f7144A;

        /* renamed from: B */
        private float f7145B;

        /* renamed from: a */
        private String f7146a;

        /* renamed from: b */
        private Uri f7147b;

        /* renamed from: c */
        private String f7148c;

        /* renamed from: d */
        private long f7149d;

        /* renamed from: e */
        private long f7150e;

        /* renamed from: f */
        private boolean f7151f;

        /* renamed from: g */
        private boolean f7152g;

        /* renamed from: h */
        private boolean f7153h;

        /* renamed from: i */
        private Uri f7154i;

        /* renamed from: j */
        private Map<String, String> f7155j;

        /* renamed from: k */
        private UUID f7156k;

        /* renamed from: l */
        private boolean f7157l;

        /* renamed from: m */
        private boolean f7158m;

        /* renamed from: n */
        private boolean f7159n;

        /* renamed from: o */
        private List<Integer> f7160o;

        /* renamed from: p */
        private byte[] f7161p;

        /* renamed from: q */
        private List<C2197c> f7162q;

        /* renamed from: r */
        private String f7163r;

        /* renamed from: s */
        private List<?> f7164s;

        /* renamed from: t */
        private Uri f7165t;

        /* renamed from: u */
        private Object f7166u;

        /* renamed from: v */
        private Object f7167v;

        /* renamed from: w */
        private C1614b1 f7168w;

        /* renamed from: x */
        private long f7169x;

        /* renamed from: y */
        private long f7170y;

        /* renamed from: z */
        private long f7171z;

        public C1606c() {
            this.f7150e = Long.MIN_VALUE;
            this.f7160o = Collections.emptyList();
            this.f7155j = Collections.emptyMap();
            this.f7162q = Collections.emptyList();
            this.f7164s = Collections.emptyList();
            this.f7169x = -9223372036854775807L;
            this.f7170y = -9223372036854775807L;
            this.f7171z = -9223372036854775807L;
            this.f7144A = -3.4028235E38f;
            this.f7145B = -3.4028235E38f;
        }

        private C1606c(C1603a1 c1603a1) {
            this();
            C1607d c1607d = c1603a1.f7141e;
            this.f7150e = c1607d.f7173b;
            this.f7151f = c1607d.f7174c;
            this.f7152g = c1607d.f7175d;
            this.f7149d = c1607d.f7172a;
            this.f7153h = c1607d.f7176e;
            this.f7146a = c1603a1.f7137a;
            this.f7168w = c1603a1.f7140d;
            C1609f c1609f = c1603a1.f7139c;
            this.f7169x = c1609f.f7186b;
            this.f7170y = c1609f.f7187c;
            this.f7171z = c1609f.f7188d;
            this.f7144A = c1609f.f7189e;
            this.f7145B = c1609f.f7190f;
            C1610g c1610g = c1603a1.f7138b;
            if (c1610g != null) {
                this.f7163r = c1610g.f7196f;
                this.f7148c = c1610g.f7192b;
                this.f7147b = c1610g.f7191a;
                this.f7162q = c1610g.f7195e;
                this.f7164s = c1610g.f7197g;
                this.f7167v = c1610g.f7198h;
                C1608e c1608e = c1610g.f7193c;
                if (c1608e != null) {
                    this.f7154i = c1608e.f7178b;
                    this.f7155j = c1608e.f7179c;
                    this.f7157l = c1608e.f7180d;
                    this.f7159n = c1608e.f7182f;
                    this.f7158m = c1608e.f7181e;
                    this.f7160o = c1608e.f7183g;
                    this.f7156k = c1608e.f7177a;
                    this.f7161p = c1608e.m20342a();
                }
                C1605b c1605b = c1610g.f7194d;
                if (c1605b == null) {
                    return;
                }
                this.f7165t = c1605b.f7142a;
                this.f7166u = c1605b.f7143b;
            }
        }

        /* renamed from: a */
        public C1603a1 m20349a() {
            C1610g c1610g;
            C2445f.m17559f(this.f7154i == null || this.f7156k != null);
            Uri uri = this.f7147b;
            if (uri != null) {
                String str = this.f7148c;
                UUID uuid = this.f7156k;
                C1608e c1608e = uuid != null ? new C1608e(uuid, this.f7154i, this.f7155j, this.f7157l, this.f7159n, this.f7158m, this.f7160o, this.f7161p) : null;
                Uri uri2 = this.f7165t;
                C1610g c1610g2 = new C1610g(uri, str, c1608e, uri2 != null ? new C1605b(uri2, this.f7166u) : null, this.f7162q, this.f7163r, this.f7164s, this.f7167v);
                String str2 = this.f7146a;
                if (str2 == null) {
                    str2 = uri.toString();
                }
                this.f7146a = str2;
                c1610g = c1610g2;
            } else {
                c1610g = null;
            }
            String str3 = (String) C2445f.m17560e(this.f7146a);
            C1607d c1607d = new C1607d(this.f7149d, this.f7150e, this.f7151f, this.f7152g, this.f7153h);
            C1609f c1609f = new C1609f(this.f7169x, this.f7170y, this.f7171z, this.f7144A, this.f7145B);
            C1614b1 c1614b1 = this.f7168w;
            if (c1614b1 == null) {
                c1614b1 = new C1614b1.C1616b().m20338a();
            }
            return new C1603a1(str3, c1607d, c1610g, c1609f, c1614b1);
        }

        /* renamed from: b */
        public C1606c m20348b(String str) {
            this.f7163r = str;
            return this;
        }

        /* renamed from: c */
        public C1606c m20347c(long j) {
            this.f7169x = j;
            return this;
        }

        /* renamed from: d */
        public C1606c m20346d(String str) {
            this.f7146a = str;
            return this;
        }

        /* renamed from: e */
        public C1606c m20345e(List<C2197c> list) {
            this.f7162q = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* renamed from: f */
        public C1606c m20344f(Object obj) {
            this.f7167v = obj;
            return this;
        }

        /* renamed from: g */
        public C1606c m20343g(Uri uri) {
            this.f7147b = uri;
            return this;
        }
    }

    /* renamed from: c.i.a.a.a1$d */
    /* loaded from: classes.dex */
    public static final class C1607d {

        /* renamed from: a */
        public final long f7172a;

        /* renamed from: b */
        public final long f7173b;

        /* renamed from: c */
        public final boolean f7174c;

        /* renamed from: d */
        public final boolean f7175d;

        /* renamed from: e */
        public final boolean f7176e;

        private C1607d(long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f7172a = j;
            this.f7173b = j2;
            this.f7174c = z;
            this.f7175d = z2;
            this.f7176e = z3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1607d)) {
                return false;
            }
            C1607d c1607d = (C1607d) obj;
            return this.f7172a == c1607d.f7172a && this.f7173b == c1607d.f7173b && this.f7174c == c1607d.f7174c && this.f7175d == c1607d.f7175d && this.f7176e == c1607d.f7176e;
        }

        public int hashCode() {
            long j = this.f7172a;
            long j2 = this.f7173b;
            return (((((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f7174c ? 1 : 0)) * 31) + (this.f7175d ? 1 : 0)) * 31) + (this.f7176e ? 1 : 0);
        }
    }

    /* renamed from: c.i.a.a.a1$e */
    /* loaded from: classes.dex */
    public static final class C1608e {

        /* renamed from: a */
        public final UUID f7177a;

        /* renamed from: b */
        public final Uri f7178b;

        /* renamed from: c */
        public final Map<String, String> f7179c;

        /* renamed from: d */
        public final boolean f7180d;

        /* renamed from: e */
        public final boolean f7181e;

        /* renamed from: f */
        public final boolean f7182f;

        /* renamed from: g */
        public final List<Integer> f7183g;

        /* renamed from: h */
        private final byte[] f7184h;

        private C1608e(UUID uuid, Uri uri, Map<String, String> map, boolean z, boolean z2, boolean z3, List<Integer> list, byte[] bArr) {
            C2445f.m17564a(!z2 || uri != null);
            this.f7177a = uuid;
            this.f7178b = uri;
            this.f7179c = map;
            this.f7180d = z;
            this.f7182f = z2;
            this.f7181e = z3;
            this.f7183g = list;
            this.f7184h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }

        /* renamed from: a */
        public byte[] m20342a() {
            byte[] bArr = this.f7184h;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1608e)) {
                return false;
            }
            C1608e c1608e = (C1608e) obj;
            return this.f7177a.equals(c1608e.f7177a) && C2476p0.m17401b(this.f7178b, c1608e.f7178b) && C2476p0.m17401b(this.f7179c, c1608e.f7179c) && this.f7180d == c1608e.f7180d && this.f7182f == c1608e.f7182f && this.f7181e == c1608e.f7181e && this.f7183g.equals(c1608e.f7183g) && Arrays.equals(this.f7184h, c1608e.f7184h);
        }

        public int hashCode() {
            int hashCode = this.f7177a.hashCode() * 31;
            Uri uri = this.f7178b;
            return ((((((((((((hashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f7179c.hashCode()) * 31) + (this.f7180d ? 1 : 0)) * 31) + (this.f7182f ? 1 : 0)) * 31) + (this.f7181e ? 1 : 0)) * 31) + this.f7183g.hashCode()) * 31) + Arrays.hashCode(this.f7184h);
        }
    }

    /* renamed from: c.i.a.a.a1$f */
    /* loaded from: classes.dex */
    public static final class C1609f {

        /* renamed from: a */
        public static final C1609f f7185a = new C1609f(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

        /* renamed from: b */
        public final long f7186b;

        /* renamed from: c */
        public final long f7187c;

        /* renamed from: d */
        public final long f7188d;

        /* renamed from: e */
        public final float f7189e;

        /* renamed from: f */
        public final float f7190f;

        public C1609f(long j, long j2, long j3, float f, float f2) {
            this.f7186b = j;
            this.f7187c = j2;
            this.f7188d = j3;
            this.f7189e = f;
            this.f7190f = f2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1609f)) {
                return false;
            }
            C1609f c1609f = (C1609f) obj;
            return this.f7186b == c1609f.f7186b && this.f7187c == c1609f.f7187c && this.f7188d == c1609f.f7188d && this.f7189e == c1609f.f7189e && this.f7190f == c1609f.f7190f;
        }

        public int hashCode() {
            long j = this.f7186b;
            long j2 = this.f7187c;
            long j3 = this.f7188d;
            int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            float f = this.f7189e;
            int i2 = 0;
            int floatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
            float f2 = this.f7190f;
            if (f2 != 0.0f) {
                i2 = Float.floatToIntBits(f2);
            }
            return floatToIntBits + i2;
        }
    }

    /* renamed from: c.i.a.a.a1$g */
    /* loaded from: classes.dex */
    public static final class C1610g {

        /* renamed from: a */
        public final Uri f7191a;

        /* renamed from: b */
        public final String f7192b;

        /* renamed from: c */
        public final C1608e f7193c;

        /* renamed from: d */
        public final C1605b f7194d;

        /* renamed from: e */
        public final List<C2197c> f7195e;

        /* renamed from: f */
        public final String f7196f;

        /* renamed from: g */
        public final List<?> f7197g;

        /* renamed from: h */
        public final Object f7198h;

        private C1610g(Uri uri, String str, C1608e c1608e, C1605b c1605b, List<C2197c> list, String str2, List<?> list2, Object obj) {
            this.f7191a = uri;
            this.f7192b = str;
            this.f7193c = c1608e;
            this.f7194d = c1605b;
            this.f7195e = list;
            this.f7196f = str2;
            this.f7197g = list2;
            this.f7198h = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1610g)) {
                return false;
            }
            C1610g c1610g = (C1610g) obj;
            return this.f7191a.equals(c1610g.f7191a) && C2476p0.m17401b(this.f7192b, c1610g.f7192b) && C2476p0.m17401b(this.f7193c, c1610g.f7193c) && C2476p0.m17401b(this.f7194d, c1610g.f7194d) && this.f7195e.equals(c1610g.f7195e) && C2476p0.m17401b(this.f7196f, c1610g.f7196f) && this.f7197g.equals(c1610g.f7197g) && C2476p0.m17401b(this.f7198h, c1610g.f7198h);
        }

        public int hashCode() {
            int hashCode = this.f7191a.hashCode() * 31;
            String str = this.f7192b;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            C1608e c1608e = this.f7193c;
            int hashCode3 = (hashCode2 + (c1608e == null ? 0 : c1608e.hashCode())) * 31;
            C1605b c1605b = this.f7194d;
            int hashCode4 = (((hashCode3 + (c1605b == null ? 0 : c1605b.hashCode())) * 31) + this.f7195e.hashCode()) * 31;
            String str2 = this.f7196f;
            int hashCode5 = (((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f7197g.hashCode()) * 31;
            Object obj = this.f7198h;
            if (obj != null) {
                i = obj.hashCode();
            }
            return hashCode5 + i;
        }
    }

    private C1603a1(String str, C1607d c1607d, C1610g c1610g, C1609f c1609f, C1614b1 c1614b1) {
        this.f7137a = str;
        this.f7138b = c1610g;
        this.f7139c = c1609f;
        this.f7140d = c1614b1;
        this.f7141e = c1607d;
    }

    /* renamed from: b */
    public static C1603a1 m20350b(Uri uri) {
        return new C1606c().m20343g(uri).m20349a();
    }

    /* renamed from: a */
    public C1606c m20351a() {
        return new C1606c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1603a1)) {
            return false;
        }
        C1603a1 c1603a1 = (C1603a1) obj;
        return C2476p0.m17401b(this.f7137a, c1603a1.f7137a) && this.f7141e.equals(c1603a1.f7141e) && C2476p0.m17401b(this.f7138b, c1603a1.f7138b) && C2476p0.m17401b(this.f7139c, c1603a1.f7139c) && C2476p0.m17401b(this.f7140d, c1603a1.f7140d);
    }

    public int hashCode() {
        int hashCode = this.f7137a.hashCode() * 31;
        C1610g c1610g = this.f7138b;
        return ((((((hashCode + (c1610g != null ? c1610g.hashCode() : 0)) * 31) + this.f7139c.hashCode()) * 31) + this.f7141e.hashCode()) * 31) + this.f7140d.hashCode();
    }
}
