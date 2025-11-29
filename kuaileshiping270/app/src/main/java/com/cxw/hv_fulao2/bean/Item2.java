package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class Item2 {
    public final List<Video> videos;

    public Item2(List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Item2 copy$default(Item2 item2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = item2.videos;
        }
        return item2.copy(list);
    }

    public final List<Video> component1() {
        return this.videos;
    }

    public final Item2 copy(List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        return new Item2(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Item2) && C1907tw.OooO00o(this.videos, ((Item2) obj).videos);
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
        return "Item2(videos=" + this.videos + ")";
    }
}
