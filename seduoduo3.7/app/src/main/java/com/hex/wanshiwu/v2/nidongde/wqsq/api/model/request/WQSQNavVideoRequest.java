package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQNavVideoRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQNavVideoRequest */
/* loaded from: classes2.dex */
public final class WQSQNavVideoRequest {
    @NotNull
    public final String category_id;
    @NotNull
    public final String current;
    @NotNull
    public final String is_best;
    @NotNull
    public final String page;
    @NotNull
    public final String user_id;

    public WQSQNavVideoRequest(@NotNull String current, @NotNull String category_id, @NotNull String user_id, @NotNull String page, @NotNull String is_best) {
        Intrinsics.m3923c(current, "current");
        Intrinsics.m3923c(category_id, "category_id");
        Intrinsics.m3923c(user_id, "user_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(is_best, "is_best");
        this.current = current;
        this.category_id = category_id;
        this.user_id = user_id;
        this.page = page;
        this.is_best = is_best;
    }

    public static /* synthetic */ WQSQNavVideoRequest copy$default(WQSQNavVideoRequest wQSQNavVideoRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQNavVideoRequest.current;
        }
        if ((i & 2) != 0) {
            str2 = wQSQNavVideoRequest.category_id;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = wQSQNavVideoRequest.user_id;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = wQSQNavVideoRequest.page;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = wQSQNavVideoRequest.is_best;
        }
        return wQSQNavVideoRequest.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.current;
    }

    @NotNull
    public final String component2() {
        return this.category_id;
    }

    @NotNull
    public final String component3() {
        return this.user_id;
    }

    @NotNull
    public final String component4() {
        return this.page;
    }

    @NotNull
    public final String component5() {
        return this.is_best;
    }

    @NotNull
    public final WQSQNavVideoRequest copy(@NotNull String current, @NotNull String category_id, @NotNull String user_id, @NotNull String page, @NotNull String is_best) {
        Intrinsics.m3923c(current, "current");
        Intrinsics.m3923c(category_id, "category_id");
        Intrinsics.m3923c(user_id, "user_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(is_best, "is_best");
        return new WQSQNavVideoRequest(current, category_id, user_id, page, is_best);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQNavVideoRequest)) {
            return false;
        }
        WQSQNavVideoRequest wQSQNavVideoRequest = (WQSQNavVideoRequest) obj;
        return Intrinsics.m3933a((Object) this.current, (Object) wQSQNavVideoRequest.current) && Intrinsics.m3933a((Object) this.category_id, (Object) wQSQNavVideoRequest.category_id) && Intrinsics.m3933a((Object) this.user_id, (Object) wQSQNavVideoRequest.user_id) && Intrinsics.m3933a((Object) this.page, (Object) wQSQNavVideoRequest.page) && Intrinsics.m3933a((Object) this.is_best, (Object) wQSQNavVideoRequest.is_best);
    }

    @NotNull
    public final String getCategory_id() {
        return this.category_id;
    }

    @NotNull
    public final String getCurrent() {
        return this.current;
    }

    @NotNull
    public final String getPage() {
        return this.page;
    }

    @NotNull
    public final String getUser_id() {
        return this.user_id;
    }

    public int hashCode() {
        return (((((((this.current.hashCode() * 31) + this.category_id.hashCode()) * 31) + this.user_id.hashCode()) * 31) + this.page.hashCode()) * 31) + this.is_best.hashCode();
    }

    @NotNull
    public final String is_best() {
        return this.is_best;
    }

    @NotNull
    public String toString() {
        return "WQSQNavVideoRequest(current=" + this.current + ", category_id=" + this.category_id + ", user_id=" + this.user_id + ", page=" + this.page + ", is_best=" + this.is_best + ')';
    }

    public /* synthetic */ WQSQNavVideoRequest(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "14" : str4, (i & 16) != 0 ? "0" : str5);
    }
}
