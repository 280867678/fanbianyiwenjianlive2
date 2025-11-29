package cn.jpush.android.asus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p140ac.C1315c;
import cn.jpush.android.p143c.C1350b;
import cn.jpush.android.p145e.AbstractC1359c;
import cn.jpush.android.p145e.C1358b;

/* renamed from: cn.jpush.android.asus.a */
/* loaded from: classes.dex */
public class C1337a {

    /* renamed from: c */
    private static boolean f6561c;

    /* renamed from: d */
    private static boolean f6562d;

    /* renamed from: a */
    public static final String f6559a = "asus".toLowerCase();

    /* renamed from: b */
    public static String f6560b = "";

    /* renamed from: e */
    private static String f6563e = null;

    /* renamed from: a */
    private static ActivityInfo m18555a(Context context, String str, Class<? extends BroadcastReceiver> cls) {
        PackageInfo packageInfo;
        ActivityInfo[] activityInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            Logger.m18388w("AsusPushHelper", "Action - hasComponent, invalid param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 2);
        } catch (Throwable th) {
            Logger.m18387ww("AsusPushHelper", "getReceiver error:" + th);
        }
        if (!(packageInfo.receivers == null || packageInfo.receivers.length == 0)) {
            for (ActivityInfo activityInfo : packageInfo.receivers) {
                try {
                    if (cls.isAssignableFrom(Class.forName(activityInfo.name, false, cls.getClassLoader())) && activityInfo.enabled) {
                        return activityInfo;
                    }
                } catch (Throwable unused) {
                }
            }
            return null;
        }
        Logger.m18398d("AsusPushHelper", "pkgInfo info is null");
        return null;
    }

    /* renamed from: a */
    private static boolean m18557a() {
        boolean equalsIgnoreCase = "asus".equalsIgnoreCase(Build.BRAND);
        return !equalsIgnoreCase ? "asus".equalsIgnoreCase(Build.MANUFACTURER) : equalsIgnoreCase;
    }

    /* renamed from: a */
    public static boolean m18556a(Context context) {
        m18554b(context);
        return f6561c;
    }

    /* renamed from: b */
    public static synchronized void m18554b(Context context) {
        synchronized (C1337a.class) {
            if (!f6562d) {
                if (context == null) {
                    Logger.m18387ww("AsusPushHelper", "context is null");
                    return;
                }
                if (m18547i(context) && (C1350b.m18497a(context) || m18557a())) {
                    f6561c = true;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(f6561c ? "support " : "not support ");
                sb.append(f6559a);
                Logger.m18398d("AsusPushHelper", sb.toString());
                f6562d = true;
            }
        }
    }

    /* renamed from: c */
    public static void m18553c(final Context context) {
        try {
            m18554b(context);
            if (f6561c) {
                C1350b.m18496a(context, m18551e(context), new AbstractC1359c() { // from class: cn.jpush.android.asus.a.1
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo18417a(C1358b bVar) {
                        try {
                            Logger.m18397dd("AsusPushHelper", "tokenResult:" + bVar);
                            C1315c.m18700a().m18698a(context, (byte) 6, bVar.m18416a());
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.m18388w("AsusPushHelper", "register error:" + th.getMessage());
        }
    }

    /* renamed from: d */
    public static byte m18552d(Context context) {
        return (byte) 6;
    }

    /* renamed from: e */
    public static String m18551e(Context context) {
        return !TextUtils.isEmpty(f6560b) ? f6560b : JCoreHelper.getAppKey(context);
    }

    /* renamed from: f */
    public static String m18550f(Context context) {
        return "";
    }

    /* renamed from: g */
    public static String m18549g(Context context) {
        return C1350b.m18493d(context);
    }

    /* renamed from: h */
    public static boolean m18548h(Context context) {
        Key[] keyArr;
        String str;
        String str2;
        String e = m18551e(context);
        if (TextUtils.isEmpty(e)) {
            str = "AsusPushHelper";
            str2 = f6559a + " appkey or appid is empty,need not clear plugin rid";
        } else {
            String appKey = JCoreHelper.getAppKey(context);
            if (TextUtils.isEmpty(appKey)) {
                str = "AsusPushHelper";
                str2 = "jpush appkey is empty,need not clear plugin rid";
            } else {
                String str3 = (String) C1351Sp.get(context, Key.ThirdPush_ClearFlag());
                String md5 = C1339b.toMD5(e + appKey + JCoreHelper.getJCoreSDKVersionInt() + JCoreHelper.getJPushSDKVersionInt());
                if (TextUtils.isEmpty(str3)) {
                    keyArr = new Key[]{Key.ThirdPush_ClearFlag().set(md5)};
                } else if (TextUtils.isEmpty(md5)) {
                    return true;
                } else {
                    if (TextUtils.equals(str3, md5)) {
                        return false;
                    }
                    Logger.m18398d("AsusPushHelper", "local set changed,re bind token");
                    keyArr = new Key[]{Key.ThirdPush_ClearFlag().set(md5)};
                }
                C1351Sp.set(context, keyArr);
                return true;
            }
        }
        Logger.m18391ii(str, str2);
        return false;
    }

    /* renamed from: i */
    private static boolean m18547i(Context context) {
        ActivityInfo a = m18555a(context, context.getPackageName(), AsusPushMessageReceiver.class);
        if (a != null) {
            Logger.m18398d("AsusPushHelper", "found receiver:" + a.name);
            return true;
        }
        Logger.m18387ww("AsusPushHelper", "AndroidManifest.xml missing receiver extends asus's AsusPushMessageReceiver");
        return false;
    }
}
