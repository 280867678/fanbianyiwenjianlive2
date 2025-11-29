package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuHotWord */
/* loaded from: classes.dex */
public final class XiaoHuangShuHotWord {
    private final int heat;
    private final String title;

    public XiaoHuangShuHotWord(int i, String str) {
        C5964j.m2153e(str, "title");
        this.heat = i;
        this.title = str;
    }

    public static /* synthetic */ XiaoHuangShuHotWord copy$default(XiaoHuangShuHotWord xiaoHuangShuHotWord, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiaoHuangShuHotWord.heat;
        }
        if ((i2 & 2) != 0) {
            str = xiaoHuangShuHotWord.title;
        }
        return xiaoHuangShuHotWord.copy(i, str);
    }

    public final int component1() {
        return this.heat;
    }

    public final String component2() {
        return this.title;
    }

    public final XiaoHuangShuHotWord copy(int i, String str) {
        C5964j.m2153e(str, "title");
        return new XiaoHuangShuHotWord(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoHuangShuHotWord)) {
            return false;
        }
        XiaoHuangShuHotWord xiaoHuangShuHotWord = (XiaoHuangShuHotWord) obj;
        return this.heat == xiaoHuangShuHotWord.heat && C5964j.m2157a(this.title, xiaoHuangShuHotWord.title);
    }

    public final int getHeat() {
        return this.heat;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + (Integer.hashCode(this.heat) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiaoHuangShuHotWord(heat=");
        T.append(this.heat);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
