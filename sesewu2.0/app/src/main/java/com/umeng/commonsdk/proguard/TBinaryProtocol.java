package com.umeng.commonsdk.proguard;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.aa */
/* loaded from: classes.dex */
public class TBinaryProtocol extends TProtocol {

    /* renamed from: a */
    public static final int f4197a = -65536;

    /* renamed from: b */
    public static final int f4198b = -2147418112;

    /* renamed from: h */
    private static final TStruct f4199h = new TStruct();

    /* renamed from: c */
    public boolean f4200c;

    /* renamed from: d */
    public boolean f4201d;

    /* renamed from: e */
    public int f4202e;

    /* renamed from: f */
    public boolean f4203f;

    /* renamed from: i */
    private byte[] f4204i;

    /* renamed from: j */
    private byte[] f4205j;

    /* renamed from: k */
    private byte[] f4206k;

    /* renamed from: l */
    private byte[] f4207l;

    /* renamed from: m */
    private byte[] f4208m;

    /* renamed from: n */
    private byte[] f4209n;

    /* renamed from: o */
    private byte[] f4210o;

    /* renamed from: p */
    private byte[] f4211p;

    /* compiled from: TBinaryProtocol.java */
    /* renamed from: com.umeng.commonsdk.proguard.aa$a */
    /* loaded from: classes.dex */
    public static class C0689a implements TProtocolFactory {

        /* renamed from: a */
        public boolean f4212a;

        /* renamed from: b */
        public boolean f4213b;

        /* renamed from: c */
        public int f4214c;

        public C0689a() {
            this(false, true);
        }

        @Override // com.umeng.commonsdk.proguard.TProtocolFactory
        /* renamed from: a */
        public TProtocol mo10697a(TTransport avVar) {
            TBinaryProtocol aaVar = new TBinaryProtocol(avVar, this.f4212a, this.f4213b);
            int i = this.f4214c;
            if (i != 0) {
                aaVar.m10774c(i);
            }
            return aaVar;
        }

        public C0689a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public C0689a(boolean z, boolean z2, int i) {
            this.f4212a = false;
            this.f4213b = true;
            this.f4212a = z;
            this.f4213b = z2;
            this.f4214c = i;
        }
    }

