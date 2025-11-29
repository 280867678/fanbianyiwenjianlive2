package com.qq.ssw.v2.nidongde.xiangyao.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiangYaoHotWord.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoHotWord */
/* loaded from: classes.dex */
public final class XiangYaoHotWord {
    private final String name;

    public XiangYaoHotWord(String str) {
        C5964j.m2153e(str, "name");
        this.name = str;
    }

    public static /* synthetic */ XiangYaoHotWord copy$default(XiangYaoHotWord xiangYaoHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiangYaoHotWord.name;
        }
        return xiangYaoHotWord.copy(str);
    }

    public final String component1() {
        return this.name;
    }

    public final XiangYaoHotWord copy(String str) {
        C5964j.m2153e(str, "name");
        return new XiangYaoHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiangYaoHotWord) && C5964j.m2157a(this.name, ((XiangYaoHotWord) obj).name);
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("XiangYaoHotWord(name="), this.name, ')');
    }
}
