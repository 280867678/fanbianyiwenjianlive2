package com.tencent.qmsp.sdk.p040a;

import android.os.Build;
import org.json.JSONObject;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.a.d */
/* loaded from: classes2.dex */
public class C3482d {
    /* renamed from: a */
    public static JSONObject m12380a(int i) {
        String appID;
        String devId;
        String uid;
        String qImeiVer;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C3483e.m12379a(0), i);
            String a = C3483e.m12379a(1);
            appID = AbstractC6080a.getAppID();
            jSONObject.put(a, appID);
            String a2 = C3483e.m12379a(2);
            devId = AbstractC6080a.getDevId();
            jSONObject.put(a2, devId);
            String a3 = C3483e.m12379a(3);
            uid = AbstractC6080a.getUid();
            jSONObject.put(a3, uid);
            String a4 = C3483e.m12379a(4);
            qImeiVer = AbstractC6080a.getQImeiVer();
            jSONObject.put(a4, qImeiVer);
            jSONObject.put(C3483e.m12379a(5), Build.VERSION.SDK_INT);
            jSONObject.put(C3483e.m12379a(6), C3481c.m12385c());
            jSONObject.put(C3483e.m12379a(7), C3481c.m12384d());
            jSONObject.put(C3483e.m12379a(8), System.currentTimeMillis());
            jSONObject.put(C3483e.m12379a(9), 1);
            jSONObject.put(C3483e.m12379a(10), C3481c.m12381g() ? "1" : "0");
            jSONObject.put(C3483e.m12379a(11), "");
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
