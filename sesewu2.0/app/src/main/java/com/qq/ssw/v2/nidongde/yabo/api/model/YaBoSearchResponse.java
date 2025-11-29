package com.qq.ssw.v2.nidongde.yabo.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YaBoSearchResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoSearchResponse */
/* loaded from: classes.dex */
public final class YaBoSearchResponse {
    private final List<YaBoVideo> data;

    public YaBoSearchResponse(List<YaBoVideo> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoSearchResponse copy$default(YaBoSearchResponse yaBoSearchResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yaBoSearchResponse.data;
        }
        return yaBoSearchResponse.copy(list);
    }

    public final List<YaBoVideo> component1() {
        return this.data;
    }

    public final YaBoSearchResponse copy(List<YaBoVideo> list) {
        C5964j.m2153e(list, "data");
        return new YaBoSearchResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YaBoSearchResponse) && C5964j.m2157a(this.data, ((YaBoSearchResponse) obj).data);
    }

    public final List<YaBoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("YaBoSearchResponse(data="), this.data, ')');
    }
}
