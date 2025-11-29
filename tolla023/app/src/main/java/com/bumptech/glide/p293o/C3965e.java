package com.bumptech.glide.p293o;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.p293o.AbstractC3960a;
import com.p385uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6922o;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.bumptech.glide.o.e */
/* loaded from: classes.dex */
public class C3965e implements AbstractC3960a {

    /* renamed from: a */
    private static final String f14982a = "e";

    /* renamed from: b */
    private int[] f14983b;

    /* renamed from: c */
    private final int[] f14984c;

    /* renamed from: d */
    private final AbstractC3960a.AbstractC3961a f14985d;

    /* renamed from: e */
    private ByteBuffer f14986e;

    /* renamed from: f */
    private byte[] f14987f;

    /* renamed from: g */
    private short[] f14988g;

    /* renamed from: h */
    private byte[] f14989h;

    /* renamed from: i */
    private byte[] f14990i;

    /* renamed from: j */
    private byte[] f14991j;

    /* renamed from: k */
    private int[] f14992k;

    /* renamed from: l */
    private int f14993l;

    /* renamed from: m */
    private C3963c f14994m;

    /* renamed from: n */
    private Bitmap f14995n;

    /* renamed from: o */
    private boolean f14996o;

    /* renamed from: p */
    private int f14997p;

    /* renamed from: q */
    private int f14998q;

    /* renamed from: r */
    private int f14999r;

    /* renamed from: s */
    private int f15000s;

    /* renamed from: t */
    private Boolean f15001t;

    /* renamed from: u */
    private Bitmap.Config f15002u;

    public C3965e(AbstractC3960a.AbstractC3961a abstractC3961a) {
        this.f14984c = new int[LogType.UNEXP];
        this.f15002u = Bitmap.Config.ARGB_8888;
        this.f14985d = abstractC3961a;
        this.f14994m = new C3963c();
    }

    public C3965e(AbstractC3960a.AbstractC3961a abstractC3961a, C3963c c3963c, ByteBuffer byteBuffer, int i) {
        this(abstractC3961a);
        m14067r(c3963c, byteBuffer, i);
    }

