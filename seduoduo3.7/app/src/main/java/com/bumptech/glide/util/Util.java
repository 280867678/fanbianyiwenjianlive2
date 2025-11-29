package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.model.Model;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* loaded from: classes.dex */
public final class Util {

    /* renamed from: a */
    public static final char[] f12374a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static final char[] f12375b = new char[64];
    @Nullable

    /* renamed from: c */
    public static volatile Handler f12376c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.util.Util$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C28821 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12377a = new int[Bitmap.Config.values().length];

        static {
            try {
                f12377a[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12377a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12377a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12377a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12377a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static int m32072a(int i, int i2) {
        return (i2 * 31) + i;
    }

    @NonNull
    /* renamed from: a */
    public static String m32063a(@NonNull byte[] bArr) {
        String a;
        synchronized (f12375b) {
            a = m32062a(bArr, f12375b);
        }
        return a;
    }

    /* renamed from: b */
    public static boolean m32059b(int i, int i2) {
        return m32055c(i) && m32055c(i2);
    }

    /* renamed from: c */
    public static Handler m32056c() {
        if (f12376c == null) {
            synchronized (Util.class) {
                if (f12376c == null) {
                    f12376c = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f12376c;
    }

    /* renamed from: c */
    public static boolean m32055c(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    /* renamed from: d */
    public static boolean m32054d() {
        return !m32053e();
    }

    /* renamed from: e */
    public static boolean m32053e() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: b */
    public static void m32057b(Runnable runnable) {
        m32056c().removeCallbacks(runnable);
    }

    /* renamed from: b */
    public static void m32061b() {
        if (!m32053e()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    @NonNull
    /* renamed from: a */
    public static String m32062a(@NonNull byte[] bArr, @NonNull char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f12374a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static boolean m32058b(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static int m32060b(int i) {
        return m32072a(i, 17);
    }

    @TargetApi(19)
    /* renamed from: a */
    public static int m32069a(@NonNull Bitmap bitmap) {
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

    /* renamed from: a */
    public static int m32071a(int i, int i2, @Nullable Bitmap.Config config) {
        return i * i2 * m32070a(config);
    }

    /* renamed from: a */
    public static int m32070a(@Nullable Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = C28821.f12377a[config.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2 || i == 3) {
            return 2;
        }
        return i != 4 ? 4 : 8;
    }

    /* renamed from: a */
    public static void m32066a(Runnable runnable) {
        m32056c().post(runnable);
    }

    /* renamed from: a */
    public static void m32076a() {
        if (!m32054d()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    @NonNull
    /* renamed from: a */
    public static <T> Queue<T> m32073a(int i) {
        return new ArrayDeque(i);
    }

    @NonNull
    /* renamed from: a */
    public static <T> List<T> m32065a(@NonNull Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m32067a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj instanceof Model) {
            return ((Model) obj).m32654a(obj2);
        }
        return obj.equals(obj2);
    }

    /* renamed from: a */
    public static int m32075a(float f) {
        return m32074a(f, 17);
    }

    /* renamed from: a */
    public static int m32074a(float f, int i) {
        return m32072a(Float.floatToIntBits(f), i);
    }

    /* renamed from: a */
    public static int m32068a(@Nullable Object obj, int i) {
        return m32072a(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: a */
    public static int m32064a(boolean z, int i) {
        return m32072a(z ? 1 : 0, i);
    }
}
