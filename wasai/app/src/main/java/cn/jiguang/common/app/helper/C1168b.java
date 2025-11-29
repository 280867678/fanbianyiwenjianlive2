package cn.jiguang.common.app.helper;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.common.app.entity.C1161b;
import cn.jiguang.common.app.entity.C1162c;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import cn.jiguang.p136z.C1297e;
import cn.jiguang.p136z.C1298f;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

@SuppressLint({"PackageManagerGetSignatures"})
/* renamed from: cn.jiguang.common.app.helper.b */
/* loaded from: classes.dex */
public class C1168b {

    /* renamed from: a */
    private static String f6065a = "JAppHelper";

    /* renamed from: b */
    private static Map<String, C1161b> f6066b;

    /* renamed from: a */
    public static int m19624a(ApplicationInfo applicationInfo) {
        if (applicationInfo == null) {
            return -1;
        }
        try {
            boolean z = false;
            if ((applicationInfo.flags & 1) != 0) {
                if ((applicationInfo.flags & 128) != 0) {
                    z = true;
                }
                return z ? 2 : 1;
            }
            String str = applicationInfo.sourceDir;
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return (str.startsWith("/system/") || !str.contains(applicationInfo.packageName)) ? 3 : 0;
        } catch (Throwable th) {
            String str2 = f6065a;
            C0972a.m20675e(str2, "getAppInstalledType throwable:" + th.getMessage());
            return -1;
        }
    }

