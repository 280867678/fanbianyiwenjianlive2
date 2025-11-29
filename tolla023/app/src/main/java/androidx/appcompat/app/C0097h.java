package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: androidx.appcompat.app.h */
/* loaded from: classes.dex */
class C0097h {

    /* renamed from: a */
    private static Field f341a;

    /* renamed from: b */
    private static boolean f342b;

    /* renamed from: c */
    private static Class<?> f343c;

    /* renamed from: d */
    private static boolean f344d;

    /* renamed from: e */
    private static Field f345e;

    /* renamed from: f */
    private static boolean f346f;

    /* renamed from: g */
    private static Field f347g;

    /* renamed from: h */
    private static boolean f348h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m27322a(Resources resources) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        if (i >= 24) {
            m27319d(resources);
        } else if (i >= 23) {
            m27320c(resources);
        } else if (i < 21) {
        } else {
            m27321b(resources);
        }
    }

    /* renamed from: b */
    private static void m27321b(Resources resources) {
        if (!f342b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f341a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f342b = true;
        }
        Field field = f341a;
        if (field != null) {
            Map map = null;
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
            }
            if (map == null) {
                return;
            }
            map.clear();
        }
    }

    /* renamed from: c */
    private static void m27320c(Resources resources) {
        if (!f342b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f341a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f342b = true;
        }
        Object obj = null;
        Field field = f341a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
            }
        }
        if (obj == null) {
            return;
        }
        m27318e(obj);
    }

    /* renamed from: d */
    private static void m27319d(Resources resources) {
        Object obj;
        if (!f348h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f347g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
            }
            f348h = true;
        }
        Field field = f347g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e2) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f342b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f341a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
            }
            f342b = true;
        }
        Field field2 = f341a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e4) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
            }
        }
        if (obj2 == null) {
            return;
        }
        m27318e(obj2);
    }

    /* renamed from: e */
    private static void m27318e(Object obj) {
        if (!f344d) {
            try {
                f343c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e);
            }
            f344d = true;
        }
        Class<?> cls = f343c;
        if (cls == null) {
            return;
        }
        if (!f346f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f345e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e2);
            }
            f346f = true;
        }
        Field field = f345e;
        if (field == null) {
            return;
        }
        LongSparseArray longSparseArray = null;
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e3) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e3);
        }
        if (longSparseArray == null) {
            return;
        }
        longSparseArray.clear();
    }
}
