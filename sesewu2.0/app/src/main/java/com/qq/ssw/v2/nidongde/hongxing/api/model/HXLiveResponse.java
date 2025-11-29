package com.qq.ssw.v2.nidongde.hongxing.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXLiveResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveResponse */
/* loaded from: classes.dex */
public final class HXLiveResponse {
    private final List<HXLiveModel> lists;

    public HXLiveResponse(List<HXLiveModel> list) {
        C5964j.m2153e(list, "lists");
        this.lists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXLiveResponse copy$default(HXLiveResponse hXLiveResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hXLiveResponse.lists;
        }
        return hXLiveResponse.copy(list);
    }

    public final List<HXLiveModel> component1() {
        return this.lists;
    }

    public final HXLiveResponse copy(List<HXLiveModel> list) {
        C5964j.m2153e(list, "lists");
        return new HXLiveResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HXLiveResponse) && C5964j.m2157a(this.lists, ((HXLiveResponse) obj).lists);
    }

    public final List<HXLiveModel> getLists() {
        return this.lists;
    }

    public int hashCode() {
        return this.lists.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("HXLiveResponse(lists="), this.lists, ')');
    }
}
