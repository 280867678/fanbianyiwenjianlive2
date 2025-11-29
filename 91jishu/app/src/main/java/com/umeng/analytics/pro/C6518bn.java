package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.bn */
/* loaded from: classes.dex */
public class C6518bn extends AbstractC6528bu {

    /* renamed from: a */
    protected static final int f26341a = -65536;

    /* renamed from: b */
    protected static final int f26342b = -2147418112;

    /* renamed from: h */
    private static final C6533bz f26343h = new C6533bz();

    /* renamed from: c */
    protected boolean f26344c;

    /* renamed from: d */
    protected boolean f26345d;

    /* renamed from: e */
    protected int f26346e;

    /* renamed from: f */
    protected boolean f26347f;

    /* renamed from: i */
    private byte[] f26348i;

    /* renamed from: j */
    private byte[] f26349j;

    /* renamed from: k */
    private byte[] f26350k;

    /* renamed from: l */
    private byte[] f26351l;

    /* renamed from: m */
    private byte[] f26352m;

    /* renamed from: n */
    private byte[] f26353n;

    /* renamed from: o */
    private byte[] f26354o;

    /* renamed from: p */
    private byte[] f26355p;

    /* renamed from: com.umeng.analytics.pro.bn$a */
    /* loaded from: classes.dex */
    public static class C6519a implements AbstractC6530bw {

        /* renamed from: a */
        protected boolean f26356a;

        /* renamed from: b */
        protected boolean f26357b;

        /* renamed from: c */
        protected int f26358c;

        public C6519a() {
            this(false, true);
        }

        public C6519a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public C6519a(boolean z, boolean z2, int i) {
            this.f26356a = false;
            this.f26357b = true;
            this.f26356a = z;
            this.f26357b = z2;
            this.f26358c = i;
        }

        @Override // com.umeng.analytics.pro.AbstractC6530bw
        /* renamed from: a */
        public AbstractC6528bu mo3717a(AbstractC6544ci abstractC6544ci) {
            C6518bn c6518bn = new C6518bn(abstractC6544ci, this.f26356a, this.f26357b);
            int i = this.f26358c;
            if (i != 0) {
                c6518bn.m3794c(i);
            }
            return c6518bn;
        }
    }

    public C6518bn(AbstractC6544ci abstractC6544ci) {
        this(abstractC6544ci, false, true);
    }

    public C6518bn(AbstractC6544ci abstractC6544ci, boolean z, boolean z2) {
        super(abstractC6544ci);
        this.f26344c = false;
        this.f26345d = true;
        this.f26347f = false;
        this.f26348i = new byte[1];
        this.f26349j = new byte[2];
        this.f26350k = new byte[4];
        this.f26351l = new byte[8];
        this.f26352m = new byte[1];
        this.f26353n = new byte[2];
        this.f26354o = new byte[4];
        this.f26355p = new byte[8];
        this.f26344c = z;
        this.f26345d = z2;
    }

