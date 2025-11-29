package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.bn */
/* loaded from: classes.dex */
public class C6491bn extends AbstractC6501bu {

    /* renamed from: a */
    protected static final int f24180a = -65536;

    /* renamed from: b */
    protected static final int f24181b = -2147418112;

    /* renamed from: h */
    private static final C6506bz f24182h = new C6506bz();

    /* renamed from: c */
    protected boolean f24183c;

    /* renamed from: d */
    protected boolean f24184d;

    /* renamed from: e */
    protected int f24185e;

    /* renamed from: f */
    protected boolean f24186f;

    /* renamed from: i */
    private byte[] f24187i;

    /* renamed from: j */
    private byte[] f24188j;

    /* renamed from: k */
    private byte[] f24189k;

    /* renamed from: l */
    private byte[] f24190l;

    /* renamed from: m */
    private byte[] f24191m;

    /* renamed from: n */
    private byte[] f24192n;

    /* renamed from: o */
    private byte[] f24193o;

    /* renamed from: p */
    private byte[] f24194p;

    /* renamed from: com.umeng.analytics.pro.bn$a */
    /* loaded from: classes.dex */
    public static class C6492a implements AbstractC6503bw {

        /* renamed from: a */
        protected boolean f24195a;

        /* renamed from: b */
        protected boolean f24196b;

        /* renamed from: c */
        protected int f24197c;

        public C6492a() {
            this(false, true);
        }

        public C6492a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public C6492a(boolean z, boolean z2, int i) {
            this.f24195a = false;
            this.f24196b = true;
            this.f24195a = z;
            this.f24196b = z2;
            this.f24197c = i;
        }

        @Override // com.umeng.analytics.pro.AbstractC6503bw
        /* renamed from: a */
        public AbstractC6501bu mo23723a(AbstractC6517ci abstractC6517ci) {
            C6491bn c6491bn = new C6491bn(abstractC6517ci, this.f24195a, this.f24196b);
            int i = this.f24197c;
            if (i != 0) {
                c6491bn.mo23698c(i);
            }
            return c6491bn;
        }
    }

    public C6491bn(AbstractC6517ci abstractC6517ci) {
        this(abstractC6517ci, false, true);
    }

    public C6491bn(AbstractC6517ci abstractC6517ci, boolean z, boolean z2) {
        super(abstractC6517ci);
        this.f24183c = false;
        this.f24184d = true;
        this.f24186f = false;
        this.f24187i = new byte[1];
        this.f24188j = new byte[2];
        this.f24189k = new byte[4];
        this.f24190l = new byte[8];
        this.f24191m = new byte[1];
        this.f24192n = new byte[2];
        this.f24193o = new byte[4];
        this.f24194p = new byte[8];
        this.f24183c = z;
        this.f24184d = z2;
    }

