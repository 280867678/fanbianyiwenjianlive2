package com.qq.ssw.v2.nidongde.maomi.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MMIndexVideoModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMIndexVideoModel */
/* loaded from: classes.dex */
public final class MMIndexVideoModel {
    private final String describe;

    /* renamed from: id */
    private final int f2873id;
    private final String image;
    private final String name;
    private final List<MMVideo> videos;

    public MMIndexVideoModel(String str, int i, String str2, String str3, List<MMVideo> list) {
        C5964j.m2153e(str, "describe");
        C5964j.m2153e(str2, "image");
        C5964j.m2153e(str3, "name");
        C5964j.m2153e(list, "videos");
        this.describe = str;
        this.f2873id = i;
        this.image = str2;
        this.name = str3;
        this.videos = list;
    }

    public static /* synthetic */ MMIndexVideoModel copy$default(MMIndexVideoModel mMIndexVideoModel, String str, int i, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mMIndexVideoModel.describe;
        }
        if ((i2 & 2) != 0) {
            i = mMIndexVideoModel.f2873id;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = mMIndexVideoModel.image;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            str3 = mMIndexVideoModel.name;
        }
        String str5 = str3;
        List<MMVideo> list2 = list;
        if ((i2 & 16) != 0) {
            list2 = mMIndexVideoModel.videos;
        }
        return mMIndexVideoModel.copy(str, i3, str4, str5, list2);
    }

    public final String component1() {
        return this.describe;
    }

    public final int component2() {
        return this.f2873id;
    }

    public final String component3() {
        return this.image;
    }

    public final String component4() {
        return this.name;
    }

    public final List<MMVideo> component5() {
        return this.videos;
    }

    public final MMIndexVideoModel copy(String str, int i, String str2, String str3, List<MMVideo> list) {
        C5964j.m2153e(str, "describe");
        C5964j.m2153e(str2, "image");
        C5964j.m2153e(str3, "name");
        C5964j.m2153e(list, "videos");
        return new MMIndexVideoModel(str, i, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMIndexVideoModel)) {
            return false;
        }
        MMIndexVideoModel mMIndexVideoModel = (MMIndexVideoModel) obj;
        return C5964j.m2157a(this.describe, mMIndexVideoModel.describe) && this.f2873id == mMIndexVideoModel.f2873id && C5964j.m2157a(this.image, mMIndexVideoModel.image) && C5964j.m2157a(this.name, mMIndexVideoModel.name) && C5964j.m2157a(this.videos, mMIndexVideoModel.videos);
    }

    public final String getDescribe() {
        return this.describe;
    }

    public final int getId() {
        return this.f2873id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final List<MMVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode() + outline.m3647S(this.name, outline.m3647S(this.image, outline.m3637b(this.f2873id, this.describe.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MMIndexVideoModel(describe=");
        T.append(this.describe);
        T.append(", id=");
        T.append(this.f2873id);
        T.append(", image=");
        T.append(this.image);
        T.append(", name=");
        T.append(this.name);
        T.append(", videos=");
        return outline.m3651O(T, this.videos, ')');
    }
}
