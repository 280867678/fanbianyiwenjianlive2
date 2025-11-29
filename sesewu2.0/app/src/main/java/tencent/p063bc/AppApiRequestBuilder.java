package tencent.p063bc;

import com.umeng.commonsdk.UMLHelper;
import org.json.JSONObject;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.MediaType;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;
import tencent.p762xp.AccountRepo;
import tencent.p762xp.AppInfoRepo;
import tencent.p762xp.DeviceInfoRepo;

/* renamed from: tencent.bc.c */
/* loaded from: classes.dex */
public final class AppApiRequestBuilder {

    /* renamed from: a */
    public static final AppApiRequestBuilder f6002a = new AppApiRequestBuilder();

    /* renamed from: b */
    public static final MediaType f6003b;

    static {
        MediaType c = MediaType.m7568c("application/octet-stream; charset=utf-8");
        C5964j.m2155c(c);
        C5964j.m2154d(c, "parse(\"application/octet-stream; charset=utf-8\")!!");
        f6003b = c;
    }

    /* renamed from: c */
    public static AbstractC2790h0 m9699c(AppApiRequestBuilder cVar, String str, String str2, boolean z, String str3, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str3 = "";
        }
        C5964j.m2153e(str, "userName");
        C5964j.m2153e(str2, "userPwd");
        C5964j.m2153e(str3, "inviteCode");
        JSONObject d = cVar.m9698d();
        d.put("userName", str);
        d.put("userPwd", str2);
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        d.put("isAuto", i2);
        d.put("inviteCode", str3);
        return cVar.m9697e(d);
    }

    /* renamed from: a */
    public final AbstractC2790h0 m9701a() {
        return m9697e(m9698d());
    }

    /* renamed from: b */
    public final AbstractC2790h0 m9700b(String str, String str2, boolean z) {
        C5964j.m2153e(str, "userName");
        C5964j.m2153e(str2, "userPwd");
        JSONObject d = m9698d();
        d.put("userName", str);
        d.put("userPwd", str2);
        d.put("isAuto", z ? 1 : 0);
        return m9697e(d);
    }

    /* renamed from: d */
    public final JSONObject m9698d() {
        JSONObject jSONObject = new JSONObject();
        DeviceInfoRepo eVar = DeviceInfoRepo.f25587a;
        jSONObject.put("devNo", DeviceInfoRepo.f25588b);
        jSONObject.put("imei", DeviceInfoRepo.f25589c);
        jSONObject.put("agentId", OkHttpUtils.f19855c);
        jSONObject.put("verName", "2.0");
        jSONObject.put("verCode", 510);
        AppInfoRepo dVar = AppInfoRepo.f25585a;
        jSONObject.put("sig", AppInfoRepo.f25586b);
        jSONObject.put("timestamp", System.currentTimeMillis());
        jSONObject.put("devInfo", DeviceInfoRepo.f25590d);
        boolean z = false;
        jSONObject.put("userId", AccountRepo.m1210d().f25578a == -1 ? 0 : AccountRepo.m1210d().f25578a);
        String str = AccountRepo.m1210d().f25579b;
        if (str.length() == 0) {
            z = true;
        }
        if (z) {
            str = String.valueOf(System.currentTimeMillis());
        }
        jSONObject.put("token", str);
        return jSONObject;
    }

    /* renamed from: e */
    public final AbstractC2790h0 m9697e(JSONObject jSONObject) {
        byte[] makeRequest = UMLHelper.makeRequest(jSONObject.toString());
        C5964j.m2154d(makeRequest, "makeRequest(paramJson.toString())");
        return m9696f(makeRequest);
    }

    /* renamed from: f */
    public final AbstractC2790h0 m9696f(byte[] bArr) {
        C5964j.m2153e(bArr, "data");
        AbstractC2790h0 d = AbstractC2790h0.m7645d(f6003b, bArr);
        C5964j.m2154d(d, "create(JSON, data)");
        return d;
    }
}
