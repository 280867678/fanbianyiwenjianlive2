package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDAddAgentRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDAddAgentRequest */
/* loaded from: classes2.dex */
public final class ZYDAddAgentRequest extends ZYDBaseRequest {
    @NotNull

    /* renamed from: ip */
    public final String f32181ip;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDAddAgentRequest(@NotNull String ip) {
        super(null, 1, null);
        Intrinsics.m3923c(ip, "ip");
        this.f32181ip = ip;
    }

    public static /* synthetic */ ZYDAddAgentRequest copy$default(ZYDAddAgentRequest zYDAddAgentRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDAddAgentRequest.f32181ip;
        }
        return zYDAddAgentRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f32181ip;
    }

    @NotNull
    public final ZYDAddAgentRequest copy(@NotNull String ip) {
        Intrinsics.m3923c(ip, "ip");
        return new ZYDAddAgentRequest(ip);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDAddAgentRequest) && Intrinsics.m3933a((Object) this.f32181ip, (Object) ((ZYDAddAgentRequest) obj).f32181ip);
    }

    @NotNull
    public final String getIp() {
        return this.f32181ip;
    }

    public int hashCode() {
        return this.f32181ip.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDAddAgentRequest(ip=" + this.f32181ip + ')';
    }
}
