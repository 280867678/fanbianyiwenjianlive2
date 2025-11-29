package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class Item6 {
    public final List<List<Video>> videos;

    /* JADX WARN: Multi-variable type inference failed */
    public Item6(List<? extends List<Video>> list) {
        C1907tw.OooO0o0(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Item6 copy$default(Item6 item6, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = item6.videos;
        }
        return item6.copy(list);
    }

    public final List<List<Video>> component1() {
        return this.videos;
    }

    public final Item6 copy(List<? extends List<Video>> list) {
        C1907tw.OooO0o0(list, "videos");
        return new Item6(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Item6) && C1907tw.OooO00o(this.videos, ((Item6) obj).videos);
        }
        return true;
    }

    public final List<List<Video>> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        List<List<Video>> list = this.videos;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "Item6(videos=" + this.videos + ")";
    }
}
