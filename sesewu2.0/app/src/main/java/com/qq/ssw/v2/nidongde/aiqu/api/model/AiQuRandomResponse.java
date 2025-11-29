package com.qq.ssw.v2.nidongde.aiqu.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AiQuRandomResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuRandomResponse */
/* loaded from: classes.dex */
public final class AiQuRandomResponse {
    private final List<AiQuVideoModel> data;

    public AiQuRandomResponse(List<AiQuVideoModel> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiQuRandomResponse copy$default(AiQuRandomResponse aiQuRandomResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aiQuRandomResponse.data;
        }
        return aiQuRandomResponse.copy(list);
    }

    public final List<AiQuVideoModel> component1() {
        return this.data;
    }

    public final AiQuRandomResponse copy(List<AiQuVideoModel> list) {
        C5964j.m2153e(list, "data");
        return new AiQuRandomResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AiQuRandomResponse) && C5964j.m2157a(this.data, ((AiQuRandomResponse) obj).data);
    }

    public final List<AiQuVideoModel> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("AiQuRandomResponse(data="), this.data, ')');
    }
}
