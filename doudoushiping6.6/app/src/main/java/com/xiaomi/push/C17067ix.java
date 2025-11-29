package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.push.ix */
/* loaded from: classes3.dex */
public class C17067ix extends AbstractC17015gz {

    /* renamed from: f */
    private static final C17019hc f54385f = new C17019hc();

    /* renamed from: a */
    protected boolean f54386a;

    /* renamed from: b */
    protected boolean f54387b;

    /* renamed from: c */
    protected int f54388c;

    /* renamed from: d */
    protected boolean f54389d = false;

    /* renamed from: g */
    private byte[] f54390g = new byte[1];

    /* renamed from: h */
    private byte[] f54391h = new byte[2];

    /* renamed from: i */
    private byte[] f54392i = new byte[4];

    /* renamed from: j */
    private byte[] f54393j = new byte[8];

    /* renamed from: k */
    private byte[] f54394k = new byte[1];

    /* renamed from: l */
    private byte[] f54395l = new byte[2];

    /* renamed from: m */
    private byte[] f54396m = new byte[4];

    /* renamed from: n */
    private byte[] f54397n = new byte[8];

    /* renamed from: com.xiaomi.push.ix$a */
    /* loaded from: classes3.dex */
    public static class C17068a implements AbstractC17075jd {

        /* renamed from: a */
        protected int f54398a;

        /* renamed from: a */
        protected boolean f54399a;

        /* renamed from: b */
        protected boolean f54400b;

        public C17068a() {
            this(false, true);
        }

        public C17068a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public C17068a(boolean z, boolean z2, int i) {
            this.f54399a = false;
            this.f54400b = true;
            this.f54399a = z;
            this.f54400b = z2;
            this.f54398a = i;
        }

        @Override // com.xiaomi.push.AbstractC17075jd
        /* renamed from: a */
        public AbstractC17015gz mo19629a(AbstractC17061ir irVar) {
            C17067ix ixVar = new C17067ix(irVar, this.f54399a, this.f54400b);
            int i = this.f54398a;
            if (i != 0) {
                ixVar.m19676c(i);
            }
            return ixVar;
        }
    }

    public C17067ix(AbstractC17061ir irVar, boolean z, boolean z2) {
        super(irVar);
        this.f54386a = false;
        this.f54387b = true;
        this.f54386a = z;
        this.f54387b = z2;
    }

