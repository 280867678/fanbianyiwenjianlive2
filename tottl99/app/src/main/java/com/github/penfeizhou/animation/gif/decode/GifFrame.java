package com.github.penfeizhou.animation.gif.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.penfeizhou.animation.gif.p318io.C4227a;
import com.github.penfeizhou.animation.gif.p318io.GifReader;
import p063c.p104h.p105a.p106a.p110c.AbstractC1536a;

/* loaded from: classes.dex */
public class GifFrame extends AbstractC1536a<GifReader, C4227a> {

    /* renamed from: g */
    private static final ThreadLocal<byte[]> f15848g = new ThreadLocal<>();

    /* renamed from: h */
    public final int f15849h;

    /* renamed from: i */
    public final int f15850i;

    /* renamed from: j */
    public final C4214c f15851j;

    /* renamed from: k */
    private final int f15852k;

    /* renamed from: l */
    private final int f15853l;

    /* renamed from: m */
    private final boolean f15854m;

    static {
        System.loadLibrary("animation-decoder-gif");
    }

    public GifFrame(GifReader gifReader, C4214c c4214c, C4223i c4223i, C4224j c4224j) {
        super(gifReader);
        int i = -1;
        if (c4223i != null) {
            this.f15849h = c4223i.mo15002c();
            int i2 = c4223i.f15871c;
            this.f7038f = (i2 <= 0 ? 10 : i2) * 10;
            if (c4223i.mo15003d()) {
                i = c4223i.f15872d;
            }
        } else {
            this.f15849h = 0;
        }
        this.f15850i = i;
        this.f7036d = c4224j.f15873a;
        this.f7037e = c4224j.f15874b;
        this.f7034b = c4224j.f15875c;
        this.f7035c = c4224j.f15876d;
        this.f15854m = c4224j.mo15004b();
        if (c4224j.mo15005c()) {
            this.f15851j = c4224j.f15878f;
        } else {
            this.f15851j = c4214c;
        }
        this.f15853l = c4224j.f15879g;
        this.f15852k = c4224j.f15880h;
    }

    private native void uncompressLZW(GifReader gifReader, int[] iArr, int i, int[] iArr2, int i2, int i3, int i4, boolean z, byte[] bArr);

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1536a
    /* renamed from: b */
    public Bitmap mo6890a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C4227a c4227a) {
        try {
            c4227a.mo15012c((this.f7034b * this.f7035c) / (i * i));
            mo14994c(c4227a.mo15011b(), i);
            bitmap.copyPixelsFromBuffer(c4227a.mo15010a().rewind());
            canvas.drawBitmap(bitmap, this.f7036d / i, this.f7037e / i, paint);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bitmap;
    }

    /* renamed from: c */
    public void mo14994c(int[] iArr, int i) {
        ((GifReader) this.f7033a).reset();
        ((GifReader) this.f7033a).skip(this.f15852k);
        ThreadLocal<byte[]> threadLocal = f15848g;
        byte[] bArr = threadLocal.get();
        if (bArr == null) {
            bArr = new byte[255];
            threadLocal.set(bArr);
        }
        uncompressLZW((GifReader) this.f7033a, this.f15851j.mo14997b(), this.f15850i, iArr, this.f7034b / i, this.f7035c / i, this.f15853l, this.f15854m, bArr);
    }

    /* renamed from: d */
    public boolean mo14995d() {
        return this.f15850i >= 0;
    }
}
