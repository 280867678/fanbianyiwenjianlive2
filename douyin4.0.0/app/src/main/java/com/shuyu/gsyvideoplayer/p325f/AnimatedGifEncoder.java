package com.shuyu.gsyvideoplayer.p325f;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.shuyu.gsyvideoplayer.f.a */
/* loaded from: classes2.dex */
public class AnimatedGifEncoder {

    /* renamed from: a */
    protected int f33741a;

    /* renamed from: b */
    protected int f33742b;

    /* renamed from: f */
    protected int f33746f;

    /* renamed from: j */
    protected OutputStream f33750j;

    /* renamed from: k */
    protected Bitmap f33751k;

    /* renamed from: l */
    protected byte[] f33752l;

    /* renamed from: m */
    protected byte[] f33753m;

    /* renamed from: n */
    protected int f33754n;

    /* renamed from: o */
    protected byte[] f33755o;

    /* renamed from: c */
    protected int f33743c = 0;

    /* renamed from: d */
    protected int f33744d = 0;

    /* renamed from: e */
    protected int f33745e = -1;

    /* renamed from: g */
    protected int f33747g = -1;

    /* renamed from: h */
    protected int f33748h = 0;

    /* renamed from: i */
    protected boolean f33749i = false;

    /* renamed from: p */
    protected boolean[] f33756p = new boolean[256];

    /* renamed from: q */
    protected int f33757q = 7;

    /* renamed from: r */
    protected int f33758r = -1;

    /* renamed from: s */
    protected boolean f33759s = false;

    /* renamed from: t */
    protected boolean f33760t = true;

    /* renamed from: u */
    protected boolean f33761u = false;

    /* renamed from: v */
    protected int f33762v = 10;

    /* renamed from: a */
    public void m5540a(int i) {
        this.f33748h = i / 10;
    }

    /* renamed from: b */
    public void m5534b(int i) {
        if (i >= 0) {
            this.f33758r = i;
        }
    }

    /* renamed from: c */
    public void m5530c(int i) {
        if (i >= 0) {
            this.f33747g = i;
        }
    }

    /* renamed from: d */
    public void m5528d(int i) {
        this.f33745e = i;
    }

    /* renamed from: a */
    public boolean m5538a(Bitmap bitmap) {
        if (bitmap == null || !this.f33749i) {
            return false;
        }
        try {
            if (!this.f33761u) {
                m5539a(bitmap.getWidth(), bitmap.getHeight());
            }
            this.f33751k = bitmap;
            m5531c();
            m5535b();
            if (this.f33760t) {
                m5525f();
                m5521h();
                if (this.f33747g >= 0) {
                    m5523g();
                }
            }
            m5529d();
            m5527e();
            if (!this.f33760t) {
                m5521h();
            }
            m5520i();
            this.f33760t = false;
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m5542a() {
        boolean z;
        if (!this.f33749i) {
            return false;
        }
        this.f33749i = false;
        try {
            this.f33750j.write(59);
            this.f33750j.flush();
            if (this.f33759s) {
                this.f33750j.close();
            }
            z = true;
        } catch (IOException unused) {
            z = false;
        }
        this.f33746f = 0;
        this.f33750j = null;
        this.f33751k = null;
        this.f33752l = null;
        this.f33753m = null;
        this.f33755o = null;
        this.f33759s = false;
        this.f33760t = true;
        return z;
    }

    /* renamed from: a */
    public void m5541a(float f) {
        if (f != 0.0f) {
            this.f33748h = (int) (100.0f / f);
        }
    }

    /* renamed from: e */
    public void m5526e(int i) {
        if (i < 1) {
            i = 1;
        }
        this.f33762v = i;
    }

    /* renamed from: a */
    public void m5539a(int i, int i2) {
        this.f33741a = i;
        this.f33742b = i2;
        if (this.f33741a < 1) {
            this.f33741a = 320;
        }
        if (this.f33742b < 1) {
            this.f33742b = PsExtractor.f17129i;
        }
        this.f33761u = true;
    }

    /* renamed from: b */
    public void m5533b(int i, int i2) {
        this.f33743c = i;
        this.f33744d = i2;
    }

    /* renamed from: a */
    public boolean m5537a(OutputStream outputStream) {
        boolean z = false;
        if (outputStream == null) {
            return false;
        }
        this.f33759s = false;
        this.f33750j = outputStream;
        try {
            m5536a("GIF89a");
            z = true;
        } catch (IOException unused) {
        }
        this.f33749i = z;
        return z;
    }

    /* renamed from: b */
    protected void m5535b() {
        byte[] bArr = this.f33752l;
        int length = bArr.length;
        int i = length / 3;
        this.f33753m = new byte[i];
        C6745m mVar = new C6745m(bArr, length, this.f33762v);
        this.f33755o = mVar.m5251d();
        int i2 = 0;
        while (true) {
            byte[] bArr2 = this.f33755o;
            if (i2 >= bArr2.length) {
                break;
            }
            byte b = bArr2[i2];
            int i3 = i2 + 2;
            bArr2[i2] = bArr2[i3];
            bArr2[i3] = b;
            this.f33756p[i2 / 3] = false;
            i2 += 3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            byte[] bArr3 = this.f33752l;
            int i6 = i4 + 1;
            int i7 = i6 + 1;
            i4 = i7 + 1;
            int a = mVar.m5257a(bArr3[i4] & 255, bArr3[i6] & 255, bArr3[i7] & 255);
            this.f33756p[a] = true;
            this.f33753m[i5] = (byte) a;
        }
        this.f33752l = null;
        this.f33754n = 8;
        this.f33757q = 7;
        int i8 = this.f33745e;
        if (i8 != -1) {
            this.f33746f = m5524f(i8);
        }
    }

    /* renamed from: f */
    protected int m5524f(int i) {
        byte[] bArr = this.f33755o;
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
            byte[] bArr2 = this.f33755o;
            int i8 = i4 + 1;
            int i9 = i2 - (bArr2[i4] & 255);
            int i10 = i8 + 1;
            int i11 = i3 - (bArr2[i8] & 255);
            int i12 = i5 - (bArr2[i10] & 255);
            int i13 = (i9 * i9) + (i11 * i11) + (i12 * i12);
            int i14 = i10 / 3;
            if (this.f33756p[i14] && i13 < i7) {
                i7 = i13;
                i6 = i14;
            }
            i4 = i10 + 1;
        }
        return i6;
    }

    /* renamed from: c */
    protected void m5531c() {
        int width = this.f33751k.getWidth();
        int height = this.f33751k.getHeight();
        if (!(width == this.f33741a && height == this.f33742b)) {
            Bitmap createBitmap = Bitmap.createBitmap(this.f33741a, this.f33742b, Bitmap.Config.RGB_565);
            new Canvas(createBitmap).drawBitmap(this.f33751k, 0.0f, 0.0f, new Paint());
            this.f33751k = createBitmap;
        }
        int[] b = m5532b(this.f33751k);
        this.f33752l = new byte[b.length * 3];
        for (int i = 0; i < b.length; i++) {
            int i2 = b[i];
            int i3 = i * 3;
            byte[] bArr = this.f33752l;
            int i4 = i3 + 1;
            bArr[i3] = (byte) ((i2 >> 0) & 255);
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            bArr[i4 + 1] = (byte) ((i2 >> 16) & 255);
        }
    }

    /* renamed from: b */
    protected int[] m5532b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return iArr;
    }

