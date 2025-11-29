package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQCategoryVideoRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQCategoryVideoRequest */
/* loaded from: classes2.dex */
public final class WQSQCategoryVideoRequest {
    @NotNull
    public final String category_id;
    @NotNull
    public final String current;
    @NotNull
    public final String page;
    @NotNull
    public final String type;
    @NotNull
    public final String user_id;

    public WQSQCategoryVideoRequest(@NotNull String current, @NotNull String category_id, @NotNull String user_id, @NotNull String page, @NotNull String type) {
        Intrinsics.m3923c(current, "current");
        Intrinsics.m3923c(category_id, "category_id");
        Intrinsics.m3923c(user_id, "user_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(type, "type");
        this.current = current;
        this.category_id = category_id;
        this.user_id = user_id;
        this.page = page;
        this.type = type;
    }

    public static /* synthetic */ WQSQCategoryVideoRequest copy$default(WQSQCategoryVideoRequest wQSQCategoryVideoRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQCategoryVideoRequest.current;
        }
        if ((i & 2) != 0) {
            str2 = wQSQCategoryVideoRequest.category_id;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = wQSQCategoryVideoRequest.user_id;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = wQSQCategoryVideoRequest.page;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = wQSQCategoryVideoRequest.type;
        }
        return wQSQCategoryVideoRequest.copy(str, str6, str7, str8, str5);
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
        return this.type;
    }

    @NotNull
    public final WQSQCategoryVideoRequest copy(@NotNull String current, @NotNull String category_id, @NotNull String user_id, @NotNull String page, @NotNull String type) {
        Intrinsics.m3923c(current, "current");
        Intrinsics.m3923c(category_id, "category_id");
        Intrinsics.m3923c(user_id, "user_id");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(type, "type");
        return new WQSQCategoryVideoRequest(current, category_id, user_id, page, type);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQCategoryVideoRequest)) {
            return false;
        }
        WQSQCategoryVideoRequest wQSQCategoryVideoRequest = (WQSQCategoryVideoRequest) obj;
        return Intrinsics.m3933a((Object) this.current, (Object) wQSQCategoryVideoRequest.current) && Intrinsics.m3933a((Object) this.category_id, (Object) wQSQCategoryVideoRequest.category_id) && Intrinsics.m3933a((Object) this.user_id, (Object) wQSQCategoryVideoRequest.user_id) && Intrinsics.m3933a((Object) this.page, (Object) wQSQCategoryVideoRequest.page) && Intrinsics.m3933a((Object) this.type, (Object) wQSQCategoryVideoRequest.type);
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
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUser_id() {
        return this.user_id;
    }

    public int hashCode() {
        return (((((((this.current.hashCode() * 31) + this.category_id.hashCode()) * 31) + this.user_id.hashCode()) * 31) + this.page.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "WQSQCategoryVideoRequest(current=" + this.current + ", category_id=" + this.category_id + ", user_id=" + this.user_id + ", page=" + this.page + ", type=" + this.type + ')';
    }

    public /* synthetic */ WQSQCategoryVideoRequest(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "10" : str4, str5);
    }
}
