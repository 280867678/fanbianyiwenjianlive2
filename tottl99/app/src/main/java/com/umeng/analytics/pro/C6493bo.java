package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.bo */
/* loaded from: classes.dex */
public class C6493bo extends AbstractC6501bu {

    /* renamed from: d */
    private static final C6506bz f24198d = new C6506bz("");

    /* renamed from: e */
    private static final C6496bp f24199e = new C6496bp("", (byte) 0, 0);

    /* renamed from: f */
    private static final byte[] f24200f;

    /* renamed from: h */
    private static final byte f24201h = -126;

    /* renamed from: i */
    private static final byte f24202i = 1;

    /* renamed from: j */
    private static final byte f24203j = 31;

    /* renamed from: k */
    private static final byte f24204k = -32;

    /* renamed from: l */
    private static final int f24205l = 5;

    /* renamed from: a */
    byte[] f24206a;

    /* renamed from: b */
    byte[] f24207b;

    /* renamed from: c */
    byte[] f24208c;

    /* renamed from: m */
    private C6461at f24209m;

    /* renamed from: n */
    private short f24210n;

    /* renamed from: o */
    private C6496bp f24211o;

    /* renamed from: p */
    private Boolean f24212p;

    /* renamed from: q */
    private final long f24213q;

    /* renamed from: r */
    private byte[] f24214r;

    /* renamed from: com.umeng.analytics.pro.bo$a */
    /* loaded from: classes.dex */
    public static class C6494a implements AbstractC6503bw {

        /* renamed from: a */
        private final long f24215a;

        public C6494a() {
            this.f24215a = -1L;
        }

        public C6494a(int i) {
            this.f24215a = i;
        }

        @Override // com.umeng.analytics.pro.AbstractC6503bw
        /* renamed from: a */
        public AbstractC6501bu mo23723a(AbstractC6517ci abstractC6517ci) {
            return new C6493bo(abstractC6517ci, this.f24215a);
        }
    }

    /* renamed from: com.umeng.analytics.pro.bo$b */
    /* loaded from: classes.dex */
    private static class C6495b {

        /* renamed from: a */
        public static final byte f24216a = 1;

        /* renamed from: b */
        public static final byte f24217b = 2;

        /* renamed from: c */
        public static final byte f24218c = 3;

        /* renamed from: d */
        public static final byte f24219d = 4;

        /* renamed from: e */
        public static final byte f24220e = 5;

        /* renamed from: f */
        public static final byte f24221f = 6;

        /* renamed from: g */
        public static final byte f24222g = 7;

        /* renamed from: h */
        public static final byte f24223h = 8;

        /* renamed from: i */
        public static final byte f24224i = 9;

        /* renamed from: j */
        public static final byte f24225j = 10;

        /* renamed from: k */
        public static final byte f24226k = 11;

        /* renamed from: l */
        public static final byte f24227l = 12;

        private C6495b() {
        }
    }

