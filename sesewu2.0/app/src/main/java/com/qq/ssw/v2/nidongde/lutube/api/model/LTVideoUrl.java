package com.qq.ssw.v2.nidongde.lutube.api.model;

import tencent.p499pa.SerializedName;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoUrl */
/* loaded from: classes.dex */
public final class LTVideoUrl {
    @SerializedName("480")
    private final String highUrl;
    private final String intro;
    @SerializedName("240")
    private final String lowUrl;

    public LTVideoUrl(String str, String str2, String str3) {
        outline.m3612n0(str, "lowUrl", str2, "highUrl", str3, "intro");
        this.lowUrl = str;
        this.highUrl = str2;
        this.intro = str3;
    }

    public static /* synthetic */ LTVideoUrl copy$default(LTVideoUrl lTVideoUrl, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lTVideoUrl.lowUrl;
        }
        if ((i & 2) != 0) {
            str2 = lTVideoUrl.highUrl;
        }
        if ((i & 4) != 0) {
            str3 = lTVideoUrl.intro;
        }
        return lTVideoUrl.copy(str, str2, str3);
    }

    public final String component1() {
        return this.lowUrl;
    }

    public final String component2() {
        return this.highUrl;
    }

    public final String component3() {
        return this.intro;
    }

    public final LTVideoUrl copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "lowUrl");
        C5964j.m2153e(str2, "highUrl");
        C5964j.m2153e(str3, "intro");
        return new LTVideoUrl(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTVideoUrl)) {
            return false;
        }
        LTVideoUrl lTVideoUrl = (LTVideoUrl) obj;
        return C5964j.m2157a(this.lowUrl, lTVideoUrl.lowUrl) && C5964j.m2157a(this.highUrl, lTVideoUrl.highUrl) && C5964j.m2157a(this.intro, lTVideoUrl.intro);
    }

    public final String getHighUrl() {
        return this.highUrl;
    }

    public final String getIntro() {
        return this.intro;
    }

    public final String getLowUrl() {
        return this.lowUrl;
    }

    public int hashCode() {
        return this.intro.hashCode() + outline.m3647S(this.highUrl, this.lowUrl.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTVideoUrl(lowUrl=");
        T.append(this.lowUrl);
        T.append(", highUrl=");
        T.append(this.highUrl);
        T.append(", intro=");
        return outline.m3654L(T, this.intro, ')');
    }
}
