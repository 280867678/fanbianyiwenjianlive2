package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.util.Map;

/* compiled from: ResourcesFlusher.java */
/* loaded from: classes.dex */
class i {

    /* renamed from: a  reason: collision with root package name */
    private static final String f97a = "ResourcesFlusher";

    /* renamed from: b  reason: collision with root package name */
    private static Field f98b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f99c;

    /* renamed from: d  reason: collision with root package name */
    private static Class<?> f100d;
    private static boolean e;
    private static Field f;
    private static boolean g;
    private static Field h;
    private static boolean i;

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@NonNull Resources resources) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28) {
            if (i2 >= 24) {
                d(resources);
            } else if (i2 >= 23) {
                c(resources);
            } else if (i2 >= 21) {
                b(resources);
            }
        }
    }

    @RequiresApi(21)
    private static void b(@NonNull Resources resources) {
        if (!f99c) {
            try {
                f98b = Resources.class.getDeclaredField("mDrawableCache");
                f98b.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e(f97a, "Could not retrieve Resources#mDrawableCache field", e2);
            }
            f99c = true;
        }
        Field field = f98b;
        if (field != null) {
            Map map = null;
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e3) {
                Log.e(f97a, "Could not retrieve value from Resources#mDrawableCache", e3);
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    @RequiresApi(23)
    private static void c(@NonNull Resources resources) {
        if (!f99c) {
            try {
                f98b = Resources.class.getDeclaredField("mDrawableCache");
                f98b.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e(f97a, "Could not retrieve Resources#mDrawableCache field", e2);
            }
            f99c = true;
        }
        Object obj = null;
        Field field = f98b;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e3) {
                Log.e(f97a, "Could not retrieve value from Resources#mDrawableCache", e3);
            }
        }
        if (obj != null) {
            a(obj);
        }
    }

    @RequiresApi(24)
    private static void d(@NonNull Resources resources) {
        Object obj;
        if (!i) {
            try {
                h = Resources.class.getDeclaredField("mResourcesImpl");
                h.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e(f97a, "Could not retrieve Resources#mResourcesImpl field", e2);
            }
            i = true;
        }
        Field field = h;
        if (field != null) {
            Object obj2 = null;
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e3) {
                Log.e(f97a, "Could not retrieve value from Resources#mResourcesImpl", e3);
                obj = null;
            }
            if (obj != null) {
                if (!f99c) {
                    try {
                        f98b = obj.getClass().getDeclaredField("mDrawableCache");
                        f98b.setAccessible(true);
                    } catch (NoSuchFieldException e4) {
                        Log.e(f97a, "Could not retrieve ResourcesImpl#mDrawableCache field", e4);
                    }
                    f99c = true;
                }
                Field field2 = f98b;
                if (field2 != null) {
                    try {
                        obj2 = field2.get(obj);
                    } catch (IllegalAccessException e5) {
                        Log.e(f97a, "Could not retrieve value from ResourcesImpl#mDrawableCache", e5);
                    }
                }
                if (obj2 != null) {
                    a(obj2);
                }
            }
        }
    }

    @RequiresApi(16)
    private static void a(@NonNull Object obj) {
        if (!e) {
            try {
                f100d = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e2) {
                Log.e(f97a, "Could not find ThemedResourceCache class", e2);
            }
            e = true;
        }
        Class<?> cls = f100d;
        if (cls != null) {
            if (!g) {
                try {
                    f = cls.getDeclaredField("mUnthemedEntries");
                    f.setAccessible(true);
                } catch (NoSuchFieldException e3) {
                    Log.e(f97a, "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e3);
                }
                g = true;
            }
            Field field = f;
            if (field != null) {
                LongSparseArray longSparseArray = null;
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e4) {
                    Log.e(f97a, "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e4);
                }
                if (longSparseArray != null) {
                    longSparseArray.clear();
                }
            }
        }
    }
}
