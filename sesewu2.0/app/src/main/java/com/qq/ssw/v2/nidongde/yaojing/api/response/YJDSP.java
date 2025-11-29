package com.qq.ssw.v2.nidongde.yaojing.api.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YJDSPListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJDSP */
/* loaded from: classes.dex */
public final class YJDSP {
    private final String cover;
    private final String param;
    private final List<YJPlayInfo> playUrls;
    private final String title;

    public YJDSP(String str, String str2, String str3, List<YJPlayInfo> list) {
        outline.m3612n0(str, "cover", str2, "param", str3, "title");
        this.cover = str;
        this.param = str2;
        this.title = str3;
        this.playUrls = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJDSP copy$default(YJDSP yjdsp, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yjdsp.cover;
        }
        if ((i & 2) != 0) {
            str2 = yjdsp.param;
        }
        if ((i & 4) != 0) {
            str3 = yjdsp.title;
        }
        if ((i & 8) != 0) {
            list = yjdsp.playUrls;
        }
        return yjdsp.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.cover;
    }

    public final String component2() {
        return this.param;
    }

    public final String component3() {
        return this.title;
    }

    public final List<YJPlayInfo> component4() {
        return this.playUrls;
    }

    public final YJDSP copy(String str, String str2, String str3, List<YJPlayInfo> list) {
        C5964j.m2153e(str, "cover");
        C5964j.m2153e(str2, "param");
        C5964j.m2153e(str3, "title");
        return new YJDSP(str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJDSP)) {
            return false;
        }
        YJDSP yjdsp = (YJDSP) obj;
        return C5964j.m2157a(this.cover, yjdsp.cover) && C5964j.m2157a(this.param, yjdsp.param) && C5964j.m2157a(this.title, yjdsp.title) && C5964j.m2157a(this.playUrls, yjdsp.playUrls);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getParam() {
        return this.param;
    }

    public final List<YJPlayInfo> getPlayUrls() {
        return this.playUrls;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoUrl() {
        List<YJPlayInfo> list = this.playUrls;
        return (list == null || list.isEmpty()) ? "" : this.playUrls.get(0).getUrl();
    }

    public int hashCode() {
        int S = outline.m3647S(this.title, outline.m3647S(this.param, this.cover.hashCode() * 31, 31), 31);
        List<YJPlayInfo> list = this.playUrls;
        return S + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YJDSP(cover=");
        T.append(this.cover);
        T.append(", param=");
        T.append(this.param);
        T.append(", title=");
        T.append(this.title);
        T.append(", playUrls=");
        return outline.m3651O(T, this.playUrls, ')');
    }
}
