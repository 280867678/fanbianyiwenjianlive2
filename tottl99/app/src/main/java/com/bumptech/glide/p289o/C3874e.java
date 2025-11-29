package com.bumptech.glide.p289o;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.p289o.AbstractC3869a;
import com.p381uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6553o;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.bumptech.glide.o.e */
/* loaded from: classes.dex */
public class C3874e implements AbstractC3869a {

    /* renamed from: a */
    private static final String f14803a = "e";

    /* renamed from: b */
    private int[] f14804b;

    /* renamed from: c */
    private final int[] f14805c;

    /* renamed from: d */
    private final AbstractC3869a.AbstractC3870a f14806d;

    /* renamed from: e */
    private ByteBuffer f14807e;

    /* renamed from: f */
    private byte[] f14808f;

    /* renamed from: g */
    private short[] f14809g;

    /* renamed from: h */
    private byte[] f14810h;

    /* renamed from: i */
    private byte[] f14811i;

    /* renamed from: j */
    private byte[] f14812j;

    /* renamed from: k */
    private int[] f14813k;

    /* renamed from: l */
    private int f14814l;

    /* renamed from: m */
    private C3872c f14815m;

    /* renamed from: n */
    private Bitmap f14816n;

    /* renamed from: o */
    private boolean f14817o;

    /* renamed from: p */
    private int f14818p;

    /* renamed from: q */
    private int f14819q;

    /* renamed from: r */
    private int f14820r;

    /* renamed from: s */
    private int f14821s;

    /* renamed from: t */
    private Boolean f14822t;

    /* renamed from: u */
    private Bitmap.Config f14823u;

    public C3874e(AbstractC3869a.AbstractC3870a abstractC3870a) {
        this.f14805c = new int[LogType.UNEXP];
        this.f14823u = Bitmap.Config.ARGB_8888;
        this.f14806d = abstractC3870a;
        this.f14815m = new C3872c();
    }

    public C3874e(AbstractC3869a.AbstractC3870a abstractC3870a, C3872c c3872c, ByteBuffer byteBuffer, int i) {
        this(abstractC3870a);
        mo13577r(c3872c, byteBuffer, i);
    }

