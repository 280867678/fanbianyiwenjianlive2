package com.bumptech.glide.integration.webp.p272d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import com.bumptech.glide.integration.webp.C3450a;
import com.bumptech.glide.integration.webp.WebpFrame;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.p288o.AbstractC3887a;
import com.bumptech.glide.p288o.C3890c;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.i */
/* loaded from: classes.dex */
public class C3466i implements AbstractC3887a {

    /* renamed from: a */
    private ByteBuffer f13923a;

    /* renamed from: b */
    private WebpImage f13924b;

    /* renamed from: c */
    private final AbstractC3887a.AbstractC3888a f13925c;

    /* renamed from: d */
    private int f13926d;

    /* renamed from: e */
    private final int[] f13927e;

    /* renamed from: f */
    private final C3450a[] f13928f;

    /* renamed from: g */
    private int f13929g;

    /* renamed from: h */
    private int f13930h;

    /* renamed from: i */
    private int f13931i;

    /* renamed from: j */
    private final Paint f13932j;

    /* renamed from: k */
    private C3474n f13933k;

    /* renamed from: l */
    private Bitmap.Config f13934l;

    /* renamed from: m */
    private final LruCache<Integer, Bitmap> f13935m;

    /* renamed from: com.bumptech.glide.integration.webp.d.i$a */
    /* loaded from: classes.dex */
    class C3467a extends LruCache<Integer, Bitmap> {
        C3467a(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a */
        public void entryRemoved(boolean z, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap != null) {
                C3466i.this.f13925c.mo13199c(bitmap);
            }
        }
    }

    public C3466i(AbstractC3887a.AbstractC3888a abstractC3888a, WebpImage webpImage, ByteBuffer byteBuffer, int i) {
        this(abstractC3888a, webpImage, byteBuffer, i, C3474n.f13957a);
    }

