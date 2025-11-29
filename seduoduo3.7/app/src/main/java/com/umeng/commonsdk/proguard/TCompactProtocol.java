package com.umeng.commonsdk.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.umeng.commonsdk.proguard.ab */
/* loaded from: classes2.dex */
public class TCompactProtocol extends TProtocol {

    /* renamed from: b */
    public static final TStruct f34518b = new TStruct("");

    /* renamed from: c */
    public static final TField f34519c = new TField("", (byte) 0, 0);

    /* renamed from: d */
    public static final byte[] f34520d = new byte[16];

    /* renamed from: e */
    public ShortStack f34521e;

    /* renamed from: f */
    public short f34522f;

    /* renamed from: g */
    public TField f34523g;

    /* renamed from: h */
    public Boolean f34524h;

    /* renamed from: i */
    public final long f34525i;

    /* renamed from: j */
    public byte[] f34526j;

    /* renamed from: k */
    public byte[] f34527k;

    /* renamed from: l */
    public byte[] f34528l;

    /* renamed from: m */
    public byte[] f34529m;

    /* compiled from: TCompactProtocol.java */
    /* renamed from: com.umeng.commonsdk.proguard.ab$a */
    /* loaded from: classes2.dex */
    public static class C5025a implements TProtocolFactory {

        /* renamed from: a */
        public final long f34530a = -1;

        @Override // com.umeng.commonsdk.proguard.TProtocolFactory
        /* renamed from: a */
        public TProtocol mo6894a(TTransport avVar) {
            return new TCompactProtocol(avVar, this.f34530a);
        }
    }

    /* compiled from: TCompactProtocol.java */
    /* renamed from: com.umeng.commonsdk.proguard.ab$b */
    /* loaded from: classes2.dex */
    private static class C5026b {
    }

