package com.qq.ssw.v2.nidongde.yaojing.api.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YJGuessResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJGuessResponse */
/* loaded from: classes.dex */
public final class YJGuessResponse {
    private final List<YJVideo> vodList;

    public YJGuessResponse(List<YJVideo> list) {
        C5964j.m2153e(list, "vodList");
        this.vodList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJGuessResponse copy$default(YJGuessResponse yJGuessResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yJGuessResponse.vodList;
        }
        return yJGuessResponse.copy(list);
    }

    public final List<YJVideo> component1() {
        return this.vodList;
    }

    public final YJGuessResponse copy(List<YJVideo> list) {
        C5964j.m2153e(list, "vodList");
        return new YJGuessResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YJGuessResponse) && C5964j.m2157a(this.vodList, ((YJGuessResponse) obj).vodList);
    }

    public final List<YJVideo> getVodList() {
        return this.vodList;
    }

    public int hashCode() {
        return this.vodList.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("YJGuessResponse(vodList="), this.vodList, ')');
    }
}
