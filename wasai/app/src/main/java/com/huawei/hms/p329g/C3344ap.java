package com.huawei.hms.p329g;

import android.os.Build;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.ap */
/* loaded from: classes.dex */
public class C3344ap extends AbstractC3375bp {

    /* renamed from: a */
    String f15820a;

    /* renamed from: b */
    String f15821b;

    /* renamed from: h */
    private String f15822h;

    @Override // com.huawei.hms.p329g.AbstractC3378bs
    /* renamed from: a */
    public JSONObject mo8454a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_rom_ver", this.f15822h);
        jSONObject.put("_emui_ver", this.f15914c);
        jSONObject.put("_model", Build.MODEL);
        jSONObject.put("_mcc", this.f15820a);
        jSONObject.put("_mnc", this.f15821b);
        jSONObject.put("_package_name", this.f15915d);
        jSONObject.put("_app_ver", this.f15916e);
        jSONObject.put("_lib_ver", "2.2.0.305");
        jSONObject.put("_channel", this.f15917f);
        jSONObject.put("_lib_name", "hianalytics");
        jSONObject.put("_oaid_tracking_flag", this.f15918g);
        return jSONObject;
    }

    /* renamed from: a */
    public void m8662a(String str) {
        this.f15820a = str;
    }

    /* renamed from: b */
    public void m8661b(String str) {
        this.f15821b = str;
    }

    /* renamed from: c */
    public void m8660c(String str) {
        this.f15822h = str;
    }
}
