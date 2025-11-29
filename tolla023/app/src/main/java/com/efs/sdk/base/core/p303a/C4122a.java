package com.efs.sdk.base.core.p303a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p313b.C4202d;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.efs.sdk.base.core.a.a */
/* loaded from: classes.dex */
public final class C4122a {

    /* renamed from: b */
    private static volatile long f15318b = -1;

    /* renamed from: a */
    public boolean f15319a;

    /* renamed from: com.efs.sdk.base.core.a.a$a */
    /* loaded from: classes.dex */
    public static class C4123a {

        /* renamed from: a */
        private static final C4122a f15320a = new C4122a((byte) 0);
    }

    private C4122a() {
        this.f15319a = true;
    }

    /* synthetic */ C4122a(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4122a m13604a() {
        return C4123a.f15320a;
    }

    /* renamed from: a */
    public static String m13602a(String str, C4126c c4126c) {
        byte b = c4126c.f15328g;
        String str2 = b != 1 ? b != 2 ? b != 3 ? "/api/v1/raw/upload" : "/api/v1/mix/upload" : "/perf_upload" : "/apm_logs";
        return str + str2;
    }

    /* renamed from: a */
    public static void m13603a(HttpResponse httpResponse) {
        if (httpResponse != null && httpResponse.succ && !TextUtils.isEmpty(httpResponse.data)) {
            try {
                JSONObject jSONObject = new JSONObject(httpResponse.data);
                String optString = jSONObject.optString("code", "-1");
                httpResponse.setBizCode(optString);
                if (!"0".equals(optString)) {
                    httpResponse.succ = false;
                }
                if (jSONObject.has("cver")) {
                    ((Map) httpResponse.extra).put("cver", jSONObject.getString("cver"));
                }
                long j = jSONObject.getLong("stm") * 1000;
                if (Math.abs(j - m13600b()) <= 1500000) {
                    return;
                }
                f15318b = j - SystemClock.elapsedRealtime();
            } catch (Throwable th) {
                Log.m13485e("efs.px.api", "checkPxReturn error", th);
            }
        }
    }

    /* renamed from: b */
    public static long m13600b() {
        return f15318b == -1 ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + f15318b;
    }

    /* renamed from: a */
    public final HttpResponse m13601a(String str, C4126c c4126c, File file, boolean z) {
        String m13594b = c4126c.m13594b();
        String m13602a = m13602a(str, c4126c);
        if (this.f15319a) {
            Log.m13482i("efs.px.api", "Upload file, url is ".concat(String.valueOf(m13602a)));
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("wpk-header", m13594b);
        C4202d m13435a = new C4202d(m13602a).m13435a(hashMap);
        m13435a.f15482a.f15477d = file;
        C4202d m13436a = m13435a.m13436a("type", c4126c.f15329h);
        StringBuilder sb = new StringBuilder();
        sb.append(c4126c.f15334m);
        return m13436a.m13436a("size", sb.toString()).m13436a("flow_limit", Boolean.toString(z)).m13437a(C4127d.m13593a()).m13438a().m13439b();
    }
}
