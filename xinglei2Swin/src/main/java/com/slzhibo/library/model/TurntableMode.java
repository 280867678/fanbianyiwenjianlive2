package com.slzhibo.library.model;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TurntableMode implements Parcelable {
    public static final Creator<TurntableMode> CREATOR = new Creator<TurntableMode>() {
        public TurntableMode createFromParcel(Parcel parcel) {
            return new TurntableMode(parcel);
        }

        public TurntableMode[] newArray(int i) {
            return new TurntableMode[i];
        }
    };
    public Integer[] bgColors;
    public List<Bitmap> bitmaps;
    public List<Integer> codes;
    public String[] prizeNames;
    public String[] prizeNum;

    public int describeContents() {
        return 0;
    }

    public TurntableMode(Integer[] numArr, String[] strArr, List<Bitmap> list) {
        this.bgColors = numArr;
        this.prizeNames = strArr;
        this.bitmaps = list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TurntableMode{bgColors=");
        stringBuilder.append(Arrays.toString(this.bgColors));
        stringBuilder.append(", prizeNames=");
        stringBuilder.append(Arrays.toString(this.prizeNames));
        stringBuilder.append(", bitmaps.size()=");
        stringBuilder.append(this.bitmaps.size());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeArray(this.bgColors);
        parcel.writeStringArray(this.prizeNames);
        parcel.writeStringArray(this.prizeNum);
        parcel.writeTypedList(this.bitmaps);
        parcel.writeList(this.codes);
    }

    protected TurntableMode(Parcel parcel) {
        this.bgColors = (Integer[]) parcel.readArray(Integer[].class.getClassLoader());
        this.prizeNames = parcel.createStringArray();
        this.prizeNum = parcel.createStringArray();
        this.bitmaps = parcel.createTypedArrayList(Bitmap.CREATOR);
        this.codes = new ArrayList();
        parcel.readList(this.codes, Integer.class.getClassLoader());
    }
}
