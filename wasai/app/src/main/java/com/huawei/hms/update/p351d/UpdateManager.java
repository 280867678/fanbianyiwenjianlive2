package com.huawei.hms.update.p351d;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.p312b.SystemUtils;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.update.p352e.AbsUpdateWizard;
import com.huawei.hms.update.p352e.UpdateBean;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.huawei.hms.update.d.b */
/* loaded from: classes.dex */
public class UpdateManager {
    /* renamed from: a */
    private static boolean m7917a(Context context, String str) {
        PackageManagerHelper.EnumC3418a a = new PackageManagerHelper(context).m8248a(str);
        HMSLog.m7977b("UpdateManager", "app is: " + str + ";status is:" + a);
        return PackageManagerHelper.EnumC3418a.ENABLED == a;
    }

    /* renamed from: a */
    private static boolean m7918a(Context context) {
        return m7917a(context, "com.android.vending") && m7915b(context);
    }

    /* renamed from: b */
    private static boolean m7915b(Context context) {
        ResourceLoaderUtil.m8241a(context);
        boolean a = new PingTask().m7908a(1000L, TimeUnit.MILLISECONDS, ResourceLoaderUtil.m8236d("hms_base_google"));
        HMSLog.m7977b("UpdateManager", "ping google status is:" + a);
        return a;
    }

    /* renamed from: a */
    public static void m7921a(Activity activity, int i, UpdateBean aVar) {
        Intent a = m7920a(activity, aVar);
        if (a != null) {
            activity.startActivityForResult(a, i);
        }
    }

    /* renamed from: a */
    public static Intent m7920a(Activity activity, UpdateBean aVar) {
        if (activity == null || aVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(aVar.m7892e())) {
            m7919a(activity, arrayList);
        } else {
            m7916b(activity, arrayList);
        }
        aVar.m7900a(arrayList);
        Intent a = BridgeActivity.m9290a(activity, AbsUpdateWizard.m7889a(((Integer) arrayList.get(0)).intValue()));
        a.putExtra("intent.extra.update.info", aVar);
        return a;
    }

    /* renamed from: a */
    private static void m7919a(Activity activity, ArrayList<Integer> arrayList) {
        if (SystemUtils.m9279d()) {
            arrayList.add(5);
        } else if (SystemUtils.m9280c()) {
            if (SystemUtils.m9285a()) {
                m7914c(activity, arrayList);
            } else {
                m7912d(activity, arrayList);
            }
        } else if (SystemUtils.m9285a()) {
            m7909f(activity, arrayList);
        } else {
            m7910e(activity, arrayList);
        }
    }

    /* renamed from: b */
    private static void m7916b(Activity activity, ArrayList<Integer> arrayList) {
        if (!m7917a(activity, "com.huawei.appmarket") || "com.huawei.appmarket".equals(activity.getPackageName())) {
            arrayList.add(4);
        } else {
            arrayList.add(5);
        }
    }

    /* renamed from: c */
    private static void m7914c(Activity activity, ArrayList<Integer> arrayList) {
        if (!m7917a(activity, "com.huawei.appmarket") || !m7913c(activity)) {
            arrayList.add(6);
            return;
        }
        arrayList.add(0);
        arrayList.add(6);
    }

    /* renamed from: d */
    private static void m7912d(Activity activity, ArrayList<Integer> arrayList) {
        if (m7917a(activity, "com.huawei.appmarket") && !"com.huawei.appmarket".equals(activity.getPackageName())) {
            arrayList.add(5);
        } else if (m7911d(activity)) {
            arrayList.add(7);
        } else if (m7918a(activity)) {
            arrayList.add(2);
        } else {
            arrayList.add(6);
        }
    }

    /* renamed from: e */
    private static void m7910e(Activity activity, ArrayList<Integer> arrayList) {
        if (m7911d(activity)) {
            arrayList.add(7);
        } else if (m7917a(activity, "com.huawei.appmarket") && !"com.huawei.appmarket".equals(activity.getPackageName()) && SystemUtils.m9283a(activity, "com.huawei.appmarket")) {
            arrayList.add(5);
        } else if (m7918a(activity)) {
            arrayList.add(2);
        } else {
            arrayList.add(6);
        }
    }

    /* renamed from: f */
    private static void m7909f(Activity activity, ArrayList<Integer> arrayList) {
        if (m7917a(activity, "com.huawei.appmarket") && !"com.huawei.appmarket".equals(activity.getPackageName())) {
            arrayList.add(5);
        } else if (m7918a(activity)) {
            arrayList.add(2);
        } else {
            arrayList.add(6);
        }
    }

    /* renamed from: c */
    private static boolean m7913c(Context context) {
        int b = new PackageManagerHelper(context).m8246b("com.huawei.appmarket");
        HMSLog.m7977b("UpdateManager", "getHiappVersion is " + b);
        return ((long) b) >= 70203000;
    }

    /* renamed from: d */
    private static boolean m7911d(Context context) {
        String str;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(new Intent("com.apptouch.intent.action.update_hms"), 0);
        if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
            for (ResolveInfo resolveInfo : queryIntentServices) {
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                if (serviceInfo != null) {
                    str = serviceInfo.packageName;
                    if (!TextUtils.isEmpty(str) && SystemUtils.m9283a(context.getApplicationContext(), str)) {
                        break;
                    }
                }
            }
        }
        str = null;
        return str != null;
    }
}