    public TBinaryProtocol(TTransport avVar) {
        this(avVar, false, true);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: A */
    public ByteBuffer mo10750A() {
        int w = mo10711w();
        m10773d(w);
        if (this.f4260g.mo10682h() >= w) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f4260g.mo10684f(), this.f4260g.mo10683g(), w);
            this.f4260g.mo10692a(w);
            return wrap;
        }
        byte[] bArr = new byte[w];
        this.f4260g.m10685d(bArr, 0, w);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10747a() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10739a(TMessage afVar) {
        if (this.f4201d) {
            mo10744a((-2147418112) | afVar.f4254b);
            mo10736a(afVar.f4253a);
            mo10744a(afVar.f4255c);
            return;
        }
        mo10736a(afVar.f4253a);
        mo10746a(afVar.f4254b);
        mo10744a(afVar.f4255c);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10737a(TStruct amVar) {
    }

    /* renamed from: b */
    public String m10775b(int i) {
        try {
            m10773d(i);
            byte[] bArr = new byte[i];
            this.f4260g.m10685d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new TException("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: b */
    public void mo10732b() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: c */
    public void mo10731c() {
    }

    /* renamed from: c */
    public void m10774c(int i) {
        this.f4202e = i;
        this.f4203f = true;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: d */
    public void mo10730d() {
        mo10746a((byte) 0);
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
        int w = mo10711w();
        if (w < 0) {
            if (((-65536) & w) == -2147418112) {
                return new TMessage(mo10708z(), (byte) (w & NeuQuant.maxnetpos), mo10711w());
            }
            throw new TProtocolException(4, "Bad version in readMessageBegin");
        } else if (!this.f4200c) {
            return new TMessage(m10775b(w), mo10713u(), mo10711w());
        } else {
            throw new TProtocolException(4, "Missing version in readMessageBegin, old client?");
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: i */
    public void mo10725i() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: j */
    public TStruct mo10724j() {
        return f4199h;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: k */
    public void mo10723k() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: l */
    public TField mo10722l() {
        byte u = mo10713u();
        return new TField("", u, u == 0 ? (short) 0 : mo10712v());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: m */
    public void mo10721m() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: n */
    public TMap mo10720n() {
        return new TMap(mo10713u(), mo10713u(), mo10711w());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: o */
    public void mo10719o() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: p */
    public TList mo10718p() {
        return new TList(mo10713u(), mo10711w());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: q */
    public void mo10717q() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: r */
    public TSet mo10716r() {
        return new TSet(mo10713u(), mo10711w());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: s */
    public void mo10715s() {
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: t */
    public boolean mo10714t() {
        return mo10713u() == 1;
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: u */
    public byte mo10713u() {
        if (this.f4260g.mo10682h() >= 1) {
            byte b = this.f4260g.mo10684f()[this.f4260g.mo10683g()];
            this.f4260g.mo10692a(1);
            return b;
        }
        m10776a(this.f4208m, 0, 1);
        return this.f4208m[0];
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: v */
    public short mo10712v() {
        byte[] bArr = this.f4209n;
        int i = 0;
        if (this.f4260g.mo10682h() >= 2) {
            bArr = this.f4260g.mo10684f();
            i = this.f4260g.mo10683g();
            this.f4260g.mo10692a(2);
        } else {
            m10776a(this.f4209n, 0, 2);
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: w */
    public int mo10711w() {
        byte[] bArr = this.f4210o;
        int i = 0;
        if (this.f4260g.mo10682h() >= 4) {
            bArr = this.f4260g.mo10684f();
            i = this.f4260g.mo10683g();
            this.f4260g.mo10692a(4);
        } else {
            m10776a(this.f4210o, 0, 4);
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: x */
    public long mo10710x() {
        byte[] bArr = this.f4211p;
        int i = 0;
        if (this.f4260g.mo10682h() >= 8) {
            bArr = this.f4260g.mo10684f();
            i = this.f4260g.mo10683g();
            this.f4260g.mo10692a(8);
        } else {
            m10776a(this.f4211p, 0, 8);
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: y */
    public double mo10709y() {
        return Double.longBitsToDouble(mo10710x());
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: z */
    public String mo10708z() {
        int w = mo10711w();
        if (this.f4260g.mo10682h() < w) {
            return m10775b(w);
        }
        try {
            String str = new String(this.f4260g.mo10684f(), this.f4260g.mo10683g(), w, "UTF-8");
            this.f4260g.mo10692a(w);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new TException("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public TBinaryProtocol(TTransport avVar, boolean z, boolean z2) {
        super(avVar);
        this.f4200c = false;
        this.f4201d = true;
        this.f4203f = false;
        this.f4204i = new byte[1];
        this.f4205j = new byte[2];
        this.f4206k = new byte[4];
        this.f4207l = new byte[8];
        this.f4208m = new byte[1];
        this.f4209n = new byte[2];
        this.f4210o = new byte[4];
        this.f4211p = new byte[8];
        this.f4200c = z;
        this.f4201d = z2;
    }

    /* renamed from: d */
    public void m10773d(int i) {
        if (i < 0) {
            throw new TProtocolException(outline.m3595w("Negative length: ", i));
        } else if (this.f4203f) {
            int i2 = this.f4202e - i;
            this.f4202e = i2;
            if (i2 < 0) {
                throw new TProtocolException(outline.m3595w("Message length exceeded: ", i));
            }
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10742a(TField acVar) {
        mo10746a(acVar.f4246b);
        mo10734a(acVar.f4247c);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10740a(TMap aeVar) {
        mo10746a(aeVar.f4250a);
        mo10746a(aeVar.f4251b);
        mo10744a(aeVar.f4252c);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10741a(TList adVar) {
        mo10746a(adVar.f4248a);
        mo10744a(adVar.f4249b);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10738a(TSet alVar) {
        mo10746a(alVar.f4270a);
        mo10744a(alVar.f4271b);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10733a(boolean z) {
        mo10746a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10746a(byte b) {
        byte[] bArr = this.f4204i;
        bArr[0] = b;
        this.f4260g.mo10688b(bArr, 0, 1);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10734a(short s) {
        byte[] bArr = this.f4205j;
        bArr[0] = (byte) ((s >> 8) & NeuQuant.maxnetpos);
        bArr[1] = (byte) (s & 255);
        this.f4260g.mo10688b(bArr, 0, 2);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10744a(int i) {
        byte[] bArr = this.f4206k;
        bArr[0] = (byte) ((i >> 24) & NeuQuant.maxnetpos);
        bArr[1] = (byte) ((i >> 16) & NeuQuant.maxnetpos);
        bArr[2] = (byte) ((i >> 8) & NeuQuant.maxnetpos);
        bArr[3] = (byte) (i & NeuQuant.maxnetpos);
        this.f4260g.mo10688b(bArr, 0, 4);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10743a(long j) {
        byte[] bArr = this.f4207l;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f4260g.mo10688b(bArr, 0, 8);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10745a(double d) {
        mo10743a(Double.doubleToLongBits(d));
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10736a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo10744a(bytes.length);
            this.f4260g.mo10688b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new TException("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: a */
    public void mo10735a(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit() - byteBuffer.position();
        mo10744a(limit);
        this.f4260g.mo10688b(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), limit);
    }

    /* renamed from: a */
    private int m10776a(byte[] bArr, int i, int i2) {
        m10773d(i2);
        return this.f4260g.m10685d(bArr, i, i2);
    }
}
