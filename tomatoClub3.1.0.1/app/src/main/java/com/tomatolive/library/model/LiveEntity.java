package com.tomatolive.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class LiveEntity implements MultiItemEntity, Parcelable {
    public static final Parcelable.Creator<LiveEntity> CREATOR = new Parcelable.Creator<LiveEntity>() { // from class: com.tomatolive.library.model.LiveEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveEntity createFromParcel(Parcel parcel) {
            return new LiveEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveEntity[] newArray(int i) {
            return new LiveEntity[i];
        }
    };
    public String amount;
    public String anchorContribution;
    public String anchorGuardCount;
    public String anchorId;
    public String audienceExpGrade;
    public String avatar;
    public String banPostAllStatus;
    public List<String> banPostList;
    public String banPostStatus;
    public String banPostTimeLeft;
    public List<BannerEntity> bannerList;
    public String carId;
    public String createTime;
    public String endTime;
    public String expGrade;
    public String font;
    public String format;
    public String free;
    public String giftId;
    public String giftIncomeCurrentLive;
    public String gpsAddress;
    public String herald;
    public String id;
    public int inBanGroup;
    public boolean isAd;
    public String isFollowed;
    public String isLiving;
    public String isOpenWeekGuard;
    public int itemType;
    public String k;
    public String label;
    public String liveAdminBanPost;
    public String liveCount;
    public String liveCoverUrl;
    public String liveId;
    public ArrayList<String> liveRankConfig;
    public String liveStatus;
    public String markerUrl;
    public String maxPopularity;
    public String nickname;
    public String onlineUserCountPeekValue;
    public String popularity;
    public String postIntervalTimes;
    public String publishTime;
    public String pullStreamUrl;
    public String pushStreamUrl;
    public String role;
    public String sex;
    public List<String> shieldUserList;
    public String socketHeartBeatInterval;
    public String speakLevel;
    public String startTime;
    public String streamName;
    public SysParamsInfoEntity sysParamInfo;
    public String tag;
    public long tempTime;
    public String title;
    public String topic;
    public String userGuardExpireTime;
    public String userGuardType;
    public String userId;
    public String warnStatus;
    public String watchCount;
    public String wsServerAddress;

    public LiveEntity() {
        this.avatar = "";
        this.topic = "";
        this.nickname = "";
        this.label = "";
        this.liveCoverUrl = "";
        this.pullStreamUrl = "";
        this.free = "";
        this.isLiving = "0";
        this.liveStatus = "0";
        this.watchCount = "0";
        this.onlineUserCountPeekValue = "0";
        this.isFollowed = "0";
        this.giftIncomeCurrentLive = "0";
        this.startTime = "0";
        this.endTime = "0";
        this.createTime = "0";
        this.format = "";
        this.herald = "";
        this.publishTime = "";
        this.anchorGuardCount = "0";
        this.userGuardType = "0";
        this.userGuardExpireTime = "";
        this.isOpenWeekGuard = "";
        this.k = "";
        this.anchorContribution = "";
        this.inBanGroup = 0;
        this.popularity = "0";
        this.maxPopularity = "0";
        this.markerUrl = "";
        this.isAd = false;
        this.itemType = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDefPullStreamUrlStr() {
        List<String> pullStreamUrlList = getPullStreamUrlList();
        if (pullStreamUrlList.isEmpty()) {
            return "";
        }
        for (String str : pullStreamUrlList) {
            if (str.startsWith("rtmp://")) {
                return str;
            }
        }
        return pullStreamUrlList.get(0);
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public List<String> getPullStreamUrlList() {
        if (TextUtils.isEmpty(this.pullStreamUrl)) {
            return new ArrayList();
        }
        return Arrays.asList(this.pullStreamUrl.split(","));
    }

    public boolean isAttention() {
        return TextUtils.equals("1", this.isFollowed);
    }

    public boolean isBanAll() {
        return TextUtils.equals(this.banPostAllStatus, "1");
    }

    public boolean isBanBySuperManager() {
        return TextUtils.equals(this.liveAdminBanPost, "1");
    }

    public boolean isBanGroup() {
        return this.inBanGroup == 1;
    }

    public boolean isBanStatus() {
        return TextUtils.equals(this.banPostStatus, "1");
    }

    public boolean isOnLiving() {
        return TextUtils.equals("1", this.liveStatus) || TextUtils.equals("1", this.isLiving);
    }

    public boolean isOnOpenWeekGuard() {
        return TextUtils.equals(this.isOpenWeekGuard, "1");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.warnStatus);
        parcel.writeString(this.userId);
        parcel.writeString(this.anchorId);
        parcel.writeString(this.liveId);
        parcel.writeString(this.avatar);
        parcel.writeString(this.sex);
        parcel.writeString(this.topic);
        parcel.writeString(this.title);
        parcel.writeString(this.nickname);
        parcel.writeString(this.label);
        parcel.writeString(this.tag);
        parcel.writeString(this.liveCoverUrl);
        parcel.writeString(this.pushStreamUrl);
        parcel.writeString(this.pullStreamUrl);
        parcel.writeString(this.wsServerAddress);
        parcel.writeString(this.streamName);
        parcel.writeString(this.free);
        parcel.writeString(this.gpsAddress);
        parcel.writeString(this.isLiving);
        parcel.writeString(this.liveStatus);
        parcel.writeString(this.watchCount);
        parcel.writeString(this.onlineUserCountPeekValue);
        parcel.writeString(this.isFollowed);
        parcel.writeString(this.giftIncomeCurrentLive);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeString(this.createTime);
        parcel.writeString(this.format);
        parcel.writeString(this.liveCount);
        parcel.writeString(this.role);
        parcel.writeLong(this.tempTime);
        parcel.writeString(this.socketHeartBeatInterval);
        parcel.writeString(this.font);
        parcel.writeString(this.banPostTimeLeft);
        parcel.writeString(this.banPostAllStatus);
        parcel.writeStringList(this.shieldUserList);
        parcel.writeString(this.amount);
        parcel.writeString(this.postIntervalTimes);
        parcel.writeString(this.banPostStatus);
        parcel.writeStringList(this.banPostList);
        parcel.writeString(this.expGrade);
        parcel.writeString(this.audienceExpGrade);
        parcel.writeString(this.speakLevel);
        parcel.writeString(this.giftId);
        parcel.writeString(this.herald);
        parcel.writeString(this.publishTime);
        parcel.writeStringList(this.liveRankConfig);
        parcel.writeString(this.anchorGuardCount);
        parcel.writeString(this.userGuardType);
        parcel.writeString(this.userGuardExpireTime);
        parcel.writeString(this.isOpenWeekGuard);
        parcel.writeString(this.k);
        parcel.writeParcelable(this.sysParamInfo, i);
        parcel.writeString(this.liveAdminBanPost);
        parcel.writeString(this.carId);
        parcel.writeString(this.anchorContribution);
        parcel.writeInt(this.inBanGroup);
        parcel.writeString(this.popularity);
        parcel.writeString(this.maxPopularity);
        parcel.writeString(this.markerUrl);
        parcel.writeByte(this.isAd ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.itemType);
        parcel.writeTypedList(this.bannerList);
    }

    protected LiveEntity(Parcel parcel) {
        this.avatar = "";
        this.topic = "";
        this.nickname = "";
        this.label = "";
        this.liveCoverUrl = "";
        this.pullStreamUrl = "";
        this.free = "";
        this.isLiving = "0";
        this.liveStatus = "0";
        this.watchCount = "0";
        this.onlineUserCountPeekValue = "0";
        this.isFollowed = "0";
        this.giftIncomeCurrentLive = "0";
        this.startTime = "0";
        this.endTime = "0";
        this.createTime = "0";
        this.format = "";
        this.herald = "";
        this.publishTime = "";
        this.anchorGuardCount = "0";
        this.userGuardType = "0";
        this.userGuardExpireTime = "";
        this.isOpenWeekGuard = "";
        this.k = "";
        this.anchorContribution = "";
        this.inBanGroup = 0;
        this.popularity = "0";
        this.maxPopularity = "0";
        this.markerUrl = "";
        this.isAd = false;
        boolean z = true;
        this.itemType = 1;
        this.id = parcel.readString();
        this.warnStatus = parcel.readString();
        this.userId = parcel.readString();
        this.anchorId = parcel.readString();
        this.liveId = parcel.readString();
        this.avatar = parcel.readString();
        this.sex = parcel.readString();
        this.topic = parcel.readString();
        this.title = parcel.readString();
        this.nickname = parcel.readString();
        this.label = parcel.readString();
        this.tag = parcel.readString();
        this.liveCoverUrl = parcel.readString();
        this.pushStreamUrl = parcel.readString();
        this.pullStreamUrl = parcel.readString();
        this.wsServerAddress = parcel.readString();
        this.streamName = parcel.readString();
        this.free = parcel.readString();
        this.gpsAddress = parcel.readString();
        this.isLiving = parcel.readString();
        this.liveStatus = parcel.readString();
        this.watchCount = parcel.readString();
        this.onlineUserCountPeekValue = parcel.readString();
        this.isFollowed = parcel.readString();
        this.giftIncomeCurrentLive = parcel.readString();
        this.startTime = parcel.readString();
        this.endTime = parcel.readString();
        this.createTime = parcel.readString();
        this.format = parcel.readString();
        this.liveCount = parcel.readString();
        this.role = parcel.readString();
        this.tempTime = parcel.readLong();
        this.socketHeartBeatInterval = parcel.readString();
        this.font = parcel.readString();
        this.banPostTimeLeft = parcel.readString();
        this.banPostAllStatus = parcel.readString();
        this.shieldUserList = parcel.createStringArrayList();
        this.amount = parcel.readString();
        this.postIntervalTimes = parcel.readString();
        this.banPostStatus = parcel.readString();
        this.banPostList = parcel.createStringArrayList();
        this.expGrade = parcel.readString();
        this.audienceExpGrade = parcel.readString();
        this.speakLevel = parcel.readString();
        this.giftId = parcel.readString();
        this.herald = parcel.readString();
        this.publishTime = parcel.readString();
        this.liveRankConfig = parcel.createStringArrayList();
        this.anchorGuardCount = parcel.readString();
        this.userGuardType = parcel.readString();
        this.userGuardExpireTime = parcel.readString();
        this.isOpenWeekGuard = parcel.readString();
        this.k = parcel.readString();
        this.sysParamInfo = (SysParamsInfoEntity) parcel.readParcelable(SysParamsInfoEntity.class.getClassLoader());
        this.liveAdminBanPost = parcel.readString();
        this.carId = parcel.readString();
        this.anchorContribution = parcel.readString();
        this.inBanGroup = parcel.readInt();
        this.popularity = parcel.readString();
        this.maxPopularity = parcel.readString();
        this.markerUrl = parcel.readString();
        this.isAd = parcel.readByte() == 0 ? false : z;
        this.itemType = parcel.readInt();
        this.bannerList = parcel.createTypedArrayList(BannerEntity.CREATOR);
    }
}
