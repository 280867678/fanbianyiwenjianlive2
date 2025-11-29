package cn.jpush.android.thirdpush.huawei;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.huawei.hmf.tasks.AbstractC3208c;
import com.huawei.hmf.tasks.AbstractC3209d;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.p308b.AAIDResult;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import java.util.Arrays;

/* renamed from: cn.jpush.android.thirdpush.huawei.a */
/* loaded from: classes.dex */
public class HWPushHelper {

    /* renamed from: a */
    private static boolean f7103a;

    /* renamed from: b */
    private static boolean f7104b;

    /* renamed from: e */
    public static byte m17832e(Context context) {
        return (byte) 2;
    }

    /* renamed from: a */
    public static boolean m17841a(Context context) {
        m17836b(context);
        return f7104b;
    }

    /* renamed from: b */
    public static synchronized void m17836b(Context context) {
        synchronized (HWPushHelper.class) {
            if (!f7103a) {
                if (context == null) {
                    Logger.m18398d("HWPushHelper", "context is null");
                    return;
                }
                f7104b = m17830g(context);
                StringBuilder sb = new StringBuilder();
                sb.append(f7104b ? "support " : "not support ");
                sb.append("huawei");
                Logger.m18398d("HWPushHelper", sb.toString());
                f7103a = true;
            }
        }
    }

    /* renamed from: g */
    private static boolean m17830g(Context context) {
        String str = "";
        try {
            str = Build.MANUFACTURER.toLowerCase();
        } catch (Throwable th) {
            Logger.m18387ww("HWPushHelper", "get MANUFACTURER error:" + th);
        }
        return !TextUtils.isEmpty(str) && ("huawei".equals(str) || "honor".equals(str)) && Build.VERSION.SDK_INT >= 14 && m17842a() && m17835b(context, "com.huawei.hwid") && m17829h(context);
    }

    /* renamed from: h */
    private static boolean m17829h(Context context) {
        try {
            ServiceInfo a = m17838a(context, context.getPackageName(), HmsMessageService.class);
            if (a != null) {
                Logger.m18397dd("HWPushHelper", "found service:" + a.name);
                return true;
            }
            Logger.m18387ww("HWPushHelper", "AndroidManifest.xml missing service extends huawei's PushService");
            return false;
        } catch (Throwable th) {
            Logger.m18387ww("HWPushHelper", "checkService error:" + th);
            return false;
        }
    }