    /* renamed from: a */
    private int m28355a(byte[] bArr, int i, int i2) {
        mo23700d(i2);
        return this.f24243g.mo23753d(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: A */
    public ByteBuffer mo23679A() {
        int mo23719w = mo23719w();
        mo23700d(mo23719w);
        if (this.f24243g.mo23751h() >= mo23719w) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f24243g.mo23749f(), this.f24243g.mo23750g(), mo23719w);
            this.f24243g.mo23745a(mo23719w);
            return wrap;
        }
        byte[] bArr = new byte[mo23719w];
        this.f24243g.mo23753d(bArr, 0, mo23719w);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23680a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23681a(byte b) {
        byte[] bArr = this.f24187i;
        bArr[0] = b;
        this.f24243g.mo23742b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23682a(double d) {
        mo23684a(Double.doubleToLongBits(d));
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23683a(int i) {
        byte[] bArr = this.f24189k;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.f24243g.mo23742b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23684a(long j) {
        byte[] bArr = this.f24190l;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f24243g.mo23742b(bArr, 0, 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23685a(C6496bp c6496bp) {
        mo23681a(c6496bp.f24229b);
        mo23693a(c6496bp.f24230c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23686a(C6497bq c6497bq) {
        mo23681a(c6497bq.f24231a);
        mo23683a(c6497bq.f24232b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23687a(C6498br c6498br) {
        mo23681a(c6498br.f24233a);
        mo23681a(c6498br.f24234b);
        mo23683a(c6498br.f24235c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23688a(C6499bs c6499bs) {
        if (this.f24184d) {
            mo23683a(f24181b | c6499bs.f24237b);
            mo23691a(c6499bs.f24236a);
        } else {
            mo23691a(c6499bs.f24236a);
            mo23681a(c6499bs.f24237b);
        }
        mo23683a(c6499bs.f24238c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23689a(C6505by c6505by) {
        mo23681a(c6505by.f24253a);
        mo23683a(c6505by.f24254b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23690a(C6506bz c6506bz) {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23691a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo23683a(bytes.length);
            this.f24243g.mo23742b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C6474bb("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23692a(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit() - byteBuffer.position();
        mo23683a(limit);
        this.f24243g.mo23742b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23693a(short s) {
        byte[] bArr = this.f24188j;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.f24243g.mo23742b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: a */
    public void mo23694a(boolean z) {
        mo23681a(z ? (byte) 1 : (byte) 0);
    }

    /* renamed from: b */
    public String mo23695b(int i) {
        try {
            mo23700d(i);
            byte[] bArr = new byte[i];
            this.f24243g.mo23753d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C6474bb("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: b */
    public void mo23696b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: c */
    public void mo23697c() {
    }

    /* renamed from: c */
    public void mo23698c(int i) {
        this.f24185e = i;
        this.f24186f = true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: d */
    public void mo23699d() {
        mo23681a((byte) 0);
    }

    /* renamed from: d */
    protected void mo23700d(int i) {
        if (i < 0) {
            throw new C6502bv("Negative length: " + i);
        } else if (!this.f24186f) {
        } else {
            int i2 = this.f24185e - i;
            this.f24185e = i2;
            if (i2 >= 0) {
                return;
            }
            throw new C6502bv("Message length exceeded: " + i);
        }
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
        int mo23719w = mo23719w();
        if (mo23719w < 0) {
            if ((f24180a & mo23719w) != f24181b) {
                throw new C6502bv(4, "Bad version in readMessageBegin");
            }
            return new C6499bs(mo23722z(), (byte) (mo23719w & 255), mo23719w());
        } else if (this.f24183c) {
            throw new C6502bv(4, "Missing version in readMessageBegin, old client?");
        } else {
            return new C6499bs(mo23695b(mo23719w), mo23717u(), mo23719w());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: i */
    public void mo23705i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: j */
    public C6506bz mo23706j() {
        return f24182h;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: k */
    public void mo23707k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: l */
    public C6496bp mo23708l() {
        byte mo23717u = mo23717u();
        return new C6496bp("", mo23717u, mo23717u == 0 ? (short) 0 : mo23718v());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: m */
    public void mo23709m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: n */
    public C6498br mo23710n() {
        return new C6498br(mo23717u(), mo23717u(), mo23719w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: o */
    public void mo23711o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: p */
    public C6497bq mo23712p() {
        return new C6497bq(mo23717u(), mo23719w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: q */
    public void mo23713q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: r */
    public C6505by mo23714r() {
        return new C6505by(mo23717u(), mo23719w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: s */
    public void mo23715s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: t */
    public boolean mo23716t() {
        return mo23717u() == 1;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: u */
    public byte mo23717u() {
        if (this.f24243g.mo23751h() < 1) {
            m28355a(this.f24191m, 0, 1);
            return this.f24191m[0];
        }
        byte b = this.f24243g.mo23749f()[this.f24243g.mo23750g()];
        this.f24243g.mo23745a(1);
        return b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: v */
    public short mo23718v() {
        byte[] bArr = this.f24192n;
        int i = 0;
        if (this.f24243g.mo23751h() >= 2) {
            bArr = this.f24243g.mo23749f();
            i = this.f24243g.mo23750g();
            this.f24243g.mo23745a(2);
        } else {
            m28355a(this.f24192n, 0, 2);
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: w */
    public int mo23719w() {
        byte[] bArr = this.f24193o;
        int i = 0;
        if (this.f24243g.mo23751h() >= 4) {
            bArr = this.f24243g.mo23749f();
            i = this.f24243g.mo23750g();
            this.f24243g.mo23745a(4);
        } else {
            m28355a(this.f24193o, 0, 4);
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: x */
    public long mo23720x() {
        byte[] bArr = this.f24194p;
        int i = 0;
        if (this.f24243g.mo23751h() >= 8) {
            bArr = this.f24243g.mo23749f();
            i = this.f24243g.mo23750g();
            this.f24243g.mo23745a(8);
        } else {
            m28355a(this.f24194p, 0, 8);
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: y */
    public double mo23721y() {
        return Double.longBitsToDouble(mo23720x());
    }

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: z */
    public String mo23722z() {
        int mo23719w = mo23719w();
        if (this.f24243g.mo23751h() >= mo23719w) {
            try {
                String str = new String(this.f24243g.mo23749f(), this.f24243g.mo23750g(), mo23719w, "UTF-8");
                this.f24243g.mo23745a(mo23719w);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new C6474bb("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return mo23695b(mo23719w);
    }
}
