package com.umeng.commonsdk.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.commonsdk.proguard.ad */
/* loaded from: classes3.dex */
public class C16024ad extends AbstractC16062g {

    /* renamed from: a */
    protected static final int f49748a = -65536;

    /* renamed from: b */
    protected static final int f49749b = -2147418112;

    /* renamed from: h */
    private static final C16074m f49750h = new C16074m();

    /* renamed from: c */
    protected boolean f49751c;

    /* renamed from: d */
    protected boolean f49752d;

    /* renamed from: e */
    protected int f49753e;

    /* renamed from: f */
    protected boolean f49754f;

    /* renamed from: i */
    private byte[] f49755i;

    /* renamed from: j */
    private byte[] f49756j;

    /* renamed from: k */
    private byte[] f49757k;

    /* renamed from: l */
    private byte[] f49758l;

    /* renamed from: m */
    private byte[] f49759m;

    /* renamed from: n */
    private byte[] f49760n;

    /* renamed from: o */
    private byte[] f49761o;

    /* renamed from: p */
    private byte[] f49762p;

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24334a() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24324a(C16074m mVar) {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: b */
    public void mo24319b() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: c */
    public void mo24318c() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: e */
    public void mo24316e() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: f */
    public void mo24315f() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: g */
    public void mo24314g() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: i */
    public void mo24312i() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: k */
    public void mo24310k() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: m */
    public void mo24308m() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: o */
    public void mo24306o() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: q */
    public void mo24304q() {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: s */
    public void mo24302s() {
    }

    /* renamed from: com.umeng.commonsdk.proguard.ad$a */
    /* loaded from: classes3.dex */
    public static class C16025a implements AbstractC16039am {

        /* renamed from: a */
        protected boolean f49763a;

        /* renamed from: b */
        protected boolean f49764b;

        /* renamed from: c */
        protected int f49765c;

        public C16025a() {
            this(false, true);
        }

        public C16025a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public C16025a(boolean z, boolean z2, int i) {
            this.f49763a = false;
            this.f49764b = true;
            this.f49763a = z;
            this.f49764b = z2;
            this.f49765c = i;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16039am
        /* renamed from: a */
        public AbstractC16062g mo24389a(AbstractC16029af afVar) {
            C16024ad adVar = new C16024ad(afVar, this.f49763a, this.f49764b);
            int i = this.f49765c;
            if (i != 0) {
                adVar.m24447c(i);
            }
            return adVar;
        }
    }

    public C16024ad(AbstractC16029af afVar) {
        this(afVar, false, true);
    }

    public C16024ad(AbstractC16029af afVar, boolean z, boolean z2) {
        super(afVar);
        this.f49751c = false;
        this.f49752d = true;
        this.f49754f = false;
        this.f49755i = new byte[1];
        this.f49756j = new byte[2];
        this.f49757k = new byte[4];
        this.f49758l = new byte[8];
        this.f49759m = new byte[1];
        this.f49760n = new byte[2];
        this.f49761o = new byte[4];
        this.f49762p = new byte[8];
        this.f49751c = z;
        this.f49752d = z2;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24326a(C16060e eVar) throws C16079r {
        if (this.f49752d) {
            mo24331a(f49749b | eVar.f49926b);
            mo24323a(eVar.f49925a);
            mo24331a(eVar.f49927c);
            return;
        }
        mo24323a(eVar.f49925a);
        mo24333a(eVar.f49926b);
        mo24331a(eVar.f49927c);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24329a(C16056b bVar) throws C16079r {
        mo24333a(bVar.f49915b);
        mo24321a(bVar.f49916c);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: d */
    public void mo24317d() throws C16079r {
        mo24333a((byte) 0);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24327a(C16059d dVar) throws C16079r {
        mo24333a(dVar.f49922a);
        mo24333a(dVar.f49923b);
        mo24331a(dVar.f49924c);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24328a(C16058c cVar) throws C16079r {
        mo24333a(cVar.f49920a);
        mo24331a(cVar.f49921b);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24325a(C16071j jVar) throws C16079r {
        mo24333a(jVar.f49978a);
        mo24331a(jVar.f49979b);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24320a(boolean z) throws C16079r {
        mo24333a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24333a(byte b) throws C16079r {
        this.f49755i[0] = b;
        this.f49932g.mo24204b(this.f49755i, 0, 1);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24321a(short s) throws C16079r {
        byte[] bArr = this.f49756j;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.f49932g.mo24204b(this.f49756j, 0, 2);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24331a(int i) throws C16079r {
        byte[] bArr = this.f49757k;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.f49932g.mo24204b(this.f49757k, 0, 4);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24330a(long j) throws C16079r {
        byte[] bArr = this.f49758l;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f49932g.mo24204b(this.f49758l, 0, 8);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24332a(double d) throws C16079r {
        mo24330a(Double.doubleToLongBits(d));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24323a(String str) throws C16079r {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo24331a(bytes.length);
            this.f49932g.mo24204b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C16079r("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: a */
    public void mo24322a(ByteBuffer byteBuffer) throws C16079r {
        int limit = byteBuffer.limit() - byteBuffer.position();
        mo24331a(limit);
        this.f49932g.mo24204b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: h */
    public C16060e mo24313h() throws C16079r {
        int w = mo24298w();
        if (w < 0) {
            if (((-65536) & w) == f49749b) {
                return new C16060e(mo24295z(), (byte) (w & 255), mo24298w());
            }
            throw new C16038al(4, "Bad version in readMessageBegin");
        } else if (!this.f49751c) {
            return new C16060e(m24448b(w), mo24300u(), mo24298w());
        } else {
            throw new C16038al(4, "Missing version in readMessageBegin, old client?");
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: j */
    public C16074m mo24311j() {
        return f49750h;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: l */
    public C16056b mo24309l() throws C16079r {
        byte u = mo24300u();
        return new C16056b("", u, u == 0 ? (short) 0 : mo24299v());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: n */
    public C16059d mo24307n() throws C16079r {
        return new C16059d(mo24300u(), mo24300u(), mo24298w());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: p */
    public C16058c mo24305p() throws C16079r {
        return new C16058c(mo24300u(), mo24298w());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: r */
    public C16071j mo24303r() throws C16079r {
        return new C16071j(mo24300u(), mo24298w());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: t */
    public boolean mo24301t() throws C16079r {
        return mo24300u() == 1;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: u */
    public byte mo24300u() throws C16079r {
        if (this.f49932g.mo24198h() >= 1) {
            byte b = this.f49932g.mo24200f()[this.f49932g.mo24199g()];
            this.f49932g.mo24208a(1);
            return b;
        }
        m24449a(this.f49759m, 0, 1);
        return this.f49759m[0];
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: v */
    public short mo24299v() throws C16079r {
        byte[] bArr = this.f49760n;
        int i = 0;
        if (this.f49932g.mo24198h() >= 2) {
            bArr = this.f49932g.mo24200f();
            i = this.f49932g.mo24199g();
            this.f49932g.mo24208a(2);
        } else {
            m24449a(this.f49760n, 0, 2);
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: w */
    public int mo24298w() throws C16079r {
        byte[] bArr = this.f49761o;
        int i = 0;
        if (this.f49932g.mo24198h() >= 4) {
            bArr = this.f49932g.mo24200f();
            i = this.f49932g.mo24199g();
            this.f49932g.mo24208a(4);
        } else {
            m24449a(this.f49761o, 0, 4);
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: x */
    public long mo24297x() throws C16079r {
        byte[] bArr = this.f49762p;
        int i = 0;
        if (this.f49932g.mo24198h() >= 8) {
            bArr = this.f49932g.mo24200f();
            i = this.f49932g.mo24199g();
            this.f49932g.mo24208a(8);
        } else {
            m24449a(this.f49762p, 0, 8);
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: y */
    public double mo24296y() throws C16079r {
        return Double.longBitsToDouble(mo24297x());
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: z */
    public String mo24295z() throws C16079r {
        int w = mo24298w();
        if (this.f49932g.mo24198h() < w) {
            return m24448b(w);
        }
        try {
            String str = new String(this.f49932g.mo24200f(), this.f49932g.mo24199g(), w, "UTF-8");
            this.f49932g.mo24208a(w);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C16079r("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    /* renamed from: b */
    public String m24448b(int i) throws C16079r {
        try {
            m24446d(i);
            byte[] bArr = new byte[i];
            this.f49932g.m24424d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C16079r("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: A */
    public ByteBuffer mo24338A() throws C16079r {
        int w = mo24298w();
        m24446d(w);
        if (this.f49932g.mo24198h() >= w) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f49932g.mo24200f(), this.f49932g.mo24199g(), w);
            this.f49932g.mo24208a(w);
            return wrap;
        }
        byte[] bArr = new byte[w];
        this.f49932g.m24424d(bArr, 0, w);
        return ByteBuffer.wrap(bArr);
    }

    /* renamed from: a */
    private int m24449a(byte[] bArr, int i, int i2) throws C16079r {
        m24446d(i2);
        return this.f49932g.m24424d(bArr, i, i2);
    }

    /* renamed from: c */
    public void m24447c(int i) {
        this.f49753e = i;
        this.f49754f = true;
    }

    /* renamed from: d */
    protected void m24446d(int i) throws C16079r {
        if (i < 0) {
            throw new C16038al("Negative length: " + i);
        } else if (this.f49754f) {
            this.f49753e -= i;
            if (this.f49753e < 0) {
                throw new C16038al("Message length exceeded: " + i);
            }
        }
    }
}
