package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDCategoryRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDCategoryRequest */
/* loaded from: classes2.dex */
public final class ZYDCategoryRequest extends ZYDBaseRequest {
    @NotNull
    public final String category_id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDCategoryRequest(@NotNull String category_id) {
        super(null, 1, null);
        Intrinsics.m3923c(category_id, "category_id");
        this.category_id = category_id;
    }

    public static /* synthetic */ ZYDCategoryRequest copy$default(ZYDCategoryRequest zYDCategoryRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDCategoryRequest.category_id;
        }
        return zYDCategoryRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.category_id;
    }

    @NotNull
    public final ZYDCategoryRequest copy(@NotNull String category_id) {
        Intrinsics.m3923c(category_id, "category_id");
        return new ZYDCategoryRequest(category_id);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDCategoryRequest) && Intrinsics.m3933a((Object) this.category_id, (Object) ((ZYDCategoryRequest) obj).category_id);
    }

    @NotNull
    public final String getCategory_id() {
        return this.category_id;
    }

    public int hashCode() {
        return this.category_id.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDCategoryRequest(category_id=" + this.category_id + ')';
    }
}
