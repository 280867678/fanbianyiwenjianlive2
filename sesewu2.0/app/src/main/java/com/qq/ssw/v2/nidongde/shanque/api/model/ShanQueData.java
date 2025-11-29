package com.qq.ssw.v2.nidongde.shanque.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueData */
/* loaded from: classes.dex */
public final class ShanQueData {
    private final List<ShanQueVideoInfo> info;

    public ShanQueData(List<ShanQueVideoInfo> list) {
        C5964j.m2153e(list, "info");
        this.info = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShanQueData copy$default(ShanQueData shanQueData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = shanQueData.info;
        }
        return shanQueData.copy(list);
    }

    public final List<ShanQueVideoInfo> component1() {
        return this.info;
    }

    public final ShanQueData copy(List<ShanQueVideoInfo> list) {
        C5964j.m2153e(list, "info");
        return new ShanQueData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShanQueData) && C5964j.m2157a(this.info, ((ShanQueData) obj).info);
    }

    public final List<ShanQueVideoInfo> getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ShanQueData(info="), this.info, ')');
    }
}
