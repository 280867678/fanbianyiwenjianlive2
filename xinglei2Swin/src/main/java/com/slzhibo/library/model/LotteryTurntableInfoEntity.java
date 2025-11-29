package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class LotteryTurntableInfoEntity implements Parcelable {
    public static final Creator<LotteryTurntableInfoEntity> CREATOR = new Creator<LotteryTurntableInfoEntity>() {
        public LotteryTurntableInfoEntity createFromParcel(Parcel parcel) {
            return new LotteryTurntableInfoEntity(parcel);
        }

        public LotteryTurntableInfoEntity[] newArray(int i) {
            return new LotteryTurntableInfoEntity[i];
        }
    };
    public LotteryBoomDetailEntity boomDetail;
    public int lotteryTicketNum;
    public int luckGiftGold = -1;
    public int luckValue;
    public Map<String, LotteryPrizeEntity> turntableAward;
    public TurntableMode turntableInfoData;
    public String version;

    public int describeContents() {
        return 0;
    }

    public boolean isBoomStatus() {
        LotteryBoomDetailEntity lotteryBoomDetailEntity = this.boomDetail;
        return lotteryBoomDetailEntity != null && lotteryBoomDetailEntity.boomStatus > -1 && lotteryBoomDetailEntity.boomRemainTime > 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryTurntableInfoEntity{boomDetail=");
        stringBuilder.append(this.boomDetail);
        stringBuilder.append(", luckValue='");
        stringBuilder.append(this.luckValue);
        stringBuilder.append('\'');
        stringBuilder.append(", version='");
        stringBuilder.append(this.version);
        stringBuilder.append('\'');
        stringBuilder.append(", turntableAward=");
        stringBuilder.append(this.turntableAward);
        stringBuilder.append(", turntableInfoData=");
        stringBuilder.append(this.turntableInfoData);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.boomDetail, i);
        parcel.writeInt(this.luckValue);
        parcel.writeInt(this.lotteryTicketNum);
        parcel.writeInt(this.luckGiftGold);
        parcel.writeString(this.version);
        Map map = this.turntableAward;
        parcel.writeInt(map == null ? 0 : map.size());
        map = this.turntableAward;
        if (map != null) {
            for (Entry entry : map.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeParcelable((Parcelable) entry.getValue(), i);
            }
        }
        parcel.writeParcelable(this.turntableInfoData, i);
    }

    protected LotteryTurntableInfoEntity(Parcel parcel) {
        this.boomDetail = (LotteryBoomDetailEntity) parcel.readParcelable(LotteryBoomDetailEntity.class.getClassLoader());
        this.luckValue = parcel.readInt();
        this.lotteryTicketNum = parcel.readInt();
        this.luckGiftGold = parcel.readInt();
        this.version = parcel.readString();
        int readInt = parcel.readInt();
        this.turntableAward = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            this.turntableAward.put(parcel.readString(), (LotteryPrizeEntity) parcel.readParcelable(LotteryPrizeEntity.class.getClassLoader()));
        }
        this.turntableInfoData = (TurntableMode) parcel.readParcelable(TurntableMode.class.getClassLoader());
    }
}
