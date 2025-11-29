package com.bumptech.glide.integration.webp.p273d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import com.bumptech.glide.integration.webp.C3432a;
import com.bumptech.glide.integration.webp.WebpFrame;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.p289o.AbstractC3869a;
import com.bumptech.glide.p289o.C3872c;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.i */
/* loaded from: classes.dex */
public class C3448i implements AbstractC3869a {

    /* renamed from: a */
    private ByteBuffer f13917a;

    /* renamed from: b */
    private WebpImage f13918b;

    /* renamed from: c */
    private final AbstractC3869a.AbstractC3870a f13919c;

    /* renamed from: d */
    private int f13920d;

    /* renamed from: e */
    private final int[] f13921e;

    /* renamed from: f */
    private final C3432a[] f13922f;

    /* renamed from: g */
    private int f13923g;

    /* renamed from: h */
    private int f13924h;

    /* renamed from: i */
    private int f13925i;

    /* renamed from: j */
    private final Paint f13926j;

    /* renamed from: k */
    private C3456n f13927k;

    /* renamed from: l */
    private Bitmap.Config f13928l;

    /* renamed from: m */
    private final LruCache<Integer, Bitmap> f13929m;

    /* renamed from: com.bumptech.glide.integration.webp.d.i$a */
    /* loaded from: classes.dex */
    class C3449a extends LruCache<Integer, Bitmap> {
        C3449a(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a */
        public void entryRemoved(boolean z, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap != null) {
                C3448i.this.f13919c.mo13437c(bitmap);
            }
        }
    }

    public C3448i(AbstractC3869a.AbstractC3870a abstractC3870a, WebpImage webpImage, ByteBuffer byteBuffer, int i) {
        this(abstractC3870a, webpImage, byteBuffer, i, C3456n.f13951a);
    }

