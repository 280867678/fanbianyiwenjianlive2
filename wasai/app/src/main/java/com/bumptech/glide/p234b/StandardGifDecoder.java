package com.bumptech.glide.p234b;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.p234b.GifDecoder;
import com.tencent.imsdk.TIMImageElem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.bumptech.glide.b.e */
/* loaded from: classes.dex */
public class StandardGifDecoder implements GifDecoder {

    /* renamed from: a */
    private static final String f13431a = "e";

    /* renamed from: b */
    private int[] f13432b;

    /* renamed from: c */
    private final int[] f13433c;

    /* renamed from: d */
    private final GifDecoder.AbstractC2697a f13434d;

    /* renamed from: e */
    private ByteBuffer f13435e;

    /* renamed from: f */
    private byte[] f13436f;

    /* renamed from: g */
    private short[] f13437g;

    /* renamed from: h */
    private byte[] f13438h;

    /* renamed from: i */
    private byte[] f13439i;

    /* renamed from: j */
    private byte[] f13440j;

    /* renamed from: k */
    private int[] f13441k;

    /* renamed from: l */
    private int f13442l;

    /* renamed from: m */
    private GifHeader f13443m;

    /* renamed from: n */
    private Bitmap f13444n;

    /* renamed from: o */
    private boolean f13445o;

    /* renamed from: p */
    private int f13446p;

    /* renamed from: q */
    private int f13447q;

    /* renamed from: r */
    private int f13448r;

    /* renamed from: s */
    private int f13449s;

    /* renamed from: t */
    private Boolean f13450t;

    /* renamed from: u */
    private Bitmap.Config f13451u;

    public StandardGifDecoder(GifDecoder.AbstractC2697a aVar, GifHeader cVar, ByteBuffer byteBuffer, int i) {
        this(aVar);
        m11496a(cVar, byteBuffer, i);
    }

