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
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.m;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.v;
import com.bumptech.glide.util.g;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.l;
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

/* compiled from: Downsampler.java */
/* loaded from: classes.dex */
public final class o {
    static final String f = "Downsampler";
    public static final e<DecodeFormat> g = e.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);
    public static final e<PreferredColorSpace> h = e.a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);
    @Deprecated
    public static final e<DownsampleStrategy> i = DownsampleStrategy.h;
    public static final e<Boolean> j = e.a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", false);
    public static final e<Boolean> k = e.a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", false);
    private static final String l = "image/vnd.wap.wbmp";
    private static final String m = "image/x-ico";
    private static final Set<String> n = Collections.unmodifiableSet(new HashSet(Arrays.asList(l, m)));
    private static final b o = new a();
    private static final Set<ImageHeaderParser.ImageType> p = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
    private static final Queue<BitmapFactory.Options> q = l.a(0);

    /* renamed from: a  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.e f4118a;

    /* renamed from: b  reason: collision with root package name */
    private final DisplayMetrics f4119b;

    /* renamed from: c  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.b f4120c;

    /* renamed from: d  reason: collision with root package name */
    private final List<ImageHeaderParser> f4121d;
    private final u e = u.a();

    /* compiled from: Downsampler.java */
    /* loaded from: classes.dex */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o.b
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o.b
        public void a(com.bumptech.glide.load.engine.z.e eVar, Bitmap bitmap) {
        }
    }

    /* compiled from: Downsampler.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();

        void a(com.bumptech.glide.load.engine.z.e eVar, Bitmap bitmap) throws IOException;
    }

    public o(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, com.bumptech.glide.load.engine.z.e eVar, com.bumptech.glide.load.engine.z.b bVar) {
        this.f4121d = list;
        this.f4119b = (DisplayMetrics) k.a(displayMetrics);
        this.f4118a = (com.bumptech.glide.load.engine.z.e) k.a(eVar);
        this.f4120c = (com.bumptech.glide.load.engine.z.b) k.a(bVar);
    }

    private static boolean a(int i2) {
        return i2 == 90 || i2 == 270;
    }

    private static int b(double d2) {
        if (d2 > 1.0d) {
            d2 = 1.0d / d2;
        }
        return (int) Math.round(d2 * 2.147483647E9d);
    }

    private static int c(double d2) {
        return (int) (d2 + 0.5d);
    }

    private static void c(BitmapFactory.Options options) {
        d(options);
        synchronized (q) {
            q.offer(options);
        }
    }

    private static void d(BitmapFactory.Options options) {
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

    public boolean a(ParcelFileDescriptor parcelFileDescriptor) {
        return m.c();
    }

    public boolean a(InputStream inputStream) {
        return true;
    }

    public boolean a(ByteBuffer byteBuffer) {
        return true;
    }

    private static int[] b(v vVar, BitmapFactory.Options options, b bVar, com.bumptech.glide.load.engine.z.e eVar) throws IOException {
        options.inJustDecodeBounds = true;
        a(vVar, options, bVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public u<Bitmap> a(InputStream inputStream, int i2, int i3, f fVar) throws IOException {
        return a(inputStream, i2, i3, fVar, o);
    }

    public u<Bitmap> a(InputStream inputStream, int i2, int i3, f fVar, b bVar) throws IOException {
        return a(new v.a(inputStream, this.f4121d, this.f4120c), i2, i3, fVar, bVar);
    }

    @RequiresApi(21)
    public u<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, f fVar) throws IOException {
        return a(new v.b(parcelFileDescriptor, this.f4121d, this.f4120c), i2, i3, fVar, o);
    }

    private u<Bitmap> a(v vVar, int i2, int i3, f fVar, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f4120c.b(65536, byte[].class);
        BitmapFactory.Options a2 = a();
        a2.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) fVar.a(g);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) fVar.a(h);
        try {
            return g.a(a(vVar, a2, (DownsampleStrategy) fVar.a(DownsampleStrategy.h), decodeFormat, preferredColorSpace, fVar.a(k) != null && ((Boolean) fVar.a(k)).booleanValue(), i2, i3, ((Boolean) fVar.a(j)).booleanValue(), bVar), this.f4118a);
        } finally {
            c(a2);
            this.f4120c.put(bArr);
        }
    }

    private static boolean b(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    private Bitmap a(v vVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i2, int i3, boolean z2, b bVar) throws IOException {
        int i4;
        int i5;
        int i6;
        o oVar;
        int i7;
        ColorSpace colorSpace;
        int i8;
        int i9;
        long a2 = g.a();
        int[] b2 = b(vVar, options, bVar, this.f4118a);
        boolean z3 = false;
        int i10 = b2[0];
        int i11 = b2[1];
        String str = options.outMimeType;
        boolean z4 = (i10 == -1 || i11 == -1) ? false : z;
        int a3 = vVar.a();
        int a4 = e0.a(a3);
        boolean b3 = e0.b(a3);
        if (i2 == Integer.MIN_VALUE) {
            i5 = i3;
            i4 = a(a4) ? i11 : i10;
        } else {
            i5 = i3;
            i4 = i2;
        }
        if (i5 == Integer.MIN_VALUE) {
            i6 = a(a4) ? i10 : i11;
        } else {
            i6 = i5;
        }
        ImageHeaderParser.ImageType c2 = vVar.c();
        a(c2, vVar, bVar, this.f4118a, downsampleStrategy, a4, i10, i11, i4, i6, options);
        a(vVar, decodeFormat, z4, b3, options, i4, i6);
        boolean z5 = Build.VERSION.SDK_INT >= 19;
        if (options.inSampleSize == 1 || z5) {
            oVar = this;
            if (oVar.a(c2)) {
                if (i10 < 0 || i11 < 0 || !z2 || !z5) {
                    float f2 = b(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i12 = options.inSampleSize;
                    float f3 = i12;
                    i9 = Math.round(((int) Math.ceil(i10 / f3)) * f2);
                    i8 = Math.round(((int) Math.ceil(i11 / f3)) * f2);
                    if (Log.isLoggable(f, 2)) {
                        Log.v(f, "Calculated target [" + i9 + "x" + i8 + "] for source [" + i10 + "x" + i11 + "], sampleSize: " + i12 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f2);
                    }
                } else {
                    i9 = i4;
                    i8 = i6;
                }
                if (i9 > 0 && i8 > 0) {
                    a(options, oVar.f4118a, i9, i8);
                }
            }
        } else {
            oVar = this;
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 28) {
            if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) {
                z3 = true;
            }
            options.inPreferredColorSpace = ColorSpace.get(z3 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        } else if (i13 >= 26) {
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Bitmap a5 = a(vVar, options, bVar, oVar.f4118a);
        bVar.a(oVar.f4118a, a5);
        if (Log.isLoggable(f, 2)) {
            i7 = a3;
            a(i10, i11, str, options, a5, i2, i3, a2);
        } else {
            i7 = a3;
        }
        Bitmap bitmap = null;
        if (a5 != null) {
            a5.setDensity(oVar.f4119b.densityDpi);
            bitmap = e0.a(oVar.f4118a, a5, i7);
            if (!a5.equals(bitmap)) {
                oVar.f4118a.a(a5);
            }
        }
        return bitmap;
    }

    private static void a(ImageHeaderParser.ImageType imageType, v vVar, b bVar, com.bumptech.glide.load.engine.z.e eVar, DownsampleStrategy downsampleStrategy, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) throws IOException {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        double d2;
        if (i3 > 0 && i4 > 0) {
            if (a(i2)) {
                i7 = i3;
                i8 = i4;
            } else {
                i8 = i3;
                i7 = i4;
            }
            float b2 = downsampleStrategy.b(i8, i7, i5, i6);
            if (b2 > 0.0f) {
                DownsampleStrategy.SampleSizeRounding a2 = downsampleStrategy.a(i8, i7, i5, i6);
                if (a2 != null) {
                    float f2 = i8;
                    float f3 = i7;
                    int c2 = i8 / c(b2 * f2);
                    int c3 = i7 / c(b2 * f3);
                    if (a2 == DownsampleStrategy.SampleSizeRounding.MEMORY) {
                        i9 = Math.max(c2, c3);
                    } else {
                        i9 = Math.min(c2, c3);
                    }
                    if (Build.VERSION.SDK_INT > 23 || !n.contains(options.outMimeType)) {
                        i10 = Math.max(1, Integer.highestOneBit(i9));
                        if (a2 == DownsampleStrategy.SampleSizeRounding.MEMORY && i10 < 1.0f / b2) {
                            i10 <<= 1;
                        }
                    } else {
                        i10 = 1;
                    }
                    options.inSampleSize = i10;
                    if (imageType == ImageHeaderParser.ImageType.JPEG) {
                        float min = Math.min(i10, 8);
                        i11 = (int) Math.ceil(f2 / min);
                        i12 = (int) Math.ceil(f3 / min);
                        int i13 = i10 / 8;
                        if (i13 > 0) {
                            i11 /= i13;
                            i12 /= i13;
                        }
                    } else {
                        if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                            float f4 = i10;
                            i11 = (int) Math.floor(f2 / f4);
                            d2 = Math.floor(f3 / f4);
                        } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                            if (Build.VERSION.SDK_INT >= 24) {
                                float f5 = i10;
                                i11 = Math.round(f2 / f5);
                                i12 = Math.round(f3 / f5);
                            } else {
                                float f6 = i10;
                                i11 = (int) Math.floor(f2 / f6);
                                d2 = Math.floor(f3 / f6);
                            }
                        } else if (i8 % i10 == 0 && i7 % i10 == 0) {
                            i11 = i8 / i10;
                            i12 = i7 / i10;
                        } else {
                            int[] b3 = b(vVar, options, bVar, eVar);
                            i11 = b3[0];
                            i12 = b3[1];
                        }
                        i12 = (int) d2;
                    }
                    double b4 = downsampleStrategy.b(i11, i12, i5, i6);
                    if (Build.VERSION.SDK_INT >= 19) {
                        options.inTargetDensity = a(b4);
                        options.inDensity = b(b4);
                    }
                    if (b(options)) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    if (Log.isLoggable(f, 2)) {
                        Log.v(f, "Calculate scaling, source: [" + i3 + "x" + i4 + "], degreesToRotate: " + i2 + ", target: [" + i5 + "x" + i6 + "], power of two scaled: [" + i11 + "x" + i12 + "], exact scale factor: " + b2 + ", power of 2 sample size: " + i10 + ", adjusted scale factor: " + b4 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + b2 + " from: " + downsampleStrategy + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        } else if (Log.isLoggable(f, 3)) {
            Log.d(f, "Unable to determine dimensions for: " + imageType + " with target [" + i5 + "x" + i6 + "]");
        }
    }

    private static int a(double d2) {
        int b2 = b(d2);
        int c2 = c(b2 * d2);
        return c((d2 / (c2 / b2)) * c2);
    }

    private boolean a(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return p.contains(imageType);
    }

    private void a(v vVar, DecodeFormat decodeFormat, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        if (!this.e.a(i2, i3, options, z, z2)) {
            if (decodeFormat == DecodeFormat.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                return;
            }
            boolean z3 = false;
            try {
                z3 = vVar.c().hasAlpha();
            } catch (IOException e) {
                if (Log.isLoggable(f, 3)) {
                    Log.d(f, "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e);
                }
            }
            options.inPreferredConfig = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            if (options.inPreferredConfig == Bitmap.Config.RGB_565) {
                options.inDither = true;
            }
        }
    }

    private static Bitmap a(v vVar, BitmapFactory.Options options, b bVar, com.bumptech.glide.load.engine.z.e eVar) throws IOException {
        if (!options.inJustDecodeBounds) {
            bVar.a();
            vVar.b();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        String str = options.outMimeType;
        e0.a().lock();
        try {
            try {
                Bitmap a2 = vVar.a(options);
                e0.a().unlock();
                return a2;
            } catch (IllegalArgumentException e) {
                IOException a3 = a(e, i2, i3, str, options);
                if (Log.isLoggable(f, 3)) {
                    Log.d(f, "Failed to decode with inBitmap, trying again without Bitmap re-use", a3);
                }
                if (options.inBitmap != null) {
                    try {
                        eVar.a(options.inBitmap);
                        options.inBitmap = null;
                        Bitmap a4 = a(vVar, options, bVar, eVar);
                        e0.a().unlock();
                        return a4;
                    } catch (IOException unused) {
                        throw a3;
                    }
                } else {
                    throw a3;
                }
            }
        } catch (Throwable th) {
            e0.a().unlock();
            throw th;
        }
    }

    private static void a(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        Log.v(f, "Decoded " + a(bitmap) + " from [" + i2 + "x" + i3 + "] " + str + " with inBitmap " + a(options) + " for [" + i4 + "x" + i5 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + g.a(j2));
    }

    private static String a(BitmapFactory.Options options) {
        return a(options.inBitmap);
    }

    @Nullable
    @TargetApi(19)
    private static String a(Bitmap bitmap) {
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

    private static IOException a(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + a(options), illegalArgumentException);
    }

    @TargetApi(26)
    private static void a(BitmapFactory.Options options, com.bumptech.glide.load.engine.z.e eVar, int i2, int i3) {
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
        options.inBitmap = eVar.b(i2, i3, config);
    }

    private static synchronized BitmapFactory.Options a() {
        BitmapFactory.Options poll;
        synchronized (o.class) {
            synchronized (q) {
                poll = q.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                d(poll);
            }
        }
        return poll;
    }
}
