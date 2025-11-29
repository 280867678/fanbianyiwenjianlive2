package com.hex.wanshiwu.v2.nidongde.aiqu.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AiQuCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuCategoryModel */
/* loaded from: classes2.dex */
public final class AiQuCategoryModel {

    /* renamed from: id */
    public final int f29275id;
    @NotNull
    public final String name;
    public final int sort;

    public AiQuCategoryModel(int i, @NotNull String name, int i2) {
        Intrinsics.m3923c(name, "name");
        this.f29275id = i;
        this.name = name;
        this.sort = i2;
    }

    public static /* synthetic */ AiQuCategoryModel copy$default(AiQuCategoryModel aiQuCategoryModel, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = aiQuCategoryModel.f29275id;
        }
        if ((i3 & 2) != 0) {
            str = aiQuCategoryModel.name;
        }
        if ((i3 & 4) != 0) {
            i2 = aiQuCategoryModel.sort;
        }
        return aiQuCategoryModel.copy(i, str, i2);
    }

    public final int component1() {
        return this.f29275id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.sort;
    }

    @NotNull
    public final AiQuCategoryModel copy(int i, @NotNull String name, int i2) {
        Intrinsics.m3923c(name, "name");
        return new AiQuCategoryModel(i, name, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuCategoryModel)) {
            return false;
        }
        AiQuCategoryModel aiQuCategoryModel = (AiQuCategoryModel) obj;
        return this.f29275id == aiQuCategoryModel.f29275id && Intrinsics.m3933a((Object) this.name, (Object) aiQuCategoryModel.name) && this.sort == aiQuCategoryModel.sort;
    }

    public final int getId() {
        return this.f29275id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getSort() {
        return this.sort;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f29275id).hashCode();
        hashCode2 = Integer.valueOf(this.sort).hashCode();
        return (((hashCode * 31) + this.name.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "AiQuCategoryModel(id=" + this.f29275id + ", name=" + this.name + ", sort=" + this.sort + ')';
    }
}