    /* renamed from: a */
    public static ApplicationInfo m19627a(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 0);
        } catch (Throwable th) {
            String str2 = f6065a;
            C0972a.m20675e(str2, "getApplicationInfo throwable:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* renamed from: a */
    public static Object m19625a(Context context, boolean z, boolean z2, Object obj) {
        int i;
        if (!C1199a.m19304a().m19303a(1100)) {
            C0972a.m20678b(f6065a, "not allowed to get applist");
            i = -3;
        } else if (!m19614c(context)) {
            C0972a.m20675e(f6065a, "no QUERY_ALL_PACKAGES permission, can not get third applist");
            i = -2;
        } else {
            List<C1161b> a = m19626a(context, z, z2);
            if (a == null || a.size() <= 0) {
                C0972a.m20678b(f6065a, "get third applist failed");
                i = -1;
            } else {
                if (obj instanceof List) {
                    obj = (List) obj;
                    for (C1161b bVar : a) {
                        if (bVar != null && !TextUtils.isEmpty(bVar.f6020b)) {
                            obj.add(bVar.f6020b);
                        }
                    }
                }
                return obj;
            }
        }
        return Integer.valueOf(i);
    }

    /* renamed from: a */
    public static String m19621a(List<C1161b> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).f6020b);
            if (i != list.size() - 1) {
                sb.append("&&");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m19620a(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        for (String str : set) {
            sb.append(str);
            sb.append("&&");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static ArrayList<JSONArray> m19619a(JSONArray jSONArray) {
        String str;
        StringBuilder sb;
        String str2;
        if (!(jSONArray == null || jSONArray.length() == 0)) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList<JSONArray> arrayList = new ArrayList<>();
                int i = 0;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (!(optJSONObject == null || optJSONObject.length() == 0)) {
                        int length = optJSONObject.toString().getBytes("UTF-8").length;
                        i += length;
                        if (i > 102400) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            jSONArray2 = new JSONArray();
                            jSONArray2.put(optJSONObject);
                            i = length;
                        } else {
                            jSONArray2.put(optJSONObject);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    arrayList.add(jSONArray2);
                }
                return arrayList;
            } catch (UnsupportedEncodingException e) {
                str2 = f6065a;
                sb = new StringBuilder();
                sb.append("partition exception:");
                str = e.getMessage();
                sb.append(str);
                C0972a.m20675e(str2, sb.toString());
                return null;
            } catch (Throwable th) {
                str2 = f6065a;
                sb = new StringBuilder();
                sb.append("partition throwable:");
                str = th.getMessage();
                sb.append(str);
                C0972a.m20675e(str2, sb.toString());
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static List<C1161b> m19628a(Context context, PackageManager packageManager, List<PackageInfo> list, boolean z, boolean z2) {
        C1161b bVar;
        m19630a(context);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            try {
                PackageInfo packageInfo = list.get(i);
                if (z || packageInfo.versionName != null) {
                    int a = m19624a(packageInfo.applicationInfo);
                    if (z || a == 0 || a == 3) {
                        C1161b bVar2 = new C1161b();
                        bVar2.f6020b = packageInfo.packageName;
                        bVar2.f6021c = packageInfo.versionName;
                        bVar2.f6022d = packageInfo.versionCode;
                        bVar2.f6023e = m19624a(packageInfo.applicationInfo);
                        if (z2) {
                            bVar2.f6024f = m19617b(context, packageInfo.packageName);
                        }
                        if (f6066b != null && f6066b.containsKey(bVar2.f6020b) && (bVar = f6066b.get(bVar2.f6020b)) != null && bVar.equals(bVar2)) {
                            bVar2.f6019a = bVar.f6019a;
                        }
                        if (bVar2.f6019a == null) {
                            bVar2.f6019a = packageInfo.applicationInfo.loadLabel(packageManager).toString();
                            if (f6066b != null) {
                                f6066b.put(bVar2.f6020b, bVar2);
                            }
                        }
                        arrayList.add(bVar2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        System.gc();
        String b = m19615b(arrayList);
        if (!C1189g.m19424a(b)) {
            C1295c.m18806d(context, "ban.catch");
            C1295c.m18814a(context, "ban.catch", C1298f.m18795c(b));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<C1161b> m19626a(Context context, boolean z, boolean z2) {
        if (!m19614c(context)) {
            m19629a(context, 1);
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            C0972a.m20678b(f6065a, "getInstalledApps by api");
            List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);
            if (installedPackages != null && !installedPackages.isEmpty()) {
                return m19628a(context, packageManager, installedPackages, z, z2);
            }
            m19629a(context, 2);
            return null;
        } finally {
            System.gc();
        }
    }

    /* renamed from: a */
    private static List<PackageInfo> m19623a(PackageManager packageManager) {
        try {
            List<String> a = C1297e.m18803a(new String[]{"pm list package"}, 1);
            if (a != null && !a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < a.size(); i++) {
                    String str = a.get(i);
                    if (!TextUtils.isEmpty(str) && str.startsWith("package:")) {
                        String substring = str.substring(8);
                        String str2 = f6065a;
                        C0972a.m20678b(str2, "execute command packageName:" + substring);
                        if (!TextUtils.isEmpty(substring)) {
                            PackageInfo packageInfo = new PackageInfo();
                            try {
                                packageInfo = packageManager.getPackageInfo(substring, 64);
                            } catch (PackageManager.NameNotFoundException unused) {
                                packageInfo.packageName = substring;
                            }
                            arrayList.add(packageInfo);
                        }
                    }
                }
                return arrayList;
            }
            C0972a.m20675e(f6065a, "execute command pm list package failed");
            return null;
        } catch (Throwable th) {
            String str3 = f6065a;
            C0972a.m20675e(str3, "getInstalledPackagesByShell throwable:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Map<String, C1161b> m19630a(Context context) {
        if (f6066b == null) {
            synchronized (C1168b.class) {
                if (f6066b == null) {
                    String c = C1295c.m18807c(context, "ban.catch");
                    if (!C1189g.m19424a(c)) {
                        f6066b = m19616b(C1298f.m18797b(c));
                    }
                }
            }
        }
        return f6066b;
    }

    /* renamed from: a */
    public static Set<String> m19622a(String str) {
        String[] split = str.split("&&");
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, split);
        return hashSet;
    }

    /* renamed from: a */
    private static void m19629a(Context context, int i) {
        if (m19606g(context)) {
            C1229b.m19175e(context, f6065a);
            String str = f6065a;
            C0972a.m20678b(str, "reportEvent :" + i);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "app_list_fail");
                jSONObject.put("eventcode", i);
                jSONObject.put("itime", System.currentTimeMillis());
                C1232d.m19127a(context, (Object) jSONObject);
            } catch (Throwable th) {
                String str2 = f6065a;
                C0972a.m20675e(str2, "report error:" + th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046 A[Catch: Throwable -> 0x004f, TRY_LEAVE, TryCatch #0 {Throwable -> 0x004f, blocks: (B:9:0x001e, B:11:0x002e, B:13:0x0034, B:14:0x0036, B:16:0x0046), top: B:24:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m19617b(android.content.Context r4, java.lang.String r5) {
        /*
            r0 = 0
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: Throwable -> 0x0051
            android.content.Intent r1 = new android.content.Intent     // Catch: Throwable -> 0x0051
            r1.<init>()     // Catch: Throwable -> 0x0051
            java.lang.String r2 = cn.jiguang.p125o.AbstractC1230c.C1231a.f6274e     // Catch: Throwable -> 0x0051
            r1.setClassName(r5, r2)     // Catch: Throwable -> 0x0051
            java.util.List r1 = r4.queryBroadcastReceivers(r1, r0)     // Catch: Throwable -> 0x0051
            if (r1 == 0) goto L_0x001d
            int r1 = r1.size()     // Catch: Throwable -> 0x0051
            if (r1 <= 0) goto L_0x001d
            r1 = 2
            goto L_0x001e
        L_0x001d:
            r1 = 0
        L_0x001e:
            android.content.Intent r2 = new android.content.Intent     // Catch: Throwable -> 0x004f
            r2.<init>()     // Catch: Throwable -> 0x004f
            java.lang.String r3 = cn.jiguang.p125o.AbstractC1230c.C1231a.f6275f     // Catch: Throwable -> 0x004f
            r2.setClassName(r5, r3)     // Catch: Throwable -> 0x004f
            java.util.List r2 = r4.queryIntentServices(r2, r0)     // Catch: Throwable -> 0x004f
            if (r2 == 0) goto L_0x0036
            int r2 = r2.size()     // Catch: Throwable -> 0x004f
            if (r2 <= 0) goto L_0x0036
            int r1 = r1 + 1
        L_0x0036:
            android.content.Intent r2 = new android.content.Intent     // Catch: Throwable -> 0x004f
            r2.<init>()     // Catch: Throwable -> 0x004f
            java.lang.String r3 = cn.jiguang.p125o.AbstractC1230c.C1231a.f6276g     // Catch: Throwable -> 0x004f
            r2.setClassName(r5, r3)     // Catch: Throwable -> 0x004f
            java.util.List r4 = r4.queryBroadcastReceivers(r2, r0)     // Catch: Throwable -> 0x004f
            if (r4 == 0) goto L_0x006d
            int r4 = r4.size()     // Catch: Throwable -> 0x004f
            if (r4 <= 0) goto L_0x006d
            int r1 = r1 + 4
            goto L_0x006d
        L_0x004f:
            r4 = move-exception
            goto L_0x0053
        L_0x0051:
            r4 = move-exception
            r1 = 0
        L_0x0053:
            java.lang.String r5 = cn.jiguang.common.app.helper.C1168b.f6065a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "filterThirdSdk throwable:"
            r0.append(r2)
            java.lang.String r4 = r4.getMessage()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            cn.jiguang.p085ar.C0972a.m20675e(r5, r4)
        L_0x006d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.common.app.helper.C1168b.m19617b(android.content.Context, java.lang.String):int");
    }

    /* renamed from: b */
    private static String m19615b(List<C1161b> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (C1161b bVar : list) {
            String str = bVar.f6020b;
            String str2 = bVar.f6019a;
            String num = Integer.toString(bVar.f6022d);
            sb.append(str);
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(str2);
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(num);
            sb.append("&&");
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static List<C1161b> m19618b(Context context) {
        return Build.VERSION.SDK_INT < 21 ? m19608e(context) : m19607f(context);
    }

    /* renamed from: b */
    private static Map<String, C1161b> m19616b(String str) {
        String[] split;
        if (C1189g.m19424a(str)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("&&")) {
            if (str2 != null) {
                try {
                    String[] split2 = str2.split(ContainerUtils.FIELD_DELIMITER);
                    if (split2.length == 3) {
                        C1161b bVar = new C1161b();
                        bVar.f6020b = split2[0];
                        bVar.f6019a = split2[1];
                        bVar.f6022d = Integer.parseInt(split2[2]);
                        hashMap.put(bVar.f6020b, bVar);
                    }
                } catch (Throwable th) {
                    C0972a.m20675e(f6065a, "parse appinfo error:" + th);
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public static C1161b m19613c(Context context, String str) {
        C1161b bVar;
        PackageInfo d = m19610d(context, str);
        if (d == null) {
            return null;
        }
        try {
            m19630a(context);
            C1161b bVar2 = new C1161b();
            bVar2.f6020b = d.packageName;
            bVar2.f6022d = d.versionCode;
            bVar2.f6021c = d.versionName;
            bVar2.f6023e = m19624a(d.applicationInfo);
            if (f6066b != null && f6066b.containsKey(bVar2.f6020b) && (bVar = f6066b.get(bVar2.f6020b)) != null && bVar.equals(bVar2)) {
                bVar2.f6019a = bVar.f6019a;
            }
            if (bVar2.f6019a == null) {
                bVar2.f6019a = m19612c(d.applicationInfo.loadLabel(context.getPackageManager()).toString());
                if (f6066b != null) {
                    f6066b.put(bVar2.f6020b, bVar2);
                }
            }
            return bVar2;
        } catch (Throwable th) {
            try {
                String str2 = f6065a;
                C0972a.m20675e(str2, "getAppInfoFromPackage throwable:" + th.getMessage());
                return null;
            } finally {
                System.gc();
            }
        }
    }

    /* renamed from: c */
    private static String m19612c(String str) {
        StringBuilder sb;
        String str2;
        String str3;
        if (!TextUtils.isEmpty(str)) {
            String d = m19609d(str);
            try {
                byte[] bytes = str.getBytes();
                if (bytes.length > 30) {
                    return d.substring(0, new String(bytes, 0, 30, "UTF-8").length());
                }
            } catch (UnsupportedEncodingException e) {
                str2 = f6065a;
                sb = new StringBuilder();
                sb.append("getAppName exception:");
                str3 = e.getMessage();
                sb.append(str3);
                C0972a.m20675e(str2, sb.toString());
                return str;
            } catch (Throwable th) {
                str2 = f6065a;
                sb = new StringBuilder();
                sb.append("getAppName throwable:");
                str3 = th.getMessage();
                sb.append(str3);
                C0972a.m20675e(str2, sb.toString());
                return str;
            }
        }
        return str;
    }

    /* renamed from: c */
    public static boolean m19614c(Context context) {
        if (context == null) {
            C0972a.m20675e(f6065a, "[hasQueryAllPackagesPermission] context is null");
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30 || C1232d.m19110b(context, "android.permission.QUERY_ALL_PACKAGES")) {
                return true;
            }
            String str = f6065a;
            C0972a.m20678b(str, "current sdk code: " + Build.VERSION.SDK_INT + ", no permission: QUERY_ALL_PACKAGES");
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    private static PackageInfo m19610d(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            try {
                int indexOf = str.indexOf(":");
                if (indexOf <= 0) {
                    return null;
                }
                return context.getPackageManager().getPackageInfo(str.substring(0, indexOf), 0);
            } catch (Throwable th) {
                String str2 = f6065a;
                C0972a.m20675e(str2, "getPackageInfo throwable:" + th.getMessage());
                return null;
            }
        }
    }

    /* renamed from: d */
    private static String m19609d(String str) {
        return Pattern.compile("\n|\r|\r\n|\n\r|\t").matcher(str).replaceAll("");
    }

    /* renamed from: d */
    public static Set<String> m19611d(Context context) {
        String c = C1295c.m18807c(context, "bal.catch");
        if (!TextUtils.isEmpty(c) && c != null && !TextUtils.isEmpty(c)) {
            return m19622a(c);
        }
        return null;
    }

    /* renamed from: e */
    private static List<C1161b> m19608e(Context context) {
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            HashSet hashSet = new HashSet();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                String[] strArr = runningAppProcessInfo.pkgList;
                if (strArr != null && strArr.length > 0) {
                    Collections.addAll(hashSet, strArr);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                C1161b c = m19613c(context, (String) it2.next());
                if (c != null) {
                    arrayList.add(c);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            String str = f6065a;
            C0972a.m20675e(str, "getRunningAppInfoBelowL throwable:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: f */
    private static List<C1161b> m19607f(Context context) {
        HashMap hashMap = new HashMap();
        List<C1162c> a = C1169c.m19605a(1);
        if (a == null) {
            return new ArrayList(hashMap.values());
        }
        for (C1162c cVar : a) {
            C1161b c = m19613c(context, cVar.f6028d);
            if (c != null) {
                hashMap.put(c.f6020b, c);
            }
        }
        return new ArrayList(hashMap.values());
    }

    /* renamed from: g */
    private static boolean m19606g(Context context) {
        return System.currentTimeMillis() - C1229b.m19173f(context, f6065a) >= C1199a.m19304a().m19296c(f6065a);
    }
}
