package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.AppConst;
import tencent.p127dc.RandomKeywords;
import tencent.p331js.RxJavaPlugins;
import tencent.p486os.C4211b;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AVFVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo */
/* loaded from: classes.dex */
public final class AVFVideo {
    private String baseImgUrl;
    private final List<String> coverImg;

    /* renamed from: id */
    private final String f2703id;
    private final List<AVFTag> tags;
    private final String title;
    private final int videoId;
    private final String videoUrl;

    public AVFVideo(String str, int i, String str2, String str3, List<String> list, List<AVFTag> list2, String str4) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(list, "coverImg");
        C5964j.m2153e(str4, "baseImgUrl");
        this.f2703id = str;
        this.videoId = i;
        this.title = str2;
        this.videoUrl = str3;
        this.coverImg = list;
        this.tags = list2;
        this.baseImgUrl = str4;
    }

    public static /* synthetic */ AVFVideo copy$default(AVFVideo aVFVideo, String str, int i, String str2, String str3, List list, List list2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aVFVideo.f2703id;
        }
        if ((i2 & 2) != 0) {
            i = aVFVideo.videoId;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = aVFVideo.title;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = aVFVideo.videoUrl;
        }
        String str6 = str3;
        List<String> list3 = list;
        if ((i2 & 16) != 0) {
            list3 = aVFVideo.coverImg;
        }
        List list4 = list3;
        List<AVFTag> list5 = list2;
        if ((i2 & 32) != 0) {
            list5 = aVFVideo.tags;
        }
        List list6 = list5;
        if ((i2 & 64) != 0) {
            str4 = aVFVideo.baseImgUrl;
        }
        return aVFVideo.copy(str, i3, str5, str6, list4, list6, str4);
    }

    public final String component1() {
        return this.f2703id;
    }

    public final int component2() {
        return this.videoId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.videoUrl;
    }

    public final List<String> component5() {
        return this.coverImg;
    }

    public final List<AVFTag> component6() {
        return this.tags;
    }

    public final String component7() {
        return this.baseImgUrl;
    }

    public final AVFVideo copy(String str, int i, String str2, String str3, List<String> list, List<AVFTag> list2, String str4) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(list, "coverImg");
        C5964j.m2153e(str4, "baseImgUrl");
        return new AVFVideo(str, i, str2, str3, list, list2, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFVideo)) {
            return false;
        }
        AVFVideo aVFVideo = (AVFVideo) obj;
        return C5964j.m2157a(this.f2703id, aVFVideo.f2703id) && this.videoId == aVFVideo.videoId && C5964j.m2157a(this.title, aVFVideo.title) && C5964j.m2157a(this.videoUrl, aVFVideo.videoUrl) && C5964j.m2157a(this.coverImg, aVFVideo.coverImg) && C5964j.m2157a(this.tags, aVFVideo.tags) && C5964j.m2157a(this.baseImgUrl, aVFVideo.baseImgUrl);
    }

    public final String getBaseImgUrl() {
        return this.baseImgUrl;
    }

    public final List<String> getCoverImg() {
        return this.coverImg;
    }

    public final String getId() {
        return this.f2703id;
    }

    public final String getKw() {
        List<AVFTag> list = this.tags;
        if (list != null && (!list.isEmpty())) {
            return ((AVFTag) ((ArrayList) RxJavaPlugins.m7677n(this.tags)).get(0)).getTagsTitle();
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final String getPlayUrl() {
        return AppConst.f7503c + '/' + ((Object) this.videoUrl);
    }

    public final List<AVFTag> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final String getVideoImg() {
        Log.d("AVFVideo", C5964j.m2149i("1111", this.baseImgUrl));
        return "LSJ_IMG:" + this.baseImgUrl + C4211b.m5269b(this.coverImg) + "?m=1&w=600";
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int S = outline.m3647S(this.title, outline.m3637b(this.videoId, this.f2703id.hashCode() * 31, 31), 31);
        String str = this.videoUrl;
        int i = 0;
        int d0 = outline.m3632d0(this.coverImg, (S + (str == null ? 0 : str.hashCode())) * 31, 31);
        List<AVFTag> list = this.tags;
        if (list != null) {
            i = list.hashCode();
        }
        return this.baseImgUrl.hashCode() + ((d0 + i) * 31);
    }

    public final void setBaseImgUrl(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.baseImgUrl = str;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AVFVideo(id=");
        T.append(this.f2703id);
        T.append(", videoId=");
        T.append(this.videoId);
        T.append(", title=");
        T.append(this.title);
        T.append(", videoUrl=");
        T.append((Object) this.videoUrl);
        T.append(", coverImg=");
        T.append(this.coverImg);
        T.append(", tags=");
        T.append(this.tags);
        T.append(", baseImgUrl=");
        return outline.m3654L(T, this.baseImgUrl, ')');
    }

    public /* synthetic */ AVFVideo(String str, int i, String str2, String str3, List list, List list2, String str4, int i2, DefaultConstructorMarker fVar) {
        this(str, i, str2, str3, list, list2, (i2 & 64) != 0 ? "" : str4);
    }
}
