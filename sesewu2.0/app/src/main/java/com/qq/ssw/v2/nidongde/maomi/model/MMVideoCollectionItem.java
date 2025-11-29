package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MMVideoCollectionItem.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMVideoCollectionItem */
/* loaded from: classes.dex */
public final class MMVideoCollectionItem {

    /* renamed from: id */
    private final int f2875id;
    private final String image;
    private final float rate;
    private final int video_id;
    private final String video_name;

    public MMVideoCollectionItem(int i, int i2, String str, String str2, float f) {
        C5964j.m2153e(str, "image");
        C5964j.m2153e(str2, "video_name");
        this.f2875id = i;
        this.video_id = i2;
        this.image = str;
        this.video_name = str2;
        this.rate = f;
    }

    public static /* synthetic */ MMVideoCollectionItem copy$default(MMVideoCollectionItem mMVideoCollectionItem, int i, int i2, String str, String str2, float f, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mMVideoCollectionItem.f2875id;
        }
        if ((i3 & 2) != 0) {
            i2 = mMVideoCollectionItem.video_id;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            str = mMVideoCollectionItem.image;
        }
        String str3 = str;
        if ((i3 & 8) != 0) {
            str2 = mMVideoCollectionItem.video_name;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            f = mMVideoCollectionItem.rate;
        }
        return mMVideoCollectionItem.copy(i, i4, str3, str4, f);
    }

    public final int component1() {
        return this.f2875id;
    }

    public final int component2() {
        return this.video_id;
    }

    public final String component3() {
        return this.image;
    }

    public final String component4() {
        return this.video_name;
    }

    public final float component5() {
        return this.rate;
    }

    public final MMVideoCollectionItem copy(int i, int i2, String str, String str2, float f) {
        C5964j.m2153e(str, "image");
        C5964j.m2153e(str2, "video_name");
        return new MMVideoCollectionItem(i, i2, str, str2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMVideoCollectionItem)) {
            return false;
        }
        MMVideoCollectionItem mMVideoCollectionItem = (MMVideoCollectionItem) obj;
        return this.f2875id == mMVideoCollectionItem.f2875id && this.video_id == mMVideoCollectionItem.video_id && C5964j.m2157a(this.image, mMVideoCollectionItem.image) && C5964j.m2157a(this.video_name, mMVideoCollectionItem.video_name) && C5964j.m2157a(Float.valueOf(this.rate), Float.valueOf(mMVideoCollectionItem.rate));
    }

    public final int getId() {
        return this.f2875id;
    }

    public final String getImage() {
        return this.image;
    }

    public final float getRate() {
        return this.rate;
    }

    public final int getVideo_id() {
        return this.video_id;
    }

    public final String getVideo_name() {
        return this.video_name;
    }

    public int hashCode() {
        return Float.hashCode(this.rate) + outline.m3647S(this.video_name, outline.m3647S(this.image, outline.m3637b(this.video_id, Integer.hashCode(this.f2875id) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MMVideoCollectionItem(id=");
        T.append(this.f2875id);
        T.append(", video_id=");
        T.append(this.video_id);
        T.append(", image=");
        T.append(this.image);
        T.append(", video_name=");
        T.append(this.video_name);
        T.append(", rate=");
        T.append(this.rate);
        T.append(')');
        return T.toString();
    }
}
