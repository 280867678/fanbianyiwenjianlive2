package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTCategoriesResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCategoryModel */
/* loaded from: classes2.dex */
public final class LTCategoryModel {
    public final int category_id;
    @NotNull
    public final String category_image;
    @NotNull
    public final String category_name;

    public LTCategoryModel(int i, @NotNull String category_name, @NotNull String category_image) {
        Intrinsics.m3923c(category_name, "category_name");
        Intrinsics.m3923c(category_image, "category_image");
        this.category_id = i;
        this.category_name = category_name;
        this.category_image = category_image;
    }

    public static /* synthetic */ LTCategoryModel copy$default(LTCategoryModel lTCategoryModel, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lTCategoryModel.category_id;
        }
        if ((i2 & 2) != 0) {
            str = lTCategoryModel.category_name;
        }
        if ((i2 & 4) != 0) {
            str2 = lTCategoryModel.category_image;
        }
        return lTCategoryModel.copy(i, str, str2);
    }

    public final int component1() {
        return this.category_id;
    }

    @NotNull
    public final String component2() {
        return this.category_name;
    }

    @NotNull
    public final String component3() {
        return this.category_image;
    }

    @NotNull
    public final LTCategoryModel copy(int i, @NotNull String category_name, @NotNull String category_image) {
        Intrinsics.m3923c(category_name, "category_name");
        Intrinsics.m3923c(category_image, "category_image");
        return new LTCategoryModel(i, category_name, category_image);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTCategoryModel)) {
            return false;
        }
        LTCategoryModel lTCategoryModel = (LTCategoryModel) obj;
        return this.category_id == lTCategoryModel.category_id && Intrinsics.m3933a((Object) this.category_name, (Object) lTCategoryModel.category_name) && Intrinsics.m3933a((Object) this.category_image, (Object) lTCategoryModel.category_image);
    }

    public final int getCategory_id() {
        return this.category_id;
    }

    @NotNull
    public final String getCategory_image() {
        return this.category_image;
    }

    @NotNull
    public final String getCategory_name() {
        return this.category_name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.category_id).hashCode();
        return (((hashCode * 31) + this.category_name.hashCode()) * 31) + this.category_image.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTCategoryModel(category_id=" + this.category_id + ", category_name=" + this.category_name + ", category_image=" + this.category_image + ')';
    }
}
