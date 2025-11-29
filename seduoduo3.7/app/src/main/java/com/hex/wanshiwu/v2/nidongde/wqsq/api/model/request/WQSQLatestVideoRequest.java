package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQLatestVideoRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQLatestVideoRequest */
/* loaded from: classes2.dex */
public final class WQSQLatestVideoRequest {
    @NotNull
    public final String current;
    @NotNull
    public final String order;
    @NotNull
    public final String page;
    @NotNull
    public final String type;
    @NotNull
    public final String user_id;

    public WQSQLatestVideoRequest(@NotNull String current, @NotNull String user_id, @NotNull String page, @NotNull String type, @NotNull String order) {
        Intrinsics.m3923c(current, "current");
        Intrinsics.m3923c(user_id, "user_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(order, "order");
        this.current = current;
        this.user_id = user_id;
        this.page = page;
        this.type = type;
        this.order = order;
    }

    public static /* synthetic */ WQSQLatestVideoRequest copy$default(WQSQLatestVideoRequest wQSQLatestVideoRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQLatestVideoRequest.current;
        }
        if ((i & 2) != 0) {
            str2 = wQSQLatestVideoRequest.user_id;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = wQSQLatestVideoRequest.page;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = wQSQLatestVideoRequest.type;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = wQSQLatestVideoRequest.order;
        }
        return wQSQLatestVideoRequest.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.current;
    }

    @NotNull
    public final String component2() {
        return this.user_id;
    }

    @NotNull
    public final String component3() {
        return this.page;
    }

    @NotNull
    public final String component4() {
        return this.type;
    }

    @NotNull
    public final String component5() {
        return this.order;
    }

    @NotNull
    public final WQSQLatestVideoRequest copy(@NotNull String current, @NotNull String user_id, @NotNull String page, @NotNull String type, @NotNull String order) {
        Intrinsics.m3923c(current, "current");
        Intrinsics.m3923c(user_id, "user_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(order, "order");
        return new WQSQLatestVideoRequest(current, user_id, page, type, order);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQLatestVideoRequest)) {
            return false;
        }
        WQSQLatestVideoRequest wQSQLatestVideoRequest = (WQSQLatestVideoRequest) obj;
        return Intrinsics.m3933a((Object) this.current, (Object) wQSQLatestVideoRequest.current) && Intrinsics.m3933a((Object) this.user_id, (Object) wQSQLatestVideoRequest.user_id) && Intrinsics.m3933a((Object) this.page, (Object) wQSQLatestVideoRequest.page) && Intrinsics.m3933a((Object) this.type, (Object) wQSQLatestVideoRequest.type) && Intrinsics.m3933a((Object) this.order, (Object) wQSQLatestVideoRequest.order);
    }

    @NotNull
    public final String getCurrent() {
        return this.current;
    }

    @NotNull
    public final String getOrder() {
        return this.order;
    }

    @NotNull
    public final String getPage() {
        return this.page;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUser_id() {
        return this.user_id;
    }

    public int hashCode() {
        return (((((((this.current.hashCode() * 31) + this.user_id.hashCode()) * 31) + this.page.hashCode()) * 31) + this.type.hashCode()) * 31) + this.order.hashCode();
    }

    @NotNull
    public String toString() {
        return "WQSQLatestVideoRequest(current=" + this.current + ", user_id=" + this.user_id + ", page=" + this.page + ", type=" + this.type + ", order=" + this.order + ')';
    }

    public /* synthetic */ WQSQLatestVideoRequest(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "10" : str3, (i & 8) != 0 ? "0" : str4, (i & 16) != 0 ? "3" : str5);
    }
}
