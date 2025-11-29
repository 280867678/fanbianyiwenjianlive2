package com.qq.ssw.v2.nidongde.yaojing.api.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YJVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJVideoDetailResponse */
/* loaded from: classes.dex */
public final class YJVideoDetailResponse {

    /* renamed from: id */
    private final String f3079id;
    private final List<YJPlayInfo> playUrls;
    private final String title;

    public YJVideoDetailResponse(String str, String str2, List<YJPlayInfo> list) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(list, "playUrls");
        this.f3079id = str;
        this.title = str2;
        this.playUrls = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJVideoDetailResponse copy$default(YJVideoDetailResponse yJVideoDetailResponse, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yJVideoDetailResponse.f3079id;
        }
        if ((i & 2) != 0) {
            str2 = yJVideoDetailResponse.title;
        }
        if ((i & 4) != 0) {
            list = yJVideoDetailResponse.playUrls;
        }
        return yJVideoDetailResponse.copy(str, str2, list);
    }

    public final String component1() {
        return this.f3079id;
    }

    public final String component2() {
        return this.title;
    }

    public final List<YJPlayInfo> component3() {
        return this.playUrls;
    }

    public final YJVideoDetailResponse copy(String str, String str2, List<YJPlayInfo> list) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(list, "playUrls");
        return new YJVideoDetailResponse(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJVideoDetailResponse)) {
            return false;
        }
        YJVideoDetailResponse yJVideoDetailResponse = (YJVideoDetailResponse) obj;
        return C5964j.m2157a(this.f3079id, yJVideoDetailResponse.f3079id) && C5964j.m2157a(this.title, yJVideoDetailResponse.title) && C5964j.m2157a(this.playUrls, yJVideoDetailResponse.playUrls);
    }

    public final String getId() {
        return this.f3079id;
    }

    public final List<YJPlayInfo> getPlayUrls() {
        return this.playUrls;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.playUrls.hashCode() + outline.m3647S(this.title, this.f3079id.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YJVideoDetailResponse(id=");
        T.append(this.f3079id);
        T.append(", title=");
        T.append(this.title);
        T.append(", playUrls=");
        return outline.m3651O(T, this.playUrls, ')');
    }
}
