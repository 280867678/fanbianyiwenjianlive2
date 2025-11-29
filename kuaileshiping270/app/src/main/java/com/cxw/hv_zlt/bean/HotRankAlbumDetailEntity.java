package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class HotRankAlbumDetailEntity {
    public final AlbumInfo albumInfo;
    public final int hasNextPage;
    public final int is_vip;
    public final List<Subjectlist> subjectlist;

    /* loaded from: classes6.dex */
    public static final class AlbumInfo {
        public final int add_time;
        public final String desc;

        /* renamed from: id */
        public final int f1098id;
        public final int status;
        public final String thumb;
        public final String title;
        public final String update_time;
        public final String webp_thumb;

        public AlbumInfo(int i, String str, int i2, int i3, String str2, String str3, String str4, String str5) {
            C1907tw.OooO0o0(str, "desc");
            C1907tw.OooO0o0(str2, "thumb");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "update_time");
            C1907tw.OooO0o0(str5, "webp_thumb");
            this.add_time = i;
            this.desc = str;
            this.f1098id = i2;
            this.status = i3;
            this.thumb = str2;
            this.title = str3;
            this.update_time = str4;
            this.webp_thumb = str5;
        }

        public final int component1() {
            return this.add_time;
        }

        public final String component2() {
            return this.desc;
        }

        public final int component3() {
            return this.f1098id;
        }

        public final int component4() {
            return this.status;
        }

        public final String component5() {
            return this.thumb;
        }

        public final String component6() {
            return this.title;
        }

        public final String component7() {
            return this.update_time;
        }

        public final String component8() {
            return this.webp_thumb;
        }

        public final AlbumInfo copy(int i, String str, int i2, int i3, String str2, String str3, String str4, String str5) {
            C1907tw.OooO0o0(str, "desc");
            C1907tw.OooO0o0(str2, "thumb");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "update_time");
            C1907tw.OooO0o0(str5, "webp_thumb");
            return new AlbumInfo(i, str, i2, i3, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AlbumInfo)) {
                return false;
            }
            AlbumInfo albumInfo = (AlbumInfo) obj;
            return this.add_time == albumInfo.add_time && C1907tw.OooO00o(this.desc, albumInfo.desc) && this.f1098id == albumInfo.f1098id && this.status == albumInfo.status && C1907tw.OooO00o(this.thumb, albumInfo.thumb) && C1907tw.OooO00o(this.title, albumInfo.title) && C1907tw.OooO00o(this.update_time, albumInfo.update_time) && C1907tw.OooO00o(this.webp_thumb, albumInfo.webp_thumb);
        }

        public final int getAdd_time() {
            return this.add_time;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final int getId() {
            return this.f1098id;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getThumb() {
            return this.thumb;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUpdate_time() {
            return this.update_time;
        }

        public final String getWebp_thumb() {
            return this.webp_thumb;
        }

        public int hashCode() {
            int i = this.add_time * 31;
            String str = this.desc;
            int i2 = 0;
            int hashCode = (((((i + (str != null ? str.hashCode() : 0)) * 31) + this.f1098id) * 31) + this.status) * 31;
            String str2 = this.thumb;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.update_time;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.webp_thumb;
            if (str5 != null) {
                i2 = str5.hashCode();
            }
            return hashCode4 + i2;
        }

        public String toString() {
            return "AlbumInfo(add_time=" + this.add_time + ", desc=" + this.desc + ", id=" + this.f1098id + ", status=" + this.status + ", thumb=" + this.thumb + ", title=" + this.title + ", update_time=" + this.update_time + ", webp_thumb=" + this.webp_thumb + ")";
        }
    }

    /* loaded from: classes6.dex */
    public static final class Subjectlist {

        /* renamed from: id */
        public final int f1099id;
        public final String title;
        public final List<Vod> videolist;

        public Subjectlist(int i, String str, List<Vod> list) {
            C1907tw.OooO0o0(str, "title");
            C1907tw.OooO0o0(list, "videolist");
            this.f1099id = i;
            this.title = str;
            this.videolist = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Subjectlist copy$default(Subjectlist subjectlist, int i, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = subjectlist.f1099id;
            }
            if ((i2 & 2) != 0) {
                str = subjectlist.title;
            }
            if ((i2 & 4) != 0) {
                list = subjectlist.videolist;
            }
            return subjectlist.copy(i, str, list);
        }

        public final int component1() {
            return this.f1099id;
        }

        public final String component2() {
            return this.title;
        }

        public final List<Vod> component3() {
            return this.videolist;
        }

        public final Subjectlist copy(int i, String str, List<Vod> list) {
            C1907tw.OooO0o0(str, "title");
            C1907tw.OooO0o0(list, "videolist");
            return new Subjectlist(i, str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Subjectlist)) {
                return false;
            }
            Subjectlist subjectlist = (Subjectlist) obj;
            return this.f1099id == subjectlist.f1099id && C1907tw.OooO00o(this.title, subjectlist.title) && C1907tw.OooO00o(this.videolist, subjectlist.videolist);
        }

        public final int getId() {
            return this.f1099id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final List<Vod> getVideolist() {
            return this.videolist;
        }

        public int hashCode() {
            int i = this.f1099id * 31;
            String str = this.title;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            List<Vod> list = this.videolist;
            if (list != null) {
                i2 = list.hashCode();
            }
            return hashCode + i2;
        }

        public String toString() {
            return "Subjectlist(id=" + this.f1099id + ", title=" + this.title + ", videolist=" + this.videolist + ")";
        }
    }

    public HotRankAlbumDetailEntity(AlbumInfo albumInfo, int i, int i2, List<Subjectlist> list) {
        C1907tw.OooO0o0(albumInfo, "albumInfo");
        C1907tw.OooO0o0(list, "subjectlist");
        this.albumInfo = albumInfo;
        this.hasNextPage = i;
        this.is_vip = i2;
        this.subjectlist = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HotRankAlbumDetailEntity copy$default(HotRankAlbumDetailEntity hotRankAlbumDetailEntity, AlbumInfo albumInfo, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            albumInfo = hotRankAlbumDetailEntity.albumInfo;
        }
        if ((i3 & 2) != 0) {
            i = hotRankAlbumDetailEntity.hasNextPage;
        }
        if ((i3 & 4) != 0) {
            i2 = hotRankAlbumDetailEntity.is_vip;
        }
        if ((i3 & 8) != 0) {
            list = hotRankAlbumDetailEntity.subjectlist;
        }
        return hotRankAlbumDetailEntity.copy(albumInfo, i, i2, list);
    }

    public final AlbumInfo component1() {
        return this.albumInfo;
    }

    public final int component2() {
        return this.hasNextPage;
    }

    public final int component3() {
        return this.is_vip;
    }

    public final List<Subjectlist> component4() {
        return this.subjectlist;
    }

    public final HotRankAlbumDetailEntity copy(AlbumInfo albumInfo, int i, int i2, List<Subjectlist> list) {
        C1907tw.OooO0o0(albumInfo, "albumInfo");
        C1907tw.OooO0o0(list, "subjectlist");
        return new HotRankAlbumDetailEntity(albumInfo, i, i2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotRankAlbumDetailEntity)) {
            return false;
        }
        HotRankAlbumDetailEntity hotRankAlbumDetailEntity = (HotRankAlbumDetailEntity) obj;
        return C1907tw.OooO00o(this.albumInfo, hotRankAlbumDetailEntity.albumInfo) && this.hasNextPage == hotRankAlbumDetailEntity.hasNextPage && this.is_vip == hotRankAlbumDetailEntity.is_vip && C1907tw.OooO00o(this.subjectlist, hotRankAlbumDetailEntity.subjectlist);
    }

    public final AlbumInfo getAlbumInfo() {
        return this.albumInfo;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<Subjectlist> getSubjectlist() {
        return this.subjectlist;
    }

    public int hashCode() {
        AlbumInfo albumInfo = this.albumInfo;
        int i = 0;
        int hashCode = (((((albumInfo != null ? albumInfo.hashCode() : 0) * 31) + this.hasNextPage) * 31) + this.is_vip) * 31;
        List<Subjectlist> list = this.subjectlist;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    public String toString() {
        return "HotRankAlbumDetailEntity(albumInfo=" + this.albumInfo + ", hasNextPage=" + this.hasNextPage + ", is_vip=" + this.is_vip + ", subjectlist=" + this.subjectlist + ")";
    }
}
