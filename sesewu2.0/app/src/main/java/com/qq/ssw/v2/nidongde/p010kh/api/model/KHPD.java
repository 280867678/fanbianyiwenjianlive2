package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHPD.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHPD */
/* loaded from: classes.dex */
public final class KHPD {
    private final String channelId;
    private final String channelName;
    private final String image;

    public KHPD(String str, String str2, String str3) {
        outline.m3612n0(str, "channelId", str2, "channelName", str3, "image");
        this.channelId = str;
        this.channelName = str2;
        this.image = str3;
    }

    public static /* synthetic */ KHPD copy$default(KHPD khpd, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = khpd.channelId;
        }
        if ((i & 2) != 0) {
            str2 = khpd.channelName;
        }
        if ((i & 4) != 0) {
            str3 = khpd.image;
        }
        return khpd.copy(str, str2, str3);
    }

    public final String component1() {
        return this.channelId;
    }

    public final String component2() {
        return this.channelName;
    }

    public final String component3() {
        return this.image;
    }

    public final KHPD copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "channelId");
        C5964j.m2153e(str2, "channelName");
        C5964j.m2153e(str3, "image");
        return new KHPD(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHPD)) {
            return false;
        }
        KHPD khpd = (KHPD) obj;
        return C5964j.m2157a(this.channelId, khpd.channelId) && C5964j.m2157a(this.channelName, khpd.channelName) && C5964j.m2157a(this.image, khpd.image);
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getImage() {
        return this.image;
    }

    public int hashCode() {
        return this.image.hashCode() + outline.m3647S(this.channelName, this.channelId.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHPD(channelId=");
        T.append(this.channelId);
        T.append(", channelName=");
        T.append(this.channelName);
        T.append(", image=");
        return outline.m3654L(T, this.image, ')');
    }
}
