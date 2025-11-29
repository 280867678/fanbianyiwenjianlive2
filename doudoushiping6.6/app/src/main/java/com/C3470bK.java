package com;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import arm.bc;
import arm.cc;
import arm.f7;
import arm.f9;
import arm.ic;
import arm.k7;
import arm.l7;
import arm.m7;
import arm.m9;
import arm.o9;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* compiled from: ۖۢۖۖۖۖۢۖۢۢۢۖۖۖۖۖۖۢۖۖۖۢۖۢۖۖۖۖۖۢ */
/* renamed from: com.bK */
/* loaded from: classes6.dex */
public final class C3470bK {

    /* renamed from: f */
    public static final k7<f7> f10362f = C7568hT.m44557a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC4592ej.DEFAULT);

    /* renamed from: g */
    public static final k7<m7> f10363g = C7568hT.m44557a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", EnumC7967jq.SRGB);

    /* renamed from: h */
    public static final k7<Boolean> f10364h = C7568hT.m44557a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", false);

    /* renamed from: i */
    public static final k7<Boolean> f10365i = C7568hT.m44557a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", false);

    /* renamed from: j */
    public static final Set<String> f10366j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* renamed from: k */
    public static final AbstractC3468bI f10367k = new C3469bJ();

    /* renamed from: l */
    public static final Set<ImageHeaderParser.ImageType> f10368l = Collections.unmodifiableSet(EnumSet.of(EnumC12073tP.JPEG, EnumC12073tP.PNG_A, EnumC12073tP.PNG));

    /* renamed from: m */
    public static final Queue<BitmapFactory.Options> f10369m = C12065tH.m31490a(0);

    /* renamed from: a */
    public final AbstractC3942cI f10370a;

    /* renamed from: b */
    public final DisplayMetrics f10371b;

    /* renamed from: c */
    public final AbstractC7969js f10372c;

    /* renamed from: d */
    public final List<ImageHeaderParser> f10373d;

    /* renamed from: e */
    public final C4664fF f10374e = C4664fF.m55170b();

    static {
        k7<bc> k7Var = AbstractC2388aH.f4496f;
    }

    public C3470bK(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, o9 o9Var, m9 m9Var) {
        this.f10373d = list;
        C11458rl.m33503a(displayMetrics, "Argument must not be null");
        this.f10371b = displayMetrics;
        C11458rl.m33503a(o9Var, "Argument must not be null");
        this.f10370a = o9Var;
        C11458rl.m33503a(m9Var, "Argument must not be null");
        this.f10372c = m9Var;
    }

    /* renamed from: a */
    public static int m60357a(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: a */
    public static synchronized BitmapFactory.Options m60358a() {
        BitmapFactory.Options poll;
        synchronized (C3470bK.class) {
            synchronized (f10369m) {
                poll = f10369m.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m60347b(poll);
            }
        }
        return poll;
    }

    @TargetApi(19)
    /* renamed from: a */
    public static String m60355a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        StringBuilder a = C7565hQ.m44562a(" (");
        a.append(bitmap.getAllocationByteCount());
        a.append(")");
        String sb = a.toString();
        StringBuilder a2 = C7565hQ.m44562a("[");
        a2.append(bitmap.getWidth());
        a2.append("x");
        a2.append(bitmap.getHeight());
        a2.append("] ");
        a2.append(bitmap.getConfig());
        a2.append(sb);
        return a2.toString();
    }

    /* renamed from: a */
    public static void m60354a(BitmapFactory.Options options) {
        m60347b(options);
        synchronized (f10369m) {
            f10369m.offer(options);
        }
    }

    /* renamed from: a */
    public static boolean m60356a(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: b */
    public static int m60348b(double d) {
        return (int) (d + 0.5d);
    }

    /* renamed from: b */
    public static void m60347b(BitmapFactory.Options options) {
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

    /* renamed from: b */
    public static int[] m60346b(AbstractC7495gx gxVar, BitmapFactory.Options options, AbstractC3468bI bIVar, AbstractC3942cI cIVar) {
        options.inJustDecodeBounds = true;
        m60351a(gxVar, options, bIVar, cIVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x032c, code lost:
        if (r3 >= 26) goto L153;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x035c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap m60352a(com.AbstractC7495gx r25, android.graphics.BitmapFactory.Options r26, com.AbstractC2388aH r27, com.EnumC4592ej r28, com.EnumC7967jq r29, boolean r30, int r31, int r32, boolean r33, com.AbstractC3468bI r34) {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C3470bK.m60352a(com.gx, android.graphics.BitmapFactory$Options, com.aH, com.ej, com.jq, boolean, int, int, boolean, com.bI):android.graphics.Bitmap");
    }

    /* renamed from: a */
    public final f9<Bitmap> m60353a(ic icVar, int i, int i2, l7 l7Var, cc.b bVar) {
        byte[] bArr = (byte[]) this.f10372c.mo42131a(65536, byte[].class);
        BitmapFactory.Options a = m60358a();
        a.inTempStorage = bArr;
        EnumC4592ej ejVar = (EnumC4592ej) l7Var.m44261a(f10362f);
        EnumC7967jq jqVar = (EnumC7967jq) l7Var.m44261a(f10363g);
        try {
            return C11209pF.m34235a(m60352a(icVar, a, (AbstractC2388aH) l7Var.m44261a(AbstractC2388aH.f4496f), ejVar, jqVar, l7Var.m44261a(f10365i) != null && ((Boolean) l7Var.m44261a(f10365i)).booleanValue(), i, i2, ((Boolean) l7Var.m44261a(f10364h)).booleanValue(), bVar), this.f10370a);
        } finally {
            m60354a(a);
            this.f10372c.mo42128a((AbstractC7969js) bArr);
        }
    }

    /* renamed from: a */
    public f9<Bitmap> m60350a(InputStream inputStream, int i, int i2, l7 l7Var, cc.b bVar) {
        return m60353a((ic) new C7496gy(inputStream, this.f10373d, this.f10372c), i, i2, l7Var, bVar);
    }

    /* renamed from: a */
    public static Bitmap m60351a(AbstractC7495gx gxVar, BitmapFactory.Options options, AbstractC3468bI bIVar, AbstractC3942cI cIVar) {
        if (!options.inJustDecodeBounds) {
            bIVar.mo43634a();
            gxVar.mo44603b();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        C8041lK.f26179d.lock();
        try {
            try {
                Bitmap a = gxVar.mo44604a(options);
                C8041lK.f26179d.unlock();
                return a;
            } catch (IllegalArgumentException e) {
                IOException a2 = m60349a(e, i, i2, str, options);
                Log.isLoggable("Downsampler", 3);
                if (options.inBitmap != null) {
                    try {
                        cIVar.mo34249a(options.inBitmap);
                        options.inBitmap = null;
                        Bitmap a3 = m60351a(gxVar, options, bIVar, cIVar);
                        C8041lK.f26179d.unlock();
                        return a3;
                    } catch (IOException unused) {
                        throw a2;
                    }
                } else {
                    throw a2;
                }
            }
        } catch (Throwable th) {
            C8041lK.f26179d.unlock();
            throw th;
        }
    }

    /* renamed from: a */
    public static IOException m60349a(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m60355a(options.inBitmap), illegalArgumentException);
    }
}
