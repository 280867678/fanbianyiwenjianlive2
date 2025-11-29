package cn.jpush.android.thirdpush.xiaomi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.xiaomi.mipush.sdk.AbstractC6266g;
import com.xiaomi.mipush.sdk.C6279o;
import com.xiaomi.mipush.sdk.PushMessageReceiver;

/* renamed from: cn.jpush.android.thirdpush.xiaomi.a */
/* loaded from: classes.dex */
public class XMPushHelper {

    /* renamed from: b */
    private static boolean f7117b;

    /* renamed from: c */
    private static boolean f7118c;

    /* renamed from: a */
    public static final String f7116a = "Xiaomi".toLowerCase();

    /* renamed from: d */
    private static String f7119d = null;

    /* renamed from: e */
    private static String f7120e = null;

    /* renamed from: d */
    public static byte m17817d(Context context) {
        return (byte) 1;
    }

    /* renamed from: a */
    public static boolean m17823a(Context context) {
        m17819b(context);
        return f7117b;
    }

    /* renamed from: b */
    public static synchronized void m17819b(Context context) {
        synchronized (XMPushHelper.class) {
            if (!f7118c) {
                if (context == null) {
                    Logger.m18398d("XMPushHelper", "context is null");
                    return;
                }
                String str = Build.MANUFACTURER;
                if (!TextUtils.isEmpty(str) && TextUtils.equals(f7116a, str.toLowerCase()) && m17810k(context)) {
                    f7117b = true;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(f7117b ? "support" : "not support ");
                sb.append(f7116a);
                Logger.m18398d("XMPushHelper", sb.toString());
                f7118c = true;
            }
        }
    }

    /* renamed from: c */
    public static void m17818c(Context context) {
        m17819b(context);
        try {
            String e = m17816e(context);
            String f = m17815f(context);
            Logger.m18397dd("XMPushHelper", "xiaomiAppKey:" + e + ",xiaomiAppid:" + f);
            if (!TextUtils.isEmpty(e) && !TextUtils.isEmpty(f)) {
                AbstractC6266g.m2853a(context, f, e);
                return;
            }
            Logger.m18394ee("XMPushHelper", "xiaomi sdk appkey or appid was empty,please check your manifest config");
        } catch (Throwable th) {
            Logger.m18395e("XMPushHelper", "#unexpected - register error:", th);
        }
    }

    /* renamed from: e */
    public static String m17816e(Context context) {
        if (TextUtils.isEmpty(f7119d)) {
            m17812i(context);
        }
        return f7119d;
    }

    /* renamed from: f */
    public static String m17815f(Context context) {
        if (TextUtils.isEmpty(f7120e)) {
            m17812i(context);
        }
        return f7120e;
    }

    /* renamed from: i */
    private static void m17812i(Context context) {
        ApplicationInfo applicationInfo;
        if (context == null) {
            Logger.m18388w("XMPushHelper", "context was null");
            return;
        }
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (Throwable th) {
            Logger.m18388w("XMPushHelper", "load plugin sdk config info error:" + th);
        }
        if (applicationInfo == null) {
            Logger.m18388w("XMPushHelper", "metadata: Can not get metaData from ApplicationInfo");
            return;
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null) {
            Logger.m18398d("XMPushHelper", "NO meta data defined in manifest.");
            return;
        }
        f7119d = bundle.getString("XIAOMI_APPKEY");
        f7120e = bundle.getString("XIAOMI_APPID");
        if (!TextUtils.isEmpty(f7119d) && f7119d.length() > 3) {
            f7119d = f7119d.substring(3, f7119d.length());
            if (!TextUtils.isEmpty(f7120e) && f7120e.length() > 3) {
                f7120e = f7120e.substring(3, f7120e.length());
                Logger.m18397dd("XMPushHelper", "XIAOMI_APPKEY value:" + f7119d);
                Logger.m18397dd("XMPushHelper", "XIAOMI_APPID value:" + f7120e);
            }
            Logger.m18388w("XMPushHelper", "metadata: XIAOMI_APPID - not defined in manifest");
            f7120e = null;
            Logger.m18397dd("XMPushHelper", "XIAOMI_APPKEY value:" + f7119d);
            Logger.m18397dd("XMPushHelper", "XIAOMI_APPID value:" + f7120e);
        }
        Logger.m18388w("XMPushHelper", "metadata: XIAOMI_APPKEY - not defined in manifest");
        f7119d = null;
        if (!TextUtils.isEmpty(f7120e)) {
            f7120e = f7120e.substring(3, f7120e.length());
            Logger.m18397dd("XMPushHelper", "XIAOMI_APPKEY value:" + f7119d);
            Logger.m18397dd("XMPushHelper", "XIAOMI_APPID value:" + f7120e);
        }
        Logger.m18388w("XMPushHelper", "metadata: XIAOMI_APPID - not defined in manifest");
        f7120e = null;
        Logger.m18397dd("XMPushHelper", "XIAOMI_APPKEY value:" + f7119d);
        Logger.m18397dd("XMPushHelper", "XIAOMI_APPID value:" + f7120e);
    }

    /* renamed from: j */
    private static boolean m17811j(Context context) {
        return AbstractC6266g.m2859a(context);
    }

    /* renamed from: k */
    private static boolean m17810k(Context context) {
        try {
            if (m17811j(context)) {
                return m17809l(context);
            }
            Logger.m18397dd("XMPushHelper", "should not Use MIUIPush");
            return false;
        } catch (Throwable th) {
            Logger.m18394ee("XMPushHelper", "Please check *.jar files your project depends on, can't load class - com.xiaomi.mipush.sdk.MiPushClient \nerror:" + th);
            throw new RuntimeException("Please check *.jar files your project depends on.", th);
        }
    }

    /* renamed from: l */
    private static boolean m17809l(Context context) {
        ActivityInfo a = m17820a(context, context.getPackageName(), PushMessageReceiver.class);
        if (a != null) {
            Logger.m18398d("XMPushHelper", "found receiver:" + a.name);
            return true;
        }
        Logger.m18387ww("XMPushHelper", "AndroidManifest.xml missing receiver extends xiaomi's PushMessageReceiver");
        return false;
    }

    /* renamed from: a */
    private static ActivityInfo m17820a(Context context, String str, Class<? extends BroadcastReceiver> cls) {
        PackageInfo packageInfo;
        ActivityInfo[] activityInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            Logger.m18388w("XMPushHelper", "Action - hasComponent, invalid param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 2);
        } catch (Throwable th) {
            Logger.m18387ww("XMPushHelper", "getReceiver error:" + th);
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
        return null;
    }

    /* renamed from: g */
    public static String m17814g(Context context) {
        return AbstractC6266g.m2816o(context);
    }

    /* renamed from: h */
    public static boolean m17813h(Context context) {
        String e = m17816e(context);
        String f = m17815f(context);
        if (TextUtils.isEmpty(f) || TextUtils.isEmpty(e)) {
            Logger.m18391ii("XMPushHelper", f7116a + "appkey or appid is empty,need not clear plugin rid");
            return false;
        }
        String appKey = JCoreHelper.getAppKey(context);
        if (TextUtils.isEmpty(appKey)) {
            Logger.m18391ii("XMPushHelper", "jpush appkey is empty,need not clear plugin rid");
            return false;
        }
        String str = (String) C1351Sp.get(context, Key.ThirdPush_ClearFlag());
        String md5 = XMPushManager.toMD5(e + f + appKey + JCoreHelper.getJCoreSDKVersionInt() + JCoreHelper.getJPushSDKVersionInt());
        if (TextUtils.isEmpty(str)) {
            C1351Sp.set(context, Key.ThirdPush_ClearFlag().set(md5));
            return false;
        } else if (TextUtils.isEmpty(md5)) {
            return true;
        } else {
            if (TextUtils.equals(str, md5)) {
                return false;
            }
            C1351Sp.set(context, Key.ThirdPush_ClearFlag().set(md5));
            return true;
        }
    }

    /* renamed from: a */
    public static void m17821a(Context context, C6279o oVar, String str) {
        try {
            if (oVar == null) {
                Logger.m18398d("XMPushHelper", "miPushMessage is null");
                return;
            }
            Logger.m18398d("XMPushHelper", "MiPushMessage:" + oVar);
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                bundle.putString("data", oVar.m2771c());
                bundle.putString(JThirdPlatFormInterface.KEY_MSG_ID, oVar.m2780a());
                bundle.putInt(JThirdPlatFormInterface.KEY_NOTI_ID, oVar.m2763f());
                bundle.putByte("platform", (byte) 1);
                XMPushManager.doAction(context, str, bundle);
            }
        } catch (Throwable th) {
            Logger.m18388w("XMPushHelper", "doMiPushMessage error:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m17822a(Context context, int i) {
        Logger.m18398d("XMPushHelper", "clearNotification ,notificationID:" + i);
        AbstractC6266g.m2858a(context, i);
    }
}
