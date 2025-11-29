package com.efs.sdk.base.core.config.p306a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.just.agentweb.DefaultWebClient;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.config.a.b */
/* loaded from: classes.dex */
public final class C4156b {

    /* renamed from: a */
    public int f15389a = -1;

    /* renamed from: b */
    String f15390b = DefaultWebClient.HTTPS_SCHEME;

    /* renamed from: c */
    String f15391c = "errlog.umeng.com";

    /* renamed from: d */
    long f15392d = 480;

    /* renamed from: g */
    private Boolean f15395g = null;

    /* renamed from: e */
    public Map<String, Double> f15393e = new HashMap();

    /* renamed from: f */
    public Map<String, String> f15394f = new HashMap();

    private C4156b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4156b m13549a() {
        C4156b c4156b = new C4156b();
        c4156b.f15391c = ControllerCenter.getGlobalEnvStruct().isIntl() ? "errlogos.umeng.com" : "errlog.umeng.com";
        return c4156b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m13548a(Map<String, String> map) {
        if (map.containsKey("gate_way")) {
            String str = map.get("gate_way");
            if (!TextUtils.isEmpty(str)) {
                this.f15391c = str;
            }
        }
        if (map.containsKey("gate_way_https")) {
            String str2 = map.get("gate_way_https");
            if (!TextUtils.isEmpty(str2)) {
                this.f15390b = Boolean.parseBoolean(str2) ? DefaultWebClient.HTTPS_SCHEME : DefaultWebClient.HTTP_SCHEME;
            }
        }
        try {
            if (map.containsKey("updateInteval")) {
                String str3 = map.get("updateInteval");
                if (!TextUtils.isEmpty(str3)) {
                    this.f15392d = Long.parseLong(str3);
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
        this.f15393e = hashMap;
        this.f15394f = map;
    }
}
