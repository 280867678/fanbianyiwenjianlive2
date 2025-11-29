package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouReMenData.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouReMenData */
/* loaded from: classes.dex */
public final class YouShouReMenData {
    private final List<YouShouTag> content;

    public YouShouReMenData(List<YouShouTag> list) {
        C5964j.m2153e(list, "content");
        this.content = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouReMenData copy$default(YouShouReMenData youShouReMenData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = youShouReMenData.content;
        }
        return youShouReMenData.copy(list);
    }

    public final List<YouShouTag> component1() {
        return this.content;
    }

    public final YouShouReMenData copy(List<YouShouTag> list) {
        C5964j.m2153e(list, "content");
        return new YouShouReMenData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YouShouReMenData) && C5964j.m2157a(this.content, ((YouShouReMenData) obj).content);
    }

    public final List<YouShouTag> getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("YouShouReMenData(content="), this.content, ')');
    }
}
