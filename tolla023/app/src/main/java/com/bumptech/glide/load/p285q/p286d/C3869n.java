package com.bumptech.glide.load.p285q.p286d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3569b;
import com.bumptech.glide.load.EnumC3616k;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.p286d.AbstractC3861m;
import com.bumptech.glide.load.p285q.p286d.AbstractC3878t;
import com.bumptech.glide.p300t.C4024f;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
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
public final class C3869n {

    /* renamed from: d */
    public static final C3612i<Boolean> f14759d;

    /* renamed from: e */
    public static final C3612i<Boolean> f14760e;

    /* renamed from: j */
    private final AbstractC3632e f14765j;

    /* renamed from: k */
    private final DisplayMetrics f14766k;

    /* renamed from: l */
    private final AbstractC3627b f14767l;

    /* renamed from: m */
    private final List<ImageHeaderParser> f14768m;

    /* renamed from: n */
    private final C3877s f14769n = C3877s.m14361b();

    /* renamed from: a */
    public static final C3612i<EnumC3569b> f14756a = C3612i.m14839f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC3569b.DEFAULT);

    /* renamed from: b */
    public static final C3612i<EnumC3616k> f14757b = C3612i.m14839f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", EnumC3616k.SRGB);
    @Deprecated

    /* renamed from: c */
    public static final C3612i<AbstractC3861m> f14758c = AbstractC3861m.f14754h;

    /* renamed from: f */
    private static final Set<String> f14761f = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* renamed from: g */
    private static final AbstractC3871b f14762g = new C3870a();

    /* renamed from: h */
    private static final Set<ImageHeaderParser.ImageType> f14763h = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: i */
    private static final Queue<BitmapFactory.Options> f14764i = C4030k.m13865f(0);

    /* renamed from: com.bumptech.glide.load.q.d.n$a */
    /* loaded from: classes.dex */
    class C3870a implements AbstractC3871b {
        C3870a() {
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

    /* renamed from: com.bumptech.glide.load.q.d.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC3871b {
        /* renamed from: a */
        void mo14335a(AbstractC3632e abstractC3632e, Bitmap bitmap);

        /* renamed from: b */
        void mo14334b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f14759d = C3612i.m14839f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f14760e = C3612i.m14839f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
    }

    public C3869n(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, AbstractC3632e abstractC3632e, AbstractC3627b abstractC3627b) {
        this.f14768m = list;
        this.f14766k = (DisplayMetrics) C4029j.m13872d(displayMetrics);
        this.f14765j = (AbstractC3632e) C4029j.m13872d(abstractC3632e);
        this.f14767l = (AbstractC3627b) C4029j.m13872d(abstractC3627b);
    }

    /* renamed from: a */
    private static int m14397a(double d) {
        int m14386l = m14386l(d);
        int m14374x = m14374x(m14386l * d);
        return m14374x((d / (m14374x / m14386l)) * m14374x);
    }

    /* renamed from: b */
    private void m14396b(AbstractC3878t abstractC3878t, EnumC3569b enumC3569b, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (this.f14769n.m14354i(i, i2, options, z, z2)) {
            return;
        }
        if (enumC3569b == EnumC3569b.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        boolean z3 = false;
        try {
            z3 = abstractC3878t.mo14350d().hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC3569b, e);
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
    private static void m14395c(ImageHeaderParser.ImageType imageType, AbstractC3878t abstractC3878t, AbstractC3871b abstractC3871b, AbstractC3632e abstractC3632e, AbstractC3861m abstractC3861m, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) {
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
        if (m14380r(i)) {
            i7 = i2;
            i6 = i3;
        } else {
            i6 = i2;
            i7 = i3;
        }
        float mo14398b = abstractC3861m.mo14398b(i6, i7, i4, i5);
        if (mo14398b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + mo14398b + " from: " + abstractC3861m + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        AbstractC3861m.EnumC3868g mo14399a = abstractC3861m.mo14399a(i6, i7, i4, i5);
        if (mo14399a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i6;
        float f2 = i7;
        int m14374x = i6 / m14374x(mo14398b * f);
        int m14374x2 = i7 / m14374x(mo14398b * f2);
        AbstractC3861m.EnumC3868g enumC3868g = AbstractC3861m.EnumC3868g.MEMORY;
        int max = mo14399a == enumC3868g ? Math.max(m14374x, m14374x2) : Math.min(m14374x, m14374x2);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 > 23 || !f14761f.contains(options.outMimeType)) {
            int max2 = Math.max(1, Integer.highestOneBit(max));
            if (mo14399a == enumC3868g && max2 < 1.0f / mo14398b) {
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
                    int[] m14385m = m14385m(abstractC3878t, options, abstractC3871b, abstractC3632e);
                    floor = m14385m[0];
                    floor2 = m14385m[1];
                }
            }
            float f4 = i8;
            floor = (int) Math.floor(f / f4);
            floor2 = (int) Math.floor(f2 / f4);
        }
        double mo14398b2 = abstractC3861m.mo14398b(floor, floor2, i4, i5);
        if (i9 >= 19) {
            options.inTargetDensity = m14397a(mo14398b2);
            options.inDensity = m14386l(mo14398b2);
        }
        if (m14379s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (!Log.isLoggable("Downsampler", 2)) {
            return;
        }
        Log.v("Downsampler", "Calculate scaling, source: [" + i2 + "x" + i3 + "], degreesToRotate: " + i + ", target: [" + i4 + "x" + i5 + "], power of two scaled: [" + floor + "x" + floor2 + "], exact scale factor: " + mo14398b + ", power of 2 sample size: " + i8 + ", adjusted scale factor: " + mo14398b2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
    }

    /* renamed from: e */
    private AbstractC3731v<Bitmap> m14393e(AbstractC3878t abstractC3878t, int i, int i2, C3615j c3615j, AbstractC3871b abstractC3871b) {
        byte[] bArr = (byte[]) this.f14767l.mo14797e(BufferedRandomAccessFile.BuffSz_, byte[].class);
        BitmapFactory.Options m14387k = m14387k();
        m14387k.inTempStorage = bArr;
        EnumC3569b enumC3569b = (EnumC3569b) c3615j.m14837b(f14756a);
        EnumC3616k enumC3616k = (EnumC3616k) c3615j.m14837b(f14757b);
        AbstractC3861m abstractC3861m = (AbstractC3861m) c3615j.m14837b(AbstractC3861m.f14754h);
        boolean booleanValue = ((Boolean) c3615j.m14837b(f14759d)).booleanValue();
        C3612i<Boolean> c3612i = f14760e;
        try {
            return C3848e.m14419d(m14390h(abstractC3878t, m14387k, abstractC3861m, enumC3569b, enumC3616k, c3615j.m14837b(c3612i) != null && ((Boolean) c3615j.m14837b(c3612i)).booleanValue(), i, i2, booleanValue, abstractC3871b), this.f14765j);
        } finally {
            m14376v(m14387k);
            this.f14767l.put(bArr);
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
    private Bitmap m14390h(AbstractC3878t abstractC3878t, BitmapFactory.Options options, AbstractC3861m abstractC3861m, EnumC3569b enumC3569b, EnumC3616k enumC3616k, boolean z, int i, int i2, boolean z2, AbstractC3871b abstractC3871b) {
        int i3;
        int i4;
        C3869n c3869n;
        int round;
        int round2;
        ColorSpace.Named named;
        Bitmap m14389i;
        int i5;
        ColorSpace colorSpace;
        long m13888b = C4024f.m13888b();
        int[] m14385m = m14385m(abstractC3878t, options, abstractC3871b, this.f14765j);
        boolean z3 = false;
        int i6 = m14385m[0];
        int i7 = m14385m[1];
        String str = options.outMimeType;
        boolean z4 = (i6 == -1 || i7 == -1) ? false : z;
        int mo14353a = abstractC3878t.mo14353a();
        int m14447j = C3831a0.m14447j(mo14353a);
        boolean m14444m = C3831a0.m14444m(mo14353a);
        if (i == Integer.MIN_VALUE) {
            i3 = i2;
            i4 = m14380r(m14447j) ? i7 : i6;
        } else {
            i3 = i2;
            i4 = i;
        }
        int i8 = i3 == Integer.MIN_VALUE ? m14380r(m14447j) ? i6 : i7 : i3;
        ImageHeaderParser.ImageType mo14350d = abstractC3878t.mo14350d();
        m14395c(mo14350d, abstractC3878t, abstractC3871b, this.f14765j, abstractC3861m, m14447j, i6, i7, i4, i8, options);
        m14396b(abstractC3878t, enumC3569b, z4, m14444m, options, i4, i8);
        int i9 = Build.VERSION.SDK_INT;
        boolean z5 = i9 >= 19;
        if (options.inSampleSize == 1 || z5) {
            c3869n = this;
            if (c3869n.m14372z(mo14350d)) {
                if (i6 < 0 || i7 < 0 || !z2 || !z5) {
                    float f = m14379s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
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
                    m14373y(options, c3869n.f14765j, round, round2);
                }
            }
        } else {
            c3869n = this;
        }
        if (i9 >= 28) {
            if (enumC3616k == EnumC3616k.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) {
                z3 = true;
            }
            if (z3) {
                named = ColorSpace.Named.DISPLAY_P3;
                options.inPreferredColorSpace = ColorSpace.get(named);
                m14389i = m14389i(abstractC3878t, options, abstractC3871b, c3869n.f14765j);
                abstractC3871b.mo14335a(c3869n.f14765j, m14389i);
                if (!Log.isLoggable("Downsampler", 2)) {
                    i5 = mo14353a;
                    m14378t(i6, i7, str, options, m14389i, i, i2, m13888b);
                } else {
                    i5 = mo14353a;
                }
                Bitmap bitmap = null;
                if (m14389i != null) {
                    m14389i.setDensity(c3869n.f14766k.densityDpi);
                    bitmap = C3831a0.m14443n(c3869n.f14765j, m14389i, i5);
                    if (!m14389i.equals(bitmap)) {
                        c3869n.f14765j.mo14369c(m14389i);
                    }
                }
                return bitmap;
            }
        }
        named = ColorSpace.Named.SRGB;
        options.inPreferredColorSpace = ColorSpace.get(named);
        m14389i = m14389i(abstractC3878t, options, abstractC3871b, c3869n.f14765j);
        abstractC3871b.mo14335a(c3869n.f14765j, m14389i);
        if (!Log.isLoggable("Downsampler", 2)) {
        }
        Bitmap bitmap2 = null;
        if (m14389i != null) {
        }
        return bitmap2;
    }

    /* renamed from: i */
    private static Bitmap m14389i(AbstractC3878t abstractC3878t, BitmapFactory.Options options, AbstractC3871b abstractC3871b, AbstractC3632e abstractC3632e) {
        if (!options.inJustDecodeBounds) {
            abstractC3871b.mo14334b();
            abstractC3878t.mo14351c();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        C3831a0.m14448i().lock();
        try {
            try {
                Bitmap mo14352b = abstractC3878t.mo14352b(options);
                C3831a0.m14448i().unlock();
                return mo14352b;
            } catch (IllegalArgumentException e) {
                IOException m14377u = m14377u(e, i, i2, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", m14377u);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw m14377u;
                }
                try {
                    abstractC3632e.mo14369c(bitmap);
                    options.inBitmap = null;
                    Bitmap m14389i = m14389i(abstractC3878t, options, abstractC3871b, abstractC3632e);
                    C3831a0.m14448i().unlock();
                    return m14389i;
                } catch (IOException unused) {
                    throw m14377u;
                }
            }
        } catch (Throwable th) {
            C3831a0.m14448i().unlock();
            throw th;
        }
    }

    @TargetApi(19)
    /* renamed from: j */
    private static String m14388j(Bitmap bitmap) {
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
    private static synchronized BitmapFactory.Options m14387k() {
        BitmapFactory.Options poll;
        synchronized (C3869n.class) {
            Queue<BitmapFactory.Options> queue = f14764i;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m14375w(poll);
            }
        }
        return poll;
    }

    /* renamed from: l */
    private static int m14386l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: m */
    private static int[] m14385m(AbstractC3878t abstractC3878t, BitmapFactory.Options options, AbstractC3871b abstractC3871b, AbstractC3632e abstractC3632e) {
        options.inJustDecodeBounds = true;
        m14389i(abstractC3878t, options, abstractC3871b, abstractC3632e);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: n */
    private static String m14384n(BitmapFactory.Options options) {
        return m14388j(options.inBitmap);
    }

    /* renamed from: r */
    private static boolean m14380r(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: s */
    private static boolean m14379s(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* renamed from: t */
    private static void m14378t(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("Downsampler", "Decoded " + m14388j(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m14384n(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C4024f.m13889a(j));
    }

    /* renamed from: u */
    private static IOException m14377u(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m14384n(options), illegalArgumentException);
    }

    /* renamed from: v */
    private static void m14376v(BitmapFactory.Options options) {
        m14375w(options);
        Queue<BitmapFactory.Options> queue = f14764i;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: w */
    private static void m14375w(BitmapFactory.Options options) {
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
    private static int m14374x(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: y */
    private static void m14373y(BitmapFactory.Options options, AbstractC3632e abstractC3632e, int i, int i2) {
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
        options.inBitmap = abstractC3632e.mo14779e(i, i2, config);
    }

    /* renamed from: z */
    private boolean m14372z(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return f14763h.contains(imageType);
    }

    /* renamed from: d */
    public AbstractC3731v<Bitmap> m14394d(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, C3615j c3615j) {
        return m14393e(new AbstractC3878t.C3880b(parcelFileDescriptor, this.f14768m, this.f14767l), i, i2, c3615j, f14762g);
    }

    /* renamed from: f */
    public AbstractC3731v<Bitmap> m14392f(InputStream inputStream, int i, int i2, C3615j c3615j) {
        return m14391g(inputStream, i, i2, c3615j, f14762g);
    }

    /* renamed from: g */
    public AbstractC3731v<Bitmap> m14391g(InputStream inputStream, int i, int i2, C3615j c3615j, AbstractC3871b abstractC3871b) {
        return m14393e(new AbstractC3878t.C3879a(inputStream, this.f14768m, this.f14767l), i, i2, c3615j, abstractC3871b);
    }

    /* renamed from: o */
    public boolean m14383o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m14904c();
    }

    /* renamed from: p */
    public boolean m14382p(InputStream inputStream) {
        return true;
    }

    /* renamed from: q */
    public boolean m14381q(ByteBuffer byteBuffer) {
        return true;
    }
}
