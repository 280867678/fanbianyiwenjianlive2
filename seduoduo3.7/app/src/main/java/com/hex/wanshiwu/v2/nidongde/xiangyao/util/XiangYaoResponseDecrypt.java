package com.hex.wanshiwu.v2.nidongde.xiangyao.util;

import org.json.JSONObject;

/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.util.XiangYaoResponseDecrypt */
/* loaded from: classes2.dex */
public class XiangYaoResponseDecrypt {
    /* renamed from: a */
    public static String m10158a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new String(XiangYao_Base64Utils.m10153a(str)));
            return XiangYao_AESUtils.m10157a(jSONObject.getString("value"), XiangYao_Base64Utils.m10153a("I9pVM912U7p8o6cAa5lo+9Z2jjSBtUtdxhvu0ibHavQ="), XiangYao_Base64Utils.m10153a(jSONObject.getString("iv")));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
