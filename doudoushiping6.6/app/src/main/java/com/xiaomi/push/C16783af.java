package com.xiaomi.push;

import com.umeng.commonsdk.proguard.C16075n;
import java.io.InputStream;
import java.util.Vector;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.xiaomi.push.af */
/* loaded from: classes5.dex */
public final class C16783af {

    /* renamed from: a */
    private final byte[] f52726a;

    /* renamed from: b */
    private int f52727b;

    /* renamed from: c */
    private int f52728c;

    /* renamed from: d */
    private int f52729d;

    /* renamed from: e */
    private final InputStream f52730e;

    /* renamed from: f */
    private int f52731f;

    /* renamed from: g */
    private int f52732g;

    /* renamed from: h */
    private int f52733h;

    /* renamed from: i */
    private int f52734i;

    /* renamed from: j */
    private int f52735j;

    /* renamed from: k */
    private int f52736k;

    private C16783af(InputStream inputStream) {
        this.f52733h = Integer.MAX_VALUE;
        this.f52735j = 64;
        this.f52736k = 67108864;
        this.f52726a = new byte[4096];
        this.f52727b = 0;
        this.f52729d = 0;
        this.f52730e = inputStream;
    }

    private C16783af(byte[] bArr, int i, int i2) {
        this.f52733h = Integer.MAX_VALUE;
        this.f52735j = 64;
        this.f52736k = 67108864;
        this.f52726a = bArr;
        this.f52727b = i2 + i;
        this.f52729d = i;
        this.f52730e = null;
    }

    /* renamed from: a */
    public static C16783af m21439a(InputStream inputStream) {
        return new C16783af(inputStream);
    }

    /* renamed from: a */
    public static C16783af m21437a(byte[] bArr, int i, int i2) {
        return new C16783af(bArr, i, i2);
    }

    /* renamed from: a */
    private boolean m21438a(boolean z) {
        int i = this.f52729d;
        int i2 = this.f52727b;
        if (i >= i2) {
            int i3 = this.f52732g;
            if (i3 + i2 != this.f52733h) {
                this.f52732g = i3 + i2;
                this.f52729d = 0;
                InputStream inputStream = this.f52730e;
                this.f52727b = inputStream == null ? -1 : inputStream.read(this.f52726a);
                int i4 = this.f52727b;
                if (i4 == 0 || i4 < -1) {
                    throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.f52727b + "\nThe InputStream implementation is buggy.");
                } else if (i4 == -1) {
                    this.f52727b = 0;
                    if (!z) {
                        return false;
                    }
                    throw C16875d.m21056a();
                } else {
                    m21417p();
                    int i5 = this.f52732g + this.f52727b + this.f52728c;
                    if (i5 <= this.f52736k && i5 >= 0) {
                        return true;
                    }
                    throw C16875d.m21049h();
                }
            } else if (!z) {
                return false;
            } else {
                throw C16875d.m21056a();
            }
        } else {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
    }

    /* renamed from: p */
    private void m21417p() {
        this.f52727b += this.f52728c;
        int i = this.f52732g;
        int i2 = this.f52727b;
        int i3 = i + i2;
        int i4 = this.f52733h;
        if (i3 > i4) {
            this.f52728c = i3 - i4;
            this.f52727b = i2 - this.f52728c;
            return;
        }
        this.f52728c = 0;
    }

    /* renamed from: a */
    public int m21442a() {
        if (m21419n()) {
            this.f52731f = 0;
            return 0;
        }
        this.f52731f = m21423j();
        int i = this.f52731f;
        if (i != 0) {
            return i;
        }
        throw C16875d.m21053d();
    }

    /* renamed from: a */
    public void m21441a(int i) {
        if (this.f52731f != i) {
            throw C16875d.m21052e();
        }
    }

    /* renamed from: a */
    public void m21440a(AbstractC16893dg dgVar) {
        int j = m21423j();
        if (this.f52734i < this.f52735j) {
            int c = m21433c(j);
            this.f52734i++;
            dgVar.mo20844c(this);
            m21441a(0);
            this.f52734i--;
            m21431d(c);
            return;
        }
        throw C16875d.m21050g();
    }

