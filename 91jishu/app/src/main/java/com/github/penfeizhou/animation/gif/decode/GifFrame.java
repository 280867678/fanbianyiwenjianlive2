package com.github.penfeizhou.animation.gif.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.penfeizhou.animation.gif.p317io.C4249a;
import com.github.penfeizhou.animation.gif.p317io.GifReader;
import p063c.p104h.p105a.p106a.p110c.AbstractC1554a;

/* loaded from: classes.dex */
public class GifFrame extends AbstractC1554a<GifReader, C4249a> {

    /* renamed from: g */
    private static final ThreadLocal<byte[]> f15861g = new ThreadLocal<>();

    /* renamed from: h */
    public final int f15862h;

    /* renamed from: i */
    public final int f15863i;

    /* renamed from: j */
    public final C4236c f15864j;

    /* renamed from: k */
    private final int f15865k;

    /* renamed from: l */
    private final int f15866l;

    /* renamed from: m */
    private final boolean f15867m;

    static {
        System.loadLibrary("animation-decoder-gif");
    }

    public GifFrame(GifReader gifReader, C4236c c4236c, C4245i c4245i, C4246j c4246j) {
        super(gifReader);
        int i = -1;
        if (c4245i != null) {
            this.f15862h = c4245i.m12279c();
            int i2 = c4245i.f15884c;
            this.f7044f = (i2 <= 0 ? 10 : i2) * 10;
            if (c4245i.m12278d()) {
                i = c4245i.f15885d;
            }
        } else {
            this.f15862h = 0;
        }
        this.f15863i = i;
        this.f7042d = c4246j.f15886a;
        this.f7043e = c4246j.f15887b;
        this.f7040b = c4246j.f15888c;
        this.f7041c = c4246j.f15889d;
        this.f15867m = c4246j.m12277b();
        if (c4246j.m12276c()) {
            this.f15864j = c4246j.f15891f;
        } else {
            this.f15864j = c4236c;
        }
        this.f15866l = c4246j.f15892g;
        this.f15865k = c4246j.f15893h;
    }

    private native void uncompressLZW(GifReader gifReader, int[] iArr, int i, int[] iArr2, int i2, int i3, int i4, boolean z, byte[] bArr);

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1554a
    /* renamed from: b */
    public Bitmap mo12300a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C4249a c4249a) {
        try {
            c4249a.m12267c((this.f7040b * this.f7041c) / (i * i));
            m12298c(c4249a.m12268b(), i);
            bitmap.copyPixelsFromBuffer(c4249a.m12269a().rewind());
            canvas.drawBitmap(bitmap, this.f7042d / i, this.f7043e / i, paint);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bitmap;
    }

    /* renamed from: c */
    public void m12298c(int[] iArr, int i) {
        ((GifReader) this.f7039a).reset();
        ((GifReader) this.f7039a).skip(this.f15865k);
        ThreadLocal<byte[]> threadLocal = f15861g;
        byte[] bArr = threadLocal.get();
        if (bArr == null) {
            bArr = new byte[255];
            threadLocal.set(bArr);
        }
        uncompressLZW((GifReader) this.f7039a, this.f15864j.m12296b(), this.f15863i, iArr, this.f7040b / i, this.f7041c / i, this.f15866l, this.f15867m, bArr);
    }

    /* renamed from: d */
    public boolean m12297d() {
        return this.f15863i >= 0;
    }
}
