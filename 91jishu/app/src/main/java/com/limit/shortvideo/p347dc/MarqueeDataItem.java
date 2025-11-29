package com.limit.shortvideo.p347dc;

import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.shortvideo.dc.MarqueeDataItem */
/* loaded from: classes.dex */
public final class MarqueeDataItem {

    /* renamed from: id */
    private final String f24625id;
    private final String msg;
    private final int time;
    private final String type;
    private final String url;

    public MarqueeDataItem(String str, String str2, String str3, String str4, int i) {
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str2, "msg");
        C7261l.m1863e(str3, "type");
        C7261l.m1863e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f24625id = str;
        this.msg = str2;
        this.type = str3;
        this.url = str4;
        this.time = i;
    }

    public /* synthetic */ MarqueeDataItem(String str, String str2, String str3, String str4, int i, int i2, C7256g c7256g) {
        this(str, (i2 & 2) != 0 ? "" : str2, str3, (i2 & 8) != 0 ? "" : str4, i);
    }

    public static /* synthetic */ MarqueeDataItem copy$default(MarqueeDataItem marqueeDataItem, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = marqueeDataItem.f24625id;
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
        return this.f24625id;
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
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str2, "msg");
        C7261l.m1863e(str3, "type");
        C7261l.m1863e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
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
        return C7261l.m1867a(this.f24625id, marqueeDataItem.f24625id) && C7261l.m1867a(this.msg, marqueeDataItem.msg) && C7261l.m1867a(this.type, marqueeDataItem.type) && C7261l.m1867a(this.url, marqueeDataItem.url) && this.time == marqueeDataItem.time;
    }

    public final String getId() {
        return this.f24625id;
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
        return (((((((this.f24625id.hashCode() * 31) + this.msg.hashCode()) * 31) + this.type.hashCode()) * 31) + this.url.hashCode()) * 31) + this.time;
    }

    public String toString() {
        return "MarqueeDataItem(id=" + this.f24625id + ", msg=" + this.msg + ", type=" + this.type + ", url=" + this.url + ", time=" + this.time + ')';
    }
}
