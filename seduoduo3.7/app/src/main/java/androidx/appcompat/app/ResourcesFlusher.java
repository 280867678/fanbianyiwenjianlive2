package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.util.Map;

/* loaded from: classes.dex */
public class ResourcesFlusher {

    /* renamed from: a */
    public static Field f337a;

    /* renamed from: b */
    public static boolean f338b;

    /* renamed from: c */
    public static Class<?> f339c;

    /* renamed from: d */
    public static boolean f340d;

    /* renamed from: e */
    public static Field f341e;

    /* renamed from: f */
    public static boolean f342f;

    /* renamed from: g */
    public static Field f343g;

    /* renamed from: h */
    public static boolean f344h;

    /* renamed from: a */
    public static void m42541a(@NonNull Resources resources) {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            if (i >= 24) {
                m42537d(resources);
            } else if (i >= 23) {
                m42538c(resources);
            } else if (i >= 21) {
                m42539b(resources);
            }
        }
    }

    /* renamed from: b */
    public static void m42539b(@NonNull Resources resources) {
        if (!f338b) {
            try {
                f337a = Resources.class.getDeclaredField("mDrawableCache");
                f337a.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f338b = true;
        }
        Field field = f337a;
        if (field != null) {
            Map map = null;
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    /* renamed from: c */
    public static void m42538c(@NonNull Resources resources) {
        if (!f338b) {
            try {
                f337a = Resources.class.getDeclaredField("mDrawableCache");
                f337a.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f338b = true;
        }
        Object obj = null;
        Field field = f337a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
            }
        }
        if (obj != null) {
            m42540a(obj);
        }
    }

    /* renamed from: d */
    public static void m42537d(@NonNull Resources resources) {
        Object obj;
        if (!f344h) {
            try {
                f343g = Resources.class.getDeclaredField("mResourcesImpl");
                f343g.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
            }
            f344h = true;
        }
        Field field = f343g;
        if (field != null) {
            Object obj2 = null;
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                obj = null;
            }
            if (obj != null) {
                if (!f338b) {
                    try {
                        f337a = obj.getClass().getDeclaredField("mDrawableCache");
                        f337a.setAccessible(true);
                    } catch (NoSuchFieldException e3) {
                        Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                    }
                    f338b = true;
                }
                Field field2 = f337a;
                if (field2 != null) {
                    try {
                        obj2 = field2.get(obj);
                    } catch (IllegalAccessException e4) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                    }
                }
                if (obj2 != null) {
                    m42540a(obj2);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m42540a(@NonNull Object obj) {
        if (!f340d) {
            try {
                f339c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e);
            }
            f340d = true;
        }
        Class<?> cls = f339c;
        if (cls != null) {
            if (!f342f) {
                try {
                    f341e = cls.getDeclaredField("mUnthemedEntries");
                    f341e.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e2);
                }
                f342f = true;
            }
            Field field = f341e;
            if (field != null) {
                LongSparseArray longSparseArray = null;
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e3) {
                    Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e3);
                }
                if (longSparseArray != null) {
                    longSparseArray.clear();
                }
            }
        }
    }
}
