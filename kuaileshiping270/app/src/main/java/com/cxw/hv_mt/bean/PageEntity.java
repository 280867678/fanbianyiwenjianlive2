package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class PageEntity {
    public final List<Data> data;
    public final String domain;
    public final List<Data> list;
    public final int total;

    /* loaded from: classes5.dex */
    public static final class Data {
        public final int contentId;
        public final String contentName;
        public final List<String> coverImg;
        public final String headImg;

        /* renamed from: id */
        public final String f826id;
        public final String info;
        public final List<CoverTitleEntity> slideVideoList;
        public final int stationId;
        public final String stationName;
        public final int tagsId;
        public final String tagsTitle;
        public final String title;
        public final int videoId;
        public final List<CoverTitleEntity> videoList;
        public final String videoUrl;

        public Data(List<String> list, String str, int i, String str2, int i2, String str3, String str4, List<CoverTitleEntity> list2, String str5, String str6, int i3, String str7, int i4, String str8, List<CoverTitleEntity> list3) {
            C1907tw.OooO0o0(list, "coverImg");
            C1907tw.OooO0o0(str, "title");
            C1907tw.OooO0o0(str2, "videoUrl");
            C1907tw.OooO0o0(str3, "contentName");
            C1907tw.OooO0o0(str4, "headImg");
            C1907tw.OooO0o0(list2, "videoList");
            C1907tw.OooO0o0(str5, "info");
            C1907tw.OooO0o0(str6, "id");
            C1907tw.OooO0o0(str7, "tagsTitle");
            C1907tw.OooO0o0(str8, "stationName");
            this.coverImg = list;
            this.title = str;
            this.videoId = i;
            this.videoUrl = str2;
            this.contentId = i2;
            this.contentName = str3;
            this.headImg = str4;
            this.videoList = list2;
            this.info = str5;
            this.f826id = str6;
            this.tagsId = i3;
            this.tagsTitle = str7;
            this.stationId = i4;
            this.stationName = str8;
            this.slideVideoList = list3;
        }

        public final List<String> component1() {
            return this.coverImg;
        }

        public final String component10() {
            return this.f826id;
        }

        public final int component11() {
            return this.tagsId;
        }

        public final String component12() {
            return this.tagsTitle;
        }

        public final int component13() {
            return this.stationId;
        }

        public final String component14() {
            return this.stationName;
        }

        public final List<CoverTitleEntity> component15() {
            return this.slideVideoList;
        }

        public final String component2() {
            return this.title;
        }

        public final int component3() {
            return this.videoId;
        }

        public final String component4() {
            return this.videoUrl;
        }

        public final int component5() {
            return this.contentId;
        }

        public final String component6() {
            return this.contentName;
        }

        public final String component7() {
            return this.headImg;
        }

        public final List<CoverTitleEntity> component8() {
            return this.videoList;
        }

        public final String component9() {
            return this.info;
        }

        public final Data copy(List<String> list, String str, int i, String str2, int i2, String str3, String str4, List<CoverTitleEntity> list2, String str5, String str6, int i3, String str7, int i4, String str8, List<CoverTitleEntity> list3) {
            C1907tw.OooO0o0(list, "coverImg");
            C1907tw.OooO0o0(str, "title");
            C1907tw.OooO0o0(str2, "videoUrl");
            C1907tw.OooO0o0(str3, "contentName");
            C1907tw.OooO0o0(str4, "headImg");
            C1907tw.OooO0o0(list2, "videoList");
            C1907tw.OooO0o0(str5, "info");
            C1907tw.OooO0o0(str6, "id");
            C1907tw.OooO0o0(str7, "tagsTitle");
            C1907tw.OooO0o0(str8, "stationName");
            return new Data(list, str, i, str2, i2, str3, str4, list2, str5, str6, i3, str7, i4, str8, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.coverImg, data.coverImg) && C1907tw.OooO00o(this.title, data.title) && this.videoId == data.videoId && C1907tw.OooO00o(this.videoUrl, data.videoUrl) && this.contentId == data.contentId && C1907tw.OooO00o(this.contentName, data.contentName) && C1907tw.OooO00o(this.headImg, data.headImg) && C1907tw.OooO00o(this.videoList, data.videoList) && C1907tw.OooO00o(this.info, data.info) && C1907tw.OooO00o(this.f826id, data.f826id) && this.tagsId == data.tagsId && C1907tw.OooO00o(this.tagsTitle, data.tagsTitle) && this.stationId == data.stationId && C1907tw.OooO00o(this.stationName, data.stationName) && C1907tw.OooO00o(this.slideVideoList, data.slideVideoList);
        }

        public final int getContentId() {
            return this.contentId;
        }

        public final String getContentName() {
            return this.contentName;
        }

        public final List<String> getCoverImg() {
            return this.coverImg;
        }

        public final String getHeadImg() {
            return this.headImg;
        }

        public final String getId() {
            return this.f826id;
        }

        public final String getInfo() {
            return this.info;
        }

        public final List<CoverTitleEntity> getSlideVideoList() {
            return this.slideVideoList;
        }

        public final int getStationId() {
            return this.stationId;
        }

        public final String getStationName() {
            return this.stationName;
        }

        public final int getTagsId() {
            return this.tagsId;
        }

        public final String getTagsTitle() {
            return this.tagsTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getVideoId() {
            return this.videoId;
        }

        public final List<CoverTitleEntity> getVideoList() {
            return this.videoList;
        }

        public final String getVideoUrl() {
            return this.videoUrl;
        }

        public int hashCode() {
            List<String> list = this.coverImg;
            int i = 0;
            int hashCode = (list != null ? list.hashCode() : 0) * 31;
            String str = this.title;
            int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.videoId) * 31;
            String str2 = this.videoUrl;
            int hashCode3 = (((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.contentId) * 31;
            String str3 = this.contentName;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.headImg;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            List<CoverTitleEntity> list2 = this.videoList;
            int hashCode6 = (hashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
            String str5 = this.info;
            int hashCode7 = (hashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.f826id;
            int hashCode8 = (((hashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.tagsId) * 31;
            String str7 = this.tagsTitle;
            int hashCode9 = (((hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.stationId) * 31;
            String str8 = this.stationName;
            int hashCode10 = (hashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
            List<CoverTitleEntity> list3 = this.slideVideoList;
            if (list3 != null) {
                i = list3.hashCode();
            }
            return hashCode10 + i;
        }

        public String toString() {
            return "Data(coverImg=" + this.coverImg + ", title=" + this.title + ", videoId=" + this.videoId + ", videoUrl=" + this.videoUrl + ", contentId=" + this.contentId + ", contentName=" + this.contentName + ", headImg=" + this.headImg + ", videoList=" + this.videoList + ", info=" + this.info + ", id=" + this.f826id + ", tagsId=" + this.tagsId + ", tagsTitle=" + this.tagsTitle + ", stationId=" + this.stationId + ", stationName=" + this.stationName + ", slideVideoList=" + this.slideVideoList + ")";
        }
    }

    public PageEntity(List<Data> list, List<Data> list2, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(list2, "list");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.list = list2;
        this.domain = str;
        this.total = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageEntity copy$default(PageEntity pageEntity, List list, List list2, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = pageEntity.data;
        }
        if ((i2 & 2) != 0) {
            list2 = pageEntity.list;
        }
        if ((i2 & 4) != 0) {
            str = pageEntity.domain;
        }
        if ((i2 & 8) != 0) {
            i = pageEntity.total;
        }
        return pageEntity.copy(list, list2, str, i);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final List<Data> component2() {
        return this.list;
    }

    public final String component3() {
        return this.domain;
    }

    public final int component4() {
        return this.total;
    }

    public final PageEntity copy(List<Data> list, List<Data> list2, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(list2, "list");
        C1907tw.OooO0o0(str, "domain");
        return new PageEntity(list, list2, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageEntity)) {
            return false;
        }
        PageEntity pageEntity = (PageEntity) obj;
        return C1907tw.OooO00o(this.data, pageEntity.data) && C1907tw.OooO00o(this.list, pageEntity.list) && C1907tw.OooO00o(this.domain, pageEntity.domain) && this.total == pageEntity.total;
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<Data> getList() {
        return this.list;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<Data> list2 = this.list;
        int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode2 + i) * 31) + this.total;
    }

    public String toString() {
        return "PageEntity(data=" + this.data + ", list=" + this.list + ", domain=" + this.domain + ", total=" + this.total + ")";
    }
}
