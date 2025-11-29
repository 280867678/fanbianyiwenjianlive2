package com.qq.ssw.v2.nidongde.madou.api.model.request;

import org.json.JSONObject;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MDLoginRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.request.MDLoginRequest */
/* loaded from: classes.dex */
public final class MDLoginRequest extends MDCommonRequest {
    private final String device_model;
    private final String deviceid;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ MDLoginRequest(java.lang.String r1, java.lang.String r2, int r3, tencent.p703vs.DefaultConstructorMarker r4) {
        /*
            r0 = this;
            r3 = r3 & 1
            if (r3 == 0) goto L1c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = android.os.Build.BRAND
            r1.append(r3)
            r3 = 45
            r1.append(r3)
            java.lang.String r3 = android.os.Build.MODEL
            r1.append(r3)
            java.lang.String r1 = r1.toString()
        L1c:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.madou.api.model.request.MDLoginRequest.<init>(java.lang.String, java.lang.String, int, tencent.vs.f):void");
    }

    public static /* synthetic */ MDLoginRequest copy$default(MDLoginRequest mDLoginRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mDLoginRequest.device_model;
        }
        if ((i & 2) != 0) {
            str2 = mDLoginRequest.deviceid;
        }
        return mDLoginRequest.copy(str, str2);
    }

    public final String component1() {
        return this.device_model;
    }

    public final String component2() {
        return this.deviceid;
    }

    public final MDLoginRequest copy(String str, String str2) {
        C5964j.m2153e(str, "device_model");
        C5964j.m2153e(str2, "deviceid");
        return new MDLoginRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDLoginRequest)) {
            return false;
        }
        MDLoginRequest mDLoginRequest = (MDLoginRequest) obj;
        return C5964j.m2157a(this.device_model, mDLoginRequest.device_model) && C5964j.m2157a(this.deviceid, mDLoginRequest.deviceid);
    }

    public final String getDevice_model() {
        return this.device_model;
    }

    public final String getDeviceid() {
        return this.deviceid;
    }

    public int hashCode() {
        return this.deviceid.hashCode() + (this.device_model.hashCode() * 31);
    }

    @Override // com.p003qq.ssw.p004v2.nidongde.madou.api.model.request.MDCommonRequest
    public String jsonString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isReal", isReal());
        jSONObject.put("device_model", this.device_model);
        Object token_id = getToken_id();
        if (token_id == null) {
            token_id = JSONObject.NULL;
        }
        jSONObject.put("token_id", token_id);
        jSONObject.put("deviceid", this.deviceid);
        jSONObject.put("version", getVersion());
        Object token = getToken();
        if (token == null) {
            token = JSONObject.NULL;
        }
        jSONObject.put("token", token);
        String jSONObject2 = jSONObject.toString();
        C5964j.m2154d(jSONObject2, "jsob.toString()");
        return jSONObject2;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MDLoginRequest(device_model=");
        T.append(this.device_model);
        T.append(", deviceid=");
        return outline.m3654L(T, this.deviceid, ')');
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDLoginRequest(String str, String str2) {
        super(null, null, null, null, 15, null);
        C5964j.m2153e(str, "device_model");
        C5964j.m2153e(str2, "deviceid");
        this.device_model = str;
        this.deviceid = str2;
    }
}
