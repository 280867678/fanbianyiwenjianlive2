package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.entity.MultiItemEntity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LiveEntity extends AnchorEntity implements MultiItemEntity, Parcelable {
    public static final Creator<LiveEntity> CREATOR = new Creator<LiveEntity>() {
        public LiveEntity createFromParcel(Parcel parcel) {
            return new LiveEntity(parcel);
        }

        public LiveEntity[] newArray(int i) {
            return new LiveEntity[i];
        }
    };
    public String anchorId;
    public List<BannerEntity> bannerList;
    public String chargeType;
    public String coverIdentityUrl;
    public String herald;
    public String id;
    public boolean isAd;
    public String isPrivateAnchor;
    public String isRelation;
    public int itemType;
    public List<LiveListItemEntity> liveCarousel;
    public String liveType;
    public String markerUrl;
    public String otherChannelCoverIdentityUrl;
    public String pendantUrl;
    public String popularity = "0";
    public String privateAnchorPrice;
    public String publishTime;
    public String roomWatchWhite;
    public String ticketPrice;

    public int describeContents() {
        return 0;
    }

    public boolean isOnLiving() {
        CharSequence charSequence = "1";
        if (!TextUtils.equals(charSequence, this.liveStatus)) {
            if (!TextUtils.equals(charSequence, this.isLiving)) {
                return false;
            }
        }
        return true;
    }

    public boolean isLiving() {
        if (this.isAd) {
            return true;
        }
        return isOnLiving();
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
        return (String) pullStreamUrlList.get(0);
    }

    public List<String> getPullStreamUrlList() {
        Object obj = SysConfigInfoManager.getInstance().isPlayH265Video() ? this.pullStreamUrlH265 : this.pullStreamUrl;
        if (TextUtils.isEmpty(this.pullStreamUrlH265)) {
            obj = this.pullStreamUrl;
        }
        if (TextUtils.isEmpty(obj)) {
            return new ArrayList();
        }
        return Arrays.asList(obj.split(","));
    }

    public String getLivePopularityStr() {
        return AppUtils.formatLivePopularityCount(NumberUtils.string2long(this.popularity));
    }

    public boolean isPayLiveNeedBuyTicket() {
        if (!TextUtils.equals(this.chargeType, "1")) {
            if (!isTimePayLive()) {
                return isPrivateAnchorByAppId() ? isRoomWatchWhite() ^ 1 : false;
            }
        }
        return isRoomWatchWhite() ^ 1;
    }

    public String getPayLivePrice() {
        if (!TextUtils.equals(this.chargeType, "1")) {
            if (!isTimePayLive()) {
                if (isPrivateAnchorByAppId()) {
                    return this.privateAnchorPrice;
                }
                return "0";
            }
        }
        return this.ticketPrice;
    }

    public boolean isPayLiveTicket() {
        if (!TextUtils.equals(this.chargeType, "1")) {
            if (!isTimePayLive()) {
                return isPrivateAnchorByAppId();
            }
        }
        return true;
    }

    public boolean isRelationBoolean() {
        return TextUtils.equals("1", this.isRelation);
    }

    public boolean isPrivateAnchorByAppId() {
        return TextUtils.equals(this.isPrivateAnchor, "1") && !TextUtils.equals(this.appId, UserInfoManager.getInstance().getAppId());
    }

    public boolean isRoomWatchWhite() {
        List<String> listByCommaSplit = StringUtils.getListByCommaSplit(this.roomWatchWhite);
        boolean z = false;
        if (listByCommaSplit == null) {
            return false;
        }
        for (String str : listByCommaSplit) {
            if (TextUtils.equals(this.appId, UserInfoManager.getInstance().getAppId()) && TextUtils.equals(str, UserInfoManager.getInstance().getAppOpenId())) {
                z = true;
            }
        }
        return z;
    }

    public boolean isTimePayLive() {
        return TextUtils.equals(this.chargeType, "2");
    }

    public boolean isCoverPreview() {
        int i;
        if (!(isPayLiveNeedBuyTicket() || this.isAd)) {
            i = this.itemType;
            if (!(i == 2 || i == 3 || i == 5 || isVoiceRoomType())) {
                if (this.itemType != 4) {
                    i = 0;
                    return i ^ true;
                }
            }
        }
        i = 1;
        return i ^ true;
    }

    public String getCoverIdentityUrl() {
        if (TextUtils.equals(this.appId, UserInfoManager.getInstance().getAppId()) || TextUtils.isEmpty(this.otherChannelCoverIdentityUrl)) {
            return this.coverIdentityUrl;
        }
        return this.otherChannelCoverIdentityUrl;
    }

    public boolean isShowPreNotice() {
        boolean z = false;
        if (this.isAd) {
            return false;
        }
        if (!(TextUtils.isEmpty(this.herald) || isOnLiving())) {
            z = true;
        }
        return z;
    }

    public String getPreNoticeStr() {
        if (this.isAd) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.herald);
        if (!TextUtils.isEmpty(this.publishTime)) {
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
            stringBuilder.append("(");
            stringBuilder.append(DateUtils.getShortTime(NumberUtils.string2long(this.publishTime) * 1000));
            stringBuilder.append(")");
        }
        return stringBuilder.toString();
    }

    public boolean isVoiceRoomType() {
        return TextUtils.equals(this.liveType, String.valueOf(2));
    }

    public boolean isToLiveRoomByItemType() {
        return this.itemType == 1;
    }

    public int getItemType() {
        return this.itemType;
    }

    public LiveEntity() {
        String str = "";
        this.anchorId = str;
        this.herald = str;
        this.publishTime = str;
        this.markerUrl = str;
        this.isAd = false;
        this.itemType = 1;
        this.bannerList = null;
        this.chargeType = str;
        this.isPrivateAnchor = str;
        this.privateAnchorPrice = str;
        this.ticketPrice = str;
        this.isRelation = str;
        this.roomWatchWhite = str;
        this.liveCarousel = null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LiveEntity{anchorId='");
        stringBuilder.append(this.userId);
        stringBuilder.append('\'');
        stringBuilder.append(", liveId='");
        stringBuilder.append(this.liveId);
        stringBuilder.append('\'');
        stringBuilder.append(", avatar='");
        stringBuilder.append(this.avatar);
        stringBuilder.append('\'');
        stringBuilder.append(", sex='");
        stringBuilder.append(this.sex);
        stringBuilder.append('\'');
        stringBuilder.append(", nickname='");
        stringBuilder.append(this.nickname);
        stringBuilder.append('\'');
        stringBuilder.append(", expGrade='");
        stringBuilder.append(this.expGrade);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.anchorId);
        parcel.writeString(this.herald);
        parcel.writeString(this.publishTime);
        parcel.writeString(this.popularity);
        parcel.writeString(this.markerUrl);
        parcel.writeString(this.pendantUrl);
        parcel.writeString(this.coverIdentityUrl);
        parcel.writeString(this.otherChannelCoverIdentityUrl);
        parcel.writeByte(this.isAd);
        parcel.writeInt(this.itemType);
        parcel.writeTypedList(this.bannerList);
        parcel.writeString(this.chargeType);
        parcel.writeString(this.isPrivateAnchor);
        parcel.writeString(this.privateAnchorPrice);
        parcel.writeString(this.ticketPrice);
        parcel.writeString(this.isRelation);
        parcel.writeString(this.roomWatchWhite);
        parcel.writeString(this.liveType);
    }

    protected LiveEntity(Parcel parcel) {
        super(parcel);
        String str = "";
        this.anchorId = str;
        this.herald = str;
        this.publishTime = str;
        this.markerUrl = str;
        boolean z = false;
        this.isAd = false;
        this.itemType = 1;
        this.bannerList = null;
        this.chargeType = str;
        this.isPrivateAnchor = str;
        this.privateAnchorPrice = str;
        this.ticketPrice = str;
        this.isRelation = str;
        this.roomWatchWhite = str;
        this.liveCarousel = null;
        this.id = parcel.readString();
        this.anchorId = parcel.readString();
        this.herald = parcel.readString();
        this.publishTime = parcel.readString();
        this.popularity = parcel.readString();
        this.markerUrl = parcel.readString();
        this.pendantUrl = parcel.readString();
        this.coverIdentityUrl = parcel.readString();
        this.otherChannelCoverIdentityUrl = parcel.readString();
        if (parcel.readByte() != (byte) 0) {
            z = true;
        }
        this.isAd = z;
        this.itemType = parcel.readInt();
        this.bannerList = parcel.createTypedArrayList(BannerEntity.CREATOR);
        this.chargeType = parcel.readString();
        this.isPrivateAnchor = parcel.readString();
        this.privateAnchorPrice = parcel.readString();
        this.ticketPrice = parcel.readString();
        this.isRelation = parcel.readString();
        this.roomWatchWhite = parcel.readString();
        this.liveType = parcel.readString();
    }
}
