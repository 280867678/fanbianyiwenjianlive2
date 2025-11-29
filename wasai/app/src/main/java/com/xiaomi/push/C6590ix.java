package com.xiaomi.push;

import com.tencent.imsdk.TIMImageElem;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.xiaomi.push.ix */
/* loaded from: classes2.dex */
public class C6590ix extends AbstractC6599jb {

    /* renamed from: a */
    private static final C6604jg f25685a = new C6604jg();

    /* renamed from: a */
    protected int f25686a;

    /* renamed from: a */
    protected boolean f25687a;

    /* renamed from: b */
    protected boolean f25689b;

    /* renamed from: c */
    protected boolean f25691c = false;

    /* renamed from: a */
    private byte[] f25688a = new byte[1];

    /* renamed from: b */
    private byte[] f25690b = new byte[2];

    /* renamed from: c */
    private byte[] f25692c = new byte[4];

    /* renamed from: d */
    private byte[] f25693d = new byte[8];

    /* renamed from: e */
    private byte[] f25694e = new byte[1];

    /* renamed from: f */
    private byte[] f25695f = new byte[2];

    /* renamed from: g */
    private byte[] f25696g = new byte[4];

    /* renamed from: h */
    private byte[] f25697h = new byte[8];

    /* renamed from: com.xiaomi.push.ix$a */
    /* loaded from: classes2.dex */
    public static class C6591a implements AbstractC6601jd {

        /* renamed from: a */
        protected int f25698a;

        /* renamed from: a */
        protected boolean f25699a;

        /* renamed from: b */
        protected boolean f25700b;

        public C6591a() {
            this(false, true);
        }

        public C6591a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public C6591a(boolean z, boolean z2, int i) {
            this.f25699a = false;
            this.f25700b = true;
            this.f25699a = z;
            this.f25700b = z2;
            this.f25698a = i;
        }

        @Override // com.xiaomi.push.AbstractC6601jd
        /* renamed from: a */
        public AbstractC6599jb mo948a(AbstractC6610jl jlVar) {
            C6590ix ixVar = new C6590ix(jlVar, this.f25699a, this.f25700b);
            int i = this.f25698a;
            if (i != 0) {
                ixVar.m991b(i);
            }
            return ixVar;
        }
    }

    public C6590ix(AbstractC6610jl jlVar, boolean z, boolean z2) {
        super(jlVar);
        this.f25687a = false;
        this.f25689b = true;
        this.f25687a = z;
        this.f25689b = z2;
    }

