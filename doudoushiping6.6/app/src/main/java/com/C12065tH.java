package com;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* compiled from: ۢۖۖۖۢۢۢۢۢۢۖۢۢۢۖۖۢۖۖۢۖۖۢۢۖۢۖۢۖۢ */
/* renamed from: com.tH */
/* loaded from: classes6.dex */
public final class C12065tH {

    /* renamed from: a */
    public static final char[] f40977a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static final char[] f40978b = new char[64];

    /* renamed from: a */
    public static int m31488a(int i, int i2, Bitmap.Config config) {
        int i3 = i * i2;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i4 = C12064tG.f40976a[config.ordinal()];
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
    /* renamed from: a */
    public static int m31487a(Bitmap bitmap) {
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

    /* renamed from: a */
    public static int m31486a(Object obj, int i) {
        return (i * 31) + (obj == null ? 0 : obj.hashCode());
    }

    /* renamed from: a */
    public static <T> List<T> m31484a(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static <T> Queue<T> m31490a(int i) {
        return new ArrayDeque(i);
    }

    /* renamed from: a */
    public static void m31492a() {
        if (!m31480c()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: a */
    public static boolean m31489a(int i, int i2) {
        if (i > 0 || i == Integer.MIN_VALUE) {
            if (i2 > 0 || i2 == Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m31485a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj instanceof AbstractC11369qB ? ((AbstractC11369qB) obj).m33720a(obj2) : obj.equals(obj2);
    }

    /* renamed from: b */
    public static boolean m31482b() {
        return !m31480c();
    }

    /* renamed from: b */
    public static boolean m31481b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: c */
    public static boolean m31480c() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: a */
    public static int m31491a(float f) {
        return Float.floatToIntBits(f) + 527;
    }

    /* renamed from: a */
    public static String m31483a(byte[] bArr) {
        String str;
        synchronized (f40978b) {
            char[] cArr = f40978b;
            for (int i = 0; i < bArr.length; i++) {
                int i2 = bArr[i] & 255;
                int i3 = i * 2;
                char[] cArr2 = f40977a;
                cArr[i3] = cArr2[i2 >>> 4];
                cArr[i3 + 1] = cArr2[i2 & 15];
            }
            str = new String(cArr);
        }
        return str;
    }
}
