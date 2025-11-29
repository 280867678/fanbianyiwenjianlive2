package com.qq.ssw.v2.nidongde.papa51.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaHotWord */
/* loaded from: classes.dex */
public final class PaPaHotWord {
    private final String hs_name;

    public PaPaHotWord(String str) {
        C5964j.m2153e(str, "hs_name");
        this.hs_name = str;
    }

    public static /* synthetic */ PaPaHotWord copy$default(PaPaHotWord paPaHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paPaHotWord.hs_name;
        }
        return paPaHotWord.copy(str);
    }

    public final String component1() {
        return this.hs_name;
    }

    public final PaPaHotWord copy(String str) {
        C5964j.m2153e(str, "hs_name");
        return new PaPaHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaPaHotWord) && C5964j.m2157a(this.hs_name, ((PaPaHotWord) obj).hs_name);
    }

    public final String getHs_name() {
        return this.hs_name;
    }

    public int hashCode() {
        return this.hs_name.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("PaPaHotWord(hs_name="), this.hs_name, ')');
    }
}
