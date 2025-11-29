package com.bumptech.glide.integration.webp.p277d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import com.bumptech.glide.integration.webp.C3523a;
import com.bumptech.glide.integration.webp.WebpFrame;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.p293o.AbstractC3960a;
import com.bumptech.glide.p293o.C3963c;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.i */
/* loaded from: classes.dex */
public class C3539i implements AbstractC3960a {

    /* renamed from: a */
    private ByteBuffer f14096a;

    /* renamed from: b */
    private WebpImage f14097b;

    /* renamed from: c */
    private final AbstractC3960a.AbstractC3961a f14098c;

    /* renamed from: d */
    private int f14099d;

    /* renamed from: e */
    private final int[] f14100e;

    /* renamed from: f */
    private final C3523a[] f14101f;

    /* renamed from: g */
    private int f14102g;

    /* renamed from: h */
    private int f14103h;

    /* renamed from: i */
    private int f14104i;

    /* renamed from: j */
    private final Paint f14105j;

    /* renamed from: k */
    private C3547n f14106k;

    /* renamed from: l */
    private Bitmap.Config f14107l;

    /* renamed from: m */
    private final LruCache<Integer, Bitmap> f14108m;

    /* renamed from: com.bumptech.glide.integration.webp.d.i$a */
    /* loaded from: classes.dex */
    class C3540a extends LruCache<Integer, Bitmap> {
        C3540a(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a */
        public void entryRemoved(boolean z, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap != null) {
                C3539i.this.f14098c.mo14110c(bitmap);
            }
        }
    }

    public C3539i(AbstractC3960a.AbstractC3961a abstractC3961a, WebpImage webpImage, ByteBuffer byteBuffer, int i) {
        this(abstractC3961a, webpImage, byteBuffer, i, C3547n.f14130a);
    }

