package com.qq.ssw.v2.nidongde.madou.api.model.request;

import org.json.JSONObject;
import tencent.p703vs.C5964j;

/* compiled from: MDCommonRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.request.MDCommonRequest */
/* loaded from: classes.dex */
public class MDCommonRequest {
    private final String isReal;
    private final Integer token;
    private final Integer token_id;
    private final String version;

    public MDCommonRequest() {
        this(null, null, null, null, 15, null);
    }

    public MDCommonRequest(String str, Integer num, String str2, Integer num2) {
        C5964j.m2153e(str, "isReal");
        C5964j.m2153e(str2, "version");
        this.isReal = str;
        this.token_id = num;
        this.version = str2;
        this.token = num2;
    }

    public final Integer getToken() {
        return this.token;
    }

    public final Integer getToken_id() {
        return this.token_id;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String isReal() {
        return this.isReal;
    }

    public String jsonString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isReal", this.isReal);
        String jSONObject2 = jSONObject.toString();
        C5964j.m2154d(jSONObject2, "jsobj.toString()");
        return jSONObject2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ MDCommonRequest(java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.Integer r4, int r5, tencent.p703vs.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = "TIMESPLASH"
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.Integer r2 = tencent.p127dc.C1553s.f7710e
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L17
            java.lang.String r3 = tencent.p127dc.C1553s.f7711f
            java.lang.String r6 = "VERSION"
            tencent.p703vs.C5964j.m2154d(r3, r6)
        L17:
            r5 = r5 & 8
            if (r5 == 0) goto L1d
            java.lang.Integer r4 = tencent.p127dc.C1553s.f7712g
        L1d:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.madou.api.model.request.MDCommonRequest.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, int, tencent.vs.f):void");
    }
}
