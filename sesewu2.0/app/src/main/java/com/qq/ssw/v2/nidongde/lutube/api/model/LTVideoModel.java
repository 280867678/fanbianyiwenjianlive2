package com.qq.ssw.v2.nidongde.lutube.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTVideoModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel */
/* loaded from: classes.dex */
public final class LTVideoModel {
    private final String cover;
    private final List<String> main_tag;
    private final String thumb;
    private final long video_duration;
    private final String video_id;
    private final String video_title;

    public LTVideoModel(String str, String str2, String str3, String str4, long j, List<String> list) {
        C5964j.m2153e(str, "video_id");
        C5964j.m2153e(str2, "video_title");
        C5964j.m2153e(str3, "thumb");
        C5964j.m2153e(str4, "cover");
        C5964j.m2153e(list, "main_tag");
        this.video_id = str;
        this.video_title = str2;
        this.thumb = str3;
        this.cover = str4;
        this.video_duration = j;
        this.main_tag = list;
    }

    public static /* synthetic */ LTVideoModel copy$default(LTVideoModel lTVideoModel, String str, String str2, String str3, String str4, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lTVideoModel.video_id;
        }
        if ((i & 2) != 0) {
            str2 = lTVideoModel.video_title;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = lTVideoModel.thumb;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = lTVideoModel.cover;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            j = lTVideoModel.video_duration;
        }
        long j2 = j;
        List<String> list2 = list;
        if ((i & 32) != 0) {
            list2 = lTVideoModel.main_tag;
        }
        return lTVideoModel.copy(str, str5, str6, str7, j2, list2);
    }

    public final String component1() {
        return this.video_id;
    }

    public final String component2() {
        return this.video_title;
    }

    public final String component3() {
        return this.thumb;
    }

    public final String component4() {
        return this.cover;
    }

    public final long component5() {
        return this.video_duration;
    }

    public final List<String> component6() {
        return this.main_tag;
    }

    public final LTVideoModel copy(String str, String str2, String str3, String str4, long j, List<String> list) {
        C5964j.m2153e(str, "video_id");
        C5964j.m2153e(str2, "video_title");
        C5964j.m2153e(str3, "thumb");
        C5964j.m2153e(str4, "cover");
        C5964j.m2153e(list, "main_tag");
        return new LTVideoModel(str, str2, str3, str4, j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTVideoModel)) {
            return false;
        }
        LTVideoModel lTVideoModel = (LTVideoModel) obj;
        return C5964j.m2157a(this.video_id, lTVideoModel.video_id) && C5964j.m2157a(this.video_title, lTVideoModel.video_title) && C5964j.m2157a(this.thumb, lTVideoModel.thumb) && C5964j.m2157a(this.cover, lTVideoModel.cover) && this.video_duration == lTVideoModel.video_duration && C5964j.m2157a(this.main_tag, lTVideoModel.main_tag);
    }

    public final boolean getCanPlay() {
        return !this.main_tag.contains("VIP");
    }

    public final String getCover() {
        return this.cover;
    }

    public final List<String> getMain_tag() {
        return this.main_tag;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final long getVideo_duration() {
        return this.video_duration;
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public final String getVideo_title() {
        return this.video_title;
    }

    public int hashCode() {
        int S = outline.m3647S(this.cover, outline.m3647S(this.thumb, outline.m3647S(this.video_title, this.video_id.hashCode() * 31, 31), 31), 31);
        return this.main_tag.hashCode() + ((Long.hashCode(this.video_duration) + S) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTVideoModel(video_id=");
        T.append(this.video_id);
        T.append(", video_title=");
        T.append(this.video_title);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", video_duration=");
        T.append(this.video_duration);
        T.append(", main_tag=");
        return outline.m3651O(T, this.main_tag, ')');
    }
}
