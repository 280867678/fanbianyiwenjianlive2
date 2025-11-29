package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.p137b.Model;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* compiled from: Util.java */
/* renamed from: com.bumptech.glide.util.l */
/* loaded from: classes.dex */
public final class C1996l {

    /* renamed from: a */
    private static final int f12621a = 31;

    /* renamed from: b */
    private static final int f12622b = 17;

    /* renamed from: c */
    private static final char[] f12623c = "0123456789abcdef".toCharArray();

    /* renamed from: d */
    private static final char[] f12624d = new char[64];

    /* renamed from: b */
    public static int m24167b(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* renamed from: c */
    private static boolean m24163c(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    private C1996l() {
    }

    @NonNull
    /* renamed from: a */
    public static String m24171a(@NonNull byte[] bArr) {
        String a;
        synchronized (f12624d) {
            a = m24170a(bArr, f12624d);
        }
        return a;
    }

    @NonNull
    /* renamed from: a */
    private static String m24170a(@NonNull byte[] bArr, @NonNull char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f12623c;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    @Deprecated
    /* renamed from: a */
    public static int m24177a(@NonNull Bitmap bitmap) {
        return m24166b(bitmap);
    }

    @TargetApi(19)
    /* renamed from: b */
    public static int m24166b(@NonNull Bitmap bitmap) {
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
    public static int m24179a(int i, int i2, @Nullable Bitmap.Config config) {
        return i * i2 * m24178a(config);
    }

    /* renamed from: a */
    private static int m24178a(@Nullable Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        switch (C19971.f12625a[config.ordinal()]) {
            case 1:
                return 1;
            case 2:
            case 3:
                return 2;
            case 4:
                return 8;
            default:
                return 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Util.java */
    /* renamed from: com.bumptech.glide.util.l$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C19971 {

        /* renamed from: a */
        static final /* synthetic */ int[] f12625a = new int[Bitmap.Config.values().length];

        static {
            try {
                f12625a[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12625a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12625a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12625a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12625a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m24180a(int i, int i2) {
        return m24163c(i) && m24163c(i2);
    }

    /* renamed from: a */
    public static void m24184a() {
        if (!m24164c()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: b */
    public static void m24169b() {
        if (!m24162d()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    /* renamed from: c */
    public static boolean m24164c() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: d */
    public static boolean m24162d() {
        return !m24164c();
    }

    @NonNull
    /* renamed from: a */
    public static <T> Queue<T> m24181a(int i) {
        return new ArrayDeque(i);
    }

    @NonNull
    /* renamed from: a */
    public static <T> List<T> m24174a(@NonNull Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m24175a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static boolean m24165b(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj instanceof Model) {
            return ((Model) obj).m25196a(obj2);
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static int m24168b(int i) {
        return m24167b(i, 17);
    }

    /* renamed from: a */
    public static int m24183a(float f) {
        return m24182a(f, 17);
    }

    /* renamed from: a */
    public static int m24182a(float f, int i) {
        return m24167b(Float.floatToIntBits(f), i);
    }

    /* renamed from: a */
    public static int m24176a(@Nullable Object obj, int i) {
        return m24167b(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: a */
    public static int m24172a(boolean z, int i) {
        return m24167b(z ? 1 : 0, i);
    }

    /* renamed from: a */
    public static int m24173a(boolean z) {
        return m24172a(z, 17);
    }
}
