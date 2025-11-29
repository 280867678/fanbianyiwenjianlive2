package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class PopularActressEntity {
    public final List<AllContent> allContentList;
    public final String domain;
    public final List<Featured> featuredList;

    /* loaded from: classes5.dex */
    public static final class AllContent {
        public final int contentId;
        public final String contentName;
        public final String coverImg;
        public final String headImg;
        public final String info;
        public final int mark;
        public final String selfImg;
        public final int sortNum;
        public final int type;
        public final List<Integer> videoIds;
        public final int videoNum;

        public AllContent(int i, String str, String str2, String str3, String str4, int i2, String str5, int i3, int i4, List<Integer> list, int i5) {
            C1907tw.OooO0o0(str, "contentName");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "headImg");
            C1907tw.OooO0o0(str4, "info");
            C1907tw.OooO0o0(str5, "selfImg");
            C1907tw.OooO0o0(list, "videoIds");
            this.contentId = i;
            this.contentName = str;
            this.coverImg = str2;
            this.headImg = str3;
            this.info = str4;
            this.mark = i2;
            this.selfImg = str5;
            this.sortNum = i3;
            this.type = i4;
            this.videoIds = list;
            this.videoNum = i5;
        }

        public final int component1() {
            return this.contentId;
        }

        public final List<Integer> component10() {
            return this.videoIds;
        }

        public final int component11() {
            return this.videoNum;
        }

        public final String component2() {
            return this.contentName;
        }

        public final String component3() {
            return this.coverImg;
        }

        public final String component4() {
            return this.headImg;
        }

        public final String component5() {
            return this.info;
        }

        public final int component6() {
            return this.mark;
        }

        public final String component7() {
            return this.selfImg;
        }

        public final int component8() {
            return this.sortNum;
        }

        public final int component9() {
            return this.type;
        }

        public final AllContent copy(int i, String str, String str2, String str3, String str4, int i2, String str5, int i3, int i4, List<Integer> list, int i5) {
            C1907tw.OooO0o0(str, "contentName");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "headImg");
            C1907tw.OooO0o0(str4, "info");
            C1907tw.OooO0o0(str5, "selfImg");
            C1907tw.OooO0o0(list, "videoIds");
            return new AllContent(i, str, str2, str3, str4, i2, str5, i3, i4, list, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AllContent)) {
                return false;
            }
            AllContent allContent = (AllContent) obj;
            return this.contentId == allContent.contentId && C1907tw.OooO00o(this.contentName, allContent.contentName) && C1907tw.OooO00o(this.coverImg, allContent.coverImg) && C1907tw.OooO00o(this.headImg, allContent.headImg) && C1907tw.OooO00o(this.info, allContent.info) && this.mark == allContent.mark && C1907tw.OooO00o(this.selfImg, allContent.selfImg) && this.sortNum == allContent.sortNum && this.type == allContent.type && C1907tw.OooO00o(this.videoIds, allContent.videoIds) && this.videoNum == allContent.videoNum;
        }

        public final int getContentId() {
            return this.contentId;
        }

        public final String getContentName() {
            return this.contentName;
        }

        public final String getCoverImg() {
            return this.coverImg;
        }

        public final String getHeadImg() {
            return this.headImg;
        }

        public final String getInfo() {
            return this.info;
        }

        public final int getMark() {
            return this.mark;
        }

        public final String getSelfImg() {
            return this.selfImg;
        }

        public final int getSortNum() {
            return this.sortNum;
        }

        public final int getType() {
            return this.type;
        }

        public final List<Integer> getVideoIds() {
            return this.videoIds;
        }

        public final int getVideoNum() {
            return this.videoNum;
        }

        public int hashCode() {
            int i = this.contentId * 31;
            String str = this.contentName;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.coverImg;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.headImg;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.info;
            int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.mark) * 31;
            String str5 = this.selfImg;
            int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.sortNum) * 31) + this.type) * 31;
            List<Integer> list = this.videoIds;
            if (list != null) {
                i2 = list.hashCode();
            }
            return ((hashCode5 + i2) * 31) + this.videoNum;
        }

        public String toString() {
            return "AllContent(contentId=" + this.contentId + ", contentName=" + this.contentName + ", coverImg=" + this.coverImg + ", headImg=" + this.headImg + ", info=" + this.info + ", mark=" + this.mark + ", selfImg=" + this.selfImg + ", sortNum=" + this.sortNum + ", type=" + this.type + ", videoIds=" + this.videoIds + ", videoNum=" + this.videoNum + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Featured {
        public final int contentId;
        public final String contentName;
        public final String coverImg;
        public final String headImg;
        public final String info;
        public final int mark;
        public final String selfImg;
        public final int sortNum;
        public final int type;
        public final List<Integer> videoIds;
        public final List<CoverTitleEntity> videoList;
        public final int videoNum;

        public Featured(int i, String str, String str2, String str3, String str4, int i2, String str5, int i3, int i4, List<Integer> list, List<CoverTitleEntity> list2, int i5) {
            C1907tw.OooO0o0(str, "contentName");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "headImg");
            C1907tw.OooO0o0(str4, "info");
            C1907tw.OooO0o0(str5, "selfImg");
            C1907tw.OooO0o0(list, "videoIds");
            C1907tw.OooO0o0(list2, "videoList");
            this.contentId = i;
            this.contentName = str;
            this.coverImg = str2;
            this.headImg = str3;
            this.info = str4;
            this.mark = i2;
            this.selfImg = str5;
            this.sortNum = i3;
            this.type = i4;
            this.videoIds = list;
            this.videoList = list2;
            this.videoNum = i5;
        }

        public final int component1() {
            return this.contentId;
        }

        public final List<Integer> component10() {
            return this.videoIds;
        }

        public final List<CoverTitleEntity> component11() {
            return this.videoList;
        }

        public final int component12() {
            return this.videoNum;
        }

        public final String component2() {
            return this.contentName;
        }

        public final String component3() {
            return this.coverImg;
        }

        public final String component4() {
            return this.headImg;
        }

        public final String component5() {
            return this.info;
        }

        public final int component6() {
            return this.mark;
        }

        public final String component7() {
            return this.selfImg;
        }

        public final int component8() {
            return this.sortNum;
        }

        public final int component9() {
            return this.type;
        }

        public final Featured copy(int i, String str, String str2, String str3, String str4, int i2, String str5, int i3, int i4, List<Integer> list, List<CoverTitleEntity> list2, int i5) {
            C1907tw.OooO0o0(str, "contentName");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "headImg");
            C1907tw.OooO0o0(str4, "info");
            C1907tw.OooO0o0(str5, "selfImg");
            C1907tw.OooO0o0(list, "videoIds");
            C1907tw.OooO0o0(list2, "videoList");
            return new Featured(i, str, str2, str3, str4, i2, str5, i3, i4, list, list2, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Featured)) {
                return false;
            }
            Featured featured = (Featured) obj;
            return this.contentId == featured.contentId && C1907tw.OooO00o(this.contentName, featured.contentName) && C1907tw.OooO00o(this.coverImg, featured.coverImg) && C1907tw.OooO00o(this.headImg, featured.headImg) && C1907tw.OooO00o(this.info, featured.info) && this.mark == featured.mark && C1907tw.OooO00o(this.selfImg, featured.selfImg) && this.sortNum == featured.sortNum && this.type == featured.type && C1907tw.OooO00o(this.videoIds, featured.videoIds) && C1907tw.OooO00o(this.videoList, featured.videoList) && this.videoNum == featured.videoNum;
        }

        public final int getContentId() {
            return this.contentId;
        }

        public final String getContentName() {
            return this.contentName;
        }

        public final String getCoverImg() {
            return this.coverImg;
        }

        public final String getHeadImg() {
            return this.headImg;
        }

        public final String getInfo() {
            return this.info;
        }

        public final int getMark() {
            return this.mark;
        }

        public final String getSelfImg() {
            return this.selfImg;
        }

        public final int getSortNum() {
            return this.sortNum;
        }

        public final int getType() {
            return this.type;
        }

        public final List<Integer> getVideoIds() {
            return this.videoIds;
        }

        public final List<CoverTitleEntity> getVideoList() {
            return this.videoList;
        }

        public final int getVideoNum() {
            return this.videoNum;
        }

        public int hashCode() {
            int i = this.contentId * 31;
            String str = this.contentName;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.coverImg;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.headImg;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.info;
            int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.mark) * 31;
            String str5 = this.selfImg;
            int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.sortNum) * 31) + this.type) * 31;
            List<Integer> list = this.videoIds;
            int hashCode6 = (hashCode5 + (list != null ? list.hashCode() : 0)) * 31;
            List<CoverTitleEntity> list2 = this.videoList;
            if (list2 != null) {
                i2 = list2.hashCode();
            }
            return ((hashCode6 + i2) * 31) + this.videoNum;
        }

        public String toString() {
            return "Featured(contentId=" + this.contentId + ", contentName=" + this.contentName + ", coverImg=" + this.coverImg + ", headImg=" + this.headImg + ", info=" + this.info + ", mark=" + this.mark + ", selfImg=" + this.selfImg + ", sortNum=" + this.sortNum + ", type=" + this.type + ", videoIds=" + this.videoIds + ", videoList=" + this.videoList + ", videoNum=" + this.videoNum + ")";
        }
    }

    public PopularActressEntity(List<AllContent> list, String str, List<Featured> list2) {
        C1907tw.OooO0o0(list, "allContentList");
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list2, "featuredList");
        this.allContentList = list;
        this.domain = str;
        this.featuredList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PopularActressEntity copy$default(PopularActressEntity popularActressEntity, List list, String str, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = popularActressEntity.allContentList;
        }
        if ((i & 2) != 0) {
            str = popularActressEntity.domain;
        }
        if ((i & 4) != 0) {
            list2 = popularActressEntity.featuredList;
        }
        return popularActressEntity.copy(list, str, list2);
    }

    public final List<AllContent> component1() {
        return this.allContentList;
    }

    public final String component2() {
        return this.domain;
    }

    public final List<Featured> component3() {
        return this.featuredList;
    }

    public final PopularActressEntity copy(List<AllContent> list, String str, List<Featured> list2) {
        C1907tw.OooO0o0(list, "allContentList");
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list2, "featuredList");
        return new PopularActressEntity(list, str, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopularActressEntity)) {
            return false;
        }
        PopularActressEntity popularActressEntity = (PopularActressEntity) obj;
        return C1907tw.OooO00o(this.allContentList, popularActressEntity.allContentList) && C1907tw.OooO00o(this.domain, popularActressEntity.domain) && C1907tw.OooO00o(this.featuredList, popularActressEntity.featuredList);
    }

    public final List<AllContent> getAllContentList() {
        return this.allContentList;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<Featured> getFeaturedList() {
        return this.featuredList;
    }

    public int hashCode() {
        List<AllContent> list = this.allContentList;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<Featured> list2 = this.featuredList;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "PopularActressEntity(allContentList=" + this.allContentList + ", domain=" + this.domain + ", featuredList=" + this.featuredList + ")";
    }
}
