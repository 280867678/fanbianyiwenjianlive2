package com.qq.ssw.v2.nidongde.madou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MDConfig.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDConfig */
/* loaded from: classes.dex */
public final class MDConfig {
    private final String api;
    private final String image;
    private final String key;
    private final String video;

    public MDConfig(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "api", str2, "image", str3, "key", str4, "video");
        this.api = str;
        this.image = str2;
        this.key = str3;
        this.video = str4;
    }

    public static /* synthetic */ MDConfig copy$default(MDConfig mDConfig, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mDConfig.api;
        }
        if ((i & 2) != 0) {
            str2 = mDConfig.image;
        }
        if ((i & 4) != 0) {
            str3 = mDConfig.key;
        }
        if ((i & 8) != 0) {
            str4 = mDConfig.video;
        }
        return mDConfig.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.api;
    }

    public final String component2() {
        return this.image;
    }

    public final String component3() {
        return this.key;
    }

    public final String component4() {
        return this.video;
    }

    public final MDConfig copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "api");
        C5964j.m2153e(str2, "image");
        C5964j.m2153e(str3, "key");
        C5964j.m2153e(str4, "video");
        return new MDConfig(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDConfig)) {
            return false;
        }
        MDConfig mDConfig = (MDConfig) obj;
        return C5964j.m2157a(this.api, mDConfig.api) && C5964j.m2157a(this.image, mDConfig.image) && C5964j.m2157a(this.key, mDConfig.key) && C5964j.m2157a(this.video, mDConfig.video);
    }

    public final String getApi() {
        return this.api;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getVideo() {
        return this.video;
    }

    public int hashCode() {
        return this.video.hashCode() + outline.m3647S(this.key, outline.m3647S(this.image, this.api.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MDConfig(api=");
        T.append(this.api);
        T.append(", image=");
        T.append(this.image);
        T.append(", key=");
        T.append(this.key);
        T.append(", video=");
        return outline.m3654L(T, this.video, ')');
    }
}
