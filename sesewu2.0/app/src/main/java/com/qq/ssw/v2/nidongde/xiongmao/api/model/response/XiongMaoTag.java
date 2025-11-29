package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoTag */
/* loaded from: classes.dex */
public final class XiongMaoTag {

    /* renamed from: id */
    private final int f3060id;
    private final String name;

    public XiongMaoTag(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f3060id = i;
        this.name = str;
    }

    public static /* synthetic */ XiongMaoTag copy$default(XiongMaoTag xiongMaoTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiongMaoTag.f3060id;
        }
        if ((i2 & 2) != 0) {
            str = xiongMaoTag.name;
        }
        return xiongMaoTag.copy(i, str);
    }

    public final int component1() {
        return this.f3060id;
    }

    public final String component2() {
        return this.name;
    }

    public final XiongMaoTag copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new XiongMaoTag(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoTag)) {
            return false;
        }
        XiongMaoTag xiongMaoTag = (XiongMaoTag) obj;
        return this.f3060id == xiongMaoTag.f3060id && C5964j.m2157a(this.name, xiongMaoTag.name);
    }

    public final int getId() {
        return this.f3060id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f3060id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiongMaoTag(id=");
        T.append(this.f3060id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
