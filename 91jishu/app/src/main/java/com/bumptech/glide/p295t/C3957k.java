package com.bumptech.glide.p295t;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.load.p278p.AbstractC3703l;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.t.k */
/* loaded from: classes.dex */
public final class C3957k {

    /* renamed from: a */
    private static final char[] f14975a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static final char[] f14976b = new char[64];

    /* renamed from: c */
    private static volatile Handler f14977c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.k$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3958a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14978a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f14978a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14978a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14978a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14978a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14978a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private C3957k() {
    }

    /* renamed from: a */
    public static void m12959a() {
        if (m12943q()) {
            return;
        }
        throw new IllegalArgumentException("You must call this method on a background thread");
    }

    /* renamed from: b */
    public static void m12958b() {
        if (m12942r()) {
            return;
        }
        throw new IllegalArgumentException("You must call this method on the main thread");
    }

    /* renamed from: c */
    public static boolean m12957c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj instanceof AbstractC3703l ? ((AbstractC3703l) obj).m13608a(obj2) : obj.equals(obj2);
    }

    /* renamed from: d */
    public static boolean m12956d(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: e */
    private static String m12955e(byte[] bArr, char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f14975a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: f */
    public static <T> Queue<T> m12954f(int i) {
        return new ArrayDeque(i);
    }

    /* renamed from: g */
    public static int m12953g(int i, int i2, Bitmap.Config config) {
        return i * i2 * m12951i(config);
    }

    @TargetApi(19)
    /* renamed from: h */
    public static int m12952h(Bitmap bitmap) {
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
    private static int m12951i(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = C3958a.f14978a[config.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                return 2;
            }
            return i != 4 ? 4 : 8;
        }
        return 1;
    }

    /* renamed from: j */
    public static <T> List<T> m12950j(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    private static Handler m12949k() {
        if (f14977c == null) {
            synchronized (C3957k.class) {
                if (f14977c == null) {
                    f14977c = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f14977c;
    }

    /* renamed from: l */
    public static int m12948l(float f) {
        return m12947m(f, 17);
    }

    /* renamed from: m */
    public static int m12947m(float f, int i) {
        return m12946n(Float.floatToIntBits(f), i);
    }

    /* renamed from: n */
    public static int m12946n(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* renamed from: o */
    public static int m12945o(Object obj, int i) {
        return m12946n(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: p */
    public static int m12944p(boolean z, int i) {
        return m12946n(z ? 1 : 0, i);
    }

    /* renamed from: q */
    public static boolean m12943q() {
        return !m12942r();
    }

    /* renamed from: r */
    public static boolean m12942r() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: s */
    private static boolean m12941s(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    /* renamed from: t */
    public static boolean m12940t(int i, int i2) {
        return m12941s(i) && m12941s(i2);
    }

    /* renamed from: u */
    public static void m12939u(Runnable runnable) {
        m12949k().post(runnable);
    }

    /* renamed from: v */
    public static void m12938v(Runnable runnable) {
        m12949k().removeCallbacks(runnable);
    }

    /* renamed from: w */
    public static String m12937w(byte[] bArr) {
        String m12955e;
        char[] cArr = f14976b;
        synchronized (cArr) {
            m12955e = m12955e(bArr, cArr);
        }
        return m12955e;
    }
}
