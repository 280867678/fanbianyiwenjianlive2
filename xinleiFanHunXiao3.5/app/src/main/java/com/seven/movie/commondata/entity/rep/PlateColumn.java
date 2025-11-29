package com.seven.movie.commondata.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.common.use.util.ArrayUtils;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class PlateColumn implements Parcelable, Cloneable {
    public static final int COLUMN_PLATE_TYPE_ACTRESS = 2;
    public static final int COLUMN_PLATE_TYPE_FLOW = 1;
    public static final int COLUMN_PLATE_TYPE_MODULE = 3;
    public static final int COLUMN_PLATE_TYPE_NEWEST = 1;
    public static final int COLUMN_PLATE_TYPE_PLAY_MORE = 2;
    public static final int COLUMN_PLATE_TYPE_UP = 4;
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.seven.movie.commondata.entity.rep.PlateColumn.1
        @Override // android.os.Parcelable.Creator
        public PlateColumn createFromParcel(Parcel parcel) {
            return new PlateColumn(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PlateColumn[] newArray(int i) {
            return new PlateColumn[i];
        }
    };
    private String bannerAdKey;
    private int contentType;
    private boolean filterChannelBootad;
    private boolean isNew;
    private int isUpload;
    private int personalityFlag;
    private int plateId;
    private String plateName;
    private int plateOrder;
    private int plateType;
    private int presetFlag;
    private boolean supportBanner;
    private boolean supportSearch;
    private String topAdKey;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PlateColumn(Parcel parcel) {
        this.plateId = parcel.readInt();
        this.plateName = parcel.readString();
        this.plateType = parcel.readInt();
        this.plateOrder = parcel.readInt();
        this.bannerAdKey = parcel.readString();
        this.topAdKey = parcel.readString();
        this.contentType = parcel.readInt();
        this.isUpload = parcel.readInt();
        this.presetFlag = parcel.readInt();
        this.personalityFlag = parcel.readInt();
        boolean[] zArr = new boolean[4];
        parcel.readBooleanArray(zArr);
        this.supportBanner = zArr[0];
        this.supportSearch = zArr[1];
        this.filterChannelBootad = zArr[2];
        this.isNew = zArr[3];
    }

    public PlateColumn() {
    }

    public boolean isPersonalityFlag() {
        return this.personalityFlag == 1;
    }

    public boolean isPresetFlag() {
        return this.presetFlag == 1;
    }

    public boolean isNew() {
        return this.isNew;
    }

    public void setNew(boolean z) {
        this.isNew = z;
    }

    public int getPlateId() {
        return this.plateId;
    }

    public void setPlateId(int i) {
        this.plateId = i;
    }

    public String getPlateName() {
        return this.plateName;
    }

    public void setPlateName(String str) {
        this.plateName = str;
    }

    public int getPlateType() {
        return this.plateType;
    }

    public void setPlateType(int i) {
        this.plateType = i;
    }

    public int getPlateOrder() {
        return this.plateOrder;
    }

    public void setPlateOrder(int i) {
        this.plateOrder = i;
    }

    public boolean isSupportBanner() {
        return this.supportBanner;
    }

    public void setSupportBanner(boolean z) {
        this.supportBanner = z;
    }

    public boolean isSupportSearch() {
        return this.supportSearch;
    }

    public void setSupportSearch(boolean z) {
        this.supportSearch = z;
    }

    public String getBannerAdKey() {
        return this.bannerAdKey;
    }

    public void setBannerAdKey(String str) {
        this.bannerAdKey = str;
    }

    public String getTopAdKey() {
        return this.topAdKey;
    }

    public void setTopAdKey(String str) {
        this.topAdKey = str;
    }

    public int getContentType() {
        return this.contentType;
    }

    public void setContentType(int i) {
        this.contentType = i;
    }

    public boolean isFilterChannelBootad() {
        return this.filterChannelBootad;
    }

    public void setFilterChannelBootad(boolean z) {
        this.filterChannelBootad = z;
    }

    public int getIsUpload() {
        return this.isUpload;
    }

    public void setIsUpload(int i) {
        this.isUpload = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.plateId);
        parcel.writeString(this.plateName);
        parcel.writeInt(this.plateType);
        parcel.writeInt(this.plateOrder);
        parcel.writeString(this.bannerAdKey);
        parcel.writeString(this.topAdKey);
        parcel.writeInt(this.contentType);
        parcel.writeInt(this.isUpload);
        parcel.writeInt(this.presetFlag);
        parcel.writeInt(this.personalityFlag);
        parcel.writeBooleanArray(new boolean[]{this.supportBanner, this.supportSearch, this.filterChannelBootad, this.isNew});
    }

    public PBootADs filterOperationAD(PBootADs pBootADs) {
        if (pBootADs == null) {
            return null;
        }
        if (isFilterChannelBootad() && pBootADs.getSourceType() == 2) {
            return null;
        }
        return pBootADs;
    }

    public List<PBootADs> filterOperationAD(List<PBootADs> list) {
        if (ArrayUtils.isEmpty(list)) {
            return null;
        }
        if (!isFilterChannelBootad()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (PBootADs pBootADs : list) {
            if (pBootADs.getSourceType() != 2) {
                arrayList.add(pBootADs);
            }
        }
        return arrayList;
    }

    @NonNull
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
