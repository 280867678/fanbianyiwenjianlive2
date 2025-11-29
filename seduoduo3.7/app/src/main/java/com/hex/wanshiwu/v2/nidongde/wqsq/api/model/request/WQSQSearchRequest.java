package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQSearchRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQSearchRequest */
/* loaded from: classes2.dex */
public final class WQSQSearchRequest {
    @NotNull
    public final String current;
    @NotNull
    public final String keywords;
    @NotNull
    public final String page;

    public WQSQSearchRequest(@NotNull String current, @NotNull String keywords, @NotNull String page) {
        Intrinsics.m3923c(current, "current");
        Intrinsics.m3923c(keywords, "keywords");
        Intrinsics.m3923c(page, "page");
        this.current = current;
        this.keywords = keywords;
        this.page = page;
    }

    public static /* synthetic */ WQSQSearchRequest copy$default(WQSQSearchRequest wQSQSearchRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQSearchRequest.current;
        }
        if ((i & 2) != 0) {
            str2 = wQSQSearchRequest.keywords;
        }
        if ((i & 4) != 0) {
            str3 = wQSQSearchRequest.page;
        }
        return wQSQSearchRequest.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.current;
    }

    @NotNull
    public final String component2() {
        return this.keywords;
    }

    @NotNull
    public final String component3() {
        return this.page;
    }

    @NotNull
    public final WQSQSearchRequest copy(@NotNull String current, @NotNull String keywords, @NotNull String page) {
        Intrinsics.m3923c(current, "current");
        Intrinsics.m3923c(keywords, "keywords");
        Intrinsics.m3923c(page, "page");
        return new WQSQSearchRequest(current, keywords, page);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQSearchRequest)) {
            return false;
        }
        WQSQSearchRequest wQSQSearchRequest = (WQSQSearchRequest) obj;
        return Intrinsics.m3933a((Object) this.current, (Object) wQSQSearchRequest.current) && Intrinsics.m3933a((Object) this.keywords, (Object) wQSQSearchRequest.keywords) && Intrinsics.m3933a((Object) this.page, (Object) wQSQSearchRequest.page);
    }

    @NotNull
    public final String getCurrent() {
        return this.current;
    }

    @NotNull
    public final String getKeywords() {
        return this.keywords;
    }

    @NotNull
    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return (((this.current.hashCode() * 31) + this.keywords.hashCode()) * 31) + this.page.hashCode();
    }

    @NotNull
    public String toString() {
        return "WQSQSearchRequest(current=" + this.current + ", keywords=" + this.keywords + ", page=" + this.page + ')';
    }

    public /* synthetic */ WQSQSearchRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "10" : str3);
    }
}