    /* renamed from: a */
    private static ServiceInfo m17838a(Context context, String str, Class<? extends Service> cls) {
        PackageInfo packageInfo;
        ServiceInfo[] serviceInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            Logger.m18388w("HWPushHelper", "Action - hasComponent, invalid param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 4);
        } catch (Throwable th) {
            Logger.m18387ww("HWPushHelper", "getReceiver error:" + th);
        }
        if (!(packageInfo.services == null || packageInfo.services.length == 0)) {
            for (ServiceInfo serviceInfo : packageInfo.services) {
                try {
                    if (cls.isAssignableFrom(Class.forName(serviceInfo.name, false, cls.getClassLoader())) && serviceInfo.enabled) {
                        return serviceInfo;
                    }
                } catch (Throwable unused) {
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: c */
    public static void m17834c(Context context) {
        m17836b(context);
    }

    /* renamed from: d */
    public static String m17833d(final Context context) {
        try {
        } catch (Throwable th) {
            Logger.m18388w("HWPushHelper", "get token error:" + th.getMessage());
        }
        if (context == null) {
            Logger.m18398d("HWPushHelper", "context is null");
            return null;
        }
        HmsInstanceId.m9328a(context).m9326b().mo9425a(new AbstractC3209d<AAIDResult>() { // from class: cn.jpush.android.thirdpush.huawei.a.2
            /* renamed from: a */
            public void onSuccess(AAIDResult aVar) {
                try {
                    String a = aVar.m9323a();
                    Logger.m18391ii("HWPushHelper", "aaid:" + a);
                    if (JCoreHelper.getJCoreSDKVersionInt() < 238 || JCoreHelper.getJPushSDKVersionInt() < 366) {
                        new Thread(new C1477a(context, a)).start();
                    } else {
                        JCoreHelper.futureExecutor(context, new C1477a(context, a));
                    }
                } catch (Throwable th2) {
                    Logger.m18388w("HWPushHelper", "[onSuccess]get aaid failed:" + th2.getMessage());
                }
            }
        }).mo9426a(new AbstractC3208c() { // from class: cn.jpush.android.thirdpush.huawei.a.1
            @Override // com.huawei.hmf.tasks.AbstractC3208c
            public void onFailure(Exception exc) {
                Logger.m18387ww("HWPushHelper", "get aaid failed:" + exc.getMessage());
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HWPushHelper.java */
    /* renamed from: cn.jpush.android.thirdpush.huawei.a$a */
    /* loaded from: classes.dex */
    public static class C1477a extends JRunnable {

        /* renamed from: a */
        Context f7106a;

        /* renamed from: b */
        String f7107b;

        C1477a(Context context, String str) {
            this.f7106a = context;
            this.f7107b = str;
            this.f7109c = "TokenTask";
        }

        @Override // cn.jpush.android.thirdpush.huawei.JRunnable
        /* renamed from: a */
        public void mo17824a() {
            try {
                if (this.f7106a == null) {
                    Logger.m18398d("HWPushHelper", "context is null");
                    return;
                }
                String a = HmsInstanceId.m9328a(this.f7106a).m9327a(this.f7107b, "HCM");
                Logger.m18391ii("HWPushHelper", "token:" + a);
                if (!TextUtils.isEmpty(a)) {
                    HWPushHelper.m17839a(this.f7106a, a);
                }
            } catch (Throwable th) {
                Logger.m18387ww("HWPushHelper", "get token error:" + th.getMessage());
            }
        }
    }

    /* renamed from: f */
    public static boolean m17831f(Context context) {
        String appKey = JCoreHelper.getAppKey(context);
        if (TextUtils.isEmpty(appKey)) {
            Logger.m18391ii("HWPushHelper", "jpush appkey is empty,need not clear plugin rid");
            return false;
        }
        String str = (String) C1351Sp.get(context, Key.ThirdPush_ClearFlag());
        String md5 = HWPushManager.toMD5(appKey + JCoreHelper.getJCoreSDKVersionInt() + JCoreHelper.getJPushSDKVersionInt());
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
    public static void m17839a(Context context, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_TOKEN, str);
            bundle.putByte("platform", (byte) 2);
            HWPushManager.doAction(context, JThirdPlatFormInterface.ACTION_REGISTER_TOKEN, bundle);
        } catch (Throwable th) {
            Logger.m18388w("HWPushHelper", "sendToken error:" + th.getMessage());
        }
    }

    /* renamed from: a */
    private static boolean m17842a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui");
            Logger.m18392i("HWPushHelper", "get EMUI version is:" + str);
            if (!TextUtils.isEmpty(str)) {
                return m17837a(str.toLowerCase().replace("emotionui_", ""), "4.1") >= 0;
            }
        } catch (Throwable th) {
            Logger.m18396e("HWPushHelper", " getEMUIVersion error:" + th);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m17835b(android.content.Context r3, java.lang.String r4) {
        /*
            r0 = 0
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: Throwable -> 0x000a, NameNotFoundException -> 0x0026
            android.content.pm.PackageInfo r3 = r3.getPackageInfo(r4, r0)     // Catch: Throwable -> 0x000a, NameNotFoundException -> 0x0026
            goto L_0x0042
        L_0x000a:
            r3 = move-exception
            java.lang.String r4 = "HWPushHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "checkAppInstalled error:"
            r1.append(r2)
            java.lang.String r3 = r3.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            cn.jpush.android.helper.Logger.m18388w(r4, r3)
            goto L_0x0041
        L_0x0026:
            r3 = move-exception
            java.lang.String r4 = "HWPushHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "checkAppInstalled error:"
            r1.append(r2)
            java.lang.String r3 = r3.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            cn.jpush.android.helper.Logger.m18388w(r4, r3)
        L_0x0041:
            r3 = 0
        L_0x0042:
            if (r3 == 0) goto L_0x0045
            r0 = 1
        L_0x0045:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.thirdpush.huawei.HWPushHelper.m17835b(android.content.Context, java.lang.String):boolean");
    }

    /* renamed from: a */
    private static int m17837a(String str, String str2) {
        if (str.equals(str2)) {
            return 0;
        }
        try {
            String[] split = str.split("[._]");
            String[] split2 = str2.split("[._]");
            if (split.length > split2.length) {
                split2 = (String[]) Arrays.copyOf(split2, split.length);
            } else if (split.length < split2.length) {
                split = (String[]) Arrays.copyOf(split, split2.length);
            }
            for (int i = 0; i < split.length; i++) {
                int i2 = (((TextUtils.isEmpty(split[i]) ? 0L : Long.parseLong(split[i])) - (TextUtils.isEmpty(split2[i]) ? 0L : Long.parseLong(split2[i]))) > 0L ? 1 : (((TextUtils.isEmpty(split[i]) ? 0L : Long.parseLong(split[i])) - (TextUtils.isEmpty(split2[i]) ? 0L : Long.parseLong(split2[i]))) == 0L ? 0 : -1));
                if (i2 > 0) {
                    return 1;
                }
                if (i2 < 0) {
                    return -1;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return str.compareTo(str2);
        }
    }

    /* renamed from: a */
    public static void m17840a(Context context, RemoteMessage.C3425a aVar, String str) {
        try {
            if (aVar == null) {
                Logger.m18398d("HWPushHelper", "notification is null");
            } else if (!TextUtils.isEmpty(str)) {
                String a = aVar.m8183a();
                if (TextUtils.isEmpty(a)) {
                    Logger.m18387ww("HWPushHelper", "intentUri is null");
                    return;
                }
                Logger.m18397dd("HWPushHelper", "intentUri is :" + a);
                String dataString = Intent.parseUri(a, 0).getDataString();
                if (TextUtils.isEmpty(dataString)) {
                    Logger.m18387ww("HWPushHelper", "content is null");
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putByte("platform", (byte) 2);
                bundle.putInt(JThirdPlatFormInterface.KEY_NOTI_ID, aVar.m8182b());
                bundle.putString("data", dataString);
                HWPushManager.doAction(context, str, bundle);
            }
        } catch (Throwable th) {
            Logger.m18387ww("HWPushHelper", "doHWPushMessage error:" + th.getMessage());
        }
    }
}
