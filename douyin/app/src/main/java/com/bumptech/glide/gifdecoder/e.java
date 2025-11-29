package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.m;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: StandardGifDecoder.java */
/* loaded from: classes.dex */
public class e implements GifDecoder {
    private static final String A = "e";
    private static final int B = 4096;
    private static final int C = -1;
    private static final int D = -1;
    private static final int E = 4;
    private static final int F = 255;
    @ColorInt
    private static final int G = 0;
    @ColorInt
    private int[] f;
    @ColorInt
    private final int[] g;
    private final GifDecoder.a h;
    private ByteBuffer i;
    private byte[] j;
    private c k;
    private short[] l;
    private byte[] m;
    private byte[] n;
    private byte[] o;
    @ColorInt
    private int[] p;
    private int q;
    private b r;
    private Bitmap s;
    private boolean t;
    private int u;
    private int v;
    private int w;
    private int x;
    @Nullable
    private Boolean y;
    @NonNull
    private Bitmap.Config z;

    public e(@NonNull GifDecoder.a aVar, b bVar, ByteBuffer byteBuffer) {
        this(aVar, bVar, byteBuffer, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(a aVar) {
        int i;
        int i2;
        short s;
        e eVar = this;
        if (aVar != null) {
            eVar.i.position(aVar.j);
        }
        if (aVar == null) {
            b bVar = eVar.r;
            i = bVar.f;
            i2 = bVar.g;
        } else {
            i = aVar.f3684c;
            i2 = aVar.f3685d;
        }
        int i3 = i * i2;
        byte[] bArr = eVar.o;
        if (bArr == null || bArr.length < i3) {
            eVar.o = eVar.h.b(i3);
        }
        byte[] bArr2 = eVar.o;
        if (eVar.l == null) {
            eVar.l = new short[4096];
        }
        short[] sArr = eVar.l;
        if (eVar.m == null) {
            eVar.m = new byte[4096];
        }
        byte[] bArr3 = eVar.m;
        if (eVar.n == null) {
            eVar.n = new byte[m.H];
        }
        byte[] bArr4 = eVar.n;
        int e = e();
        int i4 = 1 << e;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = e + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = eVar.j;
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
                i14 = d();
                if (i14 <= 0) {
                    eVar.u = 3;
                    break;
                }
                i17 = 0;
            }
            i16 += (bArr5[i17] & 255) << i15;
            int i22 = i15 + 8;
            i17++;
            i14--;
            int i23 = i18;
            int i24 = i9;
            while (true) {
                if (i22 < i11) {
                    i11 = i11;
                    i20 = i20;
                    i9 = i24;
                    i18 = i23;
                    i15 = i22;
                    i12 = i12;
                    i19 = i19;
                    eVar = this;
                    break;
                }
                int i25 = i16 & i13;
                i16 >>= i11;
                i22 -= i11;
                if (i25 == i4) {
                    i11 = i7;
                    i12 = i6;
                    i13 = i8;
                    i19 = -1;
                } else if (i25 == i5) {
                    i15 = i22;
                    i11 = i11;
                    i9 = i24;
                    i18 = i23;
                    i12 = i12;
                    i20 = i20;
                    i19 = i19;
                    break;
                } else if (i19 == -1) {
                    bArr2[i23] = bArr3[i25];
                    i23++;
                    i24++;
                    eVar = this;
                    i19 = i25;
                    i20 = i19;
                } else {
                    i12 = i12;
                    if (i25 >= i12) {
                        bArr4[i21] = (byte) i20;
                        i21++;
                        s = i19;
                    } else {
                        s = i25;
                    }
                    while (s >= i4) {
                        bArr4[i21] = bArr3[s];
                        i21++;
                        s = sArr[s];
                    }
                    int i26 = bArr3[s] & 255;
                    byte b2 = (byte) i26;
                    bArr2[i23] = b2;
                    while (true) {
                        i23++;
                        i24++;
                        if (i21 <= 0) {
                            break;
                        }
                        i21--;
                        bArr2[i23] = bArr4[i21];
                    }
                    if (i12 < 4096) {
                        sArr[i12] = (short) i19;
                        bArr3[i12] = b2;
                        i12++;
                        if ((i12 & i13) == 0 && i12 < 4096) {
                            i11++;
                            i13 += i12;
                        }
                    }
                    i19 = i25;
                    i22 = i22;
                    i7 = i7;
                    i20 = i26;
                    eVar = this;
                }
            }
        }
        Arrays.fill(bArr2, i18, i3, (byte) 0);
    }

