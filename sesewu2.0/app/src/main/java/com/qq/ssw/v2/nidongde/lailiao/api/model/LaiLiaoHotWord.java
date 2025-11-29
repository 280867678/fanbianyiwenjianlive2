package com.qq.ssw.v2.nidongde.lailiao.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LaiLiaoHotWord.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoHotWord */
/* loaded from: classes.dex */
public final class LaiLiaoHotWord {
    private final String title;

    public LaiLiaoHotWord(String str) {
        C5964j.m2153e(str, "title");
        this.title = str;
    }

    public static /* synthetic */ LaiLiaoHotWord copy$default(LaiLiaoHotWord laiLiaoHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = laiLiaoHotWord.title;
        }
        return laiLiaoHotWord.copy(str);
    }

    public final String component1() {
        return this.title;
    }

    public final LaiLiaoHotWord copy(String str) {
        C5964j.m2153e(str, "title");
        return new LaiLiaoHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LaiLiaoHotWord) && C5964j.m2157a(this.title, ((LaiLiaoHotWord) obj).title);
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("LaiLiaoHotWord(title="), this.title, ')');
    }
}
