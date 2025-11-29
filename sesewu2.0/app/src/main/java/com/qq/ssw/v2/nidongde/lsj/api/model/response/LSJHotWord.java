package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWord */
/* loaded from: classes.dex */
public final class LSJHotWord {
    private final String hotTitle;

    public LSJHotWord(String str) {
        C5964j.m2153e(str, "hotTitle");
        this.hotTitle = str;
    }

    public static /* synthetic */ LSJHotWord copy$default(LSJHotWord lSJHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJHotWord.hotTitle;
        }
        return lSJHotWord.copy(str);
    }

    public final String component1() {
        return this.hotTitle;
    }

    public final LSJHotWord copy(String str) {
        C5964j.m2153e(str, "hotTitle");
        return new LSJHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJHotWord) && C5964j.m2157a(this.hotTitle, ((LSJHotWord) obj).hotTitle);
    }

    public final String getHotTitle() {
        return this.hotTitle;
    }

    public int hashCode() {
        return this.hotTitle.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("LSJHotWord(hotTitle="), this.hotTitle, ')');
    }
}
