package com.qq.ssw.v2.nidongde.daxiaojie.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DXJSearchResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJSearchResult */
/* loaded from: classes.dex */
public final class DXJSearchResult {
    private final int channelid;

    /* renamed from: id */
    private final int f2733id;
    private final String imgurl;
    private final String title;

    public DXJSearchResult(int i, String str, String str2, int i2) {
        C5964j.m2153e(str, "imgurl");
        C5964j.m2153e(str2, "title");
        this.f2733id = i;
        this.imgurl = str;
        this.title = str2;
        this.channelid = i2;
    }

    public static /* synthetic */ DXJSearchResult copy$default(DXJSearchResult dXJSearchResult, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dXJSearchResult.f2733id;
        }
        if ((i3 & 2) != 0) {
            str = dXJSearchResult.imgurl;
        }
        if ((i3 & 4) != 0) {
            str2 = dXJSearchResult.title;
        }
        if ((i3 & 8) != 0) {
            i2 = dXJSearchResult.channelid;
        }
        return dXJSearchResult.copy(i, str, str2, i2);
    }

    public final int component1() {
        return this.f2733id;
    }

    public final String component2() {
        return this.imgurl;
    }

    public final String component3() {
        return this.title;
    }

    public final int component4() {
        return this.channelid;
    }

    public final DXJSearchResult copy(int i, String str, String str2, int i2) {
        C5964j.m2153e(str, "imgurl");
        C5964j.m2153e(str2, "title");
        return new DXJSearchResult(i, str, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DXJSearchResult)) {
            return false;
        }
        DXJSearchResult dXJSearchResult = (DXJSearchResult) obj;
        return this.f2733id == dXJSearchResult.f2733id && C5964j.m2157a(this.imgurl, dXJSearchResult.imgurl) && C5964j.m2157a(this.title, dXJSearchResult.title) && this.channelid == dXJSearchResult.channelid;
    }

    public final int getChannelid() {
        return this.channelid;
    }

    public final int getId() {
        return this.f2733id;
    }

    public final String getImgurl() {
        return this.imgurl;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Integer.hashCode(this.channelid) + outline.m3647S(this.title, outline.m3647S(this.imgurl, Integer.hashCode(this.f2733id) * 31, 31), 31);
    }

    public final boolean isVideo() {
        int i = this.channelid;
        return i == 1 || i == 2;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DXJSearchResult(id=");
        T.append(this.f2733id);
        T.append(", imgurl=");
        T.append(this.imgurl);
        T.append(", title=");
        T.append(this.title);
        T.append(", channelid=");
        return outline.m3658H(T, this.channelid, ')');
    }
}
