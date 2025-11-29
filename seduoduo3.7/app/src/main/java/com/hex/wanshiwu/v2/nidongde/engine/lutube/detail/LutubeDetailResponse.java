package com.hex.wanshiwu.v2.nidongde.engine.lutube.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LutubeDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.detail.LutubeDetailResponse */
/* loaded from: classes2.dex */
public final class LutubeDetailResponse {
    @NotNull
    public final Response response;
    @NotNull
    public final Status status;

    public LutubeDetailResponse(@NotNull Response response, @NotNull Status status) {
        Intrinsics.m3923c(response, "response");
        Intrinsics.m3923c(status, "status");
        this.response = response;
        this.status = status;
    }

    public static /* synthetic */ LutubeDetailResponse copy$default(LutubeDetailResponse lutubeDetailResponse, Response response, Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            response = lutubeDetailResponse.response;
        }
        if ((i & 2) != 0) {
            status = lutubeDetailResponse.status;
        }
        return lutubeDetailResponse.copy(response, status);
    }

    @NotNull
    public final Response component1() {
        return this.response;
    }

    @NotNull
    public final Status component2() {
        return this.status;
    }

    @NotNull
    public final LutubeDetailResponse copy(@NotNull Response response, @NotNull Status status) {
        Intrinsics.m3923c(response, "response");
        Intrinsics.m3923c(status, "status");
        return new LutubeDetailResponse(response, status);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LutubeDetailResponse)) {
            return false;
        }
        LutubeDetailResponse lutubeDetailResponse = (LutubeDetailResponse) obj;
        return Intrinsics.m3933a(this.response, lutubeDetailResponse.response) && Intrinsics.m3933a(this.status, lutubeDetailResponse.status);
    }

    @NotNull
    public final Response getResponse() {
        return this.response;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.response.hashCode() * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "LutubeDetailResponse(response=" + this.response + ", status=" + this.status + ')';
    }
}
