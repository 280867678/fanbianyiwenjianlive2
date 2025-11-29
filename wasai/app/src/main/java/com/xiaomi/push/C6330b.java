package com.xiaomi.push;

import com.zhihu.matisse.filter.Filter;
import java.io.InputStream;
import java.util.Vector;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.xiaomi.push.b */
/* loaded from: classes2.dex */
public final class C6330b {

    /* renamed from: a */
    private int f24065a;

    /* renamed from: a */
    private final InputStream f24066a;

    /* renamed from: a */
    private final byte[] f24067a;

    /* renamed from: b */
    private int f24068b;

    /* renamed from: c */
    private int f24069c;

    /* renamed from: d */
    private int f24070d;

    /* renamed from: e */
    private int f24071e;

    /* renamed from: f */
    private int f24072f;

    /* renamed from: g */
    private int f24073g;

    /* renamed from: h */
    private int f24074h;

    /* renamed from: i */
    private int f24075i;

    private C6330b(InputStream inputStream) {
        this.f24072f = Filter.MAX;
        this.f24074h = 64;
        this.f24075i = NTLMConstants.FLAG_UNIDENTIFIED_9;
        this.f24067a = new byte[4096];
        this.f24065a = 0;
        this.f24069c = 0;
        this.f24066a = inputStream;
    }

    private C6330b(byte[] bArr, int i, int i2) {
        this.f24072f = Filter.MAX;
        this.f24074h = 64;
        this.f24075i = NTLMConstants.FLAG_UNIDENTIFIED_9;
        this.f24067a = bArr;
        this.f24065a = i2 + i;
        this.f24069c = i;
        this.f24066a = null;
    }

    /* renamed from: a */
    public static C6330b m2601a(InputStream inputStream) {
        return new C6330b(inputStream);
    }

    /* renamed from: a */
    public static C6330b m2599a(byte[] bArr, int i, int i2) {
        return new C6330b(bArr, i, i2);
    }

    /* renamed from: a */
    private boolean m2600a(boolean z) {
        int i = this.f24069c;
        int i2 = this.f24065a;
        if (i >= i2) {
            int i3 = this.f24071e;
            if (i3 + i2 != this.f24072f) {
                this.f24071e = i3 + i2;
                this.f24069c = 0;
                InputStream inputStream = this.f24066a;
                this.f24065a = inputStream == null ? -1 : inputStream.read(this.f24067a);
                int i4 = this.f24065a;
                if (i4 == 0 || i4 < -1) {
                    throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.f24065a + "\nThe InputStream implementation is buggy.");
                } else if (i4 == -1) {
                    this.f24065a = 0;
                    if (!z) {
                        return false;
                    }
                    throw C6397d.m2309a();
                } else {
                    m2596b();
                    int i5 = this.f24071e + this.f24065a + this.f24068b;
                    if (i5 <= this.f24075i && i5 >= 0) {
                        return true;
                    }
                    throw C6397d.m2302h();
                }
            } else if (!z) {
                return false;
            } else {
                throw C6397d.m2309a();
            }
        } else {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
    }

    /* renamed from: b */
    private void m2596b() {
        this.f24065a += this.f24068b;
        int i = this.f24071e;
        int i2 = this.f24065a;
        int i3 = i + i2;
        int i4 = this.f24072f;
        if (i3 > i4) {
            this.f24068b = i3 - i4;
            this.f24065a = i2 - this.f24068b;
            return;
        }
        this.f24068b = 0;
    }

    /* renamed from: a */
    public byte m2613a() {
        if (this.f24069c == this.f24065a) {
            m2600a(true);
        }
        byte[] bArr = this.f24067a;
        int i = this.f24069c;
        this.f24069c = i + 1;
        return bArr[i];
    }

    /* renamed from: a */
    public int m2612a() {
        if (m2595b()) {
            this.f24070d = 0;
            return 0;
        }
        this.f24070d = m2590d();
        int i = this.f24070d;
        if (i != 0) {
            return i;
        }
        throw C6397d.m2306d();
    }

