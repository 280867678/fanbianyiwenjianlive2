package com.luck.picture.lib.config;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.yalantis1.ucrop1.UCrop.Options;

public class UCropOptions extends Options implements Parcelable {
    public static final Creator<UCropOptions> CREATOR = new UCropOptions$1();

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
    }

    protected UCropOptions(Parcel parcel) {
    }
}
