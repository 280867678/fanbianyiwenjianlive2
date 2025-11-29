package com.efs.sdk.base.core.p299a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p309b.C4108d;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.efs.sdk.base.core.a.a */
/* loaded from: classes.dex */
public final class C4028a {

    /* renamed from: b */
    private static volatile long f15134b = -1;

    /* renamed from: a */
    public boolean f15135a;

    /* renamed from: com.efs.sdk.base.core.a.a$a */
    /* loaded from: classes.dex */
    public static class C4029a {

        /* renamed from: a */
        private static final C4028a f15136a = new C4028a((byte) 0);
    }

    private C4028a() {
        this.f15135a = true;
    }

    /* synthetic */ C4028a(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4028a m17721a() {
        return C4029a.f15136a;
    }

    /* renamed from: a */
    public static String m17722a(String str, C4032c c4032c) {
        byte b = c4032c.f15144g;
        String str2 = b != 1 ? b != 2 ? b != 3 ? "/api/v1/raw/upload" : "/api/v1/mix/upload" : "/perf_upload" : "/apm_logs";
        return str + str2;
    }

    /* renamed from: a */
    public static void m17723a(HttpResponse httpResponse) {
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
                if (Math.abs(j - m17724b()) <= 1500000) {
                    return;
                }
                f15134b = j - SystemClock.elapsedRealtime();
            } catch (Throwable th) {
                Log.m17861e("efs.px.api", "checkPxReturn error", th);
            }
        }
    }

    /* renamed from: b */
    public static long m17724b() {
        return f15134b == -1 ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + f15134b;
    }

    /* renamed from: a */
    public final HttpResponse mo14409a(String str, C4032c c4032c, File file, boolean z) {
        String mo14413b = c4032c.mo14413b();
        String m17722a = m17722a(str, c4032c);
        if (this.f15135a) {
            Log.m17864i("efs.px.api", "Upload file, url is ".concat(String.valueOf(m17722a)));
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("wpk-header", mo14413b);
        C4108d mo14527a = new C4108d(m17722a).mo14527a(hashMap);
        mo14527a.f15298a.f15293d = file;
        C4108d mo14526a = mo14527a.mo14526a("type", c4032c.f15145h);
        StringBuilder sb = new StringBuilder();
        sb.append(c4032c.f15150m);
        return mo14526a.mo14526a("size", sb.toString()).mo14526a("flow_limit", Boolean.toString(z)).mo14525a(C4033d.m17733a()).mo14524a().mo14523b();
    }
}
