package com.vivo.push.p424g;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.text.TextUtils;
import com.vivo.push.PushConstants;
import com.vivo.push.p421d.ConfigManagerFactory;
import com.vivo.push.p421d.IConfigManager;
import com.vivo.push.p423f.PushPackageInfo;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.vivo.push.g.w */
/* loaded from: classes2.dex */
public final class PushPackageUtils {

    /* renamed from: a */
    private static Boolean f19264a;

    /* renamed from: b */
    private static String f19265b;

    /* renamed from: a */
    public static PushPackageInfo m5116a(Context context) {
        PushPackageInfo d;
        Context applicationContext = ContextDelegate.m5205a(context).getApplicationContext();
        PushPackageInfo d2 = m5108d(applicationContext);
        if (d2 != null) {
            C4598s.m5122d("PushPackageUtils", "get system push info :".concat(String.valueOf(d2)));
            return d2;
        }
        List<String> e = m5106e(applicationContext);
        PushPackageInfo d3 = m5107d(applicationContext, applicationContext.getPackageName());
        if (e.size() <= 0) {
            if (d3 != null && d3.m5227d()) {
                d2 = d3;
            }
            C4598s.m5133a("PushPackageUtils", "findAllPushPackages error: find no package!");
        } else {
            PushPackageInfo eVar = null;
            String a = SystemCache.m5218b(applicationContext).mo5100a("com.vivo.push.cur_pkg", null);
            if (TextUtils.isEmpty(a) || !m5113a(applicationContext, a, "com.vivo.pushservice.action.METHOD") || (d2 = m5107d(applicationContext, a)) == null || !d2.m5227d()) {
                d2 = null;
            }
            if (d3 == null || !d3.m5227d()) {
                d3 = null;
            }
            if (d2 == null) {
                d2 = null;
            }
            if (d3 != null && (d2 == null || (!d3.m5228c() ? d2.m5228c() || d3.m5230b() > d2.m5230b() : d2.m5228c() && d3.m5230b() > d2.m5230b()))) {
                d2 = d3;
            }
            HashMap hashMap = new HashMap();
            if (d2 == null) {
                d2 = null;
            } else if (d2.m5228c()) {
                eVar = d2;
                d2 = null;
            }
            int size = e.size();
            for (int i = 0; i < size; i++) {
                String str = e.get(i);
                if (!TextUtils.isEmpty(str) && (d = m5107d(applicationContext, str)) != null) {
                    hashMap.put(str, d);
                    if (d.m5227d()) {
                        if (d.m5228c()) {
                            if (eVar == null || d.m5230b() > eVar.m5230b()) {
                                eVar = d;
                            }
                        } else if (d2 == null || d.m5230b() > d2.m5230b()) {
                            d2 = d;
                        }
                    }
                }
            }
            if (d2 == null) {
                C4598s.m5122d("PushPackageUtils", "findSuitablePushPackage, all push app in balck list.");
                d2 = eVar;
            }
        }
        if (d2 == null) {
            C4598s.m5127b(applicationContext, "查找最优包为空!");
            C4598s.m5122d("PushPackageUtils", "finSuitablePushPackage is null");
        } else if (d2.m5228c()) {
            C4598s.m5134a(applicationContext, "查找最优包为:" + d2.m5235a() + "(" + d2.m5230b() + ", Black)");
            C4598s.m5122d("PushPackageUtils", "finSuitablePushPackage" + d2.m5235a() + "(" + d2.m5230b() + ", Black)");
        } else {
            C4598s.m5134a(applicationContext, "查找最优包为:" + d2.m5235a() + "(" + d2.m5230b() + ")");
            C4598s.m5122d("PushPackageUtils", "finSuitablePushPackage" + d2.m5235a() + "(" + d2.m5230b() + ")");
        }
        return d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v10, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* renamed from: b */
    public static String m5112b(Context context) {
        String str;
        Cursor cursor;
        Exception e;
        if (!TextUtils.isEmpty(f19265b)) {
            return f19265b;
        }
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                cursor = context.getContentResolver().query(PushConstants.f19304a, null, null, null, null);
            } catch (Exception e2) {
                C4598s.m5132a("PushPackageUtils", "close", e2);
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
            str = null;
        } catch (Throwable th2) {
            th = th2;
            context = 0;
            if (context != 0) {
                try {
                    context.close();
                } catch (Exception e4) {
                    C4598s.m5132a("PushPackageUtils", "close", e4);
                }
            }
            throw th;
        }
        if (cursor == null) {
            try {
                C4598s.m5133a("PushPackageUtils", "cursor is null");
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception e5) {
                        C4598s.m5132a("PushPackageUtils", "close", e5);
                    }
                }
                return null;
            } catch (Exception e6) {
                e = e6;
                str = null;
            }
        } else {
            str = null;
            boolean z = false;
            while (cursor.moveToNext()) {
                try {
                    if ("pushPkgName".equals(cursor.getString(cursor.getColumnIndex("name")))) {
                        str = cursor.getString(cursor.getColumnIndex("value"));
                    } else if ("pushEnable".equals(cursor.getString(cursor.getColumnIndex("name")))) {
                        z = Boolean.parseBoolean(cursor.getString(cursor.getColumnIndex("value")));
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            }
            f19265b = str;
            if (TextUtils.isEmpty(str)) {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception e8) {
                        C4598s.m5132a("PushPackageUtils", "close", e8);
                    }
                }
                return null;
            } else if (!z) {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception e9) {
                        C4598s.m5132a("PushPackageUtils", "close", e9);
                    }
                }
                return null;
            } else {
                if (cursor != null) {
                    cursor.close();
                }
                return str;
            }
        }
        C4598s.m5132a("PushPackageUtils", "getSystemPush", e);
        if (cursor != null) {
            cursor.close();
        }
        return str;
    }

    /* renamed from: d */
    private static PushPackageInfo m5108d(Context context) {
        String b = m5112b(context);
        ApplicationInfo applicationInfo = null;
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        PushPackageInfo eVar = new PushPackageInfo(b);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(b, 128);
            if (packageInfo != null) {
                eVar.m5234a(packageInfo.versionCode);
                eVar.m5232a(packageInfo.versionName);
                applicationInfo = packageInfo.applicationInfo;
            }
            if (applicationInfo != null) {
                eVar.m5233a(C4596ad.m5215a(context, b));
            }
            eVar.m5231a(m5115a(context, eVar.m5230b()));
            eVar.m5229b(m5114a(context, b));
            return eVar;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            C4598s.m5122d("PushPackageUtils", "PackageManager NameNotFoundException is null");
            return null;
        }
    }

    /* renamed from: d */
    private static PushPackageInfo m5107d(Context context, String str) {
        ApplicationInfo applicationInfo = null;
        if (!TextUtils.isEmpty(str)) {
            if (m5113a(context, str, "com.vivo.pushservice.action.METHOD") || m5113a(context, str, "com.vivo.pushservice.action.RECEIVE")) {
                PushPackageInfo eVar = new PushPackageInfo(str);
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 128);
                    if (packageInfo != null) {
                        eVar.m5234a(packageInfo.versionCode);
                        eVar.m5232a(packageInfo.versionName);
                        applicationInfo = packageInfo.applicationInfo;
                    }
                    if (applicationInfo != null) {
                        eVar.m5233a(C4596ad.m5215a(context, str));
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    C4598s.m5132a("PushPackageUtils", "getPushPackageInfo exception: ", e);
                }
                eVar.m5229b(m5114a(context, str));
                eVar.m5231a(m5115a(context, eVar.m5230b()));
                return eVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m5114a(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 576);
        if (queryIntentServices == null || queryIntentServices.size() <= 0) {
            C4598s.m5133a("PushPackageUtils", "isEnablePush error: can not find push service.");
            return false;
        }
        int size = queryIntentServices.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ResolveInfo resolveInfo = queryIntentServices.get(i);
            if (!(resolveInfo == null || resolveInfo.serviceInfo == null)) {
                String str2 = resolveInfo.serviceInfo.name;
                boolean z2 = resolveInfo.serviceInfo.exported;
                if ("com.vivo.push.sdk.service.PushService".equals(str2) && z2) {
                    boolean z3 = resolveInfo.serviceInfo.enabled;
                    int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(str, "com.vivo.push.sdk.service.PushService"));
                    z = true;
                    if (componentEnabledSetting != 1 && (componentEnabledSetting != 0 || !z3)) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    /* renamed from: a */
    private static boolean m5115a(Context context, long j) {
        IConfigManager a = ConfigManagerFactory.m5306a().m5305a(context);
        if (a != null) {
            return a.mo5297a(j);
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m5113a(Context context, String str, String str2) {
        List<ResolveInfo> list;
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        try {
            list = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            list = null;
        }
        return list != null && list.size() > 0;
    }

    /* renamed from: b */
    public static boolean m5111b(Context context, String str) {
        return m5113a(context, str, "com.vivo.pushclient.action.RECEIVE");
    }

    /* renamed from: c */
    public static boolean m5109c(Context context, String str) {
        return m5113a(context, str, "com.vivo.pushservice.action.RECEIVE");
    }

    /* renamed from: e */
    private static List<String> m5106e(Context context) {
        List<ResolveInfo> list;
        DebugUtil.m5167a("findAllCoreClientPush");
        ArrayList arrayList = new ArrayList();
        try {
            list = context.getPackageManager().queryIntentServices(new Intent("com.vivo.pushservice.action.PUSH_SERVICE"), 576);
        } catch (Exception unused) {
            list = null;
        }
        if (list != null && list.size() > 0) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ResolveInfo resolveInfo = list.get(i);
                if (resolveInfo != null) {
                    String str = resolveInfo.serviceInfo.packageName;
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            C4598s.m5122d("PushPackageUtils", "get all push packages is null");
        }
        return arrayList;
    }

    /* renamed from: e */
    private static String m5105e(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return null;
        }
        try {
            byte[] digest = MessageDigest.getInstance("SHA256").digest(context.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                String upperCase = Integer.toHexString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            C4598s.m5131a("PushPackageUtils", e);
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m5110c(Context context) {
        ProviderInfo resolveContentProvider;
        Boolean bool = f19264a;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = null;
        if (!(context == null || TextUtils.isEmpty("com.vivo.push.sdk.service.SystemPushConfig") || (resolveContentProvider = context.getPackageManager().resolveContentProvider("com.vivo.push.sdk.service.SystemPushConfig", 128)) == null)) {
            str = resolveContentProvider.packageName;
        }
        Boolean valueOf = Boolean.valueOf("BCC35D4D3606F154F0402AB7634E8490C0B244C2675C3C6238986987024F0C02".equals(m5105e(context, str)));
        f19264a = valueOf;
        return valueOf.booleanValue();
    }
}
