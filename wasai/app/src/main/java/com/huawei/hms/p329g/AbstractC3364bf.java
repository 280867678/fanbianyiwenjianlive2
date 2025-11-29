package com.huawei.hms.p329g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.huawei.hms.g.bf */
/* loaded from: classes.dex */
public abstract class AbstractC3364bf {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.hms.g.bf$a */
    /* loaded from: classes.dex */
    public static class C3365a extends Exception {
        C3365a(String str) {
            super(str);
        }
    }

    /* renamed from: a */
    private static Object m8583a(Class cls, String str, Class[] clsArr, Object[] objArr) {
        String str2;
        String str3;
        if (cls != null) {
            if (clsArr == null) {
                if (objArr != null) {
                    throw new C3365a("paramsType is null, but params is not null");
                }
            } else if (objArr == null) {
                throw new C3365a("paramsType or params should be same");
            } else if (clsArr.length != objArr.length) {
                throw new C3365a("paramsType len:" + clsArr.length + " should equal params.len:" + objArr.length);
            }
            try {
            } catch (NoSuchMethodException unused) {
                C3385g.m8413c("hmsSdk", "invokeStaticFun(): cls.getMethod(),No Such Method !");
            }
            try {
                return cls.getMethod(str, clsArr).invoke(null, objArr);
            } catch (IllegalAccessException unused2) {
                str2 = "hmsSdk";
                str3 = "invokeStaticFun(): method invoke Exception!";
                C3385g.m8413c(str2, str3);
                return null;
            } catch (IllegalArgumentException unused3) {
                str2 = "hmsSdk";
                str3 = "invokeStaticFun(): Illegal Argument!";
                C3385g.m8413c(str2, str3);
                return null;
            } catch (InvocationTargetException unused4) {
                str2 = "hmsSdk";
                str3 = "invokeStaticFun(): Invocation Target Exception!";
                C3385g.m8413c(str2, str3);
                return null;
            }
        } else {
            throw new C3365a("class is null in invokeStaticFun");
        }
    }

    /* renamed from: a */
    private static Object m8580a(String str, String str2, Class[] clsArr, Object[] objArr) {
        String str3;
        String str4;
        try {
            return m8583a(Class.forName(str), str2, clsArr, objArr);
        } catch (C3365a unused) {
            str4 = "hmsSdk";
            str3 = "invokeStaticFun(): Static function call Exception ";
            C3385g.m8413c(str4, str3);
            return null;
        } catch (ClassNotFoundException unused2) {
            str4 = "hmsSdk";
            str3 = "invokeStaticFun() Not found class!";
            C3385g.m8413c(str4, str3);
            return null;
        }
    }

    /* renamed from: a */
    public static String m8582a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        String a = m8581a("android.os.SystemProperties", str, str2);
        return TextUtils.isEmpty(a) ? m8581a("com.huawei.android.os.SystemPropertiesEx", str, str2) : a;
    }

    /* renamed from: a */
    private static String m8581a(String str, String str2, String str3) {
        Object a = m8580a(str, "get", new Class[]{String.class, String.class}, new Object[]{str2, str3});
        return a != null ? (String) a : str3;
    }

    /* renamed from: b */
    public static String m8579b() {
        return C3338ak.m8582a("ro.build.version.emui", "");
    }

    /* renamed from: c */
    public static String m8578c() {
        String a = m8581a("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id", "");
        C3385g.m8415b("hmsSdk", "SystemPropertiesEx: get rom_ver: " + a);
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String str = Build.DISPLAY;
        C3385g.m8415b("hmsSdk", "SystemProperties: get rom_ver: " + str);
        return str;
    }

    /* renamed from: d */
    public static String m8577d(Context context) {
        return context == null ? "" : context.getPackageName();
    }

    /* renamed from: e */
    public static String m8576e(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(m8577d(context), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            C3385g.m8413c("hmsSdk", "getVersion(): The package name is not correct!");
            return "";
        }
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: f */
    public static String m8575f(Context context) {
        return context == null ? "" : Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    /* renamed from: g */
    public static String m8574g(Context context) {
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("CHANNEL")) == null) {
                return "Unknown";
            }
            String obj2 = obj.toString();
            if (obj2.length() > 256) {
                obj2 = "Unknown";
            }
            return obj2;
        } catch (PackageManager.NameNotFoundException unused) {
            C3385g.m8413c("hmsSdk", "getChannel(): The packageName is not correct!");
            return "Unknown";
        }
    }
}
