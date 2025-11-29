package cn.jiguang.p090aw;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p089av.C0984c;
import cn.jiguang.p125o.AbstractC1230c;
import cn.jiguang.p125o.C1232d;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.service.DActivity;
import cn.jpush.android.service.DaemonService;
import cn.jpush.android.service.DownloadProvider;
import java.util.List;

/* renamed from: cn.jiguang.aw.a */
/* loaded from: classes.dex */
public class C0986a {

    /* renamed from: a */
    private static Boolean f5434a;

    /* renamed from: b */
    private static Boolean f5435b;

    /* renamed from: c */
    private static final String f5436c = "Xiaomi".toLowerCase();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C0984c m20644a(Context context, PackageManager packageManager, String str, String str2) {
        StringBuilder sb;
        String str3;
        String str4;
        if (packageManager != null && !TextUtils.isEmpty(str)) {
            try {
                int checkPermission = packageManager.checkPermission(str + JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX, str);
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
                if (!(applicationInfo == null || applicationInfo.metaData == null)) {
                    String b = C1232d.m19111b(context);
                    Intent intent = new Intent();
                    intent.setClassName(str, "cn.jpush.android.service.PushService");
                    boolean z = false;
                    List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                    if (!(queryIntentServices == null || queryIntentServices.size() == 0)) {
                        z = true;
                    }
                    if (checkPermission == 0 && z && !TextUtils.isEmpty(b) && b.length() == 24) {
                        C0984c cVar = new C0984c(str, str2, applicationInfo.targetSdkVersion);
                        ComponentInfo a = C1232d.m19124a(context, str, (Class<?>) DownloadProvider.class);
                        if (a instanceof ProviderInfo) {
                            ProviderInfo providerInfo = (ProviderInfo) a;
                            if (providerInfo.exported && providerInfo.enabled && providerInfo.authority != null) {
                                if (TextUtils.equals(str + ".DownloadProvider", providerInfo.authority)) {
                                    cVar.f5422d = providerInfo.authority;
                                }
                            }
                        }
                        return cVar;
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                str3 = "JWakeComponentHelper";
                sb = new StringBuilder();
                sb.append("checkWhetherToStart exception:");
                str4 = e.toString();
                sb.append(str4);
                C0972a.m20675e(str3, sb.toString());
                return null;
            } catch (Throwable th) {
                str3 = "JWakeComponentHelper";
                sb = new StringBuilder();
                sb.append("checkWhetherToStart throwable:");
                str4 = th.getMessage();
                sb.append(str4);
                C0972a.m20675e(str3, sb.toString());
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m20641a(Context context, boolean z) {
        m20639a(context, z, "cn.jpush.android.intent.DaemonService", DaemonService.class);
        m20637b(context, z, DownloadProvider.class);
        if (m20638b(context)) {
            m20640a(context, z, DActivity.class);
            try {
                m20640a(context, z, Class.forName("cn.jpush.android.service.BActivity", false, context.getClassLoader()));
            } catch (Throwable unused) {
                C0972a.m20678b("JWakeComponentHelper", "can't find BActivity");
            }
        }
    }

    /* renamed from: a */
    private static void m20640a(Context context, boolean z, Class cls) {
        try {
            if (context == null) {
                C0972a.m20674f("JWakeComponentHelper", "context is null, give up setComponentEnabled");
                return;
            }
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            if (packageManager == null) {
                C0972a.m20674f("JWakeComponentHelper", "PackageManager is null, give up setComponentEnabled");
                return;
            }
            int i = z ? 1 : 2;
            ComponentName componentName = new ComponentName(context, cls);
            if (packageManager.getComponentEnabledSetting(componentName) == i) {
                C0972a.m20678b("JWakeComponentHelper", componentName.getClassName() + " enabled is :" + z + ", no need repeat set.");
                return;
            }
            C0972a.m20678b("JWakeComponentHelper", componentName + " setActivityEnabledSetting newState: " + i);
            packageManager.setComponentEnabledSetting(componentName, i, 1);
        } catch (Throwable th) {
            C0972a.m20675e("JWakeComponentHelper", "setActivityEnabled throwable:" + th.getMessage());
        }
    }

    /* renamed from: a */
    private static void m20639a(Context context, boolean z, String str, Class cls) {
        ServiceInfo serviceInfo;
        try {
            if (context == null) {
                C0972a.m20674f("JWakeComponentHelper", "context is null, give up setComponentEnabled");
                return;
            }
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            if (packageManager == null) {
                C0972a.m20674f("JWakeComponentHelper", "PackageManager is null, give up setComponentEnabled");
                return;
            }
            String packageName = context.getPackageName();
            int i = z ? 1 : 2;
            Intent intent = new Intent();
            intent.setPackage(packageName);
            intent.setAction(str);
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 512);
            if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                C0972a.m20675e("JWakeComponentHelper", "cant't find DaemonService");
                return;
            }
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (!(resolveInfo == null || (serviceInfo = resolveInfo.serviceInfo) == null)) {
                    String str2 = serviceInfo.name;
                    if (TextUtils.isEmpty(str2)) {
                        continue;
                    } else {
                        try {
                            Class<?> cls2 = Class.forName(str2);
                            if (cls2 != null) {
                                if (cls.isAssignableFrom(cls2)) {
                                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                                    C0972a.m20678b("JWakeComponentHelper", componentName + " setComponentEnabledSetting newState: " + i);
                                    if (packageManager.getComponentEnabledSetting(componentName) == i) {
                                        C0972a.m20678b("JWakeComponentHelper", "DaemonService  enabled is :" + z + ", no need repeat set.");
                                        return;
                                    }
                                    packageManager.setComponentEnabledSetting(componentName, i, 1);
                                } else {
                                    C0972a.m20674f("JWakeComponentHelper", "give up setting, as " + str2 + " is not extend from: " + cls.getName());
                                }
                            }
                        } catch (ClassNotFoundException unused) {
                            C0972a.m20675e("JWakeComponentHelper", "cant't find service class:" + str2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C0972a.m20675e("JWakeComponentHelper", "setServiceEnabled throwable:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public static boolean m20645a(Context context) {
        Boolean bool = f5435b;
        if (bool != null) {
            return bool.booleanValue();
        }
        f5435b = Boolean.valueOf(m20636c(context));
        return f5435b.booleanValue();
    }

    /* renamed from: a */
    private static boolean m20643a(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent(str);
            intent.addCategory(context.getPackageName());
            return !packageManager.queryIntentActivities(intent, 0).isEmpty();
        } catch (Throwable th) {
            C0972a.m20674f("JWakeComponentHelper", "hasActivityIntentFilter error:" + th.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m20642a(Context context, String str, Intent intent, boolean z) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            intent.setPackage(str);
            if (!z) {
                intent.setAction("cn.jpush.android.intent.DActivity");
                intent.addCategory(str);
            }
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
            if (resolveActivity == null) {
                C0972a.m20675e("JWakeComponentHelper", "getDActivity resolveInfo was null from:" + intent);
                return false;
            }
            C0972a.m20678b("JWakeComponentHelper", "target actvity name:" + resolveActivity.activityInfo.name + ", theme:" + resolveActivity.activityInfo.theme + ",exported:" + resolveActivity.activityInfo.exported);
            if (resolveActivity.activityInfo.exported && resolveActivity.activityInfo.enabled) {
                if (!z && !"jpush.custom".equals(resolveActivity.activityInfo.taskAffinity)) {
                    C0972a.m20675e("JWakeComponentHelper", "activity taskAffinity must be jpush.custom");
                    return false;
                } else if (resolveActivity.activityInfo.theme != 16973840) {
                    C0972a.m20675e("JWakeComponentHelper", resolveActivity.activityInfo.name + "activity theme must config as @android:style/Theme.Translucent.NoTitleBar");
                    return false;
                } else {
                    C0972a.m20678b("JWakeComponentHelper", "dIntent:" + intent);
                    return true;
                }
            }
            C0972a.m20675e("JWakeComponentHelper", "activity muse be exported and enabled");
            return false;
        } catch (Throwable th) {
            C0972a.m20675e("JWakeComponentHelper", "get deeplink activity error#" + th);
            return false;
        }
    }

    /* renamed from: b */
    private static void m20637b(Context context, boolean z, Class cls) {
        try {
            if (context == null) {
                C0972a.m20674f("JWakeComponentHelper", "context is null, give up setComponentEnabled");
                return;
            }
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            if (packageManager == null) {
                C0972a.m20674f("JWakeComponentHelper", "PackageManager is null, give up setComponentEnabled");
                return;
            }
            int i = z ? 1 : 2;
            ComponentName componentName = new ComponentName(context, cls);
            if (packageManager.getComponentEnabledSetting(componentName) == i) {
                C0972a.m20678b("JWakeComponentHelper", componentName.getClassName() + " enabled is :" + z + ", no need repeat set.");
                return;
            }
            C0972a.m20678b("JWakeComponentHelper", componentName + " setDownloadProviderEnabledSetting newState: " + i);
            packageManager.setComponentEnabledSetting(componentName, i, 1);
        } catch (Throwable th) {
            C0972a.m20675e("JWakeComponentHelper", "setContentProviderEnabled throwable:" + th.getMessage());
        }
    }

    /* renamed from: b */
    public static boolean m20638b(Context context) {
        Boolean bool = f5434a;
        if (bool != null) {
            return bool.booleanValue();
        }
        f5434a = Boolean.valueOf(m20643a(context, "cn.jpush.android.intent.DActivity"));
        return f5434a.booleanValue();
    }

    /* renamed from: c */
    private static boolean m20636c(Context context) {
        try {
            String str = AbstractC1230c.C1231a.f6271b;
            if (!TextUtils.isEmpty(str)) {
                return TextUtils.equals(f5436c, str.toLowerCase());
            }
            return false;
        } catch (Throwable th) {
            C0972a.m20674f("JWakeComponentHelper", "get MANUFACTURER failed - error:" + th);
            return false;
        }
    }
}
