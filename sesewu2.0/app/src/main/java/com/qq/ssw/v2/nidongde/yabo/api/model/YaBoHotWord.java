package com.qq.ssw.v2.nidongde.yabo.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YaBoHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord */
/* loaded from: classes.dex */
public final class YaBoHotWord {
    private final String title;

    public YaBoHotWord(String str) {
        C5964j.m2153e(str, "title");
        this.title = str;
    }

    public static /* synthetic */ YaBoHotWord copy$default(YaBoHotWord yaBoHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yaBoHotWord.title;
        }
        return yaBoHotWord.copy(str);
    }

    public final String component1() {
        return this.title;
    }

    public final YaBoHotWord copy(String str) {
        C5964j.m2153e(str, "title");
        return new YaBoHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YaBoHotWord) && C5964j.m2157a(this.title, ((YaBoHotWord) obj).title);
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("YaBoHotWord(title="), this.title, ')');
    }
}
