package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDCategoryVideosRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDCategoryVideosRequest */
/* loaded from: classes2.dex */
public final class ZYDCategoryVideosRequest {
    @NotNull
    public final String category_id;
    @NotNull
    public final String limit;
    @NotNull
    public final String page;

    public ZYDCategoryVideosRequest(@NotNull String category_id, @NotNull String page, @NotNull String limit) {
        Intrinsics.m3923c(category_id, "category_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(limit, "limit");
        this.category_id = category_id;
        this.page = page;
        this.limit = limit;
    }

    public static /* synthetic */ ZYDCategoryVideosRequest copy$default(ZYDCategoryVideosRequest zYDCategoryVideosRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDCategoryVideosRequest.category_id;
        }
        if ((i & 2) != 0) {
            str2 = zYDCategoryVideosRequest.page;
        }
        if ((i & 4) != 0) {
            str3 = zYDCategoryVideosRequest.limit;
        }
        return zYDCategoryVideosRequest.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.category_id;
    }

    @NotNull
    public final String component2() {
        return this.page;
    }

    @NotNull
    public final String component3() {
        return this.limit;
    }

    @NotNull
    public final ZYDCategoryVideosRequest copy(@NotNull String category_id, @NotNull String page, @NotNull String limit) {
        Intrinsics.m3923c(category_id, "category_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(limit, "limit");
        return new ZYDCategoryVideosRequest(category_id, page, limit);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDCategoryVideosRequest)) {
            return false;
        }
        ZYDCategoryVideosRequest zYDCategoryVideosRequest = (ZYDCategoryVideosRequest) obj;
        return Intrinsics.m3933a((Object) this.category_id, (Object) zYDCategoryVideosRequest.category_id) && Intrinsics.m3933a((Object) this.page, (Object) zYDCategoryVideosRequest.page) && Intrinsics.m3933a((Object) this.limit, (Object) zYDCategoryVideosRequest.limit);
    }

    @NotNull
    public final String getCategory_id() {
        return this.category_id;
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
        return (((this.category_id.hashCode() * 31) + this.page.hashCode()) * 31) + this.limit.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDCategoryVideosRequest(category_id=" + this.category_id + ", page=" + this.page + ", limit=" + this.limit + ')';
    }

    public /* synthetic */ ZYDCategoryVideosRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "15" : str3);
    }
}
