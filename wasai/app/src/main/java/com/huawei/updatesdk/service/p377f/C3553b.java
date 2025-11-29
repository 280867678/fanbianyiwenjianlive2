package com.huawei.updatesdk.service.p377f;

import android.text.TextUtils;
import cn.tillusory.tiui.BuildConfig;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.p360a.C3489b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.updatesdk.service.f.b */
/* loaded from: classes.dex */
public final class C3553b {

    /* renamed from: a */
    private static final Map<Integer, String> f16597a = new HashMap();

    /* renamed from: b */
    private static C3553b f16598b = new C3553b();

    /* renamed from: c */
    private int f16599c;

    static {
        f16597a.put(1, "1.0");
        f16597a.put(2, BuildConfig.TIUI_VERSION);
        f16597a.put(3, "1.6");
        f16597a.put(4, "2.0");
        f16597a.put(5, "2.0");
        f16597a.put(6, "2.3");
        f16597a.put(7, "3.0");
        f16597a.put(8, "3.0.5");
        f16597a.put(8, "3.1");
        f16597a.put(9, "4.0");
        f16597a.put(10, "4.1");
        f16597a.put(11, "5.0");
        f16597a.put(12, "5.1");
    }

    private C3553b() {
        this.f16599c = 0;
        this.f16599c = m7472c();
        if (this.f16599c == 0) {
            this.f16599c = m7471d();
        }
        C3484a.m7781a("EMUISupportUtil", "emuiVersion:" + this.f16599c);
    }

    /* renamed from: a */
    public static C3553b m7475a() {
        return f16598b;
    }

    /* renamed from: a */
    private String m7474a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("_");
        return split.length == 2 ? split[1] : "";
    }

    /* renamed from: c */
    private int m7472c() {
        return C3489b.m7764a("ro.build.hw_emui_api_level", 0);
    }

    /* renamed from: d */
    private int m7471d() {
        String a = m7474a(C3489b.m7763a("ro.build.version.emui", ""));
        if (TextUtils.isEmpty(a)) {
            return 0;
        }
        for (Map.Entry<Integer, String> entry : f16597a.entrySet()) {
            if (a.equals(entry.getValue())) {
                return entry.getKey().intValue();
            }
        }
        return 0;
    }

    /* renamed from: b */
    public int m7473b() {
        return this.f16599c;
    }
}