    /* renamed from: a */
    private int m19680a(byte[] bArr, int i, int i2) {
        m19674d(i2);
        return this.f53539e.m19712d(bArr, i, i2);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19692a() {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19691a(byte b) {
        this.f54390g[0] = b;
        this.f53539e.mo19714b(this.f54390g, 0, 1);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19690a(int i) {
        byte[] bArr = this.f54392i;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.f53539e.mo19714b(this.f54392i, 0, 4);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19689a(long j) {
        byte[] bArr = this.f54393j;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f53539e.mo19714b(this.f54393j, 0, 8);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19688a(C17008gv gvVar) {
        mo19691a(gvVar.f53527b);
        mo19682a(gvVar.f53528c);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19687a(C17009gw gwVar) {
        mo19691a(gwVar.f53529a);
        mo19690a(gwVar.f53530b);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19686a(C17014gy gyVar) {
        mo19691a(gyVar.f53536a);
        mo19691a(gyVar.f53537b);
        mo19690a(gyVar.f53538c);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19685a(C17019hc hcVar) {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19684a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo19690a(bytes.length);
            this.f53539e.mo19714b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C17065iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19683a(ByteBuffer byteBuffer) {
        int limit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo19690a(limit);
        this.f53539e.mo19714b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19682a(short s) {
        byte[] bArr = this.f54391h;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.f53539e.mo19714b(this.f54391h, 0, 2);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: a */
    public void mo19681a(boolean z) {
        mo19691a(z ? (byte) 1 : (byte) 0);
    }

    /* renamed from: b */
    public String m19678b(int i) {
        try {
            m19674d(i);
            byte[] bArr = new byte[i];
            this.f53539e.m19712d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C17065iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: b */
    public void mo19679b() {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: c */
    public void mo19677c() {
        mo19691a((byte) 0);
    }

    /* renamed from: c */
    public void m19676c(int i) {
        this.f54388c = i;
        this.f54389d = true;
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: d */
    public void mo19675d() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m19674d(int i) {
        if (i < 0) {
            throw new C17065iv("Negative length: " + i);
        } else if (this.f54389d) {
            this.f54388c -= i;
            if (this.f54388c < 0) {
                throw new C17065iv("Message length exceeded: " + i);
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: e */
    public void mo19673e() {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: f */
    public C17019hc mo19672f() {
        return f54385f;
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: g */
    public void mo19671g() {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: h */
    public C17008gv mo19670h() {
        byte q = mo19664q();
        return new C17008gv("", q, q == 0 ? (short) 0 : mo19663r());
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: i */
    public void mo19669i() {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: j */
    public C17014gy mo19634j() {
        return new C17014gy(mo19664q(), mo19664q(), mo19662s());
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: k */
    public void mo19668k() {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: l */
    public C17009gw mo19633l() {
        return new C17009gw(mo19664q(), mo19662s());
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: m */
    public void mo19667m() {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: n */
    public C17018hb mo19632n() {
        return new C17018hb(mo19664q(), mo19662s());
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: o */
    public void mo19666o() {
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: p */
    public boolean mo19665p() {
        return mo19664q() == 1;
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: q */
    public byte mo19664q() {
        if (this.f53539e.mo19713c() >= 1) {
            byte b = this.f53539e.mo19718a()[this.f53539e.mo19715b()];
            this.f53539e.mo19717a(1);
            return b;
        }
        m19680a(this.f54394k, 0, 1);
        return this.f54394k[0];
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: r */
    public short mo19663r() {
        byte[] bArr = this.f54395l;
        int i = 0;
        if (this.f53539e.mo19713c() >= 2) {
            bArr = this.f53539e.mo19718a();
            i = this.f53539e.mo19715b();
            this.f53539e.mo19717a(2);
        } else {
            m19680a(this.f54395l, 0, 2);
        }
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: s */
    public int mo19662s() {
        byte[] bArr = this.f54396m;
        int i = 0;
        if (this.f53539e.mo19713c() >= 4) {
            bArr = this.f53539e.mo19718a();
            i = this.f53539e.mo19715b();
            this.f53539e.mo19717a(4);
        } else {
            m19680a(this.f54396m, 0, 4);
        }
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: t */
    public long mo19661t() {
        byte[] bArr = this.f54397n;
        int i = 0;
        if (this.f53539e.mo19713c() >= 8) {
            bArr = this.f53539e.mo19718a();
            i = this.f53539e.mo19715b();
            this.f53539e.mo19717a(8);
        } else {
            m19680a(this.f54397n, 0, 8);
        }
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: u */
    public double mo19660u() {
        return Double.longBitsToDouble(mo19661t());
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: v */
    public String mo19631v() {
        int s = mo19662s();
        if (this.f53539e.mo19713c() < s) {
            return m19678b(s);
        }
        try {
            String str = new String(this.f53539e.mo19718a(), this.f53539e.mo19715b(), s, "UTF-8");
            this.f53539e.mo19717a(s);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C17065iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC17015gz
    /* renamed from: w */
    public ByteBuffer mo19630w() {
        int s = mo19662s();
        m19674d(s);
        if (this.f53539e.mo19713c() >= s) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f53539e.mo19718a(), this.f53539e.mo19715b(), s);
            this.f53539e.mo19717a(s);
            return wrap;
        }
        byte[] bArr = new byte[s];
        this.f53539e.m19712d(bArr, 0, s);
        return ByteBuffer.wrap(bArr);
    }
}
