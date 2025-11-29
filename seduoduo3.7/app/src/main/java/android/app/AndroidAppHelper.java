package android.app;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.IBinder;
import de.robv.android.xposed.XSharedPreferences;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public final class AndroidAppHelper {
    public static final Class<?> CLASS_RESOURCES_KEY;
    public static final boolean HAS_IS_THEMEABLE;
    public static final boolean HAS_THEME_CONFIG_PARAMETER;

    static {
        Class<?> cls;
        if (Build.VERSION.SDK_INT < 19) {
            cls = XposedHelpers.m6087a("android.app.ActivityThread$ResourcesKey", (ClassLoader) null);
        } else {
            cls = XposedHelpers.m6087a("android.content.res.ResourcesKey", (ClassLoader) null);
        }
        CLASS_RESOURCES_KEY = cls;
        boolean z = true;
        HAS_IS_THEMEABLE = XposedHelpers.m6081b(CLASS_RESOURCES_KEY, "mIsThemeable") != null;
        if (!HAS_IS_THEMEABLE || Build.VERSION.SDK_INT < 21 || XposedHelpers.m6071c("android.app.ResourcesManager", null, "getThemeConfig", new Object[0]) == null) {
            z = false;
        }
        HAS_THEME_CONFIG_PARAMETER = z;
    }

    public static void addActiveResource(String str, float f, boolean z, Resources resources) {
        addActiveResource(str, resources);
    }

    public static Object createResourcesKey(String str, float f) {
        try {
            return HAS_IS_THEMEABLE ? XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, Float.valueOf(f), false) : XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, Float.valueOf(f));
        } catch (Throwable th) {
            XposedBridge.m6106a(th);
            return null;
        }
    }

    public static Application currentApplication() {
        return ActivityThread.currentApplication();
    }

    public static ApplicationInfo currentApplicationInfo() {
        Object b;
        ActivityThread currentActivityThread = ActivityThread.currentActivityThread();
        if (currentActivityThread == null || (b = XposedHelpers.m6076b(currentActivityThread, "mBoundApplication")) == null) {
            return null;
        }
        return (ApplicationInfo) XposedHelpers.m6076b(b, "appInfo");
    }

    public static String currentPackageName() {
        ApplicationInfo currentApplicationInfo = currentApplicationInfo();
        return currentApplicationInfo != null ? currentApplicationInfo.packageName : "android";
    }

    public static String currentProcessName() {
        String currentPackageName = ActivityThread.currentPackageName();
        return currentPackageName == null ? "android" : currentPackageName;
    }

    @Deprecated
    public static SharedPreferences getDefaultSharedPreferencesForPackage(String str) {
        return new XSharedPreferences(str);
    }

    public static Map<Object, WeakReference> getResourcesMap(ActivityThread activityThread) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return (Map) XposedHelpers.m6076b(XposedHelpers.m6076b(activityThread, "mResourcesManager"), "mResourceImpls");
        }
        if (i >= 19) {
            return (Map) XposedHelpers.m6076b(XposedHelpers.m6076b(activityThread, "mResourcesManager"), "mActiveResources");
        }
        return (Map) XposedHelpers.m6076b(activityThread, "mActiveResources");
    }

    @Deprecated
    public static SharedPreferences getSharedPreferencesForPackage(String str, String str2, int i) {
        return new XSharedPreferences(str, str2);
    }

    @Deprecated
    public static void reloadSharedPreferencesIfNeeded(SharedPreferences sharedPreferences) {
        if (sharedPreferences instanceof XSharedPreferences) {
            ((XSharedPreferences) sharedPreferences).m6111d();
        }
    }

    public static void addActiveResource(String str, Resources resources) {
        Object obj;
        ActivityThread currentActivityThread = ActivityThread.currentActivityThread();
        if (currentActivityThread != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                CompatibilityInfo compatibilityInfo = (CompatibilityInfo) XposedHelpers.m6072c(CompatibilityInfo.class, new Object[0]);
                XposedHelpers.m6090a(compatibilityInfo, "applicationScale", resources.hashCode());
                obj = createResourcesKey(str, null, null, null, 0, null, compatibilityInfo);
            } else if (i == 23) {
                obj = createResourcesKey(str, 0, null, resources.hashCode());
            } else if (i >= 19) {
                obj = createResourcesKey(str, 0, null, resources.hashCode(), null);
            } else if (i >= 17) {
                obj = createResourcesKey(str, 0, null, resources.hashCode());
            } else {
                obj = createResourcesKey(str, resources.hashCode());
            }
            if (obj == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                getResourcesMap(currentActivityThread).put(obj, new WeakReference(XposedHelpers.m6076b(resources, "mResourcesImpl")));
                return;
            }
            getResourcesMap(currentActivityThread).put(obj, new WeakReference(resources));
        }
    }

    public static Object createResourcesKey(String str, int i, Configuration configuration, float f) {
        try {
            return HAS_THEME_CONFIG_PARAMETER ? XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, Integer.valueOf(i), configuration, Float.valueOf(f), false, null) : HAS_IS_THEMEABLE ? XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, Integer.valueOf(i), configuration, Float.valueOf(f), false) : XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, Integer.valueOf(i), configuration, Float.valueOf(f));
        } catch (Throwable th) {
            XposedBridge.m6106a(th);
            return null;
        }
    }

    public static Object createResourcesKey(String str, int i, Configuration configuration, float f, IBinder iBinder) {
        try {
            return HAS_THEME_CONFIG_PARAMETER ? XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, Integer.valueOf(i), configuration, Float.valueOf(f), false, null, iBinder) : HAS_IS_THEMEABLE ? XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, Integer.valueOf(i), configuration, Float.valueOf(f), false, iBinder) : XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, Integer.valueOf(i), configuration, Float.valueOf(f), iBinder);
        } catch (Throwable th) {
            XposedBridge.m6106a(th);
            return null;
        }
    }

    public static Object createResourcesKey(String str, String[] strArr, String[] strArr2, String[] strArr3, int i, Configuration configuration, CompatibilityInfo compatibilityInfo) {
        try {
            return XposedHelpers.m6072c(CLASS_RESOURCES_KEY, str, strArr, strArr2, strArr3, Integer.valueOf(i), configuration, compatibilityInfo);
        } catch (Throwable th) {
            XposedBridge.m6106a(th);
            return null;
        }
    }
}
