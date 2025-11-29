package com.qq.ssw.v2.nidongde.hongxing.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXHotResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXHotResponse */
/* loaded from: classes.dex */
public final class HXHotResponse {
    private final List<HXVideo> lists;

    public HXHotResponse(List<HXVideo> list) {
        C5964j.m2153e(list, "lists");
        this.lists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXHotResponse copy$default(HXHotResponse hXHotResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hXHotResponse.lists;
        }
        return hXHotResponse.copy(list);
    }

    public final List<HXVideo> component1() {
        return this.lists;
    }

    public final HXHotResponse copy(List<HXVideo> list) {
        C5964j.m2153e(list, "lists");
        return new HXHotResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HXHotResponse) && C5964j.m2157a(this.lists, ((HXHotResponse) obj).lists);
    }

    public final List<HXVideo> getLists() {
        return this.lists;
    }

    public int hashCode() {
        return this.lists.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("HXHotResponse(lists="), this.lists, ')');
    }
}
