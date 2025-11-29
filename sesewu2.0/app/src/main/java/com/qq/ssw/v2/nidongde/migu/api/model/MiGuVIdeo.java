package com.qq.ssw.v2.nidongde.migu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuVideo */
/* loaded from: classes.dex */
public final class MiGuVIdeo {
    private final String face_img;

    /* renamed from: id */
    private final String f2892id;
    private final String title;
    private final String video_times;

    public MiGuVIdeo(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "id", str2, "title", str3, "face_img", str4, "video_times");
        this.f2892id = str;
        this.title = str2;
        this.face_img = str3;
        this.video_times = str4;
    }

    public static /* synthetic */ MiGuVIdeo copy$default(MiGuVIdeo miGuVideo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = miGuVideo.f2892id;
        }
        if ((i & 2) != 0) {
            str2 = miGuVideo.title;
        }
        if ((i & 4) != 0) {
            str3 = miGuVideo.face_img;
        }
        if ((i & 8) != 0) {
            str4 = miGuVideo.video_times;
        }
        return miGuVideo.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.f2892id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.face_img;
    }

    public final String component4() {
        return this.video_times;
    }

    public final MiGuVIdeo copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "face_img");
        C5964j.m2153e(str4, "video_times");
        return new MiGuVIdeo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiGuVIdeo)) {
            return false;
        }
        MiGuVIdeo miGuVideo = (MiGuVIdeo) obj;
        return C5964j.m2157a(this.f2892id, miGuVideo.f2892id) && C5964j.m2157a(this.title, miGuVideo.title) && C5964j.m2157a(this.face_img, miGuVideo.face_img) && C5964j.m2157a(this.video_times, miGuVideo.video_times);
    }

    public final String getFace_img() {
        return this.face_img;
    }

    public final String getId() {
        return this.f2892id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideo_times() {
        return this.video_times;
    }

    public int hashCode() {
        return this.video_times.hashCode() + outline.m3647S(this.face_img, outline.m3647S(this.title, this.f2892id.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MiGuVideo(id=");
        T.append(this.f2892id);
        T.append(", title=");
        T.append(this.title);
        T.append(", face_img=");
        T.append(this.face_img);
        T.append(", video_times=");
        return outline.m3654L(T, this.video_times, ')');
    }
}
