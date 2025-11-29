package tencent.p522q2;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import tencent.p118d3.C1479j;
import tencent.p212g2.DecodeFormat;
import tencent.p212g2.Option;
import tencent.p212g2.Options;
import tencent.p212g2.PreferredColorSpace;
import tencent.p305j2.Resource;
import tencent.p336k2.ArrayPool;
import tencent.p336k2.BitmapPool;
import tencent.p522q2.ImageReader;
import tencent.p583s1.outline;

/* renamed from: tencent.q2.n */
/* loaded from: classes.dex */
public final class Downsampler {

    /* renamed from: h */
    public static final Option<Boolean> f17605h;

    /* renamed from: i */
    public static final Option<Boolean> f17606i;

    /* renamed from: a */
    public final BitmapPool f17611a;

    /* renamed from: b */
    public final DisplayMetrics f17612b;

    /* renamed from: c */
    public final ArrayPool f17613c;

    /* renamed from: d */
    public final List<ImageHeaderParser> f17614d;

    /* renamed from: e */
    public final HardwareConfigState f17615e = HardwareConfigState.m4746a();

    /* renamed from: f */
    public static final Option<DecodeFormat> f17603f = Option.m8493a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.PREFER_ARGB_8888);

    /* renamed from: g */
    public static final Option<PreferredColorSpace> f17604g = Option.m8493a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);

    /* renamed from: j */
    public static final Set<String> f17607j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* renamed from: k */
    public static final AbstractC4449b f17608k = new C4448a();

    /* renamed from: l */
    public static final Set<ImageHeaderParser.ImageType> f17609l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: m */
    public static final Queue<BitmapFactory.Options> f17610m = new ArrayDeque(0);

    /* compiled from: Downsampler.java */
    /* renamed from: tencent.q2.n$a */
    /* loaded from: classes.dex */
    public class C4448a implements AbstractC4449b {
        @Override // tencent.p522q2.Downsampler.AbstractC4449b
        /* renamed from: a */
        public void mo4753a(BitmapPool dVar, Bitmap bitmap) {
        }

        @Override // tencent.p522q2.Downsampler.AbstractC4449b
        /* renamed from: b */
        public void mo4752b() {
        }
    }

    /* compiled from: Downsampler.java */
    /* renamed from: tencent.q2.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC4449b {
        /* renamed from: a */
        void mo4753a(BitmapPool dVar, Bitmap bitmap);

        /* renamed from: b */
        void mo4752b();
    }

    static {
        Option<DownsampleStrategy> nVar = DownsampleStrategy.f17598f;
        Boolean bool = Boolean.FALSE;
        f17605h = Option.m8493a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f17606i = Option.m8493a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        char[] cArr = C1479j.f7212a;
    }

    public Downsampler(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, BitmapPool dVar, ArrayPool bVar) {
        this.f17614d = list;
        Objects.requireNonNull(displayMetrics, "Argument must not be null");
        this.f17612b = displayMetrics;
        Objects.requireNonNull(dVar, "Argument must not be null");
        this.f17611a = dVar;
        Objects.requireNonNull(bVar, "Argument must not be null");
        this.f17613c = bVar;
    }

    /* renamed from: d */
    public static Bitmap m4761d(ImageReader tVar, BitmapFactory.Options options, AbstractC4449b bVar, BitmapPool dVar) {
        if (!options.inJustDecodeBounds) {
            bVar.mo4752b();
            tVar.mo4743b();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = TransformationUtils.f17566e;
        lock.lock();
        try {
            try {
                Bitmap a = tVar.mo4744a(options);
                lock.unlock();
                return a;
            } catch (IllegalArgumentException e) {
                IOException i3 = m4756i(e, i, i2, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", i3);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap != null) {
                    try {
                        dVar.mo4750e(bitmap);
                        options.inBitmap = null;
                        Bitmap d = m4761d(tVar, options, bVar, dVar);
                        TransformationUtils.f17566e.unlock();
                        return d;
                    } catch (IOException unused) {
                        throw i3;
                    }
                } else {
                    throw i3;
                }
            }
        } catch (Throwable th) {
            TransformationUtils.f17566e.unlock();
            throw th;
        }
    }

    @TargetApi(19)
    /* renamed from: e */
    public static String m4760e(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        StringBuilder T = outline.m3646T(" (");
        T.append(bitmap.getAllocationByteCount());
        T.append(")");
        String sb = T.toString();
        StringBuilder T2 = outline.m3646T("[");
        T2.append(bitmap.getWidth());
        T2.append("x");
        T2.append(bitmap.getHeight());
        T2.append("] ");
        T2.append(bitmap.getConfig());
        T2.append(sb);
        return T2.toString();
    }

    /* renamed from: f */
    public static int m4759f(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: g */
    public static int[] m4758g(ImageReader tVar, BitmapFactory.Options options, AbstractC4449b bVar, BitmapPool dVar) {
        options.inJustDecodeBounds = true;
        m4761d(tVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: h */
    public static boolean m4757h(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: i */
    public static IOException m4756i(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m4760e(options.inBitmap), illegalArgumentException);
    }

    /* renamed from: j */
    public static void m4755j(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* renamed from: k */
    public static int m4754k(double d) {
        return (int) (d + 0.5d);
    }

    /* renamed from: a */
    public final Resource<Bitmap> m4764a(ImageReader tVar, int i, int i2, Options oVar, AbstractC4449b bVar) {
        Queue<BitmapFactory.Options> queue;
        BitmapFactory.Options poll;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f17613c.mo7537e(65536, byte[].class);
        synchronized (Downsampler.class) {
            queue = f17610m;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m4755j(poll);
            }
            options = poll;
        }
        options.inTempStorage = bArr;
        DecodeFormat bVar2 = (DecodeFormat) oVar.m8492c(f17603f);
        PreferredColorSpace pVar = (PreferredColorSpace) oVar.m8492c(f17604g);
        DownsampleStrategy mVar = (DownsampleStrategy) oVar.m8492c(DownsampleStrategy.f17598f);
        boolean booleanValue = ((Boolean) oVar.m8492c(f17605h)).booleanValue();
        Option<Boolean> nVar = f17606i;
        try {
            BitmapResource d = BitmapResource.m4775d(m4762c(tVar, options, mVar, bVar2, pVar, oVar.m8492c(nVar) != null && ((Boolean) oVar.m8492c(nVar)).booleanValue(), i, i2, booleanValue, bVar), this.f17611a);
            m4755j(options);
            synchronized (queue) {
                queue.offer(options);
            }
            this.f17613c.mo7538d(bArr);
            return d;
        } catch (Throwable th) {
            m4755j(options);
            Queue<BitmapFactory.Options> queue2 = f17610m;
            synchronized (queue2) {
                queue2.offer(options);
                this.f17613c.mo7538d(bArr);
                throw th;
            }
        }
    }

    /* renamed from: b */
    public Resource<Bitmap> m4763b(InputStream inputStream, int i, int i2, Options oVar, AbstractC4449b bVar) {
        return m4764a(new ImageReader.C4451a(inputStream, this.f17614d, this.f17613c), i, i2, oVar, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0314 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c9  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap m4762c(tencent.p522q2.ImageReader r33, android.graphics.BitmapFactory.Options r34, tencent.p522q2.DownsampleStrategy r35, tencent.p212g2.DecodeFormat r36, tencent.p212g2.PreferredColorSpace r37, boolean r38, int r39, int r40, boolean r41, tencent.p522q2.Downsampler.AbstractC4449b r42) {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p522q2.Downsampler.m4762c(tencent.q2.t, android.graphics.BitmapFactory$Options, tencent.q2.m, tencent.g2.b, tencent.g2.p, boolean, int, int, boolean, tencent.q2.n$b):android.graphics.Bitmap");
    }
}
