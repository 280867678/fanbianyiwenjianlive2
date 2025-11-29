package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class NewVideoBean {
    public final List<Data> data;
    public final String domain;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final String recommendDate;
        public final List<Video> videos;

        /* loaded from: classes4.dex */
        public static final class Video {
            public final Object adInfo;
            public final int commentNum;
            public final List<String> coverImg;
            public final String createdAt;
            public final int fakeLikes;
            public final Object gifCoverImg;
            public final int height;
            public final Object hotspotId;

            /* renamed from: id */
            public final String f585id;
            public final boolean isAd;
            public final boolean isAttention;
            public final boolean isCurrentVideo;
            public final boolean isLike;
            public final boolean isOpenReward;
            public final boolean isSpecial;
            public final boolean isVideoSerial;
            public final Object kolType;
            public final String logo;
            public final int minReward;
            public final Object newTags;
            public final String nickName;
            public final Object notPass;
            public final boolean pay;
            public final int playTime;
            public final Object previewUrl;
            public final int price;
            public final boolean push;
            public final int realLikes;
            public final int size;
            public final Object startTime;
            public final Object stations;
            public final Object tagTitles;
            public final List<Integer> tags;
            public final String title;
            public final int unlockTotalGold;
            public final int unlockedGold;
            public final String updatedAt;
            public final int uploadType;
            public final int userId;
            public final Object verticalImg;
            public final int videoId;
            public final int videoStatus;
            public final int videoType;
            public final String videoUrl;
            public final int width;

            public Video(Object obj, int i, List<String> list, String str, int i2, Object obj2, int i3, Object obj3, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Object obj4, String str3, int i4, Object obj5, String str4, Object obj6, boolean z8, int i5, Object obj7, int i6, boolean z9, int i7, int i8, Object obj8, Object obj9, Object obj10, List<Integer> list2, String str5, int i9, int i10, String str6, int i11, int i12, Object obj11, int i13, int i14, int i15, String str7, int i16) {
                C1907tw.OooO0o0(obj, "adInfo");
                C1907tw.OooO0o0(list, "coverImg");
                C1907tw.OooO0o0(str, "createdAt");
                C1907tw.OooO0o0(obj2, "gifCoverImg");
                C1907tw.OooO0o0(obj3, "hotspotId");
                C1907tw.OooO0o0(str2, "id");
                C1907tw.OooO0o0(obj4, "kolType");
                C1907tw.OooO0o0(str3, "logo");
                C1907tw.OooO0o0(obj5, "newTags");
                C1907tw.OooO0o0(str4, "nickName");
                C1907tw.OooO0o0(obj6, "notPass");
                C1907tw.OooO0o0(obj7, "previewUrl");
                C1907tw.OooO0o0(obj8, "startTime");
                C1907tw.OooO0o0(obj9, "stations");
                C1907tw.OooO0o0(obj10, "tagTitles");
                C1907tw.OooO0o0(list2, "tags");
                C1907tw.OooO0o0(str5, "title");
                C1907tw.OooO0o0(str6, "updatedAt");
                C1907tw.OooO0o0(obj11, "verticalImg");
                C1907tw.OooO0o0(str7, "videoUrl");
                this.adInfo = obj;
                this.commentNum = i;
                this.coverImg = list;
                this.createdAt = str;
                this.fakeLikes = i2;
                this.gifCoverImg = obj2;
                this.height = i3;
                this.hotspotId = obj3;
                this.f585id = str2;
                this.isAd = z;
                this.isAttention = z2;
                this.isCurrentVideo = z3;
                this.isLike = z4;
                this.isOpenReward = z5;
                this.isSpecial = z6;
                this.isVideoSerial = z7;
                this.kolType = obj4;
                this.logo = str3;
                this.minReward = i4;
                this.newTags = obj5;
                this.nickName = str4;
                this.notPass = obj6;
                this.pay = z8;
                this.playTime = i5;
                this.previewUrl = obj7;
                this.price = i6;
                this.push = z9;
                this.realLikes = i7;
                this.size = i8;
                this.startTime = obj8;
                this.stations = obj9;
                this.tagTitles = obj10;
                this.tags = list2;
                this.title = str5;
                this.unlockTotalGold = i9;
                this.unlockedGold = i10;
                this.updatedAt = str6;
                this.uploadType = i11;
                this.userId = i12;
                this.verticalImg = obj11;
                this.videoId = i13;
                this.videoStatus = i14;
                this.videoType = i15;
                this.videoUrl = str7;
                this.width = i16;
            }

            public final Object component1() {
                return this.adInfo;
            }

            public final boolean component10() {
                return this.isAd;
            }

            public final boolean component11() {
                return this.isAttention;
            }

            public final boolean component12() {
                return this.isCurrentVideo;
            }

            public final boolean component13() {
                return this.isLike;
            }

            public final boolean component14() {
                return this.isOpenReward;
            }

            public final boolean component15() {
                return this.isSpecial;
            }

            public final boolean component16() {
                return this.isVideoSerial;
            }

            public final Object component17() {
                return this.kolType;
            }

            public final String component18() {
                return this.logo;
            }

            public final int component19() {
                return this.minReward;
            }

            public final int component2() {
                return this.commentNum;
            }

            public final Object component20() {
                return this.newTags;
            }

            public final String component21() {
                return this.nickName;
            }

            public final Object component22() {
                return this.notPass;
            }

            public final boolean component23() {
                return this.pay;
            }

            public final int component24() {
                return this.playTime;
            }

            public final Object component25() {
                return this.previewUrl;
            }

            public final int component26() {
                return this.price;
            }

            public final boolean component27() {
                return this.push;
            }

            public final int component28() {
                return this.realLikes;
            }

            public final int component29() {
                return this.size;
            }

            public final List<String> component3() {
                return this.coverImg;
            }

            public final Object component30() {
                return this.startTime;
            }

            public final Object component31() {
                return this.stations;
            }

            public final Object component32() {
                return this.tagTitles;
            }

            public final List<Integer> component33() {
                return this.tags;
            }

            public final String component34() {
                return this.title;
            }

            public final int component35() {
                return this.unlockTotalGold;
            }

            public final int component36() {
                return this.unlockedGold;
            }

            public final String component37() {
                return this.updatedAt;
            }

            public final int component38() {
                return this.uploadType;
            }

            public final int component39() {
                return this.userId;
            }

            public final String component4() {
                return this.createdAt;
            }

            public final Object component40() {
                return this.verticalImg;
            }

            public final int component41() {
                return this.videoId;
            }

            public final int component42() {
                return this.videoStatus;
            }

            public final int component43() {
                return this.videoType;
            }

            public final String component44() {
                return this.videoUrl;
            }

            public final int component45() {
                return this.width;
            }

            public final int component5() {
                return this.fakeLikes;
            }

            public final Object component6() {
                return this.gifCoverImg;
            }

            public final int component7() {
                return this.height;
            }

            public final Object component8() {
                return this.hotspotId;
            }

            public final String component9() {
                return this.f585id;
            }

            public final Video copy(Object obj, int i, List<String> list, String str, int i2, Object obj2, int i3, Object obj3, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Object obj4, String str3, int i4, Object obj5, String str4, Object obj6, boolean z8, int i5, Object obj7, int i6, boolean z9, int i7, int i8, Object obj8, Object obj9, Object obj10, List<Integer> list2, String str5, int i9, int i10, String str6, int i11, int i12, Object obj11, int i13, int i14, int i15, String str7, int i16) {
                C1907tw.OooO0o0(obj, "adInfo");
                C1907tw.OooO0o0(list, "coverImg");
                C1907tw.OooO0o0(str, "createdAt");
                C1907tw.OooO0o0(obj2, "gifCoverImg");
                C1907tw.OooO0o0(obj3, "hotspotId");
                C1907tw.OooO0o0(str2, "id");
                C1907tw.OooO0o0(obj4, "kolType");
                C1907tw.OooO0o0(str3, "logo");
                C1907tw.OooO0o0(obj5, "newTags");
                C1907tw.OooO0o0(str4, "nickName");
                C1907tw.OooO0o0(obj6, "notPass");
                C1907tw.OooO0o0(obj7, "previewUrl");
                C1907tw.OooO0o0(obj8, "startTime");
                C1907tw.OooO0o0(obj9, "stations");
                C1907tw.OooO0o0(obj10, "tagTitles");
                C1907tw.OooO0o0(list2, "tags");
                C1907tw.OooO0o0(str5, "title");
                C1907tw.OooO0o0(str6, "updatedAt");
                C1907tw.OooO0o0(obj11, "verticalImg");
                C1907tw.OooO0o0(str7, "videoUrl");
                return new Video(obj, i, list, str, i2, obj2, i3, obj3, str2, z, z2, z3, z4, z5, z6, z7, obj4, str3, i4, obj5, str4, obj6, z8, i5, obj7, i6, z9, i7, i8, obj8, obj9, obj10, list2, str5, i9, i10, str6, i11, i12, obj11, i13, i14, i15, str7, i16);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Video)) {
                    return false;
                }
                Video video = (Video) obj;
                return C1907tw.OooO00o(this.adInfo, video.adInfo) && this.commentNum == video.commentNum && C1907tw.OooO00o(this.coverImg, video.coverImg) && C1907tw.OooO00o(this.createdAt, video.createdAt) && this.fakeLikes == video.fakeLikes && C1907tw.OooO00o(this.gifCoverImg, video.gifCoverImg) && this.height == video.height && C1907tw.OooO00o(this.hotspotId, video.hotspotId) && C1907tw.OooO00o(this.f585id, video.f585id) && this.isAd == video.isAd && this.isAttention == video.isAttention && this.isCurrentVideo == video.isCurrentVideo && this.isLike == video.isLike && this.isOpenReward == video.isOpenReward && this.isSpecial == video.isSpecial && this.isVideoSerial == video.isVideoSerial && C1907tw.OooO00o(this.kolType, video.kolType) && C1907tw.OooO00o(this.logo, video.logo) && this.minReward == video.minReward && C1907tw.OooO00o(this.newTags, video.newTags) && C1907tw.OooO00o(this.nickName, video.nickName) && C1907tw.OooO00o(this.notPass, video.notPass) && this.pay == video.pay && this.playTime == video.playTime && C1907tw.OooO00o(this.previewUrl, video.previewUrl) && this.price == video.price && this.push == video.push && this.realLikes == video.realLikes && this.size == video.size && C1907tw.OooO00o(this.startTime, video.startTime) && C1907tw.OooO00o(this.stations, video.stations) && C1907tw.OooO00o(this.tagTitles, video.tagTitles) && C1907tw.OooO00o(this.tags, video.tags) && C1907tw.OooO00o(this.title, video.title) && this.unlockTotalGold == video.unlockTotalGold && this.unlockedGold == video.unlockedGold && C1907tw.OooO00o(this.updatedAt, video.updatedAt) && this.uploadType == video.uploadType && this.userId == video.userId && C1907tw.OooO00o(this.verticalImg, video.verticalImg) && this.videoId == video.videoId && this.videoStatus == video.videoStatus && this.videoType == video.videoType && C1907tw.OooO00o(this.videoUrl, video.videoUrl) && this.width == video.width;
            }

            public final Object getAdInfo() {
                return this.adInfo;
            }

            public final int getCommentNum() {
                return this.commentNum;
            }

            public final List<String> getCoverImg() {
                return this.coverImg;
            }

            public final String getCreatedAt() {
                return this.createdAt;
            }

            public final int getFakeLikes() {
                return this.fakeLikes;
            }

            public final Object getGifCoverImg() {
                return this.gifCoverImg;
            }

            public final int getHeight() {
                return this.height;
            }

            public final Object getHotspotId() {
                return this.hotspotId;
            }

            public final String getId() {
                return this.f585id;
            }

            public final Object getKolType() {
                return this.kolType;
            }

            public final String getLogo() {
                return this.logo;
            }

            public final int getMinReward() {
                return this.minReward;
            }

            public final Object getNewTags() {
                return this.newTags;
            }

            public final String getNickName() {
                return this.nickName;
            }

            public final Object getNotPass() {
                return this.notPass;
            }

            public final boolean getPay() {
                return this.pay;
            }

            public final int getPlayTime() {
                return this.playTime;
            }

            public final Object getPreviewUrl() {
                return this.previewUrl;
            }

            public final int getPrice() {
                return this.price;
            }

            public final boolean getPush() {
                return this.push;
            }

            public final int getRealLikes() {
                return this.realLikes;
            }

            public final int getSize() {
                return this.size;
            }

            public final Object getStartTime() {
                return this.startTime;
            }

            public final Object getStations() {
                return this.stations;
            }

            public final Object getTagTitles() {
                return this.tagTitles;
            }

            public final List<Integer> getTags() {
                return this.tags;
            }

            public final String getTitle() {
                return this.title;
            }

            public final int getUnlockTotalGold() {
                return this.unlockTotalGold;
            }

            public final int getUnlockedGold() {
                return this.unlockedGold;
            }

            public final String getUpdatedAt() {
                return this.updatedAt;
            }

            public final int getUploadType() {
                return this.uploadType;
            }

            public final int getUserId() {
                return this.userId;
            }

            public final Object getVerticalImg() {
                return this.verticalImg;
            }

            public final int getVideoId() {
                return this.videoId;
            }

            public final int getVideoStatus() {
                return this.videoStatus;
            }

            public final int getVideoType() {
                return this.videoType;
            }

            public final String getVideoUrl() {
                return this.videoUrl;
            }

            public final int getWidth() {
                return this.width;
            }

            public int hashCode() {
                Object obj = this.adInfo;
                int i = 0;
                int hashCode = (((obj != null ? obj.hashCode() : 0) * 31) + this.commentNum) * 31;
                List<String> list = this.coverImg;
                int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
                String str = this.createdAt;
                int hashCode3 = (((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.fakeLikes) * 31;
                Object obj2 = this.gifCoverImg;
                int hashCode4 = (((hashCode3 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.height) * 31;
                Object obj3 = this.hotspotId;
                int hashCode5 = (hashCode4 + (obj3 != null ? obj3.hashCode() : 0)) * 31;
                String str2 = this.f585id;
                int hashCode6 = (hashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
                boolean z = this.isAd;
                int i2 = 1;
                if (z) {
                    z = true;
                }
                int i3 = z ? 1 : 0;
                int i4 = z ? 1 : 0;
                int i5 = (hashCode6 + i3) * 31;
                boolean z2 = this.isAttention;
                if (z2) {
                    z2 = true;
                }
                int i6 = z2 ? 1 : 0;
                int i7 = z2 ? 1 : 0;
                int i8 = (i5 + i6) * 31;
                boolean z3 = this.isCurrentVideo;
                if (z3) {
                    z3 = true;
                }
                int i9 = z3 ? 1 : 0;
                int i10 = z3 ? 1 : 0;
                int i11 = (i8 + i9) * 31;
                boolean z4 = this.isLike;
                if (z4) {
                    z4 = true;
                }
                int i12 = z4 ? 1 : 0;
                int i13 = z4 ? 1 : 0;
                int i14 = (i11 + i12) * 31;
                boolean z5 = this.isOpenReward;
                if (z5) {
                    z5 = true;
                }
                int i15 = z5 ? 1 : 0;
                int i16 = z5 ? 1 : 0;
                int i17 = (i14 + i15) * 31;
                boolean z6 = this.isSpecial;
                if (z6) {
                    z6 = true;
                }
                int i18 = z6 ? 1 : 0;
                int i19 = z6 ? 1 : 0;
                int i20 = (i17 + i18) * 31;
                boolean z7 = this.isVideoSerial;
                if (z7) {
                    z7 = true;
                }
                int i21 = z7 ? 1 : 0;
                int i22 = z7 ? 1 : 0;
                int i23 = (i20 + i21) * 31;
                Object obj4 = this.kolType;
                int hashCode7 = (i23 + (obj4 != null ? obj4.hashCode() : 0)) * 31;
                String str3 = this.logo;
                int hashCode8 = (((hashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.minReward) * 31;
                Object obj5 = this.newTags;
                int hashCode9 = (hashCode8 + (obj5 != null ? obj5.hashCode() : 0)) * 31;
                String str4 = this.nickName;
                int hashCode10 = (hashCode9 + (str4 != null ? str4.hashCode() : 0)) * 31;
                Object obj6 = this.notPass;
                int hashCode11 = (hashCode10 + (obj6 != null ? obj6.hashCode() : 0)) * 31;
                boolean z8 = this.pay;
                if (z8) {
                    z8 = true;
                }
                int i24 = z8 ? 1 : 0;
                int i25 = z8 ? 1 : 0;
                int i26 = (((hashCode11 + i24) * 31) + this.playTime) * 31;
                Object obj7 = this.previewUrl;
                int hashCode12 = (((i26 + (obj7 != null ? obj7.hashCode() : 0)) * 31) + this.price) * 31;
                boolean z9 = this.push;
                if (!z9) {
                    i2 = z9 ? 1 : 0;
                }
                int i27 = (((((hashCode12 + i2) * 31) + this.realLikes) * 31) + this.size) * 31;
                Object obj8 = this.startTime;
                int hashCode13 = (i27 + (obj8 != null ? obj8.hashCode() : 0)) * 31;
                Object obj9 = this.stations;
                int hashCode14 = (hashCode13 + (obj9 != null ? obj9.hashCode() : 0)) * 31;
                Object obj10 = this.tagTitles;
                int hashCode15 = (hashCode14 + (obj10 != null ? obj10.hashCode() : 0)) * 31;
                List<Integer> list2 = this.tags;
                int hashCode16 = (hashCode15 + (list2 != null ? list2.hashCode() : 0)) * 31;
                String str5 = this.title;
                int hashCode17 = (((((hashCode16 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.unlockTotalGold) * 31) + this.unlockedGold) * 31;
                String str6 = this.updatedAt;
                int hashCode18 = (((((hashCode17 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.uploadType) * 31) + this.userId) * 31;
                Object obj11 = this.verticalImg;
                int hashCode19 = (((((((hashCode18 + (obj11 != null ? obj11.hashCode() : 0)) * 31) + this.videoId) * 31) + this.videoStatus) * 31) + this.videoType) * 31;
                String str7 = this.videoUrl;
                if (str7 != null) {
                    i = str7.hashCode();
                }
                return ((hashCode19 + i) * 31) + this.width;
            }

            public final boolean isAd() {
                return this.isAd;
            }

            public final boolean isAttention() {
                return this.isAttention;
            }

            public final boolean isCurrentVideo() {
                return this.isCurrentVideo;
            }

            public final boolean isLike() {
                return this.isLike;
            }

            public final boolean isOpenReward() {
                return this.isOpenReward;
            }

            public final boolean isSpecial() {
                return this.isSpecial;
            }

            public final boolean isVideoSerial() {
                return this.isVideoSerial;
            }

            public String toString() {
                return "Video(adInfo=" + this.adInfo + ", commentNum=" + this.commentNum + ", coverImg=" + this.coverImg + ", createdAt=" + this.createdAt + ", fakeLikes=" + this.fakeLikes + ", gifCoverImg=" + this.gifCoverImg + ", height=" + this.height + ", hotspotId=" + this.hotspotId + ", id=" + this.f585id + ", isAd=" + this.isAd + ", isAttention=" + this.isAttention + ", isCurrentVideo=" + this.isCurrentVideo + ", isLike=" + this.isLike + ", isOpenReward=" + this.isOpenReward + ", isSpecial=" + this.isSpecial + ", isVideoSerial=" + this.isVideoSerial + ", kolType=" + this.kolType + ", logo=" + this.logo + ", minReward=" + this.minReward + ", newTags=" + this.newTags + ", nickName=" + this.nickName + ", notPass=" + this.notPass + ", pay=" + this.pay + ", playTime=" + this.playTime + ", previewUrl=" + this.previewUrl + ", price=" + this.price + ", push=" + this.push + ", realLikes=" + this.realLikes + ", size=" + this.size + ", startTime=" + this.startTime + ", stations=" + this.stations + ", tagTitles=" + this.tagTitles + ", tags=" + this.tags + ", title=" + this.title + ", unlockTotalGold=" + this.unlockTotalGold + ", unlockedGold=" + this.unlockedGold + ", updatedAt=" + this.updatedAt + ", uploadType=" + this.uploadType + ", userId=" + this.userId + ", verticalImg=" + this.verticalImg + ", videoId=" + this.videoId + ", videoStatus=" + this.videoStatus + ", videoType=" + this.videoType + ", videoUrl=" + this.videoUrl + ", width=" + this.width + ")";
            }
        }

        public Data(String str, List<Video> list) {
            C1907tw.OooO0o0(str, "recommendDate");
            C1907tw.OooO0o0(list, "videos");
            this.recommendDate = str;
            this.videos = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = data.recommendDate;
            }
            if ((i & 2) != 0) {
                list = data.videos;
            }
            return data.copy(str, list);
        }

        public final String component1() {
            return this.recommendDate;
        }

        public final List<Video> component2() {
            return this.videos;
        }

        public final Data copy(String str, List<Video> list) {
            C1907tw.OooO0o0(str, "recommendDate");
            C1907tw.OooO0o0(list, "videos");
            return new Data(str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.recommendDate, data.recommendDate) && C1907tw.OooO00o(this.videos, data.videos);
        }

        public final String getRecommendDate() {
            return this.recommendDate;
        }

        public final List<Video> getVideos() {
            return this.videos;
        }

        public int hashCode() {
            String str = this.recommendDate;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            List<Video> list = this.videos;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Data(recommendDate=" + this.recommendDate + ", videos=" + this.videos + ")";
        }
    }

    public NewVideoBean(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewVideoBean copy$default(NewVideoBean newVideoBean, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = newVideoBean.data;
        }
        if ((i & 2) != 0) {
            str = newVideoBean.domain;
        }
        return newVideoBean.copy(list, str);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final NewVideoBean copy(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new NewVideoBean(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewVideoBean)) {
            return false;
        }
        NewVideoBean newVideoBean = (NewVideoBean) obj;
        return C1907tw.OooO00o(this.data, newVideoBean.data) && C1907tw.OooO00o(this.domain, newVideoBean.domain);
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "NewVideoBean(data=" + this.data + ", domain=" + this.domain + ")";
    }
}
