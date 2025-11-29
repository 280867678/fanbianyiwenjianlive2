package com.efs.sdk.base.core.a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.yaoxiaowen.download.config.InnerConstant;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: b */
    private static volatile long f1158b = -1;

    /* renamed from: a */
    public boolean f1159a;

    /* synthetic */ a(byte b2) {
        this();
    }

    private a() {
        this.f1159a = true;
    }

    /* renamed from: com.efs.sdk.base.core.a.a$a */
    /* loaded from: classes7.dex */
    public static class C0028a {

        /* renamed from: a */
        private static final a f1160a = new a((byte) 0);
    }

    public static a a() {
        return C0028a.f1160a;
    }

    public static long b() {
        if (f1158b == -1) {
            return System.currentTimeMillis();
        }
        return SystemClock.elapsedRealtime() + f1158b;
    }

    public final HttpResponse a(String str, c cVar, File file, boolean z) {
        String b2 = cVar.b();
        String a2 = a(str, cVar);
        if (this.f1159a) {
            Log.i("efs.px.api", "Upload file, url is ".concat(String.valueOf(a2)));
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("wpk-header", b2);
        com.efs.sdk.base.core.util.a.d a3 = new com.efs.sdk.base.core.util.a.d(a2).a(hashMap);
        a3.f1240a.d = file;
        com.efs.sdk.base.core.util.a.d a4 = a3.a("type", cVar.h);
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.m);
        return a4.a(InnerConstant.Db.size, sb.toString()).a("flow_limit", Boolean.toString(z)).a(d.a()).a().b();
    }

    public static String a(String str, c cVar) {
        byte b2 = cVar.g;
        String str2 = b2 != 1 ? b2 != 2 ? b2 != 3 ? "/api/v1/raw/upload" : "/api/v1/mix/upload" : "/perf_upload" : "/apm_logs";
        return str + str2;
    }

    public static void a(HttpResponse httpResponse) {
        if (httpResponse != null && httpResponse.succ && !TextUtils.isEmpty(httpResponse.data)) {
            try {
                JSONObject jSONObject = new JSONObject(httpResponse.data);
                String optString = jSONObject.optString(PluginConstants.KEY_ERROR_CODE, "-1");
                httpResponse.setBizCode(optString);
                if (!"0".equals(optString)) {
                    httpResponse.succ = false;
                }
                if (jSONObject.has("cver")) {
                    ((Map) httpResponse.extra).put("cver", jSONObject.getString("cver"));
                }
                long j = jSONObject.getLong("stm") * 1000;
                if (Math.abs(j - b()) <= 1500000) {
                    return;
                }
                f1158b = j - SystemClock.elapsedRealtime();
            } catch (Throwable th) {
                Log.e("efs.px.api", "checkPxReturn error", th);
            }
        }
    }
}
