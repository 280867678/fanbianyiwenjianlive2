package com.umeng.commonsdk.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.commonsdk.proguard.aa */
/* loaded from: classes2.dex */
public class TBinaryProtocol extends TProtocol {

    /* renamed from: b */
    public static final TStruct f34502b = new TStruct();

    /* renamed from: c */
    public boolean f34503c;

    /* renamed from: d */
    public boolean f34504d;

    /* renamed from: e */
    public int f34505e;

    /* renamed from: f */
    public boolean f34506f = false;

    /* renamed from: g */
    public byte[] f34507g = new byte[1];

    /* renamed from: h */
    public byte[] f34508h = new byte[2];

    /* renamed from: i */
    public byte[] f34509i = new byte[4];

    /* renamed from: j */
    public byte[] f34510j = new byte[8];

    /* renamed from: k */
    public byte[] f34511k = new byte[1];

    /* renamed from: l */
    public byte[] f34512l = new byte[2];

    /* renamed from: m */
    public byte[] f34513m = new byte[4];

    /* renamed from: n */
    public byte[] f34514n = new byte[8];

    /* compiled from: TBinaryProtocol.java */
    /* renamed from: com.umeng.commonsdk.proguard.aa$a */
    /* loaded from: classes2.dex */
    public static class C5024a implements TProtocolFactory {

        /* renamed from: a */
        public boolean f34515a;

        /* renamed from: b */
        public boolean f34516b;

        /* renamed from: c */
        public int f34517c;

        public C5024a() {
            this(false, true);
        }

        @Override // com.umeng.commonsdk.proguard.TProtocolFactory
        /* renamed from: a */
        public TProtocol mo6894a(TTransport avVar) {
            TBinaryProtocol aaVar = new TBinaryProtocol(avVar, this.f34515a, this.f34516b);
            int i = this.f34517c;
            if (i != 0) {
                aaVar.m6956c(i);
            }
            return aaVar;
        }

        public C5024a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public C5024a(boolean z, boolean z2, int i) {
            this.f34515a = false;
            this.f34516b = true;
            this.f34515a = z;
            this.f34516b = z2;
            this.f34517c = i;
        }
    }