    private int d() {
        int e = e();
        if (e <= 0) {
            return e;
        }
        ByteBuffer byteBuffer = this.i;
        byteBuffer.get(this.j, 0, Math.min(e, byteBuffer.remaining()));
        return e;
    }

    private int e() {
        return this.i.get() & 255;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int U() {
        return this.u;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @NonNull
    public ByteBuffer V() {
        return this.i;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Nullable
    public synchronized Bitmap W() {
        if (this.r.f3688c <= 0 || this.q < 0) {
            if (Log.isLoggable(A, 3)) {
                String str = A;
                Log.d(str, "Unable to decode frame, frameCount=" + this.r.f3688c + ", framePointer=" + this.q);
            }
            this.u = 1;
        }
        if (!(this.u == 1 || this.u == 2)) {
            this.u = 0;
            if (this.j == null) {
                this.j = this.h.b(255);
            }
            a aVar = this.r.e.get(this.q);
            int i = this.q - 1;
            a aVar2 = i >= 0 ? this.r.e.get(i) : null;
            this.f = aVar.k != null ? aVar.k : this.r.f3686a;
            if (this.f == null) {
                if (Log.isLoggable(A, 3)) {
                    String str2 = A;
                    Log.d(str2, "No valid color table found for frame #" + this.q);
                }
                this.u = 1;
                return null;
            }
            if (aVar.f) {
                System.arraycopy(this.f, 0, this.g, 0, this.f.length);
                this.f = this.g;
                this.f[aVar.h] = 0;
                if (aVar.g == 2 && this.q == 0) {
                    this.y = true;
                }
            }
            return a(aVar, aVar2);
        }
        if (Log.isLoggable(A, 3)) {
            String str3 = A;
            Log.d(str3, "Unable to decode frame, status=" + this.u);
        }
        return null;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void X() {
        this.q = (this.q + 1) % this.r.f3688c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int Y() {
        return this.r.f3688c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int Z() {
        int i;
        if (this.r.f3688c <= 0 || (i = this.q) < 0) {
            return 0;
        }
        return a(i);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int a(int i) {
        if (i >= 0) {
            b bVar = this.r;
            if (i < bVar.f3688c) {
                return bVar.e.get(i).i;
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int a0() {
        return this.r.f;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int b() {
        return this.r.g;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void b0() {
        this.q = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int c0() {
        return this.q;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void clear() {
        this.r = null;
        byte[] bArr = this.o;
        if (bArr != null) {
            this.h.a(bArr);
        }
        int[] iArr = this.p;
        if (iArr != null) {
            this.h.a(iArr);
        }
        Bitmap bitmap = this.s;
        if (bitmap != null) {
            this.h.a(bitmap);
        }
        this.s = null;
        this.i = null;
        this.y = null;
        byte[] bArr2 = this.j;
        if (bArr2 != null) {
            this.h.a(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int d0() {
        return this.r.m;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int e0() {
        return this.i.limit() + this.o.length + (this.p.length * 4);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int f0() {
        int i = this.r.m;
        if (i == -1) {
            return 1;
        }
        if (i == 0) {
            return 0;
        }
        return i + 1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Deprecated
    public int g0() {
        int i = this.r.m;
        if (i == -1) {
            return 1;
        }
        return i;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized int read(@Nullable byte[] bArr) {
        this.r = a().a(bArr).c();
        if (bArr != null) {
            a(this.r, bArr);
        }
        return this.u;
    }

    public e(@NonNull GifDecoder.a aVar, b bVar, ByteBuffer byteBuffer, int i) {
        this(aVar);
        a(bVar, byteBuffer, i);
    }

    private void b(a aVar) {
        a aVar2 = aVar;
        int[] iArr = this.p;
        int i = aVar2.f3685d;
        int i2 = aVar2.f3683b;
        int i3 = aVar2.f3684c;
        int i4 = aVar2.f3682a;
        boolean z = this.q == 0;
        int i5 = this.x;
        byte[] bArr = this.o;
        int[] iArr2 = this.f;
        int i6 = 0;
        byte b2 = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = aVar2.f3684c * i6;
            for (int i12 = i8; i12 < i9; i12++) {
                byte b3 = bArr[i11];
                int i13 = b3 & 255;
                if (i13 != b2) {
                    int i14 = iArr2[i13];
                    if (i14 != 0) {
                        iArr[i12] = i14;
                    } else {
                        b2 = b3;
                    }
                }
                i11++;
            }
            i6++;
            aVar2 = aVar;
        }
        Boolean bool = this.y;
        this.y = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.y == null && z && b2 != -1));
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int a(@Nullable InputStream inputStream, int i) {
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
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException e) {
                Log.w(A, "Error reading data from stream", e);
            }
        } else {
            this.u = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                Log.w(A, "Error closing stream", e2);
            }
        }
        return this.u;
    }

    public e(@NonNull GifDecoder.a aVar) {
        this.g = new int[256];
        this.z = Bitmap.Config.ARGB_8888;
        this.h = aVar;
        this.r = new b();
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized void a(@NonNull b bVar, @NonNull byte[] bArr) {
        a(bVar, ByteBuffer.wrap(bArr));
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized void a(@NonNull b bVar, @NonNull ByteBuffer byteBuffer) {
        a(bVar, byteBuffer, 1);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized void a(@NonNull b bVar, @NonNull ByteBuffer byteBuffer, int i) {
        if (i > 0) {
            int highestOneBit = Integer.highestOneBit(i);
            this.u = 0;
            this.r = bVar;
            this.q = -1;
            this.i = byteBuffer.asReadOnlyBuffer();
            this.i.position(0);
            this.i.order(ByteOrder.LITTLE_ENDIAN);
            this.t = false;
            Iterator<a> it = bVar.e.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().g == 3) {
                        this.t = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.v = highestOneBit;
            this.x = bVar.f / highestOneBit;
            this.w = bVar.g / highestOneBit;
            this.o = this.h.b(bVar.f * bVar.g);
            this.p = this.h.a(this.x * this.w);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
    }

    private Bitmap c() {
        Boolean bool = this.y;
        Bitmap a2 = this.h.a(this.x, this.w, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.z);
        a2.setHasAlpha(true);
        return a2;
    }

    @NonNull
    private c a() {
        if (this.k == null) {
            this.k = new c();
        }
        return this.k;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void a(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.z = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    private Bitmap a(a aVar, a aVar2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.p;
        int i3 = 0;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.s;
            if (bitmap2 != null) {
                this.h.a(bitmap2);
            }
            this.s = null;
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && aVar2.g == 3 && this.s == null) {
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && (i2 = aVar2.g) > 0) {
            if (i2 == 2) {
                if (!aVar.f) {
                    b bVar = this.r;
                    i3 = bVar.l;
                    if (aVar.k == null || bVar.j != aVar.h) {
                    }
                }
                int i4 = aVar2.f3685d;
                int i5 = this.v;
                int i6 = i4 / i5;
                int i7 = aVar2.f3683b / i5;
                int i8 = aVar2.f3684c / i5;
                int i9 = aVar2.f3682a / i5;
                int i10 = this.x;
                int i11 = (i7 * i10) + i9;
                int i12 = (i6 * i10) + i11;
                while (i11 < i12) {
                    int i13 = i11 + i8;
                    for (int i14 = i11; i14 < i13; i14++) {
                        iArr[i14] = i3;
                    }
                    i11 += this.x;
                }
            } else if (i2 == 3 && (bitmap = this.s) != null) {
                int i15 = this.x;
                bitmap.getPixels(iArr, 0, i15, 0, 0, i15, this.w);
            }
        }
        c(aVar);
        if (aVar.e || this.v != 1) {
            a(aVar);
        } else {
            b(aVar);
        }
        if (this.t && ((i = aVar.g) == 0 || i == 1)) {
            if (this.s == null) {
                this.s = c();
            }
            Bitmap bitmap3 = this.s;
            int i16 = this.x;
            bitmap3.setPixels(iArr, 0, i16, 0, 0, i16, this.w);
        }
        Bitmap c2 = c();
        int i17 = this.x;
        c2.setPixels(iArr, 0, i17, 0, 0, i17, this.w);
        return c2;
    }

    private void a(a aVar) {
        int[] iArr = this.p;
        int i = aVar.f3685d;
        int i2 = this.v;
        int i3 = i / i2;
        int i4 = aVar.f3683b / i2;
        int i5 = aVar.f3684c / i2;
        int i6 = aVar.f3682a / i2;
        Boolean bool = true;
        boolean z = this.q == 0;
        int i7 = this.v;
        int i8 = this.x;
        int i9 = this.w;
        byte[] bArr = this.o;
        int[] iArr2 = this.f;
        Boolean bool2 = this.y;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        int i13 = 8;
        while (i10 < i3) {
            if (aVar.e) {
                if (i11 >= i3) {
                    i3 = i3;
                    i12++;
                    if (i12 == 2) {
                        i11 = 4;
                    } else if (i12 == 3) {
                        i11 = 2;
                        i13 = 4;
                    } else if (i12 == 4) {
                        i11 = 1;
                        i13 = 2;
                    }
                } else {
                    i3 = i3;
                    i12 = i12;
                }
                i11 += i13;
            } else {
                i3 = i3;
                i11 = i11;
                i11 = i10;
            }
            int i14 = i11 + i4;
            boolean z2 = i7 == 1;
            if (i14 < i9) {
                int i15 = i14 * i8;
                int i16 = i15 + i6;
                int i17 = i16 + i5;
                int i18 = i15 + i8;
                if (i18 < i17) {
                    i17 = i18;
                }
                i4 = i4;
                int i19 = i10 * i7 * aVar.f3684c;
                if (z2) {
                    int i20 = i16;
                    while (i20 < i17) {
                        int i21 = iArr2[bArr[i19] & 255];
                        if (i21 != 0) {
                            iArr[i20] = i21;
                        } else if (z && bool2 == null) {
                            bool2 = bool;
                        }
                        i19 += i7;
                        i20++;
                        i5 = i5;
                    }
                } else {
                    i5 = i5;
                    int i22 = ((i17 - i16) * i7) + i19;
                    int i23 = i16;
                    while (i23 < i17) {
                        int a2 = a(i19, i22, aVar.f3684c);
                        if (a2 != 0) {
                            iArr[i23] = a2;
                        } else if (z && bool2 == null) {
                            bool2 = bool;
                        }
                        i19 += i7;
                        i23++;
                        i17 = i17;
                    }
                    i10++;
                    bool = bool;
                }
            } else {
                i4 = i4;
            }
            i10++;
            bool = bool;
        }
        if (this.y == null) {
            this.y = Boolean.valueOf(bool2 == null ? false : bool2.booleanValue());
        }
    }

    @ColorInt
    private int a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.v + i; i9++) {
            byte[] bArr = this.o;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.v + i11; i12++) {
            byte[] bArr2 = this.o;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f[bArr2[i12] & 255];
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
