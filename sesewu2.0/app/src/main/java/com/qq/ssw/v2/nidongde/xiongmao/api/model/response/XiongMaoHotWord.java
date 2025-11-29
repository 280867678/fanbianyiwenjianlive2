package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWord */
/* loaded from: classes.dex */
public final class XiongMaoHotWord {
    private final String content;

    public XiongMaoHotWord(String str) {
        C5964j.m2153e(str, "content");
        this.content = str;
    }

    public static /* synthetic */ XiongMaoHotWord copy$default(XiongMaoHotWord xiongMaoHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiongMaoHotWord.content;
        }
        return xiongMaoHotWord.copy(str);
    }

    public final String component1() {
        return this.content;
    }

    public final XiongMaoHotWord copy(String str) {
        C5964j.m2153e(str, "content");
        return new XiongMaoHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoHotWord) && C5964j.m2157a(this.content, ((XiongMaoHotWord) obj).content);
    }

    public final String getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("XiongMaoHotWord(content="), this.content, ')');
    }
}
