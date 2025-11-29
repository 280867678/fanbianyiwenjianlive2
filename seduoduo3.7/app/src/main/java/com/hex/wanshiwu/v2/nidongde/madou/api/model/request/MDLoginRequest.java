package com.hex.wanshiwu.v2.nidongde.madou.api.model.request;

import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* compiled from: MDLoginRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDLoginRequest */
/* loaded from: classes2.dex */
public final class MDLoginRequest extends MDCommonRequest {
    @NotNull
    public final String device_model;
    @NotNull
    public final String deviceid;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ MDLoginRequest(java.lang.String r1, java.lang.String r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.madou.api.model.request.MDLoginRequest.<init>(java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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

    @NotNull
    public final String component1() {
        return this.device_model;
    }

    @NotNull
    public final String component2() {
        return this.deviceid;
    }

    @NotNull
    public final MDLoginRequest copy(@NotNull String device_model, @NotNull String deviceid) {
        Intrinsics.m3923c(device_model, "device_model");
        Intrinsics.m3923c(deviceid, "deviceid");
        return new MDLoginRequest(device_model, deviceid);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDLoginRequest)) {
            return false;
        }
        MDLoginRequest mDLoginRequest = (MDLoginRequest) obj;
        return Intrinsics.m3933a((Object) this.device_model, (Object) mDLoginRequest.device_model) && Intrinsics.m3933a((Object) this.deviceid, (Object) mDLoginRequest.deviceid);
    }

    @NotNull
    public final String getDevice_model() {
        return this.device_model;
    }

    @NotNull
    public final String getDeviceid() {
        return this.deviceid;
    }

    public int hashCode() {
        return (this.device_model.hashCode() * 31) + this.deviceid.hashCode();
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.madou.api.model.request.MDCommonRequest
    @NotNull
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
        jSONObject.put(VUserManagerService.ATTR_USER_VERSION, getVersion());
        Object token = getToken();
        if (token == null) {
            token = JSONObject.NULL;
        }
        jSONObject.put("token", token);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.m3926b(jSONObject2, "jsob.toString()");
        return jSONObject2;
    }

    @NotNull
    public String toString() {
        return "MDLoginRequest(device_model=" + this.device_model + ", deviceid=" + this.deviceid + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDLoginRequest(@NotNull String device_model, @NotNull String deviceid) {
        super(null, null, null, null, 15, null);
        Intrinsics.m3923c(device_model, "device_model");
        Intrinsics.m3923c(deviceid, "deviceid");
        this.device_model = device_model;
        this.deviceid = deviceid;
    }
}
