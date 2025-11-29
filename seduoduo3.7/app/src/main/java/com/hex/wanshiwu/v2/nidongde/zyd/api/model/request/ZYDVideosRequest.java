package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDVideosRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDVideosRequest */
/* loaded from: classes2.dex */
public final class ZYDVideosRequest extends ZYDBaseRequest {
    @NotNull
    public final String limit;
    @NotNull
    public final String page;

    public /* synthetic */ ZYDVideosRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "10" : str2);
    }

    public static /* synthetic */ ZYDVideosRequest copy$default(ZYDVideosRequest zYDVideosRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDVideosRequest.page;
        }
        if ((i & 2) != 0) {
            str2 = zYDVideosRequest.limit;
        }
        return zYDVideosRequest.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.page;
    }

    @NotNull
    public final String component2() {
        return this.limit;
    }

    @NotNull
    public final ZYDVideosRequest copy(@NotNull String page, @NotNull String limit) {
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(limit, "limit");
        return new ZYDVideosRequest(page, limit);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDVideosRequest)) {
            return false;
        }
        ZYDVideosRequest zYDVideosRequest = (ZYDVideosRequest) obj;
        return Intrinsics.m3933a((Object) this.page, (Object) zYDVideosRequest.page) && Intrinsics.m3933a((Object) this.limit, (Object) zYDVideosRequest.limit);
    }

    @NotNull
    public final String getLimit() {
        return this.limit;
    }

    @NotNull
    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return (this.page.hashCode() * 31) + this.limit.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDVideosRequest(page=" + this.page + ", limit=" + this.limit + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDVideosRequest(@NotNull String page, @NotNull String limit) {
        super(null, 1, null);
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(limit, "limit");
        this.page = page;
        this.limit = limit;
    }
}
