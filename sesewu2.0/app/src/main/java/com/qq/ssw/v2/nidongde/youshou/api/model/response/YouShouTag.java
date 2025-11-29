package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouTag.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTag */
/* loaded from: classes.dex */
public final class YouShouTag {
    private final String hpic;
    private final String name;

    public YouShouTag(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "hpic");
        this.name = str;
        this.hpic = str2;
    }

    public static /* synthetic */ YouShouTag copy$default(YouShouTag youShouTag, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = youShouTag.name;
        }
        if ((i & 2) != 0) {
            str2 = youShouTag.hpic;
        }
        return youShouTag.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.hpic;
    }

    public final YouShouTag copy(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "hpic");
        return new YouShouTag(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouTag)) {
            return false;
        }
        YouShouTag youShouTag = (YouShouTag) obj;
        return C5964j.m2157a(this.name, youShouTag.name) && C5964j.m2157a(this.hpic, youShouTag.hpic);
    }

    public final String getHpic() {
        return this.hpic;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.hpic.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YouShouTag(name=");
        T.append(this.name);
        T.append(", hpic=");
        return outline.m3654L(T, this.hpic, ')');
    }
}
