package com.qq.ssw.v2.nidongde.wowo.api.model;

import tencent.p127dc.RandomKeywords;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: WoWoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoDetailData */
/* loaded from: classes.dex */
public final class WoWoDetailData {
    private final String classifyName;

    /* renamed from: id */
    private final int f3014id;
    private final String videoName;
    private final String videoUrl;

    public WoWoDetailData(String str, String str2, String str3, int i) {
        outline.m3612n0(str, "videoUrl", str2, "videoName", str3, "classifyName");
        this.videoUrl = str;
        this.videoName = str2;
        this.classifyName = str3;
        this.f3014id = i;
    }

    public static /* synthetic */ WoWoDetailData copy$default(WoWoDetailData woWoDetailData, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = woWoDetailData.videoUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = woWoDetailData.videoName;
        }
        if ((i2 & 4) != 0) {
            str3 = woWoDetailData.classifyName;
        }
        if ((i2 & 8) != 0) {
            i = woWoDetailData.f3014id;
        }
        return woWoDetailData.copy(str, str2, str3, i);
    }

    public final String component1() {
        return this.videoUrl;
    }

    public final String component2() {
        return this.videoName;
    }

    public final String component3() {
        return this.classifyName;
    }

    public final int component4() {
        return this.f3014id;
    }

    public final WoWoDetailData copy(String str, String str2, String str3, int i) {
        C5964j.m2153e(str, "videoUrl");
        C5964j.m2153e(str2, "videoName");
        C5964j.m2153e(str3, "classifyName");
        return new WoWoDetailData(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoDetailData)) {
            return false;
        }
        WoWoDetailData woWoDetailData = (WoWoDetailData) obj;
        return C5964j.m2157a(this.videoUrl, woWoDetailData.videoUrl) && C5964j.m2157a(this.videoName, woWoDetailData.videoName) && C5964j.m2157a(this.classifyName, woWoDetailData.classifyName) && this.f3014id == woWoDetailData.f3014id;
    }

    public final String getClassifyName() {
        return this.classifyName;
    }

    public final int getId() {
        return this.f3014id;
    }

    public final String getKw() {
        if (this.classifyName.length() > 0) {
            return this.classifyName;
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final String getVideoName() {
        return this.videoName;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        return Integer.hashCode(this.f3014id) + outline.m3647S(this.classifyName, outline.m3647S(this.videoName, this.videoUrl.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WoWoDetailData(videoUrl=");
        T.append(this.videoUrl);
        T.append(", videoName=");
        T.append(this.videoName);
        T.append(", classifyName=");
        T.append(this.classifyName);
        T.append(", id=");
        return outline.m3658H(T, this.f3014id, ')');
    }

    public /* synthetic */ WoWoDetailData(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker fVar) {
        this(str, str2, (i2 & 4) != 0 ? "" : str3, i);
    }
}
