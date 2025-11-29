package com.bumptech.glide.load.p280q.p281d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3496b;
import com.bumptech.glide.load.EnumC3543k;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p281d.AbstractC3788m;
import com.bumptech.glide.load.p280q.p281d.AbstractC3805t;
import com.bumptech.glide.p295t.C3951f;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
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

/* renamed from: com.bumptech.glide.load.q.d.n */
/* loaded from: classes.dex */
public final class C3796n {

    /* renamed from: d */
    public static final C3539i<Boolean> f14586d;

    /* renamed from: e */
    public static final C3539i<Boolean> f14587e;

    /* renamed from: j */
    private final AbstractC3559e f14592j;

    /* renamed from: k */
    private final DisplayMetrics f14593k;

    /* renamed from: l */
    private final AbstractC3554b f14594l;

    /* renamed from: m */
    private final List<ImageHeaderParser> f14595m;

    /* renamed from: n */
    private final C3804s f14596n = C3804s.m13450b();

    /* renamed from: a */
    public static final C3539i<EnumC3496b> f14583a = C3539i.m13928f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC3496b.DEFAULT);

    /* renamed from: b */
    public static final C3539i<EnumC3543k> f14584b = C3539i.m13928f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", EnumC3543k.SRGB);
    @Deprecated

    /* renamed from: c */
    public static final C3539i<AbstractC3788m> f14585c = AbstractC3788m.f14581h;

    /* renamed from: f */
    private static final Set<String> f14588f = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* renamed from: g */
    private static final AbstractC3798b f14589g = new C3797a();

    /* renamed from: h */
    private static final Set<ImageHeaderParser.ImageType> f14590h = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: i */
    private static final Queue<BitmapFactory.Options> f14591i = C3957k.m12954f(0);

    /* renamed from: com.bumptech.glide.load.q.d.n$a */
    /* loaded from: classes.dex */
    class C3797a implements AbstractC3798b {
        C3797a() {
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

    /* renamed from: com.bumptech.glide.load.q.d.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC3798b {
        /* renamed from: a */
        void mo13424a(AbstractC3559e abstractC3559e, Bitmap bitmap);

        /* renamed from: b */
        void mo13423b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f14586d = C3539i.m13928f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f14587e = C3539i.m13928f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
    }

    public C3796n(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, AbstractC3559e abstractC3559e, AbstractC3554b abstractC3554b) {
        this.f14595m = list;
        this.f14593k = (DisplayMetrics) C3956j.m12961d(displayMetrics);
        this.f14592j = (AbstractC3559e) C3956j.m12961d(abstractC3559e);
        this.f14594l = (AbstractC3554b) C3956j.m12961d(abstractC3554b);
    }

    /* renamed from: a */
    private static int m13486a(double d) {
        int m13475l = m13475l(d);
        int m13463x = m13463x(m13475l * d);
        return m13463x((d / (m13463x / m13475l)) * m13463x);
    }

    /* renamed from: b */
    private void m13485b(AbstractC3805t abstractC3805t, EnumC3496b enumC3496b, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (this.f14596n.m13443i(i, i2, options, z, z2)) {
            return;
        }
        if (enumC3496b == EnumC3496b.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        boolean z3 = false;
        try {
            z3 = abstractC3805t.mo13439d().hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC3496b, e);
            }
        }
        Bitmap.Config config = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config != Bitmap.Config.RGB_565) {
            return;
        }
        options.inDither = true;
    }

    /* renamed from: c */
    private static void m13484c(ImageHeaderParser.ImageType imageType, AbstractC3805t abstractC3805t, AbstractC3798b abstractC3798b, AbstractC3559e abstractC3559e, AbstractC3788m abstractC3788m, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) {
        int i6;
        int i7;
        int i8;
        int floor;
        int floor2;
        if (i2 <= 0 || i3 <= 0) {
            if (!Log.isLoggable("Downsampler", 3)) {
                return;
            }
            Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i4 + "x" + i5 + "]");
            return;
        }
        if (m13469r(i)) {
            i7 = i2;
            i6 = i3;
        } else {
            i6 = i2;
            i7 = i3;
        }
        float mo13487b = abstractC3788m.mo13487b(i6, i7, i4, i5);
        if (mo13487b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + mo13487b + " from: " + abstractC3788m + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        AbstractC3788m.EnumC3795g mo13488a = abstractC3788m.mo13488a(i6, i7, i4, i5);
        if (mo13488a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i6;
        float f2 = i7;
        int m13463x = i6 / m13463x(mo13487b * f);
        int m13463x2 = i7 / m13463x(mo13487b * f2);
        AbstractC3788m.EnumC3795g enumC3795g = AbstractC3788m.EnumC3795g.MEMORY;
        int max = mo13488a == enumC3795g ? Math.max(m13463x, m13463x2) : Math.min(m13463x, m13463x2);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 > 23 || !f14588f.contains(options.outMimeType)) {
            int max2 = Math.max(1, Integer.highestOneBit(max));
            if (mo13488a == enumC3795g && max2 < 1.0f / mo13487b) {
                max2 <<= 1;
            }
            i8 = max2;
        } else {
            i8 = 1;
        }
        options.inSampleSize = i8;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float min = Math.min(i8, 8);
            floor = (int) Math.ceil(f / min);
            floor2 = (int) Math.ceil(f2 / min);
            int i10 = i8 / 8;
            if (i10 > 0) {
                floor /= i10;
                floor2 /= i10;
            }
        } else {
            if (imageType != ImageHeaderParser.ImageType.PNG && imageType != ImageHeaderParser.ImageType.PNG_A) {
                if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                    if (i9 >= 24) {
                        float f3 = i8;
                        floor = Math.round(f / f3);
                        floor2 = Math.round(f2 / f3);
                    }
                } else if (i6 % i8 == 0 && i7 % i8 == 0) {
                    floor = i6 / i8;
                    floor2 = i7 / i8;
                } else {
                    int[] m13474m = m13474m(abstractC3805t, options, abstractC3798b, abstractC3559e);
                    floor = m13474m[0];
                    floor2 = m13474m[1];
                }
            }
            float f4 = i8;
            floor = (int) Math.floor(f / f4);
            floor2 = (int) Math.floor(f2 / f4);
        }
        double mo13487b2 = abstractC3788m.mo13487b(floor, floor2, i4, i5);
        if (i9 >= 19) {
            options.inTargetDensity = m13486a(mo13487b2);
            options.inDensity = m13475l(mo13487b2);
        }
        if (m13468s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (!Log.isLoggable("Downsampler", 2)) {
            return;
        }
        Log.v("Downsampler", "Calculate scaling, source: [" + i2 + "x" + i3 + "], degreesToRotate: " + i + ", target: [" + i4 + "x" + i5 + "], power of two scaled: [" + floor + "x" + floor2 + "], exact scale factor: " + mo13487b + ", power of 2 sample size: " + i8 + ", adjusted scale factor: " + mo13487b2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
    }

    /* renamed from: e */
    private AbstractC3658v<Bitmap> m13482e(AbstractC3805t abstractC3805t, int i, int i2, C3542j c3542j, AbstractC3798b abstractC3798b) {
        byte[] bArr = (byte[]) this.f14594l.mo13886e(BufferedRandomAccessFile.BuffSz_, byte[].class);
        BitmapFactory.Options m13476k = m13476k();
        m13476k.inTempStorage = bArr;
        EnumC3496b enumC3496b = (EnumC3496b) c3542j.m13926b(f14583a);
        EnumC3543k enumC3543k = (EnumC3543k) c3542j.m13926b(f14584b);
        AbstractC3788m abstractC3788m = (AbstractC3788m) c3542j.m13926b(AbstractC3788m.f14581h);
        boolean booleanValue = ((Boolean) c3542j.m13926b(f14586d)).booleanValue();
        C3539i<Boolean> c3539i = f14587e;
        try {
            return C3775e.m13508d(m13479h(abstractC3805t, m13476k, abstractC3788m, enumC3496b, enumC3543k, c3542j.m13926b(c3539i) != null && ((Boolean) c3542j.m13926b(c3539i)).booleanValue(), i, i2, booleanValue, abstractC3798b), this.f14592j);
        } finally {
            m13465v(m13476k);
            this.f14594l.put(bArr);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x016f, code lost:
        if (r0 >= 26) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x019c  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Bitmap m13479h(AbstractC3805t abstractC3805t, BitmapFactory.Options options, AbstractC3788m abstractC3788m, EnumC3496b enumC3496b, EnumC3543k enumC3543k, boolean z, int i, int i2, boolean z2, AbstractC3798b abstractC3798b) {
        int i3;
        int i4;
        C3796n c3796n;
        int round;
        int round2;
        ColorSpace.Named named;
        Bitmap m13478i;
        int i5;
        ColorSpace colorSpace;
        long m12977b = C3951f.m12977b();
        int[] m13474m = m13474m(abstractC3805t, options, abstractC3798b, this.f14592j);
        boolean z3 = false;
        int i6 = m13474m[0];
        int i7 = m13474m[1];
        String str = options.outMimeType;
        boolean z4 = (i6 == -1 || i7 == -1) ? false : z;
        int mo13442a = abstractC3805t.mo13442a();
        int m13536j = C3758a0.m13536j(mo13442a);
        boolean m13533m = C3758a0.m13533m(mo13442a);
        if (i == Integer.MIN_VALUE) {
            i3 = i2;
            i4 = m13469r(m13536j) ? i7 : i6;
        } else {
            i3 = i2;
            i4 = i;
        }
        int i8 = i3 == Integer.MIN_VALUE ? m13469r(m13536j) ? i6 : i7 : i3;
        ImageHeaderParser.ImageType mo13439d = abstractC3805t.mo13439d();
        m13484c(mo13439d, abstractC3805t, abstractC3798b, this.f14592j, abstractC3788m, m13536j, i6, i7, i4, i8, options);
        m13485b(abstractC3805t, enumC3496b, z4, m13533m, options, i4, i8);
        int i9 = Build.VERSION.SDK_INT;
        boolean z5 = i9 >= 19;
        if (options.inSampleSize == 1 || z5) {
            c3796n = this;
            if (c3796n.m13461z(mo13439d)) {
                if (i6 < 0 || i7 < 0 || !z2 || !z5) {
                    float f = m13468s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i10 = options.inSampleSize;
                    float f2 = i10;
                    float f3 = f;
                    round = Math.round(((int) Math.ceil(i6 / f2)) * f3);
                    round2 = Math.round(((int) Math.ceil(i7 / f2)) * f3);
                    if (Log.isLoggable("Downsampler", 2)) {
                        Log.v("Downsampler", "Calculated target [" + round + "x" + round2 + "] for source [" + i6 + "x" + i7 + "], sampleSize: " + i10 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f3);
                    }
                } else {
                    round = i4;
                    round2 = i8;
                }
                if (round > 0 && round2 > 0) {
                    m13462y(options, c3796n.f14592j, round, round2);
                }
            }
        } else {
            c3796n = this;
        }
        if (i9 >= 28) {
            if (enumC3543k == EnumC3543k.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) {
                z3 = true;
            }
            if (z3) {
                named = ColorSpace.Named.DISPLAY_P3;
                options.inPreferredColorSpace = ColorSpace.get(named);
                m13478i = m13478i(abstractC3805t, options, abstractC3798b, c3796n.f14592j);
                abstractC3798b.mo13424a(c3796n.f14592j, m13478i);
                if (!Log.isLoggable("Downsampler", 2)) {
                    i5 = mo13442a;
                    m13467t(i6, i7, str, options, m13478i, i, i2, m12977b);
                } else {
                    i5 = mo13442a;
                }
                Bitmap bitmap = null;
                if (m13478i != null) {
                    m13478i.setDensity(c3796n.f14593k.densityDpi);
                    bitmap = C3758a0.m13532n(c3796n.f14592j, m13478i, i5);
                    if (!m13478i.equals(bitmap)) {
                        c3796n.f14592j.mo13458c(m13478i);
                    }
                }
                return bitmap;
            }
        }
        named = ColorSpace.Named.SRGB;
        options.inPreferredColorSpace = ColorSpace.get(named);
        m13478i = m13478i(abstractC3805t, options, abstractC3798b, c3796n.f14592j);
        abstractC3798b.mo13424a(c3796n.f14592j, m13478i);
        if (!Log.isLoggable("Downsampler", 2)) {
        }
        Bitmap bitmap2 = null;
        if (m13478i != null) {
        }
        return bitmap2;
    }

    /* renamed from: i */
    private static Bitmap m13478i(AbstractC3805t abstractC3805t, BitmapFactory.Options options, AbstractC3798b abstractC3798b, AbstractC3559e abstractC3559e) {
        if (!options.inJustDecodeBounds) {
            abstractC3798b.mo13423b();
            abstractC3805t.mo13440c();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        C3758a0.m13537i().lock();
        try {
            try {
                Bitmap mo13441b = abstractC3805t.mo13441b(options);
                C3758a0.m13537i().unlock();
                return mo13441b;
            } catch (IllegalArgumentException e) {
                IOException m13466u = m13466u(e, i, i2, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", m13466u);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw m13466u;
                }
                try {
                    abstractC3559e.mo13458c(bitmap);
                    options.inBitmap = null;
                    Bitmap m13478i = m13478i(abstractC3805t, options, abstractC3798b, abstractC3559e);
                    C3758a0.m13537i().unlock();
                    return m13478i;
                } catch (IOException unused) {
                    throw m13466u;
                }
            }
        } catch (Throwable th) {
            C3758a0.m13537i().unlock();
            throw th;
        }
    }

    @TargetApi(19)
    /* renamed from: j */
    private static String m13477j(Bitmap bitmap) {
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

    /* renamed from: k */
    private static synchronized BitmapFactory.Options m13476k() {
        BitmapFactory.Options poll;
        synchronized (C3796n.class) {
            Queue<BitmapFactory.Options> queue = f14591i;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m13464w(poll);
            }
        }
        return poll;
    }

    /* renamed from: l */
    private static int m13475l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: m */
    private static int[] m13474m(AbstractC3805t abstractC3805t, BitmapFactory.Options options, AbstractC3798b abstractC3798b, AbstractC3559e abstractC3559e) {
        options.inJustDecodeBounds = true;
        m13478i(abstractC3805t, options, abstractC3798b, abstractC3559e);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: n */
    private static String m13473n(BitmapFactory.Options options) {
        return m13477j(options.inBitmap);
    }

    /* renamed from: r */
    private static boolean m13469r(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: s */
    private static boolean m13468s(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* renamed from: t */
    private static void m13467t(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("Downsampler", "Decoded " + m13477j(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m13473n(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C3951f.m12978a(j));
    }

    /* renamed from: u */
    private static IOException m13466u(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m13473n(options), illegalArgumentException);
    }

    /* renamed from: v */
    private static void m13465v(BitmapFactory.Options options) {
        m13464w(options);
        Queue<BitmapFactory.Options> queue = f14591i;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: w */
    private static void m13464w(BitmapFactory.Options options) {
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

    /* renamed from: x */
    private static int m13463x(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: y */
    private static void m13462y(BitmapFactory.Options options, AbstractC3559e abstractC3559e, int i, int i2) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = abstractC3559e.mo13868e(i, i2, config);
    }

    /* renamed from: z */
    private boolean m13461z(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return f14590h.contains(imageType);
    }

    /* renamed from: d */
    public AbstractC3658v<Bitmap> m13483d(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, C3542j c3542j) {
        return m13482e(new AbstractC3805t.C3807b(parcelFileDescriptor, this.f14595m, this.f14594l), i, i2, c3542j, f14589g);
    }

    /* renamed from: f */
    public AbstractC3658v<Bitmap> m13481f(InputStream inputStream, int i, int i2, C3542j c3542j) {
        return m13480g(inputStream, i, i2, c3542j, f14589g);
    }

    /* renamed from: g */
    public AbstractC3658v<Bitmap> m13480g(InputStream inputStream, int i, int i2, C3542j c3542j, AbstractC3798b abstractC3798b) {
        return m13482e(new AbstractC3805t.C3806a(inputStream, this.f14595m, this.f14594l), i, i2, c3542j, abstractC3798b);
    }

    /* renamed from: o */
    public boolean m13472o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m13993c();
    }

    /* renamed from: p */
    public boolean m13471p(InputStream inputStream) {
        return true;
    }

    /* renamed from: q */
    public boolean m13470q(ByteBuffer byteBuffer) {
        return true;
    }
}
