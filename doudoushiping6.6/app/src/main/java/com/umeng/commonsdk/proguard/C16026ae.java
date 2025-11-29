package com.umeng.commonsdk.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.umeng.commonsdk.proguard.ae */
/* loaded from: classes3.dex */
public class C16026ae extends AbstractC16062g {

    /* renamed from: d */
    private static final C16074m f49766d = new C16074m("");

    /* renamed from: e */
    private static final C16056b f49767e = new C16056b("", (byte) 0, 0);

    /* renamed from: f */
    private static final byte[] f49768f = new byte[16];

    /* renamed from: h */
    private static final byte f49769h = -126;

    /* renamed from: i */
    private static final byte f49770i = 1;

    /* renamed from: j */
    private static final byte f49771j = 31;

    /* renamed from: k */
    private static final byte f49772k = -32;

    /* renamed from: l */
    private static final int f49773l = 5;

    /* renamed from: a */
    byte[] f49774a;

    /* renamed from: b */
    byte[] f49775b;

    /* renamed from: c */
    byte[] f49776c;

    /* renamed from: m */
    private C16045ar f49777m;

    /* renamed from: n */
    private short f49778n;

    /* renamed from: o */
    private C16056b f49779o;

    /* renamed from: p */
    private Boolean f49780p;

    /* renamed from: q */
    private final long f49781q;

    /* renamed from: r */
    private byte[] f49782r;

