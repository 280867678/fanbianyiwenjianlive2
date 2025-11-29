package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.tomatolive.library.utils.LogConstants;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16790am;
import com.xiaomi.push.C17072ja;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.service.C17219s;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.xiaomi.mipush.sdk.ba */
/* loaded from: classes3.dex */
public class C16720ba {

    /* renamed from: a */
    private static HashMap<String, String> f52549a = new HashMap<>();

    /* renamed from: a */
    public static MiPushMessage m21715a(String str) {
        MiPushMessage miPushMessage = new MiPushMessage();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("messageId")) {
                    miPushMessage.setMessageId(jSONObject.getString("messageId"));
                }
                if (jSONObject.has("description")) {
                    miPushMessage.setDescription(jSONObject.getString("description"));
                }
                if (jSONObject.has("title")) {
                    miPushMessage.setTitle(jSONObject.getString("title"));
                }
                if (jSONObject.has(C16398a.f51310e)) {
                    miPushMessage.setContent(jSONObject.getString(C16398a.f51310e));
                }
                if (jSONObject.has("passThrough")) {
                    miPushMessage.setPassThrough(jSONObject.getInt("passThrough"));
                }
                if (jSONObject.has("notifyType")) {
                    miPushMessage.setNotifyType(jSONObject.getInt("notifyType"));
                }
                if (jSONObject.has(LogConstants.MESSAGE_TYPE)) {
                    miPushMessage.setMessageType(jSONObject.getInt(LogConstants.MESSAGE_TYPE));
                }
                if (jSONObject.has("alias")) {
                    miPushMessage.setAlias(jSONObject.getString("alias"));
                }
                if (jSONObject.has("topic")) {
                    miPushMessage.setTopic(jSONObject.getString("topic"));
                }
                if (jSONObject.has("user_account")) {
                    miPushMessage.setUserAccount(jSONObject.getString("user_account"));
                }
                if (jSONObject.has("notifyId")) {
                    miPushMessage.setNotifyId(jSONObject.getInt("notifyId"));
                }
                if (jSONObject.has("category")) {
                    miPushMessage.setCategory(jSONObject.getString("category"));
                }
                if (jSONObject.has("isNotified")) {
                    miPushMessage.setNotified(jSONObject.getBoolean("isNotified"));
                }
                if (jSONObject.has("extra")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("extra");
                    Iterator<String> keys = jSONObject2.keys();
                    HashMap hashMap = new HashMap();
                    while (keys != null && keys.hasNext()) {
                        String next = keys.next();
                        hashMap.put(next, jSONObject2.getString(next));
                    }
                    if (hashMap.size() > 0) {
                        miPushMessage.setExtra(hashMap);
                    }
                }
            } catch (Exception e) {
                AbstractC16662c.m22013d(e.toString());
            }
        }
        return miPushMessage;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static synchronized String m21719a(Context context, String str) {
        String str2;
        synchronized (C16720ba.class) {
            str2 = f52549a.get(str);
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
        }
        return str2;
    }

    /* renamed from: a */
    public static String m21717a(EnumC16739e eVar) {
        int i = C16722bc.f52553a[eVar.ordinal()];
        if (i == 1) {
            return "hms_push_token";
        }
        if (i == 2) {
            return "fcm_push_token";
        }
        if (i == 3) {
            return "cos_push_token";
        }
        if (i != 4) {
            return null;
        }
        return "ftos_push_token";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21722a(Context context) {
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String a = m21717a(EnumC16739e.ASSEMBLE_PUSH_HUAWEI);
        String a2 = m21717a(EnumC16739e.ASSEMBLE_PUSH_FCM);
        if (!TextUtils.isEmpty(sharedPreferences.getString(a, "")) && TextUtils.isEmpty(sharedPreferences.getString(a2, ""))) {
            z = true;
        }
        if (z) {
            C16702al.m21843a(context).m21844a(2, a);
        }
    }

    /* renamed from: a */
    public static void m21721a(Context context, EnumC16739e eVar) {
        String a = m21717a(eVar);
        if (!TextUtils.isEmpty(a)) {
            C17072ja.m19651a(context.getSharedPreferences("mipush_extra", 0).edit().putString(a, ""));
        }
    }

    /* renamed from: a */
    public static void m21720a(Context context, EnumC16739e eVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
            String a = m21717a(eVar);
            if (TextUtils.isEmpty(a)) {
                AbstractC16662c.m22023a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
                return;
            }
            String string = sharedPreferences.getString(a, "");
            if (TextUtils.isEmpty(string) || !str.equals(string)) {
                AbstractC16662c.m22023a("ASSEMBLE_PUSH : send token upload");
                m21716a(eVar, str);
                EnumC16711at c = C16723bd.m21700c(eVar);
                if (c != null) {
                    C16702al.m21843a(context).m21826a((String) null, c, eVar);
                    return;
                }
                return;
            }
            AbstractC16662c.m22023a("ASSEMBLE_PUSH : do not need to send token");
        }
    }

    /* renamed from: a */
    public static void m21718a(Intent intent) {
        Bundle extras;
        if (intent != null && (extras = intent.getExtras()) != null && extras.containsKey("pushMsg")) {
            intent.putExtra(C16770w.f52692j, m21715a(extras.getString("pushMsg")));
        }
    }

    /* renamed from: a */
    private static synchronized void m21716a(EnumC16739e eVar, String str) {
        synchronized (C16720ba.class) {
            String a = m21717a(eVar);
            if (TextUtils.isEmpty(a)) {
                AbstractC16662c.m22023a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            } else if (TextUtils.isEmpty(str)) {
                AbstractC16662c.m22023a("ASSEMBLE_PUSH : token is null");
            } else {
                f52549a.put(a, str);
            }
        }
    }

    /* renamed from: a */
    public static void m21714a(String str, int i) {
        C16761s.m21531a("hms_push_error", str, 1L, "error code = " + i);
    }

    /* renamed from: b */
    public static String m21710b(EnumC16739e eVar) {
        int i = C16722bc.f52553a[eVar.ordinal()];
        if (i == 1) {
            return "hms_push_error";
        }
        if (i == 2) {
            return "fcm_push_error";
        }
        if (i == 3) {
            return "cos_push_error";
        }
        if (i != 4) {
            return null;
        }
        return "ftos_push_error";
    }

    /* renamed from: b */
    public static void m21711b(Context context, EnumC16739e eVar, String str) {
        C17088m.m19613a(context).m19607a(new RunnableC16721bb(str, context, eVar));
    }

    /* renamed from: b */
    public static boolean m21713b(Context context) {
        if (context == null) {
            return false;
        }
        return C16790am.m21398c(context);
    }

    /* renamed from: b */
    public static boolean m21712b(Context context, EnumC16739e eVar) {
        if (C16723bd.m21701b(eVar) != null) {
            return C17219s.m19098a(context).m19099a(C16723bd.m21701b(eVar).m20262a(), true);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public static PushMessageReceiver m21709c(Context context) {
        ResolveInfo resolveInfo;
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (queryBroadcastReceivers != null) {
                Iterator<ResolveInfo> it2 = queryBroadcastReceivers.iterator();
                while (it2.hasNext()) {
                    resolveInfo = it2.next();
                    if (resolveInfo.activityInfo != null && resolveInfo.activityInfo.packageName.equals(context.getPackageName())) {
                        break;
                    }
                }
            }
            resolveInfo = null;
            if (resolveInfo != null) {
                return (PushMessageReceiver) C17076je.m19647a(context, resolveInfo.activityInfo.name).newInstance();
            }
            return null;
        } catch (Exception e) {
            AbstractC16662c.m22013d(e.toString());
            return null;
        }
    }

    /* renamed from: c */
    public static HashMap<String, String> m21708c(Context context, EnumC16739e eVar) {
        StringBuilder sb;
        EnumC16696af afVar;
        HashMap<String, String> hashMap = new HashMap<>();
        String a = m21717a(eVar);
        if (TextUtils.isEmpty(a)) {
            return hashMap;
        }
        int i = C16722bc.f52553a[eVar.ordinal()];
        String str = null;
        ApplicationInfo applicationInfo = null;
        if (i != 1) {
            if (i == 2) {
                sb = new StringBuilder();
                sb.append("brand:");
                afVar = EnumC16696af.FCM;
            } else if (i == 3) {
                sb = new StringBuilder();
                sb.append("brand:");
                afVar = EnumC16696af.OPPO;
            } else if (i == 4) {
                sb = new StringBuilder();
                sb.append("brand:");
                afVar = EnumC16696af.VIVO;
            }
            sb.append(afVar.name());
            sb.append(C16737c.f52580J);
            sb.append("token");
            sb.append(C16737c.f52579I);
            sb.append(m21719a(context, a));
            sb.append(C16737c.f52580J);
            sb.append("package_name");
            sb.append(C16737c.f52579I);
            sb.append(context.getPackageName());
            str = sb.toString();
        } else {
            try {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            } catch (Exception e) {
                AbstractC16662c.m22013d(e.toString());
            }
            int i2 = -1;
            if (applicationInfo != null) {
                i2 = applicationInfo.metaData.getInt(C16737c.f52581K);
            }
            str = "brand:" + C16726bf.m21698a(context).name() + C16737c.f52580J + "token" + C16737c.f52579I + m21719a(context, a) + C16737c.f52580J + "package_name" + C16737c.f52579I + context.getPackageName() + C16737c.f52580J + "app_id" + C16737c.f52579I + i2;
        }
        hashMap.put(C16737c.f52574D, str);
        return hashMap;
    }

    /* renamed from: d */
    public static void m21706d(Context context) {
        C16716ax.m21743a(context).mo21744a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static synchronized void m21705d(Context context, EnumC16739e eVar, String str) {
        synchronized (C16720ba.class) {
            String a = m21717a(eVar);
            if (TextUtils.isEmpty(a)) {
                AbstractC16662c.m22023a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
                return;
            }
            C17072ja.m19651a(context.getSharedPreferences("mipush_extra", 0).edit().putString(a, str));
            AbstractC16662c.m22023a("ASSEMBLE_PUSH : update sp file success!  " + str);
        }
    }

    /* renamed from: e */
    public static void m21704e(Context context) {
        C16716ax.m21743a(context).mo21737b();
    }
}
