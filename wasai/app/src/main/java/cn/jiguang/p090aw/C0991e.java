package cn.jiguang.p090aw;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p118h.C1198a;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import cn.jpush.android.service.WakedResultReceiver;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.aw.e */
/* loaded from: classes.dex */
public class C0991e {

    /* renamed from: a */
    public static boolean f5439a = false;

    /* renamed from: b */
    private static WakedResultReceiver f5440b;

    /* renamed from: a */
    public static JSONArray m20606a(Context context) {
        JSONObject a;
        synchronized ("waked_cache_v2.json") {
            a = C1295c.m18815a(context, "waked_cache_v2.json");
        }
        if (a == null) {
            a = new JSONObject();
        }
        JSONArray optJSONArray = a.optJSONArray("content");
        if (optJSONArray != null && optJSONArray.length() != 0) {
            return m20602a(context, optJSONArray);
        }
        C0972a.m20678b("JWakedHelper", "no save data");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fc A[Catch: Throwable -> 0x0243, TryCatch #0 {Throwable -> 0x0243, blocks: (B:3:0x0002, B:6:0x000a, B:7:0x0011, B:9:0x0017, B:11:0x0029, B:14:0x0032, B:15:0x004a, B:19:0x005d, B:21:0x006a, B:23:0x007a, B:25:0x008a, B:26:0x0099, B:27:0x009d, B:28:0x00a2, B:29:0x00a6, B:30:0x00aa, B:31:0x00bb, B:32:0x00bf, B:33:0x00da, B:35:0x00fc, B:37:0x010d, B:38:0x0110, B:39:0x0114, B:40:0x012b, B:42:0x0131, B:43:0x0174, B:45:0x017a, B:47:0x01c4, B:49:0x01d2, B:51:0x01da, B:53:0x01e8, B:54:0x0213, B:55:0x021d, B:57:0x0223, B:58:0x023b), top: B:66:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0110 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONArray m20602a(android.content.Context r13, org.json.JSONArray r14) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p090aw.C0991e.m20602a(android.content.Context, org.json.JSONArray):org.json.JSONArray");
    }

    /* renamed from: a */
    private static JSONObject m20600a(String str, int i, boolean z) {
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("wake_type", i);
            jSONObject.put("package", str);
            jSONObject.put("app_alive", z);
            return jSONObject;
        } catch (Throwable th) {
            C0972a.m20675e("JWakedHelper", "packageWakedJson error:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static void m20605a(Context context, int i) {
        if (context == null) {
            C0972a.m20675e("JWakedHelper", "context is null,can not notify waked");
            return;
        }
        f5440b = m20594e(context);
        if (f5440b == null) {
            C0972a.m20675e("JWakedHelper", "waked receiver is null");
            return;
        }
        HashMap hashMap = new HashMap(2);
        hashMap.put("1", context);
        hashMap.put("2", Integer.valueOf(i));
        f5440b.onWakeMap(hashMap);
    }

    /* renamed from: a */
    public static void m20604a(final Context context, final Bundle bundle, final int i) {
        try {
            C0972a.m20678b("JWakedHelper", "executeWakedAction.");
            m20605a(context, i);
            C1232d.m19117a(new AbstractRunnableC1233e() { // from class: cn.jiguang.aw.e.1
                @Override // cn.jiguang.p125o.AbstractRunnableC1233e
                /* renamed from: a */
                public void mo18816a() {
                    C0991e.m20596c(context, bundle, i);
                }
            });
            C1198a.m19307a(context, 2);
        } catch (Throwable th) {
            C0972a.m20678b("JWakedHelper", "executeWakedAction failed:" + th.getLocalizedMessage());
        }
    }

    /* renamed from: a */
    public static void m20603a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("di", str);
                synchronized ("di.json") {
                    JSONObject a = C1295c.m18815a(context, "di.json");
                    if (a == null) {
                        a = new JSONObject();
                    }
                    JSONArray optJSONArray = a.optJSONArray("content");
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    optJSONArray.put(jSONObject);
                    a.put("content", optJSONArray);
                    C1295c.m18813a(context, "di.json", a);
                    C0972a.m20678b("JWakedHelper", "save di is: " + str + ", success!");
                }
            } catch (Throwable th) {
                C0972a.m20675e("JWakedHelper", "saveDId failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    private static void m20601a(Context context, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                C0972a.m20678b("JWakedHelper", "save waked data : " + jSONObject.toString());
                jSONObject.put("itime", C1232d.m19087h(context));
                jSONObject.put("type", "aat3");
                synchronized ("waked_cache_v2.json") {
                    JSONObject a = C1295c.m18815a(context, "waked_cache_v2.json");
                    if (a == null) {
                        a = new JSONObject();
                    }
                    JSONArray optJSONArray = a.optJSONArray("content");
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    optJSONArray.put(jSONObject);
                    a.put("content", optJSONArray);
                    C1295c.m18813a(context, "waked_cache_v2.json", a);
                }
            } catch (Throwable th) {
                C0972a.m20675e("JWakedHelper", "saveWakedData failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static JSONArray m20599b(Context context) {
        JSONObject a;
        synchronized ("di.json") {
            a = C1295c.m18815a(context, "di.json");
        }
        if (a == null) {
            a = new JSONObject();
        }
        JSONArray optJSONArray = a.optJSONArray("content");
        if (optJSONArray != null && optJSONArray.length() != 0) {
            return optJSONArray;
        }
        C0972a.m20678b("JWakedHelper", "no save data");
        return null;
    }

    /* renamed from: c */
    public static void m20597c(Context context) {
        synchronized ("di.json") {
            C1295c.m18814a(context, "di.json", (String) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m20596c(Context context, Bundle bundle, int i) {
        String str;
        String str2;
        if (bundle == null) {
            str = "JWakedHelper";
            str2 = "bundle is null,give up save";
        } else if (!C0987b.m20629b(context).f5414u) {
            str = "JWakedHelper";
            str2 = "server set do not report waked data,give up save";
        } else {
            String string = bundle.getString("from_package");
            if (string == null) {
                string = "";
            }
            JSONObject a = m20600a(string, i, f5439a);
            f5439a = true;
            if (a != null) {
                try {
                    String string2 = bundle.getString("jg_extras");
                    if (!TextUtils.isEmpty(string2)) {
                        a.put("jg_extras", string2);
                    }
                } catch (Throwable th) {
                    C0972a.m20675e("JWakedHelper", "save waked extras error:" + th.getMessage());
                }
                m20601a(context, a);
                return;
            }
            return;
        }
        C0972a.m20675e(str, str2);
    }

    /* renamed from: d */
    public static void m20595d(Context context) {
        synchronized ("waked_cache_v2.json") {
            C1295c.m18814a(context, "waked_cache_v2.json", (String) null);
        }
    }

    /* renamed from: e */
    private static WakedResultReceiver m20594e(Context context) {
        WakedResultReceiver wakedResultReceiver = f5440b;
        if (wakedResultReceiver != null) {
            return wakedResultReceiver;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.WakedReceiver");
            intent.setPackage(context.getPackageName());
            intent.addCategory(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers == null || queryBroadcastReceivers.size() == 0) {
                return null;
            }
            return (WakedResultReceiver) Class.forName(queryBroadcastReceivers.get(0).activityInfo.name).newInstance();
        } catch (Throwable th) {
            C0972a.m20675e("JWakedHelper", "find waked receiver throwable:" + th.getMessage());
            return null;
        }
    }
}
