package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo */
/* loaded from: classes.dex */
public final class TianMeiFakeVideo {

    /* renamed from: id */
    private final int f2970id;
    private final String image;
    private final String link;
    private final String title;

    public TianMeiFakeVideo(int i, String str, String str2, String str3) {
        outline.m3612n0(str, "title", str2, "link", str3, "image");
        this.f2970id = i;
        this.title = str;
        this.link = str2;
        this.image = str3;
    }

    public static /* synthetic */ TianMeiFakeVideo copy$default(TianMeiFakeVideo tianMeiFakeVideo, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tianMeiFakeVideo.f2970id;
        }
        if ((i2 & 2) != 0) {
            str = tianMeiFakeVideo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = tianMeiFakeVideo.link;
        }
        if ((i2 & 8) != 0) {
            str3 = tianMeiFakeVideo.image;
        }
        return tianMeiFakeVideo.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f2970id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.link;
    }

    public final String component4() {
        return this.image;
    }

    public final TianMeiFakeVideo copy(int i, String str, String str2, String str3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "link");
        C5964j.m2153e(str3, "image");
        return new TianMeiFakeVideo(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TianMeiFakeVideo)) {
            return false;
        }
        TianMeiFakeVideo tianMeiFakeVideo = (TianMeiFakeVideo) obj;
        return this.f2970id == tianMeiFakeVideo.f2970id && C5964j.m2157a(this.title, tianMeiFakeVideo.title) && C5964j.m2157a(this.link, tianMeiFakeVideo.link) && C5964j.m2157a(this.image, tianMeiFakeVideo.image);
    }

    public final int getId() {
        return this.f2970id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.image.hashCode() + outline.m3647S(this.link, outline.m3647S(this.title, Integer.hashCode(this.f2970id) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TianMeiFakeVideo(id=");
        T.append(this.f2970id);
        T.append(", title=");
        T.append(this.title);
        T.append(", link=");
        T.append(this.link);
        T.append(", image=");
        return outline.m3654L(T, this.image, ')');
    }
}
