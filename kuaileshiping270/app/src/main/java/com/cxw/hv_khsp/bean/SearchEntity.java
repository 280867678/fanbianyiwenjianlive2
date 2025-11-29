package com.cxw.hv_khsp.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class SearchEntity extends ArrayList<SearchEntityItem> {

    /* loaded from: classes4.dex */
    public static final class SearchEntityItem {
        public final String channelId;
        public final int collect;
        public final String coverCollectionUrl;
        public final String createTime;
        public final String createUser;
        public final String dataClass;
        public final int deleted;
        public final String description;
        public final int hotDegree;
        public final String isDown;
        public final int like;
        public final String mainPerformer;
        public final String point;
        public final String productCollectionUrl;
        public final int productCommentNum;
        public final String productCover;
        public final String productId;
        public final String productTitle;
        public final String productUrl;
        public final String putawayTime;
        public final String serviceid;
        public final int sortNum;
        public final String status;
        public final String thumbnailserviceid;
        public final String thumbnailurl;
        public final String times;
        public final Object totalPic;
        public final String type;
        public final int unlike;
        public final String updateTime;
        public final String updateUser;
        public final String uploadType;
        public final int visits;

        public SearchEntityItem(String str, int i, String str2, String str3, String str4, String str5, int i2, String str6, int i3, String str7, int i4, String str8, String str9, String str10, int i5, String str11, String str12, String str13, String str14, String str15, String str16, int i6, String str17, String str18, String str19, String str20, Object obj, String str21, int i7, String str22, String str23, String str24, int i8) {
            C1907tw.OooO0o0(str, "channelId");
            C1907tw.OooO0o0(str2, "coverCollectionUrl");
            C1907tw.OooO0o0(str3, "createTime");
            C1907tw.OooO0o0(str4, "createUser");
            C1907tw.OooO0o0(str5, "dataClass");
            C1907tw.OooO0o0(str6, "description");
            C1907tw.OooO0o0(str7, "isDown");
            C1907tw.OooO0o0(str8, "mainPerformer");
            C1907tw.OooO0o0(str9, "point");
            C1907tw.OooO0o0(str10, "productCollectionUrl");
            C1907tw.OooO0o0(str11, "productCover");
            C1907tw.OooO0o0(str12, "productId");
            C1907tw.OooO0o0(str13, "productTitle");
            C1907tw.OooO0o0(str14, "productUrl");
            C1907tw.OooO0o0(str15, "putawayTime");
            C1907tw.OooO0o0(str16, "serviceid");
            C1907tw.OooO0o0(str17, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str18, "thumbnailserviceid");
            C1907tw.OooO0o0(str19, "thumbnailurl");
            C1907tw.OooO0o0(str20, "times");
            C1907tw.OooO0o0(obj, "totalPic");
            C1907tw.OooO0o0(str21, "type");
            C1907tw.OooO0o0(str22, "updateTime");
            C1907tw.OooO0o0(str23, "updateUser");
            C1907tw.OooO0o0(str24, "uploadType");
            this.channelId = str;
            this.collect = i;
            this.coverCollectionUrl = str2;
            this.createTime = str3;
            this.createUser = str4;
            this.dataClass = str5;
            this.deleted = i2;
            this.description = str6;
            this.hotDegree = i3;
            this.isDown = str7;
            this.like = i4;
            this.mainPerformer = str8;
            this.point = str9;
            this.productCollectionUrl = str10;
            this.productCommentNum = i5;
            this.productCover = str11;
            this.productId = str12;
            this.productTitle = str13;
            this.productUrl = str14;
            this.putawayTime = str15;
            this.serviceid = str16;
            this.sortNum = i6;
            this.status = str17;
            this.thumbnailserviceid = str18;
            this.thumbnailurl = str19;
            this.times = str20;
            this.totalPic = obj;
            this.type = str21;
            this.unlike = i7;
            this.updateTime = str22;
            this.updateUser = str23;
            this.uploadType = str24;
            this.visits = i8;
        }

        public final String component1() {
            return this.channelId;
        }

        public final String component10() {
            return this.isDown;
        }

        public final int component11() {
            return this.like;
        }

        public final String component12() {
            return this.mainPerformer;
        }

        public final String component13() {
            return this.point;
        }

        public final String component14() {
            return this.productCollectionUrl;
        }

        public final int component15() {
            return this.productCommentNum;
        }

        public final String component16() {
            return this.productCover;
        }

        public final String component17() {
            return this.productId;
        }

        public final String component18() {
            return this.productTitle;
        }

        public final String component19() {
            return this.productUrl;
        }

        public final int component2() {
            return this.collect;
        }

        public final String component20() {
            return this.putawayTime;
        }

        public final String component21() {
            return this.serviceid;
        }

        public final int component22() {
            return this.sortNum;
        }

        public final String component23() {
            return this.status;
        }

        public final String component24() {
            return this.thumbnailserviceid;
        }

        public final String component25() {
            return this.thumbnailurl;
        }

        public final String component26() {
            return this.times;
        }

        public final Object component27() {
            return this.totalPic;
        }

        public final String component28() {
            return this.type;
        }

        public final int component29() {
            return this.unlike;
        }

        public final String component3() {
            return this.coverCollectionUrl;
        }

        public final String component30() {
            return this.updateTime;
        }

        public final String component31() {
            return this.updateUser;
        }

        public final String component32() {
            return this.uploadType;
        }

        public final int component33() {
            return this.visits;
        }

        public final String component4() {
            return this.createTime;
        }

        public final String component5() {
            return this.createUser;
        }

        public final String component6() {
            return this.dataClass;
        }

        public final int component7() {
            return this.deleted;
        }

        public final String component8() {
            return this.description;
        }

        public final int component9() {
            return this.hotDegree;
        }

        public final SearchEntityItem copy(String str, int i, String str2, String str3, String str4, String str5, int i2, String str6, int i3, String str7, int i4, String str8, String str9, String str10, int i5, String str11, String str12, String str13, String str14, String str15, String str16, int i6, String str17, String str18, String str19, String str20, Object obj, String str21, int i7, String str22, String str23, String str24, int i8) {
            C1907tw.OooO0o0(str, "channelId");
            C1907tw.OooO0o0(str2, "coverCollectionUrl");
            C1907tw.OooO0o0(str3, "createTime");
            C1907tw.OooO0o0(str4, "createUser");
            C1907tw.OooO0o0(str5, "dataClass");
            C1907tw.OooO0o0(str6, "description");
            C1907tw.OooO0o0(str7, "isDown");
            C1907tw.OooO0o0(str8, "mainPerformer");
            C1907tw.OooO0o0(str9, "point");
            C1907tw.OooO0o0(str10, "productCollectionUrl");
            C1907tw.OooO0o0(str11, "productCover");
            C1907tw.OooO0o0(str12, "productId");
            C1907tw.OooO0o0(str13, "productTitle");
            C1907tw.OooO0o0(str14, "productUrl");
            C1907tw.OooO0o0(str15, "putawayTime");
            C1907tw.OooO0o0(str16, "serviceid");
            C1907tw.OooO0o0(str17, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str18, "thumbnailserviceid");
            C1907tw.OooO0o0(str19, "thumbnailurl");
            C1907tw.OooO0o0(str20, "times");
            C1907tw.OooO0o0(obj, "totalPic");
            C1907tw.OooO0o0(str21, "type");
            C1907tw.OooO0o0(str22, "updateTime");
            C1907tw.OooO0o0(str23, "updateUser");
            C1907tw.OooO0o0(str24, "uploadType");
            return new SearchEntityItem(str, i, str2, str3, str4, str5, i2, str6, i3, str7, i4, str8, str9, str10, i5, str11, str12, str13, str14, str15, str16, i6, str17, str18, str19, str20, obj, str21, i7, str22, str23, str24, i8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SearchEntityItem)) {
                return false;
            }
            SearchEntityItem searchEntityItem = (SearchEntityItem) obj;
            return C1907tw.OooO00o(this.channelId, searchEntityItem.channelId) && this.collect == searchEntityItem.collect && C1907tw.OooO00o(this.coverCollectionUrl, searchEntityItem.coverCollectionUrl) && C1907tw.OooO00o(this.createTime, searchEntityItem.createTime) && C1907tw.OooO00o(this.createUser, searchEntityItem.createUser) && C1907tw.OooO00o(this.dataClass, searchEntityItem.dataClass) && this.deleted == searchEntityItem.deleted && C1907tw.OooO00o(this.description, searchEntityItem.description) && this.hotDegree == searchEntityItem.hotDegree && C1907tw.OooO00o(this.isDown, searchEntityItem.isDown) && this.like == searchEntityItem.like && C1907tw.OooO00o(this.mainPerformer, searchEntityItem.mainPerformer) && C1907tw.OooO00o(this.point, searchEntityItem.point) && C1907tw.OooO00o(this.productCollectionUrl, searchEntityItem.productCollectionUrl) && this.productCommentNum == searchEntityItem.productCommentNum && C1907tw.OooO00o(this.productCover, searchEntityItem.productCover) && C1907tw.OooO00o(this.productId, searchEntityItem.productId) && C1907tw.OooO00o(this.productTitle, searchEntityItem.productTitle) && C1907tw.OooO00o(this.productUrl, searchEntityItem.productUrl) && C1907tw.OooO00o(this.putawayTime, searchEntityItem.putawayTime) && C1907tw.OooO00o(this.serviceid, searchEntityItem.serviceid) && this.sortNum == searchEntityItem.sortNum && C1907tw.OooO00o(this.status, searchEntityItem.status) && C1907tw.OooO00o(this.thumbnailserviceid, searchEntityItem.thumbnailserviceid) && C1907tw.OooO00o(this.thumbnailurl, searchEntityItem.thumbnailurl) && C1907tw.OooO00o(this.times, searchEntityItem.times) && C1907tw.OooO00o(this.totalPic, searchEntityItem.totalPic) && C1907tw.OooO00o(this.type, searchEntityItem.type) && this.unlike == searchEntityItem.unlike && C1907tw.OooO00o(this.updateTime, searchEntityItem.updateTime) && C1907tw.OooO00o(this.updateUser, searchEntityItem.updateUser) && C1907tw.OooO00o(this.uploadType, searchEntityItem.uploadType) && this.visits == searchEntityItem.visits;
        }

        public final String getChannelId() {
            return this.channelId;
        }

        public final int getCollect() {
            return this.collect;
        }

        public final String getCoverCollectionUrl() {
            return this.coverCollectionUrl;
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final String getCreateUser() {
            return this.createUser;
        }

        public final String getDataClass() {
            return this.dataClass;
        }

        public final int getDeleted() {
            return this.deleted;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getHotDegree() {
            return this.hotDegree;
        }

        public final int getLike() {
            return this.like;
        }

        public final String getMainPerformer() {
            return this.mainPerformer;
        }

        public final String getPoint() {
            return this.point;
        }

        public final String getProductCollectionUrl() {
            return this.productCollectionUrl;
        }

        public final int getProductCommentNum() {
            return this.productCommentNum;
        }

        public final String getProductCover() {
            return this.productCover;
        }

        public final String getProductId() {
            return this.productId;
        }

        public final String getProductTitle() {
            return this.productTitle;
        }

        public final String getProductUrl() {
            return this.productUrl;
        }

        public final String getPutawayTime() {
            return this.putawayTime;
        }

        public final String getServiceid() {
            return this.serviceid;
        }

        public final int getSortNum() {
            return this.sortNum;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getThumbnailserviceid() {
            return this.thumbnailserviceid;
        }

        public final String getThumbnailurl() {
            return this.thumbnailurl;
        }

        public final String getTimes() {
            return this.times;
        }

        public final Object getTotalPic() {
            return this.totalPic;
        }

        public final String getType() {
            return this.type;
        }

        public final int getUnlike() {
            return this.unlike;
        }

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public final String getUpdateUser() {
            return this.updateUser;
        }

        public final String getUploadType() {
            return this.uploadType;
        }

        public final int getVisits() {
            return this.visits;
        }

        public int hashCode() {
            String str = this.channelId;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.collect) * 31;
            String str2 = this.coverCollectionUrl;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.createTime;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.createUser;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.dataClass;
            int hashCode5 = (((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.deleted) * 31;
            String str6 = this.description;
            int hashCode6 = (((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.hotDegree) * 31;
            String str7 = this.isDown;
            int hashCode7 = (((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.like) * 31;
            String str8 = this.mainPerformer;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.point;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.productCollectionUrl;
            int hashCode10 = (((hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.productCommentNum) * 31;
            String str11 = this.productCover;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.productId;
            int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.productTitle;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.productUrl;
            int hashCode14 = (hashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
            String str15 = this.putawayTime;
            int hashCode15 = (hashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
            String str16 = this.serviceid;
            int hashCode16 = (((hashCode15 + (str16 != null ? str16.hashCode() : 0)) * 31) + this.sortNum) * 31;
            String str17 = this.status;
            int hashCode17 = (hashCode16 + (str17 != null ? str17.hashCode() : 0)) * 31;
            String str18 = this.thumbnailserviceid;
            int hashCode18 = (hashCode17 + (str18 != null ? str18.hashCode() : 0)) * 31;
            String str19 = this.thumbnailurl;
            int hashCode19 = (hashCode18 + (str19 != null ? str19.hashCode() : 0)) * 31;
            String str20 = this.times;
            int hashCode20 = (hashCode19 + (str20 != null ? str20.hashCode() : 0)) * 31;
            Object obj = this.totalPic;
            int hashCode21 = (hashCode20 + (obj != null ? obj.hashCode() : 0)) * 31;
            String str21 = this.type;
            int hashCode22 = (((hashCode21 + (str21 != null ? str21.hashCode() : 0)) * 31) + this.unlike) * 31;
            String str22 = this.updateTime;
            int hashCode23 = (hashCode22 + (str22 != null ? str22.hashCode() : 0)) * 31;
            String str23 = this.updateUser;
            int hashCode24 = (hashCode23 + (str23 != null ? str23.hashCode() : 0)) * 31;
            String str24 = this.uploadType;
            if (str24 != null) {
                i = str24.hashCode();
            }
            return ((hashCode24 + i) * 31) + this.visits;
        }

        public final String isDown() {
            return this.isDown;
        }

        public String toString() {
            return "SearchEntityItem(channelId=" + this.channelId + ", collect=" + this.collect + ", coverCollectionUrl=" + this.coverCollectionUrl + ", createTime=" + this.createTime + ", createUser=" + this.createUser + ", dataClass=" + this.dataClass + ", deleted=" + this.deleted + ", description=" + this.description + ", hotDegree=" + this.hotDegree + ", isDown=" + this.isDown + ", like=" + this.like + ", mainPerformer=" + this.mainPerformer + ", point=" + this.point + ", productCollectionUrl=" + this.productCollectionUrl + ", productCommentNum=" + this.productCommentNum + ", productCover=" + this.productCover + ", productId=" + this.productId + ", productTitle=" + this.productTitle + ", productUrl=" + this.productUrl + ", putawayTime=" + this.putawayTime + ", serviceid=" + this.serviceid + ", sortNum=" + this.sortNum + ", status=" + this.status + ", thumbnailserviceid=" + this.thumbnailserviceid + ", thumbnailurl=" + this.thumbnailurl + ", times=" + this.times + ", totalPic=" + this.totalPic + ", type=" + this.type + ", unlike=" + this.unlike + ", updateTime=" + this.updateTime + ", updateUser=" + this.updateUser + ", uploadType=" + this.uploadType + ", visits=" + this.visits + ")";
        }
    }

    public /* bridge */ boolean contains(SearchEntityItem searchEntityItem) {
        return super.contains((Object) searchEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(SearchEntityItem searchEntityItem) {
        return super.indexOf((Object) searchEntityItem);
    }

    public /* bridge */ int lastIndexOf(SearchEntityItem searchEntityItem) {
        return super.lastIndexOf((Object) searchEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ SearchEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ SearchEntityItem removeAt(int i) {
        return (SearchEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return contains((SearchEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return indexOf((SearchEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return lastIndexOf((SearchEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(SearchEntityItem searchEntityItem) {
        return super.remove((Object) searchEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return remove((SearchEntityItem) obj);
        }
        return false;
    }
}