    public C3539i(AbstractC3960a.AbstractC3961a abstractC3961a, WebpImage webpImage, ByteBuffer byteBuffer, int i, C3547n c3547n) {
        this.f14099d = -1;
        this.f14107l = Bitmap.Config.ARGB_8888;
        this.f14098c = abstractC3961a;
        this.f14097b = webpImage;
        this.f14100e = webpImage.getFrameDurations();
        this.f14101f = new C3523a[webpImage.getFrameCount()];
        for (int i2 = 0; i2 < this.f14097b.getFrameCount(); i2++) {
            this.f14101f[i2] = this.f14097b.getFrameInfo(i2);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "mFrameInfos: " + this.f14101f[i2].toString());
            }
        }
        this.f14106k = c3547n;
        Paint paint = new Paint();
        this.f14105j = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f14108m = new C3540a(this.f14106k.m14984a() ? webpImage.getFrameCount() : Math.max(5, this.f14106k.m14983b()));
        m15022s(new C3963c(), byteBuffer, i);
    }

    /* renamed from: k */
    private void m15030k(int i, Bitmap bitmap) {
        this.f14108m.remove(Integer.valueOf(i));
        Bitmap mo14112a = this.f14098c.mo14112a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        mo14112a.eraseColor(0);
        mo14112a.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(mo14112a);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        this.f14108m.put(Integer.valueOf(i), mo14112a);
    }

    /* renamed from: l */
    private void m15029l(Canvas canvas, C3523a c3523a) {
        int i = c3523a.f14066b;
        int i2 = this.f14102g;
        int i3 = c3523a.f14067c;
        canvas.drawRect(i / i2, i3 / i2, (i + c3523a.f14068d) / i2, (i3 + c3523a.f14069e) / i2, this.f14105j);
    }

    /* renamed from: o */
    private boolean m15026o(C3523a c3523a) {
        return c3523a.f14066b == 0 && c3523a.f14067c == 0 && c3523a.f14068d == this.f14097b.getWidth() && c3523a.f14069e == this.f14097b.getHeight();
    }

    /* renamed from: p */
    private boolean m15025p(int i) {
        if (i == 0) {
            return true;
        }
        C3523a[] c3523aArr = this.f14101f;
        C3523a c3523a = c3523aArr[i];
        C3523a c3523a2 = c3523aArr[i - 1];
        if (!c3523a.f14071g && m15026o(c3523a)) {
            return true;
        }
        return c3523a2.f14072h && m15026o(c3523a2);
    }

    /* renamed from: q */
    private int m15024q(int i, Canvas canvas) {
        while (i >= 0) {
            C3523a c3523a = this.f14101f[i];
            if (c3523a.f14072h && m15026o(c3523a)) {
                return i + 1;
            }
            Bitmap bitmap = this.f14108m.get(Integer.valueOf(i));
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.setDensity(canvas.getDensity());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                if (c3523a.f14072h) {
                    m15029l(canvas, c3523a);
                }
                return i + 1;
            } else if (m15025p(i)) {
                return i;
            } else {
                i--;
            }
        }
        return 0;
    }

    /* renamed from: r */
    private void m15023r(int i, Canvas canvas) {
        C3523a c3523a = this.f14101f[i];
        int i2 = c3523a.f14068d;
        int i3 = this.f14102g;
        int i4 = i2 / i3;
        int i5 = c3523a.f14069e / i3;
        int i6 = c3523a.f14066b / i3;
        int i7 = c3523a.f14067c / i3;
        WebpFrame frame = this.f14097b.getFrame(i);
        try {
            try {
                Bitmap mo14112a = this.f14098c.mo14112a(i4, i5, this.f14107l);
                mo14112a.eraseColor(0);
                mo14112a.setDensity(canvas.getDensity());
                frame.renderFrame(i4, i5, mo14112a);
                canvas.drawBitmap(mo14112a, i6, i7, (Paint) null);
                this.f14098c.mo14110c(mo14112a);
            } catch (IllegalStateException unused) {
                Log.e("WebpDecoder", "Rendering of frame failed. Frame number: " + i);
            }
        } finally {
            frame.dispose();
        }
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: a */
    public Bitmap mo14084a() {
        Bitmap bitmap;
        int mo14077h = mo14077h();
        Bitmap mo14112a = this.f14098c.mo14112a(this.f14104i, this.f14103h, Bitmap.Config.ARGB_8888);
        mo14112a.eraseColor(0);
        if (Build.VERSION.SDK_INT >= 24) {
            mo14112a.setDensity(DisplayMetrics.DENSITY_DEVICE_STABLE);
        }
        Canvas canvas = new Canvas(mo14112a);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        if (!this.f14106k.m14982c() && (bitmap = this.f14108m.get(Integer.valueOf(mo14077h))) != null) {
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "hit frame bitmap from memory cache, frameNumber=" + mo14077h);
            }
            bitmap.setDensity(canvas.getDensity());
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return mo14112a;
        }
        int m15024q = !m15025p(mo14077h) ? m15024q(mo14077h - 1, canvas) : mo14077h;
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "frameNumber=" + mo14077h + ", nextIndex=" + m15024q);
        }
        while (m15024q < mo14077h) {
            C3523a c3523a = this.f14101f[m15024q];
            if (!c3523a.f14071g) {
                m15029l(canvas, c3523a);
            }
            m15023r(m15024q, canvas);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "renderFrame, index=" + m15024q + ", blend=" + c3523a.f14071g + ", dispose=" + c3523a.f14072h);
            }
            if (c3523a.f14072h) {
                m15029l(canvas, c3523a);
            }
            m15024q++;
        }
        C3523a c3523a2 = this.f14101f[mo14077h];
        if (!c3523a2.f14071g) {
            m15029l(canvas, c3523a2);
        }
        m15023r(mo14077h, canvas);
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "renderFrame, index=" + mo14077h + ", blend=" + c3523a2.f14071g + ", dispose=" + c3523a2.f14072h);
        }
        m15030k(mo14077h, mo14112a);
        return mo14112a;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: b */
    public void mo14083b() {
        this.f14099d = (this.f14099d + 1) % this.f14097b.getFrameCount();
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: c */
    public int mo14082c() {
        return this.f14097b.getFrameCount();
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    public void clear() {
        this.f14097b.dispose();
        this.f14097b = null;
        this.f14108m.evictAll();
        this.f14096a = null;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: d */
    public int mo14081d() {
        int i;
        if (this.f14100e.length == 0 || (i = this.f14099d) < 0) {
            return 0;
        }
        return m15027n(i);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: e */
    public void mo14080e(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888) {
            this.f14107l = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: f */
    public ByteBuffer mo14079f() {
        return this.f14096a;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: g */
    public void mo14078g() {
        this.f14099d = -1;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: h */
    public int mo14077h() {
        return this.f14099d;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a
    /* renamed from: i */
    public int mo14076i() {
        return this.f14097b.getSizeInBytes();
    }

    /* renamed from: m */
    public C3547n m15028m() {
        return this.f14106k;
    }

    /* renamed from: n */
    public int m15027n(int i) {
        if (i >= 0) {
            int[] iArr = this.f14100e;
            if (i < iArr.length) {
                return iArr[i];
            }
        }
        return -1;
    }

    /* renamed from: s */
    public void m15022s(C3963c c3963c, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int highestOneBit = Integer.highestOneBit(i);
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f14096a = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f14102g = highestOneBit;
        this.f14104i = this.f14097b.getWidth() / highestOneBit;
        this.f14103h = this.f14097b.getHeight() / highestOneBit;
    }
}
