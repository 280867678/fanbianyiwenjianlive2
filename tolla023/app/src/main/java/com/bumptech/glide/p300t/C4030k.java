package com.bumptech.glide.p300t;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.load.p283p.AbstractC3776l;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.t.k */
/* loaded from: classes.dex */
public final class C4030k {

    /* renamed from: a */
    private static final char[] f15148a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static final char[] f15149b = new char[64];

    /* renamed from: c */
    private static volatile Handler f15150c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.k$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4031a {

        /* renamed from: a */
        static final /* synthetic */ int[] f15151a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f15151a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15151a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15151a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15151a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15151a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private C4030k() {
    }

    /* renamed from: a */
    public static void m13870a() {
        if (m13854q()) {
            return;
        }
        throw new IllegalArgumentException("You must call this method on a background thread");
    }

    /* renamed from: b */
    public static void m13869b() {
        if (m13853r()) {
            return;
        }
        throw new IllegalArgumentException("You must call this method on the main thread");
    }

    /* renamed from: c */
    public static boolean m13868c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj instanceof AbstractC3776l ? ((AbstractC3776l) obj).m14519a(obj2) : obj.equals(obj2);
    }

    /* renamed from: d */
    public static boolean m13867d(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: e */
    private static String m13866e(byte[] bArr, char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f15148a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: f */
    public static <T> Queue<T> m13865f(int i) {
        return new ArrayDeque(i);
    }

    /* renamed from: g */
    public static int m13864g(int i, int i2, Bitmap.Config config) {
        return i * i2 * m13862i(config);
    }

    @TargetApi(19)
    /* renamed from: h */
    public static int m13863h(Bitmap bitmap) {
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
    private static int m13862i(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = C4031a.f15151a[config.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                return 2;
            }
            return i != 4 ? 4 : 8;
        }
        return 1;
    }

    /* renamed from: j */
    public static <T> List<T> m13861j(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    private static Handler m13860k() {
        if (f15150c == null) {
            synchronized (C4030k.class) {
                if (f15150c == null) {
                    f15150c = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f15150c;
    }

    /* renamed from: l */
    public static int m13859l(float f) {
        return m13858m(f, 17);
    }

    /* renamed from: m */
    public static int m13858m(float f, int i) {
        return m13857n(Float.floatToIntBits(f), i);
    }

    /* renamed from: n */
    public static int m13857n(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* renamed from: o */
    public static int m13856o(Object obj, int i) {
        return m13857n(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: p */
    public static int m13855p(boolean z, int i) {
        return m13857n(z ? 1 : 0, i);
    }

    /* renamed from: q */
    public static boolean m13854q() {
        return !m13853r();
    }

    /* renamed from: r */
    public static boolean m13853r() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: s */
    private static boolean m13852s(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    /* renamed from: t */
    public static boolean m13851t(int i, int i2) {
        return m13852s(i) && m13852s(i2);
    }

    /* renamed from: u */
    public static void m13850u(Runnable runnable) {
        m13860k().post(runnable);
    }

    /* renamed from: v */
    public static void m13849v(Runnable runnable) {
        m13860k().removeCallbacks(runnable);
    }

    /* renamed from: w */
    public static String m13848w(byte[] bArr) {
        String m13866e;
        char[] cArr = f15149b;
        synchronized (cArr) {
            m13866e = m13866e(bArr, cArr);
        }
        return m13866e;
    }
}
