package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.p135a.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.ImageReader;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;
import com.bumptech.glide.util.LogTime;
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

/* renamed from: com.bumptech.glide.load.resource.bitmap.o */
/* loaded from: classes.dex */
public final class Downsampler {

    /* renamed from: a */
    static final String f12200a = "Downsampler";

    /* renamed from: b */
    public static final Option<DecodeFormat> f12201b = Option.m25141a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* renamed from: c */
    public static final Option<PreferredColorSpace> f12202c = Option.m25141a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);
    @Deprecated

    /* renamed from: d */
    public static final Option<DownsampleStrategy> f12203d = DownsampleStrategy.f12135h;

    /* renamed from: e */
    public static final Option<Boolean> f12204e = Option.m25141a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", false);

    /* renamed from: f */
    public static final Option<Boolean> f12205f = Option.m25141a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", false);

    /* renamed from: g */
    private static final String f12206g = "image/vnd.wap.wbmp";

    /* renamed from: h */
    private static final String f12207h = "image/x-ico";

    /* renamed from: i */
    private static final Set<String> f12208i = Collections.unmodifiableSet(new HashSet(Arrays.asList(f12206g, f12207h)));

    /* renamed from: j */
    private static final AbstractC1943a f12209j = new AbstractC1943a() { // from class: com.bumptech.glide.load.resource.bitmap.o.1
        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.AbstractC1943a
        /* renamed from: a */
        public void mo24644a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.AbstractC1943a
        /* renamed from: a */
        public void mo24643a(BitmapPool eVar, Bitmap bitmap) {
        }
    };

    /* renamed from: k */
    private static final Set<ImageHeaderParser.ImageType> f12210k = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: l */
    private static final Queue<BitmapFactory.Options> f12211l = C1996l.m24181a(0);

    /* renamed from: m */
    private final BitmapPool f12212m;

    /* renamed from: n */
    private final DisplayMetrics f12213n;

    /* renamed from: o */
    private final ArrayPool f12214o;

    /* renamed from: p */
    private final List<ImageHeaderParser> f12215p;

    /* renamed from: q */
    private final HardwareConfigState f12216q = HardwareConfigState.m24632a();

    /* compiled from: Downsampler.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC1943a {
        /* renamed from: a */
        void mo24644a();

        /* renamed from: a */
        void mo24643a(BitmapPool eVar, Bitmap bitmap) throws IOException;
    }

    /* renamed from: a */
    private static boolean m24668a(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: c */
    private static int m24647c(double d) {
        return (int) (d + 0.5d);
    }

    /* renamed from: a */
    public boolean m24655a(InputStream inputStream) {
        return true;
    }

    /* renamed from: a */
    public boolean m24651a(ByteBuffer byteBuffer) {
        return true;
    }

    public Downsampler(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, BitmapPool eVar, ArrayPool bVar) {
        this.f12215p = list;
        this.f12213n = (DisplayMetrics) C1995k.m24189a(displayMetrics);
        this.f12212m = (BitmapPool) C1995k.m24189a(eVar);
        this.f12214o = (ArrayPool) C1995k.m24189a(bVar);
    }

    /* renamed from: a */
    public boolean m24663a(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m25288c();
    }

    /* renamed from: a */
    public Resource<Bitmap> m24654a(InputStream inputStream, int i, int i2, Options fVar) throws IOException {
        return m24653a(inputStream, i, i2, fVar, f12209j);
    }

    /* renamed from: a */
    public Resource<Bitmap> m24653a(InputStream inputStream, int i, int i2, Options fVar, AbstractC1943a aVar) throws IOException {
        return m24659a(new ImageReader.C1945a(inputStream, this.f12215p, this.f12214o), i, i2, fVar, aVar);
    }

    @RequiresApi(21)
    /* renamed from: a */
    public Resource<Bitmap> m24662a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, Options fVar) throws IOException {
        return m24659a(new ImageReader.C1946b(parcelFileDescriptor, this.f12215p, this.f12214o), i, i2, fVar, f12209j);
    }

    /* renamed from: a */
    private Resource<Bitmap> m24659a(ImageReader vVar, int i, int i2, Options fVar, AbstractC1943a aVar) throws IOException {
        byte[] bArr = (byte[]) this.f12214o.mo25093a(65536, byte[].class);
        BitmapFactory.Options a = m24670a();
        a.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) fVar.m24791a(f12201b);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) fVar.m24791a(f12202c);
        try {
            return BitmapResource.m24687a(m24658a(vVar, a, (DownsampleStrategy) fVar.m24791a(DownsampleStrategy.f12135h), decodeFormat, preferredColorSpace, fVar.m24791a(f12205f) != null && ((Boolean) fVar.m24791a(f12205f)).booleanValue(), i, i2, ((Boolean) fVar.m24791a(f12204e)).booleanValue(), aVar), this.f12212m);
        } finally {
            m24646c(a);
            this.f12214o.mo25088a((ArrayPool) bArr);
        }
    }

    /* renamed from: a */
    private Bitmap m24658a(ImageReader vVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i, int i2, boolean z2, AbstractC1943a aVar) throws IOException {
        int i3;
        int i4;
        int i5;
        Downsampler oVar;
        int i6;
        int i7;
        int i8;
        long a = LogTime.m24208a();
        int[] a2 = m24657a(vVar, options, aVar, this.f12212m);
        boolean z3 = false;
        int i9 = a2[0];
        int i10 = a2[1];
        String str = options.outMimeType;
        boolean z4 = (i9 == -1 || i10 == -1) ? false : z;
        int b = vVar.mo24625b();
        int a3 = TransformationUtils.m24730a(b);
        boolean b2 = TransformationUtils.m24717b(b);
        if (i != Integer.MIN_VALUE) {
            i4 = i2;
            i3 = i;
        } else if (m24668a(a3)) {
            i4 = i2;
            i3 = i10;
        } else {
            i4 = i2;
            i3 = i9;
        }
        if (i4 == Integer.MIN_VALUE) {
            i5 = m24668a(a3) ? i9 : i10;
        } else {
            i5 = i4;
        }
        ImageHeaderParser.ImageType a4 = vVar.mo24627a();
        m24660a(a4, vVar, aVar, this.f12212m, downsampleStrategy, a3, i9, i10, i3, i5, options);
        m24656a(vVar, decodeFormat, z4, b2, options, i3, i5);
        boolean z5 = Build.VERSION.SDK_INT >= 19;
        if (options.inSampleSize == 1 || z5) {
            oVar = this;
            if (oVar.m24661a(a4)) {
                if (i9 < 0 || i10 < 0 || !z2 || !z5) {
                    float f = m24665a(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i11 = options.inSampleSize;
                    float f2 = i11;
                    i8 = Math.round(((int) Math.ceil(i9 / f2)) * f);
                    i7 = Math.round(((int) Math.ceil(i10 / f2)) * f);
                    if (Log.isLoggable(f12200a, 2)) {
                        Log.v(f12200a, "Calculated target [" + i8 + "x" + i7 + "] for source [" + i9 + "x" + i10 + "], sampleSize: " + i11 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f);
                    }
                } else {
                    i8 = i3;
                    i7 = i5;
                }
                if (i8 > 0 && i7 > 0) {
                    m24664a(options, oVar.f12212m, i8, i7);
                }
            }
        } else {
            oVar = this;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) {
                z3 = true;
            }
            options.inPreferredColorSpace = ColorSpace.get(z3 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        } else if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Bitmap b3 = m24648b(vVar, options, aVar, oVar.f12212m);
        aVar.mo24643a(oVar.f12212m, b3);
        if (Log.isLoggable(f12200a, 2)) {
            i6 = b;
            m24667a(i9, i10, str, options, b3, i, i2, a);
        } else {
            i6 = b;
        }
        Bitmap bitmap = null;
        if (b3 != null) {
            b3.setDensity(oVar.f12213n.densityDpi);
            bitmap = TransformationUtils.m24721a(oVar.f12212m, b3, i6);
            if (!b3.equals(bitmap)) {
                oVar.f12212m.mo24640a(b3);
            }
        }
        return bitmap;
    }

    /* renamed from: a */
    private static void m24660a(ImageHeaderParser.ImageType imageType, ImageReader vVar, AbstractC1943a aVar, BitmapPool eVar, DownsampleStrategy downsampleStrategy, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) throws IOException {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        if (i2 > 0 && i3 > 0) {
            if (m24668a(i)) {
                i6 = i2;
                i7 = i3;
            } else {
                i7 = i2;
                i6 = i3;
            }
            float a = downsampleStrategy.mo24737a(i7, i6, i4, i5);
            if (a > 0.0f) {
                DownsampleStrategy.SampleSizeRounding b = downsampleStrategy.mo24736b(i7, i6, i4, i5);
                if (b != null) {
                    float f = i7;
                    float f2 = i6;
                    int c = i7 / m24647c(a * f);
                    int c2 = i6 / m24647c(a * f2);
                    if (b == DownsampleStrategy.SampleSizeRounding.MEMORY) {
                        i8 = Math.max(c, c2);
                    } else {
                        i8 = Math.min(c, c2);
                    }
                    if (Build.VERSION.SDK_INT > 23 || !f12208i.contains(options.outMimeType)) {
                        int max = Math.max(1, Integer.highestOneBit(i8));
                        i9 = (b != DownsampleStrategy.SampleSizeRounding.MEMORY || ((float) max) >= 1.0f / a) ? max : max << 1;
                    } else {
                        i9 = 1;
                    }
                    options.inSampleSize = i9;
                    if (imageType == ImageHeaderParser.ImageType.JPEG) {
                        float min = Math.min(i9, 8);
                        i10 = (int) Math.ceil(f / min);
                        i11 = (int) Math.ceil(f2 / min);
                        int i12 = i9 / 8;
                        if (i12 > 0) {
                            i10 /= i12;
                            i11 /= i12;
                        }
                    } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                        float f3 = i9;
                        i10 = (int) Math.floor(f / f3);
                        i11 = (int) Math.floor(f2 / f3);
                    } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            float f4 = i9;
                            i10 = Math.round(f / f4);
                            i11 = Math.round(f2 / f4);
                        } else {
                            float f5 = i9;
                            i10 = (int) Math.floor(f / f5);
                            i11 = (int) Math.floor(f2 / f5);
                        }
                    } else if (i7 % i9 == 0 && i6 % i9 == 0) {
                        i10 = i7 / i9;
                        i11 = i6 / i9;
                    } else {
                        int[] a2 = m24657a(vVar, options, aVar, eVar);
                        i10 = a2[0];
                        i11 = a2[1];
                    }
                    double a3 = downsampleStrategy.mo24737a(i10, i11, i4, i5);
                    if (Build.VERSION.SDK_INT >= 19) {
                        options.inTargetDensity = m24669a(a3);
                        options.inDensity = m24650b(a3);
                    }
                    if (m24665a(options)) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    if (Log.isLoggable(f12200a, 2)) {
                        Log.v(f12200a, "Calculate scaling, source: [" + i2 + "x" + i3 + "], degreesToRotate: " + i + ", target: [" + i4 + "x" + i5 + "], power of two scaled: [" + i10 + "x" + i11 + "], exact scale factor: " + a + ", power of 2 sample size: " + i9 + ", adjusted scale factor: " + a3 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + a + " from: " + downsampleStrategy + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        } else if (Log.isLoggable(f12200a, 3)) {
            Log.d(f12200a, "Unable to determine dimensions for: " + imageType + " with target [" + i4 + "x" + i5 + "]");
        }
    }

    /* renamed from: a */
    private static int m24669a(double d) {
        int b = m24650b(d);
        int c = m24647c(b * d);
        return m24647c((d / (c / b)) * c);
    }

    /* renamed from: b */
    private static int m24650b(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: a */
    private boolean m24661a(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return f12210k.contains(imageType);
    }

    /* renamed from: a */
    private void m24656a(ImageReader vVar, DecodeFormat decodeFormat, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (!this.f12216q.m24631a(i, i2, options, z, z2)) {
            if (decodeFormat == DecodeFormat.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                return;
            }
            boolean z3 = false;
            try {
                z3 = vVar.mo24627a().hasAlpha();
            } catch (IOException e) {
                if (Log.isLoggable(f12200a, 3)) {
                    Log.d(f12200a, "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e);
                }
            }
            options.inPreferredConfig = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            if (options.inPreferredConfig == Bitmap.Config.RGB_565) {
                options.inDither = true;
            }
        }
    }

    /* renamed from: a */
    private static int[] m24657a(ImageReader vVar, BitmapFactory.Options options, AbstractC1943a aVar, BitmapPool eVar) throws IOException {
        options.inJustDecodeBounds = true;
        m24648b(vVar, options, aVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: b */
    private static Bitmap m24648b(ImageReader vVar, BitmapFactory.Options options, AbstractC1943a aVar, BitmapPool eVar) throws IOException {
        if (!options.inJustDecodeBounds) {
            aVar.mo24644a();
            vVar.mo24624c();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        TransformationUtils.m24731a().lock();
        try {
            try {
                Bitmap a = vVar.mo24626a(options);
                TransformationUtils.m24731a().unlock();
                return a;
            } catch (IllegalArgumentException e) {
                IOException a2 = m24652a(e, i, i2, str, options);
                if (Log.isLoggable(f12200a, 3)) {
                    Log.d(f12200a, "Failed to decode with inBitmap, trying again without Bitmap re-use", a2);
                }
                if (options.inBitmap != null) {
                    try {
                        eVar.mo24640a(options.inBitmap);
                        options.inBitmap = null;
                        Bitmap b = m24648b(vVar, options, aVar, eVar);
                        TransformationUtils.m24731a().unlock();
                        return b;
                    } catch (IOException unused) {
                        throw a2;
                    }
                } else {
                    throw a2;
                }
            }
        } catch (Throwable th) {
            TransformationUtils.m24731a().unlock();
            throw th;
        }
    }

    /* renamed from: a */
    private static boolean m24665a(BitmapFactory.Options options) {
        return options.inTargetDensity > 0 && options.inDensity > 0 && options.inTargetDensity != options.inDensity;
    }

    /* renamed from: a */
    private static void m24667a(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v(f12200a, "Decoded " + m24666a(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m24649b(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + LogTime.m24207a(j));
    }

    /* renamed from: b */
    private static String m24649b(BitmapFactory.Options options) {
        return m24666a(options.inBitmap);
    }

    @Nullable
    @TargetApi(19)
    /* renamed from: a */
    private static String m24666a(Bitmap bitmap) {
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
    private static IOException m24652a(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m24649b(options), illegalArgumentException);
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m24664a(BitmapFactory.Options options, BitmapPool eVar, int i, int i2) {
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
        options.inBitmap = eVar.mo25067b(i, i2, config);
    }

    /* renamed from: a */
    private static synchronized BitmapFactory.Options m24670a() {
        BitmapFactory.Options poll;
        synchronized (Downsampler.class) {
            synchronized (f12211l) {
                poll = f12211l.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m24645d(poll);
            }
        }
        return poll;
    }

    /* renamed from: c */
    private static void m24646c(BitmapFactory.Options options) {
        m24645d(options);
        synchronized (f12211l) {
            f12211l.offer(options);
        }
    }

    /* renamed from: d */
    private static void m24645d(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }
}
