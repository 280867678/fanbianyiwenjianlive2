package com.cxw.hv_khsp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class VideoEntity {
    public final List<Object> actorList;
    public final String channelId;
    public final String channelName;
    public final String competitiveFlag;
    public final String cover;
    public final String createTime;
    public final String endTime;
    public final String hotPoints;

    /* renamed from: id */
    public final String f432id;
    public final String isFlag;
    public final List<Object> lableList;
    public final String lableName;
    public final String like;
    public final String linkProductId;
    public final List<Object> pictureList;
    public final String point;
    public final String price;
    public final String productCommentNum;
    public final List<Product> productList;
    public final String screenShots;
    public final List<Object> screenShotsMap;
    public final String startTime;
    public final String times;
    public final String title;
    public final String toll;
    public final String totalPic;
    public final String type;
    public final String unlike;
    public final String url;
    public final String visits;

    /* loaded from: classes4.dex */
    public static final class Product {
        public final String productDetailId;
        public final String productUrl;
        public final String sortNum;

        public Product(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "productDetailId");
            C1907tw.OooO0o0(str2, "productUrl");
            C1907tw.OooO0o0(str3, "sortNum");
            this.productDetailId = str;
            this.productUrl = str2;
            this.sortNum = str3;
        }

        public static /* synthetic */ Product copy$default(Product product, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = product.productDetailId;
            }
            if ((i & 2) != 0) {
                str2 = product.productUrl;
            }
            if ((i & 4) != 0) {
                str3 = product.sortNum;
            }
            return product.copy(str, str2, str3);
        }

        public final String component1() {
            return this.productDetailId;
        }

        public final String component2() {
            return this.productUrl;
        }

        public final String component3() {
            return this.sortNum;
        }

        public final Product copy(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "productDetailId");
            C1907tw.OooO0o0(str2, "productUrl");
            C1907tw.OooO0o0(str3, "sortNum");
            return new Product(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Product)) {
                return false;
            }
            Product product = (Product) obj;
            return C1907tw.OooO00o(this.productDetailId, product.productDetailId) && C1907tw.OooO00o(this.productUrl, product.productUrl) && C1907tw.OooO00o(this.sortNum, product.sortNum);
        }

        public final String getProductDetailId() {
            return this.productDetailId;
        }

        public final String getProductUrl() {
            return this.productUrl;
        }

        public final String getSortNum() {
            return this.sortNum;
        }

        public int hashCode() {
            String str = this.productDetailId;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.productUrl;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.sortNum;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "Product(productDetailId=" + this.productDetailId + ", productUrl=" + this.productUrl + ", sortNum=" + this.sortNum + ")";
        }
    }

    public VideoEntity(List<? extends Object> list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<? extends Object> list2, String str10, String str11, String str12, List<? extends Object> list3, String str13, String str14, String str15, List<Product> list4, String str16, List<? extends Object> list5, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25) {
        C1907tw.OooO0o0(list, "actorList");
        C1907tw.OooO0o0(str, "channelId");
        C1907tw.OooO0o0(str2, "channelName");
        C1907tw.OooO0o0(str3, "competitiveFlag");
        C1907tw.OooO0o0(str4, "cover");
        C1907tw.OooO0o0(str5, "createTime");
        C1907tw.OooO0o0(str6, "endTime");
        C1907tw.OooO0o0(str7, "hotPoints");
        C1907tw.OooO0o0(str8, "id");
        C1907tw.OooO0o0(str9, "isFlag");
        C1907tw.OooO0o0(list2, "lableList");
        C1907tw.OooO0o0(str10, "lableName");
        C1907tw.OooO0o0(str11, "like");
        C1907tw.OooO0o0(str12, "linkProductId");
        C1907tw.OooO0o0(list3, "pictureList");
        C1907tw.OooO0o0(str13, "point");
        C1907tw.OooO0o0(str14, "price");
        C1907tw.OooO0o0(str15, "productCommentNum");
        C1907tw.OooO0o0(list4, "productList");
        C1907tw.OooO0o0(str16, "screenShots");
        C1907tw.OooO0o0(list5, "screenShotsMap");
        C1907tw.OooO0o0(str17, "startTime");
        C1907tw.OooO0o0(str18, "times");
        C1907tw.OooO0o0(str19, "title");
        C1907tw.OooO0o0(str20, "toll");
        C1907tw.OooO0o0(str21, "totalPic");
        C1907tw.OooO0o0(str22, "type");
        C1907tw.OooO0o0(str23, "unlike");
        C1907tw.OooO0o0(str24, "url");
        C1907tw.OooO0o0(str25, "visits");
        this.actorList = list;
        this.channelId = str;
        this.channelName = str2;
        this.competitiveFlag = str3;
        this.cover = str4;
        this.createTime = str5;
        this.endTime = str6;
        this.hotPoints = str7;
        this.f432id = str8;
        this.isFlag = str9;
        this.lableList = list2;
        this.lableName = str10;
        this.like = str11;
        this.linkProductId = str12;
        this.pictureList = list3;
        this.point = str13;
        this.price = str14;
        this.productCommentNum = str15;
        this.productList = list4;
        this.screenShots = str16;
        this.screenShotsMap = list5;
        this.startTime = str17;
        this.times = str18;
        this.title = str19;
        this.toll = str20;
        this.totalPic = str21;
        this.type = str22;
        this.unlike = str23;
        this.url = str24;
        this.visits = str25;
    }

    public final List<Object> component1() {
        return this.actorList;
    }

    public final String component10() {
        return this.isFlag;
    }

    public final List<Object> component11() {
        return this.lableList;
    }

    public final String component12() {
        return this.lableName;
    }

    public final String component13() {
        return this.like;
    }

    public final String component14() {
        return this.linkProductId;
    }

    public final List<Object> component15() {
        return this.pictureList;
    }

    public final String component16() {
        return this.point;
    }

    public final String component17() {
        return this.price;
    }

    public final String component18() {
        return this.productCommentNum;
    }

    public final List<Product> component19() {
        return this.productList;
    }

    public final String component2() {
        return this.channelId;
    }

    public final String component20() {
        return this.screenShots;
    }

    public final List<Object> component21() {
        return this.screenShotsMap;
    }

    public final String component22() {
        return this.startTime;
    }

    public final String component23() {
        return this.times;
    }

    public final String component24() {
        return this.title;
    }

    public final String component25() {
        return this.toll;
    }

    public final String component26() {
        return this.totalPic;
    }

    public final String component27() {
        return this.type;
    }

    public final String component28() {
        return this.unlike;
    }

    public final String component29() {
        return this.url;
    }

    public final String component3() {
        return this.channelName;
    }

    public final String component30() {
        return this.visits;
    }

    public final String component4() {
        return this.competitiveFlag;
    }

    public final String component5() {
        return this.cover;
    }

    public final String component6() {
        return this.createTime;
    }

    public final String component7() {
        return this.endTime;
    }

    public final String component8() {
        return this.hotPoints;
    }

    public final String component9() {
        return this.f432id;
    }

    public final VideoEntity copy(List<? extends Object> list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<? extends Object> list2, String str10, String str11, String str12, List<? extends Object> list3, String str13, String str14, String str15, List<Product> list4, String str16, List<? extends Object> list5, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25) {
        C1907tw.OooO0o0(list, "actorList");
        C1907tw.OooO0o0(str, "channelId");
        C1907tw.OooO0o0(str2, "channelName");
        C1907tw.OooO0o0(str3, "competitiveFlag");
        C1907tw.OooO0o0(str4, "cover");
        C1907tw.OooO0o0(str5, "createTime");
        C1907tw.OooO0o0(str6, "endTime");
        C1907tw.OooO0o0(str7, "hotPoints");
        C1907tw.OooO0o0(str8, "id");
        C1907tw.OooO0o0(str9, "isFlag");
        C1907tw.OooO0o0(list2, "lableList");
        C1907tw.OooO0o0(str10, "lableName");
        C1907tw.OooO0o0(str11, "like");
        C1907tw.OooO0o0(str12, "linkProductId");
        C1907tw.OooO0o0(list3, "pictureList");
        C1907tw.OooO0o0(str13, "point");
        C1907tw.OooO0o0(str14, "price");
        C1907tw.OooO0o0(str15, "productCommentNum");
        C1907tw.OooO0o0(list4, "productList");
        C1907tw.OooO0o0(str16, "screenShots");
        C1907tw.OooO0o0(list5, "screenShotsMap");
        C1907tw.OooO0o0(str17, "startTime");
        C1907tw.OooO0o0(str18, "times");
        C1907tw.OooO0o0(str19, "title");
        C1907tw.OooO0o0(str20, "toll");
        C1907tw.OooO0o0(str21, "totalPic");
        C1907tw.OooO0o0(str22, "type");
        C1907tw.OooO0o0(str23, "unlike");
        C1907tw.OooO0o0(str24, "url");
        C1907tw.OooO0o0(str25, "visits");
        return new VideoEntity(list, str, str2, str3, str4, str5, str6, str7, str8, str9, list2, str10, str11, str12, list3, str13, str14, str15, list4, str16, list5, str17, str18, str19, str20, str21, str22, str23, str24, str25);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoEntity)) {
            return false;
        }
        VideoEntity videoEntity = (VideoEntity) obj;
        return C1907tw.OooO00o(this.actorList, videoEntity.actorList) && C1907tw.OooO00o(this.channelId, videoEntity.channelId) && C1907tw.OooO00o(this.channelName, videoEntity.channelName) && C1907tw.OooO00o(this.competitiveFlag, videoEntity.competitiveFlag) && C1907tw.OooO00o(this.cover, videoEntity.cover) && C1907tw.OooO00o(this.createTime, videoEntity.createTime) && C1907tw.OooO00o(this.endTime, videoEntity.endTime) && C1907tw.OooO00o(this.hotPoints, videoEntity.hotPoints) && C1907tw.OooO00o(this.f432id, videoEntity.f432id) && C1907tw.OooO00o(this.isFlag, videoEntity.isFlag) && C1907tw.OooO00o(this.lableList, videoEntity.lableList) && C1907tw.OooO00o(this.lableName, videoEntity.lableName) && C1907tw.OooO00o(this.like, videoEntity.like) && C1907tw.OooO00o(this.linkProductId, videoEntity.linkProductId) && C1907tw.OooO00o(this.pictureList, videoEntity.pictureList) && C1907tw.OooO00o(this.point, videoEntity.point) && C1907tw.OooO00o(this.price, videoEntity.price) && C1907tw.OooO00o(this.productCommentNum, videoEntity.productCommentNum) && C1907tw.OooO00o(this.productList, videoEntity.productList) && C1907tw.OooO00o(this.screenShots, videoEntity.screenShots) && C1907tw.OooO00o(this.screenShotsMap, videoEntity.screenShotsMap) && C1907tw.OooO00o(this.startTime, videoEntity.startTime) && C1907tw.OooO00o(this.times, videoEntity.times) && C1907tw.OooO00o(this.title, videoEntity.title) && C1907tw.OooO00o(this.toll, videoEntity.toll) && C1907tw.OooO00o(this.totalPic, videoEntity.totalPic) && C1907tw.OooO00o(this.type, videoEntity.type) && C1907tw.OooO00o(this.unlike, videoEntity.unlike) && C1907tw.OooO00o(this.url, videoEntity.url) && C1907tw.OooO00o(this.visits, videoEntity.visits);
    }

    public final List<Object> getActorList() {
        return this.actorList;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getCompetitiveFlag() {
        return this.competitiveFlag;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getHotPoints() {
        return this.hotPoints;
    }

    public final String getId() {
        return this.f432id;
    }

    public final List<Object> getLableList() {
        return this.lableList;
    }

    public final String getLableName() {
        return this.lableName;
    }

    public final String getLike() {
        return this.like;
    }

    public final String getLinkProductId() {
        return this.linkProductId;
    }

    public final List<Object> getPictureList() {
        return this.pictureList;
    }

    public final String getPoint() {
        return this.point;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getProductCommentNum() {
        return this.productCommentNum;
    }

    public final List<Product> getProductList() {
        return this.productList;
    }

    public final String getScreenShots() {
        return this.screenShots;
    }

    public final List<Object> getScreenShotsMap() {
        return this.screenShotsMap;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getTimes() {
        return this.times;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToll() {
        return this.toll;
    }

    public final String getTotalPic() {
        return this.totalPic;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUnlike() {
        return this.unlike;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVisits() {
        return this.visits;
    }

    public int hashCode() {
        List<Object> list = this.actorList;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.channelId;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.channelName;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.competitiveFlag;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.cover;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.createTime;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.endTime;
        int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.hotPoints;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f432id;
        int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.isFlag;
        int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        List<Object> list2 = this.lableList;
        int hashCode11 = (hashCode10 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str10 = this.lableName;
        int hashCode12 = (hashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.like;
        int hashCode13 = (hashCode12 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.linkProductId;
        int hashCode14 = (hashCode13 + (str12 != null ? str12.hashCode() : 0)) * 31;
        List<Object> list3 = this.pictureList;
        int hashCode15 = (hashCode14 + (list3 != null ? list3.hashCode() : 0)) * 31;
        String str13 = this.point;
        int hashCode16 = (hashCode15 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.price;
        int hashCode17 = (hashCode16 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.productCommentNum;
        int hashCode18 = (hashCode17 + (str15 != null ? str15.hashCode() : 0)) * 31;
        List<Product> list4 = this.productList;
        int hashCode19 = (hashCode18 + (list4 != null ? list4.hashCode() : 0)) * 31;
        String str16 = this.screenShots;
        int hashCode20 = (hashCode19 + (str16 != null ? str16.hashCode() : 0)) * 31;
        List<Object> list5 = this.screenShotsMap;
        int hashCode21 = (hashCode20 + (list5 != null ? list5.hashCode() : 0)) * 31;
        String str17 = this.startTime;
        int hashCode22 = (hashCode21 + (str17 != null ? str17.hashCode() : 0)) * 31;
        String str18 = this.times;
        int hashCode23 = (hashCode22 + (str18 != null ? str18.hashCode() : 0)) * 31;
        String str19 = this.title;
        int hashCode24 = (hashCode23 + (str19 != null ? str19.hashCode() : 0)) * 31;
        String str20 = this.toll;
        int hashCode25 = (hashCode24 + (str20 != null ? str20.hashCode() : 0)) * 31;
        String str21 = this.totalPic;
        int hashCode26 = (hashCode25 + (str21 != null ? str21.hashCode() : 0)) * 31;
        String str22 = this.type;
        int hashCode27 = (hashCode26 + (str22 != null ? str22.hashCode() : 0)) * 31;
        String str23 = this.unlike;
        int hashCode28 = (hashCode27 + (str23 != null ? str23.hashCode() : 0)) * 31;
        String str24 = this.url;
        int hashCode29 = (hashCode28 + (str24 != null ? str24.hashCode() : 0)) * 31;
        String str25 = this.visits;
        if (str25 != null) {
            i = str25.hashCode();
        }
        return hashCode29 + i;
    }

    public final String isFlag() {
        return this.isFlag;
    }

    public String toString() {
        return "VideoEntity(actorList=" + this.actorList + ", channelId=" + this.channelId + ", channelName=" + this.channelName + ", competitiveFlag=" + this.competitiveFlag + ", cover=" + this.cover + ", createTime=" + this.createTime + ", endTime=" + this.endTime + ", hotPoints=" + this.hotPoints + ", id=" + this.f432id + ", isFlag=" + this.isFlag + ", lableList=" + this.lableList + ", lableName=" + this.lableName + ", like=" + this.like + ", linkProductId=" + this.linkProductId + ", pictureList=" + this.pictureList + ", point=" + this.point + ", price=" + this.price + ", productCommentNum=" + this.productCommentNum + ", productList=" + this.productList + ", screenShots=" + this.screenShots + ", screenShotsMap=" + this.screenShotsMap + ", startTime=" + this.startTime + ", times=" + this.times + ", title=" + this.title + ", toll=" + this.toll + ", totalPic=" + this.totalPic + ", type=" + this.type + ", unlike=" + this.unlike + ", url=" + this.url + ", visits=" + this.visits + ")";
    }
}
