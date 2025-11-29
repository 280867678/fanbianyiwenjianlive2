package com.cxw.hv_khsp.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.OooO0OO;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes4.dex */
public final class ConfigEntity {
    public final AppMenuResult appMenuResult;
    public final List<AppMenuResult> appMenuResultList;
    public final Appconfig appconfig;
    public final String autoDisappear;
    public final String coercivenessSec;
    public final List<GetAdvertisement> getAdvertisement;
    public final GetIsCanLookCompetiveCount getIsCanLookCompetiveCount;
    public final List<Object> getSpecialTopic;
    public final GetWebsite getWebsite;
    public final Getupdateapp getupdateapp;
    public final String ifCanPass;
    public final String ifCanPassSP;
    public final String ifPzOpen;
    public final List<MultiChannelConf> multiChannelConf;
    public final List<NewMultiChannel> newMultiChannel;
    public final List<Notice> notices;
    public final String playTime;
    public final List<SysApisite> sysApisite;

    /* loaded from: classes4.dex */
    public static final class AppMenuResult {
        public final String appMenuId;
        public final int count;
        public final String flag;
        public final String iconUrl;
        public final String jsonOne;
        public final String menuName;
        public final String position;
        public final String status;
        public final String type;
        public final String url;

        public AppMenuResult(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            C1907tw.OooO0o0(str, "appMenuId");
            C1907tw.OooO0o0(str2, "flag");
            C1907tw.OooO0o0(str3, "iconUrl");
            C1907tw.OooO0o0(str4, "jsonOne");
            C1907tw.OooO0o0(str5, "menuName");
            C1907tw.OooO0o0(str6, "position");
            C1907tw.OooO0o0(str7, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str8, "type");
            C1907tw.OooO0o0(str9, "url");
            this.appMenuId = str;
            this.count = i;
            this.flag = str2;
            this.iconUrl = str3;
            this.jsonOne = str4;
            this.menuName = str5;
            this.position = str6;
            this.status = str7;
            this.type = str8;
            this.url = str9;
        }

        public final String component1() {
            return this.appMenuId;
        }

        public final String component10() {
            return this.url;
        }

        public final int component2() {
            return this.count;
        }

        public final String component3() {
            return this.flag;
        }

        public final String component4() {
            return this.iconUrl;
        }

        public final String component5() {
            return this.jsonOne;
        }

        public final String component6() {
            return this.menuName;
        }

        public final String component7() {
            return this.position;
        }

        public final String component8() {
            return this.status;
        }

        public final String component9() {
            return this.type;
        }