    /* renamed from: j */
    private int m17139j(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f14819q + i; i9++) {
            byte[] bArr = this.f14812j;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f14804b[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f14819q + i11; i12++) {
            byte[] bArr2 = this.f14812j;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f14804b[bArr2[i12] & 255];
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
    private void m17140k(C3871b c3871b) {
        Boolean bool;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.f14813k;
        int i6 = c3871b.f14778d;
        int i7 = this.f14819q;
        int i8 = i6 / i7;
        int i9 = c3871b.f14776b / i7;
        int i10 = c3871b.f14777c / i7;
        int i11 = c3871b.f14775a / i7;
        boolean z = this.f14814l == 0;
        int i12 = this.f14821s;
        int i13 = this.f14820r;
        byte[] bArr = this.f14812j;
        int[] iArr2 = this.f14804b;
        Boolean bool2 = this.f14822t;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (true) {
            bool = bool2;
            if (i15 >= i8) {
                break;
            }
            if (c3871b.f14779e) {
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
                int i24 = i15 * i7 * c3871b.f14777c;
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
                            int m17139j = m17139j(i24, i27, c3871b.f14777c);
                            if (m17139j != 0) {
                                iArr[i28] = m17139j;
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
        if (this.f14822t == null) {
            this.f14822t = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: l */
    private void m17141l(C3871b c3871b) {
        C3871b c3871b2 = c3871b;
        int[] iArr = this.f14813k;
        int i = c3871b2.f14778d;
        int i2 = c3871b2.f14776b;
        int i3 = c3871b2.f14777c;
        int i4 = c3871b2.f14775a;
        boolean z = this.f14814l == 0;
        int i5 = this.f14821s;
        byte[] bArr = this.f14812j;
        int[] iArr2 = this.f14804b;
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
            int i11 = c3871b2.f14777c * i6;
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
            c3871b2 = c3871b;
        }
        Boolean bool = this.f14822t;
        this.f14822t = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f14822t == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    private void m17142m(C3871b c3871b) {
        int i;
        int i2;
        short s;
        C3874e c3874e = this;
        if (c3871b != null) {
            c3874e.f14807e.position(c3871b.f14784j);
        }
        if (c3871b == null) {
            C3872c c3872c = c3874e.f14815m;
            i = c3872c.f14791f;
            i2 = c3872c.f14792g;
        } else {
            i = c3871b.f14777c;
            i2 = c3871b.f14778d;
        }
        int i3 = i * i2;
        byte[] bArr = c3874e.f14812j;
        if (bArr == null || bArr.length < i3) {
            c3874e.f14812j = c3874e.f14806d.mo13439e(i3);
        }
        byte[] bArr2 = c3874e.f14812j;
        if (c3874e.f14809g == null) {
            c3874e.f14809g = new short[4096];
        }
        short[] sArr = c3874e.f14809g;
        if (c3874e.f14810h == null) {
            c3874e.f14810h = new byte[4096];
        }
        byte[] bArr3 = c3874e.f14810h;
        if (c3874e.f14811i == null) {
            c3874e.f14811i = new byte[C6553o.C6555a.f24592a];
        }
        byte[] bArr4 = c3874e.f14811i;
        int m17145q = m17145q();
        int i4 = 1 << m17145q;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = m17145q + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = c3874e.f14808f;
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
                i14 = m17144p();
                if (i14 <= 0) {
                    c3874e.f14818p = 3;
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
                    c3874e = this;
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
                    c3874e = this;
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
    private Bitmap m17143o() {
        Boolean bool = this.f14822t;
        Bitmap mo13435a = this.f14806d.mo13435a(this.f14821s, this.f14820r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f14823u);
        mo13435a.setHasAlpha(true);
        return mo13435a;
    }

    /* renamed from: p */
    private int m17144p() {
        int m17145q = m17145q();
        if (m17145q <= 0) {
            return m17145q;
        }
        ByteBuffer byteBuffer = this.f14807e;
        byteBuffer.get(this.f14808f, 0, Math.min(m17145q, byteBuffer.remaining()));
        return m17145q;
    }

    /* renamed from: q */
    private int m17145q() {
        return this.f14807e.get() & 255;
    }

    /* renamed from: s */
    private Bitmap m17146s(C3871b c3871b, C3871b c3871b2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.f14813k;
        int i3 = 0;
        if (c3871b2 == null) {
            Bitmap bitmap2 = this.f14816n;
            if (bitmap2 != null) {
                this.f14806d.mo13437c(bitmap2);
            }
            this.f14816n = null;
            Arrays.fill(iArr, 0);
        }
        if (c3871b2 != null && c3871b2.f14781g == 3 && this.f14816n == null) {
            Arrays.fill(iArr, 0);
        }
        if (c3871b2 != null && (i2 = c3871b2.f14781g) > 0) {
            if (i2 == 2) {
                if (!c3871b.f14780f) {
                    C3872c c3872c = this.f14815m;
                    int i4 = c3872c.f14797l;
                    if (c3871b.f14785k == null || c3872c.f14795j != c3871b.f14782h) {
                        i3 = i4;
                    }
                }
                int i5 = c3871b2.f14778d;
                int i6 = this.f14819q;
                int i7 = i5 / i6;
                int i8 = c3871b2.f14776b / i6;
                int i9 = c3871b2.f14777c / i6;
                int i10 = c3871b2.f14775a / i6;
                int i11 = this.f14821s;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.f14821s;
                }
            } else if (i2 == 3 && (bitmap = this.f14816n) != null) {
                int i16 = this.f14821s;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.f14820r);
            }
        }
        m17142m(c3871b);
        if (c3871b.f14779e || this.f14819q != 1) {
            m17140k(c3871b);
        } else {
            m17141l(c3871b);
        }
        if (this.f14817o && ((i = c3871b.f14781g) == 0 || i == 1)) {
            if (this.f14816n == null) {
                this.f14816n = m17143o();
            }
            Bitmap bitmap3 = this.f14816n;
            int i17 = this.f14821s;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.f14820r);
        }
        Bitmap m17143o = m17143o();
        int i18 = this.f14821s;
        m17143o.setPixels(iArr, 0, i18, 0, 0, i18, this.f14820r);
        return m17143o;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: a */
    public synchronized Bitmap mo12794a() {
        if (this.f14815m.f14788c <= 0 || this.f14814l < 0) {
            String str = f14803a;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f14815m.f14788c + ", framePointer=" + this.f14814l);
            }
            this.f14818p = 1;
        }
        int i = this.f14818p;
        if (i != 1 && i != 2) {
            this.f14818p = 0;
            if (this.f14808f == null) {
                this.f14808f = this.f14806d.mo13439e(255);
            }
            C3871b c3871b = this.f14815m.f14790e.get(this.f14814l);
            int i2 = this.f14814l - 1;
            C3871b c3871b2 = i2 >= 0 ? this.f14815m.f14790e.get(i2) : null;
            int[] iArr = c3871b.f14785k;
            if (iArr == null) {
                iArr = this.f14815m.f14786a;
            }
            this.f14804b = iArr;
            if (iArr == null) {
                String str2 = f14803a;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f14814l);
                }
                this.f14818p = 1;
                return null;
            }
            if (c3871b.f14780f) {
                System.arraycopy(iArr, 0, this.f14805c, 0, iArr.length);
                int[] iArr2 = this.f14805c;
                this.f14804b = iArr2;
                iArr2[c3871b.f14782h] = 0;
                if (c3871b.f14781g == 2 && this.f14814l == 0) {
                    this.f14822t = Boolean.TRUE;
                }
            }
            return m17146s(c3871b, c3871b2);
        }
        String str3 = f14803a;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f14818p);
        }
        return null;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: b */
    public void mo12795b() {
        this.f14814l = (this.f14814l + 1) % this.f14815m.f14788c;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: c */
    public int mo12796c() {
        return this.f14815m.f14788c;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    public void clear() {
        this.f14815m = null;
        byte[] bArr = this.f14812j;
        if (bArr != null) {
            this.f14806d.mo13438d(bArr);
        }
        int[] iArr = this.f14813k;
        if (iArr != null) {
            this.f14806d.mo13440f(iArr);
        }
        Bitmap bitmap = this.f14816n;
        if (bitmap != null) {
            this.f14806d.mo13437c(bitmap);
        }
        this.f14816n = null;
        this.f14807e = null;
        this.f14822t = null;
        byte[] bArr2 = this.f14808f;
        if (bArr2 != null) {
            this.f14806d.mo13438d(bArr2);
        }
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: d */
    public int mo12798d() {
        int i;
        if (this.f14815m.f14788c <= 0 || (i = this.f14814l) < 0) {
            return 0;
        }
        return mo13576n(i);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: e */
    public void mo12799e(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f14823u = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: f */
    public ByteBuffer mo12800f() {
        return this.f14807e;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: g */
    public void mo12801g() {
        this.f14814l = -1;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: h */
    public int mo12802h() {
        return this.f14814l;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: i */
    public int mo12803i() {
        return this.f14807e.limit() + this.f14812j.length + (this.f14813k.length * 4);
    }

    /* renamed from: n */
    public int mo13576n(int i) {
        if (i >= 0) {
            C3872c c3872c = this.f14815m;
            if (i < c3872c.f14788c) {
                return c3872c.f14790e.get(i).f14783i;
            }
        }
        return -1;
    }

    /* renamed from: r */
    public synchronized void mo13577r(C3872c c3872c, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int highestOneBit = Integer.highestOneBit(i);
        this.f14818p = 0;
        this.f14815m = c3872c;
        this.f14814l = -1;
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f14807e = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f14807e.order(ByteOrder.LITTLE_ENDIAN);
        this.f14817o = false;
        Iterator<C3871b> it = c3872c.f14790e.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().f14781g == 3) {
                    this.f14817o = true;
                    break;
                }
            } else {
                break;
            }
        }
        this.f14819q = highestOneBit;
        int i2 = c3872c.f14791f;
        this.f14821s = i2 / highestOneBit;
        int i3 = c3872c.f14792g;
        this.f14820r = i3 / highestOneBit;
        this.f14812j = this.f14806d.mo13439e(i2 * i3);
        this.f14813k = this.f14806d.mo13436b(this.f14821s * this.f14820r);
    }
}
