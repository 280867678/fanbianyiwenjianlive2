package com.limit.shortvideo.p352dc;

import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.shortvideo.dc.MarqueeDataItem */
/* loaded from: classes.dex */
public final class MarqueeDataItem {

    /* renamed from: id */
    private final String f25383id;
    private final String msg;
    private final int time;
    private final String type;
    private final String url;

    public MarqueeDataItem(String str, String str2, String str3, String str4, int i) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "msg");
        C7603l.m1980e(str3, "type");
        C7603l.m1980e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f25383id = str;
        this.msg = str2;
        this.type = str3;
        this.url = str4;
        this.time = i;
    }

    public /* synthetic */ MarqueeDataItem(String str, String str2, String str3, String str4, int i, int i2, C7598g c7598g) {
        this(str, (i2 & 2) != 0 ? "" : str2, str3, (i2 & 8) != 0 ? "" : str4, i);
    }

    public static /* synthetic */ MarqueeDataItem copy$default(MarqueeDataItem marqueeDataItem, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = marqueeDataItem.f25383id;
        }
        if ((i2 & 2) != 0) {
            str2 = marqueeDataItem.msg;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = marqueeDataItem.type;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            str4 = marqueeDataItem.url;
        }
        String str7 = str4;
        if ((i2 & 16) != 0) {
            i = marqueeDataItem.time;
        }
        return marqueeDataItem.copy(str, str5, str6, str7, i);
    }

    public final String component1() {
        return this.f25383id;
    }

    public final String component2() {
        return this.msg;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.url;
    }

    public final int component5() {
        return this.time;
    }

    public final MarqueeDataItem copy(String str, String str2, String str3, String str4, int i) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "msg");
        C7603l.m1980e(str3, "type");
        C7603l.m1980e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new MarqueeDataItem(str, str2, str3, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarqueeDataItem)) {
            return false;
        }
        MarqueeDataItem marqueeDataItem = (MarqueeDataItem) obj;
        return C7603l.m1984a(this.f25383id, marqueeDataItem.f25383id) && C7603l.m1984a(this.msg, marqueeDataItem.msg) && C7603l.m1984a(this.type, marqueeDataItem.type) && C7603l.m1984a(this.url, marqueeDataItem.url) && this.time == marqueeDataItem.time;
    }

    public final String getId() {
        return this.f25383id;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getTime() {
        return this.time;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((this.f25383id.hashCode() * 31) + this.msg.hashCode()) * 31) + this.type.hashCode()) * 31) + this.url.hashCode()) * 31) + this.time;
    }

    public String toString() {
        return "MarqueeDataItem(id=" + this.f25383id + ", msg=" + this.msg + ", type=" + this.type + ", url=" + this.url + ", time=" + this.time + ')';
    }
}
