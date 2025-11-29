package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public class StandardGifDecoder implements GifDecoder {

    /* renamed from: a */
    public static final String f11350a = "StandardGifDecoder";
    @ColorInt

    /* renamed from: b */
    public int[] f11351b;
    @ColorInt

    /* renamed from: c */
    public final int[] f11352c;

    /* renamed from: d */
    public final GifDecoder.BitmapProvider f11353d;

    /* renamed from: e */
    public ByteBuffer f11354e;

    /* renamed from: f */
    public byte[] f11355f;

    /* renamed from: g */
    public short[] f11356g;

    /* renamed from: h */
    public byte[] f11357h;

    /* renamed from: i */
    public byte[] f11358i;

    /* renamed from: j */
    public byte[] f11359j;
    @ColorInt

    /* renamed from: k */
    public int[] f11360k;

    /* renamed from: l */
    public int f11361l;

    /* renamed from: m */
    public GifHeader f11362m;

    /* renamed from: n */
    public Bitmap f11363n;

    /* renamed from: o */
    public boolean f11364o;

    /* renamed from: p */
    public int f11365p;

    /* renamed from: q */
    public int f11366q;

    /* renamed from: r */
    public int f11367r;

    /* renamed from: s */
    public int f11368s;
    @Nullable

    /* renamed from: t */
    public Boolean f11369t;
    @NonNull

    /* renamed from: u */
    public Bitmap.Config f11370u;

    public StandardGifDecoder(@NonNull GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer, int i) {
        this(bitmapProvider);
        m33049a(gifHeader, byteBuffer, i);
    }

    /* renamed from: a */
    public int m33054a(int i) {
        if (i >= 0) {
            GifHeader gifHeader = this.f11362m;
            if (i < gifHeader.f11335c) {
                return gifHeader.f11337e.get(i).f11330i;
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void advance() {
        this.f11361l = (this.f11361l + 1) % this.f11362m.f11335c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: b */
    public int mo33048b() {
        return this.f11362m.f11335c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: c */
    public int mo33046c() {
        int i;
        if (this.f11362m.f11335c <= 0 || (i = this.f11361l) < 0) {
            return 0;
        }
        return m33054a(i);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void clear() {
        this.f11362m = null;
        byte[] bArr = this.f11359j;
        if (bArr != null) {
            this.f11353d.mo32424a(bArr);
        }
        int[] iArr = this.f11360k;
        if (iArr != null) {
            this.f11353d.mo32423a(iArr);
        }
        Bitmap bitmap = this.f11363n;
        if (bitmap != null) {
            this.f11353d.mo32425a(bitmap);
        }
        this.f11363n = null;
        this.f11354e = null;
        this.f11369t = null;
        byte[] bArr2 = this.f11355f;
        if (bArr2 != null) {
            this.f11353d.mo32424a(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: d */
    public void mo33044d() {
        this.f11361l = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: e */
    public int mo33043e() {
        return this.f11361l;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: f */
    public int mo33042f() {
        return this.f11354e.limit() + this.f11359j.length + (this.f11360k.length * 4);
    }

    /* renamed from: g */
    public final Bitmap m33041g() {
        Boolean bool = this.f11369t;
        Bitmap a = this.f11353d.mo32426a(this.f11368s, this.f11367r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f11370u);
        a.setHasAlpha(true);
        return a;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @NonNull
    public ByteBuffer getData() {
        return this.f11354e;
    }

    /* renamed from: h */
    public final int m33040h() {
        int i = m33039i();
        if (i <= 0) {
            return i;
        }
        ByteBuffer byteBuffer = this.f11354e;
        byteBuffer.get(this.f11355f, 0, Math.min(i, byteBuffer.remaining()));
        return i;
    }

    /* renamed from: i */
    public final int m33039i() {
        return this.f11354e.get() & 255;
    }

    /* renamed from: b */
    public final void m33047b(GifFrame gifFrame) {
        GifFrame gifFrame2 = gifFrame;
        int[] iArr = this.f11360k;
        int i = gifFrame2.f11325d;
        int i2 = gifFrame2.f11323b;
        int i3 = gifFrame2.f11324c;
        int i4 = gifFrame2.f11322a;
        boolean z = this.f11361l == 0;
        int i5 = this.f11368s;
        byte[] bArr = this.f11359j;
        int[] iArr2 = this.f11351b;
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
            int i11 = gifFrame2.f11324c * i6;
            for (int i12 = i8; i12 < i9; i12++) {
                byte b2 = bArr[i11];
                int i13 = b2 & 255;
                if (i13 != b) {
                    int i14 = iArr2[i13];
                    if (i14 != 0) {
                        iArr[i12] = i14;
                    } else {
                        b = b2;
                    }
                }
                i11++;
            }
            i6++;
            gifFrame2 = gifFrame;
        }
        Boolean bool = this.f11369t;
        this.f11369t = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f11369t == null && z && b != -1));
    }

    public StandardGifDecoder(@NonNull GifDecoder.BitmapProvider bitmapProvider) {
        this.f11352c = new int[256];
        this.f11370u = Bitmap.Config.ARGB_8888;
        this.f11353d = bitmapProvider;
        this.f11362m = new GifHeader();
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Nullable
    /* renamed from: a */
    public synchronized Bitmap mo33055a() {
        if (this.f11362m.f11335c <= 0 || this.f11361l < 0) {
            if (Log.isLoggable(f11350a, 3)) {
                String str = f11350a;
                Log.d(str, "Unable to decode frame, frameCount=" + this.f11362m.f11335c + ", framePointer=" + this.f11361l);
            }
            this.f11365p = 1;
        }
        if (!(this.f11365p == 1 || this.f11365p == 2)) {
            this.f11365p = 0;
            if (this.f11355f == null) {
                this.f11355f = this.f11353d.mo32427a(255);
            }
            GifFrame gifFrame = this.f11362m.f11337e.get(this.f11361l);
            int i = this.f11361l - 1;
            GifFrame gifFrame2 = i >= 0 ? this.f11362m.f11337e.get(i) : null;
            this.f11351b = gifFrame.f11332k != null ? gifFrame.f11332k : this.f11362m.f11333a;
            if (this.f11351b == null) {
                if (Log.isLoggable(f11350a, 3)) {
                    String str2 = f11350a;
                    Log.d(str2, "No valid color table found for frame #" + this.f11361l);
                }
                this.f11365p = 1;
                return null;
            }
            if (gifFrame.f11327f) {
                System.arraycopy(this.f11351b, 0, this.f11352c, 0, this.f11351b.length);
                this.f11351b = this.f11352c;
                this.f11351b[gifFrame.f11329h] = 0;
                if (gifFrame.f11328g == 2 && this.f11361l == 0) {
                    this.f11369t = true;
                }
            }
            return m33050a(gifFrame, gifFrame2);
        }
        if (Log.isLoggable(f11350a, 3)) {
            String str3 = f11350a;
            Log.d(str3, "Unable to decode frame, status=" + this.f11365p);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final void m33045c(GifFrame gifFrame) {
        int i;
        int i2;
        int i3;
        short s;
        StandardGifDecoder standardGifDecoder = this;
        if (gifFrame != null) {
            standardGifDecoder.f11354e.position(gifFrame.f11331j);
        }
        if (gifFrame == null) {
            GifHeader gifHeader = standardGifDecoder.f11362m;
            i = gifHeader.f11338f;
            i2 = gifHeader.f11339g;
        } else {
            i = gifFrame.f11324c;
            i2 = gifFrame.f11325d;
        }
        int i4 = i * i2;
        byte[] bArr = standardGifDecoder.f11359j;
        if (bArr == null || bArr.length < i4) {
            standardGifDecoder.f11359j = standardGifDecoder.f11353d.mo32427a(i4);
        }
        byte[] bArr2 = standardGifDecoder.f11359j;
        if (standardGifDecoder.f11356g == null) {
            standardGifDecoder.f11356g = new short[4096];
        }
        short[] sArr = standardGifDecoder.f11356g;
        if (standardGifDecoder.f11357h == null) {
            standardGifDecoder.f11357h = new byte[4096];
        }
        byte[] bArr3 = standardGifDecoder.f11357h;
        if (standardGifDecoder.f11358i == null) {
            standardGifDecoder.f11358i = new byte[4097];
        }
        byte[] bArr4 = standardGifDecoder.f11358i;
        int i5 = m33039i();
        int i6 = 1 << i5;
        int i7 = i6 + 1;
        int i8 = i6 + 2;
        int i9 = i5 + 1;
        int i10 = (1 << i9) - 1;
        int i11 = 0;
        for (int i12 = 0; i12 < i6; i12++) {
            sArr[i12] = 0;
            bArr3[i12] = (byte) i12;
        }
        byte[] bArr5 = standardGifDecoder.f11355f;
        int i13 = i9;
        int i14 = i8;
        int i15 = i10;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = -1;
        int i22 = 0;
        int i23 = 0;
        while (true) {
            if (i11 >= i4) {
                break;
            }
            if (i16 == 0) {
                i16 = m33040h();
                if (i16 <= 0) {
                    standardGifDecoder.f11365p = 3;
                    break;
                }
                i19 = 0;
            }
            i18 += (bArr5[i19] & 255) << i17;
            int i24 = i17 + 8;
            i19++;
            i16--;
            int i25 = i21;
            int i26 = i22;
            int i27 = i14;
            int i28 = i20;
            int i29 = i11;
            int i30 = i13;
            while (true) {
                if (i24 < i30) {
                    i17 = i24;
                    i14 = i27;
                    i22 = i26;
                    i13 = i30;
                    i11 = i29;
                    i20 = i28;
                    i21 = i25;
                    standardGifDecoder = this;
                    break;
                }
                int i31 = i18 & i15;
                i18 >>= i30;
                i24 -= i30;
                if (i31 == i6) {
                    i30 = i9;
                    i27 = i8;
                    i15 = i10;
                    i25 = -1;
                } else if (i31 == i7) {
                    i17 = i24;
                    i13 = i30;
                    i11 = i29;
                    i20 = i28;
                    i14 = i27;
                    i22 = i26;
                    i21 = i25;
                    break;
                } else if (i25 == -1) {
                    bArr2[i28] = bArr3[i31];
                    i28++;
                    i29++;
                    standardGifDecoder = this;
                    i25 = i31;
                    i26 = i25;
                } else {
                    int i32 = i27;
                    if (i31 >= i32) {
                        i3 = i24;
                        bArr4[i23] = (byte) i26;
                        i23++;
                        s = i25;
                    } else {
                        i3 = i24;
                        s = i31;
                    }
                    while (s >= i6) {
                        bArr4[i23] = bArr3[s];
                        i23++;
                        s = sArr[s];
                    }
                    int i33 = bArr3[s] & 255;
                    i9 = i9;
                    byte b = (byte) i33;
                    bArr2[i28] = b;
                    while (true) {
                        i28++;
                        i29++;
                        if (i23 <= 0) {
                            break;
                        }
                        i23--;
                        bArr2[i28] = bArr4[i23];
                    }
                    if (i32 < 4096) {
                        sArr[i32] = (short) i25;
                        bArr3[i32] = b;
                        i32++;
                        if ((i32 & i15) == 0 && i32 < 4096) {
                            i30++;
                            i15 += i32;
                        }
                    }
                    i25 = i31;
                    i24 = i3;
                    i26 = i33;
                    i27 = i32;
                    standardGifDecoder = this;
                }
            }
        }
        Arrays.fill(bArr2, i20, i4, (byte) 0);
    }

    /* renamed from: a */
    public synchronized void m33049a(@NonNull GifHeader gifHeader, @NonNull ByteBuffer byteBuffer, int i) {
        if (i > 0) {
            int highestOneBit = Integer.highestOneBit(i);
            this.f11365p = 0;
            this.f11362m = gifHeader;
            this.f11361l = -1;
            this.f11354e = byteBuffer.asReadOnlyBuffer();
            this.f11354e.position(0);
            this.f11354e.order(ByteOrder.LITTLE_ENDIAN);
            this.f11364o = false;
            Iterator<GifFrame> it = gifHeader.f11337e.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().f11328g == 3) {
                        this.f11364o = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f11366q = highestOneBit;
            this.f11368s = gifHeader.f11338f / highestOneBit;
            this.f11367r = gifHeader.f11339g / highestOneBit;
            this.f11359j = this.f11353d.mo32427a(gifHeader.f11338f * gifHeader.f11339g);
            this.f11360k = this.f11353d.mo32422b(this.f11368s * this.f11367r);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public void mo33052a(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f11370u = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* renamed from: a */
    public final Bitmap m33050a(GifFrame gifFrame, GifFrame gifFrame2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.f11360k;
        int i3 = 0;
        if (gifFrame2 == null) {
            Bitmap bitmap2 = this.f11363n;
            if (bitmap2 != null) {
                this.f11353d.mo32425a(bitmap2);
            }
            this.f11363n = null;
            Arrays.fill(iArr, 0);
        }
        if (gifFrame2 != null && gifFrame2.f11328g == 3 && this.f11363n == null) {
            Arrays.fill(iArr, 0);
        }
        if (gifFrame2 != null && (i2 = gifFrame2.f11328g) > 0) {
            if (i2 == 2) {
                if (!gifFrame.f11327f) {
                    GifHeader gifHeader = this.f11362m;
                    i3 = gifHeader.f11344l;
                    if (gifFrame.f11332k == null || gifHeader.f11342j != gifFrame.f11329h) {
                    }
                }
                int i4 = gifFrame2.f11325d;
                int i5 = this.f11366q;
                int i6 = i4 / i5;
                int i7 = gifFrame2.f11323b / i5;
                int i8 = gifFrame2.f11324c / i5;
                int i9 = gifFrame2.f11322a / i5;
                int i10 = this.f11368s;
                int i11 = (i7 * i10) + i9;
                int i12 = (i6 * i10) + i11;
                while (i11 < i12) {
                    int i13 = i11 + i8;
                    for (int i14 = i11; i14 < i13; i14++) {
                        iArr[i14] = i3;
                    }
                    i11 += this.f11368s;
                }
            } else if (i2 == 3 && (bitmap = this.f11363n) != null) {
                int i15 = this.f11368s;
                bitmap.getPixels(iArr, 0, i15, 0, 0, i15, this.f11367r);
            }
        }
        m33045c(gifFrame);
        if (gifFrame.f11326e || this.f11366q != 1) {
            m33051a(gifFrame);
        } else {
            m33047b(gifFrame);
        }
        if (this.f11364o && ((i = gifFrame.f11328g) == 0 || i == 1)) {
            if (this.f11363n == null) {
                this.f11363n = m33041g();
            }
            Bitmap bitmap3 = this.f11363n;
            int i16 = this.f11368s;
            bitmap3.setPixels(iArr, 0, i16, 0, 0, i16, this.f11367r);
        }
        Bitmap g = m33041g();
        int i17 = this.f11368s;
        g.setPixels(iArr, 0, i17, 0, 0, i17, this.f11367r);
        return g;
    }

    /* renamed from: a */
    public final void m33051a(GifFrame gifFrame) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.f11360k;
        int i6 = gifFrame.f11325d;
        int i7 = this.f11366q;
        int i8 = i6 / i7;
        int i9 = gifFrame.f11323b / i7;
        int i10 = gifFrame.f11324c / i7;
        int i11 = gifFrame.f11322a / i7;
        Boolean bool = true;
        boolean z = this.f11361l == 0;
        int i12 = this.f11366q;
        int i13 = this.f11368s;
        int i14 = this.f11367r;
        byte[] bArr = this.f11359j;
        int[] iArr2 = this.f11351b;
        Boolean bool2 = this.f11369t;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        int i18 = 8;
        while (i15 < i8) {
            Boolean bool3 = bool;
            if (gifFrame.f11326e) {
                if (i16 >= i8) {
                    i = i8;
                    i5 = i17 + 1;
                    if (i5 == 2) {
                        i16 = 4;
                    } else if (i5 == 3) {
                        i16 = 2;
                        i18 = 4;
                    } else if (i5 == 4) {
                        i16 = 1;
                        i18 = 2;
                    }
                } else {
                    i = i8;
                    i5 = i17;
                }
                i2 = i16 + i18;
                i17 = i5;
            } else {
                i = i8;
                i2 = i16;
                i16 = i15;
            }
            int i19 = i16 + i9;
            boolean z2 = i12 == 1;
            if (i19 < i14) {
                int i20 = i19 * i13;
                int i21 = i20 + i11;
                int i22 = i21 + i10;
                int i23 = i20 + i13;
                if (i23 < i22) {
                    i22 = i23;
                }
                i3 = i9;
                int i24 = i15 * i12 * gifFrame.f11324c;
                if (z2) {
                    for (int i25 = i21; i25 < i22; i25++) {
                        i10 = i10;
                        int i26 = iArr2[bArr[i24] & 255];
                        if (i26 != 0) {
                            iArr[i25] = i26;
                        } else if (z && bool2 == null) {
                            bool2 = bool3;
                        }
                        i24 += i12;
                    }
                } else {
                    i4 = i10;
                    int i27 = ((i22 - i21) * i12) + i24;
                    for (int i28 = i21; i28 < i22; i28++) {
                        i22 = i22;
                        int a = m33053a(i24, i27, gifFrame.f11324c);
                        if (a != 0) {
                            iArr[i28] = a;
                        } else if (z && bool2 == null) {
                            bool2 = bool3;
                        }
                        i24 += i12;
                    }
                    i15++;
                    i16 = i2;
                    i10 = i4;
                    bool = bool3;
                    i8 = i;
                    i9 = i3;
                }
            } else {
                i3 = i9;
            }
            i4 = i10;
            i15++;
            i16 = i2;
            i10 = i4;
            bool = bool3;
            i8 = i;
            i9 = i3;
        }
        if (this.f11369t == null) {
            this.f11369t = Boolean.valueOf(bool2 == null ? false : bool2.booleanValue());
        }
    }

    @ColorInt
    /* renamed from: a */
    public final int m33053a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f11366q + i; i9++) {
            byte[] bArr = this.f11359j;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f11351b[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f11366q + i11; i12++) {
            byte[] bArr2 = this.f11359j;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f11351b[bArr2[i12] & 255];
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
}
