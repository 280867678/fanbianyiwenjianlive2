package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.analytics.pro.bn */
/* loaded from: classes2.dex */
public class C6860bn extends AbstractC6870bu {

    /* renamed from: a */
    protected static final int f27099a = -65536;

    /* renamed from: b */
    protected static final int f27100b = -2147418112;

    /* renamed from: h */
    private static final C6875bz f27101h = new C6875bz();

    /* renamed from: c */
    protected boolean f27102c;

    /* renamed from: d */
    protected boolean f27103d;

    /* renamed from: e */
    protected int f27104e;

    /* renamed from: f */
    protected boolean f27105f;

    /* renamed from: i */
    private byte[] f27106i;

    /* renamed from: j */
    private byte[] f27107j;

    /* renamed from: k */
    private byte[] f27108k;

    /* renamed from: l */
    private byte[] f27109l;

    /* renamed from: m */
    private byte[] f27110m;

    /* renamed from: n */
    private byte[] f27111n;

    /* renamed from: o */
    private byte[] f27112o;

    /* renamed from: p */
    private byte[] f27113p;

    /* renamed from: com.umeng.analytics.pro.bn$a */
    /* loaded from: classes2.dex */
    public static class C6861a implements AbstractC6872bw {

        /* renamed from: a */
        protected boolean f27114a;

        /* renamed from: b */
        protected boolean f27115b;

        /* renamed from: c */
        protected int f27116c;

        public C6861a() {
            this(false, true);
        }

        public C6861a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public C6861a(boolean z, boolean z2, int i) {
            this.f27114a = false;
            this.f27115b = true;
            this.f27114a = z;
            this.f27115b = z2;
            this.f27116c = i;
        }

        @Override // com.umeng.analytics.pro.AbstractC6872bw
        /* renamed from: a */
        public AbstractC6870bu mo3846a(AbstractC6886ci abstractC6886ci) {
            C6860bn c6860bn = new C6860bn(abstractC6886ci, this.f27114a, this.f27115b);
            int i = this.f27116c;
            if (i != 0) {
                c6860bn.m3923c(i);
            }
            return c6860bn;
        }
    }

    public C6860bn(AbstractC6886ci abstractC6886ci) {
        this(abstractC6886ci, false, true);
    }

    public C6860bn(AbstractC6886ci abstractC6886ci, boolean z, boolean z2) {
        super(abstractC6886ci);
        this.f27102c = false;
        this.f27103d = true;
        this.f27105f = false;
        this.f27106i = new byte[1];
        this.f27107j = new byte[2];
        this.f27108k = new byte[4];
        this.f27109l = new byte[8];
        this.f27110m = new byte[1];
        this.f27111n = new byte[2];
        this.f27112o = new byte[4];
        this.f27113p = new byte[8];
        this.f27102c = z;
        this.f27103d = z2;
    }

