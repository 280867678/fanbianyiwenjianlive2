package com.bumptech.glide.integration.webp.p273d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.integration.webp.C3434c;
import com.bumptech.glide.integration.webp.WebpBitmapFactory;
import com.bumptech.glide.load.C3511f;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3478b;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p282d.AbstractC3770m;
import com.bumptech.glide.load.p281q.p282d.C3740a0;
import com.bumptech.glide.load.p281q.p282d.C3757e;
import com.bumptech.glide.load.p281q.p282d.C3778n;
import com.bumptech.glide.p296t.C3933f;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.integration.webp.d.j */
/* loaded from: classes.dex */
public final class C3450j {

    /* renamed from: a */
    public static final C3521i<Boolean> f13931a = C3521i.m16026f("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.DisableDecoder", Boolean.FALSE);

    /* renamed from: b */
    private static final C3778n.AbstractC3780b f13932b = new C3451a();

    /* renamed from: c */
    private static final Queue<BitmapFactory.Options> f13933c = C3939k.m17446f(0);

    /* renamed from: d */
    private final AbstractC3541e f13934d;

    /* renamed from: e */
    private final DisplayMetrics f13935e;

    /* renamed from: f */
    private final AbstractC3536b f13936f;

    /* renamed from: g */
    private final List<ImageHeaderParser> f13937g;

    /* renamed from: com.bumptech.glide.integration.webp.d.j$a */
    /* loaded from: classes.dex */
    static class C3451a implements C3778n.AbstractC3780b {
        C3451a() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3778n.AbstractC3780b
        /* renamed from: a */
        public void mo12813a(AbstractC3541e abstractC3541e, Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3778n.AbstractC3780b
        /* renamed from: b */
        public void mo12814b() {
        }
    }

    public C3450j(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, AbstractC3541e abstractC3541e, AbstractC3536b abstractC3536b) {
        this.f13937g = list;
        this.f13935e = (DisplayMetrics) C3938j.m17439d(displayMetrics);
        this.f13934d = (AbstractC3541e) C3938j.m17439d(abstractC3541e);
        this.f13936f = (AbstractC3536b) C3938j.m17439d(abstractC3536b);
    }

    /* renamed from: a */
    private static int m15754a(double d) {
        int m15768s = m15768s(1.0E9d * d);
        return m15768s((d / (m15768s / 1.0E9f)) * m15768s);
    }

