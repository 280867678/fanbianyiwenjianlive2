package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.p144b.Model;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* compiled from: Util.java */
/* renamed from: com.bumptech.glide.util.l */
/* loaded from: classes.dex */
public final class C2281l {

    /* renamed from: a */
    private static final int f14365a = 31;

    /* renamed from: b */
    private static final int f14366b = 17;

    /* renamed from: c */
    private static final char[] f14367c = "0123456789abcdef".toCharArray();

    /* renamed from: d */
    private static final char[] f14368d = new char[64];

    /* renamed from: b */
    public static int m27300b(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* renamed from: c */
    private static boolean m27296c(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    private C2281l() {
    }

    @NonNull
    /* renamed from: a */
    public static String m27304a(@NonNull byte[] bArr) {
        String a;
        synchronized (f14368d) {
            a = m27303a(bArr, f14368d);
        }
        return a;
    }

    @NonNull
    /* renamed from: a */
    private static String m27303a(@NonNull byte[] bArr, @NonNull char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f14367c;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    @Deprecated
    /* renamed from: a */
    public static int m27310a(@NonNull Bitmap bitmap) {
        return m27299b(bitmap);
    }

    @TargetApi(19)
    /* renamed from: b */
    public static int m27299b(@NonNull Bitmap bitmap) {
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
    public static int m27312a(int i, int i2, @Nullable Bitmap.Config config) {
        return i * i2 * m27311a(config);
    }

    /* renamed from: a */
    private static int m27311a(@Nullable Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        switch (C22821.f14369a[config.ordinal()]) {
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
    public static /* synthetic */ class C22821 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14369a = new int[Bitmap.Config.values().length];

        static {
            try {
                f14369a[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14369a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14369a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14369a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14369a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m27313a(int i, int i2) {
        return m27296c(i) && m27296c(i2);
    }

    /* renamed from: a */
    public static void m27317a() {
        if (!m27297c()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: b */
    public static void m27302b() {
        if (!m27295d()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    /* renamed from: c */
    public static boolean m27297c() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: d */
    public static boolean m27295d() {
        return !m27297c();
    }

    @NonNull
    /* renamed from: a */
    public static <T> Queue<T> m27314a(int i) {
        return new ArrayDeque(i);
    }

    @NonNull
    /* renamed from: a */
    public static <T> List<T> m27307a(@NonNull Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m27308a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static boolean m27298b(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj instanceof Model) {
            return ((Model) obj).m28329a(obj2);
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static int m27301b(int i) {
        return m27300b(i, 17);
    }

    /* renamed from: a */
    public static int m27316a(float f) {
        return m27315a(f, 17);
    }

    /* renamed from: a */
    public static int m27315a(float f, int i) {
        return m27300b(Float.floatToIntBits(f), i);
    }

    /* renamed from: a */
    public static int m27309a(@Nullable Object obj, int i) {
        return m27300b(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: a */
    public static int m27305a(boolean z, int i) {
        return m27300b(z ? 1 : 0, i);
    }

    /* renamed from: a */
    public static int m27306a(boolean z) {
        return m27305a(z, 17);
    }
}