    static {
        f24200f = r0;
        byte[] bArr = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};
    }

    public C6493bo(AbstractC6517ci abstractC6517ci) {
        this(abstractC6517ci, -1L);
    }

    public C6493bo(AbstractC6517ci abstractC6517ci, long j) {
        super(abstractC6517ci);
        this.f24209m = new C6461at(15);
        this.f24210n = (short) 0;
        this.f24211o = null;
        this.f24212p = null;
        this.f24206a = new byte[5];
        this.f24207b = new byte[10];
        this.f24214r = new byte[1];
        this.f24208c = new byte[1];
        this.f24213q = j;
    }

    /* renamed from: E */
    private int m28401E() {
        int i = 0;
        if (this.f24243g.mo23751h() >= 5) {
            byte[] mo23749f = this.f24243g.mo23749f();
            int mo23750g = this.f24243g.mo23750g();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                byte b = mo23749f[mo23750g + i];
                i2 |= (b & Byte.MAX_VALUE) << i3;
                if ((b & 128) != 128) {
                    this.f24243g.mo23745a(i + 1);
                    return i2;
                }
                i3 += 7;
                i++;
            }
        } else {
            int i4 = 0;
            while (true) {
                byte mo23717u = mo23717u();
                i |= (mo23717u & Byte.MAX_VALUE) << i4;
                if ((mo23717u & 128) != 128) {
                    return i;
                }
                i4 += 7;
            }
        }
    }

    /* renamed from: F */
    private long m28402F() {
        byte mo23717u;
        byte b;
        int i = 0;
        long j = 0;
        if (this.f24243g.mo23751h() >= 10) {
            byte[] mo23749f = this.f24243g.mo23749f();
            int mo23750g = this.f24243g.mo23750g();
            long j2 = 0;
            int i2 = 0;
            while (true) {
                j2 |= (b & Byte.MAX_VALUE) << i2;
                if ((mo23749f[mo23750g + i] & 128) != 128) {
                    this.f24243g.mo23745a(i + 1);
                    return j2;
                }
                i2 += 7;
                i++;
            }
        } else {
            while (true) {
                j |= (mo23717u & Byte.MAX_VALUE) << i;
                if ((mo23717u() & 128) != 128) {
                    return j;
                }
                i += 7;
            }
        }
    }

    /* renamed from: a */
    private long m28403a(byte[] bArr) {
        return ((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (255 & bArr[0]);
    }

    /* renamed from: a */
    private void m28404a(long j, byte[] bArr, int i) {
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
    private void m28405a(C6496bp c6496bp, byte b) {
        if (b == -1) {
            b = m28416e(c6496bp.f24229b);
        }
        short s = c6496bp.f24230c;
        short s2 = this.f24210n;
        if (s <= s2 || s - s2 > 15) {
            m28407b(b);
            mo23693a(c6496bp.f24230c);
        } else {
            m28415d(b | ((s - s2) << 4));
        }
        this.f24210n = c6496bp.f24230c;
    }

    /* renamed from: a */
    private void m28406a(byte[] bArr, int i, int i2) {
        mo23738b(i2);
        this.f24243g.mo23742b(bArr, i, i2);
    }

    /* renamed from: b */
    private void m28407b(byte b) {
        byte[] bArr = this.f24214r;
        bArr[0] = b;
        this.f24243g.mo23752b(bArr);
    }

    /* renamed from: b */
    private void mo23738b(int i) {
        int i2 = 0;
        while ((i & (-128)) != 0) {
            this.f24206a[i2] = (byte) ((i & 127) | 128);
            i >>>= 7;
            i2++;
        }
        byte[] bArr = this.f24206a;
        bArr[i2] = (byte) i;
        this.f24243g.mo23742b(bArr, 0, i2 + 1);
    }

    /* renamed from: b */
    private void m28409b(long j) {
        int i = 0;
        while (true) {
            int i2 = (((-128) & j) > 0L ? 1 : (((-128) & j) == 0L ? 0 : -1));
            byte[] bArr = this.f24207b;
            int i3 = i + 1;
            if (i2 == 0) {
                bArr[i] = (byte) j;
                this.f24243g.mo23742b(bArr, 0, i3);
                return;
            }
            bArr[i] = (byte) ((127 & j) | 128);
            j >>>= 7;
            i = i3;
        }
    }

    /* renamed from: c */
    private int m28410c(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: c */
    private long m28411c(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: c */
    private boolean m28412c(byte b) {
        int i = b & C6510cb.f24269m;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    private byte m28413d(byte b) {
        byte b2 = (byte) (b & C6510cb.f24269m);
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
                return C6510cb.f24269m;
            case 10:
                return C6510cb.f24268l;
            case 11:
                return C6510cb.f24267k;
            case 12:
                return (byte) 12;
            default:
                throw new C6502bv("don't know what type: " + ((int) b2));
        }
    }

    /* renamed from: d */
    private long m28414d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* renamed from: d */
    private void m28415d(int i) {
        m28407b((byte) i);
    }

    /* renamed from: e */
    private byte m28416e(byte b) {
        return f24200f[b];
    }

    /* renamed from: e */
    private byte[] m28417e(int i) {
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        this.f24243g.mo23753d(bArr, 0, i);
        return bArr;
    }

    /* renamed from: f */
    private void m28418f(int i) {
        if (i < 0) {
            throw new C6502bv("Negative length: " + i);
        }
        long j = this.f24213q;
        if (j == -1 || i <= j) {
            return;
        }
        throw new C6502bv("Length exceeded max allowed: " + i);
    }

    /* renamed from: g */
    private int m28419g(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: A */
    public ByteBuffer mo23679A() {
        int m28401E = m28401E();
        m28418f(m28401E);
        if (m28401E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[m28401E];
        this.f24243g.mo23753d(bArr, 0, m28401E);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: B */
    public void mo23724B() {
        this.f24209m.mo23619c();
        this.f24210n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23680a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23681a(byte b) {
        m28407b(b);
    }

    /* renamed from: a */
    protected void mo23725a(byte b, int i) {
        if (i <= 14) {
            m28415d(m28416e(b) | (i << 4));
            return;
        }
        m28415d(m28416e(b) | 240);
        mo23738b(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23682a(double d) {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        m28404a(Double.doubleToLongBits(d), bArr, 0);
        this.f24243g.mo23752b(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23683a(int i) {
        mo23738b(m28410c(i));
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23684a(long j) {
        m28409b(m28411c(j));
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23685a(C6496bp c6496bp) {
        if (c6496bp.f24229b == 2) {
            this.f24211o = c6496bp;
        } else {
            m28405a(c6496bp, (byte) -1);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23686a(C6497bq c6497bq) {
        mo23725a(c6497bq.f24231a, c6497bq.f24232b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23687a(C6498br c6498br) {
        int m28416e;
        int i = c6498br.f24235c;
        if (i == 0) {
            m28416e = 0;
        } else {
            mo23738b(i);
            m28416e = m28416e(c6498br.f24234b) | (m28416e(c6498br.f24233a) << 4);
        }
        m28415d(m28416e);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23688a(C6499bs c6499bs) {
        m28407b(f24201h);
        m28415d(((c6499bs.f24237b << 5) & (-32)) | 1);
        mo23738b(c6499bs.f24238c);
        mo23691a(c6499bs.f24236a);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23689a(C6505by c6505by) {
        mo23725a(c6505by.f24253a, c6505by.f24254b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23690a(C6506bz c6506bz) {
        this.f24209m.mo23617a(this.f24210n);
        this.f24210n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23691a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m28406a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C6474bb("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23692a(ByteBuffer byteBuffer) {
        m28406a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23693a(short s) {
        mo23738b(m28410c((int) s));
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23694a(boolean z) {
        C6496bp c6496bp = this.f24211o;
        byte b = 1;
        if (c6496bp == null) {
            if (!z) {
                b = 2;
            }
            m28407b(b);
            return;
        }
        if (!z) {
            b = 2;
        }
        m28405a(c6496bp, b);
        this.f24211o = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: b */
    public void mo23696b() {
        this.f24210n = this.f24209m.mo23616a();
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: c */
    public void mo23697c() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: d */
    public void mo23699d() {
        m28407b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: e */
    public void mo23701e() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: f */
    public void mo23702f() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: g */
    public void mo23703g() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: h */
    public C6499bs mo23704h() {
        byte mo23717u = mo23717u();
        if (mo23717u != -126) {
            throw new C6502bv("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(mo23717u));
        }
        byte mo23717u2 = mo23717u();
        byte b = (byte) (mo23717u2 & f24203j);
        if (b == 1) {
            int m28401E = m28401E();
            return new C6499bs(mo23722z(), (byte) ((mo23717u2 >> 5) & 3), m28401E);
        }
        throw new C6502bv("Expected version 1 but got " + ((int) b));
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: i */
    public void mo23705i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: j */
    public C6506bz mo23706j() {
        this.f24209m.mo23617a(this.f24210n);
        this.f24210n = (short) 0;
        return f24198d;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: k */
    public void mo23707k() {
        this.f24210n = this.f24209m.mo23616a();
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: l */
    public C6496bp mo23708l() {
        byte mo23717u = mo23717u();
        if (mo23717u == 0) {
            return f24199e;
        }
        short s = (short) ((mo23717u & 240) >> 4);
        short mo23718v = s == 0 ? mo23718v() : (short) (this.f24210n + s);
        byte b = (byte) (mo23717u & C6510cb.f24269m);
        C6496bp c6496bp = new C6496bp("", m28413d(b), mo23718v);
        if (m28412c(mo23717u)) {
            this.f24212p = b == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f24210n = c6496bp.f24230c;
        return c6496bp;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: m */
    public void mo23709m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: n */
    public C6498br mo23710n() {
        int m28401E = m28401E();
        byte mo23717u = m28401E == 0 ? (byte) 0 : mo23717u();
        return new C6498br(m28413d((byte) (mo23717u >> 4)), m28413d((byte) (mo23717u & C6510cb.f24269m)), m28401E);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: o */
    public void mo23711o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: p */
    public C6497bq mo23712p() {
        byte mo23717u = mo23717u();
        int i = (mo23717u >> 4) & 15;
        if (i == 15) {
            i = m28401E();
        }
        return new C6497bq(m28413d(mo23717u), i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: q */
    public void mo23713q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: r */
    public C6505by mo23714r() {
        return new C6505by(mo23712p());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: s */
    public void mo23715s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: t */
    public boolean mo23716t() {
        Boolean bool = this.f24212p;
        if (bool == null) {
            return mo23717u() == 1;
        }
        boolean booleanValue = bool.booleanValue();
        this.f24212p = null;
        return booleanValue;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: u */
    public byte mo23717u() {
        if (this.f24243g.mo23751h() <= 0) {
            this.f24243g.mo23753d(this.f24208c, 0, 1);
            return this.f24208c[0];
        }
        byte b = this.f24243g.mo23749f()[this.f24243g.mo23750g()];
        this.f24243g.mo23745a(1);
        return b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: v */
    public short mo23718v() {
        return (short) m28419g(m28401E());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: w */
    public int mo23719w() {
        return m28419g(m28401E());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: x */
    public long mo23720x() {
        return m28414d(m28402F());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: y */
    public double mo23721y() {
        byte[] bArr = new byte[8];
        this.f24243g.mo23753d(bArr, 0, 8);
        return Double.longBitsToDouble(m28403a(bArr));
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: z */
    public String mo23722z() {
        int m28401E = m28401E();
        m28418f(m28401E);
        if (m28401E == 0) {
            return "";
        }
        try {
            if (this.f24243g.mo23751h() < m28401E) {
                return new String(m28417e(m28401E), "UTF-8");
            }
            String str = new String(this.f24243g.mo23749f(), this.f24243g.mo23750g(), m28401E, "UTF-8");
            this.f24243g.mo23745a(m28401E);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C6474bb("UTF-8 not supported!");
        }
    }
}
