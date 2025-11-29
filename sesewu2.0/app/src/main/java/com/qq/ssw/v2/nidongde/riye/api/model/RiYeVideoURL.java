package com.qq.ssw.v2.nidongde.riye.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: RiYeVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoURL */
/* loaded from: classes.dex */
public final class RiYeVideoURL {
    private final String url;

    public RiYeVideoURL(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.url = str;
    }

    public static /* synthetic */ RiYeVideoURL copy$default(RiYeVideoURL riYeVideoURL, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = riYeVideoURL.url;
        }
        return riYeVideoURL.copy(str);
    }

    public final String component1() {
        return this.url;
    }

    public final RiYeVideoURL copy(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new RiYeVideoURL(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiYeVideoURL) && C5964j.m2157a(this.url, ((RiYeVideoURL) obj).url);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("RiYeVideoURL(url="), this.url, ')');
    }
}
