package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TJJStyleResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.TJJStyle */
/* loaded from: classes.dex */
public final class TJJStyle {
    private final String tagsTitle;

    public TJJStyle(String str) {
        C5964j.m2153e(str, "tagsTitle");
        this.tagsTitle = str;
    }

    public static /* synthetic */ TJJStyle copy$default(TJJStyle tJJStyle, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tJJStyle.tagsTitle;
        }
        return tJJStyle.copy(str);
    }

    public final String component1() {
        return this.tagsTitle;
    }

    public final TJJStyle copy(String str) {
        C5964j.m2153e(str, "tagsTitle");
        return new TJJStyle(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TJJStyle) && C5964j.m2157a(this.tagsTitle, ((TJJStyle) obj).tagsTitle);
    }

    public final String getTagsTitle() {
        return this.tagsTitle;
    }

    public int hashCode() {
        return this.tagsTitle.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("TJJStyle(tagsTitle="), this.tagsTitle, ')');
    }
}
