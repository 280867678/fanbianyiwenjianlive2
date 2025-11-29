package com.qq.ssw.v2.nidongde.lailiao.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LaiLiaoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoResponse */
/* loaded from: classes.dex */
public final class LaiLiaoResponse<T> {
    private final LaiLiaoInnerWrapper<T> data;

    public LaiLiaoResponse(LaiLiaoInnerWrapper<T> laiLiaoInnerWrapper) {
        C5964j.m2153e(laiLiaoInnerWrapper, "data");
        this.data = laiLiaoInnerWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaiLiaoResponse copy$default(LaiLiaoResponse laiLiaoResponse, LaiLiaoInnerWrapper laiLiaoInnerWrapper, int i, Object obj) {
        if ((i & 1) != 0) {
            laiLiaoInnerWrapper = laiLiaoResponse.data;
        }
        return laiLiaoResponse.copy(laiLiaoInnerWrapper);
    }

    public final LaiLiaoInnerWrapper<T> component1() {
        return this.data;
    }

    public final LaiLiaoResponse<T> copy(LaiLiaoInnerWrapper<T> laiLiaoInnerWrapper) {
        C5964j.m2153e(laiLiaoInnerWrapper, "data");
        return new LaiLiaoResponse<>(laiLiaoInnerWrapper);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LaiLiaoResponse) && C5964j.m2157a(this.data, ((LaiLiaoResponse) obj).data);
    }

    public final LaiLiaoInnerWrapper<T> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LaiLiaoResponse(data=");
        T.append(this.data);
        T.append(')');
        return T.toString();
    }
}
