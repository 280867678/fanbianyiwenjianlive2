package com.efs.sdk.base.core.config.p301a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.just.agentweb.DefaultWebClient;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.config.a.b */
/* loaded from: classes.dex */
public final class C4083b {

    /* renamed from: a */
    public int f15216a = -1;

    /* renamed from: b */
    String f15217b = DefaultWebClient.HTTPS_SCHEME;

    /* renamed from: c */
    String f15218c = "errlog.umeng.com";

    /* renamed from: d */
    long f15219d = 480;

    /* renamed from: g */
    private Boolean f15222g = null;

    /* renamed from: e */
    public Map<String, Double> f15220e = new HashMap();

    /* renamed from: f */
    public Map<String, String> f15221f = new HashMap();

    private C4083b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4083b m12638a() {
        C4083b c4083b = new C4083b();
        c4083b.f15218c = ControllerCenter.getGlobalEnvStruct().isIntl() ? "errlogos.umeng.com" : "errlog.umeng.com";
        return c4083b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m12637a(Map<String, String> map) {
        if (map.containsKey("gate_way")) {
            String str = map.get("gate_way");
            if (!TextUtils.isEmpty(str)) {
                this.f15218c = str;
            }
        }
        if (map.containsKey("gate_way_https")) {
            String str2 = map.get("gate_way_https");
            if (!TextUtils.isEmpty(str2)) {
                this.f15217b = Boolean.parseBoolean(str2) ? DefaultWebClient.HTTPS_SCHEME : DefaultWebClient.HTTP_SCHEME;
            }
        }
        try {
            if (map.containsKey("updateInteval")) {
                String str3 = map.get("updateInteval");
                if (!TextUtils.isEmpty(str3)) {
                    this.f15219d = Long.parseLong(str3);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("data_sampling_rate_") || key.startsWith("file_sampling_rate_")) {
                String replace = key.replace("data_sampling_rate_", "").replace("file_sampling_rate_", "");
                double d = 100.0d;
                try {
                    d = Double.parseDouble(entry.getValue());
                } catch (Throwable unused) {
                }
                hashMap.put(replace, Double.valueOf(d));
            }
        }
        this.f15220e = hashMap;
        this.f15221f = map;
    }
}
