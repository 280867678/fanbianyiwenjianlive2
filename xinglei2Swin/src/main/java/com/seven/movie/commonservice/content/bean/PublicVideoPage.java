package com.seven.movie.commonservice.content.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.zzz.ipfssdk.CodeState;

public class PublicVideoPage extends LVideoPage implements Parcelable {
    public static final Creator<PublicVideoPage> CREATOR = new Creator<PublicVideoPage>() {
        public PublicVideoPage createFromParcel(Parcel parcel) {
            return new PublicVideoPage(parcel);
        }

        public PublicVideoPage[] newArray(int i) {
            return new PublicVideoPage[i];
        }
    };
    private int duration;
    private int favoritesCount;
    private int isFree;
    private String name;
    private int noLikeNum;
    private int totalPlayNum;
    private int type;
    private ShortAuthorRep upIdInfo;
    private int videoType;
    private VodImgRsBean vodImgRs;
    private String vodIssuer;
    private int vodIssuerId;
    private String vodNumber;

    public static class VodImgRsBean implements Parcelable {
        public static final Creator<VodImgRsBean> CREATOR = new Creator<VodImgRsBean>() {
            public VodImgRsBean createFromParcel(Parcel parcel) {
                return new VodImgRsBean(parcel);
            }

            public VodImgRsBean[] newArray(int i) {
                return new VodImgRsBean[i];
            }
        };
        private String cycleLarge;
        private String horizontalLarge;
        private String verticalLarge;

        public int describeContents() {
            return 0;
        }

        public String getCycleLarge() {
            return this.cycleLarge;
        }

        public void setCycleLarge(String str) {
            this.cycleLarge = str;
        }

        public String getHorizontalLarge() {
            return this.horizontalLarge;
        }

        public void setHorizontalLarge(String str) {
            this.horizontalLarge = str;
        }

        public String getVerticalLarge() {
            return this.verticalLarge;
        }

        public void setVerticalLarge(String str) {
            this.verticalLarge = str;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.cycleLarge);
            parcel.writeString(this.horizontalLarge);
            parcel.writeString(this.verticalLarge);
        }

        protected VodImgRsBean(Parcel parcel) {
            this.cycleLarge = parcel.readString();
            this.horizontalLarge = parcel.readString();
            this.verticalLarge = parcel.readString();
        }
    }

    public int describeContents() {
        return 0;
    }

    public int getFavoritesCount() {
        return this.favoritesCount;
    }

    public void setFavoritesCount(int i) {
        this.favoritesCount = i;
    }

    public int getVideoType() {
        return this.videoType;
    }

    public void setVideoType(int i) {
        this.videoType = i;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getNoLikeNum() {
        return this.noLikeNum;
    }

    public void setNoLikeNum(int i) {
        this.noLikeNum = i;
    }

    public int getTotalPlayNum() {
        return this.totalPlayNum;
    }

    public void setTotalPlayNum(int i) {
        this.totalPlayNum = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public ShortAuthorRep getUpIdInfo() {
        return this.upIdInfo;
    }

    public void setUpIdInfo(ShortAuthorRep shortAuthorRep) {
        this.upIdInfo = shortAuthorRep;
    }

    public VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public void setVodImgRs(VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }

    public String getVodIssuer() {
        return this.vodIssuer;
    }

    public void setVodIssuer(String str) {
        this.vodIssuer = str;
    }

    public int getVodIssuerId() {
        return this.vodIssuerId;
    }

    public void setVodIssuerId(int i) {
        this.vodIssuerId = i;
    }

    public String getVodNumber() {
        return this.vodNumber;
    }

    public void setVodNumber(String str) {
        this.vodNumber = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.isFree);
        parcel.writeString(this.name);
        parcel.writeInt(this.noLikeNum);
        parcel.writeInt(this.totalPlayNum);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.upIdInfo, i);
        parcel.writeParcelable(this.vodImgRs, i);
        parcel.writeString(this.vodIssuer);
        parcel.writeInt(this.vodIssuerId);
        parcel.writeString(this.vodNumber);
    }

    protected PublicVideoPage(Parcel parcel) {
        super(parcel);
        this.duration = parcel.readInt();
        this.isFree = parcel.readInt();
        this.name = parcel.readString();
        this.noLikeNum = parcel.readInt();
        this.totalPlayNum = parcel.readInt();
        this.type = parcel.readInt();
        this.upIdInfo = (ShortAuthorRep) parcel.readParcelable(ShortAuthorRep.class.getClassLoader());
        this.vodImgRs = (VodImgRsBean) parcel.readParcelable(VodImgRsBean.class.getClassLoader());
        this.vodIssuer = parcel.readString();
        this.vodIssuerId = parcel.readInt();
        this.vodNumber = parcel.readString();
    }

    public String getImgUrl(int i) {
        if (i != 1) {
            return StringUtils.emptyString(getCoverAddr());
        }
        i = this.vodImgRs;
        if (i != 0 && TextUtils.isEmpty(i.getHorizontalLarge()) == 0) {
            return this.vodImgRs.getHorizontalLarge();
        }
        i = this.vodImgRs;
        return (i == 0 || TextUtils.isEmpty(i.getVerticalLarge()) != 0) ? "" : this.vodImgRs.getVerticalLarge();
    }

    public int getNewLikeCount(int i) {
        if (i == 1) {
            return this.favoritesCount;
        }
        return getLikeCount();
    }

    public String getPublicLikeCount(int i) {
        i = getNewLikeCount(i);
        if (i <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        double d = (double) i;
        Double.isNaN(d);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("w");
        return stringBuilder.toString();
    }

    public String getTitleName(int i) {
        if (i == 1) {
            return StringUtils.emptyString(this.name);
        }
        return StringUtils.emptyString(getTitle());
    }

    public String getFilmTime() {
        int i = this.duration;
        if (i != 0) {
            return TimeUtils.stringForTime(i * 1000);
        }
        return getFullDuration() != 0 ? TimeUtils.stringForTime(getFullDuration() * 1000) : "";
    }
}
