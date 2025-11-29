package com.limit.cache.bean;

import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class AdMsgEvent {

    /* renamed from: id */
    private final String f23076id;
    private final String msg;
    private final String url;

    public AdMsgEvent(String str, String str2, String str3) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "msg");
        C7603l.m1980e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f23076id = str;
        this.msg = str2;
        this.url = str3;
    }

    public static /* synthetic */ AdMsgEvent copy$default(AdMsgEvent adMsgEvent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adMsgEvent.f23076id;
        }
        if ((i & 2) != 0) {
            str2 = adMsgEvent.msg;
        }
        if ((i & 4) != 0) {
            str3 = adMsgEvent.url;
        }
        return adMsgEvent.copy(str, str2, str3);
    }

    public final String component1() {
        return this.f23076id;
    }

    public final String component2() {
        return this.msg;
    }

    public final String component3() {
        return this.url;
    }

    public final AdMsgEvent copy(String str, String str2, String str3) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "msg");
        C7603l.m1980e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new AdMsgEvent(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdMsgEvent)) {
            return false;
        }
        AdMsgEvent adMsgEvent = (AdMsgEvent) obj;
        return C7603l.m1984a(this.f23076id, adMsgEvent.f23076id) && C7603l.m1984a(this.msg, adMsgEvent.msg) && C7603l.m1984a(this.url, adMsgEvent.url);
    }

    public final String getId() {
        return this.f23076id;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.f23076id.hashCode() * 31) + this.msg.hashCode()) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "AdMsgEvent(id=" + this.f23076id + ", msg=" + this.msg + ", url=" + this.url + ')';
    }
}
