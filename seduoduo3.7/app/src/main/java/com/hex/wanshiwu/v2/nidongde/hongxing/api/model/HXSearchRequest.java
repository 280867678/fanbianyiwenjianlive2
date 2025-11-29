package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXSearchRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXSearchRequest */
/* loaded from: classes2.dex */
public final class HXSearchRequest {
    @NotNull
    public final String keyword;
    @NotNull
    public final String page;
    @NotNull
    public final String page_size;

    public HXSearchRequest(@NotNull String keyword, @NotNull String page, @NotNull String page_size) {
        Intrinsics.m3923c(keyword, "keyword");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(page_size, "page_size");
        this.keyword = keyword;
        this.page = page;
        this.page_size = page_size;
    }

    public static /* synthetic */ HXSearchRequest copy$default(HXSearchRequest hXSearchRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hXSearchRequest.keyword;
        }
        if ((i & 2) != 0) {
            str2 = hXSearchRequest.page;
        }
        if ((i & 4) != 0) {
            str3 = hXSearchRequest.page_size;
        }
        return hXSearchRequest.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.keyword;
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
    public final HXSearchRequest copy(@NotNull String keyword, @NotNull String page, @NotNull String page_size) {
        Intrinsics.m3923c(keyword, "keyword");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(page_size, "page_size");
        return new HXSearchRequest(keyword, page, page_size);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXSearchRequest)) {
            return false;
        }
        HXSearchRequest hXSearchRequest = (HXSearchRequest) obj;
        return Intrinsics.m3933a((Object) this.keyword, (Object) hXSearchRequest.keyword) && Intrinsics.m3933a((Object) this.page, (Object) hXSearchRequest.page) && Intrinsics.m3933a((Object) this.page_size, (Object) hXSearchRequest.page_size);
    }

    @NotNull
    public final String getKeyword() {
        return this.keyword;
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
        return (((this.keyword.hashCode() * 31) + this.page.hashCode()) * 31) + this.page_size.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXSearchRequest(keyword=" + this.keyword + ", page=" + this.page + ", page_size=" + this.page_size + ')';
    }

    public /* synthetic */ HXSearchRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "10" : str3);
    }
}