    /* renamed from: a */
    public int m2606a(int i) {
        if (i >= 0) {
            int i2 = i + this.f24071e + this.f24069c;
            int i3 = this.f24072f;
            if (i2 <= i3) {
                this.f24072f = i2;
                m2596b();
                return i3;
            }
            throw C6397d.m2309a();
        }
        throw C6397d.m2308b();
    }

    /* renamed from: a */
    public long m2611a() {
        return m2592c();
    }

    /* renamed from: a */
    public C6293a m2610a() {
        int d = m2590d();
        int i = this.f24065a;
        int i2 = this.f24069c;
        if (d > i - i2 || d <= 0) {
            return C6293a.m2707a(m2603a(d));
        }
        C6293a a = C6293a.m2706a(this.f24067a, i2, d);
        this.f24069c += d;
        return a;
    }

    /* renamed from: a */
    public String m2609a() {
        int d = m2590d();
        int i = this.f24065a;
        int i2 = this.f24069c;
        if (d > i - i2 || d <= 0) {
            return new String(m2603a(d), "UTF-8");
        }
        String str = new String(this.f24067a, i2, d, "UTF-8");
        this.f24069c += d;
        return str;
    }

    /* renamed from: a */
    public void m2608a() {
        int a;
        do {
            a = m2612a();
            if (a == 0) {
                return;
            }
        } while (m2604a(a));
    }

    /* renamed from: a */
    public void m2605a(int i) {
        if (this.f24070d != i) {
            throw C6397d.m2305e();
        }
    }

    /* renamed from: a */
    public void m2602a(AbstractC6439e eVar) {
        int d = m2590d();
        if (this.f24073g < this.f24074h) {
            int a = m2606a(d);
            this.f24073g++;
            eVar.mo2086a(this);
            m2605a(0);
            this.f24073g--;
            m2594b(a);
            return;
        }
        throw C6397d.m2303g();
    }

    /* renamed from: a */
    public boolean m2607a() {
        return m2590d() != 0;
    }

    /* renamed from: a */
    public boolean m2604a(int i) {
        switch (C6468f.m1942a(i)) {
            case 0:
                m2598b();
                return true;
            case 1:
                m2589d();
                return true;
            case 2:
                m2591c(m2590d());
                return true;
            case 3:
                m2608a();
                m2605a(C6468f.m1941a(C6468f.m1940b(i), 4));
                return true;
            case 4:
                return false;
            case 5:
                m2588e();
                return true;
            default:
                throw C6397d.m2304f();
        }
    }

