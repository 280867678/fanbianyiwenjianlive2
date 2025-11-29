package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: androidx.appcompat.app.i */
/* loaded from: classes.dex */
class ResourcesFlusher {

    /* renamed from: a */
    private static final String f350a = "ResourcesFlusher";

    /* renamed from: b */
    private static Field f351b;

    /* renamed from: c */
    private static boolean f352c;

    /* renamed from: d */
    private static Class<?> f353d;

    /* renamed from: e */
    private static boolean f354e;

    /* renamed from: f */
    private static Field f355f;

    /* renamed from: g */
    private static boolean f356g;

    /* renamed from: h */
    private static Field f357h;

    /* renamed from: i */
    private static boolean f358i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m43579a(@NonNull Resources resources) {
        if (Build.VERSION.SDK_INT < 28) {
            if (Build.VERSION.SDK_INT >= 24) {
                m43575d(resources);
            } else if (Build.VERSION.SDK_INT >= 23) {
                m43576c(resources);
            } else if (Build.VERSION.SDK_INT >= 21) {
                m43577b(resources);
            }
        }
    }

    @RequiresApi(21)
    /* renamed from: b */
    private static void m43577b(@NonNull Resources resources) {
        if (!f352c) {
            try {
                f351b = Resources.class.getDeclaredField("mDrawableCache");
                f351b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f350a, "Could not retrieve Resources#mDrawableCache field", e);
            }
            f352c = true;
        }
        Field field = f351b;
        if (field != null) {
            Map map = null;
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e(f350a, "Could not retrieve value from Resources#mDrawableCache", e2);
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    @RequiresApi(23)
    /* renamed from: c */
    private static void m43576c(@NonNull Resources resources) {
        if (!f352c) {
            try {
                f351b = Resources.class.getDeclaredField("mDrawableCache");
                f351b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f350a, "Could not retrieve Resources#mDrawableCache field", e);
            }
            f352c = true;
        }
        Object obj = null;
        Field field = f351b;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e(f350a, "Could not retrieve value from Resources#mDrawableCache", e2);
            }
        }
        if (obj != null) {
            m43578a(obj);
        }
    }

    @RequiresApi(24)
    /* renamed from: d */
    private static void m43575d(@NonNull Resources resources) {
        Object obj;
        if (!f358i) {
            try {
                f357h = Resources.class.getDeclaredField("mResourcesImpl");
                f357h.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f350a, "Could not retrieve Resources#mResourcesImpl field", e);
            }
            f358i = true;
        }
        Field field = f357h;
        if (field != null) {
            Object obj2 = null;
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e(f350a, "Could not retrieve value from Resources#mResourcesImpl", e2);
                obj = null;
            }
            if (obj != null) {
                if (!f352c) {
                    try {
                        f351b = obj.getClass().getDeclaredField("mDrawableCache");
                        f351b.setAccessible(true);
                    } catch (NoSuchFieldException e3) {
                        Log.e(f350a, "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                    }
                    f352c = true;
                }
                Field field2 = f351b;
                if (field2 != null) {
                    try {
                        obj2 = field2.get(obj);
                    } catch (IllegalAccessException e4) {
                        Log.e(f350a, "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                    }
                }
                if (obj2 != null) {
                    m43578a(obj2);
                }
            }
        }
    }

    @RequiresApi(16)
    /* renamed from: a */
    private static void m43578a(@NonNull Object obj) {
        if (!f354e) {
            try {
                f353d = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                Log.e(f350a, "Could not find ThemedResourceCache class", e);
            }
            f354e = true;
        }
        Class<?> cls = f353d;
        if (cls != null) {
            if (!f356g) {
                try {
                    f355f = cls.getDeclaredField("mUnthemedEntries");
                    f355f.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e(f350a, "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e2);
                }
                f356g = true;
            }
            Field field = f355f;
            if (field != null) {
                LongSparseArray longSparseArray = null;
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e3) {
                    Log.e(f350a, "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e3);
                }
                if (longSparseArray != null) {
                    longSparseArray.clear();
                }
            }
        }
    }

    private ResourcesFlusher() {
    }
}
