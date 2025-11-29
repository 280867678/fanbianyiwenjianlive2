package p063c.p118i.p119a.p120a;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1596b1;
import p063c.p118i.p119a.p120a.p150l2.C2179c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.a1 */
/* loaded from: classes.dex */
public final class C1585a1 {

    /* renamed from: a */
    public final String f7131a;

    /* renamed from: b */
    public final C1592g f7132b;

    /* renamed from: c */
    public final C1591f f7133c;

    /* renamed from: d */
    public final C1596b1 f7134d;

    /* renamed from: e */
    public final C1589d f7135e;

    /* renamed from: c.i.a.a.a1$b */
    /* loaded from: classes.dex */
    public static final class C1587b {

        /* renamed from: a */
        public final Uri f7136a;

        /* renamed from: b */
        public final Object f7137b;

        private C1587b(Uri uri, Object obj) {
            this.f7136a = uri;
            this.f7137b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1587b)) {
                return false;
            }
            C1587b c1587b = (C1587b) obj;
            return this.f7136a.equals(c1587b.f7136a) && C2458p0.m11948b(this.f7137b, c1587b.f7137b);
        }

        public int hashCode() {
            int hashCode = this.f7136a.hashCode() * 31;
            Object obj = this.f7137b;
            return hashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* renamed from: c.i.a.a.a1$c */
    /* loaded from: classes.dex */
    public static final class C1588c {

        /* renamed from: A */
        private float f7138A;

        /* renamed from: B */
        private float f7139B;

        /* renamed from: a */
        private String f7140a;

        /* renamed from: b */
        private Uri f7141b;

        /* renamed from: c */
        private String f7142c;

        /* renamed from: d */
        private long f7143d;

        /* renamed from: e */
        private long f7144e;

        /* renamed from: f */
        private boolean f7145f;

        /* renamed from: g */
        private boolean f7146g;

        /* renamed from: h */
        private boolean f7147h;

        /* renamed from: i */
        private Uri f7148i;

        /* renamed from: j */
        private Map<String, String> f7149j;

        /* renamed from: k */
        private UUID f7150k;

        /* renamed from: l */
        private boolean f7151l;

        /* renamed from: m */
        private boolean f7152m;

        /* renamed from: n */
        private boolean f7153n;

        /* renamed from: o */
        private List<Integer> f7154o;

        /* renamed from: p */
        private byte[] f7155p;

        /* renamed from: q */
        private List<C2179c> f7156q;

        /* renamed from: r */
        private String f7157r;

        /* renamed from: s */
        private List<?> f7158s;

        /* renamed from: t */
        private Uri f7159t;

        /* renamed from: u */
        private Object f7160u;

        /* renamed from: v */
        private Object f7161v;

        /* renamed from: w */
        private C1596b1 f7162w;

        /* renamed from: x */
        private long f7163x;

        /* renamed from: y */
        private long f7164y;

        /* renamed from: z */
        private long f7165z;

        public C1588c() {
            this.f7144e = Long.MIN_VALUE;
            this.f7154o = Collections.emptyList();
            this.f7149j = Collections.emptyMap();
            this.f7156q = Collections.emptyList();
            this.f7158s = Collections.emptyList();
            this.f7163x = -9223372036854775807L;
            this.f7164y = -9223372036854775807L;
            this.f7165z = -9223372036854775807L;
            this.f7138A = -3.4028235E38f;
            this.f7139B = -3.4028235E38f;
        }

        private C1588c(C1585a1 c1585a1) {
            this();
            C1589d c1589d = c1585a1.f7135e;
            this.f7144e = c1589d.f7167b;
            this.f7145f = c1589d.f7168c;
            this.f7146g = c1589d.f7169d;
            this.f7143d = c1589d.f7166a;
            this.f7147h = c1589d.f7170e;
            this.f7140a = c1585a1.f7131a;
            this.f7162w = c1585a1.f7134d;
            C1591f c1591f = c1585a1.f7133c;
            this.f7163x = c1591f.f7180b;
            this.f7164y = c1591f.f7181c;
            this.f7165z = c1591f.f7182d;
            this.f7138A = c1591f.f7183e;
            this.f7139B = c1591f.f7184f;
            C1592g c1592g = c1585a1.f7132b;
            if (c1592g != null) {
                this.f7157r = c1592g.f7190f;
                this.f7142c = c1592g.f7186b;
                this.f7141b = c1592g.f7185a;
                this.f7156q = c1592g.f7189e;
                this.f7158s = c1592g.f7191g;
                this.f7161v = c1592g.f7192h;
                C1590e c1590e = c1592g.f7187c;
                if (c1590e != null) {
                    this.f7148i = c1590e.f7172b;
                    this.f7149j = c1590e.f7173c;
                    this.f7151l = c1590e.f7174d;
                    this.f7153n = c1590e.f7176f;
                    this.f7152m = c1590e.f7175e;
                    this.f7154o = c1590e.f7177g;
                    this.f7150k = c1590e.f7171a;
                    this.f7155p = c1590e.mo6976a();
                }
                C1587b c1587b = c1592g.f7188d;
                if (c1587b == null) {
                    return;
                }
                this.f7159t = c1587b.f7136a;
                this.f7160u = c1587b.f7137b;
            }
        }

        /* renamed from: a */
        public C1585a1 mo6967a() {
            C1592g c1592g;
            C2427f.m11767f(this.f7148i == null || this.f7150k != null);
            Uri uri = this.f7141b;
            if (uri != null) {
                String str = this.f7142c;
                UUID uuid = this.f7150k;
                C1590e c1590e = uuid != null ? new C1590e(uuid, this.f7148i, this.f7149j, this.f7151l, this.f7153n, this.f7152m, this.f7154o, this.f7155p) : null;
                Uri uri2 = this.f7159t;
                C1592g c1592g2 = new C1592g(uri, str, c1590e, uri2 != null ? new C1587b(uri2, this.f7160u) : null, this.f7156q, this.f7157r, this.f7158s, this.f7161v);
                String str2 = this.f7140a;
                if (str2 == null) {
                    str2 = uri.toString();
                }
                this.f7140a = str2;
                c1592g = c1592g2;
            } else {
                c1592g = null;
            }
            String str3 = (String) C2427f.m11766e(this.f7140a);
            C1589d c1589d = new C1589d(this.f7143d, this.f7144e, this.f7145f, this.f7146g, this.f7147h);
            C1591f c1591f = new C1591f(this.f7163x, this.f7164y, this.f7165z, this.f7138A, this.f7139B);
            C1596b1 c1596b1 = this.f7162w;
            if (c1596b1 == null) {
                c1596b1 = new C1596b1.C1598b().mo6989a();
            }
            return new C1585a1(str3, c1589d, c1592g, c1591f, c1596b1);
        }

        /* renamed from: b */
        public C1588c mo6968b(String str) {
            this.f7157r = str;
            return this;
        }

        /* renamed from: c */
        public C1588c mo6969c(long j) {
            this.f7163x = j;
            return this;
        }

        /* renamed from: d */
        public C1588c mo6970d(String str) {
            this.f7140a = str;
            return this;
        }

        /* renamed from: e */
        public C1588c mo6971e(List<C2179c> list) {
            this.f7156q = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* renamed from: f */
        public C1588c mo6972f(Object obj) {
            this.f7161v = obj;
            return this;
        }

        /* renamed from: g */
        public C1588c mo6973g(Uri uri) {
            this.f7141b = uri;
            return this;
        }
    }

    /* renamed from: c.i.a.a.a1$d */
    /* loaded from: classes.dex */
    public static final class C1589d {

        /* renamed from: a */
        public final long f7166a;

        /* renamed from: b */
        public final long f7167b;

        /* renamed from: c */
        public final boolean f7168c;

        /* renamed from: d */
        public final boolean f7169d;

        /* renamed from: e */
        public final boolean f7170e;

        private C1589d(long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f7166a = j;
            this.f7167b = j2;
            this.f7168c = z;
            this.f7169d = z2;
            this.f7170e = z3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1589d)) {
                return false;
            }
            C1589d c1589d = (C1589d) obj;
            return this.f7166a == c1589d.f7166a && this.f7167b == c1589d.f7167b && this.f7168c == c1589d.f7168c && this.f7169d == c1589d.f7169d && this.f7170e == c1589d.f7170e;
        }

        public int hashCode() {
            long j = this.f7166a;
            long j2 = this.f7167b;
            return (((((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f7168c ? 1 : 0)) * 31) + (this.f7169d ? 1 : 0)) * 31) + (this.f7170e ? 1 : 0);
        }
    }

    /* renamed from: c.i.a.a.a1$e */
    /* loaded from: classes.dex */
    public static final class C1590e {

        /* renamed from: a */
        public final UUID f7171a;

        /* renamed from: b */
        public final Uri f7172b;

        /* renamed from: c */
        public final Map<String, String> f7173c;

        /* renamed from: d */
        public final boolean f7174d;

        /* renamed from: e */
        public final boolean f7175e;

        /* renamed from: f */
        public final boolean f7176f;

        /* renamed from: g */
        public final List<Integer> f7177g;

        /* renamed from: h */
        private final byte[] f7178h;

        private C1590e(UUID uuid, Uri uri, Map<String, String> map, boolean z, boolean z2, boolean z3, List<Integer> list, byte[] bArr) {
            C2427f.m11762a(!z2 || uri != null);
            this.f7171a = uuid;
            this.f7172b = uri;
            this.f7173c = map;
            this.f7174d = z;
            this.f7176f = z2;
            this.f7175e = z3;
            this.f7177g = list;
            this.f7178h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }

        /* renamed from: a */
        public byte[] mo6976a() {
            byte[] bArr = this.f7178h;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1590e)) {
                return false;
            }
            C1590e c1590e = (C1590e) obj;
            return this.f7171a.equals(c1590e.f7171a) && C2458p0.m11948b(this.f7172b, c1590e.f7172b) && C2458p0.m11948b(this.f7173c, c1590e.f7173c) && this.f7174d == c1590e.f7174d && this.f7176f == c1590e.f7176f && this.f7175e == c1590e.f7175e && this.f7177g.equals(c1590e.f7177g) && Arrays.equals(this.f7178h, c1590e.f7178h);
        }

        public int hashCode() {
            int hashCode = this.f7171a.hashCode() * 31;
            Uri uri = this.f7172b;
            return ((((((((((((hashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f7173c.hashCode()) * 31) + (this.f7174d ? 1 : 0)) * 31) + (this.f7176f ? 1 : 0)) * 31) + (this.f7175e ? 1 : 0)) * 31) + this.f7177g.hashCode()) * 31) + Arrays.hashCode(this.f7178h);
        }
    }

    /* renamed from: c.i.a.a.a1$f */
    /* loaded from: classes.dex */
    public static final class C1591f {

        /* renamed from: a */
        public static final C1591f f7179a = new C1591f(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

        /* renamed from: b */
        public final long f7180b;

        /* renamed from: c */
        public final long f7181c;

        /* renamed from: d */
        public final long f7182d;

        /* renamed from: e */
        public final float f7183e;

        /* renamed from: f */
        public final float f7184f;

        public C1591f(long j, long j2, long j3, float f, float f2) {
            this.f7180b = j;
            this.f7181c = j2;
            this.f7182d = j3;
            this.f7183e = f;
            this.f7184f = f2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1591f)) {
                return false;
            }
            C1591f c1591f = (C1591f) obj;
            return this.f7180b == c1591f.f7180b && this.f7181c == c1591f.f7181c && this.f7182d == c1591f.f7182d && this.f7183e == c1591f.f7183e && this.f7184f == c1591f.f7184f;
        }

        public int hashCode() {
            long j = this.f7180b;
            long j2 = this.f7181c;
            long j3 = this.f7182d;
            int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            float f = this.f7183e;
            int i2 = 0;
            int floatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
            float f2 = this.f7184f;
            if (f2 != 0.0f) {
                i2 = Float.floatToIntBits(f2);
            }
            return floatToIntBits + i2;
        }
    }

    /* renamed from: c.i.a.a.a1$g */
    /* loaded from: classes.dex */
    public static final class C1592g {

        /* renamed from: a */
        public final Uri f7185a;

        /* renamed from: b */
        public final String f7186b;

        /* renamed from: c */
        public final C1590e f7187c;

        /* renamed from: d */
        public final C1587b f7188d;

        /* renamed from: e */
        public final List<C2179c> f7189e;

        /* renamed from: f */
        public final String f7190f;

        /* renamed from: g */
        public final List<?> f7191g;

        /* renamed from: h */
        public final Object f7192h;

        private C1592g(Uri uri, String str, C1590e c1590e, C1587b c1587b, List<C2179c> list, String str2, List<?> list2, Object obj) {
            this.f7185a = uri;
            this.f7186b = str;
            this.f7187c = c1590e;
            this.f7188d = c1587b;
            this.f7189e = list;
            this.f7190f = str2;
            this.f7191g = list2;
            this.f7192h = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1592g)) {
                return false;
            }
            C1592g c1592g = (C1592g) obj;
            return this.f7185a.equals(c1592g.f7185a) && C2458p0.m11948b(this.f7186b, c1592g.f7186b) && C2458p0.m11948b(this.f7187c, c1592g.f7187c) && C2458p0.m11948b(this.f7188d, c1592g.f7188d) && this.f7189e.equals(c1592g.f7189e) && C2458p0.m11948b(this.f7190f, c1592g.f7190f) && this.f7191g.equals(c1592g.f7191g) && C2458p0.m11948b(this.f7192h, c1592g.f7192h);
        }

        public int hashCode() {
            int hashCode = this.f7185a.hashCode() * 31;
            String str = this.f7186b;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            C1590e c1590e = this.f7187c;
            int hashCode3 = (hashCode2 + (c1590e == null ? 0 : c1590e.hashCode())) * 31;
            C1587b c1587b = this.f7188d;
            int hashCode4 = (((hashCode3 + (c1587b == null ? 0 : c1587b.hashCode())) * 31) + this.f7189e.hashCode()) * 31;
            String str2 = this.f7190f;
            int hashCode5 = (((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f7191g.hashCode()) * 31;
            Object obj = this.f7192h;
            if (obj != null) {
                i = obj.hashCode();
            }
            return hashCode5 + i;
        }
    }

    private C1585a1(String str, C1589d c1589d, C1592g c1592g, C1591f c1591f, C1596b1 c1596b1) {
        this.f7131a = str;
        this.f7132b = c1592g;
        this.f7133c = c1591f;
        this.f7134d = c1596b1;
        this.f7135e = c1589d;
    }

    /* renamed from: b */
    public static C1585a1 m7766b(Uri uri) {
        return new C1588c().mo6973g(uri).mo6967a();
    }

    /* renamed from: a */
    public C1588c mo6962a() {
        return new C1588c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1585a1)) {
            return false;
        }
        C1585a1 c1585a1 = (C1585a1) obj;
        return C2458p0.m11948b(this.f7131a, c1585a1.f7131a) && this.f7135e.equals(c1585a1.f7135e) && C2458p0.m11948b(this.f7132b, c1585a1.f7132b) && C2458p0.m11948b(this.f7133c, c1585a1.f7133c) && C2458p0.m11948b(this.f7134d, c1585a1.f7134d);
    }

    public int hashCode() {
        int hashCode = this.f7131a.hashCode() * 31;
        C1592g c1592g = this.f7132b;
        return ((((((hashCode + (c1592g != null ? c1592g.hashCode() : 0)) * 31) + this.f7133c.hashCode()) * 31) + this.f7135e.hashCode()) * 31) + this.f7134d.hashCode();
    }
}
