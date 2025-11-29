package d.l.c;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.heytap.mcssdk.n.d;
import java.io.InputStream;
import java.util.Vector;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f10067a;

    /* renamed from: b  reason: collision with root package name */
    private int f10068b;

    /* renamed from: c  reason: collision with root package name */
    private int f10069c;

    /* renamed from: d  reason: collision with root package name */
    private int f10070d;

    /* renamed from: e  reason: collision with root package name */
    private final InputStream f10071e;

    /* renamed from: f  reason: collision with root package name */
    private int f10072f;

    /* renamed from: g  reason: collision with root package name */
    private int f10073g;

    /* renamed from: h  reason: collision with root package name */
    private int f10074h;

    /* renamed from: i  reason: collision with root package name */
    private int f10075i;

    /* renamed from: j  reason: collision with root package name */
    private int f10076j;

    /* renamed from: k  reason: collision with root package name */
    private int f10077k;

    private b0(InputStream inputStream) {
        this.f10074h = Integer.MAX_VALUE;
        this.f10076j = 64;
        this.f10077k = 67108864;
        this.f10067a = new byte[d.MESSAGE_BASE];
        this.f10068b = 0;
        this.f10070d = 0;
        this.f10071e = inputStream;
    }

    private b0(byte[] bArr, int i2, int i3) {
        this.f10074h = Integer.MAX_VALUE;
        this.f10076j = 64;
        this.f10077k = 67108864;
        this.f10067a = bArr;
        this.f10068b = i3 + i2;
        this.f10070d = i2;
        this.f10071e = null;
    }

    public static b0 a(InputStream inputStream) {
        return new b0(inputStream);
    }

    public static b0 a(byte[] bArr, int i2, int i3) {
        return new b0(bArr, i2, i3);
    }

    private boolean a(boolean z) {
        int i2 = this.f10070d;
        int i3 = this.f10068b;
        if (i2 >= i3) {
            int i4 = this.f10073g;
            if (i4 + i3 != this.f10074h) {
                this.f10073g = i4 + i3;
                this.f10070d = 0;
                InputStream inputStream = this.f10071e;
                this.f10068b = inputStream == null ? -1 : inputStream.read(this.f10067a);
                int i5 = this.f10068b;
                if (i5 == 0 || i5 < -1) {
                    throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.f10068b + "\nThe InputStream implementation is buggy.");
                } else if (i5 == -1) {
                    this.f10068b = 0;
                    if (!z) {
                        return false;
                    }
                    throw d2.a();
                } else {
                    b();
                    int i6 = this.f10073g + this.f10068b + this.f10069c;
                    if (i6 <= this.f10077k && i6 >= 0) {
                        return true;
                    }
                    throw d2.h();
                }
            } else if (!z) {
                return false;
            } else {
                throw d2.a();
            }
        } else {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
    }

    private void b() {
        this.f10068b += this.f10069c;
        int i2 = this.f10073g;
        int i3 = this.f10068b;
        int i4 = i2 + i3;
        int i5 = this.f10074h;
        if (i4 > i5) {
            this.f10069c = i4 - i5;
            this.f10068b = i3 - this.f10069c;
            return;
        }
        this.f10069c = 0;
    }

    public byte a() {
        if (this.f10070d == this.f10068b) {
            a(true);
        }
        byte[] bArr = this.f10067a;
        int i2 = this.f10070d;
        this.f10070d = i2 + 1;
        return bArr[i2];
    }

    /* renamed from: a  reason: collision with other method in class */
    public int m5619a() {
        if (m5630b()) {
            this.f10072f = 0;
            return 0;
        }
        this.f10072f = d();
        int i2 = this.f10072f;
        if (i2 != 0) {
            return i2;
        }
        throw d2.d();
    }

    public int a(int i2) {
        if (i2 >= 0) {
            int i3 = i2 + this.f10073g + this.f10070d;
            int i4 = this.f10074h;
            if (i3 <= i4) {
                this.f10074h = i3;
                b();
                return i4;
            }
            throw d2.a();
        }
        throw d2.b();
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m5620a() {
        return m5631c();
    }

    /* renamed from: a  reason: collision with other method in class */
    public a m5621a() {
        int d2 = d();
        int i2 = this.f10068b;
        int i3 = this.f10070d;
        if (d2 > i2 - i3 || d2 <= 0) {
            return a.a(m5627a(d2));
        }
        a a2 = a.a(this.f10067a, i3, d2);
        this.f10070d += d2;
        return a2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5622a() {
        int d2 = d();
        int i2 = this.f10068b;
        int i3 = this.f10070d;
        if (d2 > i2 - i3 || d2 <= 0) {
            return new String(m5627a(d2), "UTF-8");
        }
        String str = new String(this.f10067a, i3, d2, "UTF-8");
        this.f10070d += d2;
        return str;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5623a() {
        int a2;
        do {
            a2 = m5619a();
            if (a2 == 0) {
                return;
            }
        } while (m5626a(a2));
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5624a(int i2) {
        if (this.f10072f != i2) {
            throw d2.e();
        }
    }

    public void a(e3 e3Var) {
        int d2 = d();
        if (this.f10075i < this.f10076j) {
            int a2 = a(d2);
            this.f10075i++;
            e3Var.a(this);
            m5624a(0);
            this.f10075i--;
            b(a2);
            return;
        }
        throw d2.g();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5625a() {
        return d() != 0;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5626a(int i2) {
        int a2 = f4.a(i2);
        if (a2 == 0) {
            m5628b();
            return true;
        } else if (a2 == 1) {
            m5632d();
            return true;
        } else if (a2 == 2) {
            c(d());
            return true;
        } else if (a2 == 3) {
            m5623a();
            m5624a(f4.a(f4.b(i2), 4));
            return true;
        } else if (a2 == 4) {
            return false;
        } else {
            if (a2 == 5) {
                e();
                return true;
            }
            throw d2.f();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m5627a(int i2) {
        if (i2 >= 0) {
            int i3 = this.f10073g;
            int i4 = this.f10070d;
            int i5 = i3 + i4 + i2;
            int i6 = this.f10074h;
            if (i5 <= i6) {
                int i7 = this.f10068b;
                if (i2 <= i7 - i4) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f10067a, i4, bArr, 0, i2);
                    this.f10070d += i2;
                    return bArr;
                } else if (i2 < 4096) {
                    byte[] bArr2 = new byte[i2];
                    int i8 = i7 - i4;
                    System.arraycopy(this.f10067a, i4, bArr2, 0, i8);
                    this.f10070d = this.f10068b;
                    while (true) {
                        a(true);
                        int i9 = i2 - i8;
                        int i10 = this.f10068b;
                        if (i9 > i10) {
                            System.arraycopy(this.f10067a, 0, bArr2, i8, i10);
                            int i11 = this.f10068b;
                            i8 += i11;
                            this.f10070d = i11;
                        } else {
                            System.arraycopy(this.f10067a, 0, bArr2, i8, i9);
                            this.f10070d = i9;
                            return bArr2;
                        }
                    }
                } else {
                    this.f10073g = i3 + i7;
                    this.f10070d = 0;
                    this.f10068b = 0;
                    int i12 = i7 - i4;
                    int i13 = i2 - i12;
                    Vector vector = new Vector();
                    while (i13 > 0) {
                        byte[] bArr3 = new byte[Math.min(i13, (int) d.MESSAGE_BASE)];
                        int i14 = 0;
                        while (i14 < bArr3.length) {
                            InputStream inputStream = this.f10071e;
                            int read = inputStream == null ? -1 : inputStream.read(bArr3, i14, bArr3.length - i14);
                            if (read != -1) {
                                this.f10073g += read;
                                i14 += read;
                            } else {
                                throw d2.a();
                            }
                        }
                        i13 -= bArr3.length;
                        vector.addElement(bArr3);
                    }
                    byte[] bArr4 = new byte[i2];
                    System.arraycopy(this.f10067a, i4, bArr4, 0, i12);
                    for (int i15 = 0; i15 < vector.size(); i15++) {
                        byte[] bArr5 = (byte[]) vector.elementAt(i15);
                        System.arraycopy(bArr5, 0, bArr4, i12, bArr5.length);
                        i12 += bArr5.length;
                    }
                    return bArr4;
                }
            } else {
                c((i6 - i3) - i4);
                throw d2.a();
            }
        } else {
            throw d2.b();
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public int m5628b() {
        return d();
    }

    /* renamed from: b  reason: collision with other method in class */
    public long m5629b() {
        return m5631c();
    }

    public void b(int i2) {
        this.f10074h = i2;
        b();
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5630b() {
        return this.f10070d == this.f10068b && !a(false);
    }

    public int c() {
        return d();
    }

    /* renamed from: c  reason: collision with other method in class */
    public long m5631c() {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte a2 = a();
            j2 |= (a2 & Byte.MAX_VALUE) << i2;
            if ((a2 & 128) == 0) {
                return j2;
            }
        }
        throw d2.c();
    }

    public void c(int i2) {
        if (i2 >= 0) {
            int i3 = this.f10073g;
            int i4 = this.f10070d;
            int i5 = i3 + i4 + i2;
            int i6 = this.f10074h;
            if (i5 <= i6) {
                int i7 = this.f10068b;
                if (i2 <= i7 - i4) {
                    this.f10070d = i4 + i2;
                    return;
                }
                int i8 = i7 - i4;
                this.f10073g = i3 + i7;
                this.f10070d = 0;
                this.f10068b = 0;
                while (i8 < i2) {
                    InputStream inputStream = this.f10071e;
                    int skip = inputStream == null ? -1 : (int) inputStream.skip(i2 - i8);
                    if (skip > 0) {
                        i8 += skip;
                        this.f10073g += skip;
                    } else {
                        throw d2.a();
                    }
                }
                return;
            }
            c((i6 - i3) - i4);
            throw d2.a();
        }
        throw d2.b();
    }

    public int d() {
        int i2;
        byte a2 = a();
        if (a2 >= 0) {
            return a2;
        }
        int i3 = a2 & Byte.MAX_VALUE;
        byte a3 = a();
        if (a3 >= 0) {
            i2 = a3 << 7;
        } else {
            i3 |= (a3 & Byte.MAX_VALUE) << 7;
            byte a4 = a();
            if (a4 >= 0) {
                i2 = a4 << 14;
            } else {
                i3 |= (a4 & Byte.MAX_VALUE) << 14;
                byte a5 = a();
                if (a5 >= 0) {
                    i2 = a5 << 21;
                } else {
                    int i4 = i3 | ((a5 & Byte.MAX_VALUE) << 21);
                    byte a6 = a();
                    int i5 = i4 | (a6 << 28);
                    if (a6 >= 0) {
                        return i5;
                    }
                    for (int i6 = 0; i6 < 5; i6++) {
                        if (a() >= 0) {
                            return i5;
                        }
                    }
                    throw d2.c();
                }
            }
        }
        return i3 | i2;
    }

    /* renamed from: d  reason: collision with other method in class */
    public long m5632d() {
        byte a2 = a();
        byte a3 = a();
        return ((a3 & 255) << 8) | (a2 & 255) | ((a() & 255) << 16) | ((a() & 255) << 24) | ((a() & 255) << 32) | ((a() & 255) << 40) | ((a() & 255) << 48) | ((a() & 255) << 56);
    }

    public int e() {
        return (a() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | ((a() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | ((a() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16) | ((a() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 24);
    }
}
