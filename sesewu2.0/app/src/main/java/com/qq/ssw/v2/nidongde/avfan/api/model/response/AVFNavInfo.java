package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AVFNavInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFNavInfo */
/* loaded from: classes.dex */
public final class AVFNavInfo {
    private final int classifyId;
    private final String classifyTitle;
    private final int type;

    public AVFNavInfo(int i, String str, int i2) {
        C5964j.m2153e(str, "classifyTitle");
        this.classifyId = i;
        this.classifyTitle = str;
        this.type = i2;
    }

    public static /* synthetic */ AVFNavInfo copy$default(AVFNavInfo aVFNavInfo, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = aVFNavInfo.classifyId;
        }
        if ((i3 & 2) != 0) {
            str = aVFNavInfo.classifyTitle;
        }
        if ((i3 & 4) != 0) {
            i2 = aVFNavInfo.type;
        }
        return aVFNavInfo.copy(i, str, i2);
    }

    public final int component1() {
        return this.classifyId;
    }

    public final String component2() {
        return this.classifyTitle;
    }

    public final int component3() {
        return this.type;
    }

    public final AVFNavInfo copy(int i, String str, int i2) {
        C5964j.m2153e(str, "classifyTitle");
        return new AVFNavInfo(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFNavInfo)) {
            return false;
        }
        AVFNavInfo aVFNavInfo = (AVFNavInfo) obj;
        return this.classifyId == aVFNavInfo.classifyId && C5964j.m2157a(this.classifyTitle, aVFNavInfo.classifyTitle) && this.type == aVFNavInfo.type;
    }

    public final int getClassifyId() {
        return this.classifyId;
    }

    public final String getClassifyTitle() {
        return this.classifyTitle;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.type) + outline.m3647S(this.classifyTitle, Integer.hashCode(this.classifyId) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AVFNavInfo(classifyId=");
        T.append(this.classifyId);
        T.append(", classifyTitle=");
        T.append(this.classifyTitle);
        T.append(", type=");
        return outline.m3658H(T, this.type, ')');
    }
}