    public C3466i(AbstractC3887a.AbstractC3888a abstractC3888a, WebpImage webpImage, ByteBuffer byteBuffer, int i, C3474n c3474n) {
        this.f13926d = -1;
        this.f13934l = Bitmap.Config.ARGB_8888;
        this.f13925c = abstractC3888a;
        this.f13924b = webpImage;
        this.f13927e = webpImage.getFrameDurations();
        this.f13928f = new C3450a[webpImage.getFrameCount()];
        for (int i2 = 0; i2 < this.f13924b.getFrameCount(); i2++) {
            this.f13928f[i2] = this.f13924b.getFrameInfo(i2);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "mFrameInfos: " + this.f13928f[i2].toString());
            }
        }
        this.f13933k = c3474n;
        Paint paint = new Paint();
        this.f13932j = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f13935m = new C3467a(this.f13933k.m14073a() ? webpImage.getFrameCount() : Math.max(5, this.f13933k.m14072b()));
        m14111s(new C3890c(), byteBuffer, i);
    }

    /* renamed from: k */
    private void m14119k(int i, Bitmap bitmap) {
        this.f13935m.remove(Integer.valueOf(i));
        Bitmap mo13201a = this.f13925c.mo13201a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        mo13201a.eraseColor(0);
        mo13201a.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(mo13201a);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        this.f13935m.put(Integer.valueOf(i), mo13201a);
    }

    /* renamed from: l */
    private void m14118l(Canvas canvas, C3450a c3450a) {
        int i = c3450a.f13893b;
        int i2 = this.f13929g;
        int i3 = c3450a.f13894c;
        canvas.drawRect(i / i2, i3 / i2, (i + c3450a.f13895d) / i2, (i3 + c3450a.f13896e) / i2, this.f13932j);
    }

    /* renamed from: o */
    private boolean m14115o(C3450a c3450a) {
        return c3450a.f13893b == 0 && c3450a.f13894c == 0 && c3450a.f13895d == this.f13924b.getWidth() && c3450a.f13896e == this.f13924b.getHeight();
    }

    /* renamed from: p */
    private boolean m14114p(int i) {
        if (i == 0) {
            return true;
        }
        C3450a[] c3450aArr = this.f13928f;
        C3450a c3450a = c3450aArr[i];
        C3450a c3450a2 = c3450aArr[i - 1];
        if (!c3450a.f13898g && m14115o(c3450a)) {
            return true;
        }
        return c3450a2.f13899h && m14115o(c3450a2);
    }

    /* renamed from: q */
    private int m14113q(int i, Canvas canvas) {
        while (i >= 0) {
            C3450a c3450a = this.f13928f[i];
            if (c3450a.f13899h && m14115o(c3450a)) {
                return i + 1;
            }
            Bitmap bitmap = this.f13935m.get(Integer.valueOf(i));
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.setDensity(canvas.getDensity());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                if (c3450a.f13899h) {
                    m14118l(canvas, c3450a);
                }
                return i + 1;
            } else if (m14114p(i)) {
                return i;
            } else {
                i--;
            }
        }
        return 0;
    }

    /* renamed from: r */
    private void m14112r(int i, Canvas canvas) {
        C3450a c3450a = this.f13928f[i];
        int i2 = c3450a.f13895d;
        int i3 = this.f13929g;
        int i4 = i2 / i3;
        int i5 = c3450a.f13896e / i3;
        int i6 = c3450a.f13893b / i3;
        int i7 = c3450a.f13894c / i3;
        WebpFrame frame = this.f13924b.getFrame(i);
        try {
            try {
                Bitmap mo13201a = this.f13925c.mo13201a(i4, i5, this.f13934l);
                mo13201a.eraseColor(0);
                mo13201a.setDensity(canvas.getDensity());
                frame.renderFrame(i4, i5, mo13201a);
                canvas.drawBitmap(mo13201a, i6, i7, (Paint) null);
                this.f13925c.mo13199c(mo13201a);
            } catch (IllegalStateException unused) {
                Log.e("WebpDecoder", "Rendering of frame failed. Frame number: " + i);
            }
        } finally {
            frame.dispose();
        }
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: a */
    public Bitmap mo13173a() {
        Bitmap bitmap;
        int mo13166h = mo13166h();
        Bitmap mo13201a = this.f13925c.mo13201a(this.f13931i, this.f13930h, Bitmap.Config.ARGB_8888);
        mo13201a.eraseColor(0);
        if (Build.VERSION.SDK_INT >= 24) {
            mo13201a.setDensity(DisplayMetrics.DENSITY_DEVICE_STABLE);
        }
        Canvas canvas = new Canvas(mo13201a);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        if (!this.f13933k.m14071c() && (bitmap = this.f13935m.get(Integer.valueOf(mo13166h))) != null) {
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "hit frame bitmap from memory cache, frameNumber=" + mo13166h);
            }
            bitmap.setDensity(canvas.getDensity());
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return mo13201a;
        }
        int m14113q = !m14114p(mo13166h) ? m14113q(mo13166h - 1, canvas) : mo13166h;
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "frameNumber=" + mo13166h + ", nextIndex=" + m14113q);
        }
        while (m14113q < mo13166h) {
            C3450a c3450a = this.f13928f[m14113q];
            if (!c3450a.f13898g) {
                m14118l(canvas, c3450a);
            }
            m14112r(m14113q, canvas);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "renderFrame, index=" + m14113q + ", blend=" + c3450a.f13898g + ", dispose=" + c3450a.f13899h);
            }
            if (c3450a.f13899h) {
                m14118l(canvas, c3450a);
            }
            m14113q++;
        }
        C3450a c3450a2 = this.f13928f[mo13166h];
        if (!c3450a2.f13898g) {
            m14118l(canvas, c3450a2);
        }
        m14112r(mo13166h, canvas);
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "renderFrame, index=" + mo13166h + ", blend=" + c3450a2.f13898g + ", dispose=" + c3450a2.f13899h);
        }
        m14119k(mo13166h, mo13201a);
        return mo13201a;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: b */
    public void mo13172b() {
        this.f13926d = (this.f13926d + 1) % this.f13924b.getFrameCount();
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: c */
    public int mo13171c() {
        return this.f13924b.getFrameCount();
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    public void clear() {
        this.f13924b.dispose();
        this.f13924b = null;
        this.f13935m.evictAll();
        this.f13923a = null;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: d */
    public int mo13170d() {
        int i;
        if (this.f13927e.length == 0 || (i = this.f13926d) < 0) {
            return 0;
        }
        return m14116n(i);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: e */
    public void mo13169e(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888) {
            this.f13934l = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: f */
    public ByteBuffer mo13168f() {
        return this.f13923a;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: g */
    public void mo13167g() {
        this.f13926d = -1;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: h */
    public int mo13166h() {
        return this.f13926d;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a
    /* renamed from: i */
    public int mo13165i() {
        return this.f13924b.getSizeInBytes();
    }

    /* renamed from: m */
    public C3474n m14117m() {
        return this.f13933k;
    }

    /* renamed from: n */
    public int m14116n(int i) {
        if (i >= 0) {
            int[] iArr = this.f13927e;
            if (i < iArr.length) {
                return iArr[i];
            }
        }
        return -1;
    }

    /* renamed from: s */
    public void m14111s(C3890c c3890c, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int highestOneBit = Integer.highestOneBit(i);
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f13923a = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f13929g = highestOneBit;
        this.f13931i = this.f13924b.getWidth() / highestOneBit;
        this.f13930h = this.f13924b.getHeight() / highestOneBit;
    }
}
