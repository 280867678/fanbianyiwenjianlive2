package com.seven.movie.player.mvp.model.entity.req;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class AvQueryBean implements Parcelable {
    public static final Parcelable.Creator<AvQueryBean> CREATOR = new Parcelable.Creator<AvQueryBean>() { // from class: com.seven.movie.player.mvp.model.entity.req.AvQueryBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AvQueryBean createFromParcel(Parcel parcel) {
            return new AvQueryBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AvQueryBean[] newArray(int i) {
            return new AvQueryBean[i];
        }
    };
    public static final int QUERY_AGE_RANGE_18_20 = 2;
    public static final int QUERY_AGE_RANGE_21_24 = 3;
    public static final int QUERY_AGE_RANGE_25_27 = 4;
    public static final int QUERY_AGE_RANGE_28_35 = 5;
    public static final int QUERY_AGE_RANGE_35_MORE = 6;
    public static final int QUERY_AGE_RANGE_ALL = 0;
    public static final int QUERY_AGE_RANGE_LESS_18 = 1;
    public static final String QUERY_TYPE_CUP_ALL = "";
    public static final int QUERY_TYPE_MORE_NEWEST = 1;
    public static final int QUERY_TYPE_MORE_PLAY = 2;
    private Integer ageRange;
    private String cup;
    private Integer moduleId;
    private Integer queryType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Integer getModuleId() {
        return this.moduleId;
    }

    public void setModuleId(Integer num) {
        this.moduleId = num;
    }

    public Integer getAgeRange() {
        return this.ageRange;
    }

    public void setAgeRange(Integer num) {
        this.ageRange = num;
    }

    public String getCup() {
        return this.cup;
    }

    public void setCup(String str) {
        this.cup = str;
    }

    public Integer getQueryType() {
        return this.queryType;
    }

    public void setQueryType(Integer num) {
        this.queryType = num;
    }

    public AvQueryBean() {
    }

    public String getKey() {
        return this.ageRange + "_" + this.cup + "_" + this.queryType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.ageRange);
        parcel.writeString(this.cup);
        parcel.writeValue(this.queryType);
        parcel.writeValue(this.moduleId);
    }

    public void readFromParcel(Parcel parcel) {
        this.ageRange = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.cup = parcel.readString();
        this.queryType = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.moduleId = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }

    protected AvQueryBean(Parcel parcel) {
        this.ageRange = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.cup = parcel.readString();
        this.queryType = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.moduleId = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }
}
