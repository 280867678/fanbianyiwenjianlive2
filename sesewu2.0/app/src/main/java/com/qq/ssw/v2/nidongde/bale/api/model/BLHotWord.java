package com.qq.ssw.v2.nidongde.bale.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BLHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLHotWord */
/* loaded from: classes.dex */
public final class BLHotWord {
    private final String title;

    public BLHotWord(String str) {
        C5964j.m2153e(str, "title");
        this.title = str;
    }

    public static /* synthetic */ BLHotWord copy$default(BLHotWord bLHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bLHotWord.title;
        }
        return bLHotWord.copy(str);
    }

    public final String component1() {
        return this.title;
    }

    public final BLHotWord copy(String str) {
        C5964j.m2153e(str, "title");
        return new BLHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BLHotWord) && C5964j.m2157a(this.title, ((BLHotWord) obj).title);
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("BLHotWord(title="), this.title, ')');
    }
}
