package com.bumptech.glide.integration.webp.p277d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.integration.webp.C3525c;
import com.bumptech.glide.integration.webp.WebpBitmapFactory;
import com.bumptech.glide.load.C3602f;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3569b;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.p286d.AbstractC3861m;
import com.bumptech.glide.load.p285q.p286d.C3831a0;
import com.bumptech.glide.load.p285q.p286d.C3848e;
import com.bumptech.glide.load.p285q.p286d.C3869n;
import com.bumptech.glide.p300t.C4024f;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.integration.webp.d.j */
/* loaded from: classes.dex */
public final class C3541j {

    /* renamed from: a */
    public static final C3612i<Boolean> f14110a = C3612i.m14839f("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.DisableDecoder", Boolean.FALSE);

    /* renamed from: b */
    private static final C3869n.AbstractC3871b f14111b = new C3542a();

    /* renamed from: c */
    private static final Queue<BitmapFactory.Options> f14112c = C4030k.m13865f(0);

    /* renamed from: d */
    private final AbstractC3632e f14113d;

    /* renamed from: e */
    private final DisplayMetrics f14114e;

    /* renamed from: f */
    private final AbstractC3627b f14115f;

    /* renamed from: g */
    private final List<ImageHeaderParser> f14116g;

    /* renamed from: com.bumptech.glide.integration.webp.d.j$a */
    /* loaded from: classes.dex */
    static class C3542a implements C3869n.AbstractC3871b {
        C3542a() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3869n.AbstractC3871b
        /* renamed from: a */
        public void mo14335a(AbstractC3632e abstractC3632e, Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3869n.AbstractC3871b
        /* renamed from: b */
        public void mo14334b() {
        }
    }

    public C3541j(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, AbstractC3632e abstractC3632e, AbstractC3627b abstractC3627b) {
        this.f14116g = list;
        this.f14114e = (DisplayMetrics) C4029j.m13872d(displayMetrics);
        this.f14113d = (AbstractC3632e) C4029j.m13872d(abstractC3632e);
        this.f14115f = (AbstractC3627b) C4029j.m13872d(abstractC3627b);
    }

    /* renamed from: a */
    private static int m15020a(double d) {
        int m15002s = m15002s(1.0E9d * d);
        return m15002s((d / (m15002s / 1.0E9f)) * m15002s);
    }

