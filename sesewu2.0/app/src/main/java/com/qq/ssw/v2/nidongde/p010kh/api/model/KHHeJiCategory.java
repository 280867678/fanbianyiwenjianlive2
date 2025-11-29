package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHHeJiCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHHeJiCategory */
/* loaded from: classes.dex */
public final class KHHeJiCategory {
    private final String channelGroupName;
    private final String channelIdStrings;
    private final String image;

    public KHHeJiCategory(String str, String str2, String str3) {
        outline.m3612n0(str, "channelIdStrings", str2, "image", str3, "channelGroupName");
        this.channelIdStrings = str;
        this.image = str2;
        this.channelGroupName = str3;
    }

    public static /* synthetic */ KHHeJiCategory copy$default(KHHeJiCategory kHHeJiCategory, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHHeJiCategory.channelIdStrings;
        }
        if ((i & 2) != 0) {
            str2 = kHHeJiCategory.image;
        }
        if ((i & 4) != 0) {
            str3 = kHHeJiCategory.channelGroupName;
        }
        return kHHeJiCategory.copy(str, str2, str3);
    }

    public final String component1() {
        return this.channelIdStrings;
    }

    public final String component2() {
        return this.image;
    }

    public final String component3() {
        return this.channelGroupName;
    }

    public final KHHeJiCategory copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "channelIdStrings");
        C5964j.m2153e(str2, "image");
        C5964j.m2153e(str3, "channelGroupName");
        return new KHHeJiCategory(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHHeJiCategory)) {
            return false;
        }
        KHHeJiCategory kHHeJiCategory = (KHHeJiCategory) obj;
        return C5964j.m2157a(this.channelIdStrings, kHHeJiCategory.channelIdStrings) && C5964j.m2157a(this.image, kHHeJiCategory.image) && C5964j.m2157a(this.channelGroupName, kHHeJiCategory.channelGroupName);
    }

    public final String getChannelGroupName() {
        return this.channelGroupName;
    }

    public final String getChannelIdStrings() {
        return this.channelIdStrings;
    }

    public final String getImage() {
        return this.image;
    }

    public int hashCode() {
        return this.channelGroupName.hashCode() + outline.m3647S(this.image, this.channelIdStrings.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHHeJiCategory(channelIdStrings=");
        T.append(this.channelIdStrings);
        T.append(", image=");
        T.append(this.image);
        T.append(", channelGroupName=");
        return outline.m3654L(T, this.channelGroupName, ')');
    }
}
