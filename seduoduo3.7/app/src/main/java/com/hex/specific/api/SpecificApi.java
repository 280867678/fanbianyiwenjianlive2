package com.hex.specific.api;

import com.google.gson.JsonObject;
import com.hex.wanshiwu.util.MD5;

/* loaded from: classes2.dex */
public class SpecificApi {
    /* renamed from: a */
    public static JsonObject m14987a(String str, String str2, String str3, String str4) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("username", str);
        jsonObject.m15404a("userpwd", str2);
        jsonObject.m15404a("imei", str3);
        jsonObject.m15404a("devno", str4);
        long currentTimeMillis = System.currentTimeMillis();
        jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
        jsonObject.m15404a("check", MD5.m14692a(str + str2 + str4 + str3 + currentTimeMillis + "##@222://EQ1R35|"));
        return jsonObject;
    }

    /* renamed from: b */
    public static JsonObject m14986b(String str, String str2, String str3, String str4) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("username", str);
        jsonObject.m15404a("userpwd", str2);
        jsonObject.m15404a("imei", str3);
        jsonObject.m15404a("devno", str4);
        jsonObject.m15404a("ivc", "sdd");
        long currentTimeMillis = System.currentTimeMillis();
        jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
        jsonObject.m15404a("check", MD5.m14692a(str + str2 + str4 + str3 + "sdd" + currentTimeMillis + "##@222://EQ1R35|"));
        return jsonObject;
    }
}
