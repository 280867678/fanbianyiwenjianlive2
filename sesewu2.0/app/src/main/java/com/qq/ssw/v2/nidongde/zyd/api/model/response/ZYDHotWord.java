package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDSearchHotResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDHotWord */
/* loaded from: classes.dex */
public final class ZYDHotWord {
    private final String name;

    public ZYDHotWord(String str) {
        C5964j.m2153e(str, "name");
        this.name = str;
    }

    public static /* synthetic */ ZYDHotWord copy$default(ZYDHotWord zYDHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDHotWord.name;
        }
        return zYDHotWord.copy(str);
    }

    public final String component1() {
        return this.name;
    }

    public final ZYDHotWord copy(String str) {
        C5964j.m2153e(str, "name");
        return new ZYDHotWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDHotWord) && C5964j.m2157a(this.name, ((ZYDHotWord) obj).name);
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ZYDHotWord(name="), this.name, ')');
    }
}
