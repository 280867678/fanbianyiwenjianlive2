package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHZQLabelContent.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHZQLabelContent */
/* loaded from: classes.dex */
public final class KHZQLabelContent {
    private final String contentNum;
    private final String image;
    private final String lableId;
    private final String lableName;

    public KHZQLabelContent(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "lableId", str2, "lableName", str3, "image", str4, "contentNum");
        this.lableId = str;
        this.lableName = str2;
        this.image = str3;
        this.contentNum = str4;
    }

    public static /* synthetic */ KHZQLabelContent copy$default(KHZQLabelContent kHZQLabelContent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHZQLabelContent.lableId;
        }
        if ((i & 2) != 0) {
            str2 = kHZQLabelContent.lableName;
        }
        if ((i & 4) != 0) {
            str3 = kHZQLabelContent.image;
        }
        if ((i & 8) != 0) {
            str4 = kHZQLabelContent.contentNum;
        }
        return kHZQLabelContent.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.lableId;
    }

    public final String component2() {
        return this.lableName;
    }

    public final String component3() {
        return this.image;
    }

    public final String component4() {
        return this.contentNum;
    }

    public final KHZQLabelContent copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "lableId");
        C5964j.m2153e(str2, "lableName");
        C5964j.m2153e(str3, "image");
        C5964j.m2153e(str4, "contentNum");
        return new KHZQLabelContent(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHZQLabelContent)) {
            return false;
        }
        KHZQLabelContent kHZQLabelContent = (KHZQLabelContent) obj;
        return C5964j.m2157a(this.lableId, kHZQLabelContent.lableId) && C5964j.m2157a(this.lableName, kHZQLabelContent.lableName) && C5964j.m2157a(this.image, kHZQLabelContent.image) && C5964j.m2157a(this.contentNum, kHZQLabelContent.contentNum);
    }

    public final String getContentNum() {
        return this.contentNum;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getLableId() {
        return this.lableId;
    }

    public final String getLableName() {
        return this.lableName;
    }

    public int hashCode() {
        return this.contentNum.hashCode() + outline.m3647S(this.image, outline.m3647S(this.lableName, this.lableId.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHZQLabelContent(lableId=");
        T.append(this.lableId);
        T.append(", lableName=");
        T.append(this.lableName);
        T.append(", image=");
        T.append(this.image);
        T.append(", contentNum=");
        return outline.m3654L(T, this.contentNum, ')');
    }
}
