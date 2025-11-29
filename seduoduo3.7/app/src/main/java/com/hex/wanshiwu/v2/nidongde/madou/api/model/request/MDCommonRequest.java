package com.hex.wanshiwu.v2.nidongde.madou.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* compiled from: MDCommonRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDCommonRequest */
/* loaded from: classes2.dex */
public class MDCommonRequest {
    @NotNull
    public final String isReal;
    @Nullable
    public final Integer token;
    @Nullable
    public final Integer token_id;
    @NotNull
    public final String version;

    public MDCommonRequest() {
        this(null, null, null, null, 15, null);
    }

    public MDCommonRequest(@NotNull String isReal, @Nullable Integer num, @NotNull String version, @Nullable Integer num2) {
        Intrinsics.m3923c(isReal, "isReal");
        Intrinsics.m3923c(version, "version");
        this.isReal = isReal;
        this.token_id = num;
        this.version = version;
        this.token = num2;
    }

    @Nullable
    public final Integer getToken() {
        return this.token;
    }

    @Nullable
    public final Integer getToken_id() {
        return this.token_id;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final String isReal() {
        return this.isReal;
    }

    @NotNull
    public String jsonString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isReal", this.isReal);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.m3926b(jSONObject2, "jsobj.toString()");
        return jSONObject2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ MDCommonRequest(java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.Integer r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = "TIMESPLASH"
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.Integer r2 = com.hex.wanshiwu.p345v2.config.AppConst.MDConfig.f28844e
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L17
            java.lang.String r3 = com.hex.wanshiwu.p345v2.config.AppConst.MDConfig.f28845f
            java.lang.String r6 = "VERSION"
            kotlin.jvm.internal.Intrinsics.m3926b(r3, r6)
        L17:
            r5 = r5 & 8
            if (r5 == 0) goto L1d
            java.lang.Integer r4 = com.hex.wanshiwu.p345v2.config.AppConst.MDConfig.f28846g
        L1d:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.madou.api.model.request.MDCommonRequest.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
