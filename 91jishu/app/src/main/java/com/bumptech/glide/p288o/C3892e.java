package com.bumptech.glide.p288o;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.p288o.AbstractC3887a;
import com.p380uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6580o;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.bumptech.glide.o.e */
/* loaded from: classes.dex */
public class C3892e implements AbstractC3887a {

    /* renamed from: a */
    private static final String f14809a = "e";

    /* renamed from: b */
    private int[] f14810b;

    /* renamed from: c */
    private final int[] f14811c;

    /* renamed from: d */
    private final AbstractC3887a.AbstractC3888a f14812d;

    /* renamed from: e */
    private ByteBuffer f14813e;

    /* renamed from: f */
    private byte[] f14814f;

    /* renamed from: g */
    private short[] f14815g;

    /* renamed from: h */
    private byte[] f14816h;

    /* renamed from: i */
    private byte[] f14817i;

    /* renamed from: j */
    private byte[] f14818j;

    /* renamed from: k */
    private int[] f14819k;

    /* renamed from: l */
    private int f14820l;

    /* renamed from: m */
    private C3890c f14821m;

    /* renamed from: n */
    private Bitmap f14822n;

    /* renamed from: o */
    private boolean f14823o;

    /* renamed from: p */
    private int f14824p;

    /* renamed from: q */
    private int f14825q;

    /* renamed from: r */
    private int f14826r;

    /* renamed from: s */
    private int f14827s;

    /* renamed from: t */
    private Boolean f14828t;

    /* renamed from: u */
    private Bitmap.Config f14829u;

    public C3892e(AbstractC3887a.AbstractC3888a abstractC3888a) {
        this.f14811c = new int[LogType.UNEXP];
        this.f14829u = Bitmap.Config.ARGB_8888;
        this.f14812d = abstractC3888a;
        this.f14821m = new C3890c();
    }

    public C3892e(AbstractC3887a.AbstractC3888a abstractC3888a, C3890c c3890c, ByteBuffer byteBuffer, int i) {
        this(abstractC3888a);
        m13156r(c3890c, byteBuffer, i);
    }

