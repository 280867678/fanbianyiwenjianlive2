package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class TrackGroupArray implements Parcelable {

    /* renamed from: b */
    public final int f19904b;

    /* renamed from: c */
    private final TrackGroup[] f19905c;

    /* renamed from: d */
    private int f19906d;

    /* renamed from: a */
    public static final TrackGroupArray f19903a = new TrackGroupArray(new TrackGroup[0]);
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
        this.f19905c = trackGroupArr;
        this.f19904b = trackGroupArr.length;
    }

    TrackGroupArray(Parcel parcel) {
        this.f19904b = parcel.readInt();
        this.f19905c = new TrackGroup[this.f19904b];
        for (int i = 0; i < this.f19904b; i++) {
            this.f19905c[i] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public TrackGroup m49634a(int i) {
        return this.f19905c[i];
    }

    /* renamed from: a */
    public int m49633a(TrackGroup trackGroup) {
        for (int i = 0; i < this.f19904b; i++) {
            if (this.f19905c[i] == trackGroup) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m49635a() {
        return this.f19904b == 0;
    }

    public int hashCode() {
        if (this.f19906d == 0) {
            this.f19906d = Arrays.hashCode(this.f19905c);
        }
        return this.f19906d;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        return this.f19904b == trackGroupArray.f19904b && Arrays.equals(this.f19905c, trackGroupArray.f19905c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f19904b);
        for (int i2 = 0; i2 < this.f19904b; i2++) {
            parcel.writeParcelable(this.f19905c[i2], 0);
        }
    }
}
