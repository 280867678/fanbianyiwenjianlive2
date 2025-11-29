package com.bumptech.glide.integration.webp.p272d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.integration.webp.C3452c;
import com.bumptech.glide.integration.webp.WebpBitmapFactory;
import com.bumptech.glide.load.C3529f;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3496b;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p281d.AbstractC3788m;
import com.bumptech.glide.load.p280q.p281d.C3758a0;
import com.bumptech.glide.load.p280q.p281d.C3775e;
import com.bumptech.glide.load.p280q.p281d.C3796n;
import com.bumptech.glide.p295t.C3951f;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.integration.webp.d.j */
/* loaded from: classes.dex */
public final class C3468j {

    /* renamed from: a */
    public static final C3539i<Boolean> f13937a = C3539i.m13928f("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.DisableDecoder", Boolean.FALSE);

    /* renamed from: b */
    private static final C3796n.AbstractC3798b f13938b = new C3469a();

    /* renamed from: c */
    private static final Queue<BitmapFactory.Options> f13939c = C3957k.m12954f(0);

    /* renamed from: d */
    private final AbstractC3559e f13940d;

    /* renamed from: e */
    private final DisplayMetrics f13941e;

    /* renamed from: f */
    private final AbstractC3554b f13942f;

    /* renamed from: g */
    private final List<ImageHeaderParser> f13943g;

    /* renamed from: com.bumptech.glide.integration.webp.d.j$a */
    /* loaded from: classes.dex */
    static class C3469a implements C3796n.AbstractC3798b {
        C3469a() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3796n.AbstractC3798b
        /* renamed from: a */
        public void mo13424a(AbstractC3559e abstractC3559e, Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3796n.AbstractC3798b
        /* renamed from: b */
        public void mo13423b() {
        }
    }

    public C3468j(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, AbstractC3559e abstractC3559e, AbstractC3554b abstractC3554b) {
        this.f13943g = list;
        this.f13941e = (DisplayMetrics) C3956j.m12961d(displayMetrics);
        this.f13940d = (AbstractC3559e) C3956j.m12961d(abstractC3559e);
        this.f13942f = (AbstractC3554b) C3956j.m12961d(abstractC3554b);
    }

    /* renamed from: a */
    private static int m14109a(double d) {
        int m14091s = m14091s(1.0E9d * d);
        return m14091s((d / (m14091s / 1.0E9f)) * m14091s);
    }

    /* renamed from: b */
    private void m14108b(InputStream inputStream, EnumC3496b enumC3496b, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (enumC3496b == EnumC3496b.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        boolean z3 = false;
        try {
            z3 = C3529f.m13938e(this.f13943g, inputStream, this.f13942f).hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("WebpDownsampler", 3)) {
                Log.d("WebpDownsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC3496b, e);
            }
        }
        Bitmap.Config config = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config != Bitmap.Config.RGB_565 && config != Bitmap.Config.ARGB_4444 && config != Bitmap.Config.ALPHA_8) {
            return;
        }
        options.inDither = true;
    }

