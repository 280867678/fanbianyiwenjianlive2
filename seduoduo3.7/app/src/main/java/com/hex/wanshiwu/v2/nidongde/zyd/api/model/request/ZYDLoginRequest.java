package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDLoginRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDLoginRequest */
/* loaded from: classes2.dex */
public final class ZYDLoginRequest extends ZYDBaseRequest {
    @NotNull
    public final String devices_uuid;
    @NotNull

    /* renamed from: ip */
    public final String f32182ip;
    @NotNull
    public final String signName;
    @NotNull
    public final String type;

    public /* synthetic */ ZYDLoginRequest(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "111" : str3, (i & 8) != 0 ? "android" : str4);
    }

    public static /* synthetic */ ZYDLoginRequest copy$default(ZYDLoginRequest zYDLoginRequest, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDLoginRequest.devices_uuid;
        }
        if ((i & 2) != 0) {
            str2 = zYDLoginRequest.f32182ip;
        }
        if ((i & 4) != 0) {
            str3 = zYDLoginRequest.signName;
        }
        if ((i & 8) != 0) {
            str4 = zYDLoginRequest.type;
        }
        return zYDLoginRequest.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.devices_uuid;
    }

    @NotNull
    public final String component2() {
        return this.f32182ip;
    }

    @NotNull
    public final String component3() {
        return this.signName;
    }

    @NotNull
    public final String component4() {
        return this.type;
    }

    @NotNull
    public final ZYDLoginRequest copy(@NotNull String devices_uuid, @NotNull String ip, @NotNull String signName, @NotNull String type) {
        Intrinsics.m3923c(devices_uuid, "devices_uuid");
        Intrinsics.m3923c(ip, "ip");
        Intrinsics.m3923c(signName, "signName");
        Intrinsics.m3923c(type, "type");
        return new ZYDLoginRequest(devices_uuid, ip, signName, type);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDLoginRequest)) {
            return false;
        }
        ZYDLoginRequest zYDLoginRequest = (ZYDLoginRequest) obj;
        return Intrinsics.m3933a((Object) this.devices_uuid, (Object) zYDLoginRequest.devices_uuid) && Intrinsics.m3933a((Object) this.f32182ip, (Object) zYDLoginRequest.f32182ip) && Intrinsics.m3933a((Object) this.signName, (Object) zYDLoginRequest.signName) && Intrinsics.m3933a((Object) this.type, (Object) zYDLoginRequest.type);
    }

    @NotNull
    public final String getDevices_uuid() {
        return this.devices_uuid;
    }

    @NotNull
    public final String getIp() {
        return this.f32182ip;
    }

    @NotNull
    public final String getSignName() {
        return this.signName;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.devices_uuid.hashCode() * 31) + this.f32182ip.hashCode()) * 31) + this.signName.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDLoginRequest(devices_uuid=" + this.devices_uuid + ", ip=" + this.f32182ip + ", signName=" + this.signName + ", type=" + this.type + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDLoginRequest(@NotNull String devices_uuid, @NotNull String ip, @NotNull String signName, @NotNull String type) {
        super(null, 1, null);
        Intrinsics.m3923c(devices_uuid, "devices_uuid");
        Intrinsics.m3923c(ip, "ip");
        Intrinsics.m3923c(signName, "signName");
        Intrinsics.m3923c(type, "type");
        this.devices_uuid = devices_uuid;
        this.f32182ip = ip;
        this.signName = signName;
        this.type = type;
    }
}