    /* renamed from: a */
    private int m3796a(byte[] bArr, int i, int i2) {
        m3793d(i2);
        return this.f26404g.m3705d(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: A */
    public ByteBuffer mo3770A() {
        int mo3731w = mo3731w();
        m3793d(mo3731w);
        if (this.f26404g.mo3702h() >= mo3731w) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f26404g.mo3704f(), this.f26404g.mo3703g(), mo3731w);
            this.f26404g.mo3712a(mo3731w);
            return wrap;
        }
        byte[] bArr = new byte[mo3731w];
        this.f26404g.m3705d(bArr, 0, mo3731w);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3767a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3766a(byte b) {
        byte[] bArr = this.f26348i;
        bArr[0] = b;
        this.f26404g.mo3708b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3765a(double d) {
        mo3763a(Double.doubleToLongBits(d));
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3764a(int i) {
        byte[] bArr = this.f26350k;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.f26404g.mo3708b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3763a(long j) {
        byte[] bArr = this.f26351l;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f26404g.mo3708b(bArr, 0, 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3762a(C6523bp c6523bp) {
        mo3766a(c6523bp.f26390b);
        mo3754a(c6523bp.f26391c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3761a(C6524bq c6524bq) {
        mo3766a(c6524bq.f26392a);
        mo3764a(c6524bq.f26393b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3760a(C6525br c6525br) {
        mo3766a(c6525br.f26394a);
        mo3766a(c6525br.f26395b);
        mo3764a(c6525br.f26396c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3759a(C6526bs c6526bs) {
        if (this.f26345d) {
            mo3764a(f26342b | c6526bs.f26398b);
            mo3756a(c6526bs.f26397a);
        } else {
            mo3756a(c6526bs.f26397a);
            mo3766a(c6526bs.f26398b);
        }
        mo3764a(c6526bs.f26399c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3758a(C6532by c6532by) {
        mo3766a(c6532by.f26414a);
        mo3764a(c6532by.f26415b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3757a(C6533bz c6533bz) {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3756a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo3764a(bytes.length);
            this.f26404g.mo3708b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C6501bb("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3755a(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit() - byteBuffer.position();
        mo3764a(limit);
        this.f26404g.mo3708b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3754a(short s) {
        byte[] bArr = this.f26349j;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.f26404g.mo3708b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: a */
    public void mo3753a(boolean z) {
        mo3766a(z ? (byte) 1 : (byte) 0);
    }

    /* renamed from: b */
    public String m3795b(int i) {
        try {
            m3793d(i);
            byte[] bArr = new byte[i];
            this.f26404g.m3705d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C6501bb("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: b */
    public void mo3752b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: c */
    public void mo3751c() {
    }

    /* renamed from: c */
    public void m3794c(int i) {
        this.f26346e = i;
        this.f26347f = true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: d */
    public void mo3750d() {
        mo3766a((byte) 0);
    }

    /* renamed from: d */
    protected void m3793d(int i) {
        if (i < 0) {
            throw new C6529bv("Negative length: " + i);
        } else if (!this.f26347f) {
        } else {
            int i2 = this.f26346e - i;
            this.f26346e = i2;
            if (i2 >= 0) {
                return;
            }
            throw new C6529bv("Message length exceeded: " + i);
        }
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
        int mo3731w = mo3731w();
        if (mo3731w < 0) {
            if ((f26341a & mo3731w) != f26342b) {
                throw new C6529bv(4, "Bad version in readMessageBegin");
            }
            return new C6526bs(mo3728z(), (byte) (mo3731w & 255), mo3731w());
        } else if (this.f26344c) {
            throw new C6529bv(4, "Missing version in readMessageBegin, old client?");
        } else {
            return new C6526bs(m3795b(mo3731w), mo3733u(), mo3731w());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: i */
    public void mo3745i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: j */
    public C6533bz mo3744j() {
        return f26343h;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: k */
    public void mo3743k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: l */
    public C6523bp mo3742l() {
        byte mo3733u = mo3733u();
        return new C6523bp("", mo3733u, mo3733u == 0 ? (short) 0 : mo3732v());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: m */
    public void mo3741m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: n */
    public C6525br mo3740n() {
        return new C6525br(mo3733u(), mo3733u(), mo3731w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: o */
    public void mo3739o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: p */
    public C6524bq mo3738p() {
        return new C6524bq(mo3733u(), mo3731w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: q */
    public void mo3737q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: r */
    public C6532by mo3736r() {
        return new C6532by(mo3733u(), mo3731w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: s */
    public void mo3735s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: t */
    public boolean mo3734t() {
        return mo3733u() == 1;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: u */
    public byte mo3733u() {
        if (this.f26404g.mo3702h() < 1) {
            m3796a(this.f26352m, 0, 1);
            return this.f26352m[0];
        }
        byte b = this.f26404g.mo3704f()[this.f26404g.mo3703g()];
        this.f26404g.mo3712a(1);
        return b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: v */
    public short mo3732v() {
        byte[] bArr = this.f26353n;
        int i = 0;
        if (this.f26404g.mo3702h() >= 2) {
            bArr = this.f26404g.mo3704f();
            i = this.f26404g.mo3703g();
            this.f26404g.mo3712a(2);
        } else {
            m3796a(this.f26353n, 0, 2);
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: w */
    public int mo3731w() {
        byte[] bArr = this.f26354o;
        int i = 0;
        if (this.f26404g.mo3702h() >= 4) {
            bArr = this.f26404g.mo3704f();
            i = this.f26404g.mo3703g();
            this.f26404g.mo3712a(4);
        } else {
            m3796a(this.f26354o, 0, 4);
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: x */
    public long mo3730x() {
        byte[] bArr = this.f26355p;
        int i = 0;
        if (this.f26404g.mo3702h() >= 8) {
            bArr = this.f26404g.mo3704f();
            i = this.f26404g.mo3703g();
            this.f26404g.mo3712a(8);
        } else {
            m3796a(this.f26355p, 0, 8);
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: y */
    public double mo3729y() {
        return Double.longBitsToDouble(mo3730x());
    }

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: z */
    public String mo3728z() {
        int mo3731w = mo3731w();
        if (this.f26404g.mo3702h() >= mo3731w) {
            try {
                String str = new String(this.f26404g.mo3704f(), this.f26404g.mo3703g(), mo3731w, "UTF-8");
                this.f26404g.mo3712a(mo3731w);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new C6501bb("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return m3795b(mo3731w);
    }
}
