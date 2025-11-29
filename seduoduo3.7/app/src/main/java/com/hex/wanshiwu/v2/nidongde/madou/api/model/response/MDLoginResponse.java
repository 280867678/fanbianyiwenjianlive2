package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDLoginResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDLoginResponse */
/* loaded from: classes2.dex */
public final class MDLoginResponse {
    @NotNull
    public final String device_model;
    @NotNull
    public final String deviceid;
    public final int token;
    public final int user_id;

    public MDLoginResponse(int i, @NotNull String deviceid, int i2, @NotNull String device_model) {
        Intrinsics.m3923c(deviceid, "deviceid");
        Intrinsics.m3923c(device_model, "device_model");
        this.user_id = i;
        this.deviceid = deviceid;
        this.token = i2;
        this.device_model = device_model;
    }

    public static /* synthetic */ MDLoginResponse copy$default(MDLoginResponse mDLoginResponse, int i, String str, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mDLoginResponse.user_id;
        }
        if ((i3 & 2) != 0) {
            str = mDLoginResponse.deviceid;
        }
        if ((i3 & 4) != 0) {
            i2 = mDLoginResponse.token;
        }
        if ((i3 & 8) != 0) {
            str2 = mDLoginResponse.device_model;
        }
        return mDLoginResponse.copy(i, str, i2, str2);
    }

    public final int component1() {
        return this.user_id;
    }

    @NotNull
    public final String component2() {
        return this.deviceid;
    }

    public final int component3() {
        return this.token;
    }

    @NotNull
    public final String component4() {
        return this.device_model;
    }

    @NotNull
    public final MDLoginResponse copy(int i, @NotNull String deviceid, int i2, @NotNull String device_model) {
        Intrinsics.m3923c(deviceid, "deviceid");
        Intrinsics.m3923c(device_model, "device_model");
        return new MDLoginResponse(i, deviceid, i2, device_model);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDLoginResponse)) {
            return false;
        }
        MDLoginResponse mDLoginResponse = (MDLoginResponse) obj;
        return this.user_id == mDLoginResponse.user_id && Intrinsics.m3933a((Object) this.deviceid, (Object) mDLoginResponse.deviceid) && this.token == mDLoginResponse.token && Intrinsics.m3933a((Object) this.device_model, (Object) mDLoginResponse.device_model);
    }

    @NotNull
    public final String getDevice_model() {
        return this.device_model;
    }

    @NotNull
    public final String getDeviceid() {
        return this.deviceid;
    }

    public final int getToken() {
        return this.token;
    }

    public final int getUser_id() {
        return this.user_id;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.user_id).hashCode();
        hashCode2 = Integer.valueOf(this.token).hashCode();
        return (((((hashCode * 31) + this.deviceid.hashCode()) * 31) + hashCode2) * 31) + this.device_model.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDLoginResponse(user_id=" + this.user_id + ", deviceid=" + this.deviceid + ", token=" + this.token + ", device_model=" + this.device_model + ')';
    }
}
