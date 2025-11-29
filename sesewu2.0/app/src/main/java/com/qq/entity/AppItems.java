package com.qq.entity;

import tencent.p499pa.SerializedName;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.qq.entity.AppItems */
/* loaded from: classes.dex */
public class AppItems implements Comparable<AppItems> {
    @SerializedName("enabled")
    public boolean enabled;
    @SerializedName("hot")
    public boolean hot;
    @SerializedName("isfree")
    public boolean isfree;
    @SerializedName("jxUrl")
    public String jxUrl;
    @SerializedName("position")
    public int position;
    @SerializedName("title")
    public String title;
    @SerializedName("type")
    public int type;
    @SerializedName(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL)
    public String url;
    public String icon = "";
    public String channel = "";

    public String toString() {
        StringBuilder T = outline.m3646T("AppItems{type=");
        T.append(this.type);
        T.append(", title='");
        outline.m3604r0(T, this.title, '\'', ", jxUrl='");
        outline.m3604r0(T, this.jxUrl, '\'', ", url='");
        outline.m3604r0(T, this.url, '\'', ", enabled=");
        T.append(this.enabled);
        T.append(", position=");
        T.append(this.position);
        T.append(", hot=");
        T.append(this.hot);
        T.append(", isfree=");
        T.append(this.isfree);
        T.append(", icon='");
        T.append(this.icon);
        T.append('\'');
        T.append('}');
        return T.toString();
    }

    public int compareTo(AppItems appItems) {
        return appItems.position - this.position;
    }
}
