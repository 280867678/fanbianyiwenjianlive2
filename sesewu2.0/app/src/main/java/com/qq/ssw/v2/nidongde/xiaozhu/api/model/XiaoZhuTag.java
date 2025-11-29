package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuTag */
/* loaded from: classes.dex */
public final class XiaoZhuTag {
    private final String name;

    public XiaoZhuTag(String str) {
        C5964j.m2153e(str, "name");
        this.name = str;
    }

    public static /* synthetic */ XiaoZhuTag copy$default(XiaoZhuTag xiaoZhuTag, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiaoZhuTag.name;
        }
        return xiaoZhuTag.copy(str);
    }

    public final String component1() {
        return this.name;
    }

    public final XiaoZhuTag copy(String str) {
        C5964j.m2153e(str, "name");
        return new XiaoZhuTag(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuTag) && C5964j.m2157a(this.name, ((XiaoZhuTag) obj).name);
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("XiaoZhuTag(name="), this.name, ')');
    }
}
