package com.huawei.hms.common.internal;

import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;
import com.huawei.hms.p331i.JsonUtil;
import com.huawei.hms.support.p344d.HMSLog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.common.internal.l */
/* loaded from: classes.dex */
public class ResponseHeader implements ResponseErrorCode, IMessageEntity {
    @Packed

    /* renamed from: a */
    private int f15543a;
    @Packed

    /* renamed from: b */
    private int f15544b;
    @Packed

    /* renamed from: c */
    private String f15545c;
    @Packed

    /* renamed from: d */
    private String f15546d;
    @Packed

    /* renamed from: e */
    private String f15547e;
    @Packed

    /* renamed from: f */
    private String f15548f = "";
    @Packed

    /* renamed from: g */
    private String f15549g;
    @Packed

    /* renamed from: h */
    private String f15550h;
    @Packed

    /* renamed from: i */
    private String f15551i;
    @Packed

    /* renamed from: j */
    private String f15552j;

    /* renamed from: k */
    private Parcelable f15553k;

    public ResponseHeader() {
    }

    public ResponseHeader(int i, int i2, String str) {
        this.f15543a = i;
        this.f15544b = i2;
        this.f15545c = str;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    /* renamed from: a */
    public int mo9073a() {
        return this.f15543a;
    }

    /* renamed from: a */
    public void m9072a(int i) {
        this.f15543a = i;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    /* renamed from: b */
    public int mo9069b() {
        return this.f15544b;
    }

    /* renamed from: b */
    public void m9068b(int i) {
        this.f15544b = i;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    /* renamed from: c */
    public String mo9066c() {
        return this.f15545c;
    }

    /* renamed from: a */
    public void m9070a(String str) {
        this.f15545c = str;
    }

    /* renamed from: e */
    public String m9062e() {
        return this.f15546d;
    }

    /* renamed from: b */
    public void m9067b(String str) {
        this.f15546d = str;
    }

    /* renamed from: f */
    public String m9060f() {
        return this.f15547e;
    }

    /* renamed from: c */
    public void m9065c(String str) {
        this.f15547e = str;
    }

    /* renamed from: d */
    public void m9063d(String str) {
        this.f15548f = str;
    }

    /* renamed from: g */
    public String m9058g() {
        if (TextUtils.isEmpty(this.f15548f)) {
            return "";
        }
        String[] split = this.f15548f.split("\\|");
        if (split.length == 0) {
            return "";
        }
        if (split.length == 1) {
            return split[0];
        }
        return split[1];
    }

    /* renamed from: h */
    public String m9056h() {
        return this.f15549g;
    }

    /* renamed from: e */
    public void m9061e(String str) {
        this.f15549g = str;
    }

    /* renamed from: i */
    public String m9055i() {
        return this.f15550h;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    /* renamed from: d */
    public String mo9064d() {
        return this.f15551i;
    }

    /* renamed from: f */
    public void m9059f(String str) {
        this.f15551i = str;
    }

    /* renamed from: j */
    public String m9054j() {
        return this.f15552j;
    }

    /* renamed from: a */
    public void m9071a(Parcelable parcelable) {
        this.f15553k = parcelable;
    }

    /* renamed from: g */
    public boolean m9057g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f15543a = JsonUtil.m8252b(jSONObject, "status_code");
            this.f15544b = JsonUtil.m8252b(jSONObject, "error_code");
            this.f15545c = JsonUtil.m8256a(jSONObject, "error_reason");
            this.f15546d = JsonUtil.m8256a(jSONObject, "srv_name");
            this.f15547e = JsonUtil.m8256a(jSONObject, "api_name");
            this.f15548f = JsonUtil.m8256a(jSONObject, "app_id");
            this.f15549g = JsonUtil.m8256a(jSONObject, "pkg_name");
            this.f15550h = JsonUtil.m8256a(jSONObject, "session_id");
            this.f15551i = JsonUtil.m8256a(jSONObject, "transaction_id");
            this.f15552j = JsonUtil.m8256a(jSONObject, "resolution");
            return true;
        } catch (JSONException e) {
            HMSLog.m7975d("ResponseHeader", "fromJson failed: " + e.getMessage());
            return false;
        }
    }

    /* renamed from: k */
    public String m9053k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", this.f15543a);
            jSONObject.put("error_code", this.f15544b);
            jSONObject.put("error_reason", this.f15545c);
            jSONObject.put("srv_name", this.f15546d);
            jSONObject.put("api_name", this.f15547e);
            jSONObject.put("app_id", this.f15548f);
            jSONObject.put("pkg_name", this.f15549g);
            if (!TextUtils.isEmpty(this.f15550h)) {
                jSONObject.put("session_id", this.f15550h);
            }
            jSONObject.put("transaction_id", this.f15551i);
            jSONObject.put("resolution", this.f15552j);
        } catch (JSONException e) {
            HMSLog.m7975d("ResponseHeader", "toJson failed: " + e.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "status_code:" + this.f15543a + ", error_code" + this.f15544b + ", api_name:" + this.f15547e + ", app_id:" + this.f15548f + ", pkg_name:" + this.f15549g + ", session_id:*, transaction_id:" + this.f15551i + ", resolution:" + this.f15552j;
    }
}
