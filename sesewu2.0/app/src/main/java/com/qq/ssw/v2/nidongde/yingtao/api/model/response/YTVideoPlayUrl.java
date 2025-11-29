package com.qq.ssw.v2.nidongde.yingtao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: YTVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTVideoPlayUrl */
/* loaded from: classes.dex */
public final class YTVideoPlayUrl {
    private final String url;

    public YTVideoPlayUrl(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.url = str;
    }

    public static /* synthetic */ YTVideoPlayUrl copy$default(YTVideoPlayUrl yTVideoPlayUrl, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yTVideoPlayUrl.url;
        }
        return yTVideoPlayUrl.copy(str);
    }

    public final String component1() {
        return this.url;
    }

    public final YTVideoPlayUrl copy(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new YTVideoPlayUrl(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YTVideoPlayUrl) && C5964j.m2157a(this.url, ((YTVideoPlayUrl) obj).url);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("YTVideoPlayUrl(url="), this.url, ')');
    }
}
