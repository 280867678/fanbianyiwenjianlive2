package p063c.p120j.p121a.p122a;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p120j.p121a.p122a.C1638b1;
import p063c.p120j.p121a.p122a.p152l2.C2221c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.a1 */
/* loaded from: classes.dex */
public final class C1627a1 {

    /* renamed from: a */
    public final String f7165a;

    /* renamed from: b */
    public final C1634g f7166b;

    /* renamed from: c */
    public final C1633f f7167c;

    /* renamed from: d */
    public final C1638b1 f7168d;

    /* renamed from: e */
    public final C1631d f7169e;

    /* renamed from: c.j.a.a.a1$b */
    /* loaded from: classes.dex */
    public static final class C1629b {

        /* renamed from: a */
        public final Uri f7170a;

        /* renamed from: b */
        public final Object f7171b;

        private C1629b(Uri uri, Object obj) {
            this.f7170a = uri;
            this.f7171b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1629b)) {
                return false;
            }
            C1629b c1629b = (C1629b) obj;
            return this.f7170a.equals(c1629b.f7170a) && C2500p0.m18408b(this.f7171b, c1629b.f7171b);
        }

        public int hashCode() {
            int hashCode = this.f7170a.hashCode() * 31;
            Object obj = this.f7171b;
            return hashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* renamed from: c.j.a.a.a1$c */
    /* loaded from: classes.dex */
    public static final class C1630c {

        /* renamed from: A */
        private float f7172A;

        /* renamed from: B */
        private float f7173B;

        /* renamed from: a */
        private String f7174a;

        /* renamed from: b */
        private Uri f7175b;

        /* renamed from: c */
        private String f7176c;

        /* renamed from: d */
        private long f7177d;

        /* renamed from: e */
        private long f7178e;

        /* renamed from: f */
        private boolean f7179f;

        /* renamed from: g */
        private boolean f7180g;

        /* renamed from: h */
        private boolean f7181h;

        /* renamed from: i */
        private Uri f7182i;

        /* renamed from: j */
        private Map<String, String> f7183j;

        /* renamed from: k */
        private UUID f7184k;

        /* renamed from: l */
        private boolean f7185l;

        /* renamed from: m */
        private boolean f7186m;

        /* renamed from: n */
        private boolean f7187n;

        /* renamed from: o */
        private List<Integer> f7188o;

        /* renamed from: p */
        private byte[] f7189p;

        /* renamed from: q */
        private List<C2221c> f7190q;

        /* renamed from: r */
        private String f7191r;

        /* renamed from: s */
        private List<?> f7192s;

        /* renamed from: t */
        private Uri f7193t;

        /* renamed from: u */
        private Object f7194u;

        /* renamed from: v */
        private Object f7195v;

        /* renamed from: w */
        private C1638b1 f7196w;

        /* renamed from: x */
        private long f7197x;

        /* renamed from: y */
        private long f7198y;

        /* renamed from: z */
        private long f7199z;

        public C1630c() {
            this.f7178e = Long.MIN_VALUE;
            this.f7188o = Collections.emptyList();
            this.f7183j = Collections.emptyMap();
            this.f7190q = Collections.emptyList();
            this.f7192s = Collections.emptyList();
            this.f7197x = -9223372036854775807L;
            this.f7198y = -9223372036854775807L;
            this.f7199z = -9223372036854775807L;
            this.f7172A = -3.4028235E38f;
            this.f7173B = -3.4028235E38f;
        }

        private C1630c(C1627a1 c1627a1) {
            this();
            C1631d c1631d = c1627a1.f7169e;
            this.f7178e = c1631d.f7201b;
            this.f7179f = c1631d.f7202c;
            this.f7180g = c1631d.f7203d;
            this.f7177d = c1631d.f7200a;
            this.f7181h = c1631d.f7204e;
            this.f7174a = c1627a1.f7165a;
            this.f7196w = c1627a1.f7168d;
            C1633f c1633f = c1627a1.f7167c;
            this.f7197x = c1633f.f7214b;
            this.f7198y = c1633f.f7215c;
            this.f7199z = c1633f.f7216d;
            this.f7172A = c1633f.f7217e;
            this.f7173B = c1633f.f7218f;
            C1634g c1634g = c1627a1.f7166b;
            if (c1634g != null) {
                this.f7191r = c1634g.f7224f;
                this.f7176c = c1634g.f7220b;
                this.f7175b = c1634g.f7219a;
                this.f7190q = c1634g.f7223e;
                this.f7192s = c1634g.f7225g;
                this.f7195v = c1634g.f7226h;
                C1632e c1632e = c1634g.f7221c;
                if (c1632e != null) {
                    this.f7182i = c1632e.f7206b;
                    this.f7183j = c1632e.f7207c;
                    this.f7185l = c1632e.f7208d;
                    this.f7187n = c1632e.f7210f;
                    this.f7186m = c1632e.f7209e;
                    this.f7188o = c1632e.f7211g;
                    this.f7184k = c1632e.f7205a;
                    this.f7189p = c1632e.m21349a();
                }
                C1629b c1629b = c1634g.f7222d;
                if (c1629b == null) {
                    return;
                }
                this.f7193t = c1629b.f7170a;
                this.f7194u = c1629b.f7171b;
            }
        }

        /* renamed from: a */
        public C1627a1 m21356a() {
            C1634g c1634g;
            C2469f.m18566f(this.f7182i == null || this.f7184k != null);
            Uri uri = this.f7175b;
            if (uri != null) {
                String str = this.f7176c;
                UUID uuid = this.f7184k;
                C1632e c1632e = uuid != null ? new C1632e(uuid, this.f7182i, this.f7183j, this.f7185l, this.f7187n, this.f7186m, this.f7188o, this.f7189p) : null;
                Uri uri2 = this.f7193t;
                C1634g c1634g2 = new C1634g(uri, str, c1632e, uri2 != null ? new C1629b(uri2, this.f7194u) : null, this.f7190q, this.f7191r, this.f7192s, this.f7195v);
                String str2 = this.f7174a;
                if (str2 == null) {
                    str2 = uri.toString();
                }
                this.f7174a = str2;
                c1634g = c1634g2;
            } else {
                c1634g = null;
            }
            String str3 = (String) C2469f.m18567e(this.f7174a);
            C1631d c1631d = new C1631d(this.f7177d, this.f7178e, this.f7179f, this.f7180g, this.f7181h);
            C1633f c1633f = new C1633f(this.f7197x, this.f7198y, this.f7199z, this.f7172A, this.f7173B);
            C1638b1 c1638b1 = this.f7196w;
            if (c1638b1 == null) {
                c1638b1 = new C1638b1.C1640b().m21345a();
            }
            return new C1627a1(str3, c1631d, c1634g, c1633f, c1638b1);
        }

        /* renamed from: b */
        public C1630c m21355b(String str) {
            this.f7191r = str;
            return this;
        }

        /* renamed from: c */
        public C1630c m21354c(long j) {
            this.f7197x = j;
            return this;
        }

        /* renamed from: d */
        public C1630c m21353d(String str) {
            this.f7174a = str;
            return this;
        }

        /* renamed from: e */
        public C1630c m21352e(List<C2221c> list) {
            this.f7190q = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* renamed from: f */
        public C1630c m21351f(Object obj) {
            this.f7195v = obj;
            return this;
        }

        /* renamed from: g */
        public C1630c m21350g(Uri uri) {
            this.f7175b = uri;
            return this;
        }
    }

    /* renamed from: c.j.a.a.a1$d */
    /* loaded from: classes.dex */
    public static final class C1631d {

        /* renamed from: a */
        public final long f7200a;

        /* renamed from: b */
        public final long f7201b;

        /* renamed from: c */
        public final boolean f7202c;

        /* renamed from: d */
        public final boolean f7203d;

        /* renamed from: e */
        public final boolean f7204e;

        private C1631d(long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f7200a = j;
            this.f7201b = j2;
            this.f7202c = z;
            this.f7203d = z2;
            this.f7204e = z3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1631d)) {
                return false;
            }
            C1631d c1631d = (C1631d) obj;
            return this.f7200a == c1631d.f7200a && this.f7201b == c1631d.f7201b && this.f7202c == c1631d.f7202c && this.f7203d == c1631d.f7203d && this.f7204e == c1631d.f7204e;
        }

        public int hashCode() {
            long j = this.f7200a;
            long j2 = this.f7201b;
            return (((((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f7202c ? 1 : 0)) * 31) + (this.f7203d ? 1 : 0)) * 31) + (this.f7204e ? 1 : 0);
        }
    }

    /* renamed from: c.j.a.a.a1$e */
    /* loaded from: classes.dex */
    public static final class C1632e {

        /* renamed from: a */
        public final UUID f7205a;

        /* renamed from: b */
        public final Uri f7206b;

        /* renamed from: c */
        public final Map<String, String> f7207c;

        /* renamed from: d */
        public final boolean f7208d;

        /* renamed from: e */
        public final boolean f7209e;

        /* renamed from: f */
        public final boolean f7210f;

        /* renamed from: g */
        public final List<Integer> f7211g;

        /* renamed from: h */
        private final byte[] f7212h;

        private C1632e(UUID uuid, Uri uri, Map<String, String> map, boolean z, boolean z2, boolean z3, List<Integer> list, byte[] bArr) {
            C2469f.m18571a(!z2 || uri != null);
            this.f7205a = uuid;
            this.f7206b = uri;
            this.f7207c = map;
            this.f7208d = z;
            this.f7210f = z2;
            this.f7209e = z3;
            this.f7211g = list;
            this.f7212h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }

        /* renamed from: a */
        public byte[] m21349a() {
            byte[] bArr = this.f7212h;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1632e)) {
                return false;
            }
            C1632e c1632e = (C1632e) obj;
            return this.f7205a.equals(c1632e.f7205a) && C2500p0.m18408b(this.f7206b, c1632e.f7206b) && C2500p0.m18408b(this.f7207c, c1632e.f7207c) && this.f7208d == c1632e.f7208d && this.f7210f == c1632e.f7210f && this.f7209e == c1632e.f7209e && this.f7211g.equals(c1632e.f7211g) && Arrays.equals(this.f7212h, c1632e.f7212h);
        }

        public int hashCode() {
            int hashCode = this.f7205a.hashCode() * 31;
            Uri uri = this.f7206b;
            return ((((((((((((hashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f7207c.hashCode()) * 31) + (this.f7208d ? 1 : 0)) * 31) + (this.f7210f ? 1 : 0)) * 31) + (this.f7209e ? 1 : 0)) * 31) + this.f7211g.hashCode()) * 31) + Arrays.hashCode(this.f7212h);
        }
    }

    /* renamed from: c.j.a.a.a1$f */
    /* loaded from: classes.dex */
    public static final class C1633f {

        /* renamed from: a */
        public static final C1633f f7213a = new C1633f(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

        /* renamed from: b */
        public final long f7214b;

        /* renamed from: c */
        public final long f7215c;

        /* renamed from: d */
        public final long f7216d;

        /* renamed from: e */
        public final float f7217e;

        /* renamed from: f */
        public final float f7218f;

        public C1633f(long j, long j2, long j3, float f, float f2) {
            this.f7214b = j;
            this.f7215c = j2;
            this.f7216d = j3;
            this.f7217e = f;
            this.f7218f = f2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1633f)) {
                return false;
            }
            C1633f c1633f = (C1633f) obj;
            return this.f7214b == c1633f.f7214b && this.f7215c == c1633f.f7215c && this.f7216d == c1633f.f7216d && this.f7217e == c1633f.f7217e && this.f7218f == c1633f.f7218f;
        }

        public int hashCode() {
            long j = this.f7214b;
            long j2 = this.f7215c;
            long j3 = this.f7216d;
            int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            float f = this.f7217e;
            int i2 = 0;
            int floatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
            float f2 = this.f7218f;
            if (f2 != 0.0f) {
                i2 = Float.floatToIntBits(f2);
            }
            return floatToIntBits + i2;
        }
    }

    /* renamed from: c.j.a.a.a1$g */
    /* loaded from: classes.dex */
    public static final class C1634g {

        /* renamed from: a */
        public final Uri f7219a;

        /* renamed from: b */
        public final String f7220b;

        /* renamed from: c */
        public final C1632e f7221c;

        /* renamed from: d */
        public final C1629b f7222d;

        /* renamed from: e */
        public final List<C2221c> f7223e;

        /* renamed from: f */
        public final String f7224f;

        /* renamed from: g */
        public final List<?> f7225g;

        /* renamed from: h */
        public final Object f7226h;

        private C1634g(Uri uri, String str, C1632e c1632e, C1629b c1629b, List<C2221c> list, String str2, List<?> list2, Object obj) {
            this.f7219a = uri;
            this.f7220b = str;
            this.f7221c = c1632e;
            this.f7222d = c1629b;
            this.f7223e = list;
            this.f7224f = str2;
            this.f7225g = list2;
            this.f7226h = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1634g)) {
                return false;
            }
            C1634g c1634g = (C1634g) obj;
            return this.f7219a.equals(c1634g.f7219a) && C2500p0.m18408b(this.f7220b, c1634g.f7220b) && C2500p0.m18408b(this.f7221c, c1634g.f7221c) && C2500p0.m18408b(this.f7222d, c1634g.f7222d) && this.f7223e.equals(c1634g.f7223e) && C2500p0.m18408b(this.f7224f, c1634g.f7224f) && this.f7225g.equals(c1634g.f7225g) && C2500p0.m18408b(this.f7226h, c1634g.f7226h);
        }

        public int hashCode() {
            int hashCode = this.f7219a.hashCode() * 31;
            String str = this.f7220b;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            C1632e c1632e = this.f7221c;
            int hashCode3 = (hashCode2 + (c1632e == null ? 0 : c1632e.hashCode())) * 31;
            C1629b c1629b = this.f7222d;
            int hashCode4 = (((hashCode3 + (c1629b == null ? 0 : c1629b.hashCode())) * 31) + this.f7223e.hashCode()) * 31;
            String str2 = this.f7224f;
            int hashCode5 = (((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f7225g.hashCode()) * 31;
            Object obj = this.f7226h;
            if (obj != null) {
                i = obj.hashCode();
            }
            return hashCode5 + i;
        }
    }

    private C1627a1(String str, C1631d c1631d, C1634g c1634g, C1633f c1633f, C1638b1 c1638b1) {
        this.f7165a = str;
        this.f7166b = c1634g;
        this.f7167c = c1633f;
        this.f7168d = c1638b1;
        this.f7169e = c1631d;
    }

    /* renamed from: b */
    public static C1627a1 m21357b(Uri uri) {
        return new C1630c().m21350g(uri).m21356a();
    }

    /* renamed from: a */
    public C1630c m21358a() {
        return new C1630c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1627a1)) {
            return false;
        }
        C1627a1 c1627a1 = (C1627a1) obj;
        return C2500p0.m18408b(this.f7165a, c1627a1.f7165a) && this.f7169e.equals(c1627a1.f7169e) && C2500p0.m18408b(this.f7166b, c1627a1.f7166b) && C2500p0.m18408b(this.f7167c, c1627a1.f7167c) && C2500p0.m18408b(this.f7168d, c1627a1.f7168d);
    }

    public int hashCode() {
        int hashCode = this.f7165a.hashCode() * 31;
        C1634g c1634g = this.f7166b;
        return ((((((hashCode + (c1634g != null ? c1634g.hashCode() : 0)) * 31) + this.f7167c.hashCode()) * 31) + this.f7169e.hashCode()) * 31) + this.f7168d.hashCode();
    }
}
