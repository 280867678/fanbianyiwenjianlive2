package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroupArray implements Parcelable {

    /* renamed from: b */
    public final int f15755b;

    /* renamed from: c */
    private final TrackGroup[] f15756c;

    /* renamed from: d */
    private int f15757d;

    /* renamed from: a */
    public static final TrackGroupArray f15754a = new TrackGroupArray(new TrackGroup[0]);
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = new Parcelable.Creator<TrackGroupArray>() { // from class: com.google.android.exoplayer2.source.TrackGroupArray.1
        /* renamed from: a */
        public TrackGroupArray createFromParcel(Parcel parcel) {
            return new TrackGroupArray(parcel);
        }

        /* renamed from: a */
        public TrackGroupArray[] newArray(int i) {
            return new TrackGroupArray[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.f15756c = trackGroupArr;
        this.f15755b = trackGroupArr.length;
    }

    TrackGroupArray(Parcel parcel) {
        this.f15755b = parcel.readInt();
        this.f15756c = new TrackGroup[this.f15755b];
        for (int i = 0; i < this.f15755b; i++) {
            this.f15756c[i] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public TrackGroup m22210a(int i) {
        return this.f15756c[i];
    }

    /* renamed from: a */
    public int m22209a(TrackGroup trackGroup) {
        for (int i = 0; i < this.f15755b; i++) {
            if (this.f15756c[i] == trackGroup) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m22211a() {
        return this.f15755b == 0;
    }

    public int hashCode() {
        if (this.f15757d == 0) {
            this.f15757d = Arrays.hashCode(this.f15756c);
        }
        return this.f15757d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        return this.f15755b == trackGroupArray.f15755b && Arrays.equals(this.f15756c, trackGroupArray.f15756c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f15755b);
        for (int i2 = 0; i2 < this.f15755b; i2++) {
            parcel.writeParcelable(this.f15756c[i2], 0);
        }
    }
}
