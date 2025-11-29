package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: androidx.appcompat.app.h */
/* loaded from: classes.dex */
class ResourcesFlusher {

    /* renamed from: a */
    private static final String f349a = "ResourcesFlusher";

    /* renamed from: b */
    private static Field f350b;

    /* renamed from: c */
    private static boolean f351c;

    /* renamed from: d */
    private static Class<?> f352d;

    /* renamed from: e */
    private static boolean f353e;

    /* renamed from: f */
    private static Field f354f;

    /* renamed from: g */
    private static boolean f355g;

    /* renamed from: h */
    private static Field f356h;

    /* renamed from: i */
    private static boolean f357i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m38655a(@NonNull Resources resources) {
        if (Build.VERSION.SDK_INT < 28) {
            if (Build.VERSION.SDK_INT >= 24) {
                m38651d(resources);
            } else if (Build.VERSION.SDK_INT >= 23) {
                m38652c(resources);
            } else if (Build.VERSION.SDK_INT >= 21) {
                m38653b(resources);
            }
        }
    }

    @RequiresApi(21)
    /* renamed from: b */
    private static void m38653b(@NonNull Resources resources) {
        if (!f351c) {
            try {
                f350b = Resources.class.getDeclaredField("mDrawableCache");
                f350b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f349a, "Could not retrieve Resources#mDrawableCache field", e);
            }
            f351c = true;
        }
        Field field = f350b;
        if (field != null) {
            Map map = null;
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e(f349a, "Could not retrieve value from Resources#mDrawableCache", e2);
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    @RequiresApi(23)
    /* renamed from: c */
    private static void m38652c(@NonNull Resources resources) {
        if (!f351c) {
            try {
                f350b = Resources.class.getDeclaredField("mDrawableCache");
                f350b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f349a, "Could not retrieve Resources#mDrawableCache field", e);
            }
            f351c = true;
        }
        Object obj = null;
        Field field = f350b;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e(f349a, "Could not retrieve value from Resources#mDrawableCache", e2);
            }
        }
        if (obj != null) {
            m38654a(obj);
        }
    }

    @RequiresApi(24)
    /* renamed from: d */
    private static void m38651d(@NonNull Resources resources) {
        Object obj;
        if (!f357i) {
            try {
                f356h = Resources.class.getDeclaredField("mResourcesImpl");
                f356h.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f349a, "Could not retrieve Resources#mResourcesImpl field", e);
            }
            f357i = true;
        }
        Field field = f356h;
        if (field != null) {
            Object obj2 = null;
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e(f349a, "Could not retrieve value from Resources#mResourcesImpl", e2);
                obj = null;
            }
            if (obj != null) {
                if (!f351c) {
                    try {
                        f350b = obj.getClass().getDeclaredField("mDrawableCache");
                        f350b.setAccessible(true);
                    } catch (NoSuchFieldException e3) {
                        Log.e(f349a, "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                    }
                    f351c = true;
                }
                Field field2 = f350b;
                if (field2 != null) {
                    try {
                        obj2 = field2.get(obj);
                    } catch (IllegalAccessException e4) {
                        Log.e(f349a, "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                    }
                }
                if (obj2 != null) {
                    m38654a(obj2);
                }
            }
        }
    }

    @RequiresApi(16)
    /* renamed from: a */
    private static void m38654a(@NonNull Object obj) {
        if (!f353e) {
            try {
                f352d = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                Log.e(f349a, "Could not find ThemedResourceCache class", e);
            }
            f353e = true;
        }
        Class<?> cls = f352d;
        if (cls != null) {
            if (!f355g) {
                try {
                    f354f = cls.getDeclaredField("mUnthemedEntries");
                    f354f.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e(f349a, "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e2);
                }
                f355g = true;
            }
            Field field = f354f;
            if (field != null) {
                LongSparseArray longSparseArray = null;
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e3) {
                    Log.e(f349a, "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e3);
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
