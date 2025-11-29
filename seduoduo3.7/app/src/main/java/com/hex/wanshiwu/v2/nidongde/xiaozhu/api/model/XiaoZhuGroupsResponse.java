package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuGroupsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupsResponse */
/* loaded from: classes2.dex */
public final class XiaoZhuGroupsResponse {
    @NotNull
    public final List<XiaoZhuGroup> groups;

    public XiaoZhuGroupsResponse(@NotNull List<XiaoZhuGroup> groups) {
        Intrinsics.m3923c(groups, "groups");
        this.groups = groups;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuGroupsResponse copy$default(XiaoZhuGroupsResponse xiaoZhuGroupsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoZhuGroupsResponse.groups;
        }
        return xiaoZhuGroupsResponse.copy(list);
    }

    @NotNull
    public final List<XiaoZhuGroup> component1() {
        return this.groups;
    }

    @NotNull
    public final XiaoZhuGroupsResponse copy(@NotNull List<XiaoZhuGroup> groups) {
        Intrinsics.m3923c(groups, "groups");
        return new XiaoZhuGroupsResponse(groups);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuGroupsResponse) && Intrinsics.m3933a(this.groups, ((XiaoZhuGroupsResponse) obj).groups);
    }

    @NotNull
    public final List<XiaoZhuGroup> getGroups() {
        return this.groups;
    }

    public int hashCode() {
        return this.groups.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiaoZhuGroupsResponse(groups=" + this.groups + ')';
    }
}
