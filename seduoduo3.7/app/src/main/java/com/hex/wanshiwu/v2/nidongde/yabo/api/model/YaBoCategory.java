package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoCategory */
/* loaded from: classes2.dex */
public final class YaBoCategory {
    @NotNull

    /* renamed from: id */
    public final String f31998id;
    @NotNull
    public final String name;

    public YaBoCategory(@NotNull String name, @NotNull String id) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(id, "id");
        this.name = name;
        this.f31998id = id;
    }

    public static /* synthetic */ YaBoCategory copy$default(YaBoCategory yaBoCategory, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yaBoCategory.name;
        }
        if ((i & 2) != 0) {
            str2 = yaBoCategory.f31998id;
        }
        return yaBoCategory.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.f31998id;
    }

    @NotNull
    public final YaBoCategory copy(@NotNull String name, @NotNull String id) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(id, "id");
        return new YaBoCategory(name, id);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoCategory)) {
            return false;
        }
        YaBoCategory yaBoCategory = (YaBoCategory) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) yaBoCategory.name) && Intrinsics.m3933a((Object) this.f31998id, (Object) yaBoCategory.f31998id);
    }

    @NotNull
    public final String getId() {
        return this.f31998id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.f31998id.hashCode();
    }

    @NotNull
    public String toString() {
        return "YaBoCategory(name=" + this.name + ", id=" + this.f31998id + ')';
    }
}
