package com.cxw.hv_xrk.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class PlayVideoEntity {
    public final Coverbase64 coverbase64;
    public final String created_at;

    /* renamed from: id */
    public final int f996id;
    public final String introduction;
    public final int is_like;
    public final List<Labl> labls;
    public final int pageviews;
    public final String playtimes;
    public final int sort_id;
    public final String title;
    public final String updated_at;
    public final String uuid;
    public final String videopath;

    /* loaded from: classes5.dex */
    public static final class Coverbase64 {
        public final String type;
        public final String url;

        public Coverbase64(String str, String str2) {
            C1907tw.OooO0o0(str, "type");
            C1907tw.OooO0o0(str2, "url");
            this.type = str;
            this.url = str2;
        }

        public static /* synthetic */ Coverbase64 copy$default(Coverbase64 coverbase64, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = coverbase64.type;
            }
            if ((i & 2) != 0) {
                str2 = coverbase64.url;
            }
            return coverbase64.copy(str, str2);
        }

        public final String component1() {
            return this.type;
        }

        public final String component2() {
            return this.url;
        }

        public final Coverbase64 copy(String str, String str2) {
            C1907tw.OooO0o0(str, "type");
            C1907tw.OooO0o0(str2, "url");
            return new Coverbase64(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Coverbase64)) {
                return false;
            }
            Coverbase64 coverbase64 = (Coverbase64) obj;
            return C1907tw.OooO00o(this.type, coverbase64.type) && C1907tw.OooO00o(this.url, coverbase64.url);
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.type;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.url;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Coverbase64(type=" + this.type + ", url=" + this.url + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Labl {

        /* renamed from: id */
        public final int f997id;
        public final String name;

        public Labl(int i, String str) {
            C1907tw.OooO0o0(str, "name");
            this.f997id = i;
            this.name = str;
        }

        public static /* synthetic */ Labl copy$default(Labl labl, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = labl.f997id;
            }
            if ((i2 & 2) != 0) {
                str = labl.name;
            }
            return labl.copy(i, str);
        }

        public final int component1() {
            return this.f997id;
        }

        public final String component2() {
            return this.name;
        }

        public final Labl copy(int i, String str) {
            C1907tw.OooO0o0(str, "name");
            return new Labl(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Labl)) {
                return false;
            }
            Labl labl = (Labl) obj;
            return this.f997id == labl.f997id && C1907tw.OooO00o(this.name, labl.name);
        }

        public final int getId() {
            return this.f997id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            int i = this.f997id * 31;
            String str = this.name;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Labl(id=" + this.f997id + ", name=" + this.name + ")";
        }
    }

    public PlayVideoEntity(Coverbase64 coverbase64, String str, int i, String str2, int i2, List<Labl> list, int i3, String str3, int i4, String str4, String str5, String str6, String str7) {
        C1907tw.OooO0o0(coverbase64, "coverbase64");
        C1907tw.OooO0o0(str, "created_at");
        C1907tw.OooO0o0(str2, "introduction");
        C1907tw.OooO0o0(list, "labls");
        C1907tw.OooO0o0(str3, "playtimes");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "updated_at");
        C1907tw.OooO0o0(str6, "uuid");
        C1907tw.OooO0o0(str7, "videopath");
        this.coverbase64 = coverbase64;
        this.created_at = str;
        this.f996id = i;
        this.introduction = str2;
        this.is_like = i2;
        this.labls = list;
        this.pageviews = i3;
        this.playtimes = str3;
        this.sort_id = i4;
        this.title = str4;
        this.updated_at = str5;
        this.uuid = str6;
        this.videopath = str7;
    }

    public final Coverbase64 component1() {
        return this.coverbase64;
    }

    public final String component10() {
        return this.title;
    }

    public final String component11() {
        return this.updated_at;
    }

    public final String component12() {
        return this.uuid;
    }

    public final String component13() {
        return this.videopath;
    }

    public final String component2() {
        return this.created_at;
    }

    public final int component3() {
        return this.f996id;
    }

    public final String component4() {
        return this.introduction;
    }

    public final int component5() {
        return this.is_like;
    }

    public final List<Labl> component6() {
        return this.labls;
    }

    public final int component7() {
        return this.pageviews;
    }

    public final String component8() {
        return this.playtimes;
    }

    public final int component9() {
        return this.sort_id;
    }

    public final PlayVideoEntity copy(Coverbase64 coverbase64, String str, int i, String str2, int i2, List<Labl> list, int i3, String str3, int i4, String str4, String str5, String str6, String str7) {
        C1907tw.OooO0o0(coverbase64, "coverbase64");
        C1907tw.OooO0o0(str, "created_at");
        C1907tw.OooO0o0(str2, "introduction");
        C1907tw.OooO0o0(list, "labls");
        C1907tw.OooO0o0(str3, "playtimes");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "updated_at");
        C1907tw.OooO0o0(str6, "uuid");
        C1907tw.OooO0o0(str7, "videopath");
        return new PlayVideoEntity(coverbase64, str, i, str2, i2, list, i3, str3, i4, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayVideoEntity)) {
            return false;
        }
        PlayVideoEntity playVideoEntity = (PlayVideoEntity) obj;
        return C1907tw.OooO00o(this.coverbase64, playVideoEntity.coverbase64) && C1907tw.OooO00o(this.created_at, playVideoEntity.created_at) && this.f996id == playVideoEntity.f996id && C1907tw.OooO00o(this.introduction, playVideoEntity.introduction) && this.is_like == playVideoEntity.is_like && C1907tw.OooO00o(this.labls, playVideoEntity.labls) && this.pageviews == playVideoEntity.pageviews && C1907tw.OooO00o(this.playtimes, playVideoEntity.playtimes) && this.sort_id == playVideoEntity.sort_id && C1907tw.OooO00o(this.title, playVideoEntity.title) && C1907tw.OooO00o(this.updated_at, playVideoEntity.updated_at) && C1907tw.OooO00o(this.uuid, playVideoEntity.uuid) && C1907tw.OooO00o(this.videopath, playVideoEntity.videopath);
    }

    public final Coverbase64 getCoverbase64() {
        return this.coverbase64;
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final int getId() {
        return this.f996id;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final List<Labl> getLabls() {
        return this.labls;
    }

    public final int getPageviews() {
        return this.pageviews;
    }

    public final String getPlaytimes() {
        return this.playtimes;
    }

    public final int getSort_id() {
        return this.sort_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final String getVideopath() {
        return this.videopath;
    }

    public int hashCode() {
        Coverbase64 coverbase64 = this.coverbase64;
        int i = 0;
        int hashCode = (coverbase64 != null ? coverbase64.hashCode() : 0) * 31;
        String str = this.created_at;
        int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f996id) * 31;
        String str2 = this.introduction;
        int hashCode3 = (((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.is_like) * 31;
        List<Labl> list = this.labls;
        int hashCode4 = (((hashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.pageviews) * 31;
        String str3 = this.playtimes;
        int hashCode5 = (((hashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.sort_id) * 31;
        String str4 = this.title;
        int hashCode6 = (hashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.updated_at;
        int hashCode7 = (hashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.uuid;
        int hashCode8 = (hashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.videopath;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return hashCode8 + i;
    }

    public final int is_like() {
        return this.is_like;
    }

    public String toString() {
        return "PlayVideoEntity(coverbase64=" + this.coverbase64 + ", created_at=" + this.created_at + ", id=" + this.f996id + ", introduction=" + this.introduction + ", is_like=" + this.is_like + ", labls=" + this.labls + ", pageviews=" + this.pageviews + ", playtimes=" + this.playtimes + ", sort_id=" + this.sort_id + ", title=" + this.title + ", updated_at=" + this.updated_at + ", uuid=" + this.uuid + ", videopath=" + this.videopath + ")";
    }
}
