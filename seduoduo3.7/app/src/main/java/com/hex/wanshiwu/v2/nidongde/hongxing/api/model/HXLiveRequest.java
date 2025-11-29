package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXLiveRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveRequest */
/* loaded from: classes2.dex */
public final class HXLiveRequest {
    @NotNull
    public final String cid;
    @NotNull
    public final String page;
    @NotNull
    public final String page_size;

    public HXLiveRequest(@NotNull String page, @NotNull String page_size, @NotNull String cid) {
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(page_size, "page_size");
        Intrinsics.m3923c(cid, "cid");
        this.page = page;
        this.page_size = page_size;
        this.cid = cid;
    }

    public static /* synthetic */ HXLiveRequest copy$default(HXLiveRequest hXLiveRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hXLiveRequest.page;
        }
        if ((i & 2) != 0) {
            str2 = hXLiveRequest.page_size;
        }
        if ((i & 4) != 0) {
            str3 = hXLiveRequest.cid;
        }
        return hXLiveRequest.copy(str, str2, str3);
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
        return this.cid;
    }

    @NotNull
    public final HXLiveRequest copy(@NotNull String page, @NotNull String page_size, @NotNull String cid) {
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(page_size, "page_size");
        Intrinsics.m3923c(cid, "cid");
        return new HXLiveRequest(page, page_size, cid);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXLiveRequest)) {
            return false;
        }
        HXLiveRequest hXLiveRequest = (HXLiveRequest) obj;
        return Intrinsics.m3933a((Object) this.page, (Object) hXLiveRequest.page) && Intrinsics.m3933a((Object) this.page_size, (Object) hXLiveRequest.page_size) && Intrinsics.m3933a((Object) this.cid, (Object) hXLiveRequest.cid);
    }

    @NotNull
    public final String getCid() {
        return this.cid;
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
        return (((this.page.hashCode() * 31) + this.page_size.hashCode()) * 31) + this.cid.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXLiveRequest(page=" + this.page + ", page_size=" + this.page_size + ", cid=" + this.cid + ')';
    }

    public /* synthetic */ HXLiveRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "10" : str2, (i & 4) != 0 ? "1" : str3);
    }
}