    /* renamed from: j */
    private int m14075j(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f14998q + i; i9++) {
            byte[] bArr = this.f14991j;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f14983b[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f14998q + i11; i12++) {
            byte[] bArr2 = this.f14991j;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f14983b[bArr2[i12] & 255];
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
    private void m14074k(C3962b c3962b) {
        Boolean bool;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.f14992k;
        int i6 = c3962b.f14957d;
        int i7 = this.f14998q;
        int i8 = i6 / i7;
        int i9 = c3962b.f14955b / i7;
        int i10 = c3962b.f14956c / i7;
        int i11 = c3962b.f14954a / i7;
        boolean z = this.f14993l == 0;
        int i12 = this.f15000s;
        int i13 = this.f14999r;
        byte[] bArr = this.f14991j;
        int[] iArr2 = this.f14983b;
        Boolean bool2 = this.f15001t;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (true) {
            bool = bool2;
            if (i15 >= i8) {
                break;
            }
            if (c3962b.f14958e) {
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
                int i24 = i15 * i7 * c3962b.f14956c;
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
                            int m14075j = m14075j(i24, i27, c3962b.f14956c);
                            if (m14075j != 0) {
                                iArr[i28] = m14075j;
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
        if (this.f15001t == null) {
            this.f15001t = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: l */
    private void m14073l(C3962b c3962b) {
        C3962b c3962b2 = c3962b;
        int[] iArr = this.f14992k;
        int i = c3962b2.f14957d;
        int i2 = c3962b2.f14955b;
        int i3 = c3962b2.f14956c;
        int i4 = c3962b2.f14954a;
        boolean z = this.f14993l == 0;
        int i5 = this.f15000s;
        byte[] bArr = this.f14991j;
        int[] iArr2 = this.f14983b;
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
            int i11 = c3962b2.f14956c * i6;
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
            c3962b2 = c3962b;
        }
        Boolean bool = this.f15001t;
        this.f15001t = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f15001t == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    private void m14072m(C3962b c3962b) {
        int i;
        int i2;
        short s;
        C3965e c3965e = this;
        if (c3962b != null) {
            c3965e.f14986e.position(c3962b.f14963j);
        }
        if (c3962b == null) {
            C3963c c3963c = c3965e.f14994m;
            i = c3963c.f14970f;
            i2 = c3963c.f14971g;
        } else {
            i = c3962b.f14956c;
            i2 = c3962b.f14957d;
        }
        int i3 = i * i2;
        byte[] bArr = c3965e.f14991j;
        if (bArr == null || bArr.length < i3) {
            c3965e.f14991j = c3965e.f14985d.mo14108e(i3);
        }
        byte[] bArr2 = c3965e.f14991j;
        if (c3965e.f14988g == null) {
            c3965e.f14988g = new short[4096];
        }
        short[] sArr = c3965e.f14988g;
        if (c3965e.f14989h == null) {
            c3965e.f14989h = new byte[4096];
        }
        byte[] bArr3 = c3965e.f14989h;
        if (c3965e.f14990i == null) {
            c3965e.f14990i = new byte[C6922o.C6924a.f27511a];
        }
        byte[] bArr4 = c3965e.f14990i;
        int m14068q = m14068q();
        int i4 = 1 << m14068q;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = m14068q + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = c3965e.f14987f;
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
                i14 = m14069p();
                if (i14 <= 0) {
                    c3965e.f14997p = 3;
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
                    c3965e = this;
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
                    c3965e = this;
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
    private Bitmap m14070o() {
        Boolean bool = this.f15001t;
        Bitmap mo14112a = this.f14985d.mo14112a(this.f15000s, this.f14999r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f15002u);
        mo14112a.setHasAlpha(true);
        return mo14112a;
    }

    /* renamed from: p */
    private int m14069p() {
        int m14068q = m14068q();
        if (m14068q <= 0) {
            return m14068q;
        }
        ByteBuffer byteBuffer = this.f14986e;
        byteBuffer.get(this.f14987f, 0, Math.min(m14068q, byteBuffer.remaining()));
        return m14068q;
    }

    /* renamed from: q */
    private int m14068q() {
        return this.f14986e.get() & 255;
    }

    /* renamed from: s */
    private Bitmap m14066s(C3962b c3962b, C3962b c3962b2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.f14992k;
        int i3 = 0;
        if (c3962b2 == null) {
            Bitmap bitmap2 = this.f14995n;
            if (bitmap2 != null) {
                this.f14985d.mo14110c(bitmap2);
            }
            this.f14995n = null;
            Arrays.fill(iArr, 0);
        }
        if (c3962b2 != null && c3962b2.f14960g == 3 && this.f14995n == null) {
            Arrays.fill(iArr, 0);
        }
        if (c3962b2 != null && (i2 = c3962b2.f14960g) > 0) {
            if (i2 == 2) {
                if (!c3962b.f14959f) {
                    C3963c c3963c = this.f14994m;
                    int i4 = c3963c.f14976l;
                    if (c3962b.f14964k == null || c3963c.f14974j != c3962b.f14961h) {
                        i3 = i4;
                    }
                }
                int i5 = c3962b2.f14957d;
                int i6 = this.f14998q;
                int i7 = i5 / i6;
                int i8 = c3962b2.f14955b / i6;
                int i9 = c3962b2.f14956c / i6;
                int i10 = c3962b2.f14954a / i6;
                int i11 = this.f15000s;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.f15000s;
                }
            } else if (i2 == 3 && (bitmap = this.f14995n) != null) {
                int i16 = this.f15000s;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.f14999r);
            }
        }
        m14072m(c3962b);
        if (c3962b.f14958e || this.f14998q != 1) {
            m14074k(c3962b);
        } else {
            m14073l(c3962b);
        }
        if (this.f14996o && ((i = c3962b.f14960g) == 0 || i == 1)) {
            if (this.f14995n == null) {
                this.f14995n = m14070o();
            }
            Bitmap bitmap3 = this.f14995n;
            int i17 = this.f15000s;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.f14999r);
        }
        Bitmap m14070o = m14070o();
        int i18 = this.f15000s;
        m14070o.setPixels(iArr, 0, i18, 0, 0, i18, this.f14999r);
        return m14070o;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: a */
    public synchronized Bitmap mo14084a() {
        if (this.f14994m.f14967c <= 0 || this.f14993l < 0) {
            String str = f14982a;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f14994m.f14967c + ", framePointer=" + this.f14993l);
            }
            this.f14997p = 1;
        }
        int i = this.f14997p;
        if (i != 1 && i != 2) {
            this.f14997p = 0;
            if (this.f14987f == null) {
                this.f14987f = this.f14985d.mo14108e(255);
            }
            C3962b c3962b = this.f14994m.f14969e.get(this.f14993l);
            int i2 = this.f14993l - 1;
            C3962b c3962b2 = i2 >= 0 ? this.f14994m.f14969e.get(i2) : null;
            int[] iArr = c3962b.f14964k;
            if (iArr == null) {
                iArr = this.f14994m.f14965a;
            }
            this.f14983b = iArr;
            if (iArr == null) {
                String str2 = f14982a;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f14993l);
                }
                this.f14997p = 1;
                return null;
            }
            if (c3962b.f14959f) {
                System.arraycopy(iArr, 0, this.f14984c, 0, iArr.length);
                int[] iArr2 = this.f14984c;
                this.f14983b = iArr2;
                iArr2[c3962b.f14961h] = 0;
                if (c3962b.f14960g == 2 && this.f14993l == 0) {
                    this.f15001t = Boolean.TRUE;
                }
            }
            return m14066s(c3962b, c3962b2);
        }
        String str3 = f14982a;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f14997p);
        }
        return null;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: b */
    public void mo14083b() {
        this.f14993l = (this.f14993l + 1) % this.f14994m.f14967c;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: c */
    public int mo14082c() {
        return this.f14994m.f14967c;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    public void clear() {
        this.f14994m = null;
        byte[] bArr = this.f14991j;
        if (bArr != null) {
            this.f14985d.mo14109d(bArr);
        }
        int[] iArr = this.f14992k;
        if (iArr != null) {
            this.f14985d.mo14107f(iArr);
        }
        Bitmap bitmap = this.f14995n;
        if (bitmap != null) {
            this.f14985d.mo14110c(bitmap);
        }
        this.f14995n = null;
        this.f14986e = null;
        this.f15001t = null;
        byte[] bArr2 = this.f14987f;
        if (bArr2 != null) {
            this.f14985d.mo14109d(bArr2);
        }
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: d */
    public int mo14081d() {
        int i;
        if (this.f14994m.f14967c <= 0 || (i = this.f14993l) < 0) {
            return 0;
        }
        return m14071n(i);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: e */
    public void mo14080e(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f15002u = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: f */
    public ByteBuffer mo14079f() {
        return this.f14986e;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: g */
    public void mo14078g() {
        this.f14993l = -1;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: h */
    public int mo14077h() {
        return this.f14993l;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: i */
    public int mo14076i() {
        return this.f14986e.limit() + this.f14991j.length + (this.f14992k.length * 4);
    }

    /* renamed from: n */
    public int m14071n(int i) {
        if (i >= 0) {
            C3963c c3963c = this.f14994m;
            if (i < c3963c.f14967c) {
                return c3963c.f14969e.get(i).f14962i;
            }
        }
        return -1;
    }

    /* renamed from: r */
    public synchronized void m14067r(C3963c c3963c, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int highestOneBit = Integer.highestOneBit(i);
        this.f14997p = 0;
        this.f14994m = c3963c;
        this.f14993l = -1;
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f14986e = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f14986e.order(ByteOrder.LITTLE_ENDIAN);
        this.f14996o = false;
        Iterator<C3962b> it = c3963c.f14969e.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().f14960g == 3) {
                    this.f14996o = true;
                    break;
                }
            } else {
                break;
            }
        }
        this.f14998q = highestOneBit;
        int i2 = c3963c.f14970f;
        this.f15000s = i2 / highestOneBit;
        int i3 = c3963c.f14971g;
        this.f14999r = i3 / highestOneBit;
        this.f14991j = this.f14985d.mo14108e(i2 * i3);
        this.f14992k = this.f14985d.mo14111b(this.f15000s * this.f14999r);
    }
}
