package d.l.c;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class h8 extends m8 {
    private static final r8 n = new r8();

    /* renamed from: b  reason: collision with root package name */
    protected boolean f10310b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f10311c;

    /* renamed from: d  reason: collision with root package name */
    protected int f10312d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f10313e = false;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f10314f = new byte[1];

    /* renamed from: g  reason: collision with root package name */
    private byte[] f10315g = new byte[2];

    /* renamed from: h  reason: collision with root package name */
    private byte[] f10316h = new byte[4];

    /* renamed from: i  reason: collision with root package name */
    private byte[] f10317i = new byte[8];

    /* renamed from: j  reason: collision with root package name */
    private byte[] f10318j = new byte[1];

    /* renamed from: k  reason: collision with root package name */
    private byte[] f10319k = new byte[2];
    private byte[] l = new byte[4];
    private byte[] m = new byte[8];

    /* loaded from: classes.dex */
    public static class a implements o8 {

        /* renamed from: a  reason: collision with root package name */
        protected boolean f10320a;

        /* renamed from: b  reason: collision with root package name */
        protected boolean f10321b;

        /* renamed from: c  reason: collision with root package name */
        protected int f10322c;

        public a() {
            this(false, true);
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i2) {
            this.f10320a = false;
            this.f10321b = true;
            this.f10320a = z;
            this.f10321b = z2;
            this.f10322c = i2;
        }

        @Override // d.l.c.o8
        public m8 a(w8 w8Var) {
            h8 h8Var = new h8(w8Var, this.f10320a, this.f10321b);
            int i2 = this.f10322c;
            if (i2 != 0) {
                h8Var.b(i2);
            }
            return h8Var;
        }
    }

    public h8(w8 w8Var, boolean z, boolean z2) {
        super(w8Var);
        this.f10310b = false;
        this.f10311c = true;
        this.f10310b = z;
        this.f10311c = z2;
    }

    private int a(byte[] bArr, int i2, int i3) {
        c(i3);
        return this.f10649a.b(bArr, i2, i3);
    }

    @Override // d.l.c.m8
    /* renamed from: a */
    public byte mo5928a() {
        if (this.f10649a.b() >= 1) {
            byte b2 = this.f10649a.a()[this.f10649a.mo5960a()];
            this.f10649a.a(1);
            return b2;
        }
        a(this.f10318j, 0, 1);
        return this.f10318j[0];
    }

    @Override // d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public double mo5928a() {
        return Double.longBitsToDouble(mo5928a());
    }

    @Override // d.l.c.m8
    /* renamed from: a */
    public int mo5928a() {
        byte[] bArr = this.l;
        int i2 = 0;
        if (this.f10649a.b() >= 4) {
            bArr = this.f10649a.a();
            i2 = this.f10649a.mo5960a();
            this.f10649a.a(4);
        } else {
            a(this.l, 0, 4);
        }
        return (bArr[i2 + 3] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | ((bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 24) | ((bArr[i2 + 1] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16) | ((bArr[i2 + 2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8);
    }

    @Override // d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public long mo5928a() {
        byte[] bArr = this.m;
        int i2 = 0;
        if (this.f10649a.b() >= 8) {
            bArr = this.f10649a.a();
            i2 = this.f10649a.mo5960a();
            this.f10649a.a(8);
        } else {
            a(this.m, 0, 8);
        }
        return (bArr[i2 + 7] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | ((bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 56) | ((bArr[i2 + 1] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 48) | ((bArr[i2 + 2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 40) | ((bArr[i2 + 3] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 32) | ((bArr[i2 + 4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 24) | ((bArr[i2 + 5] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16) | ((bArr[i2 + 6] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8);
    }

    @Override // d.l.c.m8
    /* renamed from: a */
    public i8 mo5928a() {
        byte a2 = mo5928a();
        return new i8("", a2, a2 == 0 ? (short) 0 : mo5928a());
    }

    @Override // d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public k8 mo5928a() {
        return new k8(mo5928a(), mo5928a());
    }

    @Override // d.l.c.m8
    /* renamed from: a */
    public l8 mo5928a() {
        return new l8(mo5928a(), mo5928a(), mo5928a());
    }

    @Override // d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public q8 mo5928a() {
        return new q8(mo5928a(), mo5928a());
    }

    @Override // d.l.c.m8
    /* renamed from: a */
    public r8 mo5928a() {
        return n;
    }

    @Override // d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public String mo5928a() {
        int a2 = mo5928a();
        if (this.f10649a.b() < a2) {
            return mo5728a(a2);
        }
        try {
            String str = new String(this.f10649a.a(), this.f10649a.mo5960a(), a2, "UTF-8");
            this.f10649a.a(a2);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new f8("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // d.l.c.m8
    /* renamed from: a */
    public String mo5728a(int i2) {
        try {
            c(i2);
            byte[] bArr = new byte[i2];
            this.f10649a.b(bArr, 0, i2);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new f8("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // d.l.c.m8
    /* renamed from: a */
    public ByteBuffer mo5928a() {
        int a2 = mo5928a();
        c(a2);
        if (this.f10649a.b() >= a2) {
            ByteBuffer wrap = ByteBuffer.wrap(this.f10649a.a(), this.f10649a.mo5960a(), a2);
            this.f10649a.a(a2);
            return wrap;
        }
        byte[] bArr = new byte[a2];
        this.f10649a.b(bArr, 0, a2);
        return ByteBuffer.wrap(bArr);
    }

    @Override // d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public short mo5928a() {
        byte[] bArr = this.f10319k;
        int i2 = 0;
        if (this.f10649a.b() >= 2) {
            bArr = this.f10649a.a();
            i2 = this.f10649a.mo5960a();
            this.f10649a.a(2);
        } else {
            a(this.f10319k, 0, 2);
        }
        return (short) ((bArr[i2 + 1] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | ((bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8));
    }

    @Override // d.l.c.m8
    /* renamed from: a */
    public void mo5928a() {
    }

    @Override // d.l.c.m8
    public void a(byte b2) {
        byte[] bArr = this.f10314f;
        bArr[0] = b2;
        this.f10649a.a(bArr, 0, 1);
    }

    @Override // d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public void mo5728a(int i2) {
        byte[] bArr = this.f10316h;
        bArr[0] = (byte) ((i2 >> 24) & ISdkLite.REGION_UNSET);
        bArr[1] = (byte) ((i2 >> 16) & ISdkLite.REGION_UNSET);
        bArr[2] = (byte) ((i2 >> 8) & ISdkLite.REGION_UNSET);
        bArr[3] = (byte) (i2 & ISdkLite.REGION_UNSET);
        this.f10649a.a(bArr, 0, 4);
    }

    @Override // d.l.c.m8
    public void a(long j2) {
        byte[] bArr = this.f10317i;
        bArr[0] = (byte) ((j2 >> 56) & 255);
        bArr[1] = (byte) ((j2 >> 48) & 255);
        bArr[2] = (byte) ((j2 >> 40) & 255);
        bArr[3] = (byte) ((j2 >> 32) & 255);
        bArr[4] = (byte) ((j2 >> 24) & 255);
        bArr[5] = (byte) ((j2 >> 16) & 255);
        bArr[6] = (byte) ((j2 >> 8) & 255);
        bArr[7] = (byte) (j2 & 255);
        this.f10649a.a(bArr, 0, 8);
    }

    @Override // d.l.c.m8
    public void a(i8 i8Var) {
        a(i8Var.f10369b);
        a(i8Var.f10370c);
    }

    @Override // d.l.c.m8
    public void a(k8 k8Var) {
        a(k8Var.f10549a);
        mo5728a(k8Var.f10550b);
    }

    @Override // d.l.c.m8
    public void a(l8 l8Var) {
        a(l8Var.f10581a);
        a(l8Var.f10582b);
        mo5728a(l8Var.f10583c);
    }

    @Override // d.l.c.m8
    public void a(r8 r8Var) {
    }

    @Override // d.l.c.m8
    public void a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo5728a(bytes.length);
            this.f10649a.a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new f8("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // d.l.c.m8
    public void a(ByteBuffer byteBuffer) {
        int limit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo5728a(limit);
        this.f10649a.a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    @Override // d.l.c.m8
    public void a(short s) {
        byte[] bArr = this.f10315g;
        bArr[0] = (byte) ((s >> 8) & ISdkLite.REGION_UNSET);
        bArr[1] = (byte) (s & 255);
        this.f10649a.a(bArr, 0, 2);
    }

    @Override // d.l.c.m8
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo5928a() {
        return mo5928a() == 1;
    }

    @Override // d.l.c.m8
    public void b() {
    }

    public void b(int i2) {
        this.f10312d = i2;
        this.f10313e = true;
    }

    @Override // d.l.c.m8
    public void c() {
        a((byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(int i2) {
        if (i2 < 0) {
            throw new f8("Negative length: " + i2);
        } else if (this.f10313e) {
            this.f10312d -= i2;
            if (this.f10312d < 0) {
                throw new f8("Message length exceeded: " + i2);
            }
        }
    }

    @Override // d.l.c.m8
    public void d() {
    }

    @Override // d.l.c.m8
    public void e() {
    }

    @Override // d.l.c.m8
    public void f() {
    }

    @Override // d.l.c.m8
    public void g() {
    }

    @Override // d.l.c.m8
    public void h() {
    }

    @Override // d.l.c.m8
    public void i() {
    }

    @Override // d.l.c.m8
    public void j() {
    }
}
