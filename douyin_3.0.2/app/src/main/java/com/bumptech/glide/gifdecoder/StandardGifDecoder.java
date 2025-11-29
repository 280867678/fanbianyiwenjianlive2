package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.bumptech.glide.gifdecoder.e */
/* loaded from: classes.dex */
public class StandardGifDecoder implements GifDecoder {

    /* renamed from: f */
    private static final String f11383f = "e";

    /* renamed from: g */
    private static final int f11384g = 4096;

    /* renamed from: h */
    private static final int f11385h = -1;

    /* renamed from: i */
    private static final int f11386i = -1;

    /* renamed from: j */
    private static final int f11387j = 4;

    /* renamed from: k */
    private static final int f11388k = 255;
    @ColorInt

    /* renamed from: l */
    private static final int f11389l = 0;

    /* renamed from: A */
    private boolean f11390A;

    /* renamed from: B */
    private int f11391B;

    /* renamed from: C */
    private int f11392C;

    /* renamed from: D */
    private int f11393D;

    /* renamed from: E */
    private int f11394E;
    @Nullable

    /* renamed from: F */
    private Boolean f11395F;
    @NonNull

    /* renamed from: G */
    private Bitmap.Config f11396G;
    @ColorInt

    /* renamed from: m */
    private int[] f11397m;
    @ColorInt

    /* renamed from: n */
    private final int[] f11398n;

    /* renamed from: o */
    private final GifDecoder.AbstractC1752a f11399o;

    /* renamed from: p */
    private ByteBuffer f11400p;

    /* renamed from: q */
    private byte[] f11401q;

    /* renamed from: r */
    private GifHeaderParser f11402r;

    /* renamed from: s */
    private short[] f11403s;

    /* renamed from: t */
    private byte[] f11404t;

    /* renamed from: u */
    private byte[] f11405u;

    /* renamed from: v */
    private byte[] f11406v;
    @ColorInt

    /* renamed from: w */
    private int[] f11407w;

    /* renamed from: x */
    private int f11408x;

    /* renamed from: y */
    private GifHeader f11409y;

    /* renamed from: z */
    private Bitmap f11410z;

    public StandardGifDecoder(@NonNull GifDecoder.AbstractC1752a aVar, GifHeader bVar, ByteBuffer byteBuffer) {
        this(aVar, bVar, byteBuffer, 1);
    }

    public StandardGifDecoder(@NonNull GifDecoder.AbstractC1752a aVar, GifHeader bVar, ByteBuffer byteBuffer, int i) {
        this(aVar);
        mo25391a(bVar, byteBuffer, i);
    }

