package com.huawei.hms.common.internal;

import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;
import com.huawei.hms.support.p344d.HMSLog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.common.internal.j */
/* loaded from: classes.dex */
public class RequestHeader implements IMessageEntity {
    @Packed

    /* renamed from: b */
    private String f15533b;
    @Packed

    /* renamed from: c */
    private String f15534c;
    @Packed

    /* renamed from: e */
    private String f15536e;
    @Packed

    /* renamed from: g */
    private String f15538g;
    @Packed

    /* renamed from: h */
    private String f15539h;
    @Packed

    /* renamed from: i */
    private int f15540i;
    @Packed

    /* renamed from: j */
    private int f15541j;

    /* renamed from: k */
    private Parcelable f15542k;
    @Packed

    /* renamed from: d */
    private String f15535d = "";
    @Packed

    /* renamed from: a */
    private String f15532a = "4.0";
    @Packed

    /* renamed from: f */
    private int f15537f = 50000301;

    /* renamed from: a */
    public String m9091a() {
        return this.f15533b;
    }

    /* renamed from: a */
    public void m9088a(String str) {
        this.f15533b = str;
    }

    /* renamed from: b */
    public String m9087b() {
        return this.f15534c;
    }

    /* renamed from: b */
    public void m9085b(String str) {
        this.f15534c = str;
    }

    /* renamed from: c */
    public String m9084c() {
        return this.f15535d;
    }

    /* renamed from: c */
    public void m9083c(String str) {
        this.f15535d = str;
    }

    /* renamed from: d */
    public int m9082d() {
        return this.f15540i;
    }

    /* renamed from: a */
    public void m9090a(int i) {
        this.f15540i = i;
    }

    /* renamed from: b */
    public void m9086b(int i) {
        this.f15541j = i;
    }

    /* renamed from: e */
    public String m9080e() {
        if (TextUtils.isEmpty(this.f15535d)) {
            return "";
        }
        String[] split = this.f15535d.split("\\|");
        if (split.length == 0) {
            return "";
        }
        if (split.length == 1) {
            return split[0];
        }
        return split[1];
    }

    /* renamed from: f */
    public String m9078f() {
        return this.f15536e;
    }

    /* renamed from: d */
    public void m9081d(String str) {
        this.f15536e = str;
    }

    /* renamed from: e */
    public void m9079e(String str) {
        this.f15538g = str;
    }

    /* renamed from: g */
    public String m9076g() {
        return this.f15539h;
    }

    /* renamed from: f */
    public void m9077f(String str) {
        this.f15539h = str;
    }

    /* renamed from: h */
    public Parcelable m9075h() {
        return this.f15542k;
    }

    /* renamed from: a */
    public void m9089a(Parcelable parcelable) {
        this.f15542k = parcelable;
    }

    /* renamed from: i */
    public String m9074i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", this.f15532a);
            jSONObject.put("srv_name", this.f15533b);
            jSONObject.put("api_name", this.f15534c);
            jSONObject.put("app_id", this.f15535d);
            jSONObject.put("pkg_name", this.f15536e);
            jSONObject.put("sdk_version", this.f15537f);
            jSONObject.put("kitSdkVersion", this.f15540i);
            jSONObject.put("apiLevel", this.f15541j);
            if (!TextUtils.isEmpty(this.f15538g)) {
                jSONObject.put("session_id", this.f15538g);
            }
            jSONObject.put("transaction_id", this.f15539h);
        } catch (JSONException e) {
            HMSLog.m7975d("RequestHeader", "toJson failed: " + e.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "api_name:" + this.f15534c + ", app_id:" + this.f15535d + ", pkg_name:" + this.f15536e + ", sdk_version:" + this.f15537f + ", session_id:*, transaction_id:" + this.f15539h + ", kitSdkVersion:" + this.f15540i + ", apiLevel:" + this.f15541j;
    }
}
