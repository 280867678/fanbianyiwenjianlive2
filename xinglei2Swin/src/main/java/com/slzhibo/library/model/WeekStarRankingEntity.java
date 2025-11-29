package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.slzhibo.library.utils.adapter.entity.MultiItemEntity;
import java.util.ArrayList;
import java.util.List;

public class WeekStarRankingEntity implements MultiItemEntity, Parcelable {
    public static final Creator<WeekStarRankingEntity> CREATOR = new Creator<WeekStarRankingEntity>() {
        public WeekStarRankingEntity createFromParcel(Parcel parcel) {
            return new WeekStarRankingEntity(parcel);
        }

        public WeekStarRankingEntity[] newArray(int i) {
            return new WeekStarRankingEntity[i];
        }
    };
    public List<MenuEntity> anchorRewardList;
    public List<GiftDownloadItemEntity> giftLabelList;
    public int itemType;
    public List<WeekStarAnchorEntity> shineList;
    public List<MenuEntity> userRewardList;

    public int describeContents() {
        return 0;
    }

    public int getItemType() {
        return this.itemType;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.itemType);
        parcel.writeTypedList(this.shineList);
        parcel.writeList(this.anchorRewardList);
        parcel.writeList(this.userRewardList);
        parcel.writeList(this.giftLabelList);
    }

    protected WeekStarRankingEntity(Parcel parcel) {
        this.itemType = parcel.readInt();
        this.shineList = parcel.createTypedArrayList(WeekStarAnchorEntity.CREATOR);
        this.anchorRewardList = new ArrayList();
        parcel.readList(this.anchorRewardList, MenuEntity.class.getClassLoader());
        this.userRewardList = new ArrayList();
        parcel.readList(this.userRewardList, MenuEntity.class.getClassLoader());
        this.giftLabelList = new ArrayList();
        parcel.readList(this.giftLabelList, GiftDownloadItemEntity.class.getClassLoader());
    }
}
