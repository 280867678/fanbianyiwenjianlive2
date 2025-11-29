package com.hex.wanshiwu.v2.nidongde.qiukui.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiCategory */
/* loaded from: classes2.dex */
public final class QiuKuiCategory {

    /* renamed from: id */
    public final int f31091id;
    @NotNull
    public final String name;

    public QiuKuiCategory(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.f31091id = i;
        this.name = name;
    }

    public static /* synthetic */ QiuKuiCategory copy$default(QiuKuiCategory qiuKuiCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qiuKuiCategory.f31091id;
        }
        if ((i2 & 2) != 0) {
            str = qiuKuiCategory.name;
        }
        return qiuKuiCategory.copy(i, str);
    }

    public final int component1() {
        return this.f31091id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final QiuKuiCategory copy(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new QiuKuiCategory(i, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiCategory)) {
            return false;
        }
        QiuKuiCategory qiuKuiCategory = (QiuKuiCategory) obj;
        return this.f31091id == qiuKuiCategory.f31091id && Intrinsics.m3933a((Object) this.name, (Object) qiuKuiCategory.name);
    }

    public final int getId() {
        return this.f31091id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31091id).hashCode();
        return (hashCode * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiuKuiCategory(id=" + this.f31091id + ", name=" + this.name + ')';
    }
}
