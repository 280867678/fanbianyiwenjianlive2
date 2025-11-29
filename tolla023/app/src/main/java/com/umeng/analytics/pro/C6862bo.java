package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.bo */
/* loaded from: classes2.dex */
public class C6862bo extends AbstractC6870bu {

    /* renamed from: d */
    private static final C6875bz f27117d = new C6875bz("");

    /* renamed from: e */
    private static final C6865bp f27118e = new C6865bp("", (byte) 0, 0);

    /* renamed from: f */
    private static final byte[] f27119f;

    /* renamed from: h */
    private static final byte f27120h = -126;

    /* renamed from: i */
    private static final byte f27121i = 1;

    /* renamed from: j */
    private static final byte f27122j = 31;

    /* renamed from: k */
    private static final byte f27123k = -32;

    /* renamed from: l */
    private static final int f27124l = 5;

    /* renamed from: a */
    byte[] f27125a;

    /* renamed from: b */
    byte[] f27126b;

    /* renamed from: c */
    byte[] f27127c;

    /* renamed from: m */
    private C6830at f27128m;

    /* renamed from: n */
    private short f27129n;

    /* renamed from: o */
    private C6865bp f27130o;

    /* renamed from: p */
    private Boolean f27131p;

    /* renamed from: q */
    private final long f27132q;

    /* renamed from: r */
    private byte[] f27133r;

    /* renamed from: com.umeng.analytics.pro.bo$a */
    /* loaded from: classes2.dex */
    public static class C6863a implements AbstractC6872bw {

        /* renamed from: a */
        private final long f27134a;

        public C6863a() {
            this.f27134a = -1L;
        }

        public C6863a(int i) {
            this.f27134a = i;
        }

        @Override // com.umeng.analytics.pro.AbstractC6872bw
        /* renamed from: a */
        public AbstractC6870bu mo3846a(AbstractC6886ci abstractC6886ci) {
            return new C6862bo(abstractC6886ci, this.f27134a);
        }
    }

    /* renamed from: com.umeng.analytics.pro.bo$b */
    /* loaded from: classes2.dex */
    private static class C6864b {

        /* renamed from: a */
        public static final byte f27135a = 1;

        /* renamed from: b */
        public static final byte f27136b = 2;

        /* renamed from: c */
        public static final byte f27137c = 3;

        /* renamed from: d */
        public static final byte f27138d = 4;

        /* renamed from: e */
        public static final byte f27139e = 5;

        /* renamed from: f */
        public static final byte f27140f = 6;

        /* renamed from: g */
        public static final byte f27141g = 7;

        /* renamed from: h */
        public static final byte f27142h = 8;

        /* renamed from: i */
        public static final byte f27143i = 9;

        /* renamed from: j */
        public static final byte f27144j = 10;

        /* renamed from: k */
        public static final byte f27145k = 11;

        /* renamed from: l */
        public static final byte f27146l = 12;

        private C6864b() {
        }
    }

