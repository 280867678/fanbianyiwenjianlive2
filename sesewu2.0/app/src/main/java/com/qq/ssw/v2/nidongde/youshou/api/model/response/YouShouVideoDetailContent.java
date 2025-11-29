package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import java.util.List;
import tencent.p499pa.SerializedName;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoDetailContent */
/* loaded from: classes.dex */
public final class YouShouVideoDetailContent {
    private final List<YouShouVideo> actor;

    /* renamed from: id */
    private final String f3091id;
    private final String pic;
    @SerializedName("quality_s")
    private final YouShouVideoPlayInfo quality_m;
    private final String title;

    public YouShouVideoDetailContent(String str, String str2, String str3, List<YouShouVideo> list, YouShouVideoPlayInfo youShouVideoPlayInfo) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "pic");
        C5964j.m2153e(list, "actor");
        C5964j.m2153e(youShouVideoPlayInfo, "quality_m");
        this.f3091id = str;
        this.title = str2;
        this.pic = str3;
        this.actor = list;
        this.quality_m = youShouVideoPlayInfo;
    }

    public static /* synthetic */ YouShouVideoDetailContent copy$default(YouShouVideoDetailContent youShouVideoDetailContent, String str, String str2, String str3, List list, YouShouVideoPlayInfo youShouVideoPlayInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = youShouVideoDetailContent.f3091id;
        }
        if ((i & 2) != 0) {
            str2 = youShouVideoDetailContent.title;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = youShouVideoDetailContent.pic;
        }
        String str5 = str3;
        List<YouShouVideo> list2 = list;
        if ((i & 8) != 0) {
            list2 = youShouVideoDetailContent.actor;
        }
        List list3 = list2;
        if ((i & 16) != 0) {
            youShouVideoPlayInfo = youShouVideoDetailContent.quality_m;
        }
        return youShouVideoDetailContent.copy(str, str4, str5, list3, youShouVideoPlayInfo);
    }

    public final String component1() {
        return this.f3091id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.pic;
    }

    public final List<YouShouVideo> component4() {
        return this.actor;
    }

    public final YouShouVideoPlayInfo component5() {
        return this.quality_m;
    }

    public final YouShouVideoDetailContent copy(String str, String str2, String str3, List<YouShouVideo> list, YouShouVideoPlayInfo youShouVideoPlayInfo) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "pic");
        C5964j.m2153e(list, "actor");
        C5964j.m2153e(youShouVideoPlayInfo, "quality_m");
        return new YouShouVideoDetailContent(str, str2, str3, list, youShouVideoPlayInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouVideoDetailContent)) {
            return false;
        }
        YouShouVideoDetailContent youShouVideoDetailContent = (YouShouVideoDetailContent) obj;
        return C5964j.m2157a(this.f3091id, youShouVideoDetailContent.f3091id) && C5964j.m2157a(this.title, youShouVideoDetailContent.title) && C5964j.m2157a(this.pic, youShouVideoDetailContent.pic) && C5964j.m2157a(this.actor, youShouVideoDetailContent.actor) && C5964j.m2157a(this.quality_m, youShouVideoDetailContent.quality_m);
    }

    public final List<YouShouVideo> getActor() {
        return this.actor;
    }

    public final String getId() {
        return this.f3091id;
    }

    public final String getPic() {
        return this.pic;
    }

    public final YouShouVideoPlayInfo getQuality_m() {
        return this.quality_m;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.quality_m.hashCode() + outline.m3632d0(this.actor, outline.m3647S(this.pic, outline.m3647S(this.title, this.f3091id.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YouShouVideoDetailContent(id=");
        T.append(this.f3091id);
        T.append(", title=");
        T.append(this.title);
        T.append(", pic=");
        T.append(this.pic);
        T.append(", actor=");
        T.append(this.actor);
        T.append(", quality_m=");
        T.append(this.quality_m);
        T.append(')');
        return T.toString();
    }
}
