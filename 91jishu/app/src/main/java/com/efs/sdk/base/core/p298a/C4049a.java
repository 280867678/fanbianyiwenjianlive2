package com.efs.sdk.base.core.p298a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308b.C4129d;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.efs.sdk.base.core.a.a */
/* loaded from: classes.dex */
public final class C4049a {

    /* renamed from: b */
    private static volatile long f15145b = -1;

    /* renamed from: a */
    public boolean f15146a;

    /* renamed from: com.efs.sdk.base.core.a.a$a */
    /* loaded from: classes.dex */
    public static class C4050a {

        /* renamed from: a */
        private static final C4049a f15147a = new C4049a((byte) 0);
    }

    private C4049a() {
        this.f15146a = true;
    }

    /* synthetic */ C4049a(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4049a m12693a() {
        return C4050a.f15147a;
    }

    /* renamed from: a */
    public static String m12691a(String str, C4053c c4053c) {
        byte b = c4053c.f15155g;
        String str2 = b != 1 ? b != 2 ? b != 3 ? "/api/v1/raw/upload" : "/api/v1/mix/upload" : "/perf_upload" : "/apm_logs";
        return str + str2;
    }

    /* renamed from: a */
    public static void m12692a(HttpResponse httpResponse) {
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
                if (Math.abs(j - m12689b()) <= 1500000) {
                    return;
                }
                f15145b = j - SystemClock.elapsedRealtime();
            } catch (Throwable th) {
                Log.m12574e("efs.px.api", "checkPxReturn error", th);
            }
        }
    }

    /* renamed from: b */
    public static long m12689b() {
        return f15145b == -1 ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + f15145b;
    }

    /* renamed from: a */
    public final HttpResponse m12690a(String str, C4053c c4053c, File file, boolean z) {
        String m12683b = c4053c.m12683b();
        String m12691a = m12691a(str, c4053c);
        if (this.f15146a) {
            Log.m12571i("efs.px.api", "Upload file, url is ".concat(String.valueOf(m12691a)));
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("wpk-header", m12683b);
        C4129d m12524a = new C4129d(m12691a).m12524a(hashMap);
        m12524a.f15309a.f15304d = file;
        C4129d m12525a = m12524a.m12525a("type", c4053c.f15156h);
        StringBuilder sb = new StringBuilder();
        sb.append(c4053c.f15161m);
        return m12525a.m12525a("size", sb.toString()).m12525a("flow_limit", Boolean.toString(z)).m12526a(C4054d.m12682a()).m12527a().m12528b();
    }
}
