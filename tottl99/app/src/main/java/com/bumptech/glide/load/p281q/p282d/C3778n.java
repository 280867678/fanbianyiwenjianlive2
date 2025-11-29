package com.bumptech.glide.load.p281q.p282d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3478b;
import com.bumptech.glide.load.EnumC3525k;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p282d.AbstractC3770m;
import com.bumptech.glide.load.p281q.p282d.AbstractC3787t;
import com.bumptech.glide.p296t.C3933f;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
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
public final class C3778n {

    /* renamed from: d */
    public static final C3521i<Boolean> f14580d;

    /* renamed from: e */
    public static final C3521i<Boolean> f14581e;

    /* renamed from: j */
    private final AbstractC3541e f14586j;

    /* renamed from: k */
    private final DisplayMetrics f14587k;

    /* renamed from: l */
    private final AbstractC3536b f14588l;

    /* renamed from: m */
    private final List<ImageHeaderParser> f14589m;

    /* renamed from: n */
    private final C3786s f14590n = C3786s.m16787b();

    /* renamed from: a */
    public static final C3521i<EnumC3478b> f14577a = C3521i.m16026f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC3478b.DEFAULT);

    /* renamed from: b */
    public static final C3521i<EnumC3525k> f14578b = C3521i.m16026f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", EnumC3525k.SRGB);
    @Deprecated

    /* renamed from: c */
    public static final C3521i<AbstractC3770m> f14579c = AbstractC3770m.f14575h;

    /* renamed from: f */
    private static final Set<String> f14582f = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* renamed from: g */
    private static final AbstractC3780b f14583g = new C3779a();

    /* renamed from: h */
    private static final Set<ImageHeaderParser.ImageType> f14584h = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: i */
    private static final Queue<BitmapFactory.Options> f14585i = C3939k.m17446f(0);

    /* renamed from: com.bumptech.glide.load.q.d.n$a */
    /* loaded from: classes.dex */
    class C3779a implements AbstractC3780b {
        C3779a() {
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

    /* renamed from: com.bumptech.glide.load.q.d.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC3780b {
        /* renamed from: a */
        void mo12813a(AbstractC3541e abstractC3541e, Bitmap bitmap);

        /* renamed from: b */
        void mo12814b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f14580d = C3521i.m16026f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f14581e = C3521i.m16026f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
    }

    public C3778n(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, AbstractC3541e abstractC3541e, AbstractC3536b abstractC3536b) {
        this.f14589m = list;
        this.f14587k = (DisplayMetrics) C3938j.m17439d(displayMetrics);
        this.f14586j = (AbstractC3541e) C3938j.m17439d(abstractC3541e);
        this.f14588l = (AbstractC3536b) C3938j.m17439d(abstractC3536b);
    }

    /* renamed from: a */
    private static int m16746a(double d) {
        int m16754l = m16754l(d);
        int m16763x = m16763x(m16754l * d);
        return m16763x((d / (m16763x / m16754l)) * m16763x);
    }

    /* renamed from: b */
    private void m16747b(AbstractC3787t abstractC3787t, EnumC3478b enumC3478b, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        if (this.f14590n.mo13393i(i, i2, options, z, z2)) {
            return;
        }
        if (enumC3478b == EnumC3478b.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        boolean z3 = false;
        try {
            z3 = abstractC3787t.mo13397d().hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC3478b, e);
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
    private static void m16748c(ImageHeaderParser.ImageType imageType, AbstractC3787t abstractC3787t, AbstractC3780b abstractC3780b, AbstractC3541e abstractC3541e, AbstractC3770m abstractC3770m, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) {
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
        if (m16757r(i)) {
            i7 = i2;
            i6 = i3;
        } else {
            i6 = i2;
            i7 = i3;
        }
        float mo13384b = abstractC3770m.mo13384b(i6, i7, i4, i5);
        if (mo13384b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + mo13384b + " from: " + abstractC3770m + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        AbstractC3770m.EnumC3777g mo13383a = abstractC3770m.mo13383a(i6, i7, i4, i5);
        if (mo13383a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i6;
        float f2 = i7;
        int m16763x = i6 / m16763x(mo13384b * f);
        int m16763x2 = i7 / m16763x(mo13384b * f2);
        AbstractC3770m.EnumC3777g enumC3777g = AbstractC3770m.EnumC3777g.MEMORY;
        int max = mo13383a == enumC3777g ? Math.max(m16763x, m16763x2) : Math.min(m16763x, m16763x2);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 > 23 || !f14582f.contains(options.outMimeType)) {
            int max2 = Math.max(1, Integer.highestOneBit(max));
            if (mo13383a == enumC3777g && max2 < 1.0f / mo13384b) {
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
                    int[] m16755m = m16755m(abstractC3787t, options, abstractC3780b, abstractC3541e);
                    floor = m16755m[0];
                    floor2 = m16755m[1];
                }
            }
            float f4 = i8;
            floor = (int) Math.floor(f / f4);
            floor2 = (int) Math.floor(f2 / f4);
        }
        double mo13384b2 = abstractC3770m.mo13384b(floor, floor2, i4, i5);
        if (i9 >= 19) {
            options.inTargetDensity = m16746a(mo13384b2);
            options.inDensity = m16754l(mo13384b2);
        }
        if (m16758s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (!Log.isLoggable("Downsampler", 2)) {
            return;
        }
        Log.v("Downsampler", "Calculate scaling, source: [" + i2 + "x" + i3 + "], degreesToRotate: " + i + ", target: [" + i4 + "x" + i5 + "], power of two scaled: [" + floor + "x" + floor2 + "], exact scale factor: " + mo13384b + ", power of 2 sample size: " + i8 + ", adjusted scale factor: " + mo13384b2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
    }

    /* renamed from: e */
    private AbstractC3640v<Bitmap> m16749e(AbstractC3787t abstractC3787t, int i, int i2, C3524j c3524j, AbstractC3780b abstractC3780b) {
        byte[] bArr = (byte[]) this.f14588l.mo13025e(BufferedRandomAccessFile.BuffSz_, byte[].class);
        BitmapFactory.Options m16753k = m16753k();
        m16753k.inTempStorage = bArr;
        EnumC3478b enumC3478b = (EnumC3478b) c3524j.mo13002b(f14577a);
        EnumC3525k enumC3525k = (EnumC3525k) c3524j.mo13002b(f14578b);
        AbstractC3770m abstractC3770m = (AbstractC3770m) c3524j.mo13002b(AbstractC3770m.f14575h);
        boolean booleanValue = ((Boolean) c3524j.mo13002b(f14580d)).booleanValue();
        C3521i<Boolean> c3521i = f14581e;
        try {
            return C3757e.m16693d(m16750h(abstractC3787t, m16753k, abstractC3770m, enumC3478b, enumC3525k, c3524j.mo13002b(c3521i) != null && ((Boolean) c3524j.mo13002b(c3521i)).booleanValue(), i, i2, booleanValue, abstractC3780b), this.f14586j);
        } finally {
            m16761v(m16753k);
            this.f14588l.put(bArr);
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
    private Bitmap m16750h(AbstractC3787t abstractC3787t, BitmapFactory.Options options, AbstractC3770m abstractC3770m, EnumC3478b enumC3478b, EnumC3525k enumC3525k, boolean z, int i, int i2, boolean z2, AbstractC3780b abstractC3780b) {
        int i3;
        int i4;
        C3778n c3778n;
        int round;
        int round2;
        ColorSpace.Named named;
        Bitmap m16751i;
        int i5;
        ColorSpace colorSpace;
        long m17423b = C3933f.m17423b();
        int[] m16755m = m16755m(abstractC3787t, options, abstractC3780b, this.f14586j);
        boolean z3 = false;
        int i6 = m16755m[0];
        int i7 = m16755m[1];
        String str = options.outMimeType;
        boolean z4 = (i6 == -1 || i7 == -1) ? false : z;
        int mo13394a = abstractC3787t.mo13394a();
        int m16653j = C3740a0.m16653j(mo13394a);
        boolean m16656m = C3740a0.m16656m(mo13394a);
        if (i == Integer.MIN_VALUE) {
            i3 = i2;
            i4 = m16757r(m16653j) ? i7 : i6;
        } else {
            i3 = i2;
            i4 = i;
        }
        int i8 = i3 == Integer.MIN_VALUE ? m16757r(m16653j) ? i6 : i7 : i3;
        ImageHeaderParser.ImageType mo13397d = abstractC3787t.mo13397d();
        m16748c(mo13397d, abstractC3787t, abstractC3780b, this.f14586j, abstractC3770m, m16653j, i6, i7, i4, i8, options);
        m16747b(abstractC3787t, enumC3478b, z4, m16656m, options, i4, i8);
        int i9 = Build.VERSION.SDK_INT;
        boolean z5 = i9 >= 19;
        if (options.inSampleSize == 1 || z5) {
            c3778n = this;
            if (c3778n.m16765z(mo13397d)) {
                if (i6 < 0 || i7 < 0 || !z2 || !z5) {
                    float f = m16758s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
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
                    m16764y(options, c3778n.f14586j, round, round2);
                }
            }
        } else {
            c3778n = this;
        }
        if (i9 >= 28) {
            if (enumC3525k == EnumC3525k.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) {
                z3 = true;
            }
            if (z3) {
                named = ColorSpace.Named.DISPLAY_P3;
                options.inPreferredColorSpace = ColorSpace.get(named);
                m16751i = m16751i(abstractC3787t, options, abstractC3780b, c3778n.f14586j);
                abstractC3780b.mo12813a(c3778n.f14586j, m16751i);
                if (!Log.isLoggable("Downsampler", 2)) {
                    i5 = mo13394a;
                    m16759t(i6, i7, str, options, m16751i, i, i2, m17423b);
                } else {
                    i5 = mo13394a;
                }
                Bitmap bitmap = null;
                if (m16751i != null) {
                    m16751i.setDensity(c3778n.f14587k.densityDpi);
                    bitmap = C3740a0.m16657n(c3778n.f14586j, m16751i, i5);
                    if (!m16751i.equals(bitmap)) {
                        c3778n.f14586j.mo13046c(m16751i);
                    }
                }
                return bitmap;
            }
        }
        named = ColorSpace.Named.SRGB;
        options.inPreferredColorSpace = ColorSpace.get(named);
        m16751i = m16751i(abstractC3787t, options, abstractC3780b, c3778n.f14586j);
        abstractC3780b.mo12813a(c3778n.f14586j, m16751i);
        if (!Log.isLoggable("Downsampler", 2)) {
        }
        Bitmap bitmap2 = null;
        if (m16751i != null) {
        }
        return bitmap2;
    }

    /* renamed from: i */
    private static Bitmap m16751i(AbstractC3787t abstractC3787t, BitmapFactory.Options options, AbstractC3780b abstractC3780b, AbstractC3541e abstractC3541e) {
        if (!options.inJustDecodeBounds) {
            abstractC3780b.mo12814b();
            abstractC3787t.mo13396c();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        C3740a0.m16652i().lock();
        try {
            try {
                Bitmap mo13395b = abstractC3787t.mo13395b(options);
                C3740a0.m16652i().unlock();
                return mo13395b;
            } catch (IllegalArgumentException e) {
                IOException m16760u = m16760u(e, i, i2, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", m16760u);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw m16760u;
                }
                try {
                    abstractC3541e.mo13046c(bitmap);
                    options.inBitmap = null;
                    Bitmap m16751i = m16751i(abstractC3787t, options, abstractC3780b, abstractC3541e);
                    C3740a0.m16652i().unlock();
                    return m16751i;
                } catch (IOException unused) {
                    throw m16760u;
                }
            }
        } catch (Throwable th) {
            C3740a0.m16652i().unlock();
            throw th;
        }
    }

    @TargetApi(19)
    /* renamed from: j */
    private static String m16752j(Bitmap bitmap) {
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
    private static synchronized BitmapFactory.Options m16753k() {
        BitmapFactory.Options poll;
        synchronized (C3778n.class) {
            Queue<BitmapFactory.Options> queue = f14585i;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m16762w(poll);
            }
        }
        return poll;
    }

    /* renamed from: l */
    private static int m16754l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: m */
    private static int[] m16755m(AbstractC3787t abstractC3787t, BitmapFactory.Options options, AbstractC3780b abstractC3780b, AbstractC3541e abstractC3541e) {
        options.inJustDecodeBounds = true;
        m16751i(abstractC3787t, options, abstractC3780b, abstractC3541e);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: n */
    private static String m16756n(BitmapFactory.Options options) {
        return m16752j(options.inBitmap);
    }

    /* renamed from: r */
    private static boolean m16757r(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: s */
    private static boolean m16758s(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* renamed from: t */
    private static void m16759t(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("Downsampler", "Decoded " + m16752j(bitmap) + " from [" + i + "x" + i2 + "] " + str + " with inBitmap " + m16756n(options) + " for [" + i3 + "x" + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C3933f.m17422a(j));
    }

    /* renamed from: u */
    private static IOException m16760u(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m16756n(options), illegalArgumentException);
    }

    /* renamed from: v */
    private static void m16761v(BitmapFactory.Options options) {
        m16762w(options);
        Queue<BitmapFactory.Options> queue = f14585i;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: w */
    private static void m16762w(BitmapFactory.Options options) {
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
    private static int m16763x(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: y */
    private static void m16764y(BitmapFactory.Options options, AbstractC3541e abstractC3541e, int i, int i2) {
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
        options.inBitmap = abstractC3541e.mo13048e(i, i2, config);
    }

    /* renamed from: z */
    private boolean m16765z(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return f14584h.contains(imageType);
    }

    /* renamed from: d */
    public AbstractC3640v<Bitmap> mo13385d(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, C3524j c3524j) {
        return m16749e(new AbstractC3787t.C3789b(parcelFileDescriptor, this.f14589m, this.f14588l), i, i2, c3524j, f14583g);
    }

    /* renamed from: f */
    public AbstractC3640v<Bitmap> mo13386f(InputStream inputStream, int i, int i2, C3524j c3524j) {
        return mo13387g(inputStream, i, i2, c3524j, f14583g);
    }

    /* renamed from: g */
    public AbstractC3640v<Bitmap> mo13387g(InputStream inputStream, int i, int i2, C3524j c3524j, AbstractC3780b abstractC3780b) {
        return m16749e(new AbstractC3787t.C3788a(inputStream, this.f14589m, this.f14588l), i, i2, c3524j, abstractC3780b);
    }

    /* renamed from: o */
    public boolean mo13388o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m15907c();
    }

    /* renamed from: p */
    public boolean mo13389p(InputStream inputStream) {
        return true;
    }

    /* renamed from: q */
    public boolean mo13390q(ByteBuffer byteBuffer) {
        return true;
    }
}
