package com.hex.wanshiwu.v2.nidongde.qiukui.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiHomeCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiHomeCategoryModel */
/* loaded from: classes2.dex */
public final class QiuKuiHomeCategoryModel {

    /* renamed from: id */
    public final int f31092id;
    public final int is_ad;
    @NotNull
    public final List<QiuKuiVideo> list;
    @NotNull
    public final String name;

    public QiuKuiHomeCategoryModel(int i, @NotNull String name, int i2, @NotNull List<QiuKuiVideo> list) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(list, "list");
        this.f31092id = i;
        this.name = name;
        this.is_ad = i2;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiuKuiHomeCategoryModel copy$default(QiuKuiHomeCategoryModel qiuKuiHomeCategoryModel, int i, String str, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = qiuKuiHomeCategoryModel.f31092id;
        }
        if ((i3 & 2) != 0) {
            str = qiuKuiHomeCategoryModel.name;
        }
        if ((i3 & 4) != 0) {
            i2 = qiuKuiHomeCategoryModel.is_ad;
        }
        if ((i3 & 8) != 0) {
            list = qiuKuiHomeCategoryModel.list;
        }
        return qiuKuiHomeCategoryModel.copy(i, str, i2, list);
    }

    public final int component1() {
        return this.f31092id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.is_ad;
    }

    @NotNull
    public final List<QiuKuiVideo> component4() {
        return this.list;
    }

    @NotNull
    public final QiuKuiHomeCategoryModel copy(int i, @NotNull String name, int i2, @NotNull List<QiuKuiVideo> list) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(list, "list");
        return new QiuKuiHomeCategoryModel(i, name, i2, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiHomeCategoryModel)) {
            return false;
        }
        QiuKuiHomeCategoryModel qiuKuiHomeCategoryModel = (QiuKuiHomeCategoryModel) obj;
        return this.f31092id == qiuKuiHomeCategoryModel.f31092id && Intrinsics.m3933a((Object) this.name, (Object) qiuKuiHomeCategoryModel.name) && this.is_ad == qiuKuiHomeCategoryModel.is_ad && Intrinsics.m3933a(this.list, qiuKuiHomeCategoryModel.list);
    }

    public final int getId() {
        return this.f31092id;
    }

    @NotNull
    public final List<QiuKuiVideo> getList() {
        return this.list;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31092id).hashCode();
        hashCode2 = Integer.valueOf(this.is_ad).hashCode();
        return (((((hashCode * 31) + this.name.hashCode()) * 31) + hashCode2) * 31) + this.list.hashCode();
    }

    public final int is_ad() {
        return this.is_ad;
    }

    @NotNull
    public String toString() {
        return "QiuKuiHomeCategoryModel(id=" + this.f31092id + ", name=" + this.name + ", is_ad=" + this.is_ad + ", list=" + this.list + ')';
    }
}
