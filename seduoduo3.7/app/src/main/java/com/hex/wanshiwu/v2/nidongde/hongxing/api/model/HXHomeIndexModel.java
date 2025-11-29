package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXHomeIndexModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHomeIndexModel */
/* loaded from: classes2.dex */
public final class HXHomeIndexModel {
    @NotNull
    public final HXHomeIndexModuleModel head;
    @NotNull
    public final HXHomeIndexModuleModel may;
    @NotNull
    public final List<HXHomeIndexModuleModel> module;

    public HXHomeIndexModel(@NotNull HXHomeIndexModuleModel head, @NotNull HXHomeIndexModuleModel may, @NotNull List<HXHomeIndexModuleModel> module) {
        Intrinsics.m3923c(head, "head");
        Intrinsics.m3923c(may, "may");
        Intrinsics.m3923c(module, "module");
        this.head = head;
        this.may = may;
        this.module = module;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXHomeIndexModel copy$default(HXHomeIndexModel hXHomeIndexModel, HXHomeIndexModuleModel hXHomeIndexModuleModel, HXHomeIndexModuleModel hXHomeIndexModuleModel2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            hXHomeIndexModuleModel = hXHomeIndexModel.head;
        }
        if ((i & 2) != 0) {
            hXHomeIndexModuleModel2 = hXHomeIndexModel.may;
        }
        if ((i & 4) != 0) {
            list = hXHomeIndexModel.module;
        }
        return hXHomeIndexModel.copy(hXHomeIndexModuleModel, hXHomeIndexModuleModel2, list);
    }

    @NotNull
    public final HXHomeIndexModuleModel component1() {
        return this.head;
    }

    @NotNull
    public final HXHomeIndexModuleModel component2() {
        return this.may;
    }

    @NotNull
    public final List<HXHomeIndexModuleModel> component3() {
        return this.module;
    }

    @NotNull
    public final HXHomeIndexModel copy(@NotNull HXHomeIndexModuleModel head, @NotNull HXHomeIndexModuleModel may, @NotNull List<HXHomeIndexModuleModel> module) {
        Intrinsics.m3923c(head, "head");
        Intrinsics.m3923c(may, "may");
        Intrinsics.m3923c(module, "module");
        return new HXHomeIndexModel(head, may, module);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXHomeIndexModel)) {
            return false;
        }
        HXHomeIndexModel hXHomeIndexModel = (HXHomeIndexModel) obj;
        return Intrinsics.m3933a(this.head, hXHomeIndexModel.head) && Intrinsics.m3933a(this.may, hXHomeIndexModel.may) && Intrinsics.m3933a(this.module, hXHomeIndexModel.module);
    }

    @NotNull
    public final HXHomeIndexModuleModel getHead() {
        return this.head;
    }

    @NotNull
    public final HXHomeIndexModuleModel getMay() {
        return this.may;
    }

    @NotNull
    public final List<HXHomeIndexModuleModel> getModule() {
        return this.module;
    }

    public int hashCode() {
        return (((this.head.hashCode() * 31) + this.may.hashCode()) * 31) + this.module.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXHomeIndexModel(head=" + this.head + ", may=" + this.may + ", module=" + this.module + ')';
    }
}
