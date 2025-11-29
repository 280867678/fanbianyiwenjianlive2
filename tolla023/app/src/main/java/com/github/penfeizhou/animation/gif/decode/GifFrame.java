package com.github.penfeizhou.animation.gif.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.penfeizhou.animation.gif.p322io.C4322a;
import com.github.penfeizhou.animation.gif.p322io.GifReader;
import p063c.p106i.p107a.p108a.p112c.AbstractC1578a;

/* loaded from: classes.dex */
public class GifFrame extends AbstractC1578a<GifReader, C4322a> {

    /* renamed from: g */
    private static final ThreadLocal<byte[]> f16034g = new ThreadLocal<>();

    /* renamed from: h */
    public final int f16035h;

    /* renamed from: i */
    public final int f16036i;

    /* renamed from: j */
    public final C4309c f16037j;

    /* renamed from: k */
    private final int f16038k;

    /* renamed from: l */
    private final int f16039l;

    /* renamed from: m */
    private final boolean f16040m;

    static {
        System.loadLibrary("animation-decoder-gif");
    }

    public GifFrame(GifReader gifReader, C4309c c4309c, C4318i c4318i, C4319j c4319j) {
        super(gifReader);
        int i = -1;
        if (c4318i != null) {
            this.f16035h = c4318i.m13189c();
            int i2 = c4318i.f16057c;
            this.f7072f = (i2 <= 0 ? 10 : i2) * 10;
            if (c4318i.m13188d()) {
                i = c4318i.f16058d;
            }
        } else {
            this.f16035h = 0;
        }
        this.f16036i = i;
        this.f7070d = c4319j.f16059a;
        this.f7071e = c4319j.f16060b;
        this.f7068b = c4319j.f16061c;
        this.f7069c = c4319j.f16062d;
        this.f16040m = c4319j.m13187b();
        if (c4319j.m13186c()) {
            this.f16037j = c4319j.f16064f;
        } else {
            this.f16037j = c4309c;
        }
        this.f16039l = c4319j.f16065g;
        this.f16038k = c4319j.f16066h;
    }

    private native void uncompressLZW(GifReader gifReader, int[] iArr, int i, int[] iArr2, int i2, int i3, int i4, boolean z, byte[] bArr);

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1578a
    /* renamed from: b */
    public Bitmap mo13210a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C4322a c4322a) {
        try {
            c4322a.m13177c((this.f7068b * this.f7069c) / (i * i));
            m13208c(c4322a.m13178b(), i);
            bitmap.copyPixelsFromBuffer(c4322a.m13179a().rewind());
            canvas.drawBitmap(bitmap, this.f7070d / i, this.f7071e / i, paint);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bitmap;
    }

    /* renamed from: c */
    public void m13208c(int[] iArr, int i) {
        ((GifReader) this.f7067a).reset();
        ((GifReader) this.f7067a).skip(this.f16038k);
        ThreadLocal<byte[]> threadLocal = f16034g;
        byte[] bArr = threadLocal.get();
        if (bArr == null) {
            bArr = new byte[255];
            threadLocal.set(bArr);
        }
        uncompressLZW((GifReader) this.f7067a, this.f16037j.m13206b(), this.f16036i, iArr, this.f7068b / i, this.f7069c / i, this.f16039l, this.f16040m, bArr);
    }

    /* renamed from: d */
    public boolean m13207d() {
        return this.f16036i >= 0;
    }
}
