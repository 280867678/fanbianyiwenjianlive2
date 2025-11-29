package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class ObGameToken {
    private final String link_type;
    private final String url;

    public ObGameToken(String str, String str2) {
        C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(str2, "link_type");
        this.url = str;
        this.link_type = str2;
    }

    public static /* synthetic */ ObGameToken copy$default(ObGameToken obGameToken, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = obGameToken.url;
        }
        if ((i & 2) != 0) {
            str2 = obGameToken.link_type;
        }
        return obGameToken.copy(str, str2);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.link_type;
    }

    public final ObGameToken copy(String str, String str2) {
        C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(str2, "link_type");
        return new ObGameToken(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObGameToken)) {
            return false;
        }
        ObGameToken obGameToken = (ObGameToken) obj;
        return C7234l.m30613a(this.url, obGameToken.url) && C7234l.m30613a(this.link_type, obGameToken.link_type);
    }

    public final String getLink_type() {
        return this.link_type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.link_type.hashCode();
    }

    public String toString() {
        return "ObGameToken(url=" + this.url + ", link_type=" + this.link_type + ')';
    }
}