    static {
        f27119f = r0;
        byte[] bArr = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};
    }

    public C6862bo(AbstractC6886ci abstractC6886ci) {
        this(abstractC6886ci, -1L);
    }

    public C6862bo(AbstractC6886ci abstractC6886ci, long j) {
        super(abstractC6886ci);
        this.f27128m = new C6830at(15);
        this.f27129n = (short) 0;
        this.f27130o = null;
        this.f27131p = null;
        this.f27125a = new byte[5];
        this.f27126b = new byte[10];
        this.f27133r = new byte[1];
        this.f27127c = new byte[1];
        this.f27132q = j;
    }

    /* renamed from: E */
    private int m3921E() {
        int i = 0;
        if (this.f27162g.mo3831h() >= 5) {
            byte[] mo3833f = this.f27162g.mo3833f();
            int mo3832g = this.f27162g.mo3832g();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                byte b = mo3833f[mo3832g + i];
                i2 |= (b & Byte.MAX_VALUE) << i3;
                if ((b & 128) != 128) {
                    this.f27162g.mo3841a(i + 1);
                    return i2;
                }
                i3 += 7;
                i++;
            }
        } else {
            int i4 = 0;
            while (true) {
                byte mo3862u = mo3862u();
                i |= (mo3862u & Byte.MAX_VALUE) << i4;
                if ((mo3862u & 128) != 128) {
                    return i;
                }
                i4 += 7;
            }
        }
    }

    /* renamed from: F */
    private long m3920F() {
        byte mo3862u;
        byte b;
        int i = 0;
        long j = 0;
        if (this.f27162g.mo3831h() >= 10) {
            byte[] mo3833f = this.f27162g.mo3833f();
            int mo3832g = this.f27162g.mo3832g();
            long j2 = 0;
            int i2 = 0;
            while (true) {
                j2 |= (b & Byte.MAX_VALUE) << i2;
                if ((mo3833f[mo3832g + i] & 128) != 128) {
                    this.f27162g.mo3841a(i + 1);
                    return j2;
                }
                i2 += 7;
                i++;
            }
        } else {
            while (true) {
                j |= (mo3862u & Byte.MAX_VALUE) << i;
                if ((mo3862u() & 128) != 128) {
                    return j;
                }
                i += 7;
            }
        }
    }

    /* renamed from: a */
    private long m3916a(byte[] bArr) {
        return ((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (255 & bArr[0]);
    }

    /* renamed from: a */
    private void m3918a(long j, byte[] bArr, int i) {
        bArr[i + 0] = (byte) (j & 255);
        bArr[i + 1] = (byte) ((j >> 8) & 255);
        bArr[i + 2] = (byte) ((j >> 16) & 255);
        bArr[i + 3] = (byte) ((j >> 24) & 255);
        bArr[i + 4] = (byte) ((j >> 32) & 255);
        bArr[i + 5] = (byte) ((j >> 40) & 255);
        bArr[i + 6] = (byte) ((j >> 48) & 255);
        bArr[i + 7] = (byte) ((j >> 56) & 255);
    }

    /* renamed from: a */
    private void m3917a(C6865bp c6865bp, byte b) {
        if (b == -1) {
            b = m3905e(c6865bp.f27148b);
        }
        short s = c6865bp.f27149c;
        short s2 = this.f27129n;
        if (s <= s2 || s - s2 > 15) {
            m3914b(b);
            mo3883a(c6865bp.f27149c);
        } else {
            m3907d(b | ((s - s2) << 4));
        }
        this.f27129n = c6865bp.f27149c;
    }

    /* renamed from: a */
    private void m3915a(byte[] bArr, int i, int i2) {
        m3913b(i2);
        this.f27162g.mo3837b(bArr, i, i2);
    }

    /* renamed from: b */
    private void m3914b(byte b) {
        byte[] bArr = this.f27133r;
        bArr[0] = b;
        this.f27162g.m3838b(bArr);
    }

    /* renamed from: b */
    private void m3913b(int i) {
        int i2 = 0;
        while ((i & (-128)) != 0) {
            this.f27125a[i2] = (byte) ((i & 127) | 128);
            i >>>= 7;
            i2++;
        }
        byte[] bArr = this.f27125a;
        bArr[i2] = (byte) i;
        this.f27162g.mo3837b(bArr, 0, i2 + 1);
    }

    /* renamed from: b */
    private void m3912b(long j) {
        int i = 0;
        while (true) {
            int i2 = (((-128) & j) > 0L ? 1 : (((-128) & j) == 0L ? 0 : -1));
            byte[] bArr = this.f27126b;
            int i3 = i + 1;
            if (i2 == 0) {
                bArr[i] = (byte) j;
                this.f27162g.mo3837b(bArr, 0, i3);
                return;
            }
            bArr[i] = (byte) ((127 & j) | 128);
            j >>>= 7;
            i = i3;
        }
    }

    /* renamed from: c */
    private int m3910c(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: c */
    private long m3909c(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: c */
    private boolean m3911c(byte b) {
        int i = b & C6879cb.f27188m;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    private byte m3908d(byte b) {
        byte b2 = (byte) (b & C6879cb.f27188m);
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
                return C6879cb.f27188m;
            case 10:
                return C6879cb.f27187l;
            case 11:
                return C6879cb.f27186k;
            case 12:
                return (byte) 12;
            default:
                throw new C6871bv("don't know what type: " + ((int) b2));
        }
    }

    /* renamed from: d */
    private long m3906d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* renamed from: d */
    private void m3907d(int i) {
        m3914b((byte) i);
    }

    /* renamed from: e */
    private byte m3905e(byte b) {
        return f27119f[b];
    }

    /* renamed from: e */
    private byte[] m3904e(int i) {
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        this.f27162g.m3834d(bArr, 0, i);
        return bArr;
    }

    /* renamed from: f */
    private void m3903f(int i) {
        if (i < 0) {
            throw new C6871bv("Negative length: " + i);
        }
        long j = this.f27132q;
        if (j == -1 || i <= j) {
            return;
        }
        throw new C6871bv("Length exceeded max allowed: " + i);
    }

    /* renamed from: g */
    private int m3902g(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: A */
    public ByteBuffer mo3899A() {
        int m3921E = m3921E();
        m3903f(m3921E);
        if (m3921E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[m3921E];
        this.f27162g.m3834d(bArr, 0, m3921E);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: B */
    public void mo3898B() {
        this.f27128m.m4011c();
        this.f27129n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3896a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3895a(byte b) {
        m3914b(b);
    }

    /* renamed from: a */
    protected void m3919a(byte b, int i) {
        if (i <= 14) {
            m3907d(m3905e(b) | (i << 4));
            return;
        }
        m3907d(m3905e(b) | 240);
        m3913b(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3894a(double d) {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        m3918a(Double.doubleToLongBits(d), bArr, 0);
        this.f27162g.m3838b(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3893a(int i) {
        m3913b(m3910c(i));
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3892a(long j) {
        m3912b(m3909c(j));
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3891a(C6865bp c6865bp) {
        if (c6865bp.f27148b == 2) {
            this.f27130o = c6865bp;
        } else {
            m3917a(c6865bp, (byte) -1);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3890a(C6866bq c6866bq) {
        m3919a(c6866bq.f27150a, c6866bq.f27151b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3889a(C6867br c6867br) {
        int m3905e;
        int i = c6867br.f27154c;
        if (i == 0) {
            m3905e = 0;
        } else {
            m3913b(i);
            m3905e = m3905e(c6867br.f27153b) | (m3905e(c6867br.f27152a) << 4);
        }
        m3907d(m3905e);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3888a(C6868bs c6868bs) {
        m3914b(f27120h);
        m3907d(((c6868bs.f27156b << 5) & (-32)) | 1);
        m3913b(c6868bs.f27157c);
        mo3885a(c6868bs.f27155a);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3887a(C6874by c6874by) {
        m3919a(c6874by.f27172a, c6874by.f27173b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3886a(C6875bz c6875bz) {
        this.f27128m.m4013a(this.f27129n);
        this.f27129n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3885a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m3915a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C6843bb("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3884a(ByteBuffer byteBuffer) {
        m3915a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3883a(short s) {
        m3913b(m3910c((int) s));
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3882a(boolean z) {
        C6865bp c6865bp = this.f27130o;
        byte b = 1;
        if (c6865bp == null) {
            if (!z) {
                b = 2;
            }
            m3914b(b);
            return;
        }
        if (!z) {
            b = 2;
        }
        m3917a(c6865bp, b);
        this.f27130o = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: b */
    public void mo3881b() {
        this.f27129n = this.f27128m.m4014a();
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: c */
    public void mo3880c() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: d */
    public void mo3879d() {
        m3914b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: e */
    public void mo3878e() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: f */
    public void mo3877f() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: g */
    public void mo3876g() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: h */
    public C6868bs mo3875h() {
        byte mo3862u = mo3862u();
        if (mo3862u != -126) {
            throw new C6871bv("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(mo3862u));
        }
        byte mo3862u2 = mo3862u();
        byte b = (byte) (mo3862u2 & f27122j);
        if (b == 1) {
            int m3921E = m3921E();
            return new C6868bs(mo3857z(), (byte) ((mo3862u2 >> 5) & 3), m3921E);
        }
        throw new C6871bv("Expected version 1 but got " + ((int) b));
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: i */
    public void mo3874i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: j */
    public C6875bz mo3873j() {
        this.f27128m.m4013a(this.f27129n);
        this.f27129n = (short) 0;
        return f27117d;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: k */
    public void mo3872k() {
        this.f27129n = this.f27128m.m4014a();
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: l */
    public C6865bp mo3871l() {
        byte mo3862u = mo3862u();
        if (mo3862u == 0) {
            return f27118e;
        }
        short s = (short) ((mo3862u & 240) >> 4);
        short mo3861v = s == 0 ? mo3861v() : (short) (this.f27129n + s);
        byte b = (byte) (mo3862u & C6879cb.f27188m);
        C6865bp c6865bp = new C6865bp("", m3908d(b), mo3861v);
        if (m3911c(mo3862u)) {
            this.f27131p = b == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f27129n = c6865bp.f27149c;
        return c6865bp;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: m */
    public void mo3870m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: n */
    public C6867br mo3869n() {
        int m3921E = m3921E();
        byte mo3862u = m3921E == 0 ? (byte) 0 : mo3862u();
        return new C6867br(m3908d((byte) (mo3862u >> 4)), m3908d((byte) (mo3862u & C6879cb.f27188m)), m3921E);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: o */
    public void mo3868o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: p */
    public C6866bq mo3867p() {
        byte mo3862u = mo3862u();
        int i = (mo3862u >> 4) & 15;
        if (i == 15) {
            i = m3921E();
        }
        return new C6866bq(m3908d(mo3862u), i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: q */
    public void mo3866q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: r */
    public C6874by mo3865r() {
        return new C6874by(mo3867p());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: s */
    public void mo3864s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: t */
    public boolean mo3863t() {
        Boolean bool = this.f27131p;
        if (bool == null) {
            return mo3862u() == 1;
        }
        boolean booleanValue = bool.booleanValue();
        this.f27131p = null;
        return booleanValue;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: u */
    public byte mo3862u() {
        if (this.f27162g.mo3831h() <= 0) {
            this.f27162g.m3834d(this.f27127c, 0, 1);
            return this.f27127c[0];
        }
        byte b = this.f27162g.mo3833f()[this.f27162g.mo3832g()];
        this.f27162g.mo3841a(1);
        return b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: v */
    public short mo3861v() {
        return (short) m3902g(m3921E());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: w */
    public int mo3860w() {
        return m3902g(m3921E());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: x */
    public long mo3859x() {
        return m3906d(m3920F());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: y */
    public double mo3858y() {
        byte[] bArr = new byte[8];
        this.f27162g.m3834d(bArr, 0, 8);
        return Double.longBitsToDouble(m3916a(bArr));
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: z */
    public String mo3857z() {
        int m3921E = m3921E();
        m3903f(m3921E);
        if (m3921E == 0) {
            return "";
        }
        try {
            if (this.f27162g.mo3831h() < m3921E) {
                return new String(m3904e(m3921E), "UTF-8");
            }
            String str = new String(this.f27162g.mo3833f(), this.f27162g.mo3832g(), m3921E, "UTF-8");
            this.f27162g.mo3841a(m3921E);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C6843bb("UTF-8 not supported!");
        }
    }
}