    /* renamed from: c */
    static void m14107c(ImageHeaderParser.ImageType imageType, InputStream inputStream, C3796n.AbstractC3798b abstractC3798b, AbstractC3559e abstractC3559e, AbstractC3788m abstractC3788m, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) {
        int floor;
        int floor2;
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float mo13487b = (i == 90 || i == 270) ? abstractC3788m.mo13487b(i3, i2, i4, i5) : abstractC3788m.mo13487b(i2, i3, i4, i5);
        if (mo13487b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + mo13487b + " from: " + abstractC3788m + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        AbstractC3788m.EnumC3795g mo13488a = abstractC3788m.mo13488a(i2, i3, i4, i5);
        if (mo13488a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i2;
        float f2 = i3;
        int m14091s = i2 / m14091s(mo13487b * f);
        int m14091s2 = i3 / m14091s(mo13487b * f2);
        AbstractC3788m.EnumC3795g enumC3795g = AbstractC3788m.EnumC3795g.MEMORY;
        int max = Math.max(1, Integer.highestOneBit(mo13488a == enumC3795g ? Math.max(m14091s, m14091s2) : Math.min(m14091s, m14091s2)));
        if (mo13488a == enumC3795g && max < 1.0f / mo13487b) {
            max <<= 1;
        }
        options.inSampleSize = max;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float min = Math.min(max, 8);
            floor = (int) Math.ceil(f / min);
            floor2 = (int) Math.ceil(f2 / min);
            int i6 = max / 8;
            if (i6 > 0) {
                floor /= i6;
                floor2 /= i6;
            }
        } else {
            if (imageType != ImageHeaderParser.ImageType.PNG && imageType != ImageHeaderParser.ImageType.PNG_A) {
                if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        float f3 = max;
                        floor = Math.round(f / f3);
                        floor2 = Math.round(f2 / f3);
                    }
                } else if (i2 % max == 0 && i3 % max == 0) {
                    floor = i2 / max;
                    floor2 = i3 / max;
                } else {
                    int[] m14100j = m14100j(inputStream, options, abstractC3798b, abstractC3559e);
                    floor = m14100j[0];
                    floor2 = m14100j[1];
                }
            }
            float f4 = max;
            floor = (int) Math.floor(f / f4);
            floor2 = (int) Math.floor(f2 / f4);
        }
        double mo13487b2 = abstractC3788m.mo13487b(floor, floor2, i4, i5);
        if (Build.VERSION.SDK_INT >= 19) {
            options.inTargetDensity = m14109a(mo13487b2);
            options.inDensity = 1000000000;
        }
        if (m14096n(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (!Log.isLoggable("WebpDownsampler", 2)) {
            return;
        }
        Log.v("WebpDownsampler", "Calculate scaling, source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "], power of two scaled: [" + floor + "x" + floor2 + "], exact scale factor: " + mo13487b + ", power of 2 sample size: " + max + ", adjusted scale factor: " + mo13487b2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
    }

    /* renamed from: f */
    private Bitmap m14104f(InputStream inputStream, BitmapFactory.Options options, AbstractC3788m abstractC3788m, EnumC3496b enumC3496b, boolean z, int i, int i2, boolean z2, C3796n.AbstractC3798b abstractC3798b) {
        C3468j c3468j;
        int round;
        int round2;
        int i3;
        long m12977b = C3951f.m12977b();
        int[] m14100j = m14100j(inputStream, options, abstractC3798b, this.f13940d);
        boolean z3 = false;
        int i4 = m14100j[0];
        int i5 = m14100j[1];
        String str = options.outMimeType;
        boolean z4 = (i4 == -1 || i5 == -1) ? false : z;
        int m13941b = C3529f.m13941b(this.f13943g, inputStream, this.f13942f);
        int m13536j = C3758a0.m13536j(m13941b);
        boolean m13533m = C3758a0.m13533m(m13941b);
        int i6 = i == Integer.MIN_VALUE ? i4 : i;
        int i7 = i2 == Integer.MIN_VALUE ? i5 : i2;
        ImageHeaderParser.ImageType m13938e = C3529f.m13938e(this.f13943g, inputStream, this.f13942f);
        m14107c(m13938e, inputStream, abstractC3798b, this.f13940d, abstractC3788m, m13536j, i4, i5, i6, i7, options);
        m14108b(inputStream, enumC3496b, z4, m13533m, options, i6, i7);
        if (Build.VERSION.SDK_INT >= 19) {
            z3 = true;
        }
        if (options.inSampleSize == 1 || z3) {
            c3468j = this;
            if (c3468j.m14089u(m13938e)) {
                if (!z2 || !z3) {
                    float f = m14096n(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i8 = options.inSampleSize;
                    float f2 = i8;
                    round = Math.round(((int) Math.ceil(i4 / f2)) * f);
                    round2 = Math.round(((int) Math.ceil(i5 / f2)) * f);
                    if (Log.isLoggable("WebpDownsampler", 2)) {
                        Log.v("WebpDownsampler", "Calculated target [" + round + "x" + round2 + "] for source [" + i4 + "x" + i5 + "], sampleSize: " + i8 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f);
                    }
                } else {
                    round = i6;
                    round2 = i7;
                }
                if (round > 0 && round2 > 0) {
                    m14090t(options, c3468j.f13940d, round, round2);
                }
            }
        } else {
            c3468j = this;
        }
        Bitmap m14103g = m14103g(inputStream, options, abstractC3798b, c3468j.f13940d);
        abstractC3798b.mo13424a(c3468j.f13940d, m14103g);
        if (Log.isLoggable("WebpDownsampler", 2)) {
            i3 = m13941b;
            m14095o(i4, i5, str, options, m14103g, i, i2, m12977b);
        } else {
            i3 = m13941b;
        }
        Bitmap bitmap = null;
        if (m14103g != null) {
            m14103g.setDensity(c3468j.f13941e.densityDpi);
            bitmap = C3758a0.m13532n(c3468j.f13940d, m14103g, i3);
            if (!m14103g.equals(bitmap)) {
                c3468j.f13940d.mo13458c(m14103g);
            }
        }
        return bitmap;
    }

    /* renamed from: g */
    private static Bitmap m14103g(InputStream inputStream, BitmapFactory.Options options, C3796n.AbstractC3798b abstractC3798b, AbstractC3559e abstractC3559e) {
        if (options.inJustDecodeBounds) {
            inputStream.mark(10485760);
        } else {
            abstractC3798b.mo13423b();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        C3758a0.m13537i().lock();
        try {
            try {
                Bitmap decodeStream = WebpBitmapFactory.decodeStream(inputStream, null, options);
                C3758a0.m13537i().unlock();
                if (options.inJustDecodeBounds) {
                    inputStream.reset();
                }
                return decodeStream;
            } catch (IllegalArgumentException e) {
                IOException m14094p = m14094p(e, i, i2, str, options);
                if (Log.isLoggable("WebpDownsampler", 3)) {
                    Log.d("WebpDownsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", m14094p);
                }
                if (options.inBitmap == null) {
                    throw m14094p;
                }
                try {
                    inputStream.reset();
                    abstractC3559e.mo13458c(options.inBitmap);
                    options.inBitmap = null;
                    Bitmap m14103g = m14103g(inputStream, options, abstractC3798b, abstractC3559e);
                    C3758a0.m13537i().unlock();
                    return m14103g;
                } catch (IOException unused) {
                    throw m14094p;
                }
            }
        } catch (Throwable th) {
            C3758a0.m13537i().unlock();
            throw th;
        }
    }

    @TargetApi(19)
    /* renamed from: h */
    private static String m14102h(Bitmap bitmap) {
        String str;
        if (bitmap == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            str = " (" + bitmap.getAllocationByteCount() + ")";
        } else {
            str = "";
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + str;
    }

    /* renamed from: i */
    private static synchronized BitmapFactory.Options m14101i() {
        BitmapFactory.Options poll;
        synchronized (C3468j.class) {
            Queue<BitmapFactory.Options> queue = f13939c;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m14092r(poll);
            }
        }
        return poll;
    }

    /* renamed from: j */
    private static int[] m14100j(InputStream inputStream, BitmapFactory.Options options, C3796n.AbstractC3798b abstractC3798b, AbstractC3559e abstractC3559e) {
        options.inJustDecodeBounds = true;
        m14103g(inputStream, options, abstractC3798b, abstractC3559e);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: k */
    private static String m14099k(BitmapFactory.Options options) {
        return m14102h(options.inBitmap);
    }

    /* renamed from: n */
    private static boolean m14096n(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* renamed from: o */
    private static void m14095o(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("WebpDownsampler", "Decoded " + m14102h(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m14099k(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C3951f.m12978a(j));
    }

    /* renamed from: p */
    private static IOException m14094p(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m14099k(options), illegalArgumentException);
    }

    /* renamed from: q */
    private static void m14093q(BitmapFactory.Options options) {
        m14092r(options);
        Queue<BitmapFactory.Options> queue = f13939c;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: r */
    private static void m14092r(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* renamed from: s */
    private static int m14091s(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: t */
    private static void m14090t(BitmapFactory.Options options, AbstractC3559e abstractC3559e, int i, int i2) {
        if (Build.VERSION.SDK_INT < 26 || options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            options.inBitmap = abstractC3559e.mo13868e(i, i2, options.inPreferredConfig);
        }
    }

    /* renamed from: u */
    private boolean m14089u(ImageHeaderParser.ImageType imageType) {
        return Build.VERSION.SDK_INT >= 19;
    }

    /* renamed from: d */
    public AbstractC3658v<Bitmap> m14106d(InputStream inputStream, int i, int i2, C3542j c3542j) {
        return m14105e(inputStream, i, i2, c3542j, f13938b);
    }

    /* renamed from: e */
    public AbstractC3658v<Bitmap> m14105e(InputStream inputStream, int i, int i2, C3542j c3542j, C3796n.AbstractC3798b abstractC3798b) {
        C3956j.m12964a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f13942f.mo13886e(BufferedRandomAccessFile.BuffSz_, byte[].class);
        BitmapFactory.Options m14101i = m14101i();
        m14101i.inTempStorage = bArr;
        EnumC3496b enumC3496b = (EnumC3496b) c3542j.m13926b(C3796n.f14583a);
        AbstractC3788m abstractC3788m = (AbstractC3788m) c3542j.m13926b(C3796n.f14585c);
        boolean booleanValue = ((Boolean) c3542j.m13926b(C3796n.f14586d)).booleanValue();
        C3539i<Boolean> c3539i = C3796n.f14587e;
        try {
            return C3775e.m13508d(m14104f(inputStream, m14101i, abstractC3788m, enumC3496b, c3542j.m13926b(c3539i) != null && ((Boolean) c3542j.m13926b(c3539i)).booleanValue(), i, i2, booleanValue, abstractC3798b), this.f13940d);
        } finally {
            m14093q(m14101i);
            this.f13942f.mo13887d(bArr, byte[].class);
        }
    }

    /* renamed from: l */
    public boolean m14098l(InputStream inputStream, C3542j c3542j) {
        if (((Boolean) c3542j.m13926b(f13937a)).booleanValue() || C3452c.f13900a) {
            return false;
        }
        C3452c.EnumC3457e m14147b = C3452c.m14147b(inputStream, this.f13942f);
        return C3452c.m14141h(m14147b) && m14147b != C3452c.EnumC3457e.WEBP_SIMPLE;
    }

    /* renamed from: m */
    public boolean m14097m(ByteBuffer byteBuffer, C3542j c3542j) {
        if (((Boolean) c3542j.m13926b(f13937a)).booleanValue() || C3452c.f13900a) {
            return false;
        }
        C3452c.EnumC3457e m14146c = C3452c.m14146c(byteBuffer);
        return C3452c.m14141h(m14146c) && m14146c != C3452c.EnumC3457e.WEBP_SIMPLE;
    }
}
