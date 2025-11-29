package d.b.a.q.r.c;

import a.b.a.h0;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.yalantis.ucrop.view.CropImageView;
import d.b.a.q.f;
import d.b.a.q.g;
import d.b.a.q.j;
import d.b.a.q.k;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import d.b.a.q.r.c.n;
import d.b.a.w.l;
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

    /* renamed from: f  reason: collision with root package name */
    static final String f6968f = "Downsampler";
    private static final int m = 10485760;

    /* renamed from: a  reason: collision with root package name */
    private final e f6974a;

    /* renamed from: b  reason: collision with root package name */
    private final DisplayMetrics f6975b;

    /* renamed from: c  reason: collision with root package name */
    private final d.b.a.q.p.z.b f6976c;

    /* renamed from: d  reason: collision with root package name */
    private final List<f> f6977d;

    /* renamed from: e  reason: collision with root package name */
    private final s f6978e = s.a();
    public static final j<d.b.a.q.b> DECODE_FORMAT = j.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", d.b.a.q.b.DEFAULT);
    @Deprecated
    public static final j<n> DOWNSAMPLE_STRATEGY = n.OPTION;
    public static final j<Boolean> FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS = j.a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", false);
    public static final j<Boolean> ALLOW_HARDWARE_CONFIG = j.a("com.bumtpech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");

    /* renamed from: g  reason: collision with root package name */
    private static final String f6969g = "image/vnd.wap.wbmp";

    /* renamed from: h  reason: collision with root package name */
    private static final String f6970h = "image/x-ico";

    /* renamed from: i  reason: collision with root package name */
    private static final Set<String> f6971i = Collections.unmodifiableSet(new HashSet(Arrays.asList(f6969g, f6970h)));

    /* renamed from: j  reason: collision with root package name */
    private static final b f6972j = new a();

    /* renamed from: k  reason: collision with root package name */
    private static final Set<f.a> f6973k = Collections.unmodifiableSet(EnumSet.of(f.a.JPEG, f.a.PNG_A, f.a.PNG));
    private static final Queue<BitmapFactory.Options> l = l.a(0);

    /* compiled from: Downsampler.java */
    /* loaded from: classes.dex */
    class a implements b {
        a() {
        }

        @Override // d.b.a.q.r.c.o.b
        public void a() {
        }

        @Override // d.b.a.q.r.c.o.b
        public void a(e eVar, Bitmap bitmap) {
        }
    }

    /* compiled from: Downsampler.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();

        void a(e eVar, Bitmap bitmap) throws IOException;
    }

    public o(List<f> list, DisplayMetrics displayMetrics, e eVar, d.b.a.q.p.z.b bVar) {
        this.f6977d = list;
        this.f6975b = (DisplayMetrics) d.b.a.w.j.a(displayMetrics);
        this.f6974a = (e) d.b.a.w.j.a(eVar);
        this.f6976c = (d.b.a.q.p.z.b) d.b.a.w.j.a(bVar);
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
        synchronized (l) {
            l.offer(options);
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
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public u<Bitmap> a(InputStream inputStream, int i2, int i3, k kVar) throws IOException {
        return a(inputStream, i2, i3, kVar, f6972j);
    }

    public boolean a(InputStream inputStream) {
        return true;
    }

    public boolean a(ByteBuffer byteBuffer) {
        return true;
    }

    private static int[] b(InputStream inputStream, BitmapFactory.Options options, b bVar, e eVar) throws IOException {
        options.inJustDecodeBounds = true;
        a(inputStream, options, bVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public u<Bitmap> a(InputStream inputStream, int i2, int i3, k kVar, b bVar) throws IOException {
        d.b.a.w.j.a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f6976c.b(d.b.a.q.p.z.b.STANDARD_BUFFER_SIZE_BYTES, byte[].class);
        BitmapFactory.Options a2 = a();
        a2.inTempStorage = bArr;
        d.b.a.q.b bVar2 = (d.b.a.q.b) kVar.a(DECODE_FORMAT);
        n nVar = (n) kVar.a(n.OPTION);
        boolean booleanValue = ((Boolean) kVar.a(FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS)).booleanValue();
        boolean z = kVar.a(ALLOW_HARDWARE_CONFIG) != null && ((Boolean) kVar.a(ALLOW_HARDWARE_CONFIG)).booleanValue();
        if (bVar2 == d.b.a.q.b.PREFER_ARGB_8888_DISALLOW_HARDWARE) {
            z = false;
        }
        try {
            return f.a(a(inputStream, a2, nVar, bVar2, z, i2, i3, booleanValue, bVar), this.f6974a);
        } finally {
            c(a2);
            this.f6976c.put(bArr);
        }
    }

    private static boolean b(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    private Bitmap a(InputStream inputStream, BitmapFactory.Options options, n nVar, d.b.a.q.b bVar, boolean z, int i2, int i3, boolean z2, b bVar2) throws IOException {
        o oVar;
        int i4;
        int i5;
        int i6;
        long a2 = d.b.a.w.f.a();
        int[] b2 = b(inputStream, options, bVar2, this.f6974a);
        boolean z3 = false;
        int i7 = b2[0];
        int i8 = b2[1];
        String str = options.outMimeType;
        boolean z4 = (i7 == -1 || i8 == -1) ? false : z;
        int a3 = g.a(this.f6977d, inputStream, this.f6976c);
        int a4 = y.a(a3);
        boolean b3 = y.b(a3);
        int i9 = i2 == Integer.MIN_VALUE ? i7 : i2;
        int i10 = i3 == Integer.MIN_VALUE ? i8 : i3;
        f.a b4 = g.b(this.f6977d, inputStream, this.f6976c);
        a(b4, inputStream, bVar2, this.f6974a, nVar, a4, i7, i8, i9, i10, options);
        a(inputStream, bVar, z4, b3, options, i9, i10);
        if (Build.VERSION.SDK_INT >= 19) {
            z3 = true;
        }
        if (options.inSampleSize == 1 || z3) {
            oVar = this;
            if (oVar.a(b4)) {
                if (i7 < 0 || i8 < 0 || !z2 || !z3) {
                    float f2 = b(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i11 = options.inSampleSize;
                    float f3 = i11;
                    i6 = Math.round(((int) Math.ceil(i7 / f3)) * f2);
                    i5 = Math.round(((int) Math.ceil(i8 / f3)) * f2);
                    if (Log.isLoggable(f6968f, 2)) {
                        Log.v(f6968f, "Calculated target [" + i6 + "x" + i5 + "] for source [" + i7 + "x" + i8 + "], sampleSize: " + i11 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f2);
                    }
                } else {
                    i6 = i9;
                    i5 = i10;
                }
                if (i6 > 0 && i5 > 0) {
                    a(options, oVar.f6974a, i6, i5);
                }
            }
        } else {
            oVar = this;
        }
        Bitmap a5 = a(inputStream, options, bVar2, oVar.f6974a);
        bVar2.a(oVar.f6974a, a5);
        if (Log.isLoggable(f6968f, 2)) {
            i4 = a3;
            a(i7, i8, str, options, a5, i2, i3, a2);
        } else {
            i4 = a3;
        }
        Bitmap bitmap = null;
        if (a5 != null) {
            a5.setDensity(oVar.f6975b.densityDpi);
            bitmap = y.a(oVar.f6974a, a5, i4);
            if (!a5.equals(bitmap)) {
                oVar.f6974a.a(a5);
            }
        }
        return bitmap;
    }

    private static void a(f.a aVar, InputStream inputStream, b bVar, e eVar, n nVar, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) throws IOException {
        float f2;
        int i7;
        int i8;
        int i9;
        int i10;
        double d2;
        if (i3 > 0 && i4 > 0) {
            if (i2 == 90 || i2 == 270) {
                f2 = nVar.b(i4, i3, i5, i6);
            } else {
                f2 = nVar.b(i3, i4, i5, i6);
            }
            if (f2 > CropImageView.DEFAULT_ASPECT_RATIO) {
                n.g a2 = nVar.a(i3, i4, i5, i6);
                if (a2 != null) {
                    float f3 = i3;
                    float f4 = i4;
                    int c2 = i3 / c(f2 * f3);
                    int c3 = i4 / c(f2 * f4);
                    if (a2 == n.g.MEMORY) {
                        i7 = Math.max(c2, c3);
                    } else {
                        i7 = Math.min(c2, c3);
                    }
                    if (Build.VERSION.SDK_INT > 23 || !f6971i.contains(options.outMimeType)) {
                        int max = Math.max(1, Integer.highestOneBit(i7));
                        i8 = (a2 != n.g.MEMORY || ((float) max) >= 1.0f / f2) ? max : max << 1;
                    } else {
                        i8 = 1;
                    }
                    options.inSampleSize = i8;
                    if (aVar == f.a.JPEG) {
                        float min = Math.min(i8, 8);
                        i9 = (int) Math.ceil(f3 / min);
                        i10 = (int) Math.ceil(f4 / min);
                        int i11 = i8 / 8;
                        if (i11 > 0) {
                            i9 /= i11;
                            i10 /= i11;
                        }
                    } else {
                        if (aVar == f.a.PNG || aVar == f.a.PNG_A) {
                            float f5 = i8;
                            i9 = (int) Math.floor(f3 / f5);
                            d2 = Math.floor(f4 / f5);
                        } else if (aVar == f.a.WEBP || aVar == f.a.WEBP_A) {
                            if (Build.VERSION.SDK_INT >= 24) {
                                float f6 = i8;
                                i9 = Math.round(f3 / f6);
                                i10 = Math.round(f4 / f6);
                            } else {
                                float f7 = i8;
                                i9 = (int) Math.floor(f3 / f7);
                                d2 = Math.floor(f4 / f7);
                            }
                        } else if (i3 % i8 == 0 && i4 % i8 == 0) {
                            i9 = i3 / i8;
                            i10 = i4 / i8;
                        } else {
                            int[] b2 = b(inputStream, options, bVar, eVar);
                            int i12 = b2[0];
                            i10 = b2[1];
                            i9 = i12;
                        }
                        i10 = (int) d2;
                    }
                    double b3 = nVar.b(i9, i10, i5, i6);
                    if (Build.VERSION.SDK_INT >= 19) {
                        options.inTargetDensity = a(b3);
                        options.inDensity = b(b3);
                    }
                    if (b(options)) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    if (Log.isLoggable(f6968f, 2)) {
                        Log.v(f6968f, "Calculate scaling, source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "], power of two scaled: [" + i9 + "x" + i10 + "], exact scale factor: " + f2 + ", power of 2 sample size: " + i8 + ", adjusted scale factor: " + b3 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + f2 + " from: " + nVar + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        } else if (Log.isLoggable(f6968f, 3)) {
            Log.d(f6968f, "Unable to determine dimensions for: " + aVar + " with target [" + i5 + "x" + i6 + "]");
        }
    }

    private static int a(double d2) {
        int b2 = b(d2);
        double d3 = b2;
        Double.isNaN(d3);
        int c2 = c(d3 * d2);
        double d4 = c2 / b2;
        Double.isNaN(d4);
        double d5 = c2;
        Double.isNaN(d5);
        return c((d2 / d4) * d5);
    }

    private boolean a(f.a aVar) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return f6973k.contains(aVar);
    }

    private void a(InputStream inputStream, d.b.a.q.b bVar, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        if (!this.f6978e.a(i2, i3, options, bVar, z, z2)) {
            if (bVar == d.b.a.q.b.PREFER_ARGB_8888 || bVar == d.b.a.q.b.PREFER_ARGB_8888_DISALLOW_HARDWARE || Build.VERSION.SDK_INT == 16) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                return;
            }
            boolean z3 = false;
            try {
                z3 = g.b(this.f6977d, inputStream, this.f6976c).a();
            } catch (IOException e2) {
                if (Log.isLoggable(f6968f, 3)) {
                    Log.d(f6968f, "Cannot determine whether the image has alpha or not from header, format " + bVar, e2);
                }
            }
            options.inPreferredConfig = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            if (options.inPreferredConfig == Bitmap.Config.RGB_565) {
                options.inDither = true;
            }
        }
    }

    private static Bitmap a(InputStream inputStream, BitmapFactory.Options options, b bVar, e eVar) throws IOException {
        if (options.inJustDecodeBounds) {
            inputStream.mark(m);
        } else {
            bVar.a();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        String str = options.outMimeType;
        y.a().lock();
        try {
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                y.a().unlock();
                if (options.inJustDecodeBounds) {
                    inputStream.reset();
                }
                return decodeStream;
            } catch (IllegalArgumentException e2) {
                IOException a2 = a(e2, i2, i3, str, options);
                if (Log.isLoggable(f6968f, 3)) {
                    Log.d(f6968f, "Failed to decode with inBitmap, trying again without Bitmap re-use", a2);
                }
                if (options.inBitmap != null) {
                    try {
                        inputStream.reset();
                        eVar.a(options.inBitmap);
                        options.inBitmap = null;
                        Bitmap a3 = a(inputStream, options, bVar, eVar);
                        y.a().unlock();
                        return a3;
                    } catch (IOException unused) {
                        throw a2;
                    }
                } else {
                    throw a2;
                }
            }
        } catch (Throwable th) {
            y.a().unlock();
            throw th;
        }
    }

    private static void a(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        Log.v(f6968f, "Decoded " + a(bitmap) + " from [" + i2 + "x" + i3 + "] " + str + " with inBitmap " + a(options) + " for [" + i4 + "x" + i5 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + d.b.a.w.f.a(j2));
    }

    private static String a(BitmapFactory.Options options) {
        return a(options.inBitmap);
    }

    @h0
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
    private static void a(BitmapFactory.Options options, e eVar, int i2, int i3) {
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
            synchronized (l) {
                poll = l.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                d(poll);
            }
        }
        return poll;
    }
}
