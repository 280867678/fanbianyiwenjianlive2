package android.support.p036v7.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: android.support.v7.app.h */
/* loaded from: classes.dex */
class ResourcesFlusher {

    /* renamed from: a */
    private static Field f2870a;

    /* renamed from: b */
    private static boolean f2871b;

    /* renamed from: c */
    private static Class f2872c;

    /* renamed from: d */
    private static boolean f2873d;

    /* renamed from: e */
    private static Field f2874e;

    /* renamed from: f */
    private static boolean f2875f;

    /* renamed from: g */
    private static Field f2876g;

    /* renamed from: h */
    private static boolean f2877h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m23244a(Resources resources) {
        if (Build.VERSION.SDK_INT < 28) {
            if (Build.VERSION.SDK_INT >= 24) {
                m23240d(resources);
            } else if (Build.VERSION.SDK_INT >= 23) {
                m23241c(resources);
            } else if (Build.VERSION.SDK_INT >= 21) {
                m23242b(resources);
            }
        }
    }

    /* renamed from: b */
    private static void m23242b(Resources resources) {
        if (!f2871b) {
            try {
                f2870a = Resources.class.getDeclaredField("mDrawableCache");
                f2870a.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f2871b = true;
        }
        Field field = f2870a;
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
    private static void m23241c(Resources resources) {
        if (!f2871b) {
            try {
                f2870a = Resources.class.getDeclaredField("mDrawableCache");
                f2870a.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f2871b = true;
        }
        Object obj = null;
        Field field = f2870a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
            }
        }
        if (obj != null) {
            m23243a(obj);
        }
    }

    /* renamed from: d */
    private static void m23240d(Resources resources) {
        Object obj;
        if (!f2877h) {
            try {
                f2876g = Resources.class.getDeclaredField("mResourcesImpl");
                f2876g.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
            }
            f2877h = true;
        }
        Field field = f2876g;
        if (field != null) {
            Object obj2 = null;
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                obj = null;
            }
            if (obj != null) {
                if (!f2871b) {
                    try {
                        f2870a = obj.getClass().getDeclaredField("mDrawableCache");
                        f2870a.setAccessible(true);
                    } catch (NoSuchFieldException e3) {
                        Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                    }
                    f2871b = true;
                }
                Field field2 = f2870a;
                if (field2 != null) {
                    try {
                        obj2 = field2.get(obj);
                    } catch (IllegalAccessException e4) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                    }
                }
                if (obj2 != null) {
                    m23243a(obj2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m23243a(Object obj) {
        if (!f2873d) {
            try {
                f2872c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e);
            }
            f2873d = true;
        }
        Class cls = f2872c;
        if (cls != null) {
            if (!f2875f) {
                try {
                    f2874e = cls.getDeclaredField("mUnthemedEntries");
                    f2874e.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e2);
                }
                f2875f = true;
            }
            Field field = f2874e;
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