    /* renamed from: b */
    public void m21436b() {
        int a;
        do {
            a = m21442a();
            if (a == 0) {
                return;
            }
        } while (m21435b(a));
    }

    /* renamed from: b */
    public boolean m21435b(int i) {
        int a = C16919ed.m20730a(i);
        if (a == 0) {
            m21430e();
            return true;
        } else if (a == 1) {
            m21420m();
            return true;
        } else if (a == 2) {
            m21427f(m21423j());
            return true;
        } else if (a == 3) {
            m21436b();
            m21441a(C16919ed.m20729a(C16919ed.m20728b(i), 4));
            return true;
        } else if (a == 4) {
            return false;
        } else {
            if (a == 5) {
                m21421l();
                return true;
            }
            throw C16875d.m21051f();
        }
    }

    /* renamed from: c */
    public int m21433c(int i) {
        if (i >= 0) {
            int i2 = i + this.f52732g + this.f52729d;
            int i3 = this.f52733h;
            if (i2 <= i3) {
                this.f52733h = i2;
                m21417p();
                return i3;
            }
            throw C16875d.m21056a();
        }
        throw C16875d.m21055b();
    }

    /* renamed from: c */
    public long m21434c() {
        return m21422k();
    }

    /* renamed from: d */
    public long m21432d() {
        return m21422k();
    }

    /* renamed from: d */
    public void m21431d(int i) {
        this.f52733h = i;
        m21417p();
    }

    /* renamed from: e */
    public int m21430e() {
        return m21423j();
    }