    /* renamed from: a */
    public byte[] m2603a(int i) {
        if (i >= 0) {
            int i2 = this.f24071e;
            int i3 = this.f24069c;
            int i4 = i2 + i3 + i;
            int i5 = this.f24072f;
            if (i4 <= i5) {
                int i6 = this.f24065a;
                if (i <= i6 - i3) {
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.f24067a, i3, bArr, 0, i);
                    this.f24069c += i;
                    return bArr;
                } else if (i < 4096) {
                    byte[] bArr2 = new byte[i];
                    int i7 = i6 - i3;
                    System.arraycopy(this.f24067a, i3, bArr2, 0, i7);
                    this.f24069c = this.f24065a;
                    while (true) {
                        m2600a(true);
                        int i8 = i - i7;
                        int i9 = this.f24065a;
                        if (i8 > i9) {
                            System.arraycopy(this.f24067a, 0, bArr2, i7, i9);
                            int i10 = this.f24065a;
                            i7 += i10;
                            this.f24069c = i10;
                        } else {
                            System.arraycopy(this.f24067a, 0, bArr2, i7, i8);
                            this.f24069c = i8;
                            return bArr2;
                        }
                    }
                } else {
                    this.f24071e = i2 + i6;
                    this.f24069c = 0;
                    this.f24065a = 0;
                    int i11 = i6 - i3;
                    int i12 = i - i11;
                    Vector vector = new Vector();
                    while (i12 > 0) {
                        byte[] bArr3 = new byte[Math.min(i12, 4096)];
                        int i13 = 0;
                        while (i13 < bArr3.length) {
                            InputStream inputStream = this.f24066a;
                            int read = inputStream == null ? -1 : inputStream.read(bArr3, i13, bArr3.length - i13);
                            if (read != -1) {
                                this.f24071e += read;
                                i13 += read;
                            } else {
                                throw C6397d.m2309a();
                            }
                        }
                        i12 -= bArr3.length;
                        vector.addElement(bArr3);
                    }
                    byte[] bArr4 = new byte[i];
                    System.arraycopy(this.f24067a, i3, bArr4, 0, i11);
                    for (int i14 = 0; i14 < vector.size(); i14++) {
                        byte[] bArr5 = (byte[]) vector.elementAt(i14);
                        System.arraycopy(bArr5, 0, bArr4, i11, bArr5.length);
                        i11 += bArr5.length;
                    }
                    return bArr4;
                }
            } else {
                m2591c((i5 - i2) - i3);
                throw C6397d.m2309a();
            }
        } else {
            throw C6397d.m2308b();
        }
    }

    /* renamed from: b */
    public int m2598b() {
        return m2590d();
    }

    /* renamed from: b */
    public long m2597b() {
        return m2592c();
    }

    /* renamed from: b */
    public void m2594b(int i) {
        this.f24072f = i;
        m2596b();
    }

    /* renamed from: b */
    public boolean m2595b() {
        return this.f24069c == this.f24065a && !m2600a(false);
    }

    /* renamed from: c */
    public int m2593c() {
        return m2590d();
    }

    /* renamed from: c */
    public long m2592c() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte a = m2613a();
            j |= (a & Byte.MAX_VALUE) << i;
            if ((a & 128) == 0) {
                return j;
            }
        }
        throw C6397d.m2307c();
    }

    /* renamed from: c */
    public void m2591c(int i) {
        if (i >= 0) {
            int i2 = this.f24071e;
            int i3 = this.f24069c;
            int i4 = i2 + i3 + i;
            int i5 = this.f24072f;
            if (i4 <= i5) {
                int i6 = this.f24065a;
                if (i <= i6 - i3) {
                    this.f24069c = i3 + i;
                    return;
                }
                int i7 = i6 - i3;
                this.f24071e = i2 + i6;
                this.f24069c = 0;
                this.f24065a = 0;
                while (i7 < i) {
                    InputStream inputStream = this.f24066a;
                    int skip = inputStream == null ? -1 : (int) inputStream.skip(i - i7);
                    if (skip > 0) {
                        i7 += skip;
                        this.f24071e += skip;
                    } else {
                        throw C6397d.m2309a();
                    }
                }
                return;
            }
            m2591c((i5 - i2) - i3);
            throw C6397d.m2309a();
        }
        throw C6397d.m2308b();
    }

    /* renamed from: d */
    public int m2590d() {
        int i;
        byte a = m2613a();
        if (a >= 0) {
            return a;
        }
        int i2 = a & Byte.MAX_VALUE;
        byte a2 = m2613a();
        if (a2 >= 0) {
            i = a2 << 7;
        } else {
            i2 |= (a2 & Byte.MAX_VALUE) << 7;
            byte a3 = m2613a();
            if (a3 >= 0) {
                i = a3 << 14;
            } else {
                i2 |= (a3 & Byte.MAX_VALUE) << 14;
                byte a4 = m2613a();
                if (a4 >= 0) {
                    i = a4 << 21;
                } else {
                    int i3 = i2 | ((a4 & Byte.MAX_VALUE) << 21);
                    byte a5 = m2613a();
                    int i4 = i3 | (a5 << 28);
                    if (a5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        if (m2613a() >= 0) {
                            return i4;
                        }
                    }
                    throw C6397d.m2307c();
                }
            }
        }
        return i2 | i;
    }

    /* renamed from: d */
    public long m2589d() {
        byte a = m2613a();
        byte a2 = m2613a();
        return ((a2 & 255) << 8) | (a & 255) | ((m2613a() & 255) << 16) | ((m2613a() & 255) << 24) | ((m2613a() & 255) << 32) | ((m2613a() & 255) << 40) | ((m2613a() & 255) << 48) | ((m2613a() & 255) << 56);
    }

    /* renamed from: e */
    public int m2588e() {
        return (m2613a() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | ((m2613a() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) | ((m2613a() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((m2613a() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 24);
    }
}
