package com.bumptech.glide.p241g;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import com.bumptech.glide.load.p250c.Model;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: Util.java */
/* renamed from: com.bumptech.glide.g.k */
/* loaded from: classes.dex */
public final class C2726k {

    /* renamed from: a */
    private static final char[] f13661a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static final char[] f13662b = new char[64];

    /* renamed from: b */
    public static int m11193b(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* renamed from: c */
    private static boolean m11190c(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public static String m11197a(byte[] bArr) {
        String a;
        synchronized (f13662b) {
            a = m11196a(bArr, f13662b);
        }
        return a;
    }

    /* renamed from: a */
    private static String m11196a(byte[] bArr, char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            int i3 = i * 2;
            char[] cArr2 = f13661a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    @TargetApi(19)
    /* renamed from: a */
    public static int m11202a(Bitmap bitmap) {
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
    public static int m11204a(int i, int i2, Bitmap.Config config) {
        return i * i2 * m11203a(config);
    }

    /* renamed from: a */
    private static int m11203a(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        switch (C27271.f13663a[config.ordinal()]) {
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
    /* renamed from: com.bumptech.glide.g.k$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C27271 {

        /* renamed from: a */
        static final /* synthetic */ int[] f13663a = new int[Bitmap.Config.values().length];

        static {
            try {
                f13663a[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13663a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13663a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13663a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13663a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m11205a(int i, int i2) {
        return m11190c(i) && m11190c(i2);
    }

    /* renamed from: a */
    public static void m11209a() {
        if (!m11191c()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: b */
    public static void m11195b() {
        if (!m11189d()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    /* renamed from: c */
    public static boolean m11191c() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: d */
    public static boolean m11189d() {
        return !m11191c();
    }

    /* renamed from: a */
    public static <T> Queue<T> m11206a(int i) {
        return new ArrayDeque(i);
    }

    /* renamed from: a */
    public static <T> List<T> m11199a(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m11200a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static boolean m11192b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj instanceof Model) {
            return ((Model) obj).m10743a(obj2);
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static int m11194b(int i) {
        return m11193b(i, 17);
    }

    /* renamed from: a */
    public static int m11208a(float f) {
        return m11207a(f, 17);
    }

    /* renamed from: a */
    public static int m11207a(float f, int i) {
        return m11193b(Float.floatToIntBits(f), i);
    }

    /* renamed from: a */
    public static int m11201a(Object obj, int i) {
        return m11193b(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: a */
    public static int m11198a(boolean z, int i) {
        return m11193b(z ? 1 : 0, i);
    }
}
