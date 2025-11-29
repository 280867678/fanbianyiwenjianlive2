package com.umeng.commonsdk.proguard;

import androidx.recyclerview.widget.RecyclerView;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.ab */
/* loaded from: classes.dex */
public class TCompactProtocol extends TProtocol {

    /* renamed from: d */
    private static final TStruct f4215d = new TStruct("");

    /* renamed from: e */
    private static final TField f4216e = new TField("", (byte) 0, 0);

    /* renamed from: f */
    private static final byte[] f4217f;

    /* renamed from: h */
    private static final byte f4218h = -126;

    /* renamed from: i */
    private static final byte f4219i = 1;

    /* renamed from: j */
    private static final byte f4220j = 31;

    /* renamed from: k */
    private static final byte f4221k = -32;

    /* renamed from: l */
    private static final int f4222l = 5;

    /* renamed from: a */
    public byte[] f4223a;

    /* renamed from: b */
    public byte[] f4224b;

    /* renamed from: c */
    public byte[] f4225c;

    /* renamed from: m */
    private ShortStack f4226m;

    /* renamed from: n */
    private short f4227n;

    /* renamed from: o */
    private TField f4228o;

    /* renamed from: p */
    private Boolean f4229p;

    /* renamed from: q */
    private final long f4230q;

    /* renamed from: r */
    private byte[] f4231r;

    /* compiled from: TCompactProtocol.java */
    /* renamed from: com.umeng.commonsdk.proguard.ab$b */
    /* loaded from: classes.dex */
    public static class C0691b {

        /* renamed from: a */
        public static final byte f4233a = 1;

        /* renamed from: b */
        public static final byte f4234b = 2;

        /* renamed from: c */
        public static final byte f4235c = 3;

        /* renamed from: d */
        public static final byte f4236d = 4;

        /* renamed from: e */
        public static final byte f4237e = 5;

        /* renamed from: f */
        public static final byte f4238f = 6;

        /* renamed from: g */
        public static final byte f4239g = 7;

        /* renamed from: h */
        public static final byte f4240h = 8;

        /* renamed from: i */
        public static final byte f4241i = 9;

        /* renamed from: j */
        public static final byte f4242j = 10;

        /* renamed from: k */
        public static final byte f4243k = 11;

        /* renamed from: l */
        public static final byte f4244l = 12;

        private C0691b() {
        }
    }

