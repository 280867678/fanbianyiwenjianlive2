package com.seven.movie.commonservice.p069ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.commonservice.ad.bean.PPreview */
/* loaded from: classes10.dex */
public class PPreview implements Parcelable {
    public static final Parcelable.Creator<PPreview> CREATOR = new Parcelable.Creator<PPreview>() { // from class: com.seven.movie.commonservice.ad.bean.PPreview.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PPreview createFromParcel(Parcel parcel) {
            return new PPreview(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PPreview[] newArray(int i) {
            return new PPreview[i];
        }
    };
    private List<Integer> second;
    private String url;

    @Override // android.os.Parcelable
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.url);
        parcel.writeList(this.second);
    }

    public PPreview() {
    }

    protected PPreview(Parcel parcel) {
        this.url = parcel.readString();
        this.second = new ArrayList();
        parcel.readList(this.second, Integer.class.getClassLoader());
    }
}
