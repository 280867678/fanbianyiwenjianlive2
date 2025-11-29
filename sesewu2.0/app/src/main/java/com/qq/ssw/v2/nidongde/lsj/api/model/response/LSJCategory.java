package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import tencent.p127dc.C1547p;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJCategoriesResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategory */
/* loaded from: classes.dex */
public final class LSJCategory {
    private final int choiceId;
    private final String choiceTitle;
    private final String coverImg;

    /* renamed from: id */
    private final String f2829id;
    private final int newVideoNum;
    private final int videoNum;

    public LSJCategory(String str, int i, String str2, String str3, int i2, int i3) {
        outline.m3612n0(str, "id", str2, "choiceTitle", str3, "coverImg");
        this.f2829id = str;
        this.choiceId = i;
        this.choiceTitle = str2;
        this.coverImg = str3;
        this.videoNum = i2;
        this.newVideoNum = i3;
    }

    public static /* synthetic */ LSJCategory copy$default(LSJCategory lSJCategory, String str, int i, String str2, String str3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = lSJCategory.f2829id;
        }
        if ((i4 & 2) != 0) {
            i = lSJCategory.choiceId;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            str2 = lSJCategory.choiceTitle;
        }
        String str4 = str2;
        if ((i4 & 8) != 0) {
            str3 = lSJCategory.coverImg;
        }
        String str5 = str3;
        if ((i4 & 16) != 0) {
            i2 = lSJCategory.videoNum;
        }
        int i6 = i2;
        if ((i4 & 32) != 0) {
            i3 = lSJCategory.newVideoNum;
        }
        return lSJCategory.copy(str, i5, str4, str5, i6, i3);
    }

    public final String component1() {
        return this.f2829id;
    }

    public final int component2() {
        return this.choiceId;
    }

    public final String component3() {
        return this.choiceTitle;
    }

    public final String component4() {
        return this.coverImg;
    }

    public final int component5() {
        return this.videoNum;
    }

    public final int component6() {
        return this.newVideoNum;
    }

    public final LSJCategory copy(String str, int i, String str2, String str3, int i2, int i3) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "choiceTitle");
        C5964j.m2153e(str3, "coverImg");
        return new LSJCategory(str, i, str2, str3, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJCategory)) {
            return false;
        }
        LSJCategory lSJCategory = (LSJCategory) obj;
        return C5964j.m2157a(this.f2829id, lSJCategory.f2829id) && this.choiceId == lSJCategory.choiceId && C5964j.m2157a(this.choiceTitle, lSJCategory.choiceTitle) && C5964j.m2157a(this.coverImg, lSJCategory.coverImg) && this.videoNum == lSJCategory.videoNum && this.newVideoNum == lSJCategory.newVideoNum;
    }

    public final int getChoiceId() {
        return this.choiceId;
    }

    public final String getChoiceTitle() {
        return this.choiceTitle;
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    public final String getCoverImgUrl() {
        StringBuilder T = outline.m3646T("LSJ_IMG:");
        T.append((Object) C1547p.f7679f);
        T.append('/');
        return outline.m3653M(T, this.coverImg, "?m=1&w=600");
    }

    public final String getId() {
        return this.f2829id;
    }

    public final int getNewVideoNum() {
        return this.newVideoNum;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        return Integer.hashCode(this.newVideoNum) + outline.m3637b(this.videoNum, outline.m3647S(this.coverImg, outline.m3647S(this.choiceTitle, outline.m3637b(this.choiceId, this.f2829id.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJCategory(id=");
        T.append(this.f2829id);
        T.append(", choiceId=");
        T.append(this.choiceId);
        T.append(", choiceTitle=");
        T.append(this.choiceTitle);
        T.append(", coverImg=");
        T.append(this.coverImg);
        T.append(", videoNum=");
        T.append(this.videoNum);
        T.append(", newVideoNum=");
        return outline.m3658H(T, this.newVideoNum, ')');
    }
}
