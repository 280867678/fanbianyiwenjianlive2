package com.shuyu.gsyvideoplayer.k;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.exoplayer2.extractor.ts.p;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: AnimatedGifEncoder.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected int f9513a;

    /* renamed from: b  reason: collision with root package name */
    protected int f9514b;
    protected int f;
    protected OutputStream j;
    protected Bitmap k;
    protected byte[] l;
    protected byte[] m;
    protected int n;
    protected byte[] o;

    /* renamed from: c  reason: collision with root package name */
    protected int f9515c = 0;

    /* renamed from: d  reason: collision with root package name */
    protected int f9516d = 0;
    protected int e = -1;
    protected int g = -1;
    protected int h = 0;
    protected boolean i = false;
    protected boolean[] p = new boolean[256];
    protected int q = 7;
    protected int r = -1;
    protected boolean s = false;
    protected boolean t = true;
    protected boolean u = false;
    protected int v = 10;

    public boolean a(Bitmap bitmap) {
        if (bitmap == null || !this.i) {
            return false;
        }
        try {
            if (!this.u) {
                b(bitmap.getWidth(), bitmap.getHeight());
            }
            this.k = bitmap;
            c();
            a();
            if (this.t) {
                f();
                h();
                if (this.g >= 0) {
                    g();
                }
            }
            d();
            e();
            if (!this.t) {
                h();
            }
            i();
            this.t = false;
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public void b(int i) {
        this.h = i / 10;
    }

    public void c(int i) {
        if (i >= 0) {
            this.r = i;
        }
    }

    public void d(int i) {
        if (i < 1) {
            i = 1;
        }
        this.v = i;
    }

    public void e(int i) {
        if (i >= 0) {
            this.g = i;
        }
    }

    public void f(int i) {
        this.e = i;
    }

    protected void g() throws IOException {
        this.j.write(33);
        this.j.write(255);
        this.j.write(11);
        a("NETSCAPE2.0");
        this.j.write(3);
        this.j.write(1);
        g(this.g);
        this.j.write(0);
    }

    protected void h() throws IOException {
        OutputStream outputStream = this.j;
        byte[] bArr = this.o;
        outputStream.write(bArr, 0, bArr.length);
        int length = 768 - this.o.length;
        for (int i = 0; i < length; i++) {
            this.j.write(0);
        }
    }

    protected void i() throws IOException {
        new h(this.f9513a, this.f9514b, this.m, this.n).b(this.j);
    }

    public boolean b() {
        boolean z;
        if (!this.i) {
            return false;
        }
        this.i = false;
        try {
            this.j.write(59);
            this.j.flush();
            if (this.s) {
                this.j.close();
            }
            z = true;
        } catch (IOException unused) {
            z = false;
        }
        this.f = 0;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.o = null;
        this.s = false;
        this.t = true;
        return z;
    }

    protected void c() {
        int width = this.k.getWidth();
        int height = this.k.getHeight();
        if (!(width == this.f9513a && height == this.f9514b)) {
            Bitmap createBitmap = Bitmap.createBitmap(this.f9513a, this.f9514b, Bitmap.Config.RGB_565);
            new Canvas(createBitmap).drawBitmap(this.k, 0.0f, 0.0f, new Paint());
            this.k = createBitmap;
        }
        int[] b2 = b(this.k);
        this.l = new byte[b2.length * 3];
        for (int i = 0; i < b2.length; i++) {
            int i2 = b2[i];
            int i3 = i * 3;
            byte[] bArr = this.l;
            int i4 = i3 + 1;
            bArr[i3] = (byte) ((i2 >> 0) & 255);
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            bArr[i4 + 1] = (byte) ((i2 >> 16) & 255);
        }
    }

    protected void d() throws IOException {
        int i;
        int i2;
        this.j.write(33);
        this.j.write(249);
        this.j.write(4);
        if (this.e == -1) {
            i2 = 0;
            i = 0;
        } else {
            i2 = 1;
            i = 2;
        }
        int i3 = this.r;
        if (i3 >= 0) {
            i = i3 & 7;
        }
        this.j.write(i2 | (i << 2) | 0 | 0);
        g(this.h);
        this.j.write(this.f);
        this.j.write(0);
    }

    protected void e() throws IOException {
        this.j.write(44);
        g(this.f9515c);
        g(this.f9516d);
        g(this.f9513a);
        g(this.f9514b);
        if (this.t) {
            this.j.write(0);
        } else {
            this.j.write(this.q | 128);
        }
    }

    protected void f() throws IOException {
        g(this.f9513a);
        g(this.f9514b);
        this.j.write(this.q | p.x);
        this.j.write(0);
        this.j.write(0);
    }

    protected void g(int i) throws IOException {
        this.j.write(i & 255);
        this.j.write((i >> 8) & 255);
    }

    public void b(int i, int i2) {
        this.f9513a = i;
        this.f9514b = i2;
        if (this.f9513a < 1) {
            this.f9513a = 320;
        }
        if (this.f9514b < 1) {
            this.f9514b = p.x;
        }
        this.u = true;
    }

    public void a(float f) {
        if (f != 0.0f) {
            this.h = (int) (100.0f / f);
        }
    }

    public void a(int i, int i2) {
        this.f9515c = i;
        this.f9516d = i2;
    }

    public boolean a(OutputStream outputStream) {
        boolean z = false;
        if (outputStream == null) {
            return false;
        }
        this.s = false;
        this.j = outputStream;
        try {
            a("GIF89a");
            z = true;
        } catch (IOException unused) {
        }
        this.i = z;
        return z;
    }

    protected int[] b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return iArr;
    }

    protected void a() {
        byte[] bArr = this.l;
        int length = bArr.length;
        int i = length / 3;
        this.m = new byte[i];
        m mVar = new m(bArr, length, this.v);
        this.o = mVar.d();
        int i2 = 0;
        while (true) {
            byte[] bArr2 = this.o;
            if (i2 >= bArr2.length) {
                break;
            }
            byte b2 = bArr2[i2];
            int i3 = i2 + 2;
            bArr2[i2] = bArr2[i3];
            bArr2[i3] = b2;
            this.p[i2 / 3] = false;
            i2 += 3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            byte[] bArr3 = this.l;
            int i6 = i4 + 1;
            int i7 = i6 + 1;
            i4 = i7 + 1;
            int b3 = mVar.b(bArr3[i4] & 255, bArr3[i6] & 255, bArr3[i7] & 255);
            this.p[b3] = true;
            this.m[i5] = (byte) b3;
        }
        this.l = null;
        this.n = 8;
        this.q = 7;
        int i8 = this.e;
        if (i8 != -1) {
            this.f = a(i8);
        }
    }

    protected int a(int i) {
        byte[] bArr = this.o;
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
            byte[] bArr2 = this.o;
            int i8 = i4 + 1;
            int i9 = i2 - (bArr2[i4] & 255);
            int i10 = i8 + 1;
            int i11 = i3 - (bArr2[i8] & 255);
            int i12 = i5 - (bArr2[i10] & 255);
            int i13 = (i9 * i9) + (i11 * i11) + (i12 * i12);
            int i14 = i10 / 3;
            if (this.p[i14] && i13 < i7) {
                i7 = i13;
                i6 = i14;
            }
            i4 = i10 + 1;
        }
        return i6;
    }

    protected void a(String str) throws IOException {
        for (int i = 0; i < str.length(); i++) {
            this.j.write((byte) str.charAt(i));
        }
    }
}
