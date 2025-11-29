package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHHotWord.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHHotWord */
/* loaded from: classes.dex */
public final class KHHotWord {
    private final String keyWord;

    public KHHotWord(String str) {
        C5964j.m2153e(str, "keyWord");
        this.keyWord = str;
    }

    public static /* synthetic */ KHHotWord copy$default(KHHotWord kHHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHHotWord.keyWord;
        }
        return kHHotWord.copy(str);
    }

    public final String component1() {
        return this.keyWord;
    }

    public final KHHotWord copy(String str) {
        C5964j.m2153e(str, "keyWord");
        return new KHHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KHHotWord) && C5964j.m2157a(this.keyWord, ((KHHotWord) obj).keyWord);
    }

    public final String getKeyWord() {
        return this.keyWord;
    }

    public int hashCode() {
        return this.keyWord.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("KHHotWord(keyWord="), this.keyWord, ')');
    }
}
