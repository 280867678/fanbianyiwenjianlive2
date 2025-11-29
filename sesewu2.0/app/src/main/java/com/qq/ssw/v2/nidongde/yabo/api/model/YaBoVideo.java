package com.qq.ssw.v2.nidongde.yabo.api.model;

import java.util.List;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: YaBoVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideo */
/* loaded from: classes.dex */
public final class YaBoVideo {
    private final String apiDomainName;

    /* renamed from: id */
    private final int f3077id;
    private final String image;
    private final String image_IV;
    private final String image_key;
    private final String tag;
    private final String title;
    private final String url;

    public YaBoVideo(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C5964j.m2153e(str3, "image");
        C5964j.m2153e(str4, "apiDomainName");
        C5964j.m2153e(str5, "image_key");
        C5964j.m2153e(str6, "image_IV");
        C5964j.m2153e(str7, "tag");
        this.f3077id = i;
        this.title = str;
        this.url = str2;
        this.image = str3;
        this.apiDomainName = str4;
        this.image_key = str5;
        this.image_IV = str6;
        this.tag = str7;
    }

    public final int component1() {
        return this.f3077id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.image;
    }

    public final String component5() {
        return this.apiDomainName;
    }

    public final String component6() {
        return this.image_key;
    }

    public final String component7() {
        return this.image_IV;
    }

    public final String component8() {
        return this.tag;
    }

    public final YaBoVideo copy(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C5964j.m2153e(str3, "image");
        C5964j.m2153e(str4, "apiDomainName");
        C5964j.m2153e(str5, "image_key");
        C5964j.m2153e(str6, "image_IV");
        C5964j.m2153e(str7, "tag");
        return new YaBoVideo(i, str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoVideo)) {
            return false;
        }
        YaBoVideo yaBoVideo = (YaBoVideo) obj;
        return this.f3077id == yaBoVideo.f3077id && C5964j.m2157a(this.title, yaBoVideo.title) && C5964j.m2157a(this.url, yaBoVideo.url) && C5964j.m2157a(this.image, yaBoVideo.image) && C5964j.m2157a(this.apiDomainName, yaBoVideo.apiDomainName) && C5964j.m2157a(this.image_key, yaBoVideo.image_key) && C5964j.m2157a(this.image_IV, yaBoVideo.image_IV) && C5964j.m2157a(this.tag, yaBoVideo.tag);
    }

    public final String fetchYaBoImg() {
        StringBuilder T = outline.m3646T("YABOYULE:");
        T.append(this.image);
        T.append('@');
        T.append(this.image_key);
        T.append('@');
        T.append(this.image_IV);
        return T.toString();
    }

    public final String getApiDomainName() {
        return this.apiDomainName;
    }

    public final int getId() {
        return this.f3077id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getImage_IV() {
        return this.image_IV;
    }

    public final String getImage_key() {
        return this.image_key;
    }

    public final String getKw() {
        if (this.tag.length() == 0) {
            String b = RandomKeywords.m9085b();
            C5964j.m2154d(b, "get()");
            return b;
        }
        List p = C0969e.m9836p(this.tag, new String[]{","}, false, 0, 6);
        if (!p.isEmpty()) {
            return (String) p.get(0);
        }
        String b2 = RandomKeywords.m9085b();
        C5964j.m2154d(b2, "get()");
        return b2;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.tag.hashCode() + outline.m3647S(this.image_IV, outline.m3647S(this.image_key, outline.m3647S(this.apiDomainName, outline.m3647S(this.image, outline.m3647S(this.url, outline.m3647S(this.title, Integer.hashCode(this.f3077id) * 31, 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YaBoVideo(id=");
        T.append(this.f3077id);
        T.append(", title=");
        T.append(this.title);
        T.append(", url=");
        T.append(this.url);
        T.append(", image=");
        T.append(this.image);
        T.append(", apiDomainName=");
        T.append(this.apiDomainName);
        T.append(", image_key=");
        T.append(this.image_key);
        T.append(", image_IV=");
        T.append(this.image_IV);
        T.append(", tag=");
        return outline.m3654L(T, this.tag, ')');
    }
}