    /* renamed from: a */
    private int m992a(byte[] bArr, int i, int i2) {
        m990c(i2);
        return this.f25714a.mo939b(bArr, i, i2);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public byte mo26354a() {
        if (this.f25714a.mo940b() >= 1) {
            byte b = this.f25714a.m944a()[this.f25714a.mo26358a()];
            this.f25714a.mo943a(1);
            return b;
        }
        m992a(this.f25694e, 0, 1);
        return this.f25694e[0];
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public double mo26354a() {
        return Double.longBitsToDouble(mo26354a());
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public int mo26354a() {
        byte[] bArr = this.f25696g;
        int i = 0;
        if (this.f25714a.mo940b() >= 4) {
            bArr = this.f25714a.m944a();
            i = this.f25714a.mo26358a();
            this.f25714a.mo943a(4);
        } else {
            m992a(this.f25696g, 0, 4);
        }
        return (bArr[i + 3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | ((bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 24) | ((bArr[i + 1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((bArr[i + 2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public long mo26354a() {
        byte[] bArr = this.f25697h;
        int i = 0;
        if (this.f25714a.mo940b() >= 8) {
            bArr = this.f25714a.m944a();
            i = this.f25714a.mo26358a();
            this.f25714a.mo943a(8);
        } else {
            m992a(this.f25697h, 0, 8);
        }
        return (bArr[i + 7] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | ((bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 56) | ((bArr[i + 1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 48) | ((bArr[i + 2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 40) | ((bArr[i + 3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 32) | ((bArr[i + 4] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 24) | ((bArr[i + 5] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((bArr[i + 6] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public C6592iy mo26354a() {
        byte a = mo26354a();
        return new C6592iy("", a, a == 0 ? (short) 0 : mo26354a());
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public C6593iz mo26354a() {
        return new C6593iz(mo26354a(), mo26354a());
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public C6598ja mo26354a() {
        return new C6598ja(mo26354a(), mo26354a(), mo26354a());
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public C6603jf mo26354a() {
        return new C6603jf(mo26354a(), mo26354a());
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public C6604jg mo26354a() {
        return f25685a;
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public String mo26354a() {
        int a = mo26354a();
        if (this.f25714a.mo940b() < a) {
            return mo26351a(a);
        }
        try {
            String str = new String(this.f25714a.m944a(), this.f25714a.mo26358a(), a, "UTF-8");
            this.f25714a.mo943a(a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C6588iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public String mo26351a(int i) {
        try {
            m990c(i);
            byte[] bArr = new byte[i];
            this.f25714a.mo939b(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C6588iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public ByteBuffer mo26354a() {
        int a = mo26354a();
        m990c(a);
        if (this.f25714a.mo940b() >= a) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f25714a.m944a(), this.f25714a.mo26358a(), a);
            this.f25714a.mo943a(a);
            return wrap;
        }
        byte[] bArr = new byte[a];
        this.f25714a.mo939b(bArr, 0, a);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public short mo26354a() {
        byte[] bArr = this.f25695f;
        int i = 0;
        if (this.f25714a.mo940b() >= 2) {
            bArr = this.f25714a.m944a();
            i = this.f25714a.mo26358a();
            this.f25714a.mo943a(2);
        } else {
            m992a(this.f25695f, 0, 2);
        }
        return (short) ((bArr[i + 1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | ((bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8));
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo26354a() {
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo972a(byte b) {
        this.f25688a[0] = b;
        this.f25714a.m941a(this.f25688a, 0, 1);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public void mo26351a(int i) {
        byte[] bArr = this.f25692c;
        bArr[0] = (byte) ((i >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        bArr[1] = (byte) ((i >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        bArr[2] = (byte) ((i >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        bArr[3] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        this.f25714a.m941a(this.f25692c, 0, 4);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo970a(long j) {
        byte[] bArr = this.f25693d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f25714a.m941a(this.f25693d, 0, 8);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo969a(C6592iy iyVar) {
        mo972a(iyVar.f25701a);
        mo963a(iyVar.f25703a);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo968a(C6593iz izVar) {
        mo972a(izVar.f25704a);
        mo26351a(izVar.f25705a);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo967a(C6598ja jaVar) {
        mo972a(jaVar.f25711a);
        mo972a(jaVar.f25713b);
        mo26351a(jaVar.f25712a);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo966a(C6604jg jgVar) {
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo965a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo26351a(bytes.length);
            this.f25714a.m941a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C6588iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo964a(ByteBuffer byteBuffer) {
        int limit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo26351a(limit);
        this.f25714a.m941a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo963a(short s) {
        byte[] bArr = this.f25690b;
        bArr[0] = (byte) ((s >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        bArr[1] = (byte) (s & 255);
        this.f25714a.m941a(this.f25690b, 0, 2);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public void mo962a(boolean z) {
        mo972a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26354a() {
        return mo26354a() == 1;
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: b */
    public void mo961b() {
    }

    /* renamed from: b */
    public void m991b(int i) {
        this.f25686a = i;
        this.f25691c = true;
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: c */
    public void mo960c() {
        mo972a((byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m990c(int i) {
        if (i < 0) {
            throw new C6588iv("Negative length: " + i);
        } else if (this.f25691c) {
            this.f25686a -= i;
            if (this.f25686a < 0) {
                throw new C6588iv("Message length exceeded: " + i);
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: d */
    public void mo959d() {
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: e */
    public void mo958e() {
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: f */
    public void mo957f() {
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: g */
    public void mo956g() {
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: h */
    public void mo955h() {
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: i */
    public void mo954i() {
    }

    @Override // com.xiaomi.push.AbstractC6599jb
    /* renamed from: j */
    public void mo953j() {
    }
}
