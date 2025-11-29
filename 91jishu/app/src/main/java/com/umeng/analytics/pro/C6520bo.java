package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.bo */
/* loaded from: classes.dex */
public class C6520bo extends AbstractC6528bu {

    /* renamed from: d */
    private static final C6533bz f26359d = new C6533bz("");

    /* renamed from: e */
    private static final C6523bp f26360e = new C6523bp("", (byte) 0, 0);

    /* renamed from: f */
    private static final byte[] f26361f;

    /* renamed from: h */
    private static final byte f26362h = -126;

    /* renamed from: i */
    private static final byte f26363i = 1;

    /* renamed from: j */
    private static final byte f26364j = 31;

    /* renamed from: k */
    private static final byte f26365k = -32;

    /* renamed from: l */
    private static final int f26366l = 5;

    /* renamed from: a */
    byte[] f26367a;

    /* renamed from: b */
    byte[] f26368b;

    /* renamed from: c */
    byte[] f26369c;

    /* renamed from: m */
    private C6488at f26370m;

    /* renamed from: n */
    private short f26371n;

    /* renamed from: o */
    private C6523bp f26372o;

    /* renamed from: p */
    private Boolean f26373p;

    /* renamed from: q */
    private final long f26374q;

    /* renamed from: r */
    private byte[] f26375r;

    /* renamed from: com.umeng.analytics.pro.bo$a */
    /* loaded from: classes.dex */
    public static class C6521a implements AbstractC6530bw {

        /* renamed from: a */
        private final long f26376a;

        public C6521a() {
            this.f26376a = -1L;
        }

        public C6521a(int i) {
            this.f26376a = i;
        }

        @Override // com.umeng.analytics.pro.AbstractC6530bw
        /* renamed from: a */
        public AbstractC6528bu mo3717a(AbstractC6544ci abstractC6544ci) {
            return new C6520bo(abstractC6544ci, this.f26376a);
        }
    }

    /* renamed from: com.umeng.analytics.pro.bo$b */
    /* loaded from: classes.dex */
    private static class C6522b {

        /* renamed from: a */
        public static final byte f26377a = 1;

        /* renamed from: b */
        public static final byte f26378b = 2;

        /* renamed from: c */
        public static final byte f26379c = 3;

        /* renamed from: d */
        public static final byte f26380d = 4;

        /* renamed from: e */
        public static final byte f26381e = 5;

        /* renamed from: f */
        public static final byte f26382f = 6;

        /* renamed from: g */
        public static final byte f26383g = 7;

        /* renamed from: h */
        public static final byte f26384h = 8;

        /* renamed from: i */
        public static final byte f26385i = 9;

        /* renamed from: j */
        public static final byte f26386j = 10;

        /* renamed from: k */
        public static final byte f26387k = 11;

        /* renamed from: l */
        public static final byte f26388l = 12;

        private C6522b() {
        }
    }

