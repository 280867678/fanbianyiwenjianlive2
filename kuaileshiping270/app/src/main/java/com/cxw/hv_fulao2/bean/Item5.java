package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class Item5 {
    public final List<Video> videos;

    public Item5(List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Item5 copy$default(Item5 item5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = item5.videos;
        }
        return item5.copy(list);
    }

    public final List<Video> component1() {
        return this.videos;
    }

    public final Item5 copy(List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        return new Item5(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Item5) && C1907tw.OooO00o(this.videos, ((Item5) obj).videos);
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
        return "Item5(videos=" + this.videos + ")";
    }
}
