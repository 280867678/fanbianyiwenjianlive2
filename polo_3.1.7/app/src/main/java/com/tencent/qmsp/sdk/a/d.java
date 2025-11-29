package com.tencent.qmsp.sdk.a;

import android.os.Build;
import e.u.d.a.a.a;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class d {
    public static JSONObject a(int i2) {
        String appID;
        String devId;
        String uid;
        String qImeiVer;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(e.a(0), i2);
            String a2 = e.a(1);
            appID = a.getAppID();
            jSONObject.put(a2, appID);
            String a3 = e.a(2);
            devId = a.getDevId();
            jSONObject.put(a3, devId);
            String a4 = e.a(3);
            uid = a.getUid();
            jSONObject.put(a4, uid);
            String a5 = e.a(4);
            qImeiVer = a.getQImeiVer();
            jSONObject.put(a5, qImeiVer);
            jSONObject.put(e.a(5), Build.VERSION.SDK_INT);
            jSONObject.put(e.a(6), c.c());
            jSONObject.put(e.a(7), c.d());
            jSONObject.put(e.a(8), System.currentTimeMillis());
            jSONObject.put(e.a(9), 1);
            jSONObject.put(e.a(10), c.g() ? "1" : "0");
            jSONObject.put(e.a(11), "");
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
