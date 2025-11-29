package com.cxw.hv_zlt.bean;

import com.cxw.hv_zlt.bean.HotRankEntity;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class Album {
    public final List<HotRankEntity.Album> album;

    public Album(List<HotRankEntity.Album> list) {
        C1907tw.OooO0o0(list, "album");
        this.album = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Album copy$default(Album album, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = album.album;
        }
        return album.copy(list);
    }

    public final List<HotRankEntity.Album> component1() {
        return this.album;
    }

    public final Album copy(List<HotRankEntity.Album> list) {
        C1907tw.OooO0o0(list, "album");
        return new Album(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Album) && C1907tw.OooO00o(this.album, ((Album) obj).album);
        }
        return true;
    }

    public final List<HotRankEntity.Album> getAlbum() {
        return this.album;
    }

    public int hashCode() {
        List<HotRankEntity.Album> list = this.album;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "Album(album=" + this.album + ")";
    }
}
