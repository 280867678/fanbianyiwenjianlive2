package com.hex.entity;

import com.google.gson.annotations.SerializedName;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;

/* loaded from: classes2.dex */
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
    @SerializedName(NiDongDeListActivity.TITLE)
    public String title;
    @SerializedName("type")
    public int type;
    @SerializedName("url")
    public String url;
    public String icon = "";
    public String channel = "";

    public String toString() {
        return "AppItems{type=" + this.type + ", title='" + this.title + "', jxUrl='" + this.jxUrl + "', url='" + this.url + "', enabled=" + this.enabled + ", position=" + this.position + ", hot=" + this.hot + ", isfree=" + this.isfree + ", icon='" + this.icon + "'}";
    }

    public int compareTo(AppItems appItems) {
        return appItems.position - this.position;
    }
}
