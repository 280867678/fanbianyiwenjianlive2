package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: NiDongDeAppListResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.NiDongDeAppResponse */
/* loaded from: classes.dex */
public final class NiDongDeAppResponse {
    private final int hot;
    private final String icon;
    private final int isFree;
    private final int playRight;
    private final String title;
    private final int type;
    private final String url;

    public NiDongDeAppResponse(int i, int i2, String str, int i3, String str2, String str3, int i4) {
        outline.m3612n0(str, "icon", str2, "title", str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.hot = i;
        this.isFree = i2;
        this.icon = str;
        this.type = i3;
        this.title = str2;
        this.url = str3;
        this.playRight = i4;
    }

    public static /* synthetic */ NiDongDeAppResponse copy$default(NiDongDeAppResponse niDongDeAppResponse, int i, int i2, String str, int i3, String str2, String str3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = niDongDeAppResponse.hot;
        }
        if ((i5 & 2) != 0) {
            i2 = niDongDeAppResponse.isFree;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            str = niDongDeAppResponse.icon;
        }
        String str4 = str;
        if ((i5 & 8) != 0) {
            i3 = niDongDeAppResponse.type;
        }
        int i7 = i3;
        if ((i5 & 16) != 0) {
            str2 = niDongDeAppResponse.title;
        }
        String str5 = str2;
        if ((i5 & 32) != 0) {
            str3 = niDongDeAppResponse.url;
        }
        String str6 = str3;
        if ((i5 & 64) != 0) {
            i4 = niDongDeAppResponse.playRight;
        }
        return niDongDeAppResponse.copy(i, i6, str4, i7, str5, str6, i4);
    }

    public final int component1() {
        return this.hot;
    }

    public final int component2() {
        return this.isFree;
    }

    public final String component3() {
        return this.icon;
    }

    public final int component4() {
        return this.type;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.url;
    }

    public final int component7() {
        return this.playRight;
    }

    public final NiDongDeAppResponse copy(int i, int i2, String str, int i3, String str2, String str3, int i4) {
        C5964j.m2153e(str, "icon");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new NiDongDeAppResponse(i, i2, str, i3, str2, str3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NiDongDeAppResponse)) {
            return false;
        }
        NiDongDeAppResponse niDongDeAppResponse = (NiDongDeAppResponse) obj;
        return this.hot == niDongDeAppResponse.hot && this.isFree == niDongDeAppResponse.isFree && C5964j.m2157a(this.icon, niDongDeAppResponse.icon) && this.type == niDongDeAppResponse.type && C5964j.m2157a(this.title, niDongDeAppResponse.title) && C5964j.m2157a(this.url, niDongDeAppResponse.url) && this.playRight == niDongDeAppResponse.playRight;
    }

    public final int getHot() {
        return this.hot;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getPlayRight() {
        return this.playRight;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.playRight) + outline.m3647S(this.url, outline.m3647S(this.title, outline.m3637b(this.type, outline.m3647S(this.icon, outline.m3637b(this.isFree, Integer.hashCode(this.hot) * 31, 31), 31), 31), 31), 31);
    }

    public final int isFree() {
        return this.isFree;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NiDongDeAppResponse(hot=");
        T.append(this.hot);
        T.append(", isFree=");
        T.append(this.isFree);
        T.append(", icon=");
        T.append(this.icon);
        T.append(", type=");
        T.append(this.type);
        T.append(", title=");
        T.append(this.title);
        T.append(", url=");
        T.append(this.url);
        T.append(", playRight=");
        return outline.m3658H(T, this.playRight, ')');
    }
}
