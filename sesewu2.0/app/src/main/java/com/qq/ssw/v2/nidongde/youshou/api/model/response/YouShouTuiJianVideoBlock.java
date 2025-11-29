package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouTuiJian.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJianVideoBlock */
/* loaded from: classes.dex */
public final class YouShouTuiJianVideoBlock {
    private final List<YouShouVideo> content;

    public YouShouTuiJianVideoBlock(List<YouShouVideo> list) {
        C5964j.m2153e(list, "content");
        this.content = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouTuiJianVideoBlock copy$default(YouShouTuiJianVideoBlock youShouTuiJianVideoBlock, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = youShouTuiJianVideoBlock.content;
        }
        return youShouTuiJianVideoBlock.copy(list);
    }

    public final List<YouShouVideo> component1() {
        return this.content;
    }

    public final YouShouTuiJianVideoBlock copy(List<YouShouVideo> list) {
        C5964j.m2153e(list, "content");
        return new YouShouTuiJianVideoBlock(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YouShouTuiJianVideoBlock) && C5964j.m2157a(this.content, ((YouShouTuiJianVideoBlock) obj).content);
    }

    public final List<YouShouVideo> getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("YouShouTuiJianVideoBlock(content="), this.content, ')');
    }
}