    static {
        f4217f = r0;
        byte[] bArr = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};
    }

    public TCompactProtocol(TTransport avVar, long j) {
        super(avVar);
        this.f4226m = new ShortStack(15);
        this.f4227n = (short) 0;
        this.f4228o = null;
        this.f4229p = null;
        this.f4223a = new byte[5];
        this.f4224b = new byte[10];
        this.f4231r = new byte[1];
        this.f4225c = new byte[1];
        this.f4230q = j;
    }

    /* renamed from: E */
    private int m10772E() {
        int i = 0;
        if (this.f4260g.mo10682h() >= 5) {
            byte[] f = this.f4260g.mo10684f();
            int g = this.f4260g.mo10683g();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                byte b = f[g + i];
                i2 |= (b & Byte.MAX_VALUE) << i3;
                if ((b & 128) != 128) {
                    this.f4260g.mo10692a(i + 1);
                    return i2;
                }
                i3 += 7;
                i++;
            }
        } else {
            int i4 = 0;
            while (true) {
                byte u = mo10713u();
                i |= (u & Byte.MAX_VALUE) << i4;
                if ((u & 128) != 128) {
                    return i;
                }
                i4 += 7;
            }
        }
    }

    /* renamed from: F */
    private long m10771F() {
        byte u;
        byte b;
        int i = 0;
        long j = 0;
        if (this.f4260g.mo10682h() >= 10) {
            byte[] f = this.f4260g.mo10684f();
            int g = this.f4260g.mo10683g();
            long j2 = 0;
            int i2 = 0;
            while (true) {
                j2 |= (b & Byte.MAX_VALUE) << i2;
                if ((f[g + i] & 128) != 128) {
                    this.f4260g.mo10692a(i + 1);
                    return j2;
                }
                i2 += 7;
                i++;
            }
        } else {
            while (true) {
                j |= (u & Byte.MAX_VALUE) << i;
                if ((mo10713u() & 128) != 128) {
                    return j;
                }
                i += 7;
            }
        }
    }

    /* renamed from: c */
    private int m10761c(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: c */
    private long m10760c(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: c */
    private boolean m10762c(byte b) {
        int i = b & TType.f4285m;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    private long m10757d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* renamed from: e */
    private byte[] m10755e(int i) {
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        this.f4260g.m10685d(bArr, 0, i);
        return bArr;
    }

    /* renamed from: f */
    private void m10754f(int i) {
        if (i >= 0) {
            long j = this.f4230q;
            if (j != -1 && i > j) {
                throw new TProtocolException(outline.m3595w("Length exceeded max allowed: ", i));
            }
            return;
        }
        throw new TProtocolException(outline.m3595w("Negative length: ", i));
    }

    /* renamed from: g */
    private int m10753g(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: A */
    public ByteBuffer mo10750A() {
        int E = m10772E();
        m10754f(E);
        if (E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[E];
        this.f4260g.m10685d(bArr, 0, E);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: B */
    public void mo10749B() {
        this.f4226m.m10576c();
        this.f4227n = (short) 0;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10747a() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10739a(TMessage afVar) {
        m10765b(f4218h);
        m10758d(((afVar.f4254b << 5) & (-32)) | 1);
        m10764b(afVar.f4255c);
        mo10736a(afVar.f4253a);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: b */
    public void mo10732b() {
        this.f4227n = this.f4226m.m10579a();
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: c */
    public void mo10731c() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: d */
    public void mo10730d() {
        m10765b((byte) 0);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: e */
    public void mo10729e() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: f */
    public void mo10728f() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: g */
    public void mo10727g() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: h */
    public TMessage mo10726h() {
        byte u = mo10713u();
        if (u == -126) {
            byte u2 = mo10713u();
            byte b = (byte) (u2 & f4220j);
            if (b == 1) {
                int E = m10772E();
                return new TMessage(mo10708z(), (byte) ((u2 >> 5) & 3), E);
            }
            throw new TProtocolException(outline.m3595w("Expected version 1 but got ", b));
        }
        StringBuilder T = outline.m3646T("Expected protocol id ");
        T.append(Integer.toHexString(-126));
        T.append(" but got ");
        T.append(Integer.toHexString(u));
        throw new TProtocolException(T.toString());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: i */
    public void mo10725i() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: j */
    public TStruct mo10724j() {
        this.f4226m.m10578a(this.f4227n);
        this.f4227n = (short) 0;
        return f4215d;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: k */
    public void mo10723k() {
        this.f4227n = this.f4226m.m10579a();
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: l */
    public TField mo10722l() {
        short s;
        byte u = mo10713u();
        if (u == 0) {
            return f4216e;
        }
        short s2 = (short) ((u & 240) >> 4);
        if (s2 == 0) {
            s = mo10712v();
        } else {
            s = (short) (this.f4227n + s2);
        }
        byte b = (byte) (u & TType.f4285m);
        TField acVar = new TField("", m10759d(b), s);
        if (m10762c(u)) {
            this.f4229p = b == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f4227n = acVar.f4247c;
        return acVar;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: m */
    public void mo10721m() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: n */
    public TMap mo10720n() {
        int E = m10772E();
        byte u = E == 0 ? (byte) 0 : mo10713u();
        return new TMap(m10759d((byte) (u >> 4)), m10759d((byte) (u & TType.f4285m)), E);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: o */
    public void mo10719o() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: p */
    public TList mo10718p() {
        byte u = mo10713u();
        int i = (u >> 4) & 15;
        if (i == 15) {
            i = m10772E();
        }
        return new TList(m10759d(u), i);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: q */
    public void mo10717q() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: r */
    public TSet mo10716r() {
        return new TSet(mo10718p());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: s */
    public void mo10715s() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: t */
    public boolean mo10714t() {
        Boolean bool = this.f4229p;
        if (bool == null) {
            return mo10713u() == 1;
        }
        boolean booleanValue = bool.booleanValue();
        this.f4229p = null;
        return booleanValue;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: u */
    public byte mo10713u() {
        if (this.f4260g.mo10682h() > 0) {
            byte b = this.f4260g.mo10684f()[this.f4260g.mo10683g()];
            this.f4260g.mo10692a(1);
            return b;
        }
        this.f4260g.m10685d(this.f4225c, 0, 1);
        return this.f4225c[0];
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: v */
    public short mo10712v() {
        return (short) m10753g(m10772E());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: w */
    public int mo10711w() {
        return m10753g(m10772E());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: x */
    public long mo10710x() {
        return m10757d(m10771F());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: y */
    public double mo10709y() {
        byte[] bArr = new byte[8];
        this.f4260g.m10685d(bArr, 0, 8);
        return Double.longBitsToDouble(m10767a(bArr));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: z */
    public String mo10708z() {
        int E = m10772E();
        m10754f(E);
        if (E == 0) {
            return "";
        }
        try {
            if (this.f4260g.mo10682h() < E) {
                return new String(m10755e(E), "UTF-8");
            }
            String str = new String(this.f4260g.mo10684f(), this.f4260g.mo10683g(), E, "UTF-8");
            this.f4260g.mo10692a(E);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new TException("UTF-8 not supported!");
        }
    }

    /* compiled from: TCompactProtocol.java */
    /* renamed from: com.umeng.commonsdk.proguard.ab$a */
    /* loaded from: classes.dex */
    public static class C0690a implements TProtocolFactory {

        /* renamed from: a */
        private final long f4232a;

        public C0690a() {
            this.f4232a = -1L;
        }

        @Override // com.umeng.commonsdk.proguard.TProtocolFactory
        /* renamed from: a */
        public TProtocol mo10697a(TTransport avVar) {
            return new TCompactProtocol(avVar, this.f4232a);
        }

        public C0690a(int i) {
            this.f4232a = i;
        }
    }

    /* renamed from: b */
    private void m10764b(int i) {
        int i2 = 0;
        while ((i & (-128)) != 0) {
            i2++;
            this.f4223a[i2] = (byte) ((i & 127) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            i >>>= 7;
        }
        byte[] bArr = this.f4223a;
        bArr[i2] = (byte) i;
        this.f4260g.mo10688b(bArr, 0, i2 + 1);
    }

    /* renamed from: d */
    private void m10758d(int i) {
        m10765b((byte) i);
    }

    /* renamed from: d */
    private byte m10759d(byte b) {
        byte b2 = (byte) (b & TType.f4285m);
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
                return TType.f4285m;
            case 10:
                return TType.f4284l;
            case 11:
                return TType.f4283k;
            case 12:
                return (byte) 12;
            default:
                throw new TProtocolException(outline.m3595w("don't know what type: ", b2));
        }
    }

    /* renamed from: e */
    private byte m10756e(byte b) {
        return f4217f[b];
    }

    /* renamed from: b */
    private void m10763b(long j) {
        int i = 0;
        while (((-128) & j) != 0) {
            i++;
            this.f4224b[i] = (byte) ((127 & j) | 128);
            j >>>= 7;
        }
        byte[] bArr = this.f4224b;
        bArr[i] = (byte) j;
        this.f4260g.mo10688b(bArr, 0, i + 1);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10737a(TStruct amVar) {
        this.f4226m.m10578a(this.f4227n);
        this.f4227n = (short) 0;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10742a(TField acVar) {
        if (acVar.f4246b == 2) {
            this.f4228o = acVar;
        } else {
            m10768a(acVar, (byte) -1);
        }
    }

    /* renamed from: b */
    private void m10765b(byte b) {
        byte[] bArr = this.f4231r;
        bArr[0] = b;
        this.f4260g.m10689b(bArr);
    }

    /* renamed from: a */
    private void m10768a(TField acVar, byte b) {
        if (b == -1) {
            b = m10756e(acVar.f4246b);
        }
        short s = acVar.f4247c;
        short s2 = this.f4227n;
        if (s <= s2 || s - s2 > 15) {
            m10765b(b);
            mo10734a(acVar.f4247c);
        } else {
            m10758d(b | ((s - s2) << 4));
        }
        this.f4227n = acVar.f4247c;
    }

    public TCompactProtocol(TTransport avVar) {
        this(avVar, -1L);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10740a(TMap aeVar) {
        int i = aeVar.f4252c;
        if (i == 0) {
            m10758d(0);
            return;
        }
        m10764b(i);
        m10758d(m10756e(aeVar.f4251b) | (m10756e(aeVar.f4250a) << 4));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10741a(TList adVar) {
        m10770a(adVar.f4248a, adVar.f4249b);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10738a(TSet alVar) {
        m10770a(alVar.f4270a, alVar.f4271b);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10733a(boolean z) {
        TField acVar = this.f4228o;
        byte b = 1;
        if (acVar != null) {
            if (!z) {
                b = 2;
            }
            m10768a(acVar, b);
            this.f4228o = null;
            return;
        }
        if (!z) {
            b = 2;
        }
        m10765b(b);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10746a(byte b) {
        m10765b(b);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10734a(short s) {
        m10764b(m10761c((int) s));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10744a(int i) {
        m10764b(m10761c(i));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10743a(long j) {
        m10763b(m10760c(j));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10745a(double d) {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        m10769a(Double.doubleToLongBits(d), bArr, 0);
        this.f4260g.m10689b(bArr);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10736a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m10766a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new TException("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10735a(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit() - byteBuffer.position();
        m10766a(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), limit);
    }

    /* renamed from: a */
    private void m10766a(byte[] bArr, int i, int i2) {
        m10764b(i2);
        this.f4260g.mo10688b(bArr, i, i2);
    }

    /* renamed from: a */
    public void m10770a(byte b, int i) {
        if (i <= 14) {
            m10758d(m10756e(b) | (i << 4));
            return;
        }
        m10758d(m10756e(b) | 240);
        m10764b(i);
    }

    /* renamed from: a */
    private void m10769a(long j, byte[] bArr, int i) {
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
    private long m10767a(byte[] bArr) {
        return ((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (255 & bArr[0]);
    }
}
