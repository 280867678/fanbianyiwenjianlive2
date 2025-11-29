package com.hex.wanshiwu.v2.nidongde.yumi.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuMiShouYeModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiShouYeModel */
/* loaded from: classes2.dex */
public final class YuMiShouYeModel {
    @NotNull
    public final List<YuMiVideoModel> list;

    public YuMiShouYeModel(@NotNull List<YuMiVideoModel> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YuMiShouYeModel copy$default(YuMiShouYeModel yuMiShouYeModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yuMiShouYeModel.list;
        }
        return yuMiShouYeModel.copy(list);
    }

    @NotNull
    public final List<YuMiVideoModel> component1() {
        return this.list;
    }

    @NotNull
    public final YuMiShouYeModel copy(@NotNull List<YuMiVideoModel> list) {
        Intrinsics.m3923c(list, "list");
        return new YuMiShouYeModel(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YuMiShouYeModel) && Intrinsics.m3933a(this.list, ((YuMiShouYeModel) obj).list);
    }

    @NotNull
    public final List<YuMiVideoModel> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "YuMiShouYeModel(list=" + this.list + ')';
    }
}
