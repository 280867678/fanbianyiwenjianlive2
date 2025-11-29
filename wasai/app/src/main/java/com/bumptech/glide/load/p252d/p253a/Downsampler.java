package com.bumptech.glide.load.p252d.p253a;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.p253a.DownsampleStrategy;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;
import com.bumptech.glide.p241g.LogTime;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.d.a.l */
/* loaded from: classes.dex */
public final class Downsampler {

    /* renamed from: a */
    public static final Option<DecodeFormat> f14222a = Option.m10484a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.f13759c);
    @Deprecated

    /* renamed from: b */
    public static final Option<DownsampleStrategy> f14223b = DownsampleStrategy.f14218h;

    /* renamed from: c */
    public static final Option<Boolean> f14224c = Option.m10484a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", false);

    /* renamed from: d */
    public static final Option<Boolean> f14225d = Option.m10484a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", false);

    /* renamed from: e */
    private static final Set<String> f14226e = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* renamed from: f */
    private static final AbstractC2879a f14227f = new AbstractC2879a() { // from class: com.bumptech.glide.load.d.a.l.1
        @Override // com.bumptech.glide.load.p252d.p253a.Downsampler.AbstractC2879a
        /* renamed from: a */
        public void mo10621a() {
        }

        @Override // com.bumptech.glide.load.p252d.p253a.Downsampler.AbstractC2879a
        /* renamed from: a */
        public void mo10620a(BitmapPool eVar, Bitmap bitmap) {
        }
    };

    /* renamed from: g */
    private static final Set<ImageHeaderParser.ImageType> f14228g = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: h */
    private static final Queue<BitmapFactory.Options> f14229h = C2726k.m11206a(0);

    /* renamed from: i */
    private final BitmapPool f14230i;

    /* renamed from: j */
    private final DisplayMetrics f14231j;

    /* renamed from: k */
    private final ArrayPool f14232k;

    /* renamed from: l */
    private final List<ImageHeaderParser> f14233l;

    /* renamed from: m */
    private final HardwareConfigState f14234m = HardwareConfigState.m10634a();

    /* compiled from: Downsampler.java */
    /* renamed from: com.bumptech.glide.load.d.a.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC2879a {
        /* renamed from: a */
        void mo10621a();

        /* renamed from: a */
        void mo10620a(BitmapPool eVar, Bitmap bitmap) throws IOException;
    }

    /* renamed from: c */
    private static int m10645c(double d) {
        return (int) (d + 0.5d);
    }

    /* renamed from: a */
    public boolean m10656a(InputStream inputStream) {
        return true;
    }

    /* renamed from: a */
    public boolean m10649a(ByteBuffer byteBuffer) {
        return true;
    }

    public Downsampler(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, BitmapPool eVar, ArrayPool bVar) {
        this.f14233l = list;
        this.f14231j = (DisplayMetrics) C2725j.m11214a(displayMetrics);
        this.f14230i = (BitmapPool) C2725j.m11214a(eVar);
        this.f14232k = (ArrayPool) C2725j.m11214a(bVar);
    }

    /* renamed from: a */
    public Resource<Bitmap> m10655a(InputStream inputStream, int i, int i2, Options jVar) throws IOException {
        return m10654a(inputStream, i, i2, jVar, f14227f);
    }

    /* renamed from: a */
    public Resource<Bitmap> m10654a(InputStream inputStream, int i, int i2, Options jVar, AbstractC2879a aVar) throws IOException {
        C2725j.m11210a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f14232k.mo11038a(65536, byte[].class);
        BitmapFactory.Options a = m10664a();
        a.inTempStorage = bArr;
        DecodeFormat bVar = (DecodeFormat) jVar.m10479a(f14222a);
        try {
            return BitmapResource.m10688a(m10653a(inputStream, a, (DownsampleStrategy) jVar.m10479a(DownsampleStrategy.f14218h), bVar, jVar.m10479a(f14225d) != null && ((Boolean) jVar.m10479a(f14225d)).booleanValue(), i, i2, ((Boolean) jVar.m10479a(f14224c)).booleanValue(), aVar), this.f14230i);
        } finally {
            m10644c(a);
            this.f14232k.mo11033a((ArrayPool) bArr);
        }
    }

    /* renamed from: a */
    private Bitmap m10653a(InputStream inputStream, BitmapFactory.Options options, DownsampleStrategy kVar, DecodeFormat bVar, boolean z, int i, int i2, boolean z2, AbstractC2879a aVar) throws IOException {
        int i3;
        int i4;
        Downsampler lVar;
        int i5;
        int i6;
        int i7;
        long a = LogTime.m11226a();
        int[] a2 = m10652a(inputStream, options, aVar, this.f14230i);
        boolean z3 = false;
        int i8 = a2[0];
        int i9 = a2[1];
        String str = options.outMimeType;
        boolean z4 = (i8 == -1 || i9 == -1) ? false : z;
        int b = ImageHeaderParserUtils.m10488b(this.f14233l, inputStream, this.f14232k);
        int a3 = TransformationUtils.m10618a(b);
        boolean b2 = TransformationUtils.m10609b(b);
        if (i == Integer.MIN_VALUE) {
            i4 = i2;
            i3 = i8;
        } else {
            i4 = i2;
            i3 = i;
        }
        int i10 = i4 == Integer.MIN_VALUE ? i9 : i4;
        ImageHeaderParser.ImageType a4 = ImageHeaderParserUtils.m10490a(this.f14233l, inputStream, this.f14232k);
        m10657a(a4, inputStream, aVar, this.f14230i, kVar, a3, i8, i9, i3, i10, options);
        m10651a(inputStream, bVar, z4, b2, options, i3, i10);
        if (Build.VERSION.SDK_INT >= 19) {
            z3 = true;
        }
        if (options.inSampleSize == 1 || z3) {
            lVar = this;
            if (lVar.m10658a(a4)) {
                if (i8 < 0 || i9 < 0 || !z2 || !z3) {
                    float f = m10660a(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i11 = options.inSampleSize;
                    float f2 = i11;
                    i7 = Math.round(((int) Math.ceil(i8 / f2)) * f);
                    i6 = Math.round(((int) Math.ceil(i9 / f2)) * f);
                    if (Log.isLoggable("Downsampler", 2)) {
                        Log.v("Downsampler", "Calculated target [" + i7 + "x" + i6 + "] for source [" + i8 + "x" + i9 + "], sampleSize: " + i11 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f);
                    }
                } else {
                    i7 = i3;
                    i6 = i10;
                }
                if (i7 > 0 && i6 > 0) {
                    m10659a(options, lVar.f14230i, i7, i6);
                }
            }
        } else {
            lVar = this;
        }
        Bitmap b3 = m10646b(inputStream, options, aVar, lVar.f14230i);
        aVar.mo10620a(lVar.f14230i, b3);
        if (Log.isLoggable("Downsampler", 2)) {
            i5 = b;
            m10662a(i8, i9, str, options, b3, i, i2, a);
        } else {
            i5 = b;
        }
        Bitmap bitmap = null;
        if (b3 != null) {
            b3.setDensity(lVar.f14231j.densityDpi);
            bitmap = TransformationUtils.m10611a(lVar.f14230i, b3, i5);
            if (!b3.equals(bitmap)) {
                lVar.f14230i.mo10640a(b3);
            }
        }
        return bitmap;
    }

    /* renamed from: a */
    private static void m10657a(ImageHeaderParser.ImageType imageType, InputStream inputStream, AbstractC2879a aVar, BitmapPool eVar, DownsampleStrategy kVar, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) throws IOException {
        float f;
        int i6;
        int i7;
        int i8;
        int i9;
        if (i2 > 0 && i3 > 0) {
            if (i == 90 || i == 270) {
                f = kVar.mo10666a(i3, i2, i4, i5);
            } else {
                f = kVar.mo10666a(i2, i3, i4, i5);
            }
            if (f > 0.0f) {
                DownsampleStrategy.EnumC2877g b = kVar.mo10665b(i2, i3, i4, i5);
                if (b != null) {
                    float f2 = i2;
                    float f3 = i3;
                    int c = i2 / m10645c(f * f2);
                    int c2 = i3 / m10645c(f * f3);
                    if (b == DownsampleStrategy.EnumC2877g.MEMORY) {
                        i6 = Math.max(c, c2);
                    } else {
                        i6 = Math.min(c, c2);
                    }
                    if (Build.VERSION.SDK_INT > 23 || !f14226e.contains(options.outMimeType)) {
                        int max = Math.max(1, Integer.highestOneBit(i6));
                        i7 = (b != DownsampleStrategy.EnumC2877g.MEMORY || ((float) max) >= 1.0f / f) ? max : max << 1;
                    } else {
                        i7 = 1;
                    }
                    options.inSampleSize = i7;
                    if (imageType == ImageHeaderParser.ImageType.JPEG) {
                        float min = Math.min(i7, 8);
                        i8 = (int) Math.ceil(f2 / min);
                        i9 = (int) Math.ceil(f3 / min);
                        int i10 = i7 / 8;
                        if (i10 > 0) {
                            i8 /= i10;
                            i9 /= i10;
                        }
                    } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                        float f4 = i7;
                        i8 = (int) Math.floor(f2 / f4);
                        i9 = (int) Math.floor(f3 / f4);
                    } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            float f5 = i7;
                            i8 = Math.round(f2 / f5);
                            i9 = Math.round(f3 / f5);
                        } else {
                            float f6 = i7;
                            i8 = (int) Math.floor(f2 / f6);
                            i9 = (int) Math.floor(f3 / f6);
                        }
                    } else if (i2 % i7 == 0 && i3 % i7 == 0) {
                        i8 = i2 / i7;
                        i9 = i3 / i7;
                    } else {
                        int[] a = m10652a(inputStream, options, aVar, eVar);
                        i8 = a[0];
                        i9 = a[1];
                    }
                    double a2 = kVar.mo10666a(i8, i9, i4, i5);
                    if (Build.VERSION.SDK_INT >= 19) {
                        options.inTargetDensity = m10663a(a2);
                        options.inDensity = m10648b(a2);
                    }
                    if (m10660a(options)) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    if (Log.isLoggable("Downsampler", 2)) {
                        Log.v("Downsampler", "Calculate scaling, source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "], power of two scaled: [" + i8 + "x" + i9 + "], exact scale factor: " + f + ", power of 2 sample size: " + i7 + ", adjusted scale factor: " + a2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + f + " from: " + kVar + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        } else if (Log.isLoggable("Downsampler", 3)) {
            Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i4 + "x" + i5 + "]");
        }
    }

    /* renamed from: a */
    private static int m10663a(double d) {
        int b = m10648b(d);
        int c = m10645c(b * d);
        return m10645c((d / (c / b)) * c);
    }

    /* renamed from: b */
    private static int m10648b(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: a */
    private boolean m10658a(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return f14228g.contains(imageType);
    }

    /* renamed from: a */
    private void m10651a(InputStream inputStream, DecodeFormat bVar, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (!this.f14234m.m10633a(i, i2, options, bVar, z, z2)) {
            if (bVar == DecodeFormat.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                return;
            }
            boolean z3 = false;
            try {
                z3 = ImageHeaderParserUtils.m10490a(this.f14233l, inputStream, this.f14232k).hasAlpha();
            } catch (IOException e) {
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e);
                }
            }
            options.inPreferredConfig = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            if (options.inPreferredConfig == Bitmap.Config.RGB_565) {
                options.inDither = true;
            }
        }
    }

    /* renamed from: a */
    private static int[] m10652a(InputStream inputStream, BitmapFactory.Options options, AbstractC2879a aVar, BitmapPool eVar) throws IOException {
        options.inJustDecodeBounds = true;
        m10646b(inputStream, options, aVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: b */
    private static Bitmap m10646b(InputStream inputStream, BitmapFactory.Options options, AbstractC2879a aVar, BitmapPool eVar) throws IOException {
        if (options.inJustDecodeBounds) {
            inputStream.mark(10485760);
        } else {
            aVar.mo10621a();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        TransformationUtils.m10619a().lock();
        try {
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                TransformationUtils.m10619a().unlock();
                if (options.inJustDecodeBounds) {
                    inputStream.reset();
                }
                return decodeStream;
            } catch (IllegalArgumentException e) {
                IOException a = m10650a(e, i, i2, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", a);
                }
                if (options.inBitmap != null) {
                    try {
                        inputStream.reset();
                        eVar.mo10640a(options.inBitmap);
                        options.inBitmap = null;
                        Bitmap b = m10646b(inputStream, options, aVar, eVar);
                        TransformationUtils.m10619a().unlock();
                        return b;
                    } catch (IOException unused) {
                        throw a;
                    }
                } else {
                    throw a;
                }
            }
        } catch (Throwable th) {
            TransformationUtils.m10619a().unlock();
            throw th;
        }
    }

    /* renamed from: a */
    private static boolean m10660a(BitmapFactory.Options options) {
        return options.inTargetDensity > 0 && options.inDensity > 0 && options.inTargetDensity != options.inDensity;
    }

    /* renamed from: a */
    private static void m10662a(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("Downsampler", "Decoded " + m10661a(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m10647b(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + LogTime.m11225a(j));
    }

    /* renamed from: b */
    private static String m10647b(BitmapFactory.Options options) {
        return m10661a(options.inBitmap);
    }

    @TargetApi(19)
    /* renamed from: a */
    private static String m10661a(Bitmap bitmap) {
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

    /* renamed from: a */
    private static IOException m10650a(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m10647b(options), illegalArgumentException);
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m10659a(BitmapFactory.Options options, BitmapPool eVar, int i, int i2) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            config = options.outConfig;
        } else {
            return;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = eVar.mo11015b(i, i2, config);
    }

    /* renamed from: a */
    private static synchronized BitmapFactory.Options m10664a() {
        BitmapFactory.Options poll;
        synchronized (Downsampler.class) {
            synchronized (f14229h) {
                poll = f14229h.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m10643d(poll);
            }
        }
        return poll;
    }

    /* renamed from: c */
    private static void m10644c(BitmapFactory.Options options) {
        m10643d(options);
        synchronized (f14229h) {
            f14229h.offer(options);
        }
    }

    /* renamed from: d */
    private static void m10643d(BitmapFactory.Options options) {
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
}
