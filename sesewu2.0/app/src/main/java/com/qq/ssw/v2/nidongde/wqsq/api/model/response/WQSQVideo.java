package com.qq.ssw.v2.nidongde.wqsq.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WQSQVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQVideo */
/* loaded from: classes.dex */
public final class WQSQVideo {
    private final String gif_url;

    /* renamed from: id */
    private final int f3019id;
    private final String logo;
    private final String name;
    private final String nick_name;
    private final String video_url;

    public WQSQVideo(int i, String str, String str2, String str3, String str4, String str5) {
        outline.m3608p0(str, "name", str2, "logo", str3, "gif_url", str4, "video_url");
        this.f3019id = i;
        this.name = str;
        this.logo = str2;
        this.gif_url = str3;
        this.video_url = str4;
        this.nick_name = str5;
    }

    public static /* synthetic */ WQSQVideo copy$default(WQSQVideo wQSQVideo, int i, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wQSQVideo.f3019id;
        }
        if ((i2 & 2) != 0) {
            str = wQSQVideo.name;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = wQSQVideo.logo;
        }
        String str7 = str2;
        if ((i2 & 8) != 0) {
            str3 = wQSQVideo.gif_url;
        }
        String str8 = str3;
        if ((i2 & 16) != 0) {
            str4 = wQSQVideo.video_url;
        }
        String str9 = str4;
        if ((i2 & 32) != 0) {
            str5 = wQSQVideo.nick_name;
        }
        return wQSQVideo.copy(i, str6, str7, str8, str9, str5);
    }

    public final int component1() {
        return this.f3019id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.logo;
    }

    public final String component4() {
        return this.gif_url;
    }

    public final String component5() {
        return this.video_url;
    }

    public final String component6() {
        return this.nick_name;
    }

    public final WQSQVideo copy(int i, String str, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "logo");
        C5964j.m2153e(str3, "gif_url");
        C5964j.m2153e(str4, "video_url");
        return new WQSQVideo(i, str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQVideo)) {
            return false;
        }
        WQSQVideo wQSQVideo = (WQSQVideo) obj;
        return this.f3019id == wQSQVideo.f3019id && C5964j.m2157a(this.name, wQSQVideo.name) && C5964j.m2157a(this.logo, wQSQVideo.logo) && C5964j.m2157a(this.gif_url, wQSQVideo.gif_url) && C5964j.m2157a(this.video_url, wQSQVideo.video_url) && C5964j.m2157a(this.nick_name, wQSQVideo.nick_name);
    }

    public final String getGif_url() {
        return this.gif_url;
    }

    public final int getId() {
        return this.f3019id;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNick_name() {
        return this.nick_name;
    }

    public final String getVideo_url() {
        return this.video_url;
    }

    public int hashCode() {
        int S = outline.m3647S(this.video_url, outline.m3647S(this.gif_url, outline.m3647S(this.logo, outline.m3647S(this.name, Integer.hashCode(this.f3019id) * 31, 31), 31), 31), 31);
        String str = this.nick_name;
        return S + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WQSQVideo(id=");
        T.append(this.f3019id);
        T.append(", name=");
        T.append(this.name);
        T.append(", logo=");
        T.append(this.logo);
        T.append(", gif_url=");
        T.append(this.gif_url);
        T.append(", video_url=");
        T.append(this.video_url);
        T.append(", nick_name=");
        T.append((Object) this.nick_name);
        T.append(')');
        return T.toString();
    }
}
