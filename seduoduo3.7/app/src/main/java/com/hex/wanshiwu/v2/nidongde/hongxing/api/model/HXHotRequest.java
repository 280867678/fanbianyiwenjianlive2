package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXHotRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHotRequest */
/* loaded from: classes2.dex */
public final class HXHotRequest {
    @NotNull
    public final String cate;
    @NotNull
    public final String page;
    @NotNull
    public final String page_size;

    public HXHotRequest(@NotNull String page, @NotNull String page_size, @NotNull String cate) {
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(page_size, "page_size");
        Intrinsics.m3923c(cate, "cate");
        this.page = page;
        this.page_size = page_size;
        this.cate = cate;
    }

    public static /* synthetic */ HXHotRequest copy$default(HXHotRequest hXHotRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hXHotRequest.page;
        }
        if ((i & 2) != 0) {
            str2 = hXHotRequest.page_size;
        }
        if ((i & 4) != 0) {
            str3 = hXHotRequest.cate;
        }
        return hXHotRequest.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.page;
    }

    @NotNull
    public final String component2() {
        return this.page_size;
    }

    @NotNull
    public final String component3() {
        return this.cate;
    }

    @NotNull
    public final HXHotRequest copy(@NotNull String page, @NotNull String page_size, @NotNull String cate) {
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(page_size, "page_size");
        Intrinsics.m3923c(cate, "cate");
        return new HXHotRequest(page, page_size, cate);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXHotRequest)) {
            return false;
        }
        HXHotRequest hXHotRequest = (HXHotRequest) obj;
        return Intrinsics.m3933a((Object) this.page, (Object) hXHotRequest.page) && Intrinsics.m3933a((Object) this.page_size, (Object) hXHotRequest.page_size) && Intrinsics.m3933a((Object) this.cate, (Object) hXHotRequest.cate);
    }

    @NotNull
    public final String getCate() {
        return this.cate;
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
        return (((this.page.hashCode() * 31) + this.page_size.hashCode()) * 31) + this.cate.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXHotRequest(page=" + this.page + ", page_size=" + this.page_size + ", cate=" + this.cate + ')';
    }

    public /* synthetic */ HXHotRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "10" : str2, (i & 4) != 0 ? "2" : str3);
    }
}
