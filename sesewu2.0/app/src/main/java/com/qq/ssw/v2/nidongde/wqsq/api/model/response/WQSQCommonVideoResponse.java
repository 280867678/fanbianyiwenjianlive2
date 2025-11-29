package com.qq.ssw.v2.nidongde.wqsq.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WQSQCommonVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse */
/* loaded from: classes.dex */
public final class WQSQCommonVideoResponse {
    private final List<WQSQVideo> lists;

    public WQSQCommonVideoResponse(List<WQSQVideo> list) {
        C5964j.m2153e(list, "lists");
        this.lists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQCommonVideoResponse copy$default(WQSQCommonVideoResponse wQSQCommonVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = wQSQCommonVideoResponse.lists;
        }
        return wQSQCommonVideoResponse.copy(list);
    }

    public final List<WQSQVideo> component1() {
        return this.lists;
    }

    public final WQSQCommonVideoResponse copy(List<WQSQVideo> list) {
        C5964j.m2153e(list, "lists");
        return new WQSQCommonVideoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WQSQCommonVideoResponse) && C5964j.m2157a(this.lists, ((WQSQCommonVideoResponse) obj).lists);
    }

    public final List<WQSQVideo> getLists() {
        return this.lists;
    }

    public int hashCode() {
        return this.lists.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("WQSQCommonVideoResponse(lists="), this.lists, ')');
    }
}