    public C3448i(AbstractC3869a.AbstractC3870a abstractC3870a, WebpImage webpImage, ByteBuffer byteBuffer, int i, C3456n c3456n) {
        this.f13920d = -1;
        this.f13928l = Bitmap.Config.ARGB_8888;
        this.f13919c = abstractC3870a;
        this.f13918b = webpImage;
        this.f13921e = webpImage.getFrameDurations();
        this.f13922f = new C3432a[webpImage.getFrameCount()];
        for (int i2 = 0; i2 < this.f13918b.getFrameCount(); i2++) {
            this.f13922f[i2] = this.f13918b.getFrameInfo(i2);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "mFrameInfos: " + this.f13922f[i2].toString());
            }
        }
        this.f13927k = c3456n;
        Paint paint = new Paint();
        this.f13926j = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f13929m = new C3449a(this.f13927k.mo12841a() ? webpImage.getFrameCount() : Math.max(5, this.f13927k.mo12842b()));
        mo12806s(new C3872c(), byteBuffer, i);
    }

    /* renamed from: k */
    private void m15735k(int i, Bitmap bitmap) {
        this.f13929m.remove(Integer.valueOf(i));
        Bitmap mo13435a = this.f13919c.mo13435a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        mo13435a.eraseColor(0);
        mo13435a.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(mo13435a);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        this.f13929m.put(Integer.valueOf(i), mo13435a);
    }

    /* renamed from: l */
    private void m15736l(Canvas canvas, C3432a c3432a) {
        int i = c3432a.f13887b;
        int i2 = this.f13923g;
        int i3 = c3432a.f13888c;
        canvas.drawRect(i / i2, i3 / i2, (i + c3432a.f13889d) / i2, (i3 + c3432a.f13890e) / i2, this.f13926j);
    }

    /* renamed from: o */
    private boolean m15737o(C3432a c3432a) {
        return c3432a.f13887b == 0 && c3432a.f13888c == 0 && c3432a.f13889d == this.f13918b.getWidth() && c3432a.f13890e == this.f13918b.getHeight();
    }

    /* renamed from: p */
    private boolean m15738p(int i) {
        if (i == 0) {
            return true;
        }
        C3432a[] c3432aArr = this.f13922f;
        C3432a c3432a = c3432aArr[i];
        C3432a c3432a2 = c3432aArr[i - 1];
        if (!c3432a.f13892g && m15737o(c3432a)) {
            return true;
        }
        return c3432a2.f13893h && m15737o(c3432a2);
    }

    /* renamed from: q */
    private int m15739q(int i, Canvas canvas) {
        while (i >= 0) {
            C3432a c3432a = this.f13922f[i];
            if (c3432a.f13893h && m15737o(c3432a)) {
                return i + 1;
            }
            Bitmap bitmap = this.f13929m.get(Integer.valueOf(i));
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.setDensity(canvas.getDensity());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                if (c3432a.f13893h) {
                    m15736l(canvas, c3432a);
                }
                return i + 1;
            } else if (m15738p(i)) {
                return i;
            } else {
                i--;
            }
        }
        return 0;
    }

    /* renamed from: r */
    private void m15740r(int i, Canvas canvas) {
        C3432a c3432a = this.f13922f[i];
        int i2 = c3432a.f13889d;
        int i3 = this.f13923g;
        int i4 = i2 / i3;
        int i5 = c3432a.f13890e / i3;
        int i6 = c3432a.f13887b / i3;
        int i7 = c3432a.f13888c / i3;
        WebpFrame frame = this.f13918b.getFrame(i);
        try {
            try {
                Bitmap mo13435a = this.f13919c.mo13435a(i4, i5, this.f13928l);
                mo13435a.eraseColor(0);
                mo13435a.setDensity(canvas.getDensity());
                frame.renderFrame(i4, i5, mo13435a);
                canvas.drawBitmap(mo13435a, i6, i7, (Paint) null);
                this.f13919c.mo13437c(mo13435a);
            } catch (IllegalStateException unused) {
                Log.e("WebpDecoder", "Rendering of frame failed. Frame number: " + i);
            }
        } finally {
            frame.dispose();
        }
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: a */
    public Bitmap mo12794a() {
        Bitmap bitmap;
        int mo12802h = mo12802h();
        Bitmap mo13435a = this.f13919c.mo13435a(this.f13925i, this.f13924h, Bitmap.Config.ARGB_8888);
        mo13435a.eraseColor(0);
        if (Build.VERSION.SDK_INT >= 24) {
            mo13435a.setDensity(DisplayMetrics.DENSITY_DEVICE_STABLE);
        }
        Canvas canvas = new Canvas(mo13435a);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        if (!this.f13927k.mo12843c() && (bitmap = this.f13929m.get(Integer.valueOf(mo12802h))) != null) {
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "hit frame bitmap from memory cache, frameNumber=" + mo12802h);
            }
            bitmap.setDensity(canvas.getDensity());
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return mo13435a;
        }
        int m15739q = !m15738p(mo12802h) ? m15739q(mo12802h - 1, canvas) : mo12802h;
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "frameNumber=" + mo12802h + ", nextIndex=" + m15739q);
        }
        while (m15739q < mo12802h) {
            C3432a c3432a = this.f13922f[m15739q];
            if (!c3432a.f13892g) {
                m15736l(canvas, c3432a);
            }
            m15740r(m15739q, canvas);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "renderFrame, index=" + m15739q + ", blend=" + c3432a.f13892g + ", dispose=" + c3432a.f13893h);
            }
            if (c3432a.f13893h) {
                m15736l(canvas, c3432a);
            }
            m15739q++;
        }
        C3432a c3432a2 = this.f13922f[mo12802h];
        if (!c3432a2.f13892g) {
            m15736l(canvas, c3432a2);
        }
        m15740r(mo12802h, canvas);
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "renderFrame, index=" + mo12802h + ", blend=" + c3432a2.f13892g + ", dispose=" + c3432a2.f13893h);
        }
        m15735k(mo12802h, mo13435a);
        return mo13435a;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: b */
    public void mo12795b() {
        this.f13920d = (this.f13920d + 1) % this.f13918b.getFrameCount();
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: c */
    public int mo12796c() {
        return this.f13918b.getFrameCount();
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    public void clear() {
        this.f13918b.dispose();
        this.f13918b = null;
        this.f13929m.evictAll();
        this.f13917a = null;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: d */
    public int mo12798d() {
        int i;
        if (this.f13921e.length == 0 || (i = this.f13920d) < 0) {
            return 0;
        }
        return mo12805n(i);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: e */
    public void mo12799e(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888) {
            this.f13928l = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: f */
    public ByteBuffer mo12800f() {
        return this.f13917a;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: g */
    public void mo12801g() {
        this.f13920d = -1;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: h */
    public int mo12802h() {
        return this.f13920d;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a
    /* renamed from: i */
    public int mo12803i() {
        return this.f13918b.getSizeInBytes();
    }

    /* renamed from: m */
    public C3456n mo12804m() {
        return this.f13927k;
    }

    /* renamed from: n */
    public int mo12805n(int i) {
        if (i >= 0) {
            int[] iArr = this.f13921e;
            if (i < iArr.length) {
                return iArr[i];
            }
        }
        return -1;
    }

    /* renamed from: s */
    public void mo12806s(C3872c c3872c, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int highestOneBit = Integer.highestOneBit(i);
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f13917a = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f13923g = highestOneBit;
        this.f13925i = this.f13918b.getWidth() / highestOneBit;
        this.f13924h = this.f13918b.getHeight() / highestOneBit;
    }
}
