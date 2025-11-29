package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroupArray implements Parcelable {

    /* renamed from: b */
    public final int f17781b;

    /* renamed from: c */
    private final TrackGroup[] f17782c;

    /* renamed from: d */
    private int f17783d;

    /* renamed from: a */
    public static final TrackGroupArray f17780a = new TrackGroupArray(new TrackGroup[0]);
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
        this.f17782c = trackGroupArr;
        this.f17781b = trackGroupArr.length;
    }

    TrackGroupArray(Parcel parcel) {
        this.f17781b = parcel.readInt();
        this.f17782c = new TrackGroup[this.f17781b];
        for (int i = 0; i < this.f17781b; i++) {
            this.f17782c[i] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public TrackGroup m24795a(int i) {
        return this.f17782c[i];
    }

    /* renamed from: a */
    public int m24794a(TrackGroup trackGroup) {
        for (int i = 0; i < this.f17781b; i++) {
            if (this.f17782c[i] == trackGroup) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m24796a() {
        return this.f17781b == 0;
    }

    public int hashCode() {
        if (this.f17783d == 0) {
            this.f17783d = Arrays.hashCode(this.f17782c);
        }
        return this.f17783d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        return this.f17781b == trackGroupArray.f17781b && Arrays.equals(this.f17782c, trackGroupArray.f17782c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f17781b);
        for (int i2 = 0; i2 < this.f17781b; i2++) {
            parcel.writeParcelable(this.f17782c[i2], 0);
        }
    }
}
