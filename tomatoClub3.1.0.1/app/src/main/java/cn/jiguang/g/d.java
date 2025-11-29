package cn.jiguang.g;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.a.a.c.h;
import cn.jiguang.a.a.c.k;
import cn.jiguang.d.d.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {
    public static int a(ApplicationInfo applicationInfo) {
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
            return (!str.startsWith("/system/") && applicationInfo.sourceDir.contains(applicationInfo.packageName)) ? 0 : 3;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static ApplicationInfo a(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static List<e> a(int i) {
        boolean z;
        String str;
        String str2;
        String str3;
        ArrayList<String> a = a.a(new String[]{"ps"});
        ArrayList arrayList = new ArrayList();
        if (a == null || a.isEmpty()) {
            return arrayList;
        }
        HashSet hashSet = new HashSet();
        Map<String, Integer> a2 = e.a(a.remove(0));
        for (String str4 : a) {
            e a3 = e.a(str4, a2);
            if (a3 != null) {
                if (i == 3 || !a3.a()) {
                    if (!"ps".equals(a3.a)) {
                        arrayList.add(a3);
                    }
                } else if (a3.b()) {
                    str3 = a3.c;
                    hashSet.add(str3);
                }
            }
        }
        if (i != 1 || hashSet.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (boolean z2 = false; !z2; z2 = z) {
            Iterator it2 = arrayList.iterator();
            z = true;
            while (it2.hasNext()) {
                e eVar = (e) it2.next();
                str = eVar.d;
                if (hashSet.contains(str)) {
                    arrayList2.add(eVar);
                    str2 = eVar.c;
                    hashSet.add(str2);
                    it2.remove();
                    z = false;
                }
            }
        }
        return arrayList2;
    }

    private static List<h> a(Context context) {
        HashMap hashMap = new HashMap();
        for (e eVar : a(1)) {
            h b = b(context, eVar.a);
            if (b != null) {
                hashMap.put(b.b, b);
            }
        }
        return new ArrayList(hashMap.values());
    }

    private static JSONArray a(List<h> list) {
        JSONArray jSONArray = new JSONArray();
        for (h hVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", hVar.a);
                jSONObject.put("pkg", i.a(hVar.b, 128));
                jSONObject.put("ver_name", hVar.c);
                jSONObject.put("ver_code", hVar.d);
                jSONObject.put("install_type", hVar.e);
                jSONArray.put(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return jSONArray;
    }

    public static void a(Context context, int i, int i2) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = null;
        if (i2 > 0) {
            try {
                List<e> a = a(i2);
                jSONArray = new JSONArray();
                for (e eVar : a) {
                    JSONObject a2 = eVar.a(128);
                    if (a2 != null) {
                        jSONArray.put(a2);
                    }
                }
            } catch (Throwable unused) {
                return;
            }
        } else {
            jSONArray = null;
        }
        if (i > 0) {
            jSONArray2 = a(Build.VERSION.SDK_INT < 21 ? b(context) : a(context));
        }
        JSONObject jSONObject = new JSONObject();
        if (jSONArray2 != null && jSONArray2.length() > 0) {
            jSONObject.put("app", jSONArray2);
        }
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONObject.put("process", jSONArray);
        }
        if (jSONObject.length() > 0) {
            x.a(context, jSONObject, "app_running");
            x.a(context, jSONObject);
        }
    }

    private static h b(Context context, String str) {
        try {
            PackageInfo c = c(context, str);
            if (c == null) {
                return null;
            }
            String charSequence = c.applicationInfo.loadLabel(context.getPackageManager()).toString();
            h hVar = new h();
            hVar.a = k.a(charSequence, 30);
            hVar.b = c.packageName;
            hVar.d = c.versionCode;
            hVar.c = c.versionName;
            hVar.e = a(c.applicationInfo);
            return hVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static List<h> b(Context context) {
        ArrayList arrayList = new ArrayList();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        HashSet hashSet = new HashSet();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            String[] strArr = runningAppProcessInfo.pkgList;
            if (strArr != null && strArr.length > 0) {
                Collections.addAll(hashSet, strArr);
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            h b = b(context, (String) it2.next());
            if (b != null) {
                arrayList.add(b);
            }
        }
        return arrayList;
    }

    private static PackageInfo c(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            try {
                int indexOf = str.indexOf(":");
                if (indexOf <= 0) {
                    return null;
                }
                return context.getPackageManager().getPackageInfo(str.substring(0, indexOf), 0);
            } catch (Throwable unused2) {
                return null;
            }
        }
    }
}
