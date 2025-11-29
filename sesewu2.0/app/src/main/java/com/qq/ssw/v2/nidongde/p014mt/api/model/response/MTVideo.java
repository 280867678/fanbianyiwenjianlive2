package com.qq.ssw.v2.nidongde.p014mt.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MTVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.api.model.response.MTVideo */
/* loaded from: classes.dex */
public final class MTVideo {
    private final boolean is_free;
    private final String pic;
    private final String title;
    private final int vid;

    public MTVideo(int i, String str, String str2, boolean z) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "pic");
        this.vid = i;
        this.title = str;
        this.pic = str2;
        this.is_free = z;
    }

    public static /* synthetic */ MTVideo copy$default(MTVideo mTVideo, int i, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mTVideo.vid;
        }
        if ((i2 & 2) != 0) {
            str = mTVideo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = mTVideo.pic;
        }
        if ((i2 & 8) != 0) {
            z = mTVideo.is_free;
        }
        return mTVideo.copy(i, str, str2, z);
    }

    public final int component1() {
        return this.vid;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.pic;
    }

    public final boolean component4() {
        return this.is_free;
    }

    public final MTVideo copy(int i, String str, String str2, boolean z) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "pic");
        return new MTVideo(i, str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MTVideo)) {
            return false;
        }
        MTVideo mTVideo = (MTVideo) obj;
        return this.vid == mTVideo.vid && C5964j.m2157a(this.title, mTVideo.title) && C5964j.m2157a(this.pic, mTVideo.pic) && this.is_free == mTVideo.is_free;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVid() {
        return this.vid;
    }

    public int hashCode() {
        int S = outline.m3647S(this.pic, outline.m3647S(this.title, Integer.hashCode(this.vid) * 31, 31), 31);
        boolean z = this.is_free;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return S + i;
    }

    public final boolean is_free() {
        return this.is_free;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MTVideo(vid=");
        T.append(this.vid);
        T.append(", title=");
        T.append(this.title);
        T.append(", pic=");
        T.append(this.pic);
        T.append(", is_free=");
        T.append(this.is_free);
        T.append(')');
        return T.toString();
    }
}
