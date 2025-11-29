package com.limit.cache.bean;

import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class PayResult {
    private final String url;

    public PayResult(String str) {
        C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.url = str;
    }

    public static /* synthetic */ PayResult copy$default(PayResult payResult, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payResult.url;
        }
        return payResult.copy(str);
    }

    public final String component1() {
        return this.url;
    }

    public final PayResult copy(String str) {
        C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new PayResult(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PayResult) && C7261l.m1867a(this.url, ((PayResult) obj).url);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public String toString() {
        return "PayResult(url=" + this.url + ')';
    }
}