    /* renamed from: b */
    private void m15755b(InputStream inputStream, EnumC3478b enumC3478b, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (enumC3478b == EnumC3478b.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        boolean z3 = false;
        try {
            z3 = C3511f.m16011e(this.f13937g, inputStream, this.f13936f).hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("WebpDownsampler", 3)) {
                Log.d("WebpDownsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC3478b, e);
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
    static void m15756c(ImageHeaderParser.ImageType imageType, InputStream inputStream, C3778n.AbstractC3780b abstractC3780b, AbstractC3541e abstractC3541e, AbstractC3770m abstractC3770m, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) {
        int floor;
        int floor2;
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float mo13384b = (i == 90 || i == 270) ? abstractC3770m.mo13384b(i3, i2, i4, i5) : abstractC3770m.mo13384b(i2, i3, i4, i5);
        if (mo13384b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + mo13384b + " from: " + abstractC3770m + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        AbstractC3770m.EnumC3777g mo13383a = abstractC3770m.mo13383a(i2, i3, i4, i5);
        if (mo13383a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i2;
        float f2 = i3;
        int m15768s = i2 / m15768s(mo13384b * f);
        int m15768s2 = i3 / m15768s(mo13384b * f2);
        AbstractC3770m.EnumC3777g enumC3777g = AbstractC3770m.EnumC3777g.MEMORY;
        int max = Math.max(1, Integer.highestOneBit(mo13383a == enumC3777g ? Math.max(m15768s, m15768s2) : Math.min(m15768s, m15768s2)));
        if (mo13383a == enumC3777g && max < 1.0f / mo13384b) {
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
                    int[] m15761j = m15761j(inputStream, options, abstractC3780b, abstractC3541e);
                    floor = m15761j[0];
                    floor2 = m15761j[1];
                }
            }
            float f4 = max;
            floor = (int) Math.floor(f / f4);
            floor2 = (int) Math.floor(f2 / f4);
        }
        double mo13384b2 = abstractC3770m.mo13384b(floor, floor2, i4, i5);
        if (Build.VERSION.SDK_INT >= 19) {
            options.inTargetDensity = m15754a(mo13384b2);
            options.inDensity = 1000000000;
        }
        if (m15763n(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (!Log.isLoggable("WebpDownsampler", 2)) {
            return;
        }
        Log.v("WebpDownsampler", "Calculate scaling, source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "], power of two scaled: [" + floor + "x" + floor2 + "], exact scale factor: " + mo13384b + ", power of 2 sample size: " + max + ", adjusted scale factor: " + mo13384b2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
    }

    /* renamed from: f */
    private Bitmap m15757f(InputStream inputStream, BitmapFactory.Options options, AbstractC3770m abstractC3770m, EnumC3478b enumC3478b, boolean z, int i, int i2, boolean z2, C3778n.AbstractC3780b abstractC3780b) {
        C3450j c3450j;
        int round;
        int round2;
        int i3;
        long m17423b = C3933f.m17423b();
        int[] m15761j = m15761j(inputStream, options, abstractC3780b, this.f13934d);
        boolean z3 = false;
        int i4 = m15761j[0];
        int i5 = m15761j[1];
        String str = options.outMimeType;
        boolean z4 = (i4 == -1 || i5 == -1) ? false : z;
        int m16008b = C3511f.m16008b(this.f13937g, inputStream, this.f13936f);
        int m16653j = C3740a0.m16653j(m16008b);
        boolean m16656m = C3740a0.m16656m(m16008b);
        int i6 = i == Integer.MIN_VALUE ? i4 : i;
        int i7 = i2 == Integer.MIN_VALUE ? i5 : i2;
        ImageHeaderParser.ImageType m16011e = C3511f.m16011e(this.f13937g, inputStream, this.f13936f);
        m15756c(m16011e, inputStream, abstractC3780b, this.f13934d, abstractC3770m, m16653j, i4, i5, i6, i7, options);
        m15755b(inputStream, enumC3478b, z4, m16656m, options, i6, i7);
        if (Build.VERSION.SDK_INT >= 19) {
            z3 = true;
        }
        if (options.inSampleSize == 1 || z3) {
            c3450j = this;
            if (c3450j.m15770u(m16011e)) {
                if (!z2 || !z3) {
                    float f = m15763n(options) ? options.inTargetDensity / options.inDensity : 1.0f;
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
                    m15769t(options, c3450j.f13934d, round, round2);
                }
            }
        } else {
            c3450j = this;
        }
        Bitmap m15758g = m15758g(inputStream, options, abstractC3780b, c3450j.f13934d);
        abstractC3780b.mo12813a(c3450j.f13934d, m15758g);
        if (Log.isLoggable("WebpDownsampler", 2)) {
            i3 = m16008b;
            m15764o(i4, i5, str, options, m15758g, i, i2, m17423b);
        } else {
            i3 = m16008b;
        }
        Bitmap bitmap = null;
        if (m15758g != null) {
            m15758g.setDensity(c3450j.f13935e.densityDpi);
            bitmap = C3740a0.m16657n(c3450j.f13934d, m15758g, i3);
            if (!m15758g.equals(bitmap)) {
                c3450j.f13934d.mo13046c(m15758g);
            }
        }
        return bitmap;
    }

    /* renamed from: g */
    private static Bitmap m15758g(InputStream inputStream, BitmapFactory.Options options, C3778n.AbstractC3780b abstractC3780b, AbstractC3541e abstractC3541e) {
        if (options.inJustDecodeBounds) {
            inputStream.mark(10485760);
        } else {
            abstractC3780b.mo12814b();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        C3740a0.m16652i().lock();
        try {
            try {
                Bitmap decodeStream = WebpBitmapFactory.decodeStream(inputStream, null, options);
                C3740a0.m16652i().unlock();
                if (options.inJustDecodeBounds) {
                    inputStream.reset();
                }
                return decodeStream;
            } catch (IllegalArgumentException e) {
                IOException m15765p = m15765p(e, i, i2, str, options);
                if (Log.isLoggable("WebpDownsampler", 3)) {
                    Log.d("WebpDownsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", m15765p);
                }
                if (options.inBitmap == null) {
                    throw m15765p;
                }
                try {
                    inputStream.reset();
                    abstractC3541e.mo13046c(options.inBitmap);
                    options.inBitmap = null;
                    Bitmap m15758g = m15758g(inputStream, options, abstractC3780b, abstractC3541e);
                    C3740a0.m16652i().unlock();
                    return m15758g;
                } catch (IOException unused) {
                    throw m15765p;
                }
            }
        } catch (Throwable th) {
            C3740a0.m16652i().unlock();
            throw th;
        }
    }

    @TargetApi(19)
    /* renamed from: h */
    private static String m15759h(Bitmap bitmap) {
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
    private static synchronized BitmapFactory.Options m15760i() {
        BitmapFactory.Options poll;
        synchronized (C3450j.class) {
            Queue<BitmapFactory.Options> queue = f13933c;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m15767r(poll);
            }
        }
        return poll;
    }

    /* renamed from: j */
    private static int[] m15761j(InputStream inputStream, BitmapFactory.Options options, C3778n.AbstractC3780b abstractC3780b, AbstractC3541e abstractC3541e) {
        options.inJustDecodeBounds = true;
        m15758g(inputStream, options, abstractC3780b, abstractC3541e);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: k */
    private static String m15762k(BitmapFactory.Options options) {
        return m15759h(options.inBitmap);
    }

    /* renamed from: n */
    private static boolean m15763n(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* renamed from: o */
    private static void m15764o(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("WebpDownsampler", "Decoded " + m15759h(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m15762k(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C3933f.m17422a(j));
    }

    /* renamed from: p */
    private static IOException m15765p(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m15762k(options), illegalArgumentException);
    }

    /* renamed from: q */
    private static void m15766q(BitmapFactory.Options options) {
        m15767r(options);
        Queue<BitmapFactory.Options> queue = f13933c;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: r */
    private static void m15767r(BitmapFactory.Options options) {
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
    private static int m15768s(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: t */
    private static void m15769t(BitmapFactory.Options options, AbstractC3541e abstractC3541e, int i, int i2) {
        if (Build.VERSION.SDK_INT < 26 || options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            options.inBitmap = abstractC3541e.mo13048e(i, i2, options.inPreferredConfig);
        }
    }

    /* renamed from: u */
    private boolean m15770u(ImageHeaderParser.ImageType imageType) {
        return Build.VERSION.SDK_INT >= 19;
    }

    /* renamed from: d */
    public AbstractC3640v<Bitmap> mo12809d(InputStream inputStream, int i, int i2, C3524j c3524j) {
        return mo12810e(inputStream, i, i2, c3524j, f13932b);
    }

    /* renamed from: e */
    public AbstractC3640v<Bitmap> mo12810e(InputStream inputStream, int i, int i2, C3524j c3524j, C3778n.AbstractC3780b abstractC3780b) {
        C3938j.m17436a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f13936f.mo13025e(BufferedRandomAccessFile.BuffSz_, byte[].class);
        BitmapFactory.Options m15760i = m15760i();
        m15760i.inTempStorage = bArr;
        EnumC3478b enumC3478b = (EnumC3478b) c3524j.mo13002b(C3778n.f14577a);
        AbstractC3770m abstractC3770m = (AbstractC3770m) c3524j.mo13002b(C3778n.f14579c);
        boolean booleanValue = ((Boolean) c3524j.mo13002b(C3778n.f14580d)).booleanValue();
        C3521i<Boolean> c3521i = C3778n.f14581e;
        try {
            return C3757e.m16693d(m15757f(inputStream, m15760i, abstractC3770m, enumC3478b, c3524j.mo13002b(c3521i) != null && ((Boolean) c3524j.mo13002b(c3521i)).booleanValue(), i, i2, booleanValue, abstractC3780b), this.f13934d);
        } finally {
            m15766q(m15760i);
            this.f13936f.mo13024d(bArr, byte[].class);
        }
    }

    /* renamed from: l */
    public boolean mo12811l(InputStream inputStream, C3524j c3524j) {
        if (((Boolean) c3524j.mo13002b(f13931a)).booleanValue() || C3434c.f13894a) {
            return false;
        }
        C3434c.EnumC3439e m15689b = C3434c.m15689b(inputStream, this.f13936f);
        return C3434c.m15695h(m15689b) && m15689b != C3434c.EnumC3439e.WEBP_SIMPLE;
    }

    /* renamed from: m */
    public boolean mo12812m(ByteBuffer byteBuffer, C3524j c3524j) {
        if (((Boolean) c3524j.mo13002b(f13931a)).booleanValue() || C3434c.f13894a) {
            return false;
        }
        C3434c.EnumC3439e m15690c = C3434c.m15690c(byteBuffer);
        return C3434c.m15695h(m15690c) && m15690c != C3434c.EnumC3439e.WEBP_SIMPLE;
    }
}
