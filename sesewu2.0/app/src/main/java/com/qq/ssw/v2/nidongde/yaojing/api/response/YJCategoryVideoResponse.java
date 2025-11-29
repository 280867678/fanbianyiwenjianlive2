package com.qq.ssw.v2.nidongde.yaojing.api.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YJCategoryVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJCategoryVideoResponse */
/* loaded from: classes.dex */
public final class YJCategoryVideoResponse {
    private final List<YJVideo> vodList;

    public YJCategoryVideoResponse(List<YJVideo> list) {
        C5964j.m2153e(list, "vodList");
        this.vodList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJCategoryVideoResponse copy$default(YJCategoryVideoResponse yJCategoryVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yJCategoryVideoResponse.vodList;
        }
        return yJCategoryVideoResponse.copy(list);
    }

    public final List<YJVideo> component1() {
        return this.vodList;
    }

    public final YJCategoryVideoResponse copy(List<YJVideo> list) {
        C5964j.m2153e(list, "vodList");
        return new YJCategoryVideoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YJCategoryVideoResponse) && C5964j.m2157a(this.vodList, ((YJCategoryVideoResponse) obj).vodList);
    }

    public final List<YJVideo> getVodList() {
        return this.vodList;
    }

    public int hashCode() {
        return this.vodList.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("YJCategoryVideoResponse(vodList="), this.vodList, ')');
    }
}
