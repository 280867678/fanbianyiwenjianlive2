package com.hex.wanshiwu.v2.nidongde.zhibo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZBReMenResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBInfo */
/* loaded from: classes2.dex */
public final class ZBInfo {
    @NotNull
    public final List<ZBReMenData> list;

    public ZBInfo(@NotNull List<ZBReMenData> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZBInfo copy$default(ZBInfo zBInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zBInfo.list;
        }
        return zBInfo.copy(list);
    }

    @NotNull
    public final List<ZBReMenData> component1() {
        return this.list;
    }

    @NotNull
    public final ZBInfo copy(@NotNull List<ZBReMenData> list) {
        Intrinsics.m3923c(list, "list");
        return new ZBInfo(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZBInfo) && Intrinsics.m3933a(this.list, ((ZBInfo) obj).list);
    }

    @NotNull
    public final List<ZBReMenData> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZBInfo(list=" + this.list + ')';
    }
}
