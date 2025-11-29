package com.xiaomi.push;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.tencent.open.SocialConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.dv */
/* loaded from: classes2.dex */
public class C6434dv {
    /* renamed from: a */
    public static Uri m2110a(String str, String str2) {
        return Uri.parse("content://" + str).buildUpon().appendPath(str2).build();
    }

    /* renamed from: a */
    public static String m2111a(String str) {
        return Base64.encodeToString(C6347bm.m2519a(str), 2);
    }

    /* renamed from: a */
    public static String m2109a(HashMap<String, String> hashMap) {
        if (hashMap == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : hashMap.keySet()) {
                jSONObject.put(str, hashMap.get(str));
            }
        } catch (JSONException e) {
            AbstractC6188c.m3170a(e);
        }
        return jSONObject.toString();
    }

    /* renamed from: b */
    public static String m2108b(String str) {
        return C6347bm.m2515a(Base64.decode(str, 2));
    }

    /* renamed from: b */
    public static String m2107b(HashMap<String, String> hashMap) {
        HashMap hashMap2 = new HashMap();
        if (hashMap != null) {
            hashMap2.put("event_type", hashMap.get("event_type") + "");
            hashMap2.put(SocialConstants.PARAM_COMMENT, hashMap.get(SocialConstants.PARAM_COMMENT) + "");
            String str = hashMap.get("awake_info");
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    hashMap2.put("__planId__", String.valueOf(jSONObject.opt("__planId__")));
                    hashMap2.put("flow_id", String.valueOf(jSONObject.opt("flow_id")));
                    hashMap2.put("jobkey", String.valueOf(jSONObject.opt("jobkey")));
                    hashMap2.put(JThirdPlatFormInterface.KEY_MSG_ID, String.valueOf(jSONObject.opt(JThirdPlatFormInterface.KEY_MSG_ID)));
                    hashMap2.put("A", String.valueOf(jSONObject.opt("awake_app")));
                    hashMap2.put("B", String.valueOf(jSONObject.opt("awakened_app")));
                    hashMap2.put("module", String.valueOf(jSONObject.opt("awake_type")));
                } catch (JSONException e) {
                    AbstractC6188c.m3170a(e);
                }
            }
        }
        return m2109a(hashMap2);
    }
}
