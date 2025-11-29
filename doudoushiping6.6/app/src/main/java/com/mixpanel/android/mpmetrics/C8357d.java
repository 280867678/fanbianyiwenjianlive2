package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import com.mixpanel.android.takeoverinapp.TakeoverInAppActivity;
import com.mixpanel.android.util.C8435f;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: com.mixpanel.android.mpmetrics.d */
/* loaded from: classes3.dex */
class C8357d {

    /* renamed from: a */
    public static String f26951a = "MixpanelAPI.ConfigurationChecker";

    /* renamed from: b */
    private static Boolean f26952b;

    C8357d() {
    }

    /* renamed from: a */
    public static boolean m42831a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        if (packageManager == null || packageName == null) {
            C8435f.m42387d(f26951a, "Can't check configuration when using a Context with null packageManager or packageName");
            return false;
        } else if (packageManager.checkPermission("android.permission.INTERNET", packageName) == 0) {
            return true;
        } else {
            C8435f.m42387d(f26951a, "Package does not have permission android.permission.INTERNET - Mixpanel will not work at all!");
            C8435f.m42389c(f26951a, "You can fix this by adding the following to your AndroidManifest.xml file:\n<uses-permission android:name=\"android.permission.INTERNET\" />");
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m42829b(Context context) {
        if (f26952b == null) {
            if (Build.VERSION.SDK_INT < 16) {
                f26952b = false;
                return f26952b.booleanValue();
            }
            Intent intent = new Intent(context, TakeoverInAppActivity.class);
            intent.addFlags(C16398a.f51297ad);
            intent.addFlags(131072);
            if (context.getPackageManager().queryIntentActivities(intent, 0).size() == 0) {
                String str = f26951a;
                C8435f.m42387d(str, TakeoverInAppActivity.class.getName() + " is not registered as an activity in your application, so takeover in-apps can't be shown.");
                C8435f.m42389c(f26951a, "Please add the child tag <activity android:name=\"com.mixpanel.android.takeoverinapp.TakeoverInAppActivity\" /> to your <application> tag.");
                f26952b = false;
                return f26952b.booleanValue();
            }
            f26952b = true;
        }
        return f26952b.booleanValue();
    }

    /* renamed from: c */
    public static boolean m42828c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        if (!(packageManager == null || packageName == null)) {
            if (packageManager.checkPermission("android.permission.INTERNET", packageName) != 0) {
                C8435f.m42387d(f26951a, "Package does not have permission android.permission.INTERNET");
                C8435f.m42389c(f26951a, "You can fix this by adding the following to your AndroidManifest.xml file:\n<uses-permission android:name=\"android.permission.INTERNET\" />");
                return false;
            }
            try {
                ServiceInfo[] serviceInfoArr = packageManager.getPackageInfo(packageName, 4).services;
                if (!(serviceInfoArr == null || serviceInfoArr.length == 0)) {
                    Intent intent = new Intent("com.google.firebase.MESSAGING_EVENT");
                    intent.setPackage(packageName);
                    List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 128);
                    Iterator<ResolveInfo> it2 = queryIntentServices.iterator();
                    while (it2.hasNext()) {
                        try {
                            if (!C8389l.class.isAssignableFrom(Class.forName(it2.next().serviceInfo.name))) {
                                it2.remove();
                            }
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                    if (!(queryIntentServices == null || queryIntentServices.size() == 0)) {
                        ArrayList arrayList = new ArrayList();
                        for (ResolveInfo resolveInfo : queryIntentServices) {
                            for (ServiceInfo serviceInfo : serviceInfoArr) {
                                if (serviceInfo.name.equals(resolveInfo.serviceInfo.name) && serviceInfo.isEnabled()) {
                                    arrayList.add(resolveInfo.serviceInfo);
                                }
                            }
                        }
                        if (arrayList.size() > 1) {
                            C8435f.m42387d(f26951a, "You can't have more than one service handling \"com.google.firebase.MESSAGING_EVENT\" intent filter. Android will only use the first one that is declared on your AndroidManifest.xml. If you have more than one push provider you need to crate your own FirebaseMessagingService class.");
                        }
                        try {
                            Class.forName("com.google.android.gms.common.GooglePlayServicesUtil");
                        } catch (ClassNotFoundException unused2) {
                            C8435f.m42387d(f26951a, "Google Play Services aren't included in your build- push notifications won't work on Lollipop/API 21 or greater");
                            C8435f.m42389c(f26951a, "You can fix this by adding com.google.android.gms:play-services as a dependency of your gradle or maven project");
                        }
                        return true;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m42830a(Future<SharedPreferences> future) {
        try {
            Class.forName("com.android.installreferrer.api.InstallReferrerStateListener");
            if (future != null) {
                return future.get().getAll().size() == 0;
            }
            return false;
        } catch (ClassNotFoundException unused) {
            C8435f.m42391b(f26951a, "Missing com.android.installreferrer dependency. Google Play Store referrer information won't be available.");
            return false;
        } catch (InterruptedException unused2) {
            C8435f.m42387d(f26951a, "Could not read referrer shared preferences.");
            return false;
        } catch (ExecutionException unused3) {
            C8435f.m42387d(f26951a, "Could not read referrer shared preferences.");
            return false;
        }
    }
}
