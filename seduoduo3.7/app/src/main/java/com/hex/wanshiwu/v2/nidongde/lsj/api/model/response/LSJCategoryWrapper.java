package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJCategoryWrapper.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategoryWrapper */
/* loaded from: classes2.dex */
public final class LSJCategoryWrapper {
    @NotNull
    public final String requestParam;
    @NotNull
    public final String title;

    public LSJCategoryWrapper(@NotNull String title, @NotNull String requestParam) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(requestParam, "requestParam");
        this.title = title;
        this.requestParam = requestParam;
    }

    public static /* synthetic */ LSJCategoryWrapper copy$default(LSJCategoryWrapper lSJCategoryWrapper, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJCategoryWrapper.title;
        }
        if ((i & 2) != 0) {
            str2 = lSJCategoryWrapper.requestParam;
        }
        return lSJCategoryWrapper.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.requestParam;
    }

    @NotNull
    public final LSJCategoryWrapper copy(@NotNull String title, @NotNull String requestParam) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(requestParam, "requestParam");
        return new LSJCategoryWrapper(title, requestParam);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJCategoryWrapper)) {
            return false;
        }
        LSJCategoryWrapper lSJCategoryWrapper = (LSJCategoryWrapper) obj;
        return Intrinsics.m3933a((Object) this.title, (Object) lSJCategoryWrapper.title) && Intrinsics.m3933a((Object) this.requestParam, (Object) lSJCategoryWrapper.requestParam);
    }

    @NotNull
    public final String getRequestParam() {
        return this.requestParam;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.requestParam.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJCategoryWrapper(title=" + this.title + ", requestParam=" + this.requestParam + ')';
    }
}
