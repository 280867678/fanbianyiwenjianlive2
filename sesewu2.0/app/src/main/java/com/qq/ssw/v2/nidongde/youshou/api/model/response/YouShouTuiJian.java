package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouTuiJian.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJian */
/* loaded from: classes.dex */
public final class YouShouTuiJian {
    private final List<YouShouTuiJianTagsBlock> tags;
    private final YouShouTuiJianVideoBlock video;

    public YouShouTuiJian(YouShouTuiJianVideoBlock youShouTuiJianVideoBlock, List<YouShouTuiJianTagsBlock> list) {
        C5964j.m2153e(youShouTuiJianVideoBlock, "video");
        C5964j.m2153e(list, "tags");
        this.video = youShouTuiJianVideoBlock;
        this.tags = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouTuiJian copy$default(YouShouTuiJian youShouTuiJian, YouShouTuiJianVideoBlock youShouTuiJianVideoBlock, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            youShouTuiJianVideoBlock = youShouTuiJian.video;
        }
        if ((i & 2) != 0) {
            list = youShouTuiJian.tags;
        }
        return youShouTuiJian.copy(youShouTuiJianVideoBlock, list);
    }

    public final YouShouTuiJianVideoBlock component1() {
        return this.video;
    }

    public final List<YouShouTuiJianTagsBlock> component2() {
        return this.tags;
    }

    public final YouShouTuiJian copy(YouShouTuiJianVideoBlock youShouTuiJianVideoBlock, List<YouShouTuiJianTagsBlock> list) {
        C5964j.m2153e(youShouTuiJianVideoBlock, "video");
        C5964j.m2153e(list, "tags");
        return new YouShouTuiJian(youShouTuiJianVideoBlock, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouTuiJian)) {
            return false;
        }
        YouShouTuiJian youShouTuiJian = (YouShouTuiJian) obj;
        return C5964j.m2157a(this.video, youShouTuiJian.video) && C5964j.m2157a(this.tags, youShouTuiJian.tags);
    }

    public final List<YouShouTuiJianTagsBlock> getTags() {
        return this.tags;
    }

    public final YouShouTuiJianVideoBlock getVideo() {
        return this.video;
    }

    public int hashCode() {
        return this.tags.hashCode() + (this.video.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YouShouTuiJian(video=");
        T.append(this.video);
        T.append(", tags=");
        return outline.m3651O(T, this.tags, ')');
    }
}
