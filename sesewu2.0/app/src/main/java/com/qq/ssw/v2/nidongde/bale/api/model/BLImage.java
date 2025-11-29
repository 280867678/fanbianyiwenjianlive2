package com.qq.ssw.v2.nidongde.bale.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: BLVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLImage */
/* loaded from: classes.dex */
public final class BLImage {
    private final String url;

    public BLImage(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.url = str;
    }

    public static /* synthetic */ BLImage copy$default(BLImage bLImage, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bLImage.url;
        }
        return bLImage.copy(str);
    }

    public final String component1() {
        return this.url;
    }

    public final BLImage copy(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new BLImage(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BLImage) && C5964j.m2157a(this.url, ((BLImage) obj).url);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("BLImage(url="), this.url, ')');
    }
}
