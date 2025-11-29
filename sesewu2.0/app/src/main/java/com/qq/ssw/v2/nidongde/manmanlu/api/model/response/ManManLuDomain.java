package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: ManManLuHostsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuDomain */
/* loaded from: classes.dex */
public final class ManManLuDomain {
    private final int status;
    private final String url;

    public ManManLuDomain(String str, int i) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.url = str;
        this.status = i;
    }

    public static /* synthetic */ ManManLuDomain copy$default(ManManLuDomain manManLuDomain, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = manManLuDomain.url;
        }
        if ((i2 & 2) != 0) {
            i = manManLuDomain.status;
        }
        return manManLuDomain.copy(str, i);
    }

    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.status;
    }

    public final ManManLuDomain copy(String str, int i) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new ManManLuDomain(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuDomain)) {
            return false;
        }
        ManManLuDomain manManLuDomain = (ManManLuDomain) obj;
        return C5964j.m2157a(this.url, manManLuDomain.url) && this.status == manManLuDomain.status;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.status) + (this.url.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuDomain(url=");
        T.append(this.url);
        T.append(", status=");
        return outline.m3658H(T, this.status, ')');
    }
}
