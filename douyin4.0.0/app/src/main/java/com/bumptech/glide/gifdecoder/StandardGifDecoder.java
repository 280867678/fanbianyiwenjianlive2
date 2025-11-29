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
    private static final String f13127f = "e";

    /* renamed from: g */
    private static final int f13128g = 4096;

    /* renamed from: h */
    private static final int f13129h = -1;

    /* renamed from: i */
    private static final int f13130i = -1;

    /* renamed from: j */
    private static final int f13131j = 4;

    /* renamed from: k */
    private static final int f13132k = 255;
    @ColorInt

    /* renamed from: l */
    private static final int f13133l = 0;

    /* renamed from: A */
    private boolean f13134A;

    /* renamed from: B */
    private int f13135B;

    /* renamed from: C */
    private int f13136C;

    /* renamed from: D */
    private int f13137D;

    /* renamed from: E */
    private int f13138E;
    @Nullable

    /* renamed from: F */
    private Boolean f13139F;
    @NonNull

    /* renamed from: G */
    private Bitmap.Config f13140G;
    @ColorInt

    /* renamed from: m */
    private int[] f13141m;
    @ColorInt

    /* renamed from: n */
    private final int[] f13142n;

    /* renamed from: o */
    private final GifDecoder.AbstractC2036a f13143o;

    /* renamed from: p */
    private ByteBuffer f13144p;

    /* renamed from: q */
    private byte[] f13145q;

    /* renamed from: r */
    private GifHeaderParser f13146r;

    /* renamed from: s */
    private short[] f13147s;

    /* renamed from: t */
    private byte[] f13148t;

    /* renamed from: u */
    private byte[] f13149u;

    /* renamed from: v */
    private byte[] f13150v;
    @ColorInt

    /* renamed from: w */
    private int[] f13151w;

    /* renamed from: x */
    private int f13152x;

    /* renamed from: y */
    private GifHeader f13153y;

    /* renamed from: z */
    private Bitmap f13154z;

    public StandardGifDecoder(@NonNull GifDecoder.AbstractC2036a aVar, GifHeader bVar, ByteBuffer byteBuffer) {
        this(aVar, bVar, byteBuffer, 1);
    }

    public StandardGifDecoder(@NonNull GifDecoder.AbstractC2036a aVar, GifHeader bVar, ByteBuffer byteBuffer, int i) {
        this(aVar);
        mo28524a(bVar, byteBuffer, i);
    }

    public StandardGifDecoder(@NonNull GifDecoder.AbstractC2036a aVar) {
        this.f13142n = new int[256];
        this.f13140G = Bitmap.Config.ARGB_8888;
        this.f13143o = aVar;
        this.f13153y = new GifHeader();
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public int mo28531a() {
        return this.f13153y.f13095h;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: b */
    public int mo28520b() {
        return this.f13153y.f13096i;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @NonNull
    /* renamed from: c */
    public ByteBuffer mo28518c() {
        return this.f13144p;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: d */
    public int mo28516d() {
        return this.f13135B;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: e */
    public void mo28515e() {
        this.f13152x = (this.f13152x + 1) % this.f13153y.f13092e;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public int mo28530a(int i) {
        if (i < 0 || i >= this.f13153y.f13092e) {
            return -1;
        }
        return this.f13153y.f13094g.get(i).f13085m;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: f */
    public int mo28514f() {
        int i;
        if (this.f13153y.f13092e <= 0 || (i = this.f13152x) < 0) {
            return 0;
        }
        return mo28530a(i);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: g */
    public int mo28513g() {
        return this.f13153y.f13092e;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: h */
    public int mo28512h() {
        return this.f13152x;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: i */
    public void mo28511i() {
        this.f13152x = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Deprecated
    /* renamed from: j */
    public int mo28510j() {
        if (this.f13153y.f13102o == -1) {
            return 1;
        }
        return this.f13153y.f13102o;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: k */
    public int mo28509k() {
        return this.f13153y.f13102o;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: l */
    public int mo28508l() {
        if (this.f13153y.f13102o == -1) {
            return 1;
        }
        if (this.f13153y.f13102o == 0) {
            return 0;
        }
        return this.f13153y.f13102o + 1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: m */
    public int mo28507m() {
        return this.f13144p.limit() + this.f13150v.length + (this.f13151w.length * 4);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Nullable
    /* renamed from: n */
    public synchronized Bitmap mo28506n() {
        if (this.f13153y.f13092e <= 0 || this.f13152x < 0) {
            if (Log.isLoggable(f13127f, 3)) {
                String str = f13127f;
                Log.d(str, "Unable to decode frame, frameCount=" + this.f13153y.f13092e + ", framePointer=" + this.f13152x);
            }
            this.f13135B = 1;
        }
        if (!(this.f13135B == 1 || this.f13135B == 2)) {
            this.f13135B = 0;
            if (this.f13145q == null) {
                this.f13145q = this.f13143o.mo27733a(255);
            }
            GifFrame aVar = this.f13153y.f13094g.get(this.f13152x);
            int i = this.f13152x - 1;
            GifFrame aVar2 = i >= 0 ? this.f13153y.f13094g.get(i) : null;
            this.f13141m = aVar.f13087o != null ? aVar.f13087o : this.f13153y.f13090c;
            if (this.f13141m == null) {
                if (Log.isLoggable(f13127f, 3)) {
                    String str2 = f13127f;
                    Log.d(str2, "No valid color table found for frame #" + this.f13152x);
                }
                this.f13135B = 1;
                return null;
            }
            if (aVar.f13082j) {
                System.arraycopy(this.f13141m, 0, this.f13142n, 0, this.f13141m.length);
                this.f13141m = this.f13142n;
                this.f13141m[aVar.f13084l] = 0;
                if (aVar.f13083k == 2 && this.f13152x == 0) {
                    this.f13139F = true;
                }
            }
            return m28526a(aVar, aVar2);
        }
        if (Log.isLoggable(f13127f, 3)) {
            String str3 = f13127f;
            Log.d(str3, "Unable to decode frame, status=" + this.f13135B);
        }
        return null;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public int mo28522a(@Nullable InputStream inputStream, int i) {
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
                mo28521a(byteArrayOutputStream.toByteArray());
            } catch (IOException e) {
                Log.w(f13127f, "Error reading data from stream", e);
            }
        } else {
            this.f13135B = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                Log.w(f13127f, "Error closing stream", e2);
            }
        }
        return this.f13135B;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: o */
    public void mo28505o() {
        this.f13153y = null;
        byte[] bArr = this.f13150v;
        if (bArr != null) {
            this.f13143o.mo27730a(bArr);
        }
        int[] iArr = this.f13151w;
        if (iArr != null) {
            this.f13143o.mo27729a(iArr);
        }
        Bitmap bitmap = this.f13154z;
        if (bitmap != null) {
            this.f13143o.mo27731a(bitmap);
        }
        this.f13154z = null;
        this.f13144p = null;
        this.f13139F = null;
        byte[] bArr2 = this.f13145q;
        if (bArr2 != null) {
            this.f13143o.mo27730a(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized void mo28523a(@NonNull GifHeader bVar, @NonNull byte[] bArr) {
        mo28525a(bVar, ByteBuffer.wrap(bArr));
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized void mo28525a(@NonNull GifHeader bVar, @NonNull ByteBuffer byteBuffer) {
        mo28524a(bVar, byteBuffer, 1);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized void mo28524a(@NonNull GifHeader bVar, @NonNull ByteBuffer byteBuffer, int i) {
        if (i > 0) {
            int highestOneBit = Integer.highestOneBit(i);
            this.f13135B = 0;
            this.f13153y = bVar;
            this.f13152x = -1;
            this.f13144p = byteBuffer.asReadOnlyBuffer();
            this.f13144p.position(0);
            this.f13144p.order(ByteOrder.LITTLE_ENDIAN);
            this.f13134A = false;
            Iterator<GifFrame> it = bVar.f13094g.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().f13083k == 3) {
                        this.f13134A = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f13136C = highestOneBit;
            this.f13138E = bVar.f13095h / highestOneBit;
            this.f13137D = bVar.f13096i / highestOneBit;
            this.f13150v = this.f13143o.mo27733a(bVar.f13095h * bVar.f13096i);
            this.f13151w = this.f13143o.mo27728b(this.f13138E * this.f13137D);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
    }

    @NonNull
    /* renamed from: p */
    private GifHeaderParser m28504p() {
        if (this.f13146r == null) {
            this.f13146r = new GifHeaderParser();
        }
        return this.f13146r;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public synchronized int mo28521a(@Nullable byte[] bArr) {
        this.f13153y = m28504p().m28548a(bArr).m28547b();
        if (bArr != null) {
            mo28523a(this.f13153y, bArr);
        }
        return this.f13135B;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /* renamed from: a */
    public void mo28528a(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f13140G = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* renamed from: a */
    private Bitmap m28526a(GifFrame aVar, GifFrame aVar2) {
        Bitmap bitmap;
        int[] iArr = this.f13151w;
        int i = 0;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.f13154z;
            if (bitmap2 != null) {
                this.f13143o.mo27731a(bitmap2);
            }
            this.f13154z = null;
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && aVar2.f13083k == 3 && this.f13154z == null) {
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && aVar2.f13083k > 0) {
            if (aVar2.f13083k == 2) {
                if (!aVar.f13082j) {
                    i = this.f13153y.f13101n;
                    if (aVar.f13087o == null || this.f13153y.f13099l != aVar.f13084l) {
                    }
                }
                int i2 = aVar2.f13080h / this.f13136C;
                int i3 = aVar2.f13078f / this.f13136C;
                int i4 = aVar2.f13079g / this.f13136C;
                int i5 = aVar2.f13077e / this.f13136C;
                int i6 = this.f13138E;
                int i7 = (i3 * i6) + i5;
                int i8 = (i2 * i6) + i7;
                while (i7 < i8) {
                    int i9 = i7 + i4;
                    for (int i10 = i7; i10 < i9; i10++) {
                        iArr[i10] = i;
                    }
                    i7 += this.f13138E;
                }
            } else if (aVar2.f13083k == 3 && (bitmap = this.f13154z) != null) {
                int i11 = this.f13138E;
                bitmap.getPixels(iArr, 0, i11, 0, 0, i11, this.f13137D);
            }
        }
        m28517c(aVar);
        if (aVar.f13081i || this.f13136C != 1) {
            m28519b(aVar);
        } else {
            m28527a(aVar);
        }
        if (this.f13134A && (aVar.f13083k == 0 || aVar.f13083k == 1)) {
            if (this.f13154z == null) {
                this.f13154z = m28501s();
            }
            Bitmap bitmap3 = this.f13154z;
            int i12 = this.f13138E;
            bitmap3.setPixels(iArr, 0, i12, 0, 0, i12, this.f13137D);
        }
        Bitmap s = m28501s();
        int i13 = this.f13138E;
        s.setPixels(iArr, 0, i13, 0, 0, i13, this.f13137D);
        return s;
    }

    /* renamed from: a */
    private void m28527a(GifFrame aVar) {
        GifFrame aVar2 = aVar;
        int[] iArr = this.f13151w;
        int i = aVar2.f13080h;
        int i2 = aVar2.f13078f;
        int i3 = aVar2.f13079g;
        int i4 = aVar2.f13077e;
        boolean z = this.f13152x == 0;
        int i5 = this.f13138E;
        byte[] bArr = this.f13150v;
        int[] iArr2 = this.f13141m;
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
            int i11 = aVar2.f13079g * i6;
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
        Boolean bool = this.f13139F;
        this.f13139F = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f13139F == null && z && b != -1));
    }

    /* renamed from: b */
    private void m28519b(GifFrame aVar) {
        int[] iArr = this.f13151w;
        int i = aVar.f13078f / this.f13136C;
        int i2 = aVar.f13079g / this.f13136C;
        int i3 = aVar.f13077e / this.f13136C;
        boolean z = this.f13152x == 0;
        int i4 = this.f13136C;
        int i5 = this.f13138E;
        int i6 = this.f13137D;
        byte[] bArr = this.f13150v;
        int[] iArr2 = this.f13141m;
        Boolean bool = this.f13139F;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1;
        int i10 = 8;
        for (int i11 = aVar.f13080h / this.f13136C; i8 < i11; i11 = i11) {
            if (aVar.f13081i) {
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
                int i17 = i8 * i4 * aVar.f13079g;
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
                        int a = m28529a(i17, i20, aVar.f13079g);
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
        if (this.f13139F == null) {
            this.f13139F = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    @ColorInt
    /* renamed from: a */
    private int m28529a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f13136C + i; i9++) {
            byte[] bArr = this.f13150v;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f13141m[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f13136C + i11; i12++) {
            byte[] bArr2 = this.f13150v;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f13141m[bArr2[i12] & 255];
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
    private void m28517c(GifFrame aVar) {
        int i;
        byte b;
        short s;
        StandardGifDecoder eVar = this;
        if (aVar != null) {
            eVar.f13144p.position(aVar.f13086n);
        }
        int i2 = aVar == null ? eVar.f13153y.f13095h * eVar.f13153y.f13096i : aVar.f13080h * aVar.f13079g;
        byte[] bArr = eVar.f13150v;
        if (bArr == null || bArr.length < i2) {
            eVar.f13150v = eVar.f13143o.mo27733a(i2);
        }
        byte[] bArr2 = eVar.f13150v;
        if (eVar.f13147s == null) {
            eVar.f13147s = new short[4096];
        }
        short[] sArr = eVar.f13147s;
        if (eVar.f13148t == null) {
            eVar.f13148t = new byte[4096];
        }
        byte[] bArr3 = eVar.f13148t;
        if (eVar.f13149u == null) {
            eVar.f13149u = new byte[FragmentTransaction.f6584L];
        }
        byte[] bArr4 = eVar.f13149u;
        int q = m28503q();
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
        byte[] bArr5 = eVar.f13145q;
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
                i13 = m28502r();
                if (i13 <= 0) {
                    eVar.f13135B = 3;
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
    private int m28503q() {
        return this.f13144p.get() & 255;
    }

    /* renamed from: r */
    private int m28502r() {
        int q = m28503q();
        if (q <= 0) {
            return q;
        }
        ByteBuffer byteBuffer = this.f13144p;
        byteBuffer.get(this.f13145q, 0, Math.min(q, byteBuffer.remaining()));
        return q;
    }

    /* renamed from: s */
    private Bitmap m28501s() {
        Boolean bool = this.f13139F;
        Bitmap a = this.f13143o.mo27732a(this.f13138E, this.f13137D, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f13140G);
        a.setHasAlpha(true);
        return a;
    }
}
