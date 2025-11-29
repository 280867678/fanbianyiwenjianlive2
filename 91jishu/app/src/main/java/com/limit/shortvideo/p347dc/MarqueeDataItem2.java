package com.limit.shortvideo.p347dc;

import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.shortvideo.dc.MarqueeDataItem2 */
/* loaded from: classes.dex */
public final class MarqueeDataItem2 {

    /* renamed from: id */
    private final String f24626id;
    private final String msg;
    private final int time;
    private final String type;
    private final String url;

    public MarqueeDataItem2(String str, String str2, String str3, String str4, int i) {
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str2, "msg");
        C7261l.m1863e(str3, "type");
        C7261l.m1863e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f24626id = str;
        this.msg = str2;
        this.type = str3;
        this.url = str4;
        this.time = i;
    }

    public /* synthetic */ MarqueeDataItem2(String str, String str2, String str3, String str4, int i, int i2, C7256g c7256g) {
        this(str, (i2 & 2) != 0 ? "" : str2, str3, (i2 & 8) != 0 ? "" : str4, i);
    }

    public static /* synthetic */ MarqueeDataItem2 copy$default(MarqueeDataItem2 marqueeDataItem2, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = marqueeDataItem2.f24626id;
        }
        if ((i2 & 2) != 0) {
            str2 = marqueeDataItem2.msg;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = marqueeDataItem2.type;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            str4 = marqueeDataItem2.url;
        }
        String str7 = str4;
        if ((i2 & 16) != 0) {
            i = marqueeDataItem2.time;
        }
        return marqueeDataItem2.copy(str, str5, str6, str7, i);
    }

    public final String component1() {
        return this.f24626id;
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

    public final MarqueeDataItem2 copy(String str, String str2, String str3, String str4, int i) {
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str2, "msg");
        C7261l.m1863e(str3, "type");
        C7261l.m1863e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new MarqueeDataItem2(str, str2, str3, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarqueeDataItem2)) {
            return false;
        }
        MarqueeDataItem2 marqueeDataItem2 = (MarqueeDataItem2) obj;
        return C7261l.m1867a(this.f24626id, marqueeDataItem2.f24626id) && C7261l.m1867a(this.msg, marqueeDataItem2.msg) && C7261l.m1867a(this.type, marqueeDataItem2.type) && C7261l.m1867a(this.url, marqueeDataItem2.url) && this.time == marqueeDataItem2.time;
    }

    public final String getId() {
        return this.f24626id;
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
        return (((((((this.f24626id.hashCode() * 31) + this.msg.hashCode()) * 31) + this.type.hashCode()) * 31) + this.url.hashCode()) * 31) + this.time;
    }

    public String toString() {
        return "MarqueeDataItem2(id=" + this.f24626id + ", msg=" + this.msg + ", type=" + this.type + ", url=" + this.url + ", time=" + this.time + ')';
    }
}