    public StandardGifDecoder(GifDecoder.AbstractC2697a aVar) {
        this.f13433c = new int[256];
        this.f13451u = Bitmap.Config.ARGB_8888;
        this.f13434d = aVar;
        this.f13443m = new GifHeader();
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: a */
    public ByteBuffer mo11502a() {
        return this.f13435e;
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: b */
    public void mo11495b() {
        this.f13442l = (this.f13442l + 1) % this.f13443m.f13416c;
    }

    /* renamed from: a */
    public int m11501a(int i) {
        if (i < 0 || i >= this.f13443m.f13416c) {
            return -1;
        }
        return this.f13443m.f13418e.get(i).f13411i;
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: c */
    public int mo11493c() {
        int i;
        if (this.f13443m.f13416c <= 0 || (i = this.f13442l) < 0) {
            return 0;
        }
        return m11501a(i);
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: d */
    public int mo11491d() {
        return this.f13443m.f13416c;
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: e */
    public int mo11490e() {
        return this.f13442l;
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: f */
    public void mo11489f() {
        this.f13442l = -1;
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: g */
    public int mo11488g() {
        return this.f13435e.limit() + this.f13440j.length + (this.f13441k.length * 4);
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: h */
    public synchronized Bitmap mo11487h() {
        if (this.f13443m.f13416c <= 0 || this.f13442l < 0) {
            if (Log.isLoggable(f13431a, 3)) {
                String str = f13431a;
                Log.d(str, "Unable to decode frame, frameCount=" + this.f13443m.f13416c + ", framePointer=" + this.f13442l);
            }
            this.f13446p = 1;
        }
        if (!(this.f13446p == 1 || this.f13446p == 2)) {
            this.f13446p = 0;
            if (this.f13436f == null) {
                this.f13436f = this.f13434d.mo10552a(TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            }
            GifFrame bVar = this.f13443m.f13418e.get(this.f13442l);
            int i = this.f13442l - 1;
            GifFrame bVar2 = i >= 0 ? this.f13443m.f13418e.get(i) : null;
            this.f13432b = bVar.f13413k != null ? bVar.f13413k : this.f13443m.f13414a;
            if (this.f13432b == null) {
                if (Log.isLoggable(f13431a, 3)) {
                    String str2 = f13431a;
                    Log.d(str2, "No valid color table found for frame #" + this.f13442l);
                }
                this.f13446p = 1;
                return null;
            }
            if (bVar.f13408f) {
                System.arraycopy(this.f13432b, 0, this.f13433c, 0, this.f13432b.length);
                this.f13432b = this.f13433c;
                this.f13432b[bVar.f13410h] = 0;
            }
            return m11497a(bVar, bVar2);
        }
        if (Log.isLoggable(f13431a, 3)) {
            String str3 = f13431a;
            Log.d(str3, "Unable to decode frame, status=" + this.f13446p);
        }
        return null;
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: i */
    public void mo11486i() {
        this.f13443m = null;
        byte[] bArr = this.f13440j;
        if (bArr != null) {
            this.f13434d.mo10549a(bArr);
        }
        int[] iArr = this.f13441k;
        if (iArr != null) {
            this.f13434d.mo10548a(iArr);
        }
        Bitmap bitmap = this.f13444n;
        if (bitmap != null) {
            this.f13434d.mo10550a(bitmap);
        }
        this.f13444n = null;
        this.f13435e = null;
        this.f13450t = null;
        byte[] bArr2 = this.f13436f;
        if (bArr2 != null) {
            this.f13434d.mo10549a(bArr2);
        }
    }

    /* renamed from: a */
    public synchronized void m11496a(GifHeader cVar, ByteBuffer byteBuffer, int i) {
        if (i > 0) {
            int highestOneBit = Integer.highestOneBit(i);
            this.f13446p = 0;
            this.f13443m = cVar;
            this.f13442l = -1;
            this.f13435e = byteBuffer.asReadOnlyBuffer();
            this.f13435e.position(0);
            this.f13435e.order(ByteOrder.LITTLE_ENDIAN);
            this.f13445o = false;
            Iterator<GifFrame> it2 = cVar.f13418e.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().f13409g == 3) {
                        this.f13445o = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f13447q = highestOneBit;
            this.f13449s = cVar.f13419f / highestOneBit;
            this.f13448r = cVar.f13420g / highestOneBit;
            this.f13440j = this.f13434d.mo10552a(cVar.f13419f * cVar.f13420g);
            this.f13441k = this.f13434d.mo10547b(this.f13449s * this.f13448r);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
    }

    @Override // com.bumptech.glide.p234b.GifDecoder
    /* renamed from: a */
    public void mo11499a(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f13451u = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* renamed from: a */
    private Bitmap m11497a(GifFrame bVar, GifFrame bVar2) {
        Bitmap bitmap;
        int[] iArr = this.f13441k;
        int i = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f13444n;
            if (bitmap2 != null) {
                this.f13434d.mo10550a(bitmap2);
            }
            this.f13444n = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f13409g == 3 && this.f13444n == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f13409g > 0) {
            if (bVar2.f13409g == 2) {
                if (!bVar.f13408f) {
                    i = this.f13443m.f13425l;
                    if (bVar.f13413k == null || this.f13443m.f13423j != bVar.f13410h) {
                    }
                } else if (this.f13442l == 0) {
                    this.f13450t = true;
                }
                int i2 = bVar2.f13406d / this.f13447q;
                int i3 = bVar2.f13404b / this.f13447q;
                int i4 = bVar2.f13405c / this.f13447q;
                int i5 = bVar2.f13403a / this.f13447q;
                int i6 = this.f13449s;
                int i7 = (i3 * i6) + i5;
                int i8 = (i2 * i6) + i7;
                while (i7 < i8) {
                    int i9 = i7 + i4;
                    for (int i10 = i7; i10 < i9; i10++) {
                        iArr[i10] = i;
                    }
                    i7 += this.f13449s;
                }
            } else if (bVar2.f13409g == 3 && (bitmap = this.f13444n) != null) {
                int i11 = this.f13449s;
                bitmap.getPixels(iArr, 0, i11, 0, 0, i11, this.f13448r);
            }
        }
        m11492c(bVar);
        if (bVar.f13407e || this.f13447q != 1) {
            m11494b(bVar);
        } else {
            m11498a(bVar);
        }
        if (this.f13445o && (bVar.f13409g == 0 || bVar.f13409g == 1)) {
            if (this.f13444n == null) {
                this.f13444n = m11483l();
            }
            Bitmap bitmap3 = this.f13444n;
            int i12 = this.f13449s;
            bitmap3.setPixels(iArr, 0, i12, 0, 0, i12, this.f13448r);
        }
        Bitmap l = m11483l();
        int i13 = this.f13449s;
        l.setPixels(iArr, 0, i13, 0, 0, i13, this.f13448r);
        return l;
    }

    /* renamed from: a */
    private void m11498a(GifFrame bVar) {
        GifFrame bVar2 = bVar;
        int[] iArr = this.f13441k;
        int i = bVar2.f13406d;
        int i2 = bVar2.f13404b;
        int i3 = bVar2.f13405c;
        int i4 = bVar2.f13403a;
        boolean z = this.f13442l == 0;
        int i5 = this.f13449s;
        byte[] bArr = this.f13440j;
        int[] iArr2 = this.f13432b;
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
            int i11 = bVar2.f13405c * i6;
            for (int i12 = i8; i12 < i9; i12++) {
                byte b2 = bArr[i11];
                int i13 = b2 & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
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
            bVar2 = bVar;
        }
        this.f13450t = Boolean.valueOf(this.f13450t == null && z && b != -1);
    }

    /* renamed from: b */
    private void m11494b(GifFrame bVar) {
        int[] iArr = this.f13441k;
        int i = bVar.f13404b / this.f13447q;
        int i2 = bVar.f13405c / this.f13447q;
        int i3 = bVar.f13403a / this.f13447q;
        boolean z = this.f13442l == 0;
        int i4 = this.f13447q;
        int i5 = this.f13449s;
        int i6 = this.f13448r;
        byte[] bArr = this.f13440j;
        int[] iArr2 = this.f13432b;
        Boolean bool = this.f13450t;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1;
        int i10 = 8;
        for (int i11 = bVar.f13406d / this.f13447q; i8 < i11; i11 = i11) {
            if (bVar.f13407e) {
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
                int i17 = i8 * i4 * bVar.f13405c;
                if (z2) {
                    for (int i18 = i14; i18 < i15; i18++) {
                        int i19 = iArr2[bArr[i17] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD];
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
                        int a = m11500a(i17, i20, bVar.f13405c);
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
        if (this.f13450t == null) {
            this.f13450t = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: a */
    private int m11500a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f13447q + i; i9++) {
            byte[] bArr = this.f13440j;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f13432b[bArr[i9] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD];
            if (i10 != 0) {
                i4 += (i10 >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i5 += (i10 >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i6 += (i10 >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i7 += i10 & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f13447q + i11; i12++) {
            byte[] bArr2 = this.f13440j;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f13432b[bArr2[i12] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD];
            if (i13 != 0) {
                i4 += (i13 >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i5 += (i13 >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i6 += (i13 >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i7 += i13 & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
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
    private void m11492c(GifFrame bVar) {
        int i;
        byte b;
        short s;
        StandardGifDecoder eVar = this;
        if (bVar != null) {
            eVar.f13435e.position(bVar.f13412j);
        }
        int i2 = bVar == null ? eVar.f13443m.f13419f * eVar.f13443m.f13420g : bVar.f13406d * bVar.f13405c;
        byte[] bArr = eVar.f13440j;
        if (bArr == null || bArr.length < i2) {
            eVar.f13440j = eVar.f13434d.mo10552a(i2);
        }
        byte[] bArr2 = eVar.f13440j;
        if (eVar.f13437g == null) {
            eVar.f13437g = new short[4096];
        }
        short[] sArr = eVar.f13437g;
        if (eVar.f13438h == null) {
            eVar.f13438h = new byte[4096];
        }
        byte[] bArr3 = eVar.f13438h;
        if (eVar.f13439i == null) {
            eVar.f13439i = new byte[4097];
        }
        byte[] bArr4 = eVar.f13439i;
        int j = m11485j();
        int i3 = 1 << j;
        int i4 = i3 + 1;
        int i5 = i3 + 2;
        int i6 = j + 1;
        int i7 = (1 << i6) - 1;
        int i8 = 0;
        for (int i9 = 0; i9 < i3; i9++) {
            sArr[i9] = 0;
            bArr3[i9] = (byte) i9;
        }
        byte[] bArr5 = eVar.f13436f;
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
                i13 = m11484k();
                if (i13 <= 0) {
                    eVar.f13446p = 3;
                    i = i17;
                    b = 0;
                    break;
                }
                i16 = 0;
            }
            i15 += (bArr5[i16] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << i14;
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
                    int i25 = bArr3[s] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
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

    /* renamed from: j */
    private int m11485j() {
        return this.f13435e.get() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
    }

    /* renamed from: k */
    private int m11484k() {
        int j = m11485j();
        if (j <= 0) {
            return j;
        }
        ByteBuffer byteBuffer = this.f13435e;
        byteBuffer.get(this.f13436f, 0, Math.min(j, byteBuffer.remaining()));
        return j;
    }

    /* renamed from: l */
    private Bitmap m11483l() {
        Boolean bool = this.f13450t;
        Bitmap a = this.f13434d.mo10551a(this.f13449s, this.f13448r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f13451u);
        a.setHasAlpha(true);
        return a;
    }
}