    /* renamed from: c */
    private int m24434c(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: c */
    private long m24433c(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: c */
    private boolean m24435c(byte b) {
        int i = b & C16075n.f50006m;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    private long m24430d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* renamed from: g */
    private int m24426g(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24334a() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: c */
    public void mo24318c() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: e */
    public void mo24316e() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: f */
    public void mo24315f() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: g */
    public void mo24314g() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: i */
    public void mo24312i() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: m */
    public void mo24308m() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: o */
    public void mo24306o() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: q */
    public void mo24304q() throws C16079r {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: s */
    public void mo24302s() throws C16079r {
    }

    static {
        byte[] bArr = f49768f;
        bArr[0] = 0;
        bArr[2] = 1;
        bArr[3] = 3;
        bArr[6] = 4;
        bArr[8] = 5;
        bArr[10] = 6;
        bArr[4] = 7;
        bArr[11] = 8;
        bArr[15] = 9;
        bArr[14] = 10;
        bArr[13] = 11;
        bArr[12] = 12;
    }

    /* renamed from: com.umeng.commonsdk.proguard.ae$a */
    /* loaded from: classes3.dex */
    public static class C16027a implements AbstractC16039am {

        /* renamed from: a */
        private final long f49783a;

        public C16027a() {
            this.f49783a = -1L;
        }

        public C16027a(int i) {
            this.f49783a = i;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16039am
        /* renamed from: a */
        public AbstractC16062g mo24389a(AbstractC16029af afVar) {
            return new C16026ae(afVar, this.f49783a);
        }
    }

    /* renamed from: com.umeng.commonsdk.proguard.ae$b */
    /* loaded from: classes5.dex */
    private static class C16028b {

        /* renamed from: a */
        public static final byte f49784a = 1;

        /* renamed from: b */
        public static final byte f49785b = 2;

        /* renamed from: c */
        public static final byte f49786c = 3;

        /* renamed from: d */
        public static final byte f49787d = 4;

        /* renamed from: e */
        public static final byte f49788e = 5;

        /* renamed from: f */
        public static final byte f49789f = 6;

        /* renamed from: g */
        public static final byte f49790g = 7;

        /* renamed from: h */
        public static final byte f49791h = 8;

        /* renamed from: i */
        public static final byte f49792i = 9;

        /* renamed from: j */
        public static final byte f49793j = 10;

        /* renamed from: k */
        public static final byte f49794k = 11;

        /* renamed from: l */
        public static final byte f49795l = 12;

        private C16028b() {
        }
    }

    public C16026ae(AbstractC16029af afVar, long j) {
        super(afVar);
        this.f49777m = new C16045ar(15);
        this.f49778n = (short) 0;
        this.f49779o = null;
        this.f49780p = null;
        this.f49774a = new byte[5];
        this.f49775b = new byte[10];
        this.f49782r = new byte[1];
        this.f49776c = new byte[1];
        this.f49781q = j;
    }

    public C16026ae(AbstractC16029af afVar) {
        this(afVar, -1L);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: B */
    public void mo24337B() {
        this.f49777m.m24385c();
        this.f49778n = (short) 0;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24326a(C16060e eVar) throws C16079r {
        m24438b(f49769h);
        m24431d(((eVar.f49926b << 5) & (-32)) | 1);
        m24437b(eVar.f49927c);
        mo24323a(eVar.f49925a);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24324a(C16074m mVar) throws C16079r {
        this.f49777m.m24387a(this.f49778n);
        this.f49778n = (short) 0;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: b */
    public void mo24319b() throws C16079r {
        this.f49778n = this.f49777m.m24388a();
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24329a(C16056b bVar) throws C16079r {
        if (bVar.f49915b == 2) {
            this.f49779o = bVar;
        } else {
            m24441a(bVar, (byte) -1);
        }
    }

    /* renamed from: a */
    private void m24441a(C16056b bVar, byte b) throws C16079r {
        if (b == -1) {
            b = m24429e(bVar.f49915b);
        }
        if (bVar.f49916c <= this.f49778n || bVar.f49916c - this.f49778n > 15) {
            m24438b(b);
            mo24321a(bVar.f49916c);
        } else {
            m24431d(b | ((bVar.f49916c - this.f49778n) << 4));
        }
        this.f49778n = bVar.f49916c;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: d */
    public void mo24317d() throws C16079r {
        m24438b((byte) 0);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24327a(C16059d dVar) throws C16079r {
        if (dVar.f49924c == 0) {
            m24431d(0);
            return;
        }
        m24437b(dVar.f49924c);
        m24431d(m24429e(dVar.f49923b) | (m24429e(dVar.f49922a) << 4));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24328a(C16058c cVar) throws C16079r {
        m24443a(cVar.f49920a, cVar.f49921b);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24325a(C16071j jVar) throws C16079r {
        m24443a(jVar.f49978a, jVar.f49979b);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24320a(boolean z) throws C16079r {
        C16056b bVar = this.f49779o;
        byte b = 1;
        if (bVar != null) {
            if (!z) {
                b = 2;
            }
            m24441a(bVar, b);
            this.f49779o = null;
            return;
        }
        if (!z) {
            b = 2;
        }
        m24438b(b);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24333a(byte b) throws C16079r {
        m24438b(b);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24321a(short s) throws C16079r {
        m24437b(m24434c((int) s));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24331a(int i) throws C16079r {
        m24437b(m24434c(i));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24330a(long j) throws C16079r {
        m24436b(m24433c(j));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24332a(double d) throws C16079r {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        m24442a(Double.doubleToLongBits(d), bArr, 0);
        this.f49932g.m24425b(bArr);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24323a(String str) throws C16079r {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m24439a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C16079r("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24322a(ByteBuffer byteBuffer) throws C16079r {
        m24439a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    /* renamed from: a */
    private void m24439a(byte[] bArr, int i, int i2) throws C16079r {
        m24437b(i2);
        this.f49932g.mo24204b(bArr, i, i2);
    }

    /* renamed from: a */
    protected void m24443a(byte b, int i) throws C16079r {
        if (i <= 14) {
            m24431d(m24429e(b) | (i << 4));
            return;
        }
        m24431d(m24429e(b) | 240);
        m24437b(i);
    }

    /* renamed from: b */
    private void m24437b(int i) throws C16079r {
        int i2 = 0;
        while ((i & (-128)) != 0) {
            i2++;
            this.f49774a[i2] = (byte) ((i & 127) | 128);
            i >>>= 7;
        }
        this.f49774a[i2] = (byte) i;
        this.f49932g.mo24204b(this.f49774a, 0, i2 + 1);
    }

    /* renamed from: b */
    private void m24436b(long j) throws C16079r {
        int i = 0;
        while (((-128) & j) != 0) {
            i++;
            this.f49775b[i] = (byte) ((127 & j) | 128);
            j >>>= 7;
        }
        this.f49775b[i] = (byte) j;
        this.f49932g.mo24204b(this.f49775b, 0, i + 1);
    }

    /* renamed from: a */
    private void m24442a(long j, byte[] bArr, int i) {
        bArr[i + 0] = (byte) (j & 255);
        bArr[i + 1] = (byte) ((j >> 8) & 255);
        bArr[i + 2] = (byte) ((j >> 16) & 255);
        bArr[i + 3] = (byte) ((j >> 24) & 255);
        bArr[i + 4] = (byte) ((j >> 32) & 255);
        bArr[i + 5] = (byte) ((j >> 40) & 255);
        bArr[i + 6] = (byte) ((j >> 48) & 255);
        bArr[i + 7] = (byte) ((j >> 56) & 255);
    }

    /* renamed from: b */
    private void m24438b(byte b) throws C16079r {
        this.f49782r[0] = b;
        this.f49932g.m24425b(this.f49782r);
    }

    /* renamed from: d */
    private void m24431d(int i) throws C16079r {
        m24438b((byte) i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: h */
    public C16060e mo24313h() throws C16079r {
        byte u = mo24300u();
        if (u == -126) {
            byte u2 = mo24300u();
            byte b = (byte) (u2 & f49771j);
            if (b == 1) {
                int E = m24445E();
                return new C16060e(mo24295z(), (byte) ((u2 >> 5) & 3), E);
            }
            throw new C16038al("Expected version 1 but got " + ((int) b));
        }
        throw new C16038al("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(u));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: j */
    public C16074m mo24311j() throws C16079r {
        this.f49777m.m24387a(this.f49778n);
        this.f49778n = (short) 0;
        return f49766d;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: k */
    public void mo24310k() throws C16079r {
        this.f49778n = this.f49777m.m24388a();
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: l */
    public C16056b mo24309l() throws C16079r {
        short s;
        byte u = mo24300u();
        if (u == 0) {
            return f49767e;
        }
        short s2 = (short) ((u & 240) >> 4);
        if (s2 == 0) {
            s = mo24299v();
        } else {
            s = (short) (this.f49778n + s2);
        }
        byte b = (byte) (u & C16075n.f50006m);
        C16056b bVar = new C16056b("", m24432d(b), s);
        if (m24435c(u)) {
            this.f49780p = b == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f49778n = bVar.f49916c;
        return bVar;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: n */
    public C16059d mo24307n() throws C16079r {
        int E = m24445E();
        byte u = E == 0 ? (byte) 0 : mo24300u();
        return new C16059d(m24432d((byte) (u >> 4)), m24432d((byte) (u & C16075n.f50006m)), E);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: p */
    public C16058c mo24305p() throws C16079r {
        byte u = mo24300u();
        int i = (u >> 4) & 15;
        if (i == 15) {
            i = m24445E();
        }
        return new C16058c(m24432d(u), i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: r */
    public C16071j mo24303r() throws C16079r {
        return new C16071j(mo24305p());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: t */
    public boolean mo24301t() throws C16079r {
        Boolean bool = this.f49780p;
        if (bool == null) {
            return mo24300u() == 1;
        }
        boolean booleanValue = bool.booleanValue();
        this.f49780p = null;
        return booleanValue;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: u */
    public byte mo24300u() throws C16079r {
        if (this.f49932g.mo24198h() > 0) {
            byte b = this.f49932g.mo24200f()[this.f49932g.mo24199g()];
            this.f49932g.mo24208a(1);
            return b;
        }
        this.f49932g.m24424d(this.f49776c, 0, 1);
        return this.f49776c[0];
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: v */
    public short mo24299v() throws C16079r {
        return (short) m24426g(m24445E());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: w */
    public int mo24298w() throws C16079r {
        return m24426g(m24445E());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: x */
    public long mo24297x() throws C16079r {
        return m24430d(m24444F());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: y */
    public double mo24296y() throws C16079r {
        byte[] bArr = new byte[8];
        this.f49932g.m24424d(bArr, 0, 8);
        return Double.longBitsToDouble(m24440a(bArr));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: z */
    public String mo24295z() throws C16079r {
        int E = m24445E();
        m24427f(E);
        if (E == 0) {
            return "";
        }
        try {
            if (this.f49932g.mo24198h() < E) {
                return new String(m24428e(E), "UTF-8");
            }
            String str = new String(this.f49932g.mo24200f(), this.f49932g.mo24199g(), E, "UTF-8");
            this.f49932g.mo24208a(E);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C16079r("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: A */
    public ByteBuffer mo24338A() throws C16079r {
        int E = m24445E();
        m24427f(E);
        if (E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[E];
        this.f49932g.m24424d(bArr, 0, E);
        return ByteBuffer.wrap(bArr);
    }

    /* renamed from: e */
    private byte[] m24428e(int i) throws C16079r {
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        this.f49932g.m24424d(bArr, 0, i);
        return bArr;
    }

    /* renamed from: f */
    private void m24427f(int i) throws C16038al {
        if (i >= 0) {
            long j = this.f49781q;
            if (j != -1 && i > j) {
                throw new C16038al("Length exceeded max allowed: " + i);
            }
            return;
        }
        throw new C16038al("Negative length: " + i);
    }

    /* renamed from: E */
    private int m24445E() throws C16079r {
        int i = 0;
        if (this.f49932g.mo24198h() >= 5) {
            byte[] f = this.f49932g.mo24200f();
            int g = this.f49932g.mo24199g();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                byte b = f[g + i];
                i2 |= (b & C19592n.f60140b) << i3;
                if ((b & C19592n.f60139a) != 128) {
                    this.f49932g.mo24208a(i + 1);
                    return i2;
                }
                i3 += 7;
                i++;
            }
        } else {
            int i4 = 0;
            while (true) {
                byte u = mo24300u();
                i |= (u & C19592n.f60140b) << i4;
                if ((u & C19592n.f60139a) != 128) {
                    return i;
                }
                i4 += 7;
            }
        }
    }

    /* renamed from: F */
    private long m24444F() throws C16079r {
        int i = 0;
        long j = 0;
        if (this.f49932g.mo24198h() >= 10) {
            byte[] f = this.f49932g.mo24200f();
            int g = this.f49932g.mo24199g();
            int i2 = 0;
            while (true) {
                byte b = f[g + i];
                j |= (b & C19592n.f60140b) << i2;
                if ((b & C19592n.f60139a) != 128) {
                    break;
                }
                i2 += 7;
                i++;
            }
            this.f49932g.mo24208a(i + 1);
        } else {
            while (true) {
                byte u = mo24300u();
                j |= (u & C19592n.f60140b) << i;
                if ((u & C19592n.f60139a) != 128) {
                    break;
                }
                i += 7;
            }
        }
        return j;
    }

    /* renamed from: a */
    private long m24440a(byte[] bArr) {
        return ((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (255 & bArr[0]);
    }

    /* renamed from: d */
    private byte m24432d(byte b) throws C16038al {
        byte b2 = (byte) (b & C16075n.f50006m);
        switch (b2) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return C16075n.f50006m;
            case 10:
                return C16075n.f50005l;
            case 11:
                return (byte) 13;
            case 12:
                return (byte) 12;
            default:
                throw new C16038al("don't know what type: " + ((int) b2));
        }
    }

    /* renamed from: e */
    private byte m24429e(byte b) {
        return f49768f[b];
    }
}
