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
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.ImageReader;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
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

/* loaded from: classes.dex */
public final class Downsampler {

    /* renamed from: a */
    public static final Option<DecodeFormat> f11971a = Option.m33023a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.f11388c);

    /* renamed from: b */
    public static final Option<PreferredColorSpace> f11972b = Option.m33023a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);
    @Deprecated

    /* renamed from: c */
    public static final Option<DownsampleStrategy> f11973c = DownsampleStrategy.f11966h;

    /* renamed from: d */
    public static final Option<Boolean> f11974d = Option.m33023a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", false);

    /* renamed from: e */
    public static final Option<Boolean> f11975e = Option.m33023a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", false);

    /* renamed from: f */
    public static final Set<String> f11976f = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* renamed from: g */
    public static final DecodeCallbacks f11977g = new DecodeCallbacks() { // from class: com.bumptech.glide.load.resource.bitmap.Downsampler.1
        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        /* renamed from: a */
        public void mo32493a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        /* renamed from: a */
        public void mo32492a(BitmapPool bitmapPool, Bitmap bitmap) {
        }
    };

    /* renamed from: h */
    public static final Set<ImageHeaderParser.ImageType> f11978h = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: i */
    public static final Queue<BitmapFactory.Options> f11979i = Util.m32073a(0);

    /* renamed from: j */
    public final BitmapPool f11980j;

    /* renamed from: k */
    public final DisplayMetrics f11981k;

    /* renamed from: l */
    public final ArrayPool f11982l;

    /* renamed from: m */
    public final List<ImageHeaderParser> f11983m;

    /* renamed from: n */
    public final HardwareConfigState f11984n = HardwareConfigState.m32517b();

    /* loaded from: classes.dex */
    public interface DecodeCallbacks {
        /* renamed from: a */
        void mo32493a();

        /* renamed from: a */
        void mo32492a(BitmapPool bitmapPool, Bitmap bitmap) throws IOException;
    }

    public Downsampler(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, BitmapPool bitmapPool, ArrayPool arrayPool) {
        this.f11983m = list;
        Preconditions.m32081a(displayMetrics);
        this.f11981k = displayMetrics;
        Preconditions.m32081a(bitmapPool);
        this.f11980j = bitmapPool;
        Preconditions.m32081a(arrayPool);
        this.f11982l = arrayPool;
    }

    /* renamed from: a */
    public static boolean m32552a(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: b */
    public static int m32534b(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: c */
    public static int m32531c(double d) {
        return (int) (d + 0.5d);
    }

    /* renamed from: c */
    public static void m32530c(BitmapFactory.Options options) {
        m32529d(options);
        synchronized (f11979i) {
            f11979i.offer(options);
        }
    }

    /* renamed from: d */
    public static void m32529d(BitmapFactory.Options options) {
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

    /* renamed from: a */
    public boolean m32547a(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m32998c();
    }

    /* renamed from: a */
    public boolean m32539a(InputStream inputStream) {
        return true;
    }

    /* renamed from: a */
    public boolean m32535a(ByteBuffer byteBuffer) {
        return true;
    }

    /* renamed from: b */
    public static int[] m32532b(ImageReader imageReader, BitmapFactory.Options options, DecodeCallbacks decodeCallbacks, BitmapPool bitmapPool) throws IOException {
        options.inJustDecodeBounds = true;
        m32541a(imageReader, options, decodeCallbacks, bitmapPool);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: a */
    public Resource<Bitmap> m32538a(InputStream inputStream, int i, int i2, Options options) throws IOException {
        return m32537a(inputStream, i, i2, options, f11977g);
    }

    /* renamed from: a */
    public Resource<Bitmap> m32537a(InputStream inputStream, int i, int i2, Options options, DecodeCallbacks decodeCallbacks) throws IOException {
        return m32543a(new ImageReader.InputStreamImageReader(inputStream, this.f11983m, this.f11982l), i, i2, options, decodeCallbacks);
    }

    /* renamed from: a */
    public Resource<Bitmap> m32546a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, Options options) throws IOException {
        return m32543a(new ImageReader.ParcelFileDescriptorImageReader(parcelFileDescriptor, this.f11983m, this.f11982l), i, i2, options, f11977g);
    }

    /* renamed from: a */
    public final Resource<Bitmap> m32543a(ImageReader imageReader, int i, int i2, Options options, DecodeCallbacks decodeCallbacks) throws IOException {
        byte[] bArr = (byte[]) this.f11982l.mo32795a(65536, byte[].class);
        BitmapFactory.Options a = m32554a();
        a.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) options.m33019a(f11971a);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) options.m33019a(f11972b);
        try {
            return BitmapResource.m32576a(m32542a(imageReader, a, (DownsampleStrategy) options.m33019a(DownsampleStrategy.f11966h), decodeFormat, preferredColorSpace, options.m33019a(f11975e) != null && ((Boolean) options.m33019a(f11975e)).booleanValue(), i, i2, ((Boolean) options.m33019a(f11974d)).booleanValue(), decodeCallbacks), this.f11980j);
        } finally {
            m32530c(a);
            this.f11982l.put(bArr);
        }
    }

    /* renamed from: b */
    public static boolean m32533b(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* renamed from: a */
    public final Bitmap m32542a(ImageReader imageReader, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i, int i2, boolean z2, DecodeCallbacks decodeCallbacks) throws IOException {
        int i3;
        int i4;
        int i5;
        Downsampler downsampler;
        int i6;
        ColorSpace colorSpace;
        int i7;
        int i8;
        long a = LogTime.m32096a();
        int[] b = m32532b(imageReader, options, decodeCallbacks, this.f11980j);
        boolean z3 = false;
        int i9 = b[0];
        int i10 = b[1];
        String str = options.outMimeType;
        boolean z4 = (i9 == -1 || i10 == -1) ? false : z;
        int b2 = imageReader.mo32509b();
        int a2 = TransformationUtils.m32490a(b2);
        boolean b3 = TransformationUtils.m32478b(b2);
        if (i != Integer.MIN_VALUE) {
            i4 = i2;
            i3 = i;
        } else if (m32552a(a2)) {
            i4 = i2;
            i3 = i10;
        } else {
            i4 = i2;
            i3 = i9;
        }
        if (i4 == Integer.MIN_VALUE) {
            i5 = m32552a(a2) ? i9 : i10;
        } else {
            i5 = i4;
        }
        ImageHeaderParser.ImageType c = imageReader.mo32508c();
        m32544a(c, imageReader, decodeCallbacks, this.f11980j, downsampleStrategy, a2, i9, i10, i3, i5, options);
        m32540a(imageReader, decodeFormat, z4, b3, options, i3, i5);
        boolean z5 = Build.VERSION.SDK_INT >= 19;
        if (options.inSampleSize == 1 || z5) {
            downsampler = this;
            if (downsampler.m32545a(c)) {
                if (i9 < 0 || i10 < 0 || !z2 || !z5) {
                    float f = m32533b(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i11 = options.inSampleSize;
                    float f2 = i11;
                    i8 = Math.round(((int) Math.ceil(i9 / f2)) * f);
                    i7 = Math.round(((int) Math.ceil(i10 / f2)) * f);
                    if (Log.isLoggable("Downsampler", 2)) {
                        Log.v("Downsampler", "Calculated target [" + i8 + "x" + i7 + "] for source [" + i9 + "x" + i10 + "], sampleSize: " + i11 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f);
                    }
                } else {
                    i8 = i3;
                    i7 = i5;
                }
                if (i8 > 0 && i7 > 0) {
                    m32548a(options, downsampler.f11980j, i8, i7);
                }
            }
        } else {
            downsampler = this;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 28) {
            if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) {
                z3 = true;
            }
            options.inPreferredColorSpace = ColorSpace.get(z3 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        } else if (i12 >= 26) {
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Bitmap a3 = m32541a(imageReader, options, decodeCallbacks, downsampler.f11980j);
        decodeCallbacks.mo32492a(downsampler.f11980j, a3);
        if (Log.isLoggable("Downsampler", 2)) {
            i6 = b2;
            m32551a(i9, i10, str, options, a3, i, i2, a);
        } else {
            i6 = b2;
        }
        Bitmap bitmap = null;
        if (a3 != null) {
            a3.setDensity(downsampler.f11981k.densityDpi);
            bitmap = TransformationUtils.m32481a(downsampler.f11980j, a3, i6);
            if (!a3.equals(bitmap)) {
                downsampler.f11980j.mo32526a(a3);
            }
        }
        return bitmap;
    }

    /* renamed from: a */
    public static void m32544a(ImageHeaderParser.ImageType imageType, ImageReader imageReader, DecodeCallbacks decodeCallbacks, BitmapPool bitmapPool, DownsampleStrategy downsampleStrategy, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) throws IOException {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        double d;
        if (i2 > 0 && i3 > 0) {
            if (m32552a(i)) {
                i6 = i2;
                i7 = i3;
            } else {
                i7 = i2;
                i6 = i3;
            }
            float b = downsampleStrategy.mo32555b(i7, i6, i4, i5);
            if (b > 0.0f) {
                DownsampleStrategy.SampleSizeRounding a = downsampleStrategy.mo32556a(i7, i6, i4, i5);
                if (a != null) {
                    float f = i7;
                    float f2 = i6;
                    int c = i7 / m32531c(b * f);
                    int c2 = i6 / m32531c(b * f2);
                    if (a == DownsampleStrategy.SampleSizeRounding.MEMORY) {
                        i8 = Math.max(c, c2);
                    } else {
                        i8 = Math.min(c, c2);
                    }
                    if (Build.VERSION.SDK_INT > 23 || !f11976f.contains(options.outMimeType)) {
                        i9 = Math.max(1, Integer.highestOneBit(i8));
                        if (a == DownsampleStrategy.SampleSizeRounding.MEMORY && i9 < 1.0f / b) {
                            i9 <<= 1;
                        }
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
                    } else {
                        if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                            float f3 = i9;
                            i10 = (int) Math.floor(f / f3);
                            d = Math.floor(f2 / f3);
                        } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                            if (Build.VERSION.SDK_INT >= 24) {
                                float f4 = i9;
                                i10 = Math.round(f / f4);
                                i11 = Math.round(f2 / f4);
                            } else {
                                float f5 = i9;
                                i10 = (int) Math.floor(f / f5);
                                d = Math.floor(f2 / f5);
                            }
                        } else if (i7 % i9 == 0 && i6 % i9 == 0) {
                            i10 = i7 / i9;
                            i11 = i6 / i9;
                        } else {
                            int[] b2 = m32532b(imageReader, options, decodeCallbacks, bitmapPool);
                            i10 = b2[0];
                            i11 = b2[1];
                        }
                        i11 = (int) d;
                    }
                    double b3 = downsampleStrategy.mo32555b(i10, i11, i4, i5);
                    if (Build.VERSION.SDK_INT >= 19) {
                        options.inTargetDensity = m32553a(b3);
                        options.inDensity = m32534b(b3);
                    }
                    if (m32533b(options)) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    if (Log.isLoggable("Downsampler", 2)) {
                        Log.v("Downsampler", "Calculate scaling, source: [" + i2 + "x" + i3 + "], degreesToRotate: " + i + ", target: [" + i4 + "x" + i5 + "], power of two scaled: [" + i10 + "x" + i11 + "], exact scale factor: " + b + ", power of 2 sample size: " + i9 + ", adjusted scale factor: " + b3 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + b + " from: " + downsampleStrategy + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        } else if (Log.isLoggable("Downsampler", 3)) {
            Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i4 + "x" + i5 + "]");
        }
    }

    /* renamed from: a */
    public static int m32553a(double d) {
        int b = m32534b(d);
        int c = m32531c(b * d);
        return m32531c((d / (c / b)) * c);
    }

    /* renamed from: a */
    public final boolean m32545a(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return f11978h.contains(imageType);
    }

    /* renamed from: a */
    public final void m32540a(ImageReader imageReader, DecodeFormat decodeFormat, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (!this.f11984n.m32519a(i, i2, options, z, z2)) {
            if (decodeFormat == DecodeFormat.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                return;
            }
            boolean z3 = false;
            try {
                z3 = imageReader.mo32508c().hasAlpha();
            } catch (IOException e) {
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e);
                }
            }
            options.inPreferredConfig = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            if (options.inPreferredConfig == Bitmap.Config.RGB_565) {
                options.inDither = true;
            }
        }
    }

    /* renamed from: a */
    public static Bitmap m32541a(ImageReader imageReader, BitmapFactory.Options options, DecodeCallbacks decodeCallbacks, BitmapPool bitmapPool) throws IOException {
        if (!options.inJustDecodeBounds) {
            decodeCallbacks.mo32493a();
            imageReader.mo32511a();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        TransformationUtils.m32491a().lock();
        try {
            try {
                Bitmap a = imageReader.mo32510a(options);
                TransformationUtils.m32491a().unlock();
                return a;
            } catch (IllegalArgumentException e) {
                IOException a2 = m32536a(e, i, i2, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", a2);
                }
                if (options.inBitmap != null) {
                    try {
                        bitmapPool.mo32526a(options.inBitmap);
                        options.inBitmap = null;
                        Bitmap a3 = m32541a(imageReader, options, decodeCallbacks, bitmapPool);
                        TransformationUtils.m32491a().unlock();
                        return a3;
                    } catch (IOException unused) {
                        throw a2;
                    }
                } else {
                    throw a2;
                }
            }
        } catch (Throwable th) {
            TransformationUtils.m32491a().unlock();
            throw th;
        }
    }

    /* renamed from: a */
    public static void m32551a(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("Downsampler", "Decoded " + m32550a(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m32549a(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + LogTime.m32095a(j));
    }

    /* renamed from: a */
    public static String m32549a(BitmapFactory.Options options) {
        return m32550a(options.inBitmap);
    }

    @Nullable
    @TargetApi(19)
    /* renamed from: a */
    public static String m32550a(Bitmap bitmap) {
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
    public static IOException m32536a(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m32549a(options), illegalArgumentException);
    }

    @TargetApi(26)
    /* renamed from: a */
    public static void m32548a(BitmapFactory.Options options, BitmapPool bitmapPool, int i, int i2) {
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
        options.inBitmap = bitmapPool.mo32776b(i, i2, config);
    }

    /* renamed from: a */
    public static synchronized BitmapFactory.Options m32554a() {
        BitmapFactory.Options poll;
        synchronized (Downsampler.class) {
            synchronized (f11979i) {
                poll = f11979i.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m32529d(poll);
            }
        }
        return poll;
    }
}
