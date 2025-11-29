package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class Item3 {
    public final List<Video> videos;

    public Item3(List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Item3 copy$default(Item3 item3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = item3.videos;
        }
        return item3.copy(list);
    }

    public final List<Video> component1() {
        return this.videos;
    }

    public final Item3 copy(List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        return new Item3(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Item3) && C1907tw.OooO00o(this.videos, ((Item3) obj).videos);
        }
        return true;
    }

    public final List<Video> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        List<Video> list = this.videos;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "Item3(videos=" + this.videos + ")";
    }
}