    /* renamed from: a */
    private int m3925a(byte[] bArr, int i, int i2) {
        m3922d(i2);
        return this.f27162g.m3834d(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: A */
    public ByteBuffer mo3899A() {
        int mo3860w = mo3860w();
        m3922d(mo3860w);
        if (this.f27162g.mo3831h() >= mo3860w) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f27162g.mo3833f(), this.f27162g.mo3832g(), mo3860w);
            this.f27162g.mo3841a(mo3860w);
            return wrap;
        }
        byte[] bArr = new byte[mo3860w];
        this.f27162g.m3834d(bArr, 0, mo3860w);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3896a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3895a(byte b) {
        byte[] bArr = this.f27106i;
        bArr[0] = b;
        this.f27162g.mo3837b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3894a(double d) {
        mo3892a(Double.doubleToLongBits(d));
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3893a(int i) {
        byte[] bArr = this.f27108k;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.f27162g.mo3837b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3892a(long j) {
        byte[] bArr = this.f27109l;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f27162g.mo3837b(bArr, 0, 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3891a(C6865bp c6865bp) {
        mo3895a(c6865bp.f27148b);
        mo3883a(c6865bp.f27149c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3890a(C6866bq c6866bq) {
        mo3895a(c6866bq.f27150a);
        mo3893a(c6866bq.f27151b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3889a(C6867br c6867br) {
        mo3895a(c6867br.f27152a);
        mo3895a(c6867br.f27153b);
        mo3893a(c6867br.f27154c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3888a(C6868bs c6868bs) {
        if (this.f27103d) {
            mo3893a(f27100b | c6868bs.f27156b);
            mo3885a(c6868bs.f27155a);
        } else {
            mo3885a(c6868bs.f27155a);
            mo3895a(c6868bs.f27156b);
        }
        mo3893a(c6868bs.f27157c);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3887a(C6874by c6874by) {
        mo3895a(c6874by.f27172a);
        mo3893a(c6874by.f27173b);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3886a(C6875bz c6875bz) {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3885a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo3893a(bytes.length);
            this.f27162g.mo3837b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C6843bb("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3884a(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit() - byteBuffer.position();
        mo3893a(limit);
        this.f27162g.mo3837b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3883a(short s) {
        byte[] bArr = this.f27107j;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.f27162g.mo3837b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: a */
    public void mo3882a(boolean z) {
        mo3895a(z ? (byte) 1 : (byte) 0);
    }

    /* renamed from: b */
    public String m3924b(int i) {
        try {
            m3922d(i);
            byte[] bArr = new byte[i];
            this.f27162g.m3834d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C6843bb("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: b */
    public void mo3881b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: c */
    public void mo3880c() {
    }

    /* renamed from: c */
    public void m3923c(int i) {
        this.f27104e = i;
        this.f27105f = true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: d */
    public void mo3879d() {
        mo3895a((byte) 0);
    }

    /* renamed from: d */
    protected void m3922d(int i) {
        if (i < 0) {
            throw new C6871bv("Negative length: " + i);
        } else if (!this.f27105f) {
        } else {
            int i2 = this.f27104e - i;
            this.f27104e = i2;
            if (i2 >= 0) {
                return;
            }
            throw new C6871bv("Message length exceeded: " + i);
        }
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
        int mo3860w = mo3860w();
        if (mo3860w < 0) {
            if ((f27099a & mo3860w) != f27100b) {
                throw new C6871bv(4, "Bad version in readMessageBegin");
            }
            return new C6868bs(mo3857z(), (byte) (mo3860w & 255), mo3860w());
        } else if (this.f27102c) {
            throw new C6871bv(4, "Missing version in readMessageBegin, old client?");
        } else {
            return new C6868bs(m3924b(mo3860w), mo3862u(), mo3860w());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: i */
    public void mo3874i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: j */
    public C6875bz mo3873j() {
        return f27101h;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: k */
    public void mo3872k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: l */
    public C6865bp mo3871l() {
        byte mo3862u = mo3862u();
        return new C6865bp("", mo3862u, mo3862u == 0 ? (short) 0 : mo3861v());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: m */
    public void mo3870m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: n */
    public C6867br mo3869n() {
        return new C6867br(mo3862u(), mo3862u(), mo3860w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: o */
    public void mo3868o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: p */
    public C6866bq mo3867p() {
        return new C6866bq(mo3862u(), mo3860w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: q */
    public void mo3866q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: r */
    public C6874by mo3865r() {
        return new C6874by(mo3862u(), mo3860w());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: s */
    public void mo3864s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: t */
    public boolean mo3863t() {
        return mo3862u() == 1;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: u */
    public byte mo3862u() {
        if (this.f27162g.mo3831h() < 1) {
            m3925a(this.f27110m, 0, 1);
            return this.f27110m[0];
        }
        byte b = this.f27162g.mo3833f()[this.f27162g.mo3832g()];
        this.f27162g.mo3841a(1);
        return b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: v */
    public short mo3861v() {
        byte[] bArr = this.f27111n;
        int i = 0;
        if (this.f27162g.mo3831h() >= 2) {
            bArr = this.f27162g.mo3833f();
            i = this.f27162g.mo3832g();
            this.f27162g.mo3841a(2);
        } else {
            m3925a(this.f27111n, 0, 2);
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: w */
    public int mo3860w() {
        byte[] bArr = this.f27112o;
        int i = 0;
        if (this.f27162g.mo3831h() >= 4) {
            bArr = this.f27162g.mo3833f();
            i = this.f27162g.mo3832g();
            this.f27162g.mo3841a(4);
        } else {
            m3925a(this.f27112o, 0, 4);
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: x */
    public long mo3859x() {
        byte[] bArr = this.f27113p;
        int i = 0;
        if (this.f27162g.mo3831h() >= 8) {
            bArr = this.f27162g.mo3833f();
            i = this.f27162g.mo3832g();
            this.f27162g.mo3841a(8);
        } else {
            m3925a(this.f27113p, 0, 8);
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: y */
    public double mo3858y() {
        return Double.longBitsToDouble(mo3859x());
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: z */
    public String mo3857z() {
        int mo3860w = mo3860w();
        if (this.f27162g.mo3831h() >= mo3860w) {
            try {
                String str = new String(this.f27162g.mo3833f(), this.f27162g.mo3832g(), mo3860w, "UTF-8");
                this.f27162g.mo3841a(mo3860w);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new C6843bb("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return m3924b(mo3860w);
    }
}
