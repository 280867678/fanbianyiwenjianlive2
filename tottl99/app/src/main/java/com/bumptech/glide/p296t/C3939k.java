package com.bumptech.glide.p296t;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.load.p279p.AbstractC3685l;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.t.k */
/* loaded from: classes.dex */
public final class C3939k {

    /* renamed from: a */
    private static final char[] f14969a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static final char[] f14970b = new char[64];

    /* renamed from: c */
    private static volatile Handler f14971c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.k$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3940a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14972a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f14972a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14972a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14972a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14972a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14972a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private C3939k() {
    }

    /* renamed from: a */
    public static void m17441a() {
        if (m17457q()) {
            return;
        }
        throw new IllegalArgumentException("You must call this method on a background thread");
    }

    /* renamed from: b */
    public static void m17442b() {
        if (m17458r()) {
            return;
        }
        throw new IllegalArgumentException("You must call this method on the main thread");
    }

    /* renamed from: c */
    public static boolean m17443c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj instanceof AbstractC3685l ? ((AbstractC3685l) obj).mo13300a(obj2) : obj.equals(obj2);
    }

    /* renamed from: d */
    public static boolean m17444d(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: e */
    private static String m17445e(byte[] bArr, char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f14969a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: f */
    public static <T> Queue<T> m17446f(int i) {
        return new ArrayDeque(i);
    }

    /* renamed from: g */
    public static int m17447g(int i, int i2, Bitmap.Config config) {
        return i * i2 * m17449i(config);
    }

    @TargetApi(19)
    /* renamed from: h */
    public static int m17448h(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            if (Build.VERSION.SDK_INT >= 19) {
                try {
                    return bitmap.getAllocationByteCount();
                } catch (NullPointerException unused) {
                }
            }
            return bitmap.getHeight() * bitmap.getRowBytes();
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    /* renamed from: i */
    private static int m17449i(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = C3940a.f14972a[config.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                return 2;
            }
            return i != 4 ? 4 : 8;
        }
        return 1;
    }

    /* renamed from: j */
    public static <T> List<T> m17450j(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    private static Handler m17451k() {
        if (f14971c == null) {
            synchronized (C3939k.class) {
                if (f14971c == null) {
                    f14971c = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f14971c;
    }

    /* renamed from: l */
    public static int m17452l(float f) {
        return m17453m(f, 17);
    }

    /* renamed from: m */
    public static int m17453m(float f, int i) {
        return m17454n(Float.floatToIntBits(f), i);
    }

    /* renamed from: n */
    public static int m17454n(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* renamed from: o */
    public static int m17455o(Object obj, int i) {
        return m17454n(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: p */
    public static int m17456p(boolean z, int i) {
        return m17454n(z ? 1 : 0, i);
    }

    /* renamed from: q */
    public static boolean m17457q() {
        return !m17458r();
    }

    /* renamed from: r */
    public static boolean m17458r() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: s */
    private static boolean m17459s(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    /* renamed from: t */
    public static boolean m17460t(int i, int i2) {
        return m17459s(i) && m17459s(i2);
    }

    /* renamed from: u */
    public static void m17461u(Runnable runnable) {
        m17451k().post(runnable);
    }

    /* renamed from: v */
    public static void m17462v(Runnable runnable) {
        m17451k().removeCallbacks(runnable);
    }

    /* renamed from: w */
    public static String m17463w(byte[] bArr) {
        String m17445e;
        char[] cArr = f14970b;
        synchronized (cArr) {
            m17445e = m17445e(bArr, cArr);
        }
        return m17445e;
    }
}