    static {
        f26361f = r0;
        byte[] bArr = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};
    }

    public C6520bo(AbstractC6544ci abstractC6544ci) {
        this(abstractC6544ci, -1L);
    }

    public C6520bo(AbstractC6544ci abstractC6544ci, long j) {
        super(abstractC6544ci);
        this.f26370m = new C6488at(15);
        this.f26371n = (short) 0;
        this.f26372o = null;
        this.f26373p = null;
        this.f26367a = new byte[5];
        this.f26368b = new byte[10];
        this.f26375r = new byte[1];
        this.f26369c = new byte[1];
        this.f26374q = j;
    }

    /* renamed from: E */
    private int m3792E() {
        int i = 0;
        if (this.f26404g.mo3702h() >= 5) {
            byte[] mo3704f = this.f26404g.mo3704f();
            int mo3703g = this.f26404g.mo3703g();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                byte b = mo3704f[mo3703g + i];
                i2 |= (b & Byte.MAX_VALUE) << i3;
                if ((b & 128) != 128) {
                    this.f26404g.mo3712a(i + 1);
                    return i2;
                }
                i3 += 7;
                i++;
            }
        } else {
            int i4 = 0;
            while (true) {
                byte mo3733u = mo3733u();
                i |= (mo3733u & Byte.MAX_VALUE) << i4;
                if ((mo3733u & 128) != 128) {
                    return i;
                }
                i4 += 7;
            }
        }
    }

    /* renamed from: F */
    private long m3791F() {
        byte mo3733u;
        byte b;
        int i = 0;
        long j = 0;
        if (this.f26404g.mo3702h() >= 10) {
            byte[] mo3704f = this.f26404g.mo3704f();
            int mo3703g = this.f26404g.mo3703g();
            long j2 = 0;
            int i2 = 0;
            while (true) {
                j2 |= (b & Byte.MAX_VALUE) << i2;
                if ((mo3704f[mo3703g + i] & 128) != 128) {
                    this.f26404g.mo3712a(i + 1);
                    return j2;
                }
                i2 += 7;
                i++;
            }
        } else {
            while (true) {
                j |= (mo3733u & Byte.MAX_VALUE) << i;
                if ((mo3733u() & 128) != 128) {
                    return j;
                }
                i += 7;
            }
        }
    }

    /* renamed from: a */
    private long m3787a(byte[] bArr) {
        return ((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (255 & bArr[0]);
    }

    /* renamed from: a */
    private void m3789a(long j, byte[] bArr, int i) {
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
    private void m3788a(C6523bp c6523bp, byte b) {
        if (b == -1) {
            b = m3776e(c6523bp.f26390b);
        }
        short s = c6523bp.f26391c;
        short s2 = this.f26371n;
        if (s <= s2 || s - s2 > 15) {
            m3785b(b);
            mo3754a(c6523bp.f26391c);
        } else {
            m3778d(b | ((s - s2) << 4));
        }
        this.f26371n = c6523bp.f26391c;
    }

    /* renamed from: a */
    private void m3786a(byte[] bArr, int i, int i2) {
        m3784b(i2);
        this.f26404g.mo3708b(bArr, i, i2);
    }

    /* renamed from: b */
    private void m3785b(byte b) {
        byte[] bArr = this.f26375r;
        bArr[0] = b;
        this.f26404g.m3709b(bArr);
    }

    /* renamed from: b */
    private void m3784b(int i) {
        int i2 = 0;
        while ((i & (-128)) != 0) {
            this.f26367a[i2] = (byte) ((i & 127) | 128);
            i >>>= 7;
            i2++;
        }
        byte[] bArr = this.f26367a;
        bArr[i2] = (byte) i;
        this.f26404g.mo3708b(bArr, 0, i2 + 1);
    }

    /* renamed from: b */
    private void m3783b(long j) {
        int i = 0;
        while (true) {
            int i2 = (((-128) & j) > 0L ? 1 : (((-128) & j) == 0L ? 0 : -1));
            byte[] bArr = this.f26368b;
            int i3 = i + 1;
            if (i2 == 0) {
                bArr[i] = (byte) j;
                this.f26404g.mo3708b(bArr, 0, i3);
                return;
            }
            bArr[i] = (byte) ((127 & j) | 128);
            j >>>= 7;
            i = i3;
        }
    }

    /* renamed from: c */
    private int m3781c(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: c */
    private long m3780c(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: c */
    private boolean m3782c(byte b) {
        int i = b & C6537cb.f26430m;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    private byte m3779d(byte b) {
        byte b2 = (byte) (b & C6537cb.f26430m);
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
                return C6537cb.f26430m;
            case 10:
                return C6537cb.f26429l;
            case 11:
                return C6537cb.f26428k;
            case 12:
                return (byte) 12;
            default:
                throw new C6529bv("don't know what type: " + ((int) b2));
        }
    }

    /* renamed from: d */
    private long m3777d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* renamed from: d */
    private void m3778d(int i) {
        m3785b((byte) i);
    }

    /* renamed from: e */
    private byte m3776e(byte b) {
        return f26361f[b];
    }

    /* renamed from: e */
    private byte[] m3775e(int i) {
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        this.f26404g.m3705d(bArr, 0, i);
        return bArr;
    }

    /* renamed from: f */
    private void m3774f(int i) {
        if (i < 0) {
            throw new C6529bv("Negative length: " + i);
        }
        long j = this.f26374q;
        if (j == -1 || i <= j) {
            return;
        }
        throw new C6529bv("Length exceeded max allowed: " + i);
    }

    /* renamed from: g */
    private int m3773g(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: A */
    public ByteBuffer mo3770A() {
        int m3792E = m3792E();
        m3774f(m3792E);
        if (m3792E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[m3792E];
        this.f26404g.m3705d(bArr, 0, m3792E);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: B */
    public void mo3769B() {
        this.f26370m.m3882c();
        this.f26371n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3767a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3766a(byte b) {
        m3785b(b);
    }

    /* renamed from: a */
    protected void m3790a(byte b, int i) {
        if (i <= 14) {
            m3778d(m3776e(b) | (i << 4));
            return;
        }
        m3778d(m3776e(b) | 240);
        m3784b(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3765a(double d) {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        m3789a(Double.doubleToLongBits(d), bArr, 0);
        this.f26404g.m3709b(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3764a(int i) {
        m3784b(m3781c(i));
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3763a(long j) {
        m3783b(m3780c(j));
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3762a(C6523bp c6523bp) {
        if (c6523bp.f26390b == 2) {
            this.f26372o = c6523bp;
        } else {
            m3788a(c6523bp, (byte) -1);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3761a(C6524bq c6524bq) {
        m3790a(c6524bq.f26392a, c6524bq.f26393b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3760a(C6525br c6525br) {
        int m3776e;
        int i = c6525br.f26396c;
        if (i == 0) {
            m3776e = 0;
        } else {
            m3784b(i);
            m3776e = m3776e(c6525br.f26395b) | (m3776e(c6525br.f26394a) << 4);
        }
        m3778d(m3776e);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3759a(C6526bs c6526bs) {
        m3785b(f26362h);
        m3778d(((c6526bs.f26398b << 5) & (-32)) | 1);
        m3784b(c6526bs.f26399c);
        mo3756a(c6526bs.f26397a);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3758a(C6532by c6532by) {
        m3790a(c6532by.f26414a, c6532by.f26415b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3757a(C6533bz c6533bz) {
        this.f26370m.m3884a(this.f26371n);
        this.f26371n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3756a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m3786a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C6501bb("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3755a(ByteBuffer byteBuffer) {
        m3786a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3754a(short s) {
        m3784b(m3781c((int) s));
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3753a(boolean z) {
        C6523bp c6523bp = this.f26372o;
        byte b = 1;
        if (c6523bp == null) {
            if (!z) {
                b = 2;
            }
            m3785b(b);
            return;
        }
        if (!z) {
            b = 2;
        }
        m3788a(c6523bp, b);
        this.f26372o = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: b */
    public void mo3752b() {
        this.f26371n = this.f26370m.m3885a();
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: c */
    public void mo3751c() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: d */
    public void mo3750d() {
        m3785b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: e */
    public void mo3749e() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: f */
    public void mo3748f() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: g */
    public void mo3747g() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: h */
    public C6526bs mo3746h() {
        byte mo3733u = mo3733u();
        if (mo3733u != -126) {
            throw new C6529bv("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(mo3733u));
        }
        byte mo3733u2 = mo3733u();
        byte b = (byte) (mo3733u2 & f26364j);
        if (b == 1) {
            int m3792E = m3792E();
            return new C6526bs(mo3728z(), (byte) ((mo3733u2 >> 5) & 3), m3792E);
        }
        throw new C6529bv("Expected version 1 but got " + ((int) b));
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: i */
    public void mo3745i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: j */
    public C6533bz mo3744j() {
        this.f26370m.m3884a(this.f26371n);
        this.f26371n = (short) 0;
        return f26359d;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: k */
    public void mo3743k() {
        this.f26371n = this.f26370m.m3885a();
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: l */
    public C6523bp mo3742l() {
        byte mo3733u = mo3733u();
        if (mo3733u == 0) {
            return f26360e;
        }
        short s = (short) ((mo3733u & 240) >> 4);
        short mo3732v = s == 0 ? mo3732v() : (short) (this.f26371n + s);
        byte b = (byte) (mo3733u & C6537cb.f26430m);
        C6523bp c6523bp = new C6523bp("", m3779d(b), mo3732v);
        if (m3782c(mo3733u)) {
            this.f26373p = b == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f26371n = c6523bp.f26391c;
        return c6523bp;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: m */
    public void mo3741m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: n */
    public C6525br mo3740n() {
        int m3792E = m3792E();
        byte mo3733u = m3792E == 0 ? (byte) 0 : mo3733u();
        return new C6525br(m3779d((byte) (mo3733u >> 4)), m3779d((byte) (mo3733u & C6537cb.f26430m)), m3792E);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: o */
    public void mo3739o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: p */
    public C6524bq mo3738p() {
        byte mo3733u = mo3733u();
        int i = (mo3733u >> 4) & 15;
        if (i == 15) {
            i = m3792E();
        }
        return new C6524bq(m3779d(mo3733u), i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: q */
    public void mo3737q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: r */
    public C6532by mo3736r() {
        return new C6532by(mo3738p());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: s */
    public void mo3735s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: t */
    public boolean mo3734t() {
        Boolean bool = this.f26373p;
        if (bool == null) {
            return mo3733u() == 1;
        }
        boolean booleanValue = bool.booleanValue();
        this.f26373p = null;
        return booleanValue;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: u */
    public byte mo3733u() {
        if (this.f26404g.mo3702h() <= 0) {
            this.f26404g.m3705d(this.f26369c, 0, 1);
            return this.f26369c[0];
        }
        byte b = this.f26404g.mo3704f()[this.f26404g.mo3703g()];
        this.f26404g.mo3712a(1);
        return b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: v */
    public short mo3732v() {
        return (short) m3773g(m3792E());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: w */
    public int mo3731w() {
        return m3773g(m3792E());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: x */
    public long mo3730x() {
        return m3777d(m3791F());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: y */
    public double mo3729y() {
        byte[] bArr = new byte[8];
        this.f26404g.m3705d(bArr, 0, 8);
        return Double.longBitsToDouble(m3787a(bArr));
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: z */
    public String mo3728z() {
        int m3792E = m3792E();
        m3774f(m3792E);
        if (m3792E == 0) {
            return "";
        }
        try {
            if (this.f26404g.mo3702h() < m3792E) {
                return new String(m3775e(m3792E), "UTF-8");
            }
            String str = new String(this.f26404g.mo3704f(), this.f26404g.mo3703g(), m3792E, "UTF-8");
            this.f26404g.mo3712a(m3792E);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C6501bb("UTF-8 not supported!");
        }
    }
}
