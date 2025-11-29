package com.shuyu.gsyvideoplayer.p296f;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.shuyu.gsyvideoplayer.f.a */
/* loaded from: classes2.dex */
public class AnimatedGifEncoder {

    /* renamed from: a */
    protected int f30108a;

    /* renamed from: b */
    protected int f30109b;

    /* renamed from: f */
    protected int f30113f;

    /* renamed from: j */
    protected OutputStream f30117j;

    /* renamed from: k */
    protected Bitmap f30118k;

    /* renamed from: l */
    protected byte[] f30119l;

    /* renamed from: m */
    protected byte[] f30120m;

    /* renamed from: n */
    protected int f30121n;

    /* renamed from: o */
    protected byte[] f30122o;

    /* renamed from: c */
    protected int f30110c = 0;

    /* renamed from: d */
    protected int f30111d = 0;

    /* renamed from: e */
    protected int f30112e = -1;

    /* renamed from: g */
    protected int f30114g = -1;

    /* renamed from: h */
    protected int f30115h = 0;

    /* renamed from: i */
    protected boolean f30116i = false;

    /* renamed from: p */
    protected boolean[] f30123p = new boolean[256];

    /* renamed from: q */
    protected int f30124q = 7;

    /* renamed from: r */
    protected int f30125r = -1;

    /* renamed from: s */
    protected boolean f30126s = false;

    /* renamed from: t */
    protected boolean f30127t = true;

    /* renamed from: u */
    protected boolean f30128u = false;

    /* renamed from: v */
    protected int f30129v = 10;

    /* renamed from: a */
    public void m5619a(int i) {
        this.f30115h = i / 10;
    }

    /* renamed from: b */
    public void m5613b(int i) {
        if (i >= 0) {
            this.f30125r = i;
        }
    }

    /* renamed from: c */
    public void m5609c(int i) {
        if (i >= 0) {
            this.f30114g = i;
        }
    }

    /* renamed from: d */
    public void m5607d(int i) {
        this.f30112e = i;
    }

