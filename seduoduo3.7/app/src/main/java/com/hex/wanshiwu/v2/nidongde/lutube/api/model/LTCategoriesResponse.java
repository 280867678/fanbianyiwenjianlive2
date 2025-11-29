package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTCategoriesResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCategoriesResponse */
/* loaded from: classes2.dex */
public final class LTCategoriesResponse {
    @NotNull
    public final List<LTCategoryModel> categories;

    public LTCategoriesResponse(@NotNull List<LTCategoryModel> categories) {
        Intrinsics.m3923c(categories, "categories");
        this.categories = categories;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTCategoriesResponse copy$default(LTCategoriesResponse lTCategoriesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTCategoriesResponse.categories;
        }
        return lTCategoriesResponse.copy(list);
    }

    @NotNull
    public final List<LTCategoryModel> component1() {
        return this.categories;
    }

    @NotNull
    public final LTCategoriesResponse copy(@NotNull List<LTCategoryModel> categories) {
        Intrinsics.m3923c(categories, "categories");
        return new LTCategoriesResponse(categories);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTCategoriesResponse) && Intrinsics.m3933a(this.categories, ((LTCategoriesResponse) obj).categories);
    }

    @NotNull
    public final List<LTCategoryModel> getCategories() {
        return this.categories;
    }

    public int hashCode() {
        return this.categories.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTCategoriesResponse(categories=" + this.categories + ')';
    }
}
