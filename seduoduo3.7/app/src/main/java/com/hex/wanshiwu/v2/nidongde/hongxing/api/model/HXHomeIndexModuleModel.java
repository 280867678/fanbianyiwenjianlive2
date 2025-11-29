package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXHomeIndexModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHomeIndexModuleModel */
/* loaded from: classes2.dex */
public final class HXHomeIndexModuleModel {

    /* renamed from: id */
    public final int f29920id;
    @Nullable
    public final List<HXVideo> lists;
    @NotNull
    public final String title;

    public HXHomeIndexModuleModel(int i, @NotNull String title, @Nullable List<HXVideo> list) {
        Intrinsics.m3923c(title, "title");
        this.f29920id = i;
        this.title = title;
        this.lists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXHomeIndexModuleModel copy$default(HXHomeIndexModuleModel hXHomeIndexModuleModel, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hXHomeIndexModuleModel.f29920id;
        }
        if ((i2 & 2) != 0) {
            str = hXHomeIndexModuleModel.title;
        }
        if ((i2 & 4) != 0) {
            list = hXHomeIndexModuleModel.lists;
        }
        return hXHomeIndexModuleModel.copy(i, str, list);
    }

    public final int component1() {
        return this.f29920id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @Nullable
    public final List<HXVideo> component3() {
        return this.lists;
    }

    @NotNull
    public final HXHomeIndexModuleModel copy(int i, @NotNull String title, @Nullable List<HXVideo> list) {
        Intrinsics.m3923c(title, "title");
        return new HXHomeIndexModuleModel(i, title, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXHomeIndexModuleModel)) {
            return false;
        }
        HXHomeIndexModuleModel hXHomeIndexModuleModel = (HXHomeIndexModuleModel) obj;
        return this.f29920id == hXHomeIndexModuleModel.f29920id && Intrinsics.m3933a((Object) this.title, (Object) hXHomeIndexModuleModel.title) && Intrinsics.m3933a(this.lists, hXHomeIndexModuleModel.lists);
    }

    public final int getId() {
        return this.f29920id;
    }

    @Nullable
    public final List<HXVideo> getLists() {
        return this.lists;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29920id).hashCode();
        int hashCode2 = ((hashCode * 31) + this.title.hashCode()) * 31;
        List<HXVideo> list = this.lists;
        return hashCode2 + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "HXHomeIndexModuleModel(id=" + this.f29920id + ", title=" + this.title + ", lists=" + this.lists + ')';
    }
}