    public StandardGifDecoder(@NonNull GifDecoder.AbstractC1752a aVar) {
        this.f11398n = new int[256];
        this.f11396G = Bitmap.Config.ARGB_8888;
        this.f11399o = aVar;
        this.f11409y = new GifHeader();
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public int mo25398a() {
        return this.f11409y.f11351h;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: b */
    public int mo25387b() {
        return this.f11409y.f11352i;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @NonNull
    /* renamed from: c */
    public ByteBuffer mo25385c() {
        return this.f11400p;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: d */
    public int mo25383d() {
        return this.f11391B;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: e */
    public void mo25382e() {
        this.f11408x = (this.f11408x + 1) % this.f11409y.f11348e;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public int mo25397a(int i) {
        if (i < 0 || i >= this.f11409y.f11348e) {
            return -1;
        }
        return this.f11409y.f11350g.get(i).f11341m;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: f */
    public int mo25381f() {
        int i;
        if (this.f11409y.f11348e <= 0 || (i = this.f11408x) < 0) {
            return 0;
        }
        return mo25397a(i);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: g */
    public int mo25380g() {
        return this.f11409y.f11348e;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: h */
    public int mo25379h() {
        return this.f11408x;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: i */
    public void mo25378i() {
        this.f11408x = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Deprecated
    /* renamed from: j */
    public int mo25377j() {
        if (this.f11409y.f11358o == -1) {
            return 1;
        }
        return this.f11409y.f11358o;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: k */
    public int mo25376k() {
        return this.f11409y.f11358o;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: l */
    public int mo25375l() {
        if (this.f11409y.f11358o == -1) {
            return 1;
        }
        if (this.f11409y.f11358o == 0) {
            return 0;
        }
        return this.f11409y.f11358o + 1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: m */
    public int mo25374m() {
        return this.f11400p.limit() + this.f11406v.length + (this.f11407w.length * 4);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Nullable
    /* renamed from: n */
    public synchronized Bitmap mo25373n() {
        if (this.f11409y.f11348e <= 0 || this.f11408x < 0) {
            if (Log.isLoggable(f11383f, 3)) {
                String str = f11383f;
                Log.d(str, "Unable to decode frame, frameCount=" + this.f11409y.f11348e + ", framePointer=" + this.f11408x);
            }
            this.f11391B = 1;
        }
        if (!(this.f11391B == 1 || this.f11391B == 2)) {
            this.f11391B = 0;
            if (this.f11401q == null) {
                this.f11401q = this.f11399o.mo24600a(255);
            }
            GifFrame aVar = this.f11409y.f11350g.get(this.f11408x);
            int i = this.f11408x - 1;
            GifFrame aVar2 = i >= 0 ? this.f11409y.f11350g.get(i) : null;
            this.f11397m = aVar.f11343o != null ? aVar.f11343o : this.f11409y.f11346c;
            if (this.f11397m == null) {
                if (Log.isLoggable(f11383f, 3)) {
                    String str2 = f11383f;
                    Log.d(str2, "No valid color table found for frame #" + this.f11408x);
                }
                this.f11391B = 1;
                return null;
            }
            if (aVar.f11338j) {
                System.arraycopy(this.f11397m, 0, this.f11398n, 0, this.f11397m.length);
                this.f11397m = this.f11398n;
                this.f11397m[aVar.f11340l] = 0;
                if (aVar.f11339k == 2 && this.f11408x == 0) {
                    this.f11395F = true;
                }
            }
            return m25393a(aVar, aVar2);
        }
        if (Log.isLoggable(f11383f, 3)) {
            String str3 = f11383f;
            Log.d(str3, "Unable to decode frame, status=" + this.f11391B);
        }
        return null;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public int mo25389a(@Nullable InputStream inputStream, int i) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i > 0 ? i + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr, 0, bArr.length);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.flush();
                mo25388a(byteArrayOutputStream.toByteArray());
            } catch (IOException e) {
                Log.w(f11383f, "Error reading data from stream", e);
            }
        } else {
            this.f11391B = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                Log.w(f11383f, "Error closing stream", e2);
            }
        }
        return this.f11391B;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: o */
    public void mo25372o() {
        this.f11409y = null;
        byte[] bArr = this.f11406v;
        if (bArr != null) {
            this.f11399o.mo24597a(bArr);
        }
        int[] iArr = this.f11407w;
        if (iArr != null) {
            this.f11399o.mo24596a(iArr);
        }
        Bitmap bitmap = this.f11410z;
        if (bitmap != null) {
            this.f11399o.mo24598a(bitmap);
        }
        this.f11410z = null;
        this.f11400p = null;
        this.f11395F = null;
        byte[] bArr2 = this.f11401q;
        if (bArr2 != null) {
            this.f11399o.mo24597a(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized void mo25390a(@NonNull GifHeader bVar, @NonNull byte[] bArr) {
        mo25392a(bVar, ByteBuffer.wrap(bArr));
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized void mo25392a(@NonNull GifHeader bVar, @NonNull ByteBuffer byteBuffer) {
        mo25391a(bVar, byteBuffer, 1);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized void mo25391a(@NonNull GifHeader bVar, @NonNull ByteBuffer byteBuffer, int i) {
        if (i > 0) {
            int highestOneBit = Integer.highestOneBit(i);
            this.f11391B = 0;
            this.f11409y = bVar;
            this.f11408x = -1;
            this.f11400p = byteBuffer.asReadOnlyBuffer();
            this.f11400p.position(0);
            this.f11400p.order(ByteOrder.LITTLE_ENDIAN);
            this.f11390A = false;
            Iterator<GifFrame> it = bVar.f11350g.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().f11339k == 3) {
                        this.f11390A = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f11392C = highestOneBit;
            this.f11394E = bVar.f11351h / highestOneBit;
            this.f11393D = bVar.f11352i / highestOneBit;
            this.f11406v = this.f11399o.mo24600a(bVar.f11351h * bVar.f11352i);
            this.f11407w = this.f11399o.mo24595b(this.f11394E * this.f11393D);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
    }

    @NonNull
    /* renamed from: p */
    private GifHeaderParser m25371p() {
        if (this.f11402r == null) {
            this.f11402r = new GifHeaderParser();
        }
        return this.f11402r;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized int mo25388a(@Nullable byte[] bArr) {
        this.f11409y = m25371p().m25415a(bArr).m25414b();
        if (bArr != null) {
            mo25390a(this.f11409y, bArr);
        }
        return this.f11391B;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public void mo25395a(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f11396G = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* renamed from: a */
    private Bitmap m25393a(GifFrame aVar, GifFrame aVar2) {
        Bitmap bitmap;
        int[] iArr = this.f11407w;
        int i = 0;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.f11410z;
            if (bitmap2 != null) {
                this.f11399o.mo24598a(bitmap2);
            }
            this.f11410z = null;
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && aVar2.f11339k == 3 && this.f11410z == null) {
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && aVar2.f11339k > 0) {
            if (aVar2.f11339k == 2) {
                if (!aVar.f11338j) {
                    i = this.f11409y.f11357n;
                    if (aVar.f11343o == null || this.f11409y.f11355l != aVar.f11340l) {
                    }
                }
                int i2 = aVar2.f11336h / this.f11392C;
                int i3 = aVar2.f11334f / this.f11392C;
                int i4 = aVar2.f11335g / this.f11392C;
                int i5 = aVar2.f11333e / this.f11392C;
                int i6 = this.f11394E;
                int i7 = (i3 * i6) + i5;
                int i8 = (i2 * i6) + i7;
                while (i7 < i8) {
                    int i9 = i7 + i4;
                    for (int i10 = i7; i10 < i9; i10++) {
                        iArr[i10] = i;
                    }
                    i7 += this.f11394E;
                }
            } else if (aVar2.f11339k == 3 && (bitmap = this.f11410z) != null) {
                int i11 = this.f11394E;
                bitmap.getPixels(iArr, 0, i11, 0, 0, i11, this.f11393D);
            }
        }
        m25384c(aVar);
        if (aVar.f11337i || this.f11392C != 1) {
            m25386b(aVar);
        } else {
            m25394a(aVar);
        }
        if (this.f11390A && (aVar.f11339k == 0 || aVar.f11339k == 1)) {
            if (this.f11410z == null) {
                this.f11410z = m25368s();
            }
            Bitmap bitmap3 = this.f11410z;
            int i12 = this.f11394E;
            bitmap3.setPixels(iArr, 0, i12, 0, 0, i12, this.f11393D);
        }
        Bitmap s = m25368s();
        int i13 = this.f11394E;
        s.setPixels(iArr, 0, i13, 0, 0, i13, this.f11393D);
        return s;
    }

    /* renamed from: a */
    private void m25394a(GifFrame aVar) {
        GifFrame aVar2 = aVar;
        int[] iArr = this.f11407w;
        int i = aVar2.f11336h;
        int i2 = aVar2.f11334f;
        int i3 = aVar2.f11335g;
        int i4 = aVar2.f11333e;
        boolean z = this.f11408x == 0;
        int i5 = this.f11394E;
        byte[] bArr = this.f11406v;
        int[] iArr2 = this.f11397m;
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
            int i11 = aVar2.f11335g * i6;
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
            aVar2 = aVar;
        }
        Boolean bool = this.f11395F;
        this.f11395F = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f11395F == null && z && b != -1));
    }

    /* renamed from: b */
    private void m25386b(GifFrame aVar) {
        int[] iArr = this.f11407w;
        int i = aVar.f11334f / this.f11392C;
        int i2 = aVar.f11335g / this.f11392C;
        int i3 = aVar.f11333e / this.f11392C;
        boolean z = this.f11408x == 0;
        int i4 = this.f11392C;
        int i5 = this.f11394E;
        int i6 = this.f11393D;
        byte[] bArr = this.f11406v;
        int[] iArr2 = this.f11397m;
        Boolean bool = this.f11395F;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1;
        int i10 = 8;
        for (int i11 = aVar.f11336h / this.f11392C; i8 < i11; i11 = i11) {
            if (aVar.f11337i) {
                if (i7 >= i11) {
                    i9++;
                    switch (i9) {
                        case 2:
                            i7 = 4;
                            break;
                        case 3:
                            i7 = 2;
                            i10 = 4;
                            break;
                        case 4:
                            i7 = 1;
                            i10 = 2;
                            break;
                    }
                }
                i7 += i10;
            } else {
                i7 = i7;
                i7 = i8;
            }
            int i12 = i7 + i;
            boolean z2 = i4 == 1;
            if (i12 < i6) {
                int i13 = i12 * i5;
                int i14 = i13 + i3;
                i = i;
                int i15 = i14 + i2;
                int i16 = i13 + i5;
                if (i16 < i15) {
                    i15 = i16;
                }
                i2 = i2;
                int i17 = i8 * i4 * aVar.f11335g;
                if (z2) {
                    for (int i18 = i14; i18 < i15; i18++) {
                        int i19 = iArr2[bArr[i17] & 255];
                        if (i19 != 0) {
                            iArr[i18] = i19;
                        } else if (z && bool == null) {
                            bool = true;
                        }
                        i17 += i4;
                    }
                } else {
                    int i20 = ((i15 - i14) * i4) + i17;
                    int i21 = i14;
                    while (i21 < i15) {
                        int a = m25396a(i17, i20, aVar.f11335g);
                        if (a != 0) {
                            iArr[i21] = a;
                        } else if (z && bool == null) {
                            bool = true;
                        }
                        i17 += i4;
                        i21++;
                        i15 = i15;
                    }
                }
            } else {
                i = i;
                i2 = i2;
            }
            i8++;
        }
        if (this.f11395F == null) {
            this.f11395F = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    @ColorInt
    /* renamed from: a */
    private int m25396a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f11392C + i; i9++) {
            byte[] bArr = this.f11406v;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f11397m[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f11392C + i11; i12++) {
            byte[] bArr2 = this.f11406v;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f11397m[bArr2[i12] & 255];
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

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private void m25384c(GifFrame aVar) {
        int i;
        byte b;
        short s;
        StandardGifDecoder eVar = this;
        if (aVar != null) {
            eVar.f11400p.position(aVar.f11342n);
        }
        int i2 = aVar == null ? eVar.f11409y.f11351h * eVar.f11409y.f11352i : aVar.f11336h * aVar.f11335g;
        byte[] bArr = eVar.f11406v;
        if (bArr == null || bArr.length < i2) {
            eVar.f11406v = eVar.f11399o.mo24600a(i2);
        }
        byte[] bArr2 = eVar.f11406v;
        if (eVar.f11403s == null) {
            eVar.f11403s = new short[4096];
        }
        short[] sArr = eVar.f11403s;
        if (eVar.f11404t == null) {
            eVar.f11404t = new byte[4096];
        }
        byte[] bArr3 = eVar.f11404t;
        if (eVar.f11405u == null) {
            eVar.f11405u = new byte[FragmentTransaction.f5137L];
        }
        byte[] bArr4 = eVar.f11405u;
        int q = m25370q();
        int i3 = 1 << q;
        int i4 = i3 + 1;
        int i5 = i3 + 2;
        int i6 = q + 1;
        int i7 = (1 << i6) - 1;
        int i8 = 0;
        for (int i9 = 0; i9 < i3; i9++) {
            sArr[i9] = 0;
            bArr3[i9] = (byte) i9;
        }
        byte[] bArr5 = eVar.f11401q;
        int i10 = i6;
        int i11 = i5;
        int i12 = i7;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = -1;
        int i19 = 0;
        int i20 = 0;
        while (true) {
            if (i8 >= i2) {
                i = i17;
                b = 0;
                break;
            }
            if (i13 == 0) {
                i13 = m25369r();
                if (i13 <= 0) {
                    eVar.f11391B = 3;
                    i = i17;
                    b = 0;
                    break;
                }
                i16 = 0;
            }
            i15 += (bArr5[i16] & 255) << i14;
            int i21 = i14 + 8;
            i16++;
            i13--;
            int i22 = i17;
            int i23 = i8;
            while (true) {
                if (i21 < i10) {
                    i10 = i10;
                    i19 = i19;
                    i8 = i23;
                    i17 = i22;
                    i14 = i21;
                    i11 = i11;
                    i18 = i18;
                    eVar = this;
                    break;
                }
                int i24 = i15 & i12;
                i15 >>= i10;
                i21 -= i10;
                if (i24 == i3) {
                    i10 = i6;
                    i11 = i5;
                    i12 = i7;
                    i18 = -1;
                } else if (i24 == i4) {
                    i14 = i21;
                    i10 = i10;
                    i8 = i23;
                    i17 = i22;
                    i11 = i11;
                    i19 = i19;
                    i18 = i18;
                    break;
                } else if (i18 == -1) {
                    bArr2[i22] = bArr3[i24];
                    i22++;
                    i23++;
                    i18 = i24;
                    i19 = i18;
                    eVar = this;
                } else {
                    i11 = i11;
                    if (i24 >= i11) {
                        i21 = i21;
                        bArr4[i20] = (byte) i19;
                        i20++;
                        s = i18;
                    } else {
                        i21 = i21;
                        s = i24;
                    }
                    while (s >= i3) {
                        bArr4[i20] = bArr3[s];
                        i20++;
                        s = sArr[s];
                    }
                    int i25 = bArr3[s] & 255;
                    byte b2 = (byte) i25;
                    bArr2[i22] = b2;
                    i22++;
                    i23++;
                    while (i20 > 0) {
                        i20--;
                        bArr2[i22] = bArr4[i20];
                        i22++;
                        i23++;
                    }
                    if (i11 < 4096) {
                        sArr[i11] = (short) i18;
                        bArr3[i11] = b2;
                        i11++;
                        if ((i11 & i12) == 0 && i11 < 4096) {
                            i10++;
                            i12 += i11;
                        }
                    }
                    i18 = i24;
                    i6 = i6;
                    i19 = i25;
                    eVar = this;
                }
            }
        }
        Arrays.fill(bArr2, i, i2, b);
    }

    /* renamed from: q */
    private int m25370q() {
        return this.f11400p.get() & 255;
    }

    /* renamed from: r */
    private int m25369r() {
        int q = m25370q();
        if (q <= 0) {
            return q;
        }
        ByteBuffer byteBuffer = this.f11400p;
        byteBuffer.get(this.f11401q, 0, Math.min(q, byteBuffer.remaining()));
        return q;
    }

    /* renamed from: s */
    private Bitmap m25368s() {
        Boolean bool = this.f11395F;
        Bitmap a = this.f11399o.mo24599a(this.f11394E, this.f11393D, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f11396G);
        a.setHasAlpha(true);
        return a;
    }
}
