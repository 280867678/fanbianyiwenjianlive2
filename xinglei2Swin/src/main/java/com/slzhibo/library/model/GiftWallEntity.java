package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;

public class GiftWallEntity implements Parcelable {
    public static final Creator<GiftWallEntity> CREATOR = new Creator<GiftWallEntity>() {
        public GiftWallEntity createFromParcel(Parcel parcel) {
            return new GiftWallEntity(parcel);
        }

        public GiftWallEntity[] newArray(int i) {
            return new GiftWallEntity[i];
        }
    };
    public String avatar;
    public List<GiftWallGiftItemEntity> giftList;
    public String markIds;
    public String name;
    public String num = "";
    public int rank = 0;

    public static class GiftWallGiftItemEntity implements Parcelable {
        public static final Creator<GiftWallGiftItemEntity> CREATOR = new Creator<GiftWallGiftItemEntity>() {
            public GiftWallGiftItemEntity createFromParcel(Parcel parcel) {
                return new GiftWallGiftItemEntity(parcel);
            }

            public GiftWallGiftItemEntity[] newArray(int i) {
                return new GiftWallGiftItemEntity[i];
            }
        };
        public String imgurl;
        public boolean isLight = false;
        public String markId;
        public String name;

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.name);
            parcel.writeString(this.imgurl);
            parcel.writeString(this.markId);
            parcel.writeByte(this.isLight);
        }

        protected GiftWallGiftItemEntity(Parcel parcel) {
            boolean z = false;
            this.name = parcel.readString();
            this.imgurl = parcel.readString();
            this.markId = parcel.readString();
            if (parcel.readByte() != null) {
                z = true;
            }
            this.isLight = z;
        }
    }

    public int describeContents() {
        return 0;
    }

    public String getUnitCommaStr() {
        return ",";
    }

    public int getGiftLightCount() {
        if (TextUtils.isEmpty(this.markIds)) {
            return 0;
        }
        if (this.markIds.contains(getUnitCommaStr())) {
            return this.markIds.split(getUnitCommaStr()).length;
        }
        return 1;
    }

    public String getRankStr() {
        int i = this.rank;
        if (i == 0) {
            return HelpFormatter.DEFAULT_LONG_OPT_PREFIX;
        }
        String str;
        if (i > 50) {
            str = "50+";
        } else {
            str = String.valueOf(i);
        }
        return str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.avatar);
        parcel.writeString(this.markIds);
        parcel.writeInt(this.rank);
        parcel.writeString(this.num);
        parcel.writeTypedList(this.giftList);
    }

    protected GiftWallEntity(Parcel parcel) {
        this.name = parcel.readString();
        this.avatar = parcel.readString();
        this.markIds = parcel.readString();
        this.rank = parcel.readInt();
        this.num = parcel.readString();
        this.giftList = parcel.createTypedArrayList(GiftWallGiftItemEntity.CREATOR);
    }
}
