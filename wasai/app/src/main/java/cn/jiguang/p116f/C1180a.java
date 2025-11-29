package cn.jiguang.p116f;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.Toast;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import cn.jiguang.p119i.C1199a;
import cn.jpush.android.service.PushReceiver;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import javax.security.auth.x500.X500Principal;
import org.slf4j.Marker;

/* renamed from: cn.jiguang.f.a */
/* loaded from: classes.dex */
public class C1180a {

    /* renamed from: a */
    private static String f6116a = null;

    /* renamed from: b */
    private static String f6117b = "";

    /* renamed from: c */
    private static int f6118c;

    /* renamed from: a */
    public static ComponentInfo m19499a(Context context, String str, Class<?> cls) {
        ComponentInfo[] componentInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            C1037c.m20337g("AndroidUtil", "Action - hasComponent, invalide param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            int i = Service.class.isAssignableFrom(cls) ? 4 : BroadcastReceiver.class.isAssignableFrom(cls) ? 2 : Activity.class.isAssignableFrom(cls) ? 1 : ContentProvider.class.isAssignableFrom(cls) ? 8 : 0;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, i);
            if (i == 4) {
                componentInfoArr = packageInfo.services;
            } else if (i != 8) {
                switch (i) {
                    case 1:
                        componentInfoArr = packageInfo.activities;
                        break;
                    case 2:
                        componentInfoArr = packageInfo.receivers;
                        break;
                    default:
                        componentInfoArr = null;
                        break;
                }
            } else {
                componentInfoArr = packageInfo.providers;
            }
        } catch (Throwable th) {
            C1037c.m20336h("AndroidUtil", "hasComponent error:" + th);
        }
        if (componentInfoArr == null) {
            return null;
        }
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (cls.isAssignableFrom(Class.forName(componentInfo.name, false, cls.getClassLoader()))) {
                return componentInfo;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static ProviderInfo m19498a(Context context, String str, String str2) {
        ProviderInfo[] providerInfoArr;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 8);
                if (!(packageInfo.providers == null || packageInfo.providers.length == 0)) {
                    for (ProviderInfo providerInfo : packageInfo.providers) {
                        if (str2.equals(providerInfo.authority)) {
                            return providerInfo;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
        cn.jiguang.p116f.C1180a.f6116a = r1.processName;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m19505a(android.content.Context r3) {
        /*
            java.lang.String r0 = cn.jiguang.p116f.C1180a.f6116a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x000b
            java.lang.String r3 = cn.jiguang.p116f.C1180a.f6116a
            return r3
        L_0x000b:
            android.content.Context r3 = cn.jiguang.internal.JConstants.getAppContext(r3)     // Catch: Throwable -> 0x003e
            r0 = 0
            if (r3 == 0) goto L_0x001b
            java.lang.String r0 = "activity"
            java.lang.Object r3 = r3.getSystemService(r0)     // Catch: Throwable -> 0x003e
            r0 = r3
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: Throwable -> 0x003e
        L_0x001b:
            if (r0 == 0) goto L_0x0059
            int r3 = android.os.Process.myPid()     // Catch: Throwable -> 0x003e
            java.util.List r0 = r0.getRunningAppProcesses()     // Catch: Throwable -> 0x003e
            java.util.Iterator r0 = r0.iterator()     // Catch: Throwable -> 0x003e
        L_0x0029:
            boolean r1 = r0.hasNext()     // Catch: Throwable -> 0x003e
            if (r1 == 0) goto L_0x0059
            java.lang.Object r1 = r0.next()     // Catch: Throwable -> 0x003e
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: Throwable -> 0x003e
            int r2 = r1.pid     // Catch: Throwable -> 0x003e
            if (r2 != r3) goto L_0x0029
            java.lang.String r3 = r1.processName     // Catch: Throwable -> 0x003e
            cn.jiguang.p116f.C1180a.f6116a = r3     // Catch: Throwable -> 0x003e
            goto L_0x0059
        L_0x003e:
            r3 = move-exception
            java.lang.String r0 = "AndroidUtil"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "#unexcepted - getCurProcessName failed:"
            r1.append(r2)
            java.lang.String r3 = r3.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            cn.jiguang.p097bc.C1037c.m20336h(r0, r3)
        L_0x0059:
            java.lang.String r3 = cn.jiguang.p116f.C1180a.f6116a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p116f.C1180a.m19505a(android.content.Context):java.lang.String");
    }

    /* renamed from: a */
    public static String m19501a(Context context, String str) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), str), 128).processName;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static List<String> m19503a(Context context, Intent intent, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            PackageManager packageManager = context.getPackageManager();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (resolveInfo.serviceInfo != null) {
                    String str2 = resolveInfo.serviceInfo.name;
                    if (!TextUtils.isEmpty(str2)) {
                        boolean z = true;
                        if (!TextUtils.isEmpty(str) && packageManager.checkPermission(str, resolveInfo.activityInfo.packageName) != 0) {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m19497a(Context context, List<String> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!m19487c(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m19504a(Context context, Intent intent) {
        try {
            context.sendBroadcast(intent);
        } catch (Throwable unused) {
            m19494b(context, intent);
        }
    }

    /* renamed from: a */
    public static void m19500a(Context context, String str, int i) {
        int i2;
        Notification notification;
        if (!m19480g(context)) {
            C1037c.m20344c("AndroidUtil", "not debuggable");
        } else if (!m19502a(context, PushReceiver.class)) {
            m19485d(context, str);
        } else {
            C1037c.m20344c("AndroidUtil", "action:showPermanentNotification");
            Intent intent = new Intent(context, PushReceiver.class);
            intent.setAction("noti_open_proxy");
            intent.addCategory(context.getPackageName());
            intent.putExtra("debug_notification", true);
            intent.putExtra("toastText", str);
            intent.putExtra("type", i);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 134217728);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            try {
                i2 = context.getPackageManager().getApplicationInfo(context.getApplicationContext().getPackageName(), 0).icon;
            } catch (Throwable th) {
                C1037c.m20341d("AndroidUtil", "failed to get application info and icon.", th);
                i2 = 17301586;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (Build.VERSION.SDK_INT >= 11) {
                Notification.Builder when = new Notification.Builder(context.getApplicationContext()).setContentTitle("Jiguang提示：包名和AppKey不匹配").setContentText("请到 Portal 上获取您的包名和AppKey并更新AndroidManifest相应字段").setContentIntent(broadcast).setSmallIcon(i2).setTicker(str).setWhen(currentTimeMillis);
                if (Build.VERSION.SDK_INT >= 26) {
                    if (notificationManager.getNotificationChannel("JPush_Notification") == null) {
                        notificationManager.createNotificationChannel(new NotificationChannel("JPush_Notification", "JPush_Notification", 3));
                    }
                    when.setChannelId("JPush_Notification");
                }
                notification = when.getNotification();
                notification.flags = 34;
            } else {
                Notification notification2 = new Notification(i2, str, currentTimeMillis);
                notification2.flags = 34;
                try {
                    C1188f.m19426a(notification2, "setLatestEventInfo", new Object[]{context, "Jiguang提示：包名和AppKey不匹配", "请到 Portal 上获取您的包名和AppKey并更新AndroidManifest相应字段", broadcast}, new Class[]{Context.class, CharSequence.class, CharSequence.class, PendingIntent.class});
                } catch (Exception unused) {
                }
                notification = notification2;
            }
            f6118c = 10000;
            notificationManager.notify(f6118c, notification);
        }
    }

    /* renamed from: a */
    public static boolean m19506a() {
        boolean z;
        try {
            z = Environment.getExternalStorageState().equals("mounted");
        } catch (Throwable th) {
            C1037c.m20337g("AndroidUtil", "isSdcardExist exception: " + th);
            z = false;
        }
        if (!z) {
            C1037c.m20344c("AndroidUtil", "SDCard is not mounted");
        }
        return z;
    }

    /* renamed from: a */
    public static boolean m19502a(Context context, Class<?> cls) {
        boolean z;
        try {
            z = !context.getPackageManager().queryBroadcastReceivers(new Intent(context, cls), 0).isEmpty();
        } catch (Throwable unused) {
        }
        if (z) {
            return z;
        }
        try {
            return m19499a(context, context.getPackageName(), cls) != null;
        } catch (Throwable unused2) {
            return z;
        }
    }

    /* renamed from: b */
    public static ProviderInfo m19491b(Context context, String str, Class<? extends ContentProvider> cls) {
        try {
            return context.getPackageManager().getProviderInfo(new ComponentName(str, cls.getName()), 65536);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m19496b() {
        /*
            java.io.File r0 = android.os.Environment.getExternalStorageDirectory()     // Catch: ArrayIndexOutOfBoundsException -> 0x0009, Exception -> 0x000d
            java.lang.String r0 = r0.getPath()     // Catch: ArrayIndexOutOfBoundsException -> 0x0009, Exception -> 0x000d
            goto L_0x000e
        L_0x0009:
            r0 = move-exception
            r0.printStackTrace()
        L_0x000d:
            r0 = 0
        L_0x000e:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x0025
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "/data/"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p116f.C1180a.m19496b():java.lang.String");
    }

    /* renamed from: b */
    public static String m19495b(Context context) {
        if (!TextUtils.isEmpty(f6117b)) {
            return f6117b;
        }
        f6117b = context.getPackageName();
        return f6117b;
    }

    /* renamed from: b */
    public static String m19492b(Context context, String str) {
        try {
            return context.getPackageManager().getReceiverInfo(new ComponentName(context.getPackageName(), str), 128).processName;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m19490b(Context context, String str, String str2) {
        try {
            return (String) C1188f.m19428a(context.getClassLoader().loadClass("android.os.SystemProperties"), "get", new Object[]{str, str2}, new Class[]{String.class, String.class});
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static List<String> m19493b(Context context, Intent intent, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            PackageManager packageManager = context.getPackageManager();
            for (ResolveInfo resolveInfo : queryBroadcastReceivers) {
                if (resolveInfo.activityInfo != null) {
                    String str2 = resolveInfo.activityInfo.name;
                    if (!TextUtils.isEmpty(str2)) {
                        boolean z = true;
                        if (!TextUtils.isEmpty(str) && packageManager.checkPermission(str, resolveInfo.activityInfo.packageName) != 0) {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* renamed from: b */
    public static void m19494b(Context context, Intent intent) {
        try {
            List<String> b = m19493b(context, intent, (String) null);
            if (b == null || b.isEmpty()) {
                C1037c.m20336h("AndroidUtil", "sendBroadcast failed again: receiver not found, action:" + intent.getAction());
                return;
            }
            for (String str : b) {
                try {
                    Intent intent2 = (Intent) intent.clone();
                    intent2.setComponent(new ComponentName(context.getPackageName(), str));
                    context.sendBroadcast(intent2);
                } catch (Exception e) {
                    C1037c.m20336h("AndroidUtil", "sendBroadcast failed again:" + e.getMessage() + ", action:" + intent.getAction());
                }
            }
        } catch (Throwable th) {
            C1037c.m20336h("AndroidUtil", "tryAgainSendBrocast failed:" + th.getMessage());
        }
    }

    /* renamed from: c */
    public static int m19488c(Context context) {
        if (context == null) {
            return -1;
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent intent = null;
        try {
            intent = context.registerReceiver(null, intentFilter, context.getPackageName() + C0909a.f5191a, null);
        } catch (SecurityException unused) {
            C1037c.m20337g("AndroidUtil", "getChargedStatus SecurityException");
        } catch (Exception e) {
            C1037c.m20337g("AndroidUtil", "getChargedStatus unkown exception:" + e.getMessage());
        }
        if (intent == null) {
            return -1;
        }
        int intExtra = intent.getIntExtra("status", -1);
        if (!(intExtra == 2 || intExtra == 5)) {
            return -1;
        }
        return intent.getIntExtra("plugged", -1);
    }

    /* renamed from: c */
    public static String m19489c() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                        return nextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Exception e) {
            C1037c.m20337g("AndroidUtil", "getPhoneIp:");
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static boolean m19487c(Context context, String str) {
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 23) {
                if (context.getApplicationInfo().targetSdkVersion < 23) {
                    String permissionToOp = AppOpsManager.permissionToOp(str);
                    if (!(permissionToOp == null || ((AppOpsManager) context.getSystemService("appops")).noteProxyOpNoThrow(permissionToOp, context.getPackageName()) == 0)) {
                        z = false;
                    }
                    return z;
                } else if (context.checkSelfPermission(str) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            C1037c.m20337g("AndroidUtil", "checkPermission error:" + th.getMessage());
            return false;
        }
    }

    /* renamed from: d */
    public static void m19485d(final Context context, final String str) {
        new Handler(Looper.getMainLooper()).post(new AbstractRunnableC1142b("AndroidUtils#ShowToast") { // from class: cn.jiguang.f.a.1
            @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
            /* renamed from: a */
            public void mo19294a() {
                try {
                    Toast.makeText(context, str, 0).show();
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: d */
    public static boolean m19486d(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            if (!m19487c(context, "android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: e */
    public static synchronized String m19483e(Context context, String str) {
        synchronized (C1180a.class) {
            if (System.currentTimeMillis() - ((Long) C1193b.m19325a(context, C1192a.m19356d())).longValue() < JConstants.DAY) {
                return (String) C1193b.m19325a(context, C1192a.m19359c());
            }
            String str2 = "";
            if (C1199a.m19304a().m19303a(2004)) {
                try {
                    if (JConstants.isAndroidQ(context, false, "do not getImei")) {
                        return "";
                    }
                    if (m19487c(context, "android.permission.READ_PHONE_STATE")) {
                        str2 = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                    }
                } catch (Exception e) {
                    C1037c.m20335i("AndroidUtil", e.getMessage());
                }
            }
            if (C1189g.m19411h(str2)) {
                str = str2;
            }
            C1193b.m19321a(context, C1192a.m19359c().m19365a((C1192a<String>) str));
            C1193b.m19321a(context, C1192a.m19356d().m19365a((C1192a<Long>) Long.valueOf(System.currentTimeMillis())));
            return str;
        }
    }

    /* renamed from: e */
    public static boolean m19484e(Context context) {
        String str = context.getApplicationInfo().sourceDir;
        if (C1189g.m19424a(str)) {
            C1037c.m20335i("AndroidUtil", "Unexpected: cannot get pk installed path");
            return false;
        }
        C1037c.m20344c("AndroidUtil", "Current pk installed path: " + str);
        if (str.startsWith("/system/app/")) {
            return true;
        }
        if (str.startsWith("/data/app/")) {
            return false;
        }
        C1037c.m20340e("AndroidUtil", "NOTE: the pk does not installed in system/data. ");
        return false;
    }

    /* renamed from: f */
    public static String m19482f(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return "0*0";
        }
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        return i + Marker.ANY_MARKER + i2;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: f */
    public static synchronized String m19481f(Context context, String str) {
        synchronized (C1180a.class) {
            if (C1199a.m19304a().m19303a(2005)) {
                if (JConstants.isAndroidQ(context, false, "do not getImsi")) {
                    return "";
                }
                if (m19487c(context, "android.permission.READ_PHONE_STATE")) {
                    str = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
                }
            }
            return str;
        }
    }

    /* renamed from: g */
    public static String m19479g(Context context, String str) {
        if (!C1199a.m19304a().m19303a(2007)) {
            return str;
        }
        if (!C1170a.m19581l(context)) {
            C1037c.m20344c("AndroidUtil", "[getWifiMac] lbs disabled");
            return str;
        }
        String k = m19473k(context);
        String l = !C1189g.m19410i(k) ? m19472l(context) : k;
        if (!C1189g.m19410i(l)) {
            l = str;
        }
        C1037c.m20344c("AndroidUtil", "getWifiMac:" + l);
        return l;
    }

    /* renamed from: g */
    public static boolean m19480g(Context context) {
        try {
            boolean z = (context.getApplicationInfo().flags & 2) != 0;
            C1037c.m20344c("AndroidUtil", "isDebug:" + z);
            if (JConstants.INTERNAL_USE && JConstants.DEBUG_MODE) {
                return z;
            }
            X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
            String[] strArr = {"CN=Android Debug", "O=Android", "C=US"};
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            boolean z2 = false;
            for (Signature signature : signatureArr) {
                try {
                    X509Certificate x509Certificate = (X509Certificate) instance.generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
                    z2 = x509Certificate.getSubjectX500Principal().equals(x500Principal);
                    C1037c.m20344c("AndroidUtil", "debuggable :" + z2);
                    if (z2) {
                        return z2;
                    }
                    String str = null;
                    try {
                        str = x509Certificate.getSubjectX500Principal().getName();
                    } catch (Exception unused) {
                    }
                    C1037c.m20344c("AndroidUtil", "certName:" + str);
                    if (str != null && str.contains(strArr[0]) && str.contains(strArr[1]) && str.contains(strArr[2])) {
                        return true;
                    }
                } catch (Throwable unused2) {
                    return z2;
                }
            }
            return z2;
        } catch (Throwable unused3) {
            return false;
        }
    }

    /* renamed from: h */
    public static void m19478h(Context context) {
        try {
            if (f6118c != 0) {
                ((NotificationManager) context.getSystemService("notification")).cancel(f6118c);
            }
        } catch (Throwable th) {
            C1037c.m20337g("AndroidUtil", "[canclePermanentNotification] failed:" + th.getMessage());
        }
    }

    /* renamed from: h */
    public static boolean m19477h(Context context, String str) {
        if (C1189g.m19424a(str)) {
            return false;
        }
        return context.getPackageManager().getPackageInfo(str, 0) != null;
    }

    /* renamed from: i */
    public static String m19476i(Context context) {
        String str = "";
        if (!C1199a.m19304a().m19303a(2000)) {
            return "";
        }
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable unused) {
        }
        return C1189g.m19411h(str) ? str : "";
    }

    /* renamed from: i */
    public static boolean m19475i(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("empty params");
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                for (String str2 : packageManager.getPackageInfo(context.getPackageName(), 4096).requestedPermissions) {
                    if (str.equals(str2)) {
                        C1037c.m20344c("AndroidUtil", "find permission: " + str);
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            C1037c.m20336h("AndroidUtil", "hasPermissionDefined error:" + th.getMessage());
        }
        return false;
    }

    /* renamed from: j */
    public static String m19474j(Context context) {
        try {
            String g = m19479g(context, "");
            if (g != null && !g.equals("")) {
                C1037c.m20340e("AndroidUtil", "MAC addr info---- " + g);
                return C1189g.m19415d(g.toLowerCase() + Build.MODEL);
            }
            return null;
        } catch (Exception e) {
            C1037c.m20343c("AndroidUtil", "", e);
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: k */
    public static String m19473k(Context context) {
        String str = "";
        if (Build.VERSION.SDK_INT >= 23 || !m19487c(context, "android.permission.ACCESS_WIFI_STATE")) {
            return str;
        }
        try {
            str = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
            C1037c.m20344c("AndroidUtil", "mac address from WifiManager:" + str);
            return str;
        } catch (Exception e) {
            C1037c.m20347a("AndroidUtil", "get mac from wifiManager failed ", e);
            return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
        r2 = new java.lang.StringBuilder();
        r4 = r3.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
        if (r5 >= r4) goto L_0x0065;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
        r2.append(java.lang.String.format(java.util.Locale.ENGLISH, "%02x:", java.lang.Byte.valueOf(r3[r5])));
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
        if (r2.length() <= 0) goto L_0x0073;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
        r2.deleteCharAt(r2.length() - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
        r0 = r2.toString();
        cn.jiguang.p097bc.C1037c.m20344c("AndroidUtil", "mac address from NetworkInterface:" + r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m19472l(android.content.Context r10) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            java.lang.String r2 = "android.permission.ACCESS_WIFI_STATE"
            boolean r2 = m19487c(r10, r2)     // Catch: Exception -> 0x0090
            if (r2 == 0) goto L_0x001c
            android.content.Context r10 = r10.getApplicationContext()     // Catch: Exception -> 0x0090
            java.lang.String r2 = "wifi"
            java.lang.Object r10 = r10.getSystemService(r2)     // Catch: Exception -> 0x0090
            android.net.wifi.WifiManager r10 = (android.net.wifi.WifiManager) r10     // Catch: Exception -> 0x0090
            boolean r10 = r10.isWifiEnabled()     // Catch: Exception -> 0x0090
            goto L_0x001d
        L_0x001c:
            r10 = 0
        L_0x001d:
            java.util.Enumeration r2 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: Exception -> 0x008e
        L_0x0021:
            boolean r3 = r2.hasMoreElements()     // Catch: Exception -> 0x008e
            if (r3 == 0) goto L_0x00ad
            java.lang.Object r3 = r2.nextElement()     // Catch: Exception -> 0x008e
            java.net.NetworkInterface r3 = (java.net.NetworkInterface) r3     // Catch: Exception -> 0x008e
            java.lang.String r4 = "wlan0"
            java.lang.String r5 = r3.getName()     // Catch: Exception -> 0x008e
            boolean r4 = r4.equalsIgnoreCase(r5)     // Catch: Exception -> 0x008e
            if (r4 == 0) goto L_0x0021
            byte[] r3 = r3.getHardwareAddress()     // Catch: Exception -> 0x008e
            if (r3 == 0) goto L_0x0021
            int r4 = r3.length     // Catch: Exception -> 0x008e
            if (r4 != 0) goto L_0x0043
            goto L_0x0021
        L_0x0043:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Exception -> 0x008e
            r2.<init>()     // Catch: Exception -> 0x008e
            int r4 = r3.length     // Catch: Exception -> 0x008e
            r5 = 0
        L_0x004a:
            r6 = 1
            if (r5 >= r4) goto L_0x0065
            r7 = r3[r5]     // Catch: Exception -> 0x008e
            java.util.Locale r8 = java.util.Locale.ENGLISH     // Catch: Exception -> 0x008e
            java.lang.String r9 = "%02x:"
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: Exception -> 0x008e
            java.lang.Byte r7 = java.lang.Byte.valueOf(r7)     // Catch: Exception -> 0x008e
            r6[r1] = r7     // Catch: Exception -> 0x008e
            java.lang.String r6 = java.lang.String.format(r8, r9, r6)     // Catch: Exception -> 0x008e
            r2.append(r6)     // Catch: Exception -> 0x008e
            int r5 = r5 + 1
            goto L_0x004a
        L_0x0065:
            int r1 = r2.length()     // Catch: Exception -> 0x008e
            if (r1 <= 0) goto L_0x0073
            int r1 = r2.length()     // Catch: Exception -> 0x008e
            int r1 = r1 - r6
            r2.deleteCharAt(r1)     // Catch: Exception -> 0x008e
        L_0x0073:
            java.lang.String r0 = r2.toString()     // Catch: Exception -> 0x008e
            java.lang.String r1 = "AndroidUtil"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Exception -> 0x008e
            r2.<init>()     // Catch: Exception -> 0x008e
            java.lang.String r3 = "mac address from NetworkInterface:"
            r2.append(r3)     // Catch: Exception -> 0x008e
            r2.append(r0)     // Catch: Exception -> 0x008e
            java.lang.String r2 = r2.toString()     // Catch: Exception -> 0x008e
            cn.jiguang.p097bc.C1037c.m20344c(r1, r2)     // Catch: Exception -> 0x008e
            goto L_0x00ad
        L_0x008e:
            r1 = move-exception
            goto L_0x0093
        L_0x0090:
            r10 = move-exception
            r1 = r10
            r10 = 0
        L_0x0093:
            java.lang.String r2 = "AndroidUtil"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "get mac from NetworkInterface failed:"
            r3.append(r4)
            java.lang.String r1 = r1.getMessage()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            cn.jiguang.p097bc.C1037c.m20337g(r2, r1)
        L_0x00ad:
            if (r10 != 0) goto L_0x00c7
            java.lang.String r10 = "AndroidUtil"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "mac address is dropped, which is "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            cn.jiguang.p097bc.C1037c.m20344c(r10, r0)
            java.lang.String r0 = ""
        L_0x00c7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p116f.C1180a.m19472l(android.content.Context):java.lang.String");
    }

    /* renamed from: m */
    public static boolean m19471m(Context context) {
        String b = m19490b(context, "ro.product.brand", "");
        C1037c.m20344c("AndroidUtil", "brand = " + b);
        String b2 = m19490b(context, "ro.miui.ui.version.name", "");
        if (TextUtils.isEmpty(b) || !"Xiaomi".equals(b) || TextUtils.isEmpty(b2)) {
            return true;
        }
        String b3 = m19490b(context, "ro.build.version.incremental", "");
        if (TextUtils.isEmpty(b3) || !b3.startsWith("V7.1")) {
            return true;
        }
        C1037c.m20337g("AndroidUtil", "7.1 will not get wifi list");
        return false;
    }

    /* renamed from: n */
    public static String m19470n(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "Unknown";
            }
            String typeName = activeNetworkInfo.getTypeName();
            String subtypeName = activeNetworkInfo.getSubtypeName();
            if (typeName == null) {
                return "Unknown";
            }
            if (C1189g.m19424a(subtypeName)) {
                return typeName;
            }
            return typeName + "," + subtypeName;
        } catch (Exception e) {
            e.printStackTrace();
            return "Unknown";
        }
    }

    /* renamed from: o */
    public static String m19469o(Context context) {
        String str = "";
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null || !m19487c(context, "android.permission.ACCESS_WIFI_STATE")) {
                return str;
            }
            str = wifiManager.getConnectionInfo().getBSSID();
            if (str != null) {
                if (!str.startsWith("02:00:00:")) {
                    return str;
                }
            }
            return "";
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: p */
    public static String m19468p(Context context) {
        Throwable th;
        Object invoke;
        String str = null;
        int i = -1;
        if (context != null) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("country_detector");
                if (systemService != null) {
                    Method declaredMethod = systemService.getClass().getDeclaredMethod("detectCountry", new Class[0]);
                    if (!(declaredMethod == null || (invoke = declaredMethod.invoke(systemService, new Object[0])) == null)) {
                        String str2 = (String) invoke.getClass().getDeclaredMethod("getCountryIso", new Class[0]).invoke(invoke, new Object[0]);
                        try {
                            i = ((Integer) invoke.getClass().getDeclaredMethod("getSource", new Class[0]).invoke(invoke, new Object[0])).intValue();
                            str = str2;
                        } catch (Throwable th2) {
                            th = th2;
                            str = str2;
                            C1037c.m20335i("AndroidUtil", "getCountryCode failed, error :" + th);
                            C1037c.m20344c("AndroidUtil", "get CountCode = " + str + " source = " + i);
                            if (i != 0) {
                            }
                        }
                    }
                } else {
                    C1037c.m20344c("AndroidUtil", "country_detector is null");
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        C1037c.m20344c("AndroidUtil", "get CountCode = " + str + " source = " + i);
        return (i != 0 || i == 1) ? str : "";
    }

    /* renamed from: q */
    public static Activity m19467q(Context context) {
        if (context != null) {
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object invoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("mActivities");
                declaredField.setAccessible(true);
                Map map = (Map) declaredField.get(invoke);
                if (map == null) {
                    C1037c.m20337g("AndroidUtil", "get current activities for currentActivityThread, activities is null");
                    return null;
                }
                for (Object obj : map.values()) {
                    Class<?> cls2 = obj.getClass();
                    Field declaredField2 = cls2.getDeclaredField("paused");
                    declaredField2.setAccessible(true);
                    if (!declaredField2.getBoolean(obj)) {
                        Field declaredField3 = cls2.getDeclaredField("activity");
                        declaredField3.setAccessible(true);
                        Activity activity = (Activity) declaredField3.get(obj);
                        if (activity == null) {
                            C1037c.m20337g("AndroidUtil", "[getCurrentActivity] activity is null");
                            return null;
                        } else if (!activity.getPackageName().equals(context.getPackageName())) {
                            C1037c.m20337g("AndroidUtil", "current activity packageName: " + activity.getPackageName() + ", appPackageName: " + context.getPackageName());
                            return null;
                        } else {
                            C1037c.m20344c("AndroidUtil", "getCurrentActivity: " + activity.getLocalClassName());
                            return activity;
                        }
                    }
                }
            } catch (Throwable th) {
                C1037c.m20337g("AndroidUtil", "[getCurrentActivity] error: " + th.getMessage());
            }
        }
        return null;
    }
}
