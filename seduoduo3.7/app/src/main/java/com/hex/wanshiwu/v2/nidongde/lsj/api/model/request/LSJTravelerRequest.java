package com.hex.wanshiwu.v2.nidongde.lsj.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJTravelerRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.request.LSJTravelerRequest */
/* loaded from: classes2.dex */
public final class LSJTravelerRequest {
    @NotNull
    public final String dev;
    @NotNull
    public final String deviceId;

    public LSJTravelerRequest(@NotNull String deviceId, @NotNull String dev) {
        Intrinsics.m3923c(deviceId, "deviceId");
        Intrinsics.m3923c(dev, "dev");
        this.deviceId = deviceId;
        this.dev = dev;
    }

    public static /* synthetic */ LSJTravelerRequest copy$default(LSJTravelerRequest lSJTravelerRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJTravelerRequest.deviceId;
        }
        if ((i & 2) != 0) {
            str2 = lSJTravelerRequest.dev;
        }
        return lSJTravelerRequest.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.deviceId;
    }

    @NotNull
    public final String component2() {
        return this.dev;
    }

    @NotNull
    public final LSJTravelerRequest copy(@NotNull String deviceId, @NotNull String dev) {
        Intrinsics.m3923c(deviceId, "deviceId");
        Intrinsics.m3923c(dev, "dev");
        return new LSJTravelerRequest(deviceId, dev);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJTravelerRequest)) {
            return false;
        }
        LSJTravelerRequest lSJTravelerRequest = (LSJTravelerRequest) obj;
        return Intrinsics.m3933a((Object) this.deviceId, (Object) lSJTravelerRequest.deviceId) && Intrinsics.m3933a((Object) this.dev, (Object) lSJTravelerRequest.dev);
    }

    @NotNull
    public final String getDev() {
        return this.dev;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    public int hashCode() {
        return (this.deviceId.hashCode() * 31) + this.dev.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJTravelerRequest(deviceId=" + this.deviceId + ", dev=" + this.dev + ')';
    }
}
