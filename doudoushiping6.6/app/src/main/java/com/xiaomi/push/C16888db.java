package com.xiaomi.push;

import android.net.Uri;
import android.support.p014f.C0460a;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.db */
/* loaded from: classes2.dex */
public class C16888db {
    /* renamed from: a */
    public static Uri m20871a(String str, String str2) {
        return Uri.parse("content://" + str).buildUpon().appendPath(str2).build();
    }

    /* renamed from: a */
    public static String m20872a(String str) {
        return Base64.encodeToString(C16800as.m21346c(str), 2);
    }

    /* renamed from: a */
    public static String m20870a(HashMap<String, String> hashMap) {
        if (hashMap == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : hashMap.keySet()) {
                jSONObject.put(str, hashMap.get(str));
            }
        } catch (JSONException e) {
            AbstractC16662c.m22020a(e);
        }
        return jSONObject.toString();
    }

    /* renamed from: b */
    public static String m20869b(String str) {
        return C16800as.m21350a(Base64.decode(str, 2));
    }

    /* renamed from: b */
    public static String m20868b(HashMap<String, String> hashMap) {
        HashMap hashMap2 = new HashMap();
        if (hashMap != null) {
            hashMap2.put("event_type", hashMap.get("event_type") + "");
            hashMap2.put("description", hashMap.get("description") + "");
            String str = hashMap.get("awake_info");
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    hashMap2.put("__planId__", String.valueOf(jSONObject.opt("__planId__")));
                    hashMap2.put("flow_id", String.valueOf(jSONObject.opt("flow_id")));
                    hashMap2.put("jobkey", String.valueOf(jSONObject.opt("jobkey")));
                    hashMap2.put("msg_id", String.valueOf(jSONObject.opt("msg_id")));
                    hashMap2.put(C0460a.f1905ek, String.valueOf(jSONObject.opt("awake_app")));
                    hashMap2.put("B", String.valueOf(jSONObject.opt("awakened_app")));
                    hashMap2.put(C16041ao.f49876d, String.valueOf(jSONObject.opt("awake_type")));
                } catch (JSONException e) {
                    AbstractC16662c.m22020a(e);
                }
            }
        }
        return m20870a(hashMap2);
    }
}
