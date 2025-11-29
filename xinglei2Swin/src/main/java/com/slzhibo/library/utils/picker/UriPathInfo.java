package com.slzhibo.library.utils.picker;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.io.Serializable;

public class UriPathInfo implements Serializable, Parcelable {
    public static final Creator<UriPathInfo> CREATOR = new Creator<UriPathInfo>() {
        public UriPathInfo createFromParcel(Parcel parcel) {
            return new UriPathInfo(parcel);
        }

        public UriPathInfo[] newArray(int i) {
            return new UriPathInfo[i];
        }
    };
    public String absolutePath;
    public Uri uri;

    public int describeContents() {
        return 0;
    }

    public UriPathInfo(Uri uri, String str) {
        this.uri = uri;
        this.absolutePath = str;
    }

    protected UriPathInfo(Parcel parcel) {
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.absolutePath = parcel.readString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.uri, i);
        parcel.writeString(this.absolutePath);
    }
}
