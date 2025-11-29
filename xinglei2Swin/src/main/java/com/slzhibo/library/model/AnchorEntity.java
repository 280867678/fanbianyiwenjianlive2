package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.slzhibo.library.utils.AppUtils;

public class AnchorEntity extends BaseUserEntity implements Parcelable {
    public static final Creator<AnchorEntity> CREATOR = new Creator<AnchorEntity>() {
        public AnchorEntity createFromParcel(Parcel parcel) {
            return new AnchorEntity(parcel);
        }

        public AnchorEntity[] newArray(int i) {
            return new AnchorEntity[i];
        }
    };
    public String anchor_id;
    public String contribution;
    public String count;
    public String expend;
    public String followAnchorCount;
    public String followerCount;
    public String fp;
    public String giftIncomePrice;
    public String income;
    public int isChecked;
    public int isFrozen;
    public String liveCount;
    public String liveCoverUrl;
    public String pkStatus;
    public String pullStreamUrl;
    public String pullStreamUrlH265;
    public String tag;
    public String topic;

    public int describeContents() {
        return 0;
    }

    public boolean isAttention() {
        return AppUtils.isAttentionAnchor(this.userId);
    }

    public boolean isFrozenFlag() {
        return this.isFrozen == 1;
    }

    public String getAnchorIncomePrice() {
        return AppUtils.formatDisplayPrice(this.giftIncomePrice, true);
    }

    public boolean isInvitePK() {
        return TextUtils.equals("1", this.pkStatus);
    }

    public AnchorEntity() {
        String str = "0";
        this.followerCount = str;
        this.followAnchorCount = str;
        this.count = str;
        this.income = str;
        this.expend = str;
        str = "";
        this.contribution = str;
        this.liveCoverUrl = str;
        this.liveCount = str;
        this.tag = str;
        this.topic = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnchorEntity{, isChecked=");
        stringBuilder.append(this.isChecked);
        stringBuilder.append(", isFrozen=");
        stringBuilder.append(this.isFrozen);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.followerCount);
        parcel.writeString(this.followAnchorCount);
        parcel.writeString(this.count);
        parcel.writeString(this.income);
        parcel.writeString(this.expend);
        parcel.writeString(this.contribution);
        parcel.writeString(this.anchor_id);
        parcel.writeString(this.liveCoverUrl);
        parcel.writeString(this.liveCount);
        parcel.writeString(this.tag);
        parcel.writeString(this.topic);
        parcel.writeInt(this.isChecked);
        parcel.writeInt(this.isFrozen);
        parcel.writeString(this.pullStreamUrl);
        parcel.writeString(this.pullStreamUrlH265);
        parcel.writeString(this.giftIncomePrice);
        parcel.writeString(this.pkStatus);
        parcel.writeString(this.fp);
    }

    protected AnchorEntity(Parcel parcel) {
        super(parcel);
        String str = "0";
        this.followerCount = str;
        this.followAnchorCount = str;
        this.count = str;
        this.income = str;
        this.expend = str;
        str = "";
        this.contribution = str;
        this.liveCoverUrl = str;
        this.liveCount = str;
        this.tag = str;
        this.topic = str;
        this.followerCount = parcel.readString();
        this.followAnchorCount = parcel.readString();
        this.count = parcel.readString();
        this.income = parcel.readString();
        this.expend = parcel.readString();
        this.contribution = parcel.readString();
        this.anchor_id = parcel.readString();
        this.liveCoverUrl = parcel.readString();
        this.liveCount = parcel.readString();
        this.tag = parcel.readString();
        this.topic = parcel.readString();
        this.isChecked = parcel.readInt();
        this.isFrozen = parcel.readInt();
        this.pullStreamUrl = parcel.readString();
        this.pullStreamUrlH265 = parcel.readString();
        this.giftIncomePrice = parcel.readString();
        this.pkStatus = parcel.readString();
        this.fp = parcel.readString();
    }
}