    public TBinaryProtocol(TTransport avVar, boolean z, boolean z2) {
        super(avVar);
        this.f34503c = false;
        this.f34504d = true;
        this.f34503c = z;
        this.f34504d = z2;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6931a(TField acVar) throws TException {
        m6959a(acVar.f34532b);
        mo6925a(acVar.f34533c);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6928a(TStruct amVar) {
    }

    /* renamed from: b */
    public String m6957b(int i) throws TException {
        try {
            m6955d(i);
            byte[] bArr = new byte[i];
            this.f34542a.m6883c(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new TException("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    /* renamed from: c */
    public void m6956c(int i) {
        this.f34505e = i;
        this.f34506f = true;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: d */
    public void mo6923d() {
    }

    /* renamed from: d */
    public void m6955d(int i) throws TException {
        if (i < 0) {
            throw new TProtocolException("Negative length: " + i);
        } else if (this.f34506f) {
            this.f34505e -= i;
            if (this.f34505e < 0) {
                throw new TProtocolException("Message length exceeded: " + i);
            }
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: e */
    public void mo6922e() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: f */
    public void mo6921f() throws TException {
        m6959a((byte) 0);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: g */
    public void mo6920g() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: h */
    public void mo6919h() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: i */
    public TStruct mo6918i() {
        return f34502b;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: j */
    public void mo6917j() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: k */
    public TField mo6916k() throws TException {
        byte t = mo6907t();
        return new TField("", t, t == 0 ? (short) 0 : mo6906u());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: l */
    public void mo6915l() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: m */
    public TMap mo6914m() throws TException {
        return new TMap(mo6907t(), mo6907t(), mo6905v());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: n */
    public void mo6913n() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: o */
    public TList mo6912o() throws TException {
        return new TList(mo6907t(), mo6905v());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: p */
    public void mo6911p() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: q */
    public TSet mo6910q() throws TException {
        return new TSet(mo6907t(), mo6905v());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: r */
    public void mo6909r() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: s */
    public boolean mo6908s() throws TException {
        return mo6907t() == 1;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: t */
    public byte mo6907t() throws TException {
        if (this.f34542a.mo6884c() >= 1) {
            byte b = this.f34542a.mo6890a()[this.f34542a.mo6886b()];
            this.f34542a.mo6889a(1);
            return b;
        }
        m6958a(this.f34511k, 0, 1);
        return this.f34511k[0];
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: u */
    public short mo6906u() throws TException {
        byte[] bArr = this.f34512l;
        int i = 0;
        if (this.f34542a.mo6884c() >= 2) {
            bArr = this.f34542a.mo6890a();
            i = this.f34542a.mo6886b();
            this.f34542a.mo6889a(2);
        } else {
            m6958a(this.f34512l, 0, 2);
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: v */
    public int mo6905v() throws TException {
        byte[] bArr = this.f34513m;
        int i = 0;
        if (this.f34542a.mo6884c() >= 4) {
            bArr = this.f34542a.mo6890a();
            i = this.f34542a.mo6886b();
            this.f34542a.mo6889a(4);
        } else {
            m6958a(this.f34513m, 0, 4);
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: w */
    public long mo6904w() throws TException {
        byte[] bArr = this.f34514n;
        int i = 0;
        if (this.f34542a.mo6884c() >= 8) {
            bArr = this.f34542a.mo6890a();
            i = this.f34542a.mo6886b();
            this.f34542a.mo6889a(8);
        } else {
            m6958a(this.f34514n, 0, 8);
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: x */
    public double mo6903x() throws TException {
        return Double.longBitsToDouble(mo6904w());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: y */
    public String mo6902y() throws TException {
        int v = mo6905v();
        if (this.f34542a.mo6884c() < v) {
            return m6957b(v);
        }
        try {
            String str = new String(this.f34542a.mo6890a(), this.f34542a.mo6886b(), v, "UTF-8");
            this.f34542a.mo6889a(v);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new TException("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6929a(TMap aeVar) throws TException {
        m6959a(aeVar.f34536a);
        m6959a(aeVar.f34537b);
        mo6933a(aeVar.f34538c);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6930a(TList adVar) throws TException {
        m6959a(adVar.f34534a);
        mo6933a(adVar.f34535b);
    }

    /* renamed from: a */
    public void m6959a(byte b) throws TException {
        byte[] bArr = this.f34507g;
        bArr[0] = b;
        this.f34542a.mo6885b(bArr, 0, 1);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6925a(short s) throws TException {
        byte[] bArr = this.f34508h;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.f34542a.mo6885b(bArr, 0, 2);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6933a(int i) throws TException {
        byte[] bArr = this.f34509i;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.f34542a.mo6885b(bArr, 0, 4);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6932a(long j) throws TException {
        byte[] bArr = this.f34510j;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f34542a.mo6885b(bArr, 0, 8);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6927a(String str) throws TException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo6933a(bytes.length);
            this.f34542a.mo6885b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new TException("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6926a(ByteBuffer byteBuffer) throws TException {
        int limit = byteBuffer.limit() - byteBuffer.position();
        mo6933a(limit);
        this.f34542a.mo6885b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public ByteBuffer mo6934a() throws TException {
        int v = mo6905v();
        m6955d(v);
        if (this.f34542a.mo6884c() >= v) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f34542a.mo6890a(), this.f34542a.mo6886b(), v);
            this.f34542a.mo6889a(v);
            return wrap;
        }
        byte[] bArr = new byte[v];
        this.f34542a.m6883c(bArr, 0, v);
        return ByteBuffer.wrap(bArr);
    }

    /* renamed from: a */
    public final int m6958a(byte[] bArr, int i, int i2) throws TException {
        m6955d(i2);
        return this.f34542a.m6883c(bArr, i, i2);
    }
}
