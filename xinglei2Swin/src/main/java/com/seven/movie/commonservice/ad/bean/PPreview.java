package com.seven.movie.commonservice.ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.ArrayList;
import java.util.List;

public class PPreview implements Parcelable {
    public static final Creator<PPreview> CREATOR = new Creator<PPreview>() {
        public PPreview createFromParcel(Parcel parcel) {
            return new PPreview(parcel);
        }

        public PPreview[] newArray(int i) {
            return new PPreview[i];
        }
    };
    private List<Integer> second;
    private String url;

    public int describeContents() {
        return 0;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public List<Integer> getSecond() {
        return this.second;
    }

    public void setSecond(List<Integer> list) {
        this.second = list;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.url);
        parcel.writeList(this.second);
    }

    protected PPreview(Parcel parcel) {
        this.url = parcel.readString();
        this.second = new ArrayList();
        parcel.readList(this.second, Integer.class.getClassLoader());
    }
}