    /* renamed from: b */
    private void m15019b(InputStream inputStream, EnumC3569b enumC3569b, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (enumC3569b == EnumC3569b.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        boolean z3 = false;
        try {
            z3 = C3602f.m14849e(this.f14116g, inputStream, this.f14115f).hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("WebpDownsampler", 3)) {
                Log.d("WebpDownsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC3569b, e);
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
    static void m15018c(ImageHeaderParser.ImageType imageType, InputStream inputStream, C3869n.AbstractC3871b abstractC3871b, AbstractC3632e abstractC3632e, AbstractC3861m abstractC3861m, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) {
        int floor;
        int floor2;
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float mo14398b = (i == 90 || i == 270) ? abstractC3861m.mo14398b(i3, i2, i4, i5) : abstractC3861m.mo14398b(i2, i3, i4, i5);
        if (mo14398b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + mo14398b + " from: " + abstractC3861m + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        AbstractC3861m.EnumC3868g mo14399a = abstractC3861m.mo14399a(i2, i3, i4, i5);
        if (mo14399a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i2;
        float f2 = i3;
        int m15002s = i2 / m15002s(mo14398b * f);
        int m15002s2 = i3 / m15002s(mo14398b * f2);
        AbstractC3861m.EnumC3868g enumC3868g = AbstractC3861m.EnumC3868g.MEMORY;
        int max = Math.max(1, Integer.highestOneBit(mo14399a == enumC3868g ? Math.max(m15002s, m15002s2) : Math.min(m15002s, m15002s2)));
        if (mo14399a == enumC3868g && max < 1.0f / mo14398b) {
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
                    int[] m15011j = m15011j(inputStream, options, abstractC3871b, abstractC3632e);
                    floor = m15011j[0];
                    floor2 = m15011j[1];
                }
            }
            float f4 = max;
            floor = (int) Math.floor(f / f4);
            floor2 = (int) Math.floor(f2 / f4);
        }
        double mo14398b2 = abstractC3861m.mo14398b(floor, floor2, i4, i5);
        if (Build.VERSION.SDK_INT >= 19) {
            options.inTargetDensity = m15020a(mo14398b2);
            options.inDensity = 1000000000;
        }
        if (m15007n(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (!Log.isLoggable("WebpDownsampler", 2)) {
            return;
        }
        Log.v("WebpDownsampler", "Calculate scaling, source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "], power of two scaled: [" + floor + "x" + floor2 + "], exact scale factor: " + mo14398b + ", power of 2 sample size: " + max + ", adjusted scale factor: " + mo14398b2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
    }

    /* renamed from: f */
    private Bitmap m15015f(InputStream inputStream, BitmapFactory.Options options, AbstractC3861m abstractC3861m, EnumC3569b enumC3569b, boolean z, int i, int i2, boolean z2, C3869n.AbstractC3871b abstractC3871b) {
        C3541j c3541j;
        int round;
        int round2;
        int i3;
        long m13888b = C4024f.m13888b();
        int[] m15011j = m15011j(inputStream, options, abstractC3871b, this.f14113d);
        boolean z3 = false;
        int i4 = m15011j[0];
        int i5 = m15011j[1];
        String str = options.outMimeType;
        boolean z4 = (i4 == -1 || i5 == -1) ? false : z;
        int m14852b = C3602f.m14852b(this.f14116g, inputStream, this.f14115f);
        int m14447j = C3831a0.m14447j(m14852b);
        boolean m14444m = C3831a0.m14444m(m14852b);
        int i6 = i == Integer.MIN_VALUE ? i4 : i;
        int i7 = i2 == Integer.MIN_VALUE ? i5 : i2;
        ImageHeaderParser.ImageType m14849e = C3602f.m14849e(this.f14116g, inputStream, this.f14115f);
        m15018c(m14849e, inputStream, abstractC3871b, this.f14113d, abstractC3861m, m14447j, i4, i5, i6, i7, options);
        m15019b(inputStream, enumC3569b, z4, m14444m, options, i6, i7);
        if (Build.VERSION.SDK_INT >= 19) {
            z3 = true;
        }
        if (options.inSampleSize == 1 || z3) {
            c3541j = this;
            if (c3541j.m15000u(m14849e)) {
                if (!z2 || !z3) {
                    float f = m15007n(options) ? options.inTargetDensity / options.inDensity : 1.0f;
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
                    m15001t(options, c3541j.f14113d, round, round2);
                }
            }
        } else {
            c3541j = this;
        }
        Bitmap m15014g = m15014g(inputStream, options, abstractC3871b, c3541j.f14113d);
        abstractC3871b.mo14335a(c3541j.f14113d, m15014g);
        if (Log.isLoggable("WebpDownsampler", 2)) {
            i3 = m14852b;
            m15006o(i4, i5, str, options, m15014g, i, i2, m13888b);
        } else {
            i3 = m14852b;
        }
        Bitmap bitmap = null;
        if (m15014g != null) {
            m15014g.setDensity(c3541j.f14114e.densityDpi);
            bitmap = C3831a0.m14443n(c3541j.f14113d, m15014g, i3);
            if (!m15014g.equals(bitmap)) {
                c3541j.f14113d.mo14369c(m15014g);
            }
        }
        return bitmap;
    }

    /* renamed from: g */
    private static Bitmap m15014g(InputStream inputStream, BitmapFactory.Options options, C3869n.AbstractC3871b abstractC3871b, AbstractC3632e abstractC3632e) {
        if (options.inJustDecodeBounds) {
            inputStream.mark(10485760);
        } else {
            abstractC3871b.mo14334b();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        C3831a0.m14448i().lock();
        try {
            try {
                Bitmap decodeStream = WebpBitmapFactory.decodeStream(inputStream, null, options);
                C3831a0.m14448i().unlock();
                if (options.inJustDecodeBounds) {
                    inputStream.reset();
                }
                return decodeStream;
            } catch (IllegalArgumentException e) {
                IOException m15005p = m15005p(e, i, i2, str, options);
                if (Log.isLoggable("WebpDownsampler", 3)) {
                    Log.d("WebpDownsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", m15005p);
                }
                if (options.inBitmap == null) {
                    throw m15005p;
                }
                try {
                    inputStream.reset();
                    abstractC3632e.mo14369c(options.inBitmap);
                    options.inBitmap = null;
                    Bitmap m15014g = m15014g(inputStream, options, abstractC3871b, abstractC3632e);
                    C3831a0.m14448i().unlock();
                    return m15014g;
                } catch (IOException unused) {
                    throw m15005p;
                }
            }
        } catch (Throwable th) {
            C3831a0.m14448i().unlock();
            throw th;
        }
    }

    @TargetApi(19)
    /* renamed from: h */
    private static String m15013h(Bitmap bitmap) {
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
    private static synchronized BitmapFactory.Options m15012i() {
        BitmapFactory.Options poll;
        synchronized (C3541j.class) {
            Queue<BitmapFactory.Options> queue = f14112c;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m15003r(poll);
            }
        }
        return poll;
    }

    /* renamed from: j */
    private static int[] m15011j(InputStream inputStream, BitmapFactory.Options options, C3869n.AbstractC3871b abstractC3871b, AbstractC3632e abstractC3632e) {
        options.inJustDecodeBounds = true;
        m15014g(inputStream, options, abstractC3871b, abstractC3632e);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: k */
    private static String m15010k(BitmapFactory.Options options) {
        return m15013h(options.inBitmap);
    }

    /* renamed from: n */
    private static boolean m15007n(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* renamed from: o */
    private static void m15006o(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("WebpDownsampler", "Decoded " + m15013h(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m15010k(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C4024f.m13889a(j));
    }

    /* renamed from: p */
    private static IOException m15005p(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m15010k(options), illegalArgumentException);
    }

    /* renamed from: q */
    private static void m15004q(BitmapFactory.Options options) {
        m15003r(options);
        Queue<BitmapFactory.Options> queue = f14112c;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: r */
    private static void m15003r(BitmapFactory.Options options) {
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
    private static int m15002s(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: t */
    private static void m15001t(BitmapFactory.Options options, AbstractC3632e abstractC3632e, int i, int i2) {
        if (Build.VERSION.SDK_INT < 26 || options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            options.inBitmap = abstractC3632e.mo14779e(i, i2, options.inPreferredConfig);
        }
    }

    /* renamed from: u */
    private boolean m15000u(ImageHeaderParser.ImageType imageType) {
        return Build.VERSION.SDK_INT >= 19;
    }

    /* renamed from: d */
    public AbstractC3731v<Bitmap> m15017d(InputStream inputStream, int i, int i2, C3615j c3615j) {
        return m15016e(inputStream, i, i2, c3615j, f14111b);
    }

    /* renamed from: e */
    public AbstractC3731v<Bitmap> m15016e(InputStream inputStream, int i, int i2, C3615j c3615j, C3869n.AbstractC3871b abstractC3871b) {
        C4029j.m13875a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f14115f.mo14797e(BufferedRandomAccessFile.BuffSz_, byte[].class);
        BitmapFactory.Options m15012i = m15012i();
        m15012i.inTempStorage = bArr;
        EnumC3569b enumC3569b = (EnumC3569b) c3615j.m14837b(C3869n.f14756a);
        AbstractC3861m abstractC3861m = (AbstractC3861m) c3615j.m14837b(C3869n.f14758c);
        boolean booleanValue = ((Boolean) c3615j.m14837b(C3869n.f14759d)).booleanValue();
        C3612i<Boolean> c3612i = C3869n.f14760e;
        try {
            return C3848e.m14419d(m15015f(inputStream, m15012i, abstractC3861m, enumC3569b, c3615j.m14837b(c3612i) != null && ((Boolean) c3615j.m14837b(c3612i)).booleanValue(), i, i2, booleanValue, abstractC3871b), this.f14113d);
        } finally {
            m15004q(m15012i);
            this.f14115f.mo14798d(bArr, byte[].class);
        }
    }

    /* renamed from: l */
    public boolean m15009l(InputStream inputStream, C3615j c3615j) {
        if (((Boolean) c3615j.m14837b(f14110a)).booleanValue() || C3525c.f14073a) {
            return false;
        }
        C3525c.EnumC3530e m15058b = C3525c.m15058b(inputStream, this.f14115f);
        return C3525c.m15052h(m15058b) && m15058b != C3525c.EnumC3530e.WEBP_SIMPLE;
    }

    /* renamed from: m */
    public boolean m15008m(ByteBuffer byteBuffer, C3615j c3615j) {
        if (((Boolean) c3615j.m14837b(f14110a)).booleanValue() || C3525c.f14073a) {
            return false;
        }
        C3525c.EnumC3530e m15057c = C3525c.m15057c(byteBuffer);
        return C3525c.m15052h(m15057c) && m15057c != C3525c.EnumC3530e.WEBP_SIMPLE;
    }
}
