package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuGroupsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupsResponse */
/* loaded from: classes.dex */
public final class XiaoZhuGroupsResponse {
    private final List<XiaoZhuGroup> groups;

    public XiaoZhuGroupsResponse(List<XiaoZhuGroup> list) {
        C5964j.m2153e(list, "groups");
        this.groups = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuGroupsResponse copy$default(XiaoZhuGroupsResponse xiaoZhuGroupsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoZhuGroupsResponse.groups;
        }
        return xiaoZhuGroupsResponse.copy(list);
    }

    public final List<XiaoZhuGroup> component1() {
        return this.groups;
    }

    public final XiaoZhuGroupsResponse copy(List<XiaoZhuGroup> list) {
        C5964j.m2153e(list, "groups");
        return new XiaoZhuGroupsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuGroupsResponse) && C5964j.m2157a(this.groups, ((XiaoZhuGroupsResponse) obj).groups);
    }

    public final List<XiaoZhuGroup> getGroups() {
        return this.groups;
    }

    public int hashCode() {
        return this.groups.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiaoZhuGroupsResponse(groups="), this.groups, ')');
    }
}