    /* renamed from: j */
    private int m13164j(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f14825q + i; i9++) {
            byte[] bArr = this.f14818j;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f14810b[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f14825q + i11; i12++) {
            byte[] bArr2 = this.f14818j;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f14810b[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    /* renamed from: k */
    private void m13163k(C3889b c3889b) {
        Boolean bool;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.f14819k;
        int i6 = c3889b.f14784d;
        int i7 = this.f14825q;
        int i8 = i6 / i7;
        int i9 = c3889b.f14782b / i7;
        int i10 = c3889b.f14783c / i7;
        int i11 = c3889b.f14781a / i7;
        boolean z = this.f14820l == 0;
        int i12 = this.f14827s;
        int i13 = this.f14826r;
        byte[] bArr = this.f14818j;
        int[] iArr2 = this.f14810b;
        Boolean bool2 = this.f14828t;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (true) {
            bool = bool2;
            if (i15 >= i8) {
                break;
            }
            if (c3889b.f14785e) {
                if (i16 >= i8) {
                    i = i8;
                    int i18 = i17 + 1;
                    if (i18 == 2) {
                        i17 = i18;
                        i16 = 4;
                    } else if (i18 != 3) {
                        i17 = i18;
                        if (i18 == 4) {
                            i16 = 1;
                            i14 = 2;
                        }
                    } else {
                        i17 = i18;
                        i16 = 2;
                        i14 = 4;
                    }
                } else {
                    i = i8;
                }
                i2 = i16 + i14;
            } else {
                i = i8;
                i2 = i16;
                i16 = i15;
            }
            int i19 = i16 + i9;
            boolean z2 = i7 == 1;
            if (i19 < i13) {
                int i20 = i19 * i12;
                int i21 = i20 + i11;
                int i22 = i21 + i10;
                int i23 = i20 + i12;
                if (i23 < i22) {
                    i22 = i23;
                }
                i3 = i2;
                int i24 = i15 * i7 * c3889b.f14783c;
                if (z2) {
                    int i25 = i21;
                    while (true) {
                        i4 = i9;
                        if (i25 >= i22) {
                            break;
                        }
                        int i26 = iArr2[bArr[i24] & 255];
                        if (i26 != 0) {
                            iArr[i25] = i26;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i24 += i7;
                        i25++;
                        i9 = i4;
                    }
                } else {
                    i4 = i9;
                    int i27 = ((i22 - i21) * i7) + i24;
                    int i28 = i21;
                    while (true) {
                        i5 = i10;
                        if (i28 < i22) {
                            int m13164j = m13164j(i24, i27, c3889b.f14783c);
                            if (m13164j != 0) {
                                iArr[i28] = m13164j;
                            } else if (z && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i24 += i7;
                            i28++;
                            i10 = i5;
                        }
                    }
                    bool2 = bool;
                    i15++;
                    i9 = i4;
                    i10 = i5;
                    i8 = i;
                    i16 = i3;
                }
            } else {
                i3 = i2;
                i4 = i9;
            }
            i5 = i10;
            bool2 = bool;
            i15++;
            i9 = i4;
            i10 = i5;
            i8 = i;
            i16 = i3;
        }
        if (this.f14828t == null) {
            this.f14828t = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: l */
    private void m13162l(C3889b c3889b) {
        C3889b c3889b2 = c3889b;
        int[] iArr = this.f14819k;
        int i = c3889b2.f14784d;
        int i2 = c3889b2.f14782b;
        int i3 = c3889b2.f14783c;
        int i4 = c3889b2.f14781a;
        boolean z = this.f14820l == 0;
        int i5 = this.f14827s;
        byte[] bArr = this.f14818j;
        int[] iArr2 = this.f14810b;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = c3889b2.f14783c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int i13 = i;
                int i14 = b2 & 255;
                if (i14 != b) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b = b2;
                    }
                }
                i11++;
                i12++;
                i = i13;
            }
            i6++;
            c3889b2 = c3889b;
        }
        Boolean bool = this.f14828t;
        this.f14828t = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f14828t == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    private void m13161m(C3889b c3889b) {
        int i;
        int i2;
        short s;
        C3892e c3892e = this;
        if (c3889b != null) {
            c3892e.f14813e.position(c3889b.f14790j);
        }
        if (c3889b == null) {
            C3890c c3890c = c3892e.f14821m;
            i = c3890c.f14797f;
            i2 = c3890c.f14798g;
        } else {
            i = c3889b.f14783c;
            i2 = c3889b.f14784d;
        }
        int i3 = i * i2;
        byte[] bArr = c3892e.f14818j;
        if (bArr == null || bArr.length < i3) {
            c3892e.f14818j = c3892e.f14812d.mo13197e(i3);
        }
        byte[] bArr2 = c3892e.f14818j;
        if (c3892e.f14815g == null) {
            c3892e.f14815g = new short[4096];
        }
        short[] sArr = c3892e.f14815g;
        if (c3892e.f14816h == null) {
            c3892e.f14816h = new byte[4096];
        }
        byte[] bArr3 = c3892e.f14816h;
        if (c3892e.f14817i == null) {
            c3892e.f14817i = new byte[C6580o.C6582a.f26753a];
        }
        byte[] bArr4 = c3892e.f14817i;
        int m13157q = m13157q();
        int i4 = 1 << m13157q;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = m13157q + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = c3892e.f14814f;
        int i11 = i7;
        int i12 = i6;
        int i13 = i8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = -1;
        int i20 = 0;
        int i21 = 0;
        while (true) {
            if (i9 >= i3) {
                break;
            }
            if (i14 == 0) {
                i14 = m13158p();
                if (i14 <= 0) {
                    c3892e.f14824p = 3;
                    break;
                }
                i15 = 0;
            }
            i17 += (bArr5[i15] & 255) << i16;
            i15++;
            i14--;
            int i22 = i16 + 8;
            int i23 = i12;
            int i24 = i11;
            int i25 = i19;
            int i26 = i7;
            int i27 = i20;
            while (true) {
                if (i22 < i24) {
                    i19 = i25;
                    i12 = i23;
                    i16 = i22;
                    c3892e = this;
                    i20 = i27;
                    i7 = i26;
                    i11 = i24;
                    break;
                }
                int i28 = i6;
                int i29 = i17 & i13;
                i17 >>= i24;
                i22 -= i24;
                if (i29 == i4) {
                    i13 = i8;
                    i24 = i26;
                    i23 = i28;
                    i6 = i23;
                    i25 = -1;
                } else if (i29 == i5) {
                    i16 = i22;
                    i20 = i27;
                    i12 = i23;
                    i7 = i26;
                    i6 = i28;
                    i19 = i25;
                    i11 = i24;
                    c3892e = this;
                    break;
                } else if (i25 == -1) {
                    bArr2[i18] = bArr3[i29];
                    i18++;
                    i9++;
                    i25 = i29;
                    i27 = i25;
                    i6 = i28;
                    i22 = i22;
                } else {
                    if (i29 >= i23) {
                        bArr4[i21] = (byte) i27;
                        i21++;
                        s = i25;
                    } else {
                        s = i29;
                    }
                    while (s >= i4) {
                        bArr4[i21] = bArr3[s];
                        i21++;
                        s = sArr[s];
                    }
                    i27 = bArr3[s] & 255;
                    byte b = (byte) i27;
                    bArr2[i18] = b;
                    while (true) {
                        i18++;
                        i9++;
                        if (i21 <= 0) {
                            break;
                        }
                        i21--;
                        bArr2[i18] = bArr4[i21];
                    }
                    byte[] bArr6 = bArr4;
                    if (i23 < 4096) {
                        sArr[i23] = (short) i25;
                        bArr3[i23] = b;
                        i23++;
                        if ((i23 & i13) == 0 && i23 < 4096) {
                            i24++;
                            i13 += i23;
                        }
                    }
                    i25 = i29;
                    i6 = i28;
                    i22 = i22;
                    bArr4 = bArr6;
                }
            }
        }
        Arrays.fill(bArr2, i18, i3, (byte) 0);
    }

    /* renamed from: o */
    private Bitmap m13159o() {
        Boolean bool = this.f14828t;
        Bitmap mo13201a = this.f14812d.mo13201a(this.f14827s, this.f14826r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f14829u);
        mo13201a.setHasAlpha(true);
        return mo13201a;
    }

    /* renamed from: p */
    private int m13158p() {
        int m13157q = m13157q();
        if (m13157q <= 0) {
            return m13157q;
        }
        ByteBuffer byteBuffer = this.f14813e;
        byteBuffer.get(this.f14814f, 0, Math.min(m13157q, byteBuffer.remaining()));
        return m13157q;
    }

    /* renamed from: q */
    private int m13157q() {
        return this.f14813e.get() & 255;
    }

    /* renamed from: s */
    private Bitmap m13155s(C3889b c3889b, C3889b c3889b2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.f14819k;
        int i3 = 0;
        if (c3889b2 == null) {
            Bitmap bitmap2 = this.f14822n;
            if (bitmap2 != null) {
                this.f14812d.mo13199c(bitmap2);
            }
            this.f14822n = null;
            Arrays.fill(iArr, 0);
        }
        if (c3889b2 != null && c3889b2.f14787g == 3 && this.f14822n == null) {
            Arrays.fill(iArr, 0);
        }
        if (c3889b2 != null && (i2 = c3889b2.f14787g) > 0) {
            if (i2 == 2) {
                if (!c3889b.f14786f) {
                    C3890c c3890c = this.f14821m;
                    int i4 = c3890c.f14803l;
                    if (c3889b.f14791k == null || c3890c.f14801j != c3889b.f14788h) {
                        i3 = i4;
                    }
                }
                int i5 = c3889b2.f14784d;
                int i6 = this.f14825q;
                int i7 = i5 / i6;
                int i8 = c3889b2.f14782b / i6;
                int i9 = c3889b2.f14783c / i6;
                int i10 = c3889b2.f14781a / i6;
                int i11 = this.f14827s;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.f14827s;
                }
            } else if (i2 == 3 && (bitmap = this.f14822n) != null) {
                int i16 = this.f14827s;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.f14826r);
            }
        }
        m13161m(c3889b);
        if (c3889b.f14785e || this.f14825q != 1) {
            m13163k(c3889b);
        } else {
            m13162l(c3889b);
        }
        if (this.f14823o && ((i = c3889b.f14787g) == 0 || i == 1)) {
            if (this.f14822n == null) {
                this.f14822n = m13159o();
            }
            Bitmap bitmap3 = this.f14822n;
            int i17 = this.f14827s;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.f14826r);
        }
        Bitmap m13159o = m13159o();
        int i18 = this.f14827s;
        m13159o.setPixels(iArr, 0, i18, 0, 0, i18, this.f14826r);
        return m13159o;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: a */
    public synchronized Bitmap mo13173a() {
        if (this.f14821m.f14794c <= 0 || this.f14820l < 0) {
            String str = f14809a;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f14821m.f14794c + ", framePointer=" + this.f14820l);
            }
            this.f14824p = 1;
        }
        int i = this.f14824p;
        if (i != 1 && i != 2) {
            this.f14824p = 0;
            if (this.f14814f == null) {
                this.f14814f = this.f14812d.mo13197e(255);
            }
            C3889b c3889b = this.f14821m.f14796e.get(this.f14820l);
            int i2 = this.f14820l - 1;
            C3889b c3889b2 = i2 >= 0 ? this.f14821m.f14796e.get(i2) : null;
            int[] iArr = c3889b.f14791k;
            if (iArr == null) {
                iArr = this.f14821m.f14792a;
            }
            this.f14810b = iArr;
            if (iArr == null) {
                String str2 = f14809a;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f14820l);
                }
                this.f14824p = 1;
                return null;
            }
            if (c3889b.f14786f) {
                System.arraycopy(iArr, 0, this.f14811c, 0, iArr.length);
                int[] iArr2 = this.f14811c;
                this.f14810b = iArr2;
                iArr2[c3889b.f14788h] = 0;
                if (c3889b.f14787g == 2 && this.f14820l == 0) {
                    this.f14828t = Boolean.TRUE;
                }
            }
            return m13155s(c3889b, c3889b2);
        }
        String str3 = f14809a;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f14824p);
        }
        return null;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: b */
    public void mo13172b() {
        this.f14820l = (this.f14820l + 1) % this.f14821m.f14794c;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: c */
    public int mo13171c() {
        return this.f14821m.f14794c;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    public void clear() {
        this.f14821m = null;
        byte[] bArr = this.f14818j;
        if (bArr != null) {
            this.f14812d.mo13198d(bArr);
        }
        int[] iArr = this.f14819k;
        if (iArr != null) {
            this.f14812d.mo13196f(iArr);
        }
        Bitmap bitmap = this.f14822n;
        if (bitmap != null) {
            this.f14812d.mo13199c(bitmap);
        }
        this.f14822n = null;
        this.f14813e = null;
        this.f14828t = null;
        byte[] bArr2 = this.f14814f;
        if (bArr2 != null) {
            this.f14812d.mo13198d(bArr2);
        }
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: d */
    public int mo13170d() {
        int i;
        if (this.f14821m.f14794c <= 0 || (i = this.f14820l) < 0) {
            return 0;
        }
        return m13160n(i);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: e */
    public void mo13169e(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f14829u = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: f */
    public ByteBuffer mo13168f() {
        return this.f14813e;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: g */
    public void mo13167g() {
        this.f14820l = -1;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: h */
    public int mo13166h() {
        return this.f14820l;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: i */
    public int mo13165i() {
        return this.f14813e.limit() + this.f14818j.length + (this.f14819k.length * 4);
    }

    /* renamed from: n */
    public int m13160n(int i) {
        if (i >= 0) {
            C3890c c3890c = this.f14821m;
            if (i < c3890c.f14794c) {
                return c3890c.f14796e.get(i).f14789i;
            }
        }
        return -1;
    }

    /* renamed from: r */
    public synchronized void m13156r(C3890c c3890c, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int highestOneBit = Integer.highestOneBit(i);
        this.f14824p = 0;
        this.f14821m = c3890c;
        this.f14820l = -1;
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f14813e = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f14813e.order(ByteOrder.LITTLE_ENDIAN);
        this.f14823o = false;
        Iterator<C3889b> it = c3890c.f14796e.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().f14787g == 3) {
                    this.f14823o = true;
                    break;
                }
            } else {
                break;
            }
        }
        this.f14825q = highestOneBit;
        int i2 = c3890c.f14797f;
        this.f14827s = i2 / highestOneBit;
        int i3 = c3890c.f14798g;
        this.f14826r = i3 / highestOneBit;
        this.f14818j = this.f14812d.mo13197e(i2 * i3);
        this.f14819k = this.f14812d.mo13200b(this.f14827s * this.f14826r);
    }
}
