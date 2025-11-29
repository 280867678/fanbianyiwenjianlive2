package com.qq.ssw.v2.nidongde.madou.api.model.response;

import java.util.ArrayList;
import tencent.p049at.C0969e;
import tencent.p127dc.C1553s;
import tencent.p127dc.RandomKeywords;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MDVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo */
/* loaded from: classes.dex */
public final class MDVideo {
    private final String vod_keywords;
    private final String vod_length;
    private final String vod_name;
    private final String vod_pic;
    private final String vod_url;
    private final int void_id;

    public MDVideo(int i, String str, String str2, String str3, String str4, String str5) {
        outline.m3608p0(str, "vod_name", str3, "vod_pic", str4, "vod_url", str5, "vod_length");
        this.void_id = i;
        this.vod_name = str;
        this.vod_keywords = str2;
        this.vod_pic = str3;
        this.vod_url = str4;
        this.vod_length = str5;
    }

    public static /* synthetic */ MDVideo copy$default(MDVideo mDVideo, int i, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mDVideo.void_id;
        }
        if ((i2 & 2) != 0) {
            str = mDVideo.vod_name;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = mDVideo.vod_keywords;
        }
        String str7 = str2;
        if ((i2 & 8) != 0) {
            str3 = mDVideo.vod_pic;
        }
        String str8 = str3;
        if ((i2 & 16) != 0) {
            str4 = mDVideo.vod_url;
        }
        String str9 = str4;
        if ((i2 & 32) != 0) {
            str5 = mDVideo.vod_length;
        }
        return mDVideo.copy(i, str6, str7, str8, str9, str5);
    }

    public final int component1() {
        return this.void_id;
    }

    public final String component2() {
        return this.vod_name;
    }

    public final String component3() {
        return this.vod_keywords;
    }

    public final String component4() {
        return this.vod_pic;
    }

    public final String component5() {
        return this.vod_url;
    }

    public final String component6() {
        return this.vod_length;
    }

    public final MDVideo copy(int i, String str, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "vod_name");
        C5964j.m2153e(str3, "vod_pic");
        C5964j.m2153e(str4, "vod_url");
        C5964j.m2153e(str5, "vod_length");
        return new MDVideo(i, str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDVideo)) {
            return false;
        }
        MDVideo mDVideo = (MDVideo) obj;
        return this.void_id == mDVideo.void_id && C5964j.m2157a(this.vod_name, mDVideo.vod_name) && C5964j.m2157a(this.vod_keywords, mDVideo.vod_keywords) && C5964j.m2157a(this.vod_pic, mDVideo.vod_pic) && C5964j.m2157a(this.vod_url, mDVideo.vod_url) && C5964j.m2157a(this.vod_length, mDVideo.vod_length);
    }

    public final String getImageUrl() {
        StringBuilder T = outline.m3646T("MDMD:");
        T.append((Object) C1553s.f7709d);
        T.append(this.vod_pic);
        return T.toString();
    }

    public final String getKeyword() {
        String str = this.vod_keywords;
        if (str != null) {
            if (!(str.length() == 0)) {
                return (String) ((ArrayList) RxJavaPlugins.m7677n(C0969e.m9836p(this.vod_keywords, new String[]{","}, false, 0, 6))).get(0);
            }
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final String getVideoUrl() {
        return C5964j.m2149i(C1553s.f7714i, this.vod_url);
    }

    public final String getVod_keywords() {
        return this.vod_keywords;
    }

    public final String getVod_length() {
        return this.vod_length;
    }

    public final String getVod_name() {
        return this.vod_name;
    }

    public final String getVod_pic() {
        return this.vod_pic;
    }

    public final String getVod_url() {
        return this.vod_url;
    }

    public final int getVoid_id() {
        return this.void_id;
    }

    public int hashCode() {
        int S = outline.m3647S(this.vod_name, Integer.hashCode(this.void_id) * 31, 31);
        String str = this.vod_keywords;
        return this.vod_length.hashCode() + outline.m3647S(this.vod_url, outline.m3647S(this.vod_pic, (S + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MDVideo(void_id=");
        T.append(this.void_id);
        T.append(", vod_name=");
        T.append(this.vod_name);
        T.append(", vod_keywords=");
        T.append((Object) this.vod_keywords);
        T.append(", vod_pic=");
        T.append(this.vod_pic);
        T.append(", vod_url=");
        T.append(this.vod_url);
        T.append(", vod_length=");
        return outline.m3654L(T, this.vod_length, ')');
    }
}
