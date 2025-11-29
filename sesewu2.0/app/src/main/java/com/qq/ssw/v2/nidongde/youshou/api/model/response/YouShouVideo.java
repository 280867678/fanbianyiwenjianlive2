package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideo */
/* loaded from: classes.dex */
public final class YouShouVideo {
    private final String name;
    private final String pic;
    private final String shichang;
    private final int type;
    private final String vid;
    private final String view_num;

    public YouShouVideo(String str, String str2, String str3, String str4, String str5, int i) {
        C5964j.m2153e(str, "vid");
        C5964j.m2153e(str2, "name");
        C5964j.m2153e(str3, "pic");
        C5964j.m2153e(str4, "view_num");
        C5964j.m2153e(str5, "shichang");
        this.vid = str;
        this.name = str2;
        this.pic = str3;
        this.view_num = str4;
        this.shichang = str5;
        this.type = i;
    }

    public static /* synthetic */ YouShouVideo copy$default(YouShouVideo youShouVideo, String str, String str2, String str3, String str4, String str5, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = youShouVideo.vid;
        }
        if ((i2 & 2) != 0) {
            str2 = youShouVideo.name;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = youShouVideo.pic;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = youShouVideo.view_num;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            str5 = youShouVideo.shichang;
        }
        String str9 = str5;
        if ((i2 & 32) != 0) {
            i = youShouVideo.type;
        }
        return youShouVideo.copy(str, str6, str7, str8, str9, i);
    }

    public final String component1() {
        return this.vid;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.pic;
    }

    public final String component4() {
        return this.view_num;
    }

    public final String component5() {
        return this.shichang;
    }

    public final int component6() {
        return this.type;
    }

    public final YouShouVideo copy(String str, String str2, String str3, String str4, String str5, int i) {
        C5964j.m2153e(str, "vid");
        C5964j.m2153e(str2, "name");
        C5964j.m2153e(str3, "pic");
        C5964j.m2153e(str4, "view_num");
        C5964j.m2153e(str5, "shichang");
        return new YouShouVideo(str, str2, str3, str4, str5, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouVideo)) {
            return false;
        }
        YouShouVideo youShouVideo = (YouShouVideo) obj;
        return C5964j.m2157a(this.vid, youShouVideo.vid) && C5964j.m2157a(this.name, youShouVideo.name) && C5964j.m2157a(this.pic, youShouVideo.pic) && C5964j.m2157a(this.view_num, youShouVideo.view_num) && C5964j.m2157a(this.shichang, youShouVideo.shichang) && this.type == youShouVideo.type;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getShichang() {
        return this.shichang;
    }

    public final int getType() {
        return this.type;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getView_num() {
        return this.view_num;
    }

    public int hashCode() {
        return Integer.hashCode(this.type) + outline.m3647S(this.shichang, outline.m3647S(this.view_num, outline.m3647S(this.pic, outline.m3647S(this.name, this.vid.hashCode() * 31, 31), 31), 31), 31);
    }

    public final boolean isNotAd() {
        return this.type == 1;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YouShouVideo(vid=");
        T.append(this.vid);
        T.append(", name=");
        T.append(this.name);
        T.append(", pic=");
        T.append(this.pic);
        T.append(", view_num=");
        T.append(this.view_num);
        T.append(", shichang=");
        T.append(this.shichang);
        T.append(", type=");
        return outline.m3658H(T, this.type, ')');
    }
}
