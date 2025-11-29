package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.kq */
/* loaded from: classes.dex */
public final class MapParser {

    /* renamed from: a */
    private StringBuilder f10475a = new StringBuilder();

    /* renamed from: a */
    public final MapLocationModel m14246a(String str, Context context, ResponseEntity jcVar) {
        MapLocationModel knVar = new MapLocationModel("");
        knVar.setErrorCode(7);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") || !jSONObject.has("info")) {
                StringBuilder sb = this.f10475a;
                sb.append("json is error " + str);
            }
            String string = jSONObject.getString("status");
            String string2 = jSONObject.getString("info");
            if (string.equals("0")) {
                StringBuilder sb2 = this.f10475a;
                sb2.append("auth fail:" + string2);
            }
        } catch (Throwable th) {
            StringBuilder sb3 = this.f10475a;
            sb3.append("json exception error:" + th.getMessage());
            C2184lb.m14130a(th, "MapParser", "paseAuthFailurJson");
        }
        try {
            StringBuilder sb4 = this.f10475a;
            sb4.append("#SHA1AndPackage#");
            sb4.append(AppInfo.m15054e(context));
            String str2 = jcVar.f10315b.get("gsid").get(0);
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb5 = this.f10475a;
                sb5.append(" #gsid#");
                sb5.append(str2);
            }
            String str3 = jcVar.f10316c;
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb6 = this.f10475a;
                sb6.append(" #csid#" + str3);
            }
        } catch (Throwable unused) {
        }
        knVar.setLocationDetail(this.f10475a.toString());
        if (this.f10475a.length() > 0) {
            StringBuilder sb7 = this.f10475a;
            sb7.delete(0, sb7.length());
        }
        return knVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02e2, code lost:
        if (r13.f10475a.length() <= 0) goto L_0x02ed;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02e4, code lost:
        r14 = r13.f10475a;
        r14.delete(0, r14.length());
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02ed, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02a6, code lost:
        if (r2 == null) goto L_0x02dc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02a8, code lost:
        r2.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02d9, code lost:
        if (0 == 0) goto L_0x02dc;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.amap.api.p213a.p214a.MapLocationModel m14245a(byte[] r14) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.MapParser.m14245a(byte[]):com.amap.api.a.a.kn");
    }
}
