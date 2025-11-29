package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouTuiJian.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJianTagsBlock */
/* loaded from: classes.dex */
public final class YouShouTuiJianTagsBlock {
    private final List<YouShouTag> tagsValue;

    public YouShouTuiJianTagsBlock(List<YouShouTag> list) {
        C5964j.m2153e(list, "tagsValue");
        this.tagsValue = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouTuiJianTagsBlock copy$default(YouShouTuiJianTagsBlock youShouTuiJianTagsBlock, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = youShouTuiJianTagsBlock.tagsValue;
        }
        return youShouTuiJianTagsBlock.copy(list);
    }

    public final List<YouShouTag> component1() {
        return this.tagsValue;
    }

    public final YouShouTuiJianTagsBlock copy(List<YouShouTag> list) {
        C5964j.m2153e(list, "tagsValue");
        return new YouShouTuiJianTagsBlock(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YouShouTuiJianTagsBlock) && C5964j.m2157a(this.tagsValue, ((YouShouTuiJianTagsBlock) obj).tagsValue);
    }

    public final List<YouShouTag> getTagsValue() {
        return this.tagsValue;
    }

    public int hashCode() {
        return this.tagsValue.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("YouShouTuiJianTagsBlock(tagsValue="), this.tagsValue, ')');
    }
}
