package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXCategoryListRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXCategoryListRequest */
/* loaded from: classes2.dex */
public final class HXCategoryListRequest {
    @NotNull
    public final String cate_id;
    @NotNull
    public final String page;
    @NotNull
    public final String page_size;

    public HXCategoryListRequest(@NotNull String cate_id, @NotNull String page, @NotNull String page_size) {
        Intrinsics.m3923c(cate_id, "cate_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(page_size, "page_size");
        this.cate_id = cate_id;
        this.page = page;
        this.page_size = page_size;
    }

    public static /* synthetic */ HXCategoryListRequest copy$default(HXCategoryListRequest hXCategoryListRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hXCategoryListRequest.cate_id;
        }
        if ((i & 2) != 0) {
            str2 = hXCategoryListRequest.page;
        }
        if ((i & 4) != 0) {
            str3 = hXCategoryListRequest.page_size;
        }
        return hXCategoryListRequest.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.cate_id;
    }

    @NotNull
    public final String component2() {
        return this.page;
    }

    @NotNull
    public final String component3() {
        return this.page_size;
    }

    @NotNull
    public final HXCategoryListRequest copy(@NotNull String cate_id, @NotNull String page, @NotNull String page_size) {
        Intrinsics.m3923c(cate_id, "cate_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(page_size, "page_size");
        return new HXCategoryListRequest(cate_id, page, page_size);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXCategoryListRequest)) {
            return false;
        }
        HXCategoryListRequest hXCategoryListRequest = (HXCategoryListRequest) obj;
        return Intrinsics.m3933a((Object) this.cate_id, (Object) hXCategoryListRequest.cate_id) && Intrinsics.m3933a((Object) this.page, (Object) hXCategoryListRequest.page) && Intrinsics.m3933a((Object) this.page_size, (Object) hXCategoryListRequest.page_size);
    }

    @NotNull
    public final String getCate_id() {
        return this.cate_id;
    }

    @NotNull
    public final String getPage() {
        return this.page;
    }

    @NotNull
    public final String getPage_size() {
        return this.page_size;
    }

    public int hashCode() {
        return (((this.cate_id.hashCode() * 31) + this.page.hashCode()) * 31) + this.page_size.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXCategoryListRequest(cate_id=" + this.cate_id + ", page=" + this.page + ", page_size=" + this.page_size + ')';
    }

    public /* synthetic */ HXCategoryListRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "10" : str3);
    }
}
