package com.efs.sdk.base.core.config.p302a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.just.agentweb.DefaultWebClient;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.config.a.b */
/* loaded from: classes.dex */
public final class C4062b {

    /* renamed from: a */
    public int f15205a = -1;

    /* renamed from: b */
    String f15206b = DefaultWebClient.HTTPS_SCHEME;

    /* renamed from: c */
    String f15207c = "errlog.umeng.com";

    /* renamed from: d */
    long f15208d = 480;

    /* renamed from: g */
    private Boolean f15211g = null;

    /* renamed from: e */
    public Map<String, Double> f15209e = new HashMap();

    /* renamed from: f */
    public Map<String, String> f15210f = new HashMap();

    private C4062b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4062b m17789a() {
        C4062b c4062b = new C4062b();
        c4062b.f15207c = ControllerCenter.getGlobalEnvStruct().isIntl() ? "errlogos.umeng.com" : "errlog.umeng.com";
        return c4062b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void mo14464a(Map<String, String> map) {
        if (map.containsKey("gate_way")) {
            String str = map.get("gate_way");
            if (!TextUtils.isEmpty(str)) {
                this.f15207c = str;
            }
        }
        if (map.containsKey("gate_way_https")) {
            String str2 = map.get("gate_way_https");
            if (!TextUtils.isEmpty(str2)) {
                this.f15206b = Boolean.parseBoolean(str2) ? DefaultWebClient.HTTPS_SCHEME : DefaultWebClient.HTTP_SCHEME;
            }
        }
        try {
            if (map.containsKey("updateInteval")) {
                String str3 = map.get("updateInteval");
                if (!TextUtils.isEmpty(str3)) {
                    this.f15208d = Long.parseLong(str3);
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
        this.f15209e = hashMap;
        this.f15210f = map;
    }
}
