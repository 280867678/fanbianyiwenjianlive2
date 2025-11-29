package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.request.FGRequest */
/* loaded from: classes2.dex */
public final class FGRequest {
    @NotNull
    public final String data;
    @NotNull
    public final String sign;
    @NotNull
    public final String timestamp;

    public FGRequest(@NotNull String data, @NotNull String sign, @NotNull String timestamp) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(sign, "sign");
        Intrinsics.m3923c(timestamp, "timestamp");
        this.data = data;
        this.sign = sign;
        this.timestamp = timestamp;
    }

    public static /* synthetic */ FGRequest copy$default(FGRequest fGRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fGRequest.data;
        }
        if ((i & 2) != 0) {
            str2 = fGRequest.sign;
        }
        if ((i & 4) != 0) {
            str3 = fGRequest.timestamp;
        }
        return fGRequest.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.data;
    }

    @NotNull
    public final String component2() {
        return this.sign;
    }

    @NotNull
    public final String component3() {
        return this.timestamp;
    }

    @NotNull
    public final FGRequest copy(@NotNull String data, @NotNull String sign, @NotNull String timestamp) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(sign, "sign");
        Intrinsics.m3923c(timestamp, "timestamp");
        return new FGRequest(data, sign, timestamp);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGRequest)) {
            return false;
        }
        FGRequest fGRequest = (FGRequest) obj;
        return Intrinsics.m3933a((Object) this.data, (Object) fGRequest.data) && Intrinsics.m3933a((Object) this.sign, (Object) fGRequest.sign) && Intrinsics.m3933a((Object) this.timestamp, (Object) fGRequest.timestamp);
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final String getSign() {
        return this.sign;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((this.data.hashCode() * 31) + this.sign.hashCode()) * 31) + this.timestamp.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGRequest(data=" + this.data + ", sign=" + this.sign + ", timestamp=" + this.timestamp + ')';
    }
}