    /* renamed from: a */
    public boolean m5617a(Bitmap bitmap) {
        if (bitmap == null || !this.f30116i) {
            return false;
        }
        try {
            if (!this.f30128u) {
                m5618a(bitmap.getWidth(), bitmap.getHeight());
            }
            this.f30118k = bitmap;
            m5610c();
            m5614b();
            if (this.f30127t) {
                m5604f();
                m5600h();
                if (this.f30114g >= 0) {
                    m5602g();
                }
            }
            m5608d();
            m5606e();
            if (!this.f30127t) {
                m5600h();
            }
            m5599i();
            this.f30127t = false;
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m5621a() {
        boolean z;
        if (!this.f30116i) {
            return false;
        }
        this.f30116i = false;
        try {
            this.f30117j.write(59);
            this.f30117j.flush();
            if (this.f30126s) {
                this.f30117j.close();
            }
            z = true;
        } catch (IOException unused) {
            z = false;
        }
        this.f30113f = 0;
        this.f30117j = null;
        this.f30118k = null;
        this.f30119l = null;
        this.f30120m = null;
        this.f30122o = null;
        this.f30126s = false;
        this.f30127t = true;
        return z;
    }

    /* renamed from: a */
    public void m5620a(float f) {
        if (f != 0.0f) {
            this.f30115h = (int) (100.0f / f);
        }
    }

    /* renamed from: e */
    public void m5605e(int i) {
        if (i < 1) {
            i = 1;
        }
        this.f30129v = i;
    }

    /* renamed from: a */
    public void m5618a(int i, int i2) {
        this.f30108a = i;
        this.f30109b = i2;
        if (this.f30108a < 1) {
            this.f30108a = 320;
        }
        if (this.f30109b < 1) {
            this.f30109b = PsExtractor.f15103i;
        }
        this.f30128u = true;
    }

    /* renamed from: b */
    public void m5612b(int i, int i2) {
        this.f30110c = i;
        this.f30111d = i2;
    }

    /* renamed from: a */
    public boolean m5616a(OutputStream outputStream) {
        boolean z = false;
        if (outputStream == null) {
            return false;
        }
        this.f30126s = false;
        this.f30117j = outputStream;
        try {
            m5615a("GIF89a");
            z = true;
        } catch (IOException unused) {
        }
        this.f30116i = z;
        return z;
    }

    /* renamed from: b */
    protected void m5614b() {
        byte[] bArr = this.f30119l;
        int length = bArr.length;
        int i = length / 3;
        this.f30120m = new byte[i];
        C5673m mVar = new C5673m(bArr, length, this.f30129v);
        this.f30122o = mVar.m5330d();
        int i2 = 0;
        while (true) {
            byte[] bArr2 = this.f30122o;
            if (i2 >= bArr2.length) {
                break;
            }
            byte b = bArr2[i2];
            int i3 = i2 + 2;
            bArr2[i2] = bArr2[i3];
            bArr2[i3] = b;
            this.f30123p[i2 / 3] = false;
            i2 += 3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            byte[] bArr3 = this.f30119l;
            int i6 = i4 + 1;
            int i7 = i6 + 1;
            i4 = i7 + 1;
            int a = mVar.m5336a(bArr3[i4] & 255, bArr3[i6] & 255, bArr3[i7] & 255);
            this.f30123p[a] = true;
            this.f30120m[i5] = (byte) a;
        }
        this.f30119l = null;
        this.f30121n = 8;
        this.f30124q = 7;
        int i8 = this.f30112e;
        if (i8 != -1) {
            this.f30113f = m5603f(i8);
        }
    }

    /* renamed from: f */
    protected int m5603f(int i) {
        byte[] bArr = this.f30122o;
        if (bArr == null) {
            return -1;
        }
        int i2 = (i >> 16) & 255;
        int i3 = (i >> 8) & 255;
        int i4 = 0;
        int i5 = (i >> 0) & 255;
        int length = bArr.length;
        int i6 = 0;
        int i7 = 16777216;
        while (i4 < length) {
            byte[] bArr2 = this.f30122o;
            int i8 = i4 + 1;
            int i9 = i2 - (bArr2[i4] & 255);
            int i10 = i8 + 1;
            int i11 = i3 - (bArr2[i8] & 255);
            int i12 = i5 - (bArr2[i10] & 255);
            int i13 = (i9 * i9) + (i11 * i11) + (i12 * i12);
            int i14 = i10 / 3;
            if (this.f30123p[i14] && i13 < i7) {
                i7 = i13;
                i6 = i14;
            }
            i4 = i10 + 1;
        }
        return i6;
    }

    /* renamed from: c */
    protected void m5610c() {
        int width = this.f30118k.getWidth();
        int height = this.f30118k.getHeight();
        if (!(width == this.f30108a && height == this.f30109b)) {
            Bitmap createBitmap = Bitmap.createBitmap(this.f30108a, this.f30109b, Bitmap.Config.RGB_565);
            new Canvas(createBitmap).drawBitmap(this.f30118k, 0.0f, 0.0f, new Paint());
            this.f30118k = createBitmap;
        }
        int[] b = m5611b(this.f30118k);
        this.f30119l = new byte[b.length * 3];
        for (int i = 0; i < b.length; i++) {
            int i2 = b[i];
            int i3 = i * 3;
            byte[] bArr = this.f30119l;
            int i4 = i3 + 1;
            bArr[i3] = (byte) ((i2 >> 0) & 255);
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            bArr[i4 + 1] = (byte) ((i2 >> 16) & 255);
        }
    }

    /* renamed from: b */
    protected int[] m5611b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return iArr;
    }

    /* renamed from: d */
    protected void m5608d() throws IOException {
        int i;
        int i2;
        this.f30117j.write(33);
        this.f30117j.write(249);
        this.f30117j.write(4);
        if (this.f30112e == -1) {
            i2 = 0;
            i = 0;
        } else {
            i2 = 1;
            i = 2;
        }
        int i3 = this.f30125r;
        if (i3 >= 0) {
            i = i3 & 7;
        }
        this.f30117j.write(i2 | (i << 2) | 0 | 0);
        m5601g(this.f30115h);
        this.f30117j.write(this.f30113f);
        this.f30117j.write(0);
    }

    /* renamed from: e */
    protected void m5606e() throws IOException {
        this.f30117j.write(44);
        m5601g(this.f30110c);
        m5601g(this.f30111d);
        m5601g(this.f30108a);
        m5601g(this.f30109b);
        if (this.f30127t) {
            this.f30117j.write(0);
        } else {
            this.f30117j.write(this.f30124q | 128);
        }
    }

    /* renamed from: f */
    protected void m5604f() throws IOException {
        m5601g(this.f30108a);
        m5601g(this.f30109b);
        this.f30117j.write(this.f30124q | PsExtractor.f15103i);
        this.f30117j.write(0);
        this.f30117j.write(0);
    }

    /* renamed from: g */
    protected void m5602g() throws IOException {
        this.f30117j.write(33);
        this.f30117j.write(255);
        this.f30117j.write(11);
        m5615a("NETSCAPE2.0");
        this.f30117j.write(3);
        this.f30117j.write(1);
        m5601g(this.f30114g);
        this.f30117j.write(0);
    }

    /* renamed from: h */
    protected void m5600h() throws IOException {
        OutputStream outputStream = this.f30117j;
        byte[] bArr = this.f30122o;
        outputStream.write(bArr, 0, bArr.length);
        int length = 768 - this.f30122o.length;
        for (int i = 0; i < length; i++) {
            this.f30117j.write(0);
        }
    }

    /* renamed from: i */
    protected void m5599i() throws IOException {
        new C5661h(this.f30108a, this.f30109b, this.f30120m, this.f30121n).m5445b(this.f30117j);
    }

    /* renamed from: g */
    protected void m5601g(int i) throws IOException {
        this.f30117j.write(i & 255);
        this.f30117j.write((i >> 8) & 255);
    }

    /* renamed from: a */
    protected void m5615a(String str) throws IOException {
        for (int i = 0; i < str.length(); i++) {
            this.f30117j.write((byte) str.charAt(i));
        }
    }
}