        public final AppMenuResult copy(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            C1907tw.OooO0o0(str, "appMenuId");
            C1907tw.OooO0o0(str2, "flag");
            C1907tw.OooO0o0(str3, "iconUrl");
            C1907tw.OooO0o0(str4, "jsonOne");
            C1907tw.OooO0o0(str5, "menuName");
            C1907tw.OooO0o0(str6, "position");
            C1907tw.OooO0o0(str7, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str8, "type");
            C1907tw.OooO0o0(str9, "url");
            return new AppMenuResult(str, i, str2, str3, str4, str5, str6, str7, str8, str9);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppMenuResult)) {
                return false;
            }
            AppMenuResult appMenuResult = (AppMenuResult) obj;
            return C1907tw.OooO00o(this.appMenuId, appMenuResult.appMenuId) && this.count == appMenuResult.count && C1907tw.OooO00o(this.flag, appMenuResult.flag) && C1907tw.OooO00o(this.iconUrl, appMenuResult.iconUrl) && C1907tw.OooO00o(this.jsonOne, appMenuResult.jsonOne) && C1907tw.OooO00o(this.menuName, appMenuResult.menuName) && C1907tw.OooO00o(this.position, appMenuResult.position) && C1907tw.OooO00o(this.status, appMenuResult.status) && C1907tw.OooO00o(this.type, appMenuResult.type) && C1907tw.OooO00o(this.url, appMenuResult.url);
        }

        public final String getAppMenuId() {
            return this.appMenuId;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getFlag() {
            return this.flag;
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final String getJsonOne() {
            return this.jsonOne;
        }

        public final String getMenuName() {
            return this.menuName;
        }

        public final String getPosition() {
            return this.position;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.appMenuId;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.count) * 31;
            String str2 = this.flag;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.iconUrl;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.jsonOne;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.menuName;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.position;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.status;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.type;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.url;
            if (str9 != null) {
                i = str9.hashCode();
            }
            return hashCode8 + i;
        }

        public String toString() {
            return "AppMenuResult(appMenuId=" + this.appMenuId + ", count=" + this.count + ", flag=" + this.flag + ", iconUrl=" + this.iconUrl + ", jsonOne=" + this.jsonOne + ", menuName=" + this.menuName + ", position=" + this.position + ", status=" + this.status + ", type=" + this.type + ", url=" + this.url + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class Appconfig {
        public final String allActorListDomain;
        public final String androidurl;
        public final String contex;
        public final String iosurl;
        public final String linkurl;
        public final String qrcodeurl;
        public final String title;

        public Appconfig(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            C1907tw.OooO0o0(str, "allActorListDomain");
            C1907tw.OooO0o0(str2, "androidurl");
            C1907tw.OooO0o0(str3, "contex");
            C1907tw.OooO0o0(str4, "iosurl");
            C1907tw.OooO0o0(str5, "linkurl");
            C1907tw.OooO0o0(str6, "qrcodeurl");
            C1907tw.OooO0o0(str7, "title");
            this.allActorListDomain = str;
            this.androidurl = str2;
            this.contex = str3;
            this.iosurl = str4;
            this.linkurl = str5;
            this.qrcodeurl = str6;
            this.title = str7;
        }

        public static /* synthetic */ Appconfig copy$default(Appconfig appconfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = appconfig.allActorListDomain;
            }
            if ((i & 2) != 0) {
                str2 = appconfig.androidurl;
            }
            String str8 = str2;
            if ((i & 4) != 0) {
                str3 = appconfig.contex;
            }
            String str9 = str3;
            if ((i & 8) != 0) {
                str4 = appconfig.iosurl;
            }
            String str10 = str4;
            if ((i & 16) != 0) {
                str5 = appconfig.linkurl;
            }
            String str11 = str5;
            if ((i & 32) != 0) {
                str6 = appconfig.qrcodeurl;
            }
            String str12 = str6;
            if ((i & 64) != 0) {
                str7 = appconfig.title;
            }
            return appconfig.copy(str, str8, str9, str10, str11, str12, str7);
        }

        public final String component1() {
            return this.allActorListDomain;
        }

        public final String component2() {
            return this.androidurl;
        }

        public final String component3() {
            return this.contex;
        }

        public final String component4() {
            return this.iosurl;
        }

        public final String component5() {
            return this.linkurl;
        }

        public final String component6() {
            return this.qrcodeurl;
        }

        public final String component7() {
            return this.title;
        }

        public final Appconfig copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            C1907tw.OooO0o0(str, "allActorListDomain");
            C1907tw.OooO0o0(str2, "androidurl");
            C1907tw.OooO0o0(str3, "contex");
            C1907tw.OooO0o0(str4, "iosurl");
            C1907tw.OooO0o0(str5, "linkurl");
            C1907tw.OooO0o0(str6, "qrcodeurl");
            C1907tw.OooO0o0(str7, "title");
            return new Appconfig(str, str2, str3, str4, str5, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Appconfig)) {
                return false;
            }
            Appconfig appconfig = (Appconfig) obj;
            return C1907tw.OooO00o(this.allActorListDomain, appconfig.allActorListDomain) && C1907tw.OooO00o(this.androidurl, appconfig.androidurl) && C1907tw.OooO00o(this.contex, appconfig.contex) && C1907tw.OooO00o(this.iosurl, appconfig.iosurl) && C1907tw.OooO00o(this.linkurl, appconfig.linkurl) && C1907tw.OooO00o(this.qrcodeurl, appconfig.qrcodeurl) && C1907tw.OooO00o(this.title, appconfig.title);
        }

        public final String getAllActorListDomain() {
            return this.allActorListDomain;
        }

        public final String getAndroidurl() {
            return this.androidurl;
        }

        public final String getContex() {
            return this.contex;
        }

        public final String getIosurl() {
            return this.iosurl;
        }

        public final String getLinkurl() {
            return this.linkurl;
        }

        public final String getQrcodeurl() {
            return this.qrcodeurl;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.allActorListDomain;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.androidurl;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.contex;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.iosurl;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.linkurl;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.qrcodeurl;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.title;
            if (str7 != null) {
                i = str7.hashCode();
            }
            return hashCode6 + i;
        }

        public String toString() {
            return "Appconfig(allActorListDomain=" + this.allActorListDomain + ", androidurl=" + this.androidurl + ", contex=" + this.contex + ", iosurl=" + this.iosurl + ", linkurl=" + this.linkurl + ", qrcodeurl=" + this.qrcodeurl + ", title=" + this.title + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class GetAdvertisement {
        public final int channelId;
        public final String createTime;
        public final int createUser;
        public final String deleted;

        /* renamed from: id */
        public final String f425id;
        public final String ifTop;
        public final String img;
        public final String img2;
        public final String position;
        public final String shortAdvType;
        public final int sortNum;
        public final String status;
        public final String title;
        public final String type;
        public final long updateTime;
        public final int updateUser;
        public final String url;

        public GetAdvertisement(int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, String str9, String str10, String str11, long j, int i4, String str12) {
            C1907tw.OooO0o0(str, "createTime");
            C1907tw.OooO0o0(str2, "deleted");
            C1907tw.OooO0o0(str3, "id");
            C1907tw.OooO0o0(str4, "ifTop");
            C1907tw.OooO0o0(str5, "img");
            C1907tw.OooO0o0(str6, "img2");
            C1907tw.OooO0o0(str7, "position");
            C1907tw.OooO0o0(str8, "shortAdvType");
            C1907tw.OooO0o0(str9, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str10, "title");
            C1907tw.OooO0o0(str11, "type");
            C1907tw.OooO0o0(str12, "url");
            this.channelId = i;
            this.createTime = str;
            this.createUser = i2;
            this.deleted = str2;
            this.f425id = str3;
            this.ifTop = str4;
            this.img = str5;
            this.img2 = str6;
            this.position = str7;
            this.shortAdvType = str8;
            this.sortNum = i3;
            this.status = str9;
            this.title = str10;
            this.type = str11;
            this.updateTime = j;
            this.updateUser = i4;
            this.url = str12;
        }

        public final int component1() {
            return this.channelId;
        }

        public final String component10() {
            return this.shortAdvType;
        }

        public final int component11() {
            return this.sortNum;
        }

        public final String component12() {
            return this.status;
        }

        public final String component13() {
            return this.title;
        }

        public final String component14() {
            return this.type;
        }

        public final long component15() {
            return this.updateTime;
        }

        public final int component16() {
            return this.updateUser;
        }

        public final String component17() {
            return this.url;
        }

        public final String component2() {
            return this.createTime;
        }

        public final int component3() {
            return this.createUser;
        }

        public final String component4() {
            return this.deleted;
        }

        public final String component5() {
            return this.f425id;
        }

        public final String component6() {
            return this.ifTop;
        }

        public final String component7() {
            return this.img;
        }

        public final String component8() {
            return this.img2;
        }

        public final String component9() {
            return this.position;
        }

        public final GetAdvertisement copy(int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, String str9, String str10, String str11, long j, int i4, String str12) {
            C1907tw.OooO0o0(str, "createTime");
            C1907tw.OooO0o0(str2, "deleted");
            C1907tw.OooO0o0(str3, "id");
            C1907tw.OooO0o0(str4, "ifTop");
            C1907tw.OooO0o0(str5, "img");
            C1907tw.OooO0o0(str6, "img2");
            C1907tw.OooO0o0(str7, "position");
            C1907tw.OooO0o0(str8, "shortAdvType");
            C1907tw.OooO0o0(str9, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str10, "title");
            C1907tw.OooO0o0(str11, "type");
            C1907tw.OooO0o0(str12, "url");
            return new GetAdvertisement(i, str, i2, str2, str3, str4, str5, str6, str7, str8, i3, str9, str10, str11, j, i4, str12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GetAdvertisement)) {
                return false;
            }
            GetAdvertisement getAdvertisement = (GetAdvertisement) obj;
            return this.channelId == getAdvertisement.channelId && C1907tw.OooO00o(this.createTime, getAdvertisement.createTime) && this.createUser == getAdvertisement.createUser && C1907tw.OooO00o(this.deleted, getAdvertisement.deleted) && C1907tw.OooO00o(this.f425id, getAdvertisement.f425id) && C1907tw.OooO00o(this.ifTop, getAdvertisement.ifTop) && C1907tw.OooO00o(this.img, getAdvertisement.img) && C1907tw.OooO00o(this.img2, getAdvertisement.img2) && C1907tw.OooO00o(this.position, getAdvertisement.position) && C1907tw.OooO00o(this.shortAdvType, getAdvertisement.shortAdvType) && this.sortNum == getAdvertisement.sortNum && C1907tw.OooO00o(this.status, getAdvertisement.status) && C1907tw.OooO00o(this.title, getAdvertisement.title) && C1907tw.OooO00o(this.type, getAdvertisement.type) && this.updateTime == getAdvertisement.updateTime && this.updateUser == getAdvertisement.updateUser && C1907tw.OooO00o(this.url, getAdvertisement.url);
        }

        public final int getChannelId() {
            return this.channelId;
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final int getCreateUser() {
            return this.createUser;
        }

        public final String getDeleted() {
            return this.deleted;
        }

        public final String getId() {
            return this.f425id;
        }

        public final String getIfTop() {
            return this.ifTop;
        }

        public final String getImg() {
            return this.img;
        }

        public final String getImg2() {
            return this.img2;
        }

        public final String getPosition() {
            return this.position;
        }

        public final String getShortAdvType() {
            return this.shortAdvType;
        }

        public final int getSortNum() {
            return this.sortNum;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        public final long getUpdateTime() {
            return this.updateTime;
        }

        public final int getUpdateUser() {
            return this.updateUser;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int i = this.channelId * 31;
            String str = this.createTime;
            int i2 = 0;
            int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.createUser) * 31;
            String str2 = this.deleted;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f425id;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.ifTop;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.img;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.img2;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.position;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.shortAdvType;
            int hashCode8 = (((hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.sortNum) * 31;
            String str9 = this.status;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.title;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.type;
            int hashCode11 = (((((hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + OooO0OO.OooO00o(this.updateTime)) * 31) + this.updateUser) * 31;
            String str12 = this.url;
            if (str12 != null) {
                i2 = str12.hashCode();
            }
            return hashCode11 + i2;
        }

        public String toString() {
            return "GetAdvertisement(channelId=" + this.channelId + ", createTime=" + this.createTime + ", createUser=" + this.createUser + ", deleted=" + this.deleted + ", id=" + this.f425id + ", ifTop=" + this.ifTop + ", img=" + this.img + ", img2=" + this.img2 + ", position=" + this.position + ", shortAdvType=" + this.shortAdvType + ", sortNum=" + this.sortNum + ", status=" + this.status + ", title=" + this.title + ", type=" + this.type + ", updateTime=" + this.updateTime + ", updateUser=" + this.updateUser + ", url=" + this.url + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class GetIsCanLookCompetiveCount {
        public final String count;

        public GetIsCanLookCompetiveCount(String str) {
            C1907tw.OooO0o0(str, "count");
            this.count = str;
        }

        public static /* synthetic */ GetIsCanLookCompetiveCount copy$default(GetIsCanLookCompetiveCount getIsCanLookCompetiveCount, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = getIsCanLookCompetiveCount.count;
            }
            return getIsCanLookCompetiveCount.copy(str);
        }

        public final String component1() {
            return this.count;
        }

        public final GetIsCanLookCompetiveCount copy(String str) {
            C1907tw.OooO0o0(str, "count");
            return new GetIsCanLookCompetiveCount(str);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof GetIsCanLookCompetiveCount) && C1907tw.OooO00o(this.count, ((GetIsCanLookCompetiveCount) obj).count);
            }
            return true;
        }

        public final String getCount() {
            return this.count;
        }

        public int hashCode() {
            String str = this.count;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "GetIsCanLookCompetiveCount(count=" + this.count + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class GetWebsite {
        public final String createTime;
        public final String createUser;
        public final String deleted;
        public final String sitewebId;
        public final String sitewebUrl;
        public final String status;
        public final String updateTime;
        public final String updateUser;

        public GetWebsite(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            C1907tw.OooO0o0(str, "createTime");
            C1907tw.OooO0o0(str2, "createUser");
            C1907tw.OooO0o0(str3, "deleted");
            C1907tw.OooO0o0(str4, "sitewebId");
            C1907tw.OooO0o0(str5, "sitewebUrl");
            C1907tw.OooO0o0(str6, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str7, "updateTime");
            C1907tw.OooO0o0(str8, "updateUser");
            this.createTime = str;
            this.createUser = str2;
            this.deleted = str3;
            this.sitewebId = str4;
            this.sitewebUrl = str5;
            this.status = str6;
            this.updateTime = str7;
            this.updateUser = str8;
        }

        public final String component1() {
            return this.createTime;
        }

        public final String component2() {
            return this.createUser;
        }

        public final String component3() {
            return this.deleted;
        }

        public final String component4() {
            return this.sitewebId;
        }

        public final String component5() {
            return this.sitewebUrl;
        }

        public final String component6() {
            return this.status;
        }

        public final String component7() {
            return this.updateTime;
        }

        public final String component8() {
            return this.updateUser;
        }

        public final GetWebsite copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            C1907tw.OooO0o0(str, "createTime");
            C1907tw.OooO0o0(str2, "createUser");
            C1907tw.OooO0o0(str3, "deleted");
            C1907tw.OooO0o0(str4, "sitewebId");
            C1907tw.OooO0o0(str5, "sitewebUrl");
            C1907tw.OooO0o0(str6, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str7, "updateTime");
            C1907tw.OooO0o0(str8, "updateUser");
            return new GetWebsite(str, str2, str3, str4, str5, str6, str7, str8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GetWebsite)) {
                return false;
            }
            GetWebsite getWebsite = (GetWebsite) obj;
            return C1907tw.OooO00o(this.createTime, getWebsite.createTime) && C1907tw.OooO00o(this.createUser, getWebsite.createUser) && C1907tw.OooO00o(this.deleted, getWebsite.deleted) && C1907tw.OooO00o(this.sitewebId, getWebsite.sitewebId) && C1907tw.OooO00o(this.sitewebUrl, getWebsite.sitewebUrl) && C1907tw.OooO00o(this.status, getWebsite.status) && C1907tw.OooO00o(this.updateTime, getWebsite.updateTime) && C1907tw.OooO00o(this.updateUser, getWebsite.updateUser);
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final String getCreateUser() {
            return this.createUser;
        }

        public final String getDeleted() {
            return this.deleted;
        }

        public final String getSitewebId() {
            return this.sitewebId;
        }

        public final String getSitewebUrl() {
            return this.sitewebUrl;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public final String getUpdateUser() {
            return this.updateUser;
        }

        public int hashCode() {
            String str = this.createTime;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.createUser;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.deleted;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.sitewebId;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.sitewebUrl;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.status;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.updateTime;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.updateUser;
            if (str8 != null) {
                i = str8.hashCode();
            }
            return hashCode7 + i;
        }

        public String toString() {
            return "GetWebsite(createTime=" + this.createTime + ", createUser=" + this.createUser + ", deleted=" + this.deleted + ", sitewebId=" + this.sitewebId + ", sitewebUrl=" + this.sitewebUrl + ", status=" + this.status + ", updateTime=" + this.updateTime + ", updateUser=" + this.updateUser + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class Getupdateapp {
        public final String androidurl;
        public final String app1Name;
        public final String app1Url;
        public final String app1Website;
        public final String app2Name;
        public final String app2Url;
        public final String app2Website;
        public final String appServerVersion;
        public final String client;
        public final String codeServerVersion;
        public final String contex;
        public final String context;
        public final String createUser;
        public final String deleted;
        public final String description;
        public final String endTime;

        /* renamed from: id */
        public final int f426id;
        public final String iosurl;
        public final String isUpdate;
        public final String lastForce;
        public final String md5;
        public final String name;
        public final String startTime;
        public final String status;
        public final String targetSize;
        public final String updateTime;
        public final String updateUrl;
        public final String updateUser;
        public final String upgradeInfo;
        public final String wgtUrl;

        public Getupdateapp(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29) {
            C1907tw.OooO0o0(str, "androidurl");
            C1907tw.OooO0o0(str2, "app1Name");
            C1907tw.OooO0o0(str3, "app1Url");
            C1907tw.OooO0o0(str4, "app1Website");
            C1907tw.OooO0o0(str5, "app2Name");
            C1907tw.OooO0o0(str6, "app2Url");
            C1907tw.OooO0o0(str7, "app2Website");
            C1907tw.OooO0o0(str8, "appServerVersion");
            C1907tw.OooO0o0(str9, "client");
            C1907tw.OooO0o0(str10, "codeServerVersion");
            C1907tw.OooO0o0(str11, "contex");
            C1907tw.OooO0o0(str12, "context");
            C1907tw.OooO0o0(str13, "createUser");
            C1907tw.OooO0o0(str14, "deleted");
            C1907tw.OooO0o0(str15, "description");
            C1907tw.OooO0o0(str16, "endTime");
            C1907tw.OooO0o0(str17, "iosurl");
            C1907tw.OooO0o0(str18, "isUpdate");
            C1907tw.OooO0o0(str19, "lastForce");
            C1907tw.OooO0o0(str20, "md5");
            C1907tw.OooO0o0(str21, "name");
            C1907tw.OooO0o0(str22, "startTime");
            C1907tw.OooO0o0(str23, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str24, "targetSize");
            C1907tw.OooO0o0(str25, "updateTime");
            C1907tw.OooO0o0(str26, "updateUrl");
            C1907tw.OooO0o0(str27, "updateUser");
            C1907tw.OooO0o0(str28, "upgradeInfo");
            C1907tw.OooO0o0(str29, "wgtUrl");
            this.androidurl = str;
            this.app1Name = str2;
            this.app1Url = str3;
            this.app1Website = str4;
            this.app2Name = str5;
            this.app2Url = str6;
            this.app2Website = str7;
            this.appServerVersion = str8;
            this.client = str9;
            this.codeServerVersion = str10;
            this.contex = str11;
            this.context = str12;
            this.createUser = str13;
            this.deleted = str14;
            this.description = str15;
            this.endTime = str16;
            this.f426id = i;
            this.iosurl = str17;
            this.isUpdate = str18;
            this.lastForce = str19;
            this.md5 = str20;
            this.name = str21;
            this.startTime = str22;
            this.status = str23;
            this.targetSize = str24;
            this.updateTime = str25;
            this.updateUrl = str26;
            this.updateUser = str27;
            this.upgradeInfo = str28;
            this.wgtUrl = str29;
        }

        public final String component1() {
            return this.androidurl;
        }

        public final String component10() {
            return this.codeServerVersion;
        }

        public final String component11() {
            return this.contex;
        }

        public final String component12() {
            return this.context;
        }

        public final String component13() {
            return this.createUser;
        }

        public final String component14() {
            return this.deleted;
        }

        public final String component15() {
            return this.description;
        }

        public final String component16() {
            return this.endTime;
        }

        public final int component17() {
            return this.f426id;
        }

        public final String component18() {
            return this.iosurl;
        }

        public final String component19() {
            return this.isUpdate;
        }

        public final String component2() {
            return this.app1Name;
        }

        public final String component20() {
            return this.lastForce;
        }

        public final String component21() {
            return this.md5;
        }

        public final String component22() {
            return this.name;
        }

        public final String component23() {
            return this.startTime;
        }

        public final String component24() {
            return this.status;
        }

        public final String component25() {
            return this.targetSize;
        }

        public final String component26() {
            return this.updateTime;
        }

        public final String component27() {
            return this.updateUrl;
        }

        public final String component28() {
            return this.updateUser;
        }

        public final String component29() {
            return this.upgradeInfo;
        }

        public final String component3() {
            return this.app1Url;
        }

        public final String component30() {
            return this.wgtUrl;
        }

        public final String component4() {
            return this.app1Website;
        }

        public final String component5() {
            return this.app2Name;
        }

        public final String component6() {
            return this.app2Url;
        }

        public final String component7() {
            return this.app2Website;
        }

        public final String component8() {
            return this.appServerVersion;
        }

        public final String component9() {
            return this.client;
        }

        public final Getupdateapp copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29) {
            C1907tw.OooO0o0(str, "androidurl");
            C1907tw.OooO0o0(str2, "app1Name");
            C1907tw.OooO0o0(str3, "app1Url");
            C1907tw.OooO0o0(str4, "app1Website");
            C1907tw.OooO0o0(str5, "app2Name");
            C1907tw.OooO0o0(str6, "app2Url");
            C1907tw.OooO0o0(str7, "app2Website");
            C1907tw.OooO0o0(str8, "appServerVersion");
            C1907tw.OooO0o0(str9, "client");
            C1907tw.OooO0o0(str10, "codeServerVersion");
            C1907tw.OooO0o0(str11, "contex");
            C1907tw.OooO0o0(str12, "context");
            C1907tw.OooO0o0(str13, "createUser");
            C1907tw.OooO0o0(str14, "deleted");
            C1907tw.OooO0o0(str15, "description");
            C1907tw.OooO0o0(str16, "endTime");
            C1907tw.OooO0o0(str17, "iosurl");
            C1907tw.OooO0o0(str18, "isUpdate");
            C1907tw.OooO0o0(str19, "lastForce");
            C1907tw.OooO0o0(str20, "md5");
            C1907tw.OooO0o0(str21, "name");
            C1907tw.OooO0o0(str22, "startTime");
            C1907tw.OooO0o0(str23, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str24, "targetSize");
            C1907tw.OooO0o0(str25, "updateTime");
            C1907tw.OooO0o0(str26, "updateUrl");
            C1907tw.OooO0o0(str27, "updateUser");
            C1907tw.OooO0o0(str28, "upgradeInfo");
            C1907tw.OooO0o0(str29, "wgtUrl");
            return new Getupdateapp(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, i, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Getupdateapp)) {
                return false;
            }
            Getupdateapp getupdateapp = (Getupdateapp) obj;
            return C1907tw.OooO00o(this.androidurl, getupdateapp.androidurl) && C1907tw.OooO00o(this.app1Name, getupdateapp.app1Name) && C1907tw.OooO00o(this.app1Url, getupdateapp.app1Url) && C1907tw.OooO00o(this.app1Website, getupdateapp.app1Website) && C1907tw.OooO00o(this.app2Name, getupdateapp.app2Name) && C1907tw.OooO00o(this.app2Url, getupdateapp.app2Url) && C1907tw.OooO00o(this.app2Website, getupdateapp.app2Website) && C1907tw.OooO00o(this.appServerVersion, getupdateapp.appServerVersion) && C1907tw.OooO00o(this.client, getupdateapp.client) && C1907tw.OooO00o(this.codeServerVersion, getupdateapp.codeServerVersion) && C1907tw.OooO00o(this.contex, getupdateapp.contex) && C1907tw.OooO00o(this.context, getupdateapp.context) && C1907tw.OooO00o(this.createUser, getupdateapp.createUser) && C1907tw.OooO00o(this.deleted, getupdateapp.deleted) && C1907tw.OooO00o(this.description, getupdateapp.description) && C1907tw.OooO00o(this.endTime, getupdateapp.endTime) && this.f426id == getupdateapp.f426id && C1907tw.OooO00o(this.iosurl, getupdateapp.iosurl) && C1907tw.OooO00o(this.isUpdate, getupdateapp.isUpdate) && C1907tw.OooO00o(this.lastForce, getupdateapp.lastForce) && C1907tw.OooO00o(this.md5, getupdateapp.md5) && C1907tw.OooO00o(this.name, getupdateapp.name) && C1907tw.OooO00o(this.startTime, getupdateapp.startTime) && C1907tw.OooO00o(this.status, getupdateapp.status) && C1907tw.OooO00o(this.targetSize, getupdateapp.targetSize) && C1907tw.OooO00o(this.updateTime, getupdateapp.updateTime) && C1907tw.OooO00o(this.updateUrl, getupdateapp.updateUrl) && C1907tw.OooO00o(this.updateUser, getupdateapp.updateUser) && C1907tw.OooO00o(this.upgradeInfo, getupdateapp.upgradeInfo) && C1907tw.OooO00o(this.wgtUrl, getupdateapp.wgtUrl);
        }

        public final String getAndroidurl() {
            return this.androidurl;
        }

        public final String getApp1Name() {
            return this.app1Name;
        }

        public final String getApp1Url() {
            return this.app1Url;
        }

        public final String getApp1Website() {
            return this.app1Website;
        }

        public final String getApp2Name() {
            return this.app2Name;
        }

        public final String getApp2Url() {
            return this.app2Url;
        }

        public final String getApp2Website() {
            return this.app2Website;
        }

        public final String getAppServerVersion() {
            return this.appServerVersion;
        }

        public final String getClient() {
            return this.client;
        }

        public final String getCodeServerVersion() {
            return this.codeServerVersion;
        }

        public final String getContex() {
            return this.contex;
        }

        public final String getContext() {
            return this.context;
        }

        public final String getCreateUser() {
            return this.createUser;
        }

        public final String getDeleted() {
            return this.deleted;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getEndTime() {
            return this.endTime;
        }

        public final int getId() {
            return this.f426id;
        }

        public final String getIosurl() {
            return this.iosurl;
        }

        public final String getLastForce() {
            return this.lastForce;
        }

        public final String getMd5() {
            return this.md5;
        }

        public final String getName() {
            return this.name;
        }

        public final String getStartTime() {
            return this.startTime;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getTargetSize() {
            return this.targetSize;
        }

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public final String getUpdateUrl() {
            return this.updateUrl;
        }

        public final String getUpdateUser() {
            return this.updateUser;
        }

        public final String getUpgradeInfo() {
            return this.upgradeInfo;
        }

        public final String getWgtUrl() {
            return this.wgtUrl;
        }

        public int hashCode() {
            String str = this.androidurl;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.app1Name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.app1Url;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.app1Website;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.app2Name;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.app2Url;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.app2Website;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.appServerVersion;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.client;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.codeServerVersion;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.contex;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.context;
            int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.createUser;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.deleted;
            int hashCode14 = (hashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
            String str15 = this.description;
            int hashCode15 = (hashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
            String str16 = this.endTime;
            int hashCode16 = (((hashCode15 + (str16 != null ? str16.hashCode() : 0)) * 31) + this.f426id) * 31;
            String str17 = this.iosurl;
            int hashCode17 = (hashCode16 + (str17 != null ? str17.hashCode() : 0)) * 31;
            String str18 = this.isUpdate;
            int hashCode18 = (hashCode17 + (str18 != null ? str18.hashCode() : 0)) * 31;
            String str19 = this.lastForce;
            int hashCode19 = (hashCode18 + (str19 != null ? str19.hashCode() : 0)) * 31;
            String str20 = this.md5;
            int hashCode20 = (hashCode19 + (str20 != null ? str20.hashCode() : 0)) * 31;
            String str21 = this.name;
            int hashCode21 = (hashCode20 + (str21 != null ? str21.hashCode() : 0)) * 31;
            String str22 = this.startTime;
            int hashCode22 = (hashCode21 + (str22 != null ? str22.hashCode() : 0)) * 31;
            String str23 = this.status;
            int hashCode23 = (hashCode22 + (str23 != null ? str23.hashCode() : 0)) * 31;
            String str24 = this.targetSize;
            int hashCode24 = (hashCode23 + (str24 != null ? str24.hashCode() : 0)) * 31;
            String str25 = this.updateTime;
            int hashCode25 = (hashCode24 + (str25 != null ? str25.hashCode() : 0)) * 31;
            String str26 = this.updateUrl;
            int hashCode26 = (hashCode25 + (str26 != null ? str26.hashCode() : 0)) * 31;
            String str27 = this.updateUser;
            int hashCode27 = (hashCode26 + (str27 != null ? str27.hashCode() : 0)) * 31;
            String str28 = this.upgradeInfo;
            int hashCode28 = (hashCode27 + (str28 != null ? str28.hashCode() : 0)) * 31;
            String str29 = this.wgtUrl;
            if (str29 != null) {
                i = str29.hashCode();
            }
            return hashCode28 + i;
        }

        public final String isUpdate() {
            return this.isUpdate;
        }

        public String toString() {
            return "Getupdateapp(androidurl=" + this.androidurl + ", app1Name=" + this.app1Name + ", app1Url=" + this.app1Url + ", app1Website=" + this.app1Website + ", app2Name=" + this.app2Name + ", app2Url=" + this.app2Url + ", app2Website=" + this.app2Website + ", appServerVersion=" + this.appServerVersion + ", client=" + this.client + ", codeServerVersion=" + this.codeServerVersion + ", contex=" + this.contex + ", context=" + this.context + ", createUser=" + this.createUser + ", deleted=" + this.deleted + ", description=" + this.description + ", endTime=" + this.endTime + ", id=" + this.f426id + ", iosurl=" + this.iosurl + ", isUpdate=" + this.isUpdate + ", lastForce=" + this.lastForce + ", md5=" + this.md5 + ", name=" + this.name + ", startTime=" + this.startTime + ", status=" + this.status + ", targetSize=" + this.targetSize + ", updateTime=" + this.updateTime + ", updateUrl=" + this.updateUrl + ", updateUser=" + this.updateUser + ", upgradeInfo=" + this.upgradeInfo + ", wgtUrl=" + this.wgtUrl + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class MultiChannelConf {
        public final String createTime;
        public final String createUser;
        public final String deleted;
        public final List<String> fictionList;

        /* renamed from: id */
        public final String f427id;
        public final String localhostFiction;
        public final String localhostM3u8;
        public final String localhostPicture;
        public final String localhostTs;
        public final List<String> m3u8List;
        public final List<String> pictureList;
        public final String state;
        public final List<String> tsList;
        public final String type;
        public final String updateTime;
        public final String updateUser;

        public MultiChannelConf(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, String str7, String str8, List<String> list2, List<String> list3, String str9, List<String> list4, String str10, String str11, String str12) {
            C1907tw.OooO0o0(str, "createTime");
            C1907tw.OooO0o0(str2, "createUser");
            C1907tw.OooO0o0(str3, "deleted");
            C1907tw.OooO0o0(list, "fictionList");
            C1907tw.OooO0o0(str4, "id");
            C1907tw.OooO0o0(str5, "localhostFiction");
            C1907tw.OooO0o0(str6, "localhostM3u8");
            C1907tw.OooO0o0(str7, "localhostPicture");
            C1907tw.OooO0o0(str8, "localhostTs");
            C1907tw.OooO0o0(list2, "m3u8List");
            C1907tw.OooO0o0(list3, "pictureList");
            C1907tw.OooO0o0(str9, DefaultDownloadIndex.COLUMN_STATE);
            C1907tw.OooO0o0(list4, "tsList");
            C1907tw.OooO0o0(str10, "type");
            C1907tw.OooO0o0(str11, "updateTime");
            C1907tw.OooO0o0(str12, "updateUser");
            this.createTime = str;
            this.createUser = str2;
            this.deleted = str3;
            this.fictionList = list;
            this.f427id = str4;
            this.localhostFiction = str5;
            this.localhostM3u8 = str6;
            this.localhostPicture = str7;
            this.localhostTs = str8;
            this.m3u8List = list2;
            this.pictureList = list3;
            this.state = str9;
            this.tsList = list4;
            this.type = str10;
            this.updateTime = str11;
            this.updateUser = str12;
        }

        public final String component1() {
            return this.createTime;
        }

        public final List<String> component10() {
            return this.m3u8List;
        }

        public final List<String> component11() {
            return this.pictureList;
        }

        public final String component12() {
            return this.state;
        }

        public final List<String> component13() {
            return this.tsList;
        }

        public final String component14() {
            return this.type;
        }

        public final String component15() {
            return this.updateTime;
        }

        public final String component16() {
            return this.updateUser;
        }

        public final String component2() {
            return this.createUser;
        }

        public final String component3() {
            return this.deleted;
        }

        public final List<String> component4() {
            return this.fictionList;
        }

        public final String component5() {
            return this.f427id;
        }

        public final String component6() {
            return this.localhostFiction;
        }

        public final String component7() {
            return this.localhostM3u8;
        }

        public final String component8() {
            return this.localhostPicture;
        }

        public final String component9() {
            return this.localhostTs;
        }

        public final MultiChannelConf copy(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, String str7, String str8, List<String> list2, List<String> list3, String str9, List<String> list4, String str10, String str11, String str12) {
            C1907tw.OooO0o0(str, "createTime");
            C1907tw.OooO0o0(str2, "createUser");
            C1907tw.OooO0o0(str3, "deleted");
            C1907tw.OooO0o0(list, "fictionList");
            C1907tw.OooO0o0(str4, "id");
            C1907tw.OooO0o0(str5, "localhostFiction");
            C1907tw.OooO0o0(str6, "localhostM3u8");
            C1907tw.OooO0o0(str7, "localhostPicture");
            C1907tw.OooO0o0(str8, "localhostTs");
            C1907tw.OooO0o0(list2, "m3u8List");
            C1907tw.OooO0o0(list3, "pictureList");
            C1907tw.OooO0o0(str9, DefaultDownloadIndex.COLUMN_STATE);
            C1907tw.OooO0o0(list4, "tsList");
            C1907tw.OooO0o0(str10, "type");
            C1907tw.OooO0o0(str11, "updateTime");
            C1907tw.OooO0o0(str12, "updateUser");
            return new MultiChannelConf(str, str2, str3, list, str4, str5, str6, str7, str8, list2, list3, str9, list4, str10, str11, str12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiChannelConf)) {
                return false;
            }
            MultiChannelConf multiChannelConf = (MultiChannelConf) obj;
            return C1907tw.OooO00o(this.createTime, multiChannelConf.createTime) && C1907tw.OooO00o(this.createUser, multiChannelConf.createUser) && C1907tw.OooO00o(this.deleted, multiChannelConf.deleted) && C1907tw.OooO00o(this.fictionList, multiChannelConf.fictionList) && C1907tw.OooO00o(this.f427id, multiChannelConf.f427id) && C1907tw.OooO00o(this.localhostFiction, multiChannelConf.localhostFiction) && C1907tw.OooO00o(this.localhostM3u8, multiChannelConf.localhostM3u8) && C1907tw.OooO00o(this.localhostPicture, multiChannelConf.localhostPicture) && C1907tw.OooO00o(this.localhostTs, multiChannelConf.localhostTs) && C1907tw.OooO00o(this.m3u8List, multiChannelConf.m3u8List) && C1907tw.OooO00o(this.pictureList, multiChannelConf.pictureList) && C1907tw.OooO00o(this.state, multiChannelConf.state) && C1907tw.OooO00o(this.tsList, multiChannelConf.tsList) && C1907tw.OooO00o(this.type, multiChannelConf.type) && C1907tw.OooO00o(this.updateTime, multiChannelConf.updateTime) && C1907tw.OooO00o(this.updateUser, multiChannelConf.updateUser);
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final String getCreateUser() {
            return this.createUser;
        }

        public final String getDeleted() {
            return this.deleted;
        }

        public final List<String> getFictionList() {
            return this.fictionList;
        }

        public final String getId() {
            return this.f427id;
        }

        public final String getLocalhostFiction() {
            return this.localhostFiction;
        }

        public final String getLocalhostM3u8() {
            return this.localhostM3u8;
        }

        public final String getLocalhostPicture() {
            return this.localhostPicture;
        }

        public final String getLocalhostTs() {
            return this.localhostTs;
        }

        public final List<String> getM3u8List() {
            return this.m3u8List;
        }

        public final List<String> getPictureList() {
            return this.pictureList;
        }

        public final String getState() {
            return this.state;
        }

        public final List<String> getTsList() {
            return this.tsList;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public final String getUpdateUser() {
            return this.updateUser;
        }

        public int hashCode() {
            String str = this.createTime;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.createUser;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.deleted;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            List<String> list = this.fictionList;
            int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            String str4 = this.f427id;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.localhostFiction;
            int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.localhostM3u8;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.localhostPicture;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.localhostTs;
            int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
            List<String> list2 = this.m3u8List;
            int hashCode10 = (hashCode9 + (list2 != null ? list2.hashCode() : 0)) * 31;
            List<String> list3 = this.pictureList;
            int hashCode11 = (hashCode10 + (list3 != null ? list3.hashCode() : 0)) * 31;
            String str9 = this.state;
            int hashCode12 = (hashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31;
            List<String> list4 = this.tsList;
            int hashCode13 = (hashCode12 + (list4 != null ? list4.hashCode() : 0)) * 31;
            String str10 = this.type;
            int hashCode14 = (hashCode13 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.updateTime;
            int hashCode15 = (hashCode14 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.updateUser;
            if (str12 != null) {
                i = str12.hashCode();
            }
            return hashCode15 + i;
        }

        public String toString() {
            return "MultiChannelConf(createTime=" + this.createTime + ", createUser=" + this.createUser + ", deleted=" + this.deleted + ", fictionList=" + this.fictionList + ", id=" + this.f427id + ", localhostFiction=" + this.localhostFiction + ", localhostM3u8=" + this.localhostM3u8 + ", localhostPicture=" + this.localhostPicture + ", localhostTs=" + this.localhostTs + ", m3u8List=" + this.m3u8List + ", pictureList=" + this.pictureList + ", state=" + this.state + ", tsList=" + this.tsList + ", type=" + this.type + ", updateTime=" + this.updateTime + ", updateUser=" + this.updateUser + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class NewMultiChannel {
        public final String defaultRoute;

        /* renamed from: id */
        public final String f428id;
        public final String routeName;
        public final String state;
        public final String urlFiction;
        public final String urlM3u8;
        public final String urlPicture;
        public final String urlTs;

        public NewMultiChannel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            C1907tw.OooO0o0(str, "defaultRoute");
            C1907tw.OooO0o0(str2, "id");
            C1907tw.OooO0o0(str3, "routeName");
            C1907tw.OooO0o0(str4, DefaultDownloadIndex.COLUMN_STATE);
            C1907tw.OooO0o0(str5, "urlFiction");
            C1907tw.OooO0o0(str6, "urlM3u8");
            C1907tw.OooO0o0(str7, "urlPicture");
            C1907tw.OooO0o0(str8, "urlTs");
            this.defaultRoute = str;
            this.f428id = str2;
            this.routeName = str3;
            this.state = str4;
            this.urlFiction = str5;
            this.urlM3u8 = str6;
            this.urlPicture = str7;
            this.urlTs = str8;
        }

        public final String component1() {
            return this.defaultRoute;
        }

        public final String component2() {
            return this.f428id;
        }

        public final String component3() {
            return this.routeName;
        }

        public final String component4() {
            return this.state;
        }

        public final String component5() {
            return this.urlFiction;
        }

        public final String component6() {
            return this.urlM3u8;
        }

        public final String component7() {
            return this.urlPicture;
        }

        public final String component8() {
            return this.urlTs;
        }

        public final NewMultiChannel copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            C1907tw.OooO0o0(str, "defaultRoute");
            C1907tw.OooO0o0(str2, "id");
            C1907tw.OooO0o0(str3, "routeName");
            C1907tw.OooO0o0(str4, DefaultDownloadIndex.COLUMN_STATE);
            C1907tw.OooO0o0(str5, "urlFiction");
            C1907tw.OooO0o0(str6, "urlM3u8");
            C1907tw.OooO0o0(str7, "urlPicture");
            C1907tw.OooO0o0(str8, "urlTs");
            return new NewMultiChannel(str, str2, str3, str4, str5, str6, str7, str8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NewMultiChannel)) {
                return false;
            }
            NewMultiChannel newMultiChannel = (NewMultiChannel) obj;
            return C1907tw.OooO00o(this.defaultRoute, newMultiChannel.defaultRoute) && C1907tw.OooO00o(this.f428id, newMultiChannel.f428id) && C1907tw.OooO00o(this.routeName, newMultiChannel.routeName) && C1907tw.OooO00o(this.state, newMultiChannel.state) && C1907tw.OooO00o(this.urlFiction, newMultiChannel.urlFiction) && C1907tw.OooO00o(this.urlM3u8, newMultiChannel.urlM3u8) && C1907tw.OooO00o(this.urlPicture, newMultiChannel.urlPicture) && C1907tw.OooO00o(this.urlTs, newMultiChannel.urlTs);
        }

        public final String getDefaultRoute() {
            return this.defaultRoute;
        }

        public final String getId() {
            return this.f428id;
        }

        public final String getRouteName() {
            return this.routeName;
        }

        public final String getState() {
            return this.state;
        }

        public final String getUrlFiction() {
            return this.urlFiction;
        }

        public final String getUrlM3u8() {
            return this.urlM3u8;
        }

        public final String getUrlPicture() {
            return this.urlPicture;
        }

        public final String getUrlTs() {
            return this.urlTs;
        }

        public int hashCode() {
            String str = this.defaultRoute;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f428id;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.routeName;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.state;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.urlFiction;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.urlM3u8;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.urlPicture;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.urlTs;
            if (str8 != null) {
                i = str8.hashCode();
            }
            return hashCode7 + i;
        }

        public String toString() {
            return "NewMultiChannel(defaultRoute=" + this.defaultRoute + ", id=" + this.f428id + ", routeName=" + this.routeName + ", state=" + this.state + ", urlFiction=" + this.urlFiction + ", urlM3u8=" + this.urlM3u8 + ", urlPicture=" + this.urlPicture + ", urlTs=" + this.urlTs + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class Notice {
        public final String content;
        public final String createTime;
        public final String createUser;
        public final String deleted;
        public final String noticeId;
        public final String status;
        public final String title;
        public final String type;
        public final String updateTime;
        public final String updateUser;

        public Notice(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "createTime");
            C1907tw.OooO0o0(str3, "createUser");
            C1907tw.OooO0o0(str4, "deleted");
            C1907tw.OooO0o0(str5, "noticeId");
            C1907tw.OooO0o0(str6, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str7, "title");
            C1907tw.OooO0o0(str8, "type");
            C1907tw.OooO0o0(str9, "updateTime");
            C1907tw.OooO0o0(str10, "updateUser");
            this.content = str;
            this.createTime = str2;
            this.createUser = str3;
            this.deleted = str4;
            this.noticeId = str5;
            this.status = str6;
            this.title = str7;
            this.type = str8;
            this.updateTime = str9;
            this.updateUser = str10;
        }

        public final String component1() {
            return this.content;
        }

        public final String component10() {
            return this.updateUser;
        }

        public final String component2() {
            return this.createTime;
        }

        public final String component3() {
            return this.createUser;
        }

        public final String component4() {
            return this.deleted;
        }

        public final String component5() {
            return this.noticeId;
        }

        public final String component6() {
            return this.status;
        }

        public final String component7() {
            return this.title;
        }

        public final String component8() {
            return this.type;
        }

        public final String component9() {
            return this.updateTime;
        }

        public final Notice copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "createTime");
            C1907tw.OooO0o0(str3, "createUser");
            C1907tw.OooO0o0(str4, "deleted");
            C1907tw.OooO0o0(str5, "noticeId");
            C1907tw.OooO0o0(str6, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str7, "title");
            C1907tw.OooO0o0(str8, "type");
            C1907tw.OooO0o0(str9, "updateTime");
            C1907tw.OooO0o0(str10, "updateUser");
            return new Notice(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Notice)) {
                return false;
            }
            Notice notice = (Notice) obj;
            return C1907tw.OooO00o(this.content, notice.content) && C1907tw.OooO00o(this.createTime, notice.createTime) && C1907tw.OooO00o(this.createUser, notice.createUser) && C1907tw.OooO00o(this.deleted, notice.deleted) && C1907tw.OooO00o(this.noticeId, notice.noticeId) && C1907tw.OooO00o(this.status, notice.status) && C1907tw.OooO00o(this.title, notice.title) && C1907tw.OooO00o(this.type, notice.type) && C1907tw.OooO00o(this.updateTime, notice.updateTime) && C1907tw.OooO00o(this.updateUser, notice.updateUser);
        }

        public final String getContent() {
            return this.content;
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final String getCreateUser() {
            return this.createUser;
        }

        public final String getDeleted() {
            return this.deleted;
        }

        public final String getNoticeId() {
            return this.noticeId;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public final String getUpdateUser() {
            return this.updateUser;
        }

        public int hashCode() {
            String str = this.content;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.createTime;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.createUser;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.deleted;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.noticeId;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.status;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.title;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.type;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.updateTime;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.updateUser;
            if (str10 != null) {
                i = str10.hashCode();
            }
            return hashCode9 + i;
        }

        public String toString() {
            return "Notice(content=" + this.content + ", createTime=" + this.createTime + ", createUser=" + this.createUser + ", deleted=" + this.deleted + ", noticeId=" + this.noticeId + ", status=" + this.status + ", title=" + this.title + ", type=" + this.type + ", updateTime=" + this.updateTime + ", updateUser=" + this.updateUser + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class SysApisite {
        public final String connect;

        /* renamed from: id */
        public final String f429id;

        /* renamed from: ip */
        public final String f430ip;
        public final String location;
        public final String memo;
        public final String state;
        public final String type;

        public SysApisite(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            C1907tw.OooO0o0(str, "connect");
            C1907tw.OooO0o0(str2, "id");
            C1907tw.OooO0o0(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
            C1907tw.OooO0o0(str4, "location");
            C1907tw.OooO0o0(str5, "memo");
            C1907tw.OooO0o0(str6, DefaultDownloadIndex.COLUMN_STATE);
            C1907tw.OooO0o0(str7, "type");
            this.connect = str;
            this.f429id = str2;
            this.f430ip = str3;
            this.location = str4;
            this.memo = str5;
            this.state = str6;
            this.type = str7;
        }

        public static /* synthetic */ SysApisite copy$default(SysApisite sysApisite, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sysApisite.connect;
            }
            if ((i & 2) != 0) {
                str2 = sysApisite.f429id;
            }
            String str8 = str2;
            if ((i & 4) != 0) {
                str3 = sysApisite.f430ip;
            }
            String str9 = str3;
            if ((i & 8) != 0) {
                str4 = sysApisite.location;
            }
            String str10 = str4;
            if ((i & 16) != 0) {
                str5 = sysApisite.memo;
            }
            String str11 = str5;
            if ((i & 32) != 0) {
                str6 = sysApisite.state;
            }
            String str12 = str6;
            if ((i & 64) != 0) {
                str7 = sysApisite.type;
            }
            return sysApisite.copy(str, str8, str9, str10, str11, str12, str7);
        }

        public final String component1() {
            return this.connect;
        }

        public final String component2() {
            return this.f429id;
        }

        public final String component3() {
            return this.f430ip;
        }

        public final String component4() {
            return this.location;
        }

        public final String component5() {
            return this.memo;
        }

        public final String component6() {
            return this.state;
        }

        public final String component7() {
            return this.type;
        }

        public final SysApisite copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            C1907tw.OooO0o0(str, "connect");
            C1907tw.OooO0o0(str2, "id");
            C1907tw.OooO0o0(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
            C1907tw.OooO0o0(str4, "location");
            C1907tw.OooO0o0(str5, "memo");
            C1907tw.OooO0o0(str6, DefaultDownloadIndex.COLUMN_STATE);
            C1907tw.OooO0o0(str7, "type");
            return new SysApisite(str, str2, str3, str4, str5, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SysApisite)) {
                return false;
            }
            SysApisite sysApisite = (SysApisite) obj;
            return C1907tw.OooO00o(this.connect, sysApisite.connect) && C1907tw.OooO00o(this.f429id, sysApisite.f429id) && C1907tw.OooO00o(this.f430ip, sysApisite.f430ip) && C1907tw.OooO00o(this.location, sysApisite.location) && C1907tw.OooO00o(this.memo, sysApisite.memo) && C1907tw.OooO00o(this.state, sysApisite.state) && C1907tw.OooO00o(this.type, sysApisite.type);
        }

        public final String getConnect() {
            return this.connect;
        }

        public final String getId() {
            return this.f429id;
        }

        public final String getIp() {
            return this.f430ip;
        }

        public final String getLocation() {
            return this.location;
        }

        public final String getMemo() {
            return this.memo;
        }

        public final String getState() {
            return this.state;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.connect;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f429id;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f430ip;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.location;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.memo;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.state;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.type;
            if (str7 != null) {
                i = str7.hashCode();
            }
            return hashCode6 + i;
        }

        public String toString() {
            return "SysApisite(connect=" + this.connect + ", id=" + this.f429id + ", ip=" + this.f430ip + ", location=" + this.location + ", memo=" + this.memo + ", state=" + this.state + ", type=" + this.type + ")";
        }
    }

    public ConfigEntity(AppMenuResult appMenuResult, List<AppMenuResult> list, Appconfig appconfig, String str, String str2, List<GetAdvertisement> list2, GetIsCanLookCompetiveCount getIsCanLookCompetiveCount, List<? extends Object> list3, GetWebsite getWebsite, Getupdateapp getupdateapp, String str3, String str4, String str5, List<MultiChannelConf> list4, List<NewMultiChannel> list5, List<Notice> list6, String str6, List<SysApisite> list7) {
        C1907tw.OooO0o0(appMenuResult, "appMenuResult");
        C1907tw.OooO0o0(list, "appMenuResultList");
        C1907tw.OooO0o0(appconfig, "appconfig");
        C1907tw.OooO0o0(str, "autoDisappear");
        C1907tw.OooO0o0(str2, "coercivenessSec");
        C1907tw.OooO0o0(list2, "getAdvertisement");
        C1907tw.OooO0o0(getIsCanLookCompetiveCount, "getIsCanLookCompetiveCount");
        C1907tw.OooO0o0(list3, "getSpecialTopic");
        C1907tw.OooO0o0(getWebsite, "getWebsite");
        C1907tw.OooO0o0(getupdateapp, "getupdateapp");
        C1907tw.OooO0o0(str3, "ifCanPass");
        C1907tw.OooO0o0(str4, "ifCanPassSP");
        C1907tw.OooO0o0(str5, "ifPzOpen");
        C1907tw.OooO0o0(list4, "multiChannelConf");
        C1907tw.OooO0o0(list5, "newMultiChannel");
        C1907tw.OooO0o0(list6, "notices");
        C1907tw.OooO0o0(str6, "playTime");
        C1907tw.OooO0o0(list7, "sysApisite");
        this.appMenuResult = appMenuResult;
        this.appMenuResultList = list;
        this.appconfig = appconfig;
        this.autoDisappear = str;
        this.coercivenessSec = str2;
        this.getAdvertisement = list2;
        this.getIsCanLookCompetiveCount = getIsCanLookCompetiveCount;
        this.getSpecialTopic = list3;
        this.getWebsite = getWebsite;
        this.getupdateapp = getupdateapp;
        this.ifCanPass = str3;
        this.ifCanPassSP = str4;
        this.ifPzOpen = str5;
        this.multiChannelConf = list4;
        this.newMultiChannel = list5;
        this.notices = list6;
        this.playTime = str6;
        this.sysApisite = list7;
    }

    public final AppMenuResult component1() {
        return this.appMenuResult;
    }

    public final Getupdateapp component10() {
        return this.getupdateapp;
    }

    public final String component11() {
        return this.ifCanPass;
    }

    public final String component12() {
        return this.ifCanPassSP;
    }

    public final String component13() {
        return this.ifPzOpen;
    }

    public final List<MultiChannelConf> component14() {
        return this.multiChannelConf;
    }

    public final List<NewMultiChannel> component15() {
        return this.newMultiChannel;
    }

    public final List<Notice> component16() {
        return this.notices;
    }

    public final String component17() {
        return this.playTime;
    }

    public final List<SysApisite> component18() {
        return this.sysApisite;
    }

    public final List<AppMenuResult> component2() {
        return this.appMenuResultList;
    }

    public final Appconfig component3() {
        return this.appconfig;
    }

    public final String component4() {
        return this.autoDisappear;
    }

    public final String component5() {
        return this.coercivenessSec;
    }

    public final List<GetAdvertisement> component6() {
        return this.getAdvertisement;
    }

    public final GetIsCanLookCompetiveCount component7() {
        return this.getIsCanLookCompetiveCount;
    }

    public final List<Object> component8() {
        return this.getSpecialTopic;
    }

    public final GetWebsite component9() {
        return this.getWebsite;
    }

    public final ConfigEntity copy(AppMenuResult appMenuResult, List<AppMenuResult> list, Appconfig appconfig, String str, String str2, List<GetAdvertisement> list2, GetIsCanLookCompetiveCount getIsCanLookCompetiveCount, List<? extends Object> list3, GetWebsite getWebsite, Getupdateapp getupdateapp, String str3, String str4, String str5, List<MultiChannelConf> list4, List<NewMultiChannel> list5, List<Notice> list6, String str6, List<SysApisite> list7) {
        C1907tw.OooO0o0(appMenuResult, "appMenuResult");
        C1907tw.OooO0o0(list, "appMenuResultList");
        C1907tw.OooO0o0(appconfig, "appconfig");
        C1907tw.OooO0o0(str, "autoDisappear");
        C1907tw.OooO0o0(str2, "coercivenessSec");
        C1907tw.OooO0o0(list2, "getAdvertisement");
        C1907tw.OooO0o0(getIsCanLookCompetiveCount, "getIsCanLookCompetiveCount");
        C1907tw.OooO0o0(list3, "getSpecialTopic");
        C1907tw.OooO0o0(getWebsite, "getWebsite");
        C1907tw.OooO0o0(getupdateapp, "getupdateapp");
        C1907tw.OooO0o0(str3, "ifCanPass");
        C1907tw.OooO0o0(str4, "ifCanPassSP");
        C1907tw.OooO0o0(str5, "ifPzOpen");
        C1907tw.OooO0o0(list4, "multiChannelConf");
        C1907tw.OooO0o0(list5, "newMultiChannel");
        C1907tw.OooO0o0(list6, "notices");
        C1907tw.OooO0o0(str6, "playTime");
        C1907tw.OooO0o0(list7, "sysApisite");
        return new ConfigEntity(appMenuResult, list, appconfig, str, str2, list2, getIsCanLookCompetiveCount, list3, getWebsite, getupdateapp, str3, str4, str5, list4, list5, list6, str6, list7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigEntity)) {
            return false;
        }
        ConfigEntity configEntity = (ConfigEntity) obj;
        return C1907tw.OooO00o(this.appMenuResult, configEntity.appMenuResult) && C1907tw.OooO00o(this.appMenuResultList, configEntity.appMenuResultList) && C1907tw.OooO00o(this.appconfig, configEntity.appconfig) && C1907tw.OooO00o(this.autoDisappear, configEntity.autoDisappear) && C1907tw.OooO00o(this.coercivenessSec, configEntity.coercivenessSec) && C1907tw.OooO00o(this.getAdvertisement, configEntity.getAdvertisement) && C1907tw.OooO00o(this.getIsCanLookCompetiveCount, configEntity.getIsCanLookCompetiveCount) && C1907tw.OooO00o(this.getSpecialTopic, configEntity.getSpecialTopic) && C1907tw.OooO00o(this.getWebsite, configEntity.getWebsite) && C1907tw.OooO00o(this.getupdateapp, configEntity.getupdateapp) && C1907tw.OooO00o(this.ifCanPass, configEntity.ifCanPass) && C1907tw.OooO00o(this.ifCanPassSP, configEntity.ifCanPassSP) && C1907tw.OooO00o(this.ifPzOpen, configEntity.ifPzOpen) && C1907tw.OooO00o(this.multiChannelConf, configEntity.multiChannelConf) && C1907tw.OooO00o(this.newMultiChannel, configEntity.newMultiChannel) && C1907tw.OooO00o(this.notices, configEntity.notices) && C1907tw.OooO00o(this.playTime, configEntity.playTime) && C1907tw.OooO00o(this.sysApisite, configEntity.sysApisite);
    }

    public final AppMenuResult getAppMenuResult() {
        return this.appMenuResult;
    }

    public final List<AppMenuResult> getAppMenuResultList() {
        return this.appMenuResultList;
    }

    public final Appconfig getAppconfig() {
        return this.appconfig;
    }

    public final String getAutoDisappear() {
        return this.autoDisappear;
    }

    public final String getCoercivenessSec() {
        return this.coercivenessSec;
    }

    public final List<GetAdvertisement> getGetAdvertisement() {
        return this.getAdvertisement;
    }

    public final GetIsCanLookCompetiveCount getGetIsCanLookCompetiveCount() {
        return this.getIsCanLookCompetiveCount;
    }

    public final List<Object> getGetSpecialTopic() {
        return this.getSpecialTopic;
    }

    public final GetWebsite getGetWebsite() {
        return this.getWebsite;
    }

    public final Getupdateapp getGetupdateapp() {
        return this.getupdateapp;
    }

    public final String getIfCanPass() {
        return this.ifCanPass;
    }

    public final String getIfCanPassSP() {
        return this.ifCanPassSP;
    }

    public final String getIfPzOpen() {
        return this.ifPzOpen;
    }

    public final List<MultiChannelConf> getMultiChannelConf() {
        return this.multiChannelConf;
    }

    public final List<NewMultiChannel> getNewMultiChannel() {
        return this.newMultiChannel;
    }

    public final List<Notice> getNotices() {
        return this.notices;
    }

    public final String getPlayTime() {
        return this.playTime;
    }

    public final List<SysApisite> getSysApisite() {
        return this.sysApisite;
    }

    public int hashCode() {
        AppMenuResult appMenuResult = this.appMenuResult;
        int i = 0;
        int hashCode = (appMenuResult != null ? appMenuResult.hashCode() : 0) * 31;
        List<AppMenuResult> list = this.appMenuResultList;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        Appconfig appconfig = this.appconfig;
        int hashCode3 = (hashCode2 + (appconfig != null ? appconfig.hashCode() : 0)) * 31;
        String str = this.autoDisappear;
        int hashCode4 = (hashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.coercivenessSec;
        int hashCode5 = (hashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<GetAdvertisement> list2 = this.getAdvertisement;
        int hashCode6 = (hashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
        GetIsCanLookCompetiveCount getIsCanLookCompetiveCount = this.getIsCanLookCompetiveCount;
        int hashCode7 = (hashCode6 + (getIsCanLookCompetiveCount != null ? getIsCanLookCompetiveCount.hashCode() : 0)) * 31;
        List<Object> list3 = this.getSpecialTopic;
        int hashCode8 = (hashCode7 + (list3 != null ? list3.hashCode() : 0)) * 31;
        GetWebsite getWebsite = this.getWebsite;
        int hashCode9 = (hashCode8 + (getWebsite != null ? getWebsite.hashCode() : 0)) * 31;
        Getupdateapp getupdateapp = this.getupdateapp;
        int hashCode10 = (hashCode9 + (getupdateapp != null ? getupdateapp.hashCode() : 0)) * 31;
        String str3 = this.ifCanPass;
        int hashCode11 = (hashCode10 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.ifCanPassSP;
        int hashCode12 = (hashCode11 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.ifPzOpen;
        int hashCode13 = (hashCode12 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<MultiChannelConf> list4 = this.multiChannelConf;
        int hashCode14 = (hashCode13 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<NewMultiChannel> list5 = this.newMultiChannel;
        int hashCode15 = (hashCode14 + (list5 != null ? list5.hashCode() : 0)) * 31;
        List<Notice> list6 = this.notices;
        int hashCode16 = (hashCode15 + (list6 != null ? list6.hashCode() : 0)) * 31;
        String str6 = this.playTime;
        int hashCode17 = (hashCode16 + (str6 != null ? str6.hashCode() : 0)) * 31;
        List<SysApisite> list7 = this.sysApisite;
        if (list7 != null) {
            i = list7.hashCode();
        }
        return hashCode17 + i;
    }

    public String toString() {
        return "ConfigEntity(appMenuResult=" + this.appMenuResult + ", appMenuResultList=" + this.appMenuResultList + ", appconfig=" + this.appconfig + ", autoDisappear=" + this.autoDisappear + ", coercivenessSec=" + this.coercivenessSec + ", getAdvertisement=" + this.getAdvertisement + ", getIsCanLookCompetiveCount=" + this.getIsCanLookCompetiveCount + ", getSpecialTopic=" + this.getSpecialTopic + ", getWebsite=" + this.getWebsite + ", getupdateapp=" + this.getupdateapp + ", ifCanPass=" + this.ifCanPass + ", ifCanPassSP=" + this.ifCanPassSP + ", ifPzOpen=" + this.ifPzOpen + ", multiChannelConf=" + this.multiChannelConf + ", newMultiChannel=" + this.newMultiChannel + ", notices=" + this.notices + ", playTime=" + this.playTime + ", sysApisite=" + this.sysApisite + ")";
    }
}
