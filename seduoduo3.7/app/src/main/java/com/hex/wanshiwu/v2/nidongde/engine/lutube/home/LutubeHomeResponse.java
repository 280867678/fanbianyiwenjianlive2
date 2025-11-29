package com.hex.wanshiwu.v2.nidongde.engine.lutube.home;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LutubeHomeResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.home.LutubeHomeResponse */
/* loaded from: classes2.dex */
public final class LutubeHomeResponse {
    @NotNull
    public final Response response;
    @NotNull
    public final Status status;

    public LutubeHomeResponse(@NotNull Response response, @NotNull Status status) {
        Intrinsics.m3923c(response, "response");
        Intrinsics.m3923c(status, "status");
        this.response = response;
        this.status = status;
    }

    public static /* synthetic */ LutubeHomeResponse copy$default(LutubeHomeResponse lutubeHomeResponse, Response response, Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            response = lutubeHomeResponse.response;
        }
        if ((i & 2) != 0) {
            status = lutubeHomeResponse.status;
        }
        return lutubeHomeResponse.copy(response, status);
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
    public final LutubeHomeResponse copy(@NotNull Response response, @NotNull Status status) {
        Intrinsics.m3923c(response, "response");
        Intrinsics.m3923c(status, "status");
        return new LutubeHomeResponse(response, status);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LutubeHomeResponse)) {
            return false;
        }
        LutubeHomeResponse lutubeHomeResponse = (LutubeHomeResponse) obj;
        return Intrinsics.m3933a(this.response, lutubeHomeResponse.response) && Intrinsics.m3933a(this.status, lutubeHomeResponse.status);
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
        return "LutubeHomeResponse(response=" + this.response + ", status=" + this.status + ')';
    }
}
