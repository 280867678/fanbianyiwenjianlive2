package com.qq.ssw.v2.nidongde.yaojing.api.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: YJVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJPlayInfo */
/* loaded from: classes.dex */
public final class YJPlayInfo {
    private final String title;
    private final String url;
    private final int vip;

    public YJPlayInfo(String str, String str2, int i) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.title = str;
        this.url = str2;
        this.vip = i;
    }

    public static /* synthetic */ YJPlayInfo copy$default(YJPlayInfo yJPlayInfo, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = yJPlayInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = yJPlayInfo.url;
        }
        if ((i2 & 4) != 0) {
            i = yJPlayInfo.vip;
        }
        return yJPlayInfo.copy(str, str2, i);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.url;
    }

    public final int component3() {
        return this.vip;
    }

    public final YJPlayInfo copy(String str, String str2, int i) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new YJPlayInfo(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJPlayInfo)) {
            return false;
        }
        YJPlayInfo yJPlayInfo = (YJPlayInfo) obj;
        return C5964j.m2157a(this.title, yJPlayInfo.title) && C5964j.m2157a(this.url, yJPlayInfo.url) && this.vip == yJPlayInfo.vip;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getVip() {
        return this.vip;
    }

    public int hashCode() {
        return Integer.hashCode(this.vip) + outline.m3647S(this.url, this.title.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YJPlayInfo(title=");
        T.append(this.title);
        T.append(", url=");
        T.append(this.url);
        T.append(", vip=");
        return outline.m3658H(T, this.vip, ')');
    }
}
