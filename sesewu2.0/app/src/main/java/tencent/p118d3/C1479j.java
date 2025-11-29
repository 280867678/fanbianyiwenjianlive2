package tencent.p118d3;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: Util.java */
/* renamed from: tencent.d3.j */
/* loaded from: classes.dex */
public final class C1479j {

    /* renamed from: a */
    public static final char[] f7212a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static final char[] f7213b = new char[64];

    /* renamed from: c */
    public static volatile Handler f7214c;

    /* compiled from: Util.java */
    /* renamed from: tencent.d3.j$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1480a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7215a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f7215a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7215a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7215a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7215a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7215a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static void m9256a() {
        if (!m9248i()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: b */
    public static boolean m9255b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: c */
    public static int m9254c(int i, int i2, Bitmap.Config config) {
        int i3 = i * i2;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i4 = C1480a.f7215a[config.ordinal()];
        int i5 = 4;
        if (i4 == 1) {
            i5 = 1;
        } else if (i4 == 2 || i4 == 3) {
            i5 = 2;
        } else if (i4 == 4) {
            i5 = 8;
        }
        return i3 * i5;
    }

    @TargetApi(19)
    /* renamed from: d */
    public static int m9253d(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        } else {
            throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
        }
    }

    /* renamed from: e */
    public static <T> List<T> m9252e(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static Handler m9251f() {
        if (f7214c == null) {
            synchronized (C1479j.class) {
                if (f7214c == null) {
                    f7214c = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f7214c;
    }

    /* renamed from: g */
    public static int m9250g(Object obj, int i) {
        return (i * 31) + (obj == null ? 0 : obj.hashCode());
    }

    /* renamed from: h */
    public static boolean m9249h() {
        return !m9248i();
    }

    /* renamed from: i */
    public static boolean m9248i() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: j */
    public static boolean m9247j(int i, int i2) {
        if (!(i > 0 || i == Integer.MIN_VALUE)) {
            return false;
        }
        return i2 > 0 || i2 == Integer.MIN_VALUE;
    }
}