    /* renamed from: d */
    protected void m5529d() throws IOException {
        int i;
        int i2;
        this.f33750j.write(33);
        this.f33750j.write(249);
        this.f33750j.write(4);
        if (this.f33745e == -1) {
            i2 = 0;
            i = 0;
        } else {
            i2 = 1;
            i = 2;
        }
        int i3 = this.f33758r;
        if (i3 >= 0) {
            i = i3 & 7;
        }
        this.f33750j.write(i2 | (i << 2) | 0 | 0);
        m5522g(this.f33748h);
        this.f33750j.write(this.f33746f);
        this.f33750j.write(0);
    }

    /* renamed from: e */
    protected void m5527e() throws IOException {
        this.f33750j.write(44);
        m5522g(this.f33743c);
        m5522g(this.f33744d);
        m5522g(this.f33741a);
        m5522g(this.f33742b);
        if (this.f33760t) {
            this.f33750j.write(0);
        } else {
            this.f33750j.write(this.f33757q | 128);
        }
    }

    /* renamed from: f */
    protected void m5525f() throws IOException {
        m5522g(this.f33741a);
        m5522g(this.f33742b);
        this.f33750j.write(this.f33757q | PsExtractor.f17129i);
        this.f33750j.write(0);
        this.f33750j.write(0);
    }

    /* renamed from: g */
    protected void m5523g() throws IOException {
        this.f33750j.write(33);
        this.f33750j.write(255);
        this.f33750j.write(11);
        m5536a("NETSCAPE2.0");
        this.f33750j.write(3);
        this.f33750j.write(1);
        m5522g(this.f33747g);
        this.f33750j.write(0);
    }

    /* renamed from: h */
    protected void m5521h() throws IOException {
        OutputStream outputStream = this.f33750j;
        byte[] bArr = this.f33755o;
        outputStream.write(bArr, 0, bArr.length);
        int length = 768 - this.f33755o.length;
        for (int i = 0; i < length; i++) {
            this.f33750j.write(0);
        }
    }

    /* renamed from: i */
    protected void m5520i() throws IOException {
        new C6733h(this.f33741a, this.f33742b, this.f33753m, this.f33754n).m5366b(this.f33750j);
    }

    /* renamed from: g */
    protected void m5522g(int i) throws IOException {
        this.f33750j.write(i & 255);
        this.f33750j.write((i >> 8) & 255);
    }

    /* renamed from: a */
    protected void m5536a(String str) throws IOException {
        for (int i = 0; i < str.length(); i++) {
            this.f33750j.write((byte) str.charAt(i));
        }
    }
}
