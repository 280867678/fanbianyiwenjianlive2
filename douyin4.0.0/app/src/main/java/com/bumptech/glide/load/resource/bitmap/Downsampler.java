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
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.p142a.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.ImageReader;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;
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
    static final String f13944a = "Downsampler";

    /* renamed from: b */
    public static final Option<DecodeFormat> f13945b = Option.m28274a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* renamed from: c */
    public static final Option<PreferredColorSpace> f13946c = Option.m28274a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);
    @Deprecated

    /* renamed from: d */
    public static final Option<DownsampleStrategy> f13947d = DownsampleStrategy.f13879h;

    /* renamed from: e */
    public static final Option<Boolean> f13948e = Option.m28274a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", false);

    /* renamed from: f */
    public static final Option<Boolean> f13949f = Option.m28274a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", false);

    /* renamed from: g */
    private static final String f13950g = "image/vnd.wap.wbmp";

    /* renamed from: h */
    private static final String f13951h = "image/x-ico";

    /* renamed from: i */
    private static final Set<String> f13952i = Collections.unmodifiableSet(new HashSet(Arrays.asList(f13950g, f13951h)));

    /* renamed from: j */
    private static final AbstractC2228a f13953j = new AbstractC2228a() { // from class: com.bumptech.glide.load.resource.bitmap.o.1
        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.AbstractC2228a
        /* renamed from: a */
        public void mo27777a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.AbstractC2228a
        /* renamed from: a */
        public void mo27776a(BitmapPool eVar, Bitmap bitmap) {
        }
    };

    /* renamed from: k */
    private static final Set<ImageHeaderParser.ImageType> f13954k = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: l */
    private static final Queue<BitmapFactory.Options> f13955l = C2281l.m27314a(0);

    /* renamed from: m */
    private final BitmapPool f13956m;

    /* renamed from: n */
    private final DisplayMetrics f13957n;

    /* renamed from: o */
    private final ArrayPool f13958o;

    /* renamed from: p */
    private final List<ImageHeaderParser> f13959p;

    /* renamed from: q */
    private final HardwareConfigState f13960q = HardwareConfigState.m27765a();

    /* compiled from: Downsampler.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC2228a {
        /* renamed from: a */
        void mo27777a();

        /* renamed from: a */
        void mo27776a(BitmapPool eVar, Bitmap bitmap) throws IOException;
    }

    /* renamed from: a */
    private static boolean m27801a(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: c */
    private static int m27780c(double d) {
        return (int) (d + 0.5d);
    }

    /* renamed from: a */
    public boolean m27788a(InputStream inputStream) {
        return true;
    }

    /* renamed from: a */
    public boolean m27784a(ByteBuffer byteBuffer) {
        return true;
    }

    public Downsampler(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, BitmapPool eVar, ArrayPool bVar) {
        this.f13959p = list;
        this.f13957n = (DisplayMetrics) C2280k.m27322a(displayMetrics);
        this.f13956m = (BitmapPool) C2280k.m27322a(eVar);
        this.f13958o = (ArrayPool) C2280k.m27322a(bVar);
    }

    /* renamed from: a */
    public boolean m27796a(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m28421c();
    }

    /* renamed from: a */
    public Resource<Bitmap> m27787a(InputStream inputStream, int i, int i2, Options fVar) throws IOException {
        return m27786a(inputStream, i, i2, fVar, f13953j);
    }

    /* renamed from: a */
    public Resource<Bitmap> m27786a(InputStream inputStream, int i, int i2, Options fVar, AbstractC2228a aVar) throws IOException {
        return m27792a(new ImageReader.C2230a(inputStream, this.f13959p, this.f13958o), i, i2, fVar, aVar);
    }

    @RequiresApi(21)
    /* renamed from: a */
    public Resource<Bitmap> m27795a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, Options fVar) throws IOException {
        return m27792a(new ImageReader.C2231b(parcelFileDescriptor, this.f13959p, this.f13958o), i, i2, fVar, f13953j);
    }

    /* renamed from: a */
    private Resource<Bitmap> m27792a(ImageReader vVar, int i, int i2, Options fVar, AbstractC2228a aVar) throws IOException {
        byte[] bArr = (byte[]) this.f13958o.mo28226a(65536, byte[].class);
        BitmapFactory.Options a = m27803a();
        a.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) fVar.m27924a(f13945b);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) fVar.m27924a(f13946c);
        try {
            return BitmapResource.m27820a(m27791a(vVar, a, (DownsampleStrategy) fVar.m27924a(DownsampleStrategy.f13879h), decodeFormat, preferredColorSpace, fVar.m27924a(f13949f) != null && ((Boolean) fVar.m27924a(f13949f)).booleanValue(), i, i2, ((Boolean) fVar.m27924a(f13948e)).booleanValue(), aVar), this.f13956m);
        } finally {
            m27779c(a);
            this.f13958o.mo28221a((ArrayPool) bArr);
        }
    }

    /* renamed from: a */
    private Bitmap m27791a(ImageReader vVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i, int i2, boolean z2, AbstractC2228a aVar) throws IOException {
        int i3;
        int i4;
        int i5;
        Downsampler oVar;
        int i6;
        int i7;
        int i8;
        long a = LogTime.m27341a();
        int[] a2 = m27790a(vVar, options, aVar, this.f13956m);
        boolean z3 = false;
        int i9 = a2[0];
        int i10 = a2[1];
        String str = options.outMimeType;
        boolean z4 = (i9 == -1 || i10 == -1) ? false : z;
        int b = vVar.mo27758b();
        int a3 = TransformationUtils.m27863a(b);
        boolean b2 = TransformationUtils.m27850b(b);
        if (i != Integer.MIN_VALUE) {
            i4 = i2;
            i3 = i;
        } else if (m27801a(a3)) {
            i4 = i2;
            i3 = i10;
        } else {
            i4 = i2;
            i3 = i9;
        }
        if (i4 == Integer.MIN_VALUE) {
            i5 = m27801a(a3) ? i9 : i10;
        } else {
            i5 = i4;
        }
        ImageHeaderParser.ImageType a4 = vVar.mo27760a();
        m27793a(a4, vVar, aVar, this.f13956m, downsampleStrategy, a3, i9, i10, i3, i5, options);
        m27789a(vVar, decodeFormat, z4, b2, options, i3, i5);
        boolean z5 = Build.VERSION.SDK_INT >= 19;
        if (options.inSampleSize == 1 || z5) {
            oVar = this;
            if (oVar.m27794a(a4)) {
                if (i9 < 0 || i10 < 0 || !z2 || !z5) {
                    float f = m27798a(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i11 = options.inSampleSize;
                    float f2 = i11;
                    i8 = Math.round(((int) Math.ceil(i9 / f2)) * f);
                    i7 = Math.round(((int) Math.ceil(i10 / f2)) * f);
                    if (Log.isLoggable(f13944a, 2)) {
                        Log.v(f13944a, "Calculated target [" + i8 + "x" + i7 + "] for source [" + i9 + "x" + i10 + "], sampleSize: " + i11 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f);
                    }
                } else {
                    i8 = i3;
                    i7 = i5;
                }
                if (i8 > 0 && i7 > 0) {
                    m27797a(options, oVar.f13956m, i8, i7);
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
        Bitmap b3 = m27781b(vVar, options, aVar, oVar.f13956m);
        aVar.mo27776a(oVar.f13956m, b3);
        if (Log.isLoggable(f13944a, 2)) {
            i6 = b;
            m27800a(i9, i10, str, options, b3, i, i2, a);
        } else {
            i6 = b;
        }
        Bitmap bitmap = null;
        if (b3 != null) {
            b3.setDensity(oVar.f13957n.densityDpi);
            bitmap = TransformationUtils.m27854a(oVar.f13956m, b3, i6);
            if (!b3.equals(bitmap)) {
                oVar.f13956m.mo27773a(b3);
            }
        }
        return bitmap;
    }

    /* renamed from: a */
    private static void m27793a(ImageHeaderParser.ImageType imageType, ImageReader vVar, AbstractC2228a aVar, BitmapPool eVar, DownsampleStrategy downsampleStrategy, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) throws IOException {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        if (i2 > 0 && i3 > 0) {
            if (m27801a(i)) {
                i6 = i2;
                i7 = i3;
            } else {
                i7 = i2;
                i6 = i3;
            }
            float a = downsampleStrategy.mo27870a(i7, i6, i4, i5);
            if (a > 0.0f) {
                DownsampleStrategy.SampleSizeRounding b = downsampleStrategy.mo27869b(i7, i6, i4, i5);
                if (b != null) {
                    float f = i7;
                    float f2 = i6;
                    int c = i7 / m27780c(a * f);
                    int c2 = i6 / m27780c(a * f2);
                    if (b == DownsampleStrategy.SampleSizeRounding.MEMORY) {
                        i8 = Math.max(c, c2);
                    } else {
                        i8 = Math.min(c, c2);
                    }
                    if (Build.VERSION.SDK_INT > 23 || !f13952i.contains(options.outMimeType)) {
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
                        int[] a2 = m27790a(vVar, options, aVar, eVar);
                        i10 = a2[0];
                        i11 = a2[1];
                    }
                    double a3 = downsampleStrategy.mo27870a(i10, i11, i4, i5);
                    if (Build.VERSION.SDK_INT >= 19) {
                        options.inTargetDensity = m27802a(a3);
                        options.inDensity = m27783b(a3);
                    }
                    if (m27798a(options)) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    if (Log.isLoggable(f13944a, 2)) {
                        Log.v(f13944a, "Calculate scaling, source: [" + i2 + "x" + i3 + "], degreesToRotate: " + i + ", target: [" + i4 + "x" + i5 + "], power of two scaled: [" + i10 + "x" + i11 + "], exact scale factor: " + a + ", power of 2 sample size: " + i9 + ", adjusted scale factor: " + a3 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + a + " from: " + downsampleStrategy + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        } else if (Log.isLoggable(f13944a, 3)) {
            Log.d(f13944a, "Unable to determine dimensions for: " + imageType + " with target [" + i4 + "x" + i5 + "]");
        }
    }

    /* renamed from: a */
    private static int m27802a(double d) {
        int b = m27783b(d);
        int c = m27780c(b * d);
        return m27780c((d / (c / b)) * c);
    }

    /* renamed from: b */
    private static int m27783b(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: a */
    private boolean m27794a(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return f13954k.contains(imageType);
    }

    /* renamed from: a */
    private void m27789a(ImageReader vVar, DecodeFormat decodeFormat, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (!this.f13960q.m27764a(i, i2, options, z, z2)) {
            if (decodeFormat == DecodeFormat.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                return;
            }
            boolean z3 = false;
            try {
                z3 = vVar.mo27760a().hasAlpha();
            } catch (IOException e) {
                if (Log.isLoggable(f13944a, 3)) {
                    Log.d(f13944a, "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e);
                }
            }
            options.inPreferredConfig = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            if (options.inPreferredConfig == Bitmap.Config.RGB_565) {
                options.inDither = true;
            }
        }
    }

    /* renamed from: a */
    private static int[] m27790a(ImageReader vVar, BitmapFactory.Options options, AbstractC2228a aVar, BitmapPool eVar) throws IOException {
        options.inJustDecodeBounds = true;
        m27781b(vVar, options, aVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: b */
    private static Bitmap m27781b(ImageReader vVar, BitmapFactory.Options options, AbstractC2228a aVar, BitmapPool eVar) throws IOException {
        if (!options.inJustDecodeBounds) {
            aVar.mo27777a();
            vVar.mo27757c();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        TransformationUtils.m27864a().lock();
        try {
            try {
                Bitmap a = vVar.mo27759a(options);
                TransformationUtils.m27864a().unlock();
                return a;
            } catch (IllegalArgumentException e) {
                IOException a2 = m27785a(e, i, i2, str, options);
                if (Log.isLoggable(f13944a, 3)) {
                    Log.d(f13944a, "Failed to decode with inBitmap, trying again without Bitmap re-use", a2);
                }
                if (options.inBitmap != null) {
                    try {
                        eVar.mo27773a(options.inBitmap);
                        options.inBitmap = null;
                        Bitmap b = m27781b(vVar, options, aVar, eVar);
                        TransformationUtils.m27864a().unlock();
                        return b;
                    } catch (IOException unused) {
                        throw a2;
                    }
                } else {
                    throw a2;
                }
            }
        } catch (Throwable th) {
            TransformationUtils.m27864a().unlock();
            throw th;
        }
    }

    /* renamed from: a */
    private static boolean m27798a(BitmapFactory.Options options) {
        return options.inTargetDensity > 0 && options.inDensity > 0 && options.inTargetDensity != options.inDensity;
    }

    /* renamed from: a */
    private static void m27800a(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v(f13944a, "Decoded " + m27799a(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m27782b(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + LogTime.m27340a(j));
    }

    /* renamed from: b */
    private static String m27782b(BitmapFactory.Options options) {
        return m27799a(options.inBitmap);
    }

    @Nullable
    @TargetApi(19)
    /* renamed from: a */
    private static String m27799a(Bitmap bitmap) {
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
    private static IOException m27785a(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m27782b(options), illegalArgumentException);
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m27797a(BitmapFactory.Options options, BitmapPool eVar, int i, int i2) {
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
        options.inBitmap = eVar.mo28200b(i, i2, config);
    }

    /* renamed from: a */
    private static synchronized BitmapFactory.Options m27803a() {
        BitmapFactory.Options poll;
        synchronized (Downsampler.class) {
            synchronized (f13955l) {
                poll = f13955l.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m27778d(poll);
            }
        }
        return poll;
    }

    /* renamed from: c */
    private static void m27779c(BitmapFactory.Options options) {
        m27778d(options);
        synchronized (f13955l) {
            f13955l.offer(options);
        }
    }

    /* renamed from: d */
    private static void m27778d(BitmapFactory.Options options) {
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