    static {
        byte[] bArr = f34520d;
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

    public TCompactProtocol(TTransport avVar, long j) {
        super(avVar);
        this.f34521e = new ShortStack(15);
        this.f34522f = (short) 0;
        this.f34523g = null;
        this.f34524h = null;
        this.f34526j = new byte[5];
        this.f34527k = new byte[10];
        this.f34528l = new byte[1];
        this.f34529m = new byte[1];
        this.f34525i = j;
    }

    /* renamed from: A */
    public final long m6954A() throws TException {
        int i = 0;
        long j = 0;
        if (this.f34542a.mo6884c() >= 10) {
            byte[] a = this.f34542a.mo6890a();
            int b = this.f34542a.mo6886b();
            int i2 = 0;
            while (true) {
                byte b2 = a[b + i];
                j |= (b2 & Byte.MAX_VALUE) << i2;
                if ((b2 & 128) != 128) {
                    break;
                }
                i2 += 7;
                i++;
            }
            this.f34542a.mo6889a(i + 1);
        } else {
            while (true) {
                byte t = mo6907t();
                j |= (t & Byte.MAX_VALUE) << i;
                if ((t & 128) != 128) {
                    break;
                }
                i += 7;
            }
        }
        return j;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6928a(TStruct amVar) throws TException {
        this.f34521e.m6827a(this.f34522f);
        this.f34522f = (short) 0;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: b */
    public void mo6924b() {
        this.f34521e.m6826b();
        this.f34522f = (short) 0;
    }

    /* renamed from: c */
    public final int m6945c(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: c */
    public final long m6944c(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: c */
    public final boolean m6946c(byte b) {
        int i = b & 15;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    public final long m6941d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: d */
    public void mo6923d() throws TException {
        this.f34522f = this.f34521e.m6828a();
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: e */
    public void mo6922e() throws TException {
    }

    /* renamed from: e */
    public final byte[] m6939e(int i) throws TException {
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        this.f34542a.m6883c(bArr, 0, i);
        return bArr;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: f */
    public void mo6921f() throws TException {
        m6948b((byte) 0);
    }

    /* renamed from: g */
    public final int m6937g(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: g */
    public void mo6920g() throws TException {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: h */
    public void mo6919h() throws TException {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: i */
    public TStruct mo6918i() throws TException {
        this.f34521e.m6827a(this.f34522f);
        this.f34522f = (short) 0;
        return f34518b;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: j */
    public void mo6917j() throws TException {
        this.f34522f = this.f34521e.m6828a();
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: k */
    public TField mo6916k() throws TException {
        short s;
        byte t = mo6907t();
        if (t == 0) {
            return f34519c;
        }
        short s2 = (short) ((t & 240) >> 4);
        if (s2 == 0) {
            s = mo6906u();
        } else {
            s = (short) (this.f34522f + s2);
        }
        byte b = (byte) (t & 15);
        TField acVar = new TField("", m6943d(b), s);
        if (m6946c(t)) {
            this.f34524h = b == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f34522f = acVar.f34533c;
        return acVar;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: l */
    public void mo6915l() throws TException {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: m */
    public TMap mo6914m() throws TException {
        int z = m6936z();
        byte t = z == 0 ? (byte) 0 : mo6907t();
        return new TMap(m6943d((byte) (t >> 4)), m6943d((byte) (t & 15)), z);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: n */
    public void mo6913n() throws TException {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: o */
    public TList mo6912o() throws TException {
        byte t = mo6907t();
        int i = (t >> 4) & 15;
        if (i == 15) {
            i = m6936z();
        }
        return new TList(m6943d(t), i);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: p */
    public void mo6911p() throws TException {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: q */
    public TSet mo6910q() throws TException {
        return new TSet(mo6912o());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: r */
    public void mo6909r() throws TException {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: s */
    public boolean mo6908s() throws TException {
        Boolean bool = this.f34524h;
        if (bool == null) {
            return mo6907t() == 1;
        }
        boolean booleanValue = bool.booleanValue();
        this.f34524h = null;
        return booleanValue;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: t */
    public byte mo6907t() throws TException {
        if (this.f34542a.mo6884c() > 0) {
            byte b = this.f34542a.mo6890a()[this.f34542a.mo6886b()];
            this.f34542a.mo6889a(1);
            return b;
        }
        this.f34542a.m6883c(this.f34529m, 0, 1);
        return this.f34529m[0];
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: u */
    public short mo6906u() throws TException {
        return (short) m6937g(m6936z());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: v */
    public int mo6905v() throws TException {
        return m6937g(m6936z());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: w */
    public long mo6904w() throws TException {
        return m6941d(m6954A());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: x */
    public double mo6903x() throws TException {
        byte[] bArr = new byte[8];
        this.f34542a.m6883c(bArr, 0, 8);
        return Double.longBitsToDouble(m6950a(bArr));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: y */
    public String mo6902y() throws TException {
        int z = m6936z();
        m6938f(z);
        if (z == 0) {
            return "";
        }
        try {
            if (this.f34542a.mo6884c() < z) {
                return new String(m6939e(z), "UTF-8");
            }
            String str = new String(this.f34542a.mo6890a(), this.f34542a.mo6886b(), z, "UTF-8");
            this.f34542a.mo6889a(z);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new TException("UTF-8 not supported!");
        }
    }

    /* renamed from: z */
    public final int m6936z() throws TException {
        int i = 0;
        if (this.f34542a.mo6884c() >= 5) {
            byte[] a = this.f34542a.mo6890a();
            int b = this.f34542a.mo6886b();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                byte b2 = a[b + i];
                i2 |= (b2 & Byte.MAX_VALUE) << i3;
                if ((b2 & 128) != 128) {
                    this.f34542a.mo6889a(i + 1);
                    return i2;
                }
                i3 += 7;
                i++;
            }
        } else {
            int i4 = 0;
            while (true) {
                byte t = mo6907t();
                i |= (t & Byte.MAX_VALUE) << i4;
                if ((t & 128) != 128) {
                    return i;
                }
                i4 += 7;
            }
        }
    }

    /* renamed from: d */
    public final void m6942d(int i) throws TException {
        m6948b((byte) i);
    }

    /* renamed from: f */
    public final void m6938f(int i) throws TProtocolException {
        if (i >= 0) {
            long j = this.f34525i;
            if (j != -1 && i > j) {
                throw new TProtocolException("Length exceeded max allowed: " + i);
            }
            return;
        }
        throw new TProtocolException("Negative length: " + i);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6931a(TField acVar) throws TException {
        if (acVar.f34532b == 2) {
            this.f34523g = acVar;
        } else {
            m6951a(acVar, (byte) -1);
        }
    }

    /* renamed from: b */
    public final void mo6897b(int i) throws TException {
        int i2 = 0;
        while ((i & (-128)) != 0) {
            i2++;
            this.f34526j[i2] = (byte) ((i & 127) | 128);
            i >>>= 7;
        }
        byte[] bArr = this.f34526j;
        bArr[i2] = (byte) i;
        this.f34542a.mo6885b(bArr, 0, i2 + 1);
    }

    /* renamed from: d */
    public final byte m6943d(byte b) throws TProtocolException {
        byte b2 = (byte) (b & 15);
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
                return (byte) 15;
            case 10:
                return (byte) 14;
            case 11:
                return (byte) 13;
            case 12:
                return (byte) 12;
            default:
                throw new TProtocolException("don't know what type: " + ((int) b2));
        }
    }

    /* renamed from: e */
    public final byte m6940e(byte b) {
        return f34520d[b];
    }

    /* renamed from: a */
    public final void m6951a(TField acVar, byte b) throws TException {
        if (b == -1) {
            b = m6940e(acVar.f34532b);
        }
        short s = acVar.f34533c;
        short s2 = this.f34522f;
        if (s <= s2 || s - s2 > 15) {
            m6948b(b);
            mo6925a(acVar.f34533c);
        } else {
            m6942d(b | ((s - s2) << 4));
        }
        this.f34522f = acVar.f34533c;
    }

    /* renamed from: b */
    public final void m6947b(long j) throws TException {
        int i = 0;
        while (((-128) & j) != 0) {
            i++;
            this.f34527k[i] = (byte) ((127 & j) | 128);
            j >>>= 7;
        }
        byte[] bArr = this.f34527k;
        bArr[i] = (byte) j;
        this.f34542a.mo6885b(bArr, 0, i + 1);
    }

    /* renamed from: b */
    public final void m6948b(byte b) throws TException {
        byte[] bArr = this.f34528l;
        bArr[0] = b;
        this.f34542a.m6888a(bArr);
    }

    public TCompactProtocol(TTransport avVar) {
        this(avVar, -1L);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6929a(TMap aeVar) throws TException {
        int i = aeVar.f34538c;
        if (i == 0) {
            m6942d(0);
            return;
        }
        mo6897b(i);
        m6942d(m6940e(aeVar.f34537b) | (m6940e(aeVar.f34536a) << 4));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6930a(TList adVar) throws TException {
        m6952a(adVar.f34534a, adVar.f34535b);
    }

    /* renamed from: a */
    public void m6953a(byte b) throws TException {
        m6948b(b);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6925a(short s) throws TException {
        mo6897b(m6945c((int) s));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6933a(int i) throws TException {
        mo6897b(m6945c(i));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6932a(long j) throws TException {
        m6947b(m6944c(j));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6927a(String str) throws TException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m6949a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new TException("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo6926a(ByteBuffer byteBuffer) throws TException {
        m6949a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    /* renamed from: a */
    public final void m6949a(byte[] bArr, int i, int i2) throws TException {
        mo6897b(i2);
        this.f34542a.mo6885b(bArr, i, i2);
    }

    /* renamed from: a */
    public void m6952a(byte b, int i) throws TException {
        if (i <= 14) {
            m6942d(m6940e(b) | (i << 4));
            return;
        }
        m6942d(m6940e(b) | 240);
        mo6897b(i);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public ByteBuffer mo6934a() throws TException {
        int z = m6936z();
        m6938f(z);
        if (z == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[z];
        this.f34542a.m6883c(bArr, 0, z);
        return ByteBuffer.wrap(bArr);
    }

    /* renamed from: a */
    public final long m6950a(byte[] bArr) {
        return ((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (255 & bArr[0]);
    }
}
