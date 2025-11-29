package com.qq.ssw.v2.nidongde.maomi.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiDSPResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPResponse */
/* loaded from: classes.dex */
public final class MaoMiDSPResponse {
    private final List<MaoMiDSPVideo> data;

    public MaoMiDSPResponse(List<MaoMiDSPVideo> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaoMiDSPResponse copy$default(MaoMiDSPResponse maoMiDSPResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = maoMiDSPResponse.data;
        }
        return maoMiDSPResponse.copy(list);
    }

    public final List<MaoMiDSPVideo> component1() {
        return this.data;
    }

    public final MaoMiDSPResponse copy(List<MaoMiDSPVideo> list) {
        C5964j.m2153e(list, "data");
        return new MaoMiDSPResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MaoMiDSPResponse) && C5964j.m2157a(this.data, ((MaoMiDSPResponse) obj).data);
    }

    public final List<MaoMiDSPVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("MaoMiDSPResponse(data="), this.data, ')');
    }
}