    /* renamed from: e */
    public byte[] m21429e(int i) {
        if (i >= 0) {
            int i2 = this.f52732g;
            int i3 = this.f52729d;
            int i4 = i2 + i3 + i;
            int i5 = this.f52733h;
            if (i4 <= i5) {
                int i6 = this.f52727b;
                if (i <= i6 - i3) {
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.f52726a, i3, bArr, 0, i);
                    this.f52729d += i;
                    return bArr;
                } else if (i < 4096) {
                    byte[] bArr2 = new byte[i];
                    int i7 = i6 - i3;
                    System.arraycopy(this.f52726a, i3, bArr2, 0, i7);
                    this.f52729d = this.f52727b;
                    while (true) {
                        m21438a(true);
                        int i8 = i - i7;
                        int i9 = this.f52727b;
                        if (i8 > i9) {
                            System.arraycopy(this.f52726a, 0, bArr2, i7, i9);
                            int i10 = this.f52727b;
                            i7 += i10;
                            this.f52729d = i10;
                        } else {
                            System.arraycopy(this.f52726a, 0, bArr2, i7, i8);
                            this.f52729d = i8;
                            return bArr2;
                        }
                    }
                } else {
                    this.f52732g = i2 + i6;
                    this.f52729d = 0;
                    this.f52727b = 0;
                    int i11 = i6 - i3;
                    int i12 = i - i11;
                    Vector vector = new Vector();
                    while (i12 > 0) {
                        byte[] bArr3 = new byte[Math.min(i12, 4096)];
                        int i13 = 0;
                        while (i13 < bArr3.length) {
                            InputStream inputStream = this.f52730e;
                            int read = inputStream == null ? -1 : inputStream.read(bArr3, i13, bArr3.length - i13);
                            if (read != -1) {
                                this.f52732g += read;
                                i13 += read;
                            } else {
                                throw C16875d.m21056a();
                            }
                        }
                        i12 -= bArr3.length;
                        vector.addElement(bArr3);
                    }
                    byte[] bArr4 = new byte[i];
                    System.arraycopy(this.f52726a, i3, bArr4, 0, i11);
                    for (int i14 = 0; i14 < vector.size(); i14++) {
                        byte[] bArr5 = (byte[]) vector.elementAt(i14);
                        System.arraycopy(bArr5, 0, bArr4, i11, bArr5.length);
                        i11 += bArr5.length;
                    }
                    return bArr4;
                }
            } else {
                m21427f((i5 - i2) - i3);
                throw C16875d.m21056a();
            }
        } else {
            throw C16875d.m21055b();
        }
    }

    /* renamed from: f */
    public void m21427f(int i) {
        if (i >= 0) {
            int i2 = this.f52732g;
            int i3 = this.f52729d;
            int i4 = i2 + i3 + i;
            int i5 = this.f52733h;
            if (i4 <= i5) {
                int i6 = this.f52727b;
                if (i <= i6 - i3) {
                    this.f52729d = i3 + i;
                    return;
                }
                int i7 = i6 - i3;
                this.f52732g = i2 + i6;
                this.f52729d = 0;
                this.f52727b = 0;
                while (i7 < i) {
                    InputStream inputStream = this.f52730e;
                    int skip = inputStream == null ? -1 : (int) inputStream.skip(i - i7);
                    if (skip > 0) {
                        i7 += skip;
                        this.f52732g += skip;
                    } else {
                        throw C16875d.m21056a();
                    }
                }
                return;
            }
            m21427f((i5 - i2) - i3);
            throw C16875d.m21056a();
        }
        throw C16875d.m21055b();
    }

    /* renamed from: f */
    public boolean m21428f() {
        return m21423j() != 0;
    }

    /* renamed from: g */
    public String m21426g() {
        int j = m21423j();
        int i = this.f52727b;
        int i2 = this.f52729d;
        if (j > i - i2 || j <= 0) {
            return new String(m21429e(j), "UTF-8");
        }
        String str = new String(this.f52726a, i2, j, "UTF-8");
        this.f52729d += j;
        return str;
    }

    /* renamed from: h */
    public C16774a m21425h() {
        int j = m21423j();
        int i = this.f52727b;
        int i2 = this.f52729d;
        if (j > i - i2 || j <= 0) {
            return C16774a.m21467a(m21429e(j));
        }
        C16774a a = C16774a.m21466a(this.f52726a, i2, j);
        this.f52729d += j;
        return a;
    }

    /* renamed from: i */
    public int m21424i() {
        return m21423j();
    }

    /* renamed from: j */
    public int m21423j() {
        int i;
        byte o = m21418o();
        if (o >= 0) {
            return o;
        }
        int i2 = o & C19592n.f60140b;
        byte o2 = m21418o();
        if (o2 >= 0) {
            i = o2 << 7;
        } else {
            i2 |= (o2 & C19592n.f60140b) << 7;
            byte o3 = m21418o();
            if (o3 >= 0) {
                i = o3 << C16075n.f50005l;
            } else {
                i2 |= (o3 & C19592n.f60140b) << 14;
                byte o4 = m21418o();
                if (o4 >= 0) {
                    i = o4 << 21;
                } else {
                    int i3 = i2 | ((o4 & C19592n.f60140b) << 21);
                    byte o5 = m21418o();
                    int i4 = i3 | (o5 << 28);
                    if (o5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        if (m21418o() >= 0) {
                            return i4;
                        }
                    }
                    throw C16875d.m21054c();
                }
            }
        }
        return i2 | i;
    }

    /* renamed from: k */
    public long m21422k() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte o = m21418o();
            j |= (o & C19592n.f60140b) << i;
            if ((o & C19592n.f60139a) == 0) {
                return j;
            }
        }
        throw C16875d.m21054c();
    }

    /* renamed from: l */
    public int m21421l() {
        return (m21418o() & 255) | ((m21418o() & 255) << 8) | ((m21418o() & 255) << 16) | ((m21418o() & 255) << 24);
    }

    /* renamed from: m */
    public long m21420m() {
        byte o = m21418o();
        byte o2 = m21418o();
        return ((o2 & 255) << 8) | (o & 255) | ((m21418o() & 255) << 16) | ((m21418o() & 255) << 24) | ((m21418o() & 255) << 32) | ((m21418o() & 255) << 40) | ((m21418o() & 255) << 48) | ((m21418o() & 255) << 56);
    }

    /* renamed from: n */
    public boolean m21419n() {
        return this.f52729d == this.f52727b && !m21438a(false);
    }

    /* renamed from: o */
    public byte m21418o() {
        if (this.f52729d == this.f52727b) {
            m21438a(true);
        }
        byte[] bArr = this.f52726a;
        int i = this.f52729d;
        this.f52729d = i + 1;
        return bArr[i];
    }
}
