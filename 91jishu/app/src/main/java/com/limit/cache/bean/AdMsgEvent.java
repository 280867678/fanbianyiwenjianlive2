package com.limit.cache.bean;

import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class AdMsgEvent {

    /* renamed from: id */
    private final String f22826id;
    private final String msg;
    private final String url;

    public AdMsgEvent(String str, String str2, String str3) {
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str2, "msg");
        C7261l.m1863e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f22826id = str;
        this.msg = str2;
        this.url = str3;
    }

    public static /* synthetic */ AdMsgEvent copy$default(AdMsgEvent adMsgEvent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adMsgEvent.f22826id;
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
        return this.f22826id;
    }

    public final String component2() {
        return this.msg;
    }

    public final String component3() {
        return this.url;
    }

    public final AdMsgEvent copy(String str, String str2, String str3) {
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str2, "msg");
        C7261l.m1863e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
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
        return C7261l.m1867a(this.f22826id, adMsgEvent.f22826id) && C7261l.m1867a(this.msg, adMsgEvent.msg) && C7261l.m1867a(this.url, adMsgEvent.url);
    }

    public final String getId() {
        return this.f22826id;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.f22826id.hashCode() * 31) + this.msg.hashCode()) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "AdMsgEvent(id=" + this.f22826id + ", msg=" + this.msg + ", url=" + this.url + ')';
    }
}
