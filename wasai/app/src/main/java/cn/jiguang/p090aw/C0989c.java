package cn.jiguang.p090aw;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p089av.C0982a;
import cn.jiguang.p089av.C0983b;
import cn.jiguang.p089av.C0984c;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.service.DownloadProvider;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.aw.c */
/* loaded from: classes.dex */
public class C0989c {
    /* renamed from: a */
    public static Bundle m20618a(HashMap<String, String> hashMap) {
        if (hashMap == null || hashMap.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (String str : hashMap.keySet()) {
            bundle.putString(str, hashMap.get(str));
        }
        return bundle;
    }

    /* renamed from: a */
    public static C0984c m20625a(Context context, String str) {
        try {
            return new C0984c(str, "", context.getPackageManager().getApplicationInfo(str, 0).targetSdkVersion);
        } catch (Throwable th) {
            C0972a.m20675e("JWakeHelper", "getWakeTarget throwable:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static String m20617a(List<C0984c> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).f5419a;
            String str2 = list.get(i).f5420b;
            sb.append(str);
            sb.append("|");
            sb.append(str2);
            sb.append("$");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static HashMap<String, C0984c> m20627a(Context context) {
        C0984c a;
        try {
            HashMap<String, C0984c> hashMap = new HashMap<>();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.DaemonService");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (!(queryIntentServices == null || queryIntentServices.size() == 0)) {
                for (int i = 0; i < queryIntentServices.size(); i++) {
                    ServiceInfo serviceInfo = queryIntentServices.get(i).serviceInfo;
                    String str = serviceInfo.name;
                    String str2 = serviceInfo.packageName;
                    if (str != null && str2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && serviceInfo.exported && serviceInfo.enabled && !context.getPackageName().equals(str2) && (a = C0986a.m20644a(context, packageManager, str2, str)) != null) {
                        C0972a.m20678b("JWakeHelper", "wakeTarget:" + a.toString());
                        hashMap.put(a.f5419a, a);
                    }
                }
                return hashMap;
            }
            return null;
        } catch (Throwable th) {
            C0972a.m20675e("JWakeHelper", "getWakeTargetMap throwable:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static HashMap<String, C0984c> m20624a(Context context, HashMap<String, C0984c> hashMap) {
        try {
            HashMap<String, C0984c> hashMap2 = new HashMap<>();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.PushService");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (!(queryIntentServices == null || queryIntentServices.size() == 0)) {
                for (int i = 0; i < queryIntentServices.size(); i++) {
                    ServiceInfo serviceInfo = queryIntentServices.get(i).serviceInfo;
                    String str = serviceInfo.name;
                    String str2 = serviceInfo.packageName;
                    if (str != null && str2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && ((hashMap == null || !hashMap.containsKey(str2)) && !context.getPackageName().equals(str2))) {
                        int checkPermission = packageManager.checkPermission(str2 + JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX, str2);
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str2, 128);
                        if (!(applicationInfo == null || applicationInfo.metaData == null)) {
                            String b = C1232d.m19111b(context);
                            if (checkPermission == 0 && !TextUtils.isEmpty(b) && b.length() == 24 && !context.getPackageName().equals(applicationInfo.packageName)) {
                                C0984c cVar = new C0984c(str2, "", applicationInfo.targetSdkVersion);
                                ComponentInfo a = C1232d.m19124a(context, str2, (Class<?>) DownloadProvider.class);
                                if (a instanceof ProviderInfo) {
                                    ProviderInfo providerInfo = (ProviderInfo) a;
                                    if (providerInfo.exported && providerInfo.enabled && providerInfo.authority != null) {
                                        if (TextUtils.equals(str2 + ".DownloadProvider", providerInfo.authority)) {
                                            cVar.f5422d = providerInfo.authority;
                                        }
                                    }
                                }
                                hashMap2.put(cVar.f5419a, cVar);
                            }
                        }
                    }
                }
                C0972a.m20678b("JWakeHelper", "getWakeAppListWithoutDService:" + hashMap2.toString());
                return hashMap2;
            }
            return null;
        } catch (Throwable th) {
            C0972a.m20675e("JWakeHelper", "getWakeAppListWithoutDService throwable:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static List<C0984c> m20623a(Context context, List<C0984c> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            try {
                list.get(i).f5421c = context.getPackageManager().getApplicationInfo(list.get(i).f5419a, 128).targetSdkVersion;
            } catch (Throwable unused) {
            }
        }
        return list;
    }

    /* renamed from: a */
    public static List<String> m20620a(C0982a aVar, List<String> list) {
        return aVar == null ? list : m20608c(aVar, m20613b(aVar, list));
    }

    /* renamed from: a */
    public static List<C0984c> m20619a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\$");
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            String[] split2 = str2.split("\\|");
            String str3 = split2[0];
            String str4 = split2[1];
            C0984c cVar = new C0984c();
            cVar.f5419a = str3;
            cVar.f5420b = str4;
            cVar.f5427i = 1;
            cVar.f5425g = 4;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    /* renamed from: a */
    private static List<String> m20616a(List<String> list, List<String> list2) {
        return m20615a(list, list2, false);
    }

    /* renamed from: a */
    private static List<String> m20615a(List<String> list, List<String> list2, boolean z) {
        if (list == null || list.size() == 0) {
            return list2;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list2) {
            if (list.contains(str)) {
                if (z) {
                    C0972a.m20678b("JWakeHelper", str + " in the white list");
                    arrayList.add(str);
                } else {
                    C0972a.m20678b("JWakeHelper", str + " in the black list");
                }
            }
            if (!z) {
                C0972a.m20678b("JWakeHelper", str + " not in the global black list");
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static JSONArray m20622a(Context context, JSONArray jSONArray) {
        Map hashMap;
        Integer valueOf;
        if (jSONArray == null) {
            return jSONArray;
        }
        try {
            if (jSONArray.length() <= 0) {
                return jSONArray;
            }
            HashMap hashMap2 = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String optString = jSONObject.optString("type");
                if ("aa3".equals(optString)) {
                    JSONArray optJSONArray = jSONObject.optJSONArray("target");
                    if (optJSONArray == null || optJSONArray.length() <= 0) {
                        break;
                    }
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                        String optString2 = optJSONObject.optString("package");
                        JSONArray jSONArray2 = optJSONObject.getJSONArray("data");
                        if (jSONArray2 != null) {
                            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                                if (jSONObject2 != null) {
                                    int i4 = jSONObject2.getInt("wake_type");
                                    int i5 = jSONObject2.getInt("wake_status");
                                    if (hashMap2.containsKey(optString2)) {
                                        Map map = (Map) hashMap2.get(optString2);
                                        if (map.containsKey(Integer.valueOf(i4))) {
                                            hashMap = (Map) map.get(Integer.valueOf(i4));
                                            if (hashMap.containsKey(Integer.valueOf(i5))) {
                                                hashMap.put(Integer.valueOf(i5), Integer.valueOf(((Integer) hashMap.get(Integer.valueOf(i5))).intValue() + 1));
                                            } else {
                                                hashMap.put(Integer.valueOf(i5), 1);
                                            }
                                            valueOf = Integer.valueOf(i4);
                                        } else {
                                            hashMap = new HashMap();
                                            hashMap.put(Integer.valueOf(i5), 1);
                                            valueOf = Integer.valueOf(i4);
                                        }
                                        map.put(valueOf, hashMap);
                                        hashMap2.put(optString2, map);
                                    } else {
                                        HashMap hashMap3 = new HashMap();
                                        hashMap3.put(Integer.valueOf(i5), 1);
                                        HashMap hashMap4 = new HashMap();
                                        hashMap4.put(Integer.valueOf(i4), hashMap3);
                                        hashMap2.put(optString2, hashMap4);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    C0972a.m20675e("JWakeHelper", "unkown type :" + optString);
                }
            }
            JSONArray jSONArray3 = new JSONArray();
            JSONArray jSONArray4 = new JSONArray();
            for (Map.Entry entry : hashMap2.entrySet()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("p", entry.getKey());
                JSONArray jSONArray5 = new JSONArray();
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    Integer num = (Integer) entry2.getKey();
                    Map map2 = (Map) entry2.getValue();
                    int intValue = map2.containsKey(1) ? ((Integer) map2.get(1)).intValue() : 0;
                    int intValue2 = map2.containsKey(101) ? ((Integer) map2.get(101)).intValue() : 0;
                    int intValue3 = map2.containsKey(102) ? ((Integer) map2.get(102)).intValue() : 0;
                    int intValue4 = map2.containsKey(103) ? ((Integer) map2.get(103)).intValue() : 0;
                    jSONArray5.put(num + "_" + (intValue + intValue2 + intValue3 + intValue4) + "_" + intValue + "_" + intValue2 + "_" + intValue3 + "_" + intValue4);
                }
                jSONObject3.put("d", jSONArray5);
                jSONArray4.put(jSONObject3);
            }
            if (jSONArray4.length() > 0) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("t", jSONArray4);
                jSONObject4.put("itime", C1232d.m19087h(context));
                jSONObject4.put("type", "aa3");
                jSONArray3.put(jSONObject4);
            }
            return jSONArray3.length() > 0 ? jSONArray3 : jSONArray;
        } catch (Throwable th) {
            C0972a.m20674f("JWakeHelper", "merge wake json failed:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static void m20626a(Context context, C0982a aVar, List<C0983b> list) {
        if (aVar.f5413t) {
            JSONObject b = m20611b(list);
            C0972a.m20678b("JWakeHelper", "wake json:" + b);
            m20621a(context, b);
            return;
        }
        C0972a.m20675e("JWakeHelper", "server set do not report wake data,give up save");
    }

    /* renamed from: a */
    private static void m20621a(Context context, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                C0972a.m20678b("JWakeHelper", "save wake data : " + jSONObject.toString());
                jSONObject.put("itime", C1232d.m19087h(context));
                jSONObject.put("type", "aa3");
                synchronized ("wake_cache_v2.json") {
                    JSONObject a = C1295c.m18815a(context, "wake_cache_v2.json");
                    if (a == null) {
                        a = new JSONObject();
                    }
                    JSONArray optJSONArray = a.optJSONArray("content");
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    optJSONArray.put(jSONObject);
                    a.put("content", optJSONArray);
                    C1295c.m18813a(context, "wake_cache_v2.json", a);
                }
            } catch (Throwable th) {
                C0972a.m20675e("JWakeHelper", "saveWakeData failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static String m20612b(HashMap<String, String> hashMap) {
        if (hashMap == null || hashMap.isEmpty()) {
            return null;
        }
        Uri.Builder builder = new Uri.Builder();
        for (String str : hashMap.keySet()) {
            builder.appendQueryParameter(str, hashMap.get(str));
        }
        return builder.toString();
    }

    /* renamed from: b */
    private static List<String> m20613b(C0982a aVar, List<String> list) {
        if (TextUtils.isEmpty(aVar.f5407n) || aVar.f5407n.equals("disable")) {
            return list;
        }
        List<String> list2 = aVar.f5408o;
        String str = aVar.f5407n;
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -1321148966) {
            if (hashCode == 1942574248 && str.equals("include")) {
                c = 1;
            }
        } else if (str.equals(SocialConstants.PARAM_EXCLUDE)) {
            c = 0;
        }
        switch (c) {
            case 0:
                return m20616a(list2, list);
            case 1:
                return m20610b(list2, list);
            default:
                return list;
        }
    }

    /* renamed from: b */
    private static List<String> m20610b(List<String> list, List<String> list2) {
        return m20615a(list, list2, true);
    }

    /* renamed from: b */
    public static JSONArray m20614b(Context context) {
        JSONObject a;
        synchronized ("wake_cache_v2.json") {
            a = C1295c.m18815a(context, "wake_cache_v2.json");
        }
        if (a == null) {
            a = new JSONObject();
        }
        JSONArray optJSONArray = a.optJSONArray("content");
        if (optJSONArray != null && optJSONArray.length() != 0) {
            return m20622a(context, optJSONArray);
        }
        C0972a.m20678b("JWakeHelper", "no save data");
        return null;
    }

    /* renamed from: b */
    private static JSONObject m20611b(List<C0983b> list) {
        if (list == null || list.size() == 0) {
            C0972a.m20678b("JWakeHelper", "wakeUpResult is empty, no need report");
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (C0983b bVar : list) {
            try {
                if (bVar.f5418b != null && !bVar.f5418b.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("package", bVar.f5417a);
                    JSONArray jSONArray2 = new JSONArray();
                    HashMap<Integer, Integer> hashMap = bVar.f5418b;
                    for (Integer num : hashMap.keySet()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("wake_type", num);
                        jSONObject2.put("wake_status", hashMap.get(num));
                        jSONArray2.put(jSONObject2);
                    }
                    jSONObject.put("package", bVar.f5417a);
                    jSONObject.put("data", jSONArray2);
                    jSONArray.put(jSONObject);
                }
            } catch (Throwable th) {
                C0972a.m20673g("JWakeHelper", "formatReportData:" + th);
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("target", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject3;
    }

    /* renamed from: c */
    private static List<String> m20608c(C0982a aVar, List<String> list) {
        return m20616a(aVar.f5409p, list);
    }

    /* renamed from: c */
    public static void m20609c(Context context) {
        synchronized ("wake_cache_v2.json") {
            C1295c.m18814a(context, "wake_cache_v2.json", (String) null);
        }
    }
}
