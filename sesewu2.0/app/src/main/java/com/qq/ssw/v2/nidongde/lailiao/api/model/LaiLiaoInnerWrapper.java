package com.qq.ssw.v2.nidongde.lailiao.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LaiLiaoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoInnerWrapper */
/* loaded from: classes.dex */
public final class LaiLiaoInnerWrapper<T> {
    private final List<T> info;

    /* JADX WARN: Multi-variable type inference failed */
    public LaiLiaoInnerWrapper(List<? extends T> list) {
        C5964j.m2153e(list, "info");
        this.info = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaiLiaoInnerWrapper copy$default(LaiLiaoInnerWrapper laiLiaoInnerWrapper, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = laiLiaoInnerWrapper.info;
        }
        return laiLiaoInnerWrapper.copy(list);
    }

    public final List<T> component1() {
        return this.info;
    }

    public final LaiLiaoInnerWrapper<T> copy(List<? extends T> list) {
        C5964j.m2153e(list, "info");
        return new LaiLiaoInnerWrapper<>(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LaiLiaoInnerWrapper) && C5964j.m2157a(this.info, ((LaiLiaoInnerWrapper) obj).info);
    }

    public final List<T> getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LaiLiaoInnerWrapper(info="), this.info, ')');
    }
}
