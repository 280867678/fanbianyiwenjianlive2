package com.vivo.push.p424g;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.vivo.push.PushConstants;
import java.security.PublicKey;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Utility.java */
/* renamed from: com.vivo.push.g.ad */
/* loaded from: classes2.dex */
public final class C4596ad {

    /* renamed from: c */
    private static Boolean f19207c;

    /* renamed from: a */
    private static String[] f19205a = {"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};

    /* renamed from: b */
    private static String[] f19206b = {"android.permission.INTERNET", "android.permission.READ_PHONE_STATE", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WRITE_SETTINGS", "android.permission.VIBRATE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.WAKE_LOCK", "android.permission.GET_ACCOUNTS", "com.bbk.account.permission.READ_ACCOUNTINFO", "android.permission.AUTHENTICATE_ACCOUNTS", "android.permission.MOUNT_UNMOUNT_FILESYSTEMS", "android.permission.GET_TASKS"};

    /* renamed from: d */
    private static String[] f19208d = {"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};

    /* renamed from: e */
    private static String[] f19209e = {"com.vivo.push.sdk.RegistrationReceiver"};

    /* renamed from: f */
    private static String[] f19210f = new String[0];

    /* renamed from: g */
    private static Map<String, Bundle> f19211g = new ConcurrentHashMap();

    /* renamed from: a */
    public static boolean m5217a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Boolean bool = f19207c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            C4598s.m5122d("Utility", "isPushProcess context is null");
            return false;
        }
        String b = PushPackageUtils.m5112b(context);
        if (context == null || context.getPackageName() == null || !context.getPackageName().equals(b)) {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            String str = null;
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && runningAppProcesses.size() != 0) {
                Iterator<ActivityManager.RunningAppProcessInfo> it2 = runningAppProcesses.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it2.next();
                    if (next.pid == myPid) {
                        str = next.processName;
                        break;
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Boolean valueOf = Boolean.valueOf(str.contains(":pushservice"));
            f19207c = valueOf;
            return valueOf.booleanValue();
        }
        Boolean bool2 = Boolean.TRUE;
        f19207c = bool2;
        return bool2.booleanValue();
    }

    /* renamed from: b */
    public static long m5212b(Context context) {
        String b = PushPackageUtils.m5112b(context);
        if (!TextUtils.isEmpty(b)) {
            return m5215a(context, b);
        }
        C4598s.m5133a("Utility", "systemPushPkgName is null");
        return -1L;
    }

    /* renamed from: a */
    public static long m5215a(Context context, String str) {
        Object b = m5210b(context, str, "com.vivo.push.sdk_version");
        if (b == null) {
            b = m5210b(context, str, "sdk_version");
        }
        if (b != null) {
            try {
                return Long.parseLong(b.toString());
            } catch (Exception e) {
                e.printStackTrace();
                C4598s.m5132a("Utility", "getSdkVersionCode error ", e);
                return -1L;
            }
        } else {
            C4598s.m5133a("Utility", "getSdkVersionCode sdk version is null");
            return -1L;
        }
    }

    /* renamed from: b */
    public static String m5211b(Context context, String str) {
        Object b = m5210b(context, str, "com.vivo.push.app_id");
        if (b != null) {
            return b.toString();
        }
        Object b2 = m5210b(context, str, "app_id");
        return b2 != null ? b2.toString() : "";
    }

    /* renamed from: b */
    private static Object m5210b(Context context, String str, String str2) {
        Exception e;
        Object obj;
        Bundle bundle;
        Bundle bundle2 = null;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (f19211g == null || f19211g.size() <= 0 || (bundle = f19211g.get(str)) == null) {
                obj = null;
            } else {
                obj = bundle.get(str2);
            }
            if (obj != null) {
                return obj;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
                if (applicationInfo != null) {
                    bundle2 = applicationInfo.metaData;
                }
                Object obj2 = bundle2 != null ? bundle2.get(str2) : obj;
                try {
                    if (f19211g.size() > 300) {
                        return obj2;
                    }
                    f19211g.put(str, bundle2);
                    return obj2;
                } catch (Exception e2) {
                    e = e2;
                    bundle2 = obj2;
                    C4598s.m5133a("Utility", "getMetaValue::".concat(String.valueOf(e)));
                    return bundle2;
                }
            } catch (Exception e3) {
                e = e3;
                bundle2 = obj;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* renamed from: a */
    public static Object m5213a(String str, String str2) throws Exception {
        Class<?> cls = Class.forName(str);
        return cls.getField(str2).get(cls);
    }

    /* renamed from: b */
    public static String m5209b(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            e.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* renamed from: c */
    public static PublicKey m5208c(Context context) {
        Cursor query = context.getContentResolver().query(PushConstants.f19304a, null, null, null, null);
        if (query == null) {
            return null;
        }
        do {
            try {
                try {
                    if (query.moveToNext()) {
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    query.close();
                } catch (Exception unused) {
                    return null;
                }
            } catch (Throwable th) {
                try {
                    query.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        } while (!"pushkey".equals(query.getString(query.getColumnIndex("name"))));
        String string = query.getString(query.getColumnIndex("value"));
        C4598s.m5122d("Utility", "result key : ".concat(String.valueOf(string)));
        PublicKey a = RSAUtils.m5104a(string);
        try {
            query.close();
        } catch (Exception unused3) {
        }
        return a;
    }

    /* renamed from: a */
    public static void m5216a(Context context, Intent intent) {
        String b = PushPackageUtils.m5112b(context);
        String stringExtra = intent.getStringExtra("client_pkgname");
        if (TextUtils.isEmpty(b)) {
            C4598s.m5133a("Utility", "illegality abe adapter : push pkg is null");
        } else if (TextUtils.isEmpty(stringExtra)) {
            C4598s.m5133a("Utility", "illegality abe adapter : src pkg is null");
        } else if (b.equals(context.getPackageName())) {
            C4598s.m5133a("Utility", "illegality abe adapter : abe is not pushservice");
        } else if (!b.equals(stringExtra)) {
            C4598s.m5122d("Utility", "proxy to core : intent pkg : " + intent.getPackage() + " ; src pkg : " + stringExtra + " ; push pkg : " + b);
            intent.setPackage(b);
            intent.setClassName(b, "com.vivo.push.sdk.service.PushService");
            context.startService(intent);
        } else {
            C4598s.m5133a("Utility", "illegality abe adapter : pushPkg = " + b + " ; srcPkg = " + stringExtra);
        }
    }

    /* renamed from: d */
    public static boolean m5207d(Context context) {
        Cursor cursor = null;
        try {
            try {
                try {
                } catch (Exception e) {
                    C4598s.m5132a("Utility", "isSupport", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            } catch (Exception e2) {
                C4598s.m5132a("Utility", "close", e2);
            }
            if (context == null) {
                C4598s.m5133a("Utility", "context is null");
                return false;
            }
            String packageName = context.getPackageName();
            cursor = context.getContentResolver().query(PushConstants.f19305b, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"800", packageName, String.valueOf(context.getPackageManager().getPackageInfo(packageName, 0).versionCode)}, null);
            if (cursor == null) {
                C4598s.m5133a("Utility", "cursor is null");
                return false;
            } else if (!cursor.moveToFirst() || (cursor.getInt(cursor.getColumnIndex("permission")) & 1) == 0) {
                if (cursor != null) {
                    cursor.close();
                }
                return false;
            } else {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception e3) {
                        C4598s.m5132a("Utility", "close", e3);
                    }
                }
                return true;
            }
        } finally {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception e4) {
                    C4598s.m5132a("Utility", "close", e4);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m5214a(Context context, String str, String str2) {
        Cursor cursor = null;
        try {
            try {
                try {
                } catch (Exception e) {
                    C4598s.m5132a("Utility", "isOverdue", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            } catch (Exception e2) {
                C4598s.m5132a("Utility", "close", e2);
            }
            if (context == null) {
                C4598s.m5133a("Utility", "context is null");
                return false;
            }
            cursor = context.getContentResolver().query(PushConstants.f19306c, null, "appPkgName = ? and regId = ? sdkVersion = ? ", new String[]{str, str2, "800"}, null);
            if (cursor == null) {
                C4598s.m5133a("Utility", "cursor is null");
                return false;
            } else if (cursor.moveToFirst()) {
                boolean parseBoolean = Boolean.parseBoolean(cursor.getString(cursor.getColumnIndex("clientState")));
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception e3) {
                        C4598s.m5132a("Utility", "close", e3);
                    }
                }
                return parseBoolean;
            } else {
                if (cursor != null) {
                    cursor.close();
                }
                return false;
            }
        } finally {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception e4) {
                    C4598s.m5132a("Utility", "close", e4);
                }
            }
        }
    }
}
