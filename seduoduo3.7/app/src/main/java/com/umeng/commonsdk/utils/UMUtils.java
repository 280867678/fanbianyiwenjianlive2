package com.umeng.commonsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class UMUtils {

    /* renamed from: a */
    public static final Pattern f35001a = Pattern.compile("UTDID\">([^<]+)");

    /* renamed from: b */
    public static Object f35002b = new Object();

    /* renamed from: a */
    public static void m6329a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        try {
            synchronized (f35002b) {
                if (!(context == null || TextUtils.isEmpty(str) || str2 == null)) {
                    if (m6316i(context)) {
                        sharedPreferences = context.getApplicationContext().getSharedPreferences("umeng_common_config", 0);
                    } else {
                        String h = UMFrUtils.m7080h(context);
                        Context applicationContext = context.getApplicationContext();
                        sharedPreferences = applicationContext.getSharedPreferences(h + "_umeng_common_config", 0);
                    }
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString(str, str2).commit();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static String m6326b(Context context, String str) {
        SharedPreferences sharedPreferences;
        try {
            synchronized (f35002b) {
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (m6316i(context)) {
                        sharedPreferences = context.getApplicationContext().getSharedPreferences("umeng_common_config", 0);
                    } else {
                        String h = UMFrUtils.m7080h(context);
                        Context applicationContext = context.getApplicationContext();
                        sharedPreferences = applicationContext.getSharedPreferences(h + "_umeng_common_config", 0);
                    }
                    if (sharedPreferences == null) {
                        return null;
                    }
                    return sharedPreferences.getString(str, null);
                }
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static void m6324c(Context context, String str) {
        if (context != null && str != null) {
            try {
                m6329a(context, "appkey", str);
            } catch (Exception e) {
                if (AnalyticsConstants.f34725d) {
                    Log.e("UMUtils", "set app key e is " + e);
                }
                UMCrashManager.m7016a(context, e);
            } catch (Throwable th) {
                if (AnalyticsConstants.f34725d) {
                    Log.e("UMUtils", "set app key e is " + th);
                }
                UMCrashManager.m7016a(context, th);
            }
        }
    }

    /* renamed from: d */
    public static void m6322d(Context context, String str) {
        if (context != null && str != null) {
            try {
                m6329a(context, "channel", str);
            } catch (Exception e) {
                if (AnalyticsConstants.f34725d) {
                    Log.e("UMUtils", "set channel e is " + e);
                }
                UMCrashManager.m7016a(context, e);
            } catch (Throwable th) {
                if (AnalyticsConstants.f34725d) {
                    Log.e("UMUtils", "set channel e is " + th);
                }
                UMCrashManager.m7016a(context, th);
            }
        }
    }

    /* renamed from: e */
    public static void m6320e(Context context, String str) {
        if (context != null && str != null) {
            try {
                m6329a(context, "last_appkey", str);
            } catch (Exception e) {
                if (AnalyticsConstants.f34725d) {
                    Log.e("UMUtils", "set last app key e is " + e);
                }
                UMCrashManager.m7016a(context, e);
            } catch (Throwable th) {
                if (AnalyticsConstants.f34725d) {
                    Log.e("UMUtils", "set last app key e is " + th);
                }
                UMCrashManager.m7016a(context, th);
            }
        }
    }

    /* renamed from: f */
    public static String m6319f(Context context) {
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("UMENG_CHANNEL")) == null) {
                return null;
            }
            String obj2 = obj.toString();
            if (obj2 != null) {
                return obj2.trim();
            }
            if (!AnalyticsConstants.f34725d) {
                return null;
            }
            MLog.m6624b("MobclickAgent", "Could not read UMENG_CHANNEL meta-data from AndroidManifest.xml.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static String m6318g(Context context) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            Class<?> cls = Class.forName("com.umeng.message.MessageSharedPrefs");
            if (cls == null || (method = cls.getMethod("getInstance", Context.class)) == null || (invoke = method.invoke(cls, applicationContext)) == null || (method2 = cls.getMethod("getDeviceToken", new Class[0])) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null || !(invoke2 instanceof String)) {
                return null;
            }
            return (String) invoke2;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static String m6317h(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return m6326b(context, "last_appkey");
        } catch (Exception e) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get last app key e is " + e);
            }
            UMCrashManager.m7016a(context, e);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get last app key e is " + th);
            }
            UMCrashManager.m7016a(context, th);
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m6316i(Context context) {
        try {
            String b = UMFrUtils.m7088b(context);
            String packageName = context.getApplicationContext().getPackageName();
            if (TextUtils.isEmpty(b) || TextUtils.isEmpty(packageName)) {
                return false;
            }
            return b.equals(packageName);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static String m6325c(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return m6326b(context, "appkey");
        } catch (Exception e) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get app key e is " + e);
            }
            UMCrashManager.m7016a(context, e);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get app key e is " + th);
            }
            UMCrashManager.m7016a(context, th);
            return null;
        }
    }

    /* renamed from: d */
    public static String m6323d(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null) {
                return null;
            }
            String string = applicationInfo.metaData.getString("UMENG_APPKEY");
            if (string != null) {
                return string.trim();
            }
            if (!AnalyticsConstants.f34725d) {
                return null;
            }
            MLog.m6624b("MobclickAgent", "Could not read UMENG_APPKEY meta-data from AndroidManifest.xml.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static String m6321e(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return m6326b(context, "channel");
        } catch (Exception e) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get channel e is " + e);
            }
            UMCrashManager.m7016a(context, e);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get channel e is " + th);
            }
            UMCrashManager.m7016a(context, th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m6331a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception e) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get app version code e is " + e);
            }
            return "";
        } catch (Throwable th) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get app version code e is " + th);
            }
            return "";
        }
    }

    /* renamed from: b */
    public static String m6327b(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get app version name e is " + e);
            }
            return "";
        } catch (Throwable th) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "get app version name e is " + th);
            }
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m6330a(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() != 0) {
                    return false;
                }
            } catch (Exception e) {
                UMCrashManager.m7016a(context, e);
                return false;
            }
        } else if (context.getPackageManager().checkPermission(str, context.getPackageName()) != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static String m6328a(String str) {
        try {
            if (str == null) {
                return null;
            }
            try {
                try {
                    byte[] bytes = str.getBytes();
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.reset();
                    messageDigest.update(bytes);
                    byte[] digest = messageDigest.digest();
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i = 0; i < digest.length; i++) {
                        stringBuffer.append(String.format("%02X", Byte.valueOf(digest[i])));
                    }
                    return stringBuffer.toString();
                } catch (Exception e) {
                    if (AnalyticsConstants.f34725d) {
                        Log.e("UMUtils", "MD5 e is " + e);
                    }
                    return null;
                }
            } catch (Exception unused) {
                return str.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
            }
        } catch (Throwable th) {
            if (AnalyticsConstants.f34725d) {
                Log.e("UMUtils", "MD5 e is " + th);
            }
            return null;
        }
    }
}
