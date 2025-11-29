package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AVFTagResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFTag */
/* loaded from: classes.dex */
public final class AVFTag {
    private final int tagsId;
    private final String tagsTitle;

    public AVFTag(String str, int i) {
        C5964j.m2153e(str, "tagsTitle");
        this.tagsTitle = str;
        this.tagsId = i;
    }

    public static /* synthetic */ AVFTag copy$default(AVFTag aVFTag, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aVFTag.tagsTitle;
        }
        if ((i2 & 2) != 0) {
            i = aVFTag.tagsId;
        }
        return aVFTag.copy(str, i);
    }

    public final String component1() {
        return this.tagsTitle;
    }

    public final int component2() {
        return this.tagsId;
    }

    public final AVFTag copy(String str, int i) {
        C5964j.m2153e(str, "tagsTitle");
        return new AVFTag(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFTag)) {
            return false;
        }
        AVFTag aVFTag = (AVFTag) obj;
        return C5964j.m2157a(this.tagsTitle, aVFTag.tagsTitle) && this.tagsId == aVFTag.tagsId;
    }

    public final int getTagsId() {
        return this.tagsId;
    }

    public final String getTagsTitle() {
        return this.tagsTitle;
    }

    public int hashCode() {
        return Integer.hashCode(this.tagsId) + (this.tagsTitle.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AVFTag(tagsTitle=");
        T.append(this.tagsTitle);
        T.append(", tagsId=");
        return outline.m3658H(T, this.tagsId, ')');
    }
}
