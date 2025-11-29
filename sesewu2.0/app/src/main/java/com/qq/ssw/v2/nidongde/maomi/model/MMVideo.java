package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MMVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMVideo */
/* loaded from: classes.dex */
public final class MMVideo {
    private final int cate_id;

    /* renamed from: id */
    private final int f2874id;
    private final String image;
    private final String name;
    private final float rate;
    private final String ximage;

    public MMVideo(int i, int i2, String str, String str2, float f, String str3) {
        outline.m3612n0(str, "image", str2, "name", str3, "ximage");
        this.cate_id = i;
        this.f2874id = i2;
        this.image = str;
        this.name = str2;
        this.rate = f;
        this.ximage = str3;
    }

    public static /* synthetic */ MMVideo copy$default(MMVideo mMVideo, int i, int i2, String str, String str2, float f, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mMVideo.cate_id;
        }
        if ((i3 & 2) != 0) {
            i2 = mMVideo.f2874id;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            str = mMVideo.image;
        }
        String str4 = str;
        if ((i3 & 8) != 0) {
            str2 = mMVideo.name;
        }
        String str5 = str2;
        if ((i3 & 16) != 0) {
            f = mMVideo.rate;
        }
        float f2 = f;
        if ((i3 & 32) != 0) {
            str3 = mMVideo.ximage;
        }
        return mMVideo.copy(i, i4, str4, str5, f2, str3);
    }

    public final int component1() {
        return this.cate_id;
    }

    public final int component2() {
        return this.f2874id;
    }

    public final String component3() {
        return this.image;
    }

    public final String component4() {
        return this.name;
    }

    public final float component5() {
        return this.rate;
    }

    public final String component6() {
        return this.ximage;
    }

    public final MMVideo copy(int i, int i2, String str, String str2, float f, String str3) {
        C5964j.m2153e(str, "image");
        C5964j.m2153e(str2, "name");
        C5964j.m2153e(str3, "ximage");
        return new MMVideo(i, i2, str, str2, f, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMVideo)) {
            return false;
        }
        MMVideo mMVideo = (MMVideo) obj;
        return this.cate_id == mMVideo.cate_id && this.f2874id == mMVideo.f2874id && C5964j.m2157a(this.image, mMVideo.image) && C5964j.m2157a(this.name, mMVideo.name) && C5964j.m2157a(Float.valueOf(this.rate), Float.valueOf(mMVideo.rate)) && C5964j.m2157a(this.ximage, mMVideo.ximage);
    }

    public final int getCate_id() {
        return this.cate_id;
    }

    public final int getId() {
        return this.f2874id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final float getRate() {
        return this.rate;
    }

    public final String getXimage() {
        return this.ximage;
    }

    public int hashCode() {
        int S = outline.m3647S(this.name, outline.m3647S(this.image, outline.m3637b(this.f2874id, Integer.hashCode(this.cate_id) * 31, 31), 31), 31);
        return this.ximage.hashCode() + ((Float.hashCode(this.rate) + S) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MMVideo(cate_id=");
        T.append(this.cate_id);
        T.append(", id=");
        T.append(this.f2874id);
        T.append(", image=");
        T.append(this.image);
        T.append(", name=");
        T.append(this.name);
        T.append(", rate=");
        T.append(this.rate);
        T.append(", ximage=");
        return outline.m3654L(T, this.ximage, ')');
    }
}
