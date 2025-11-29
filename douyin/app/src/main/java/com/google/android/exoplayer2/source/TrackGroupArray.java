package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroupArray implements Parcelable {
    public final int o0;
    private final TrackGroup[] p0;
    private int q0;
    public static final TrackGroupArray r0 = new TrackGroupArray(new TrackGroup[0]);
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = new a();

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<TrackGroupArray> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroupArray createFromParcel(Parcel parcel) {
            return new TrackGroupArray(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroupArray[] newArray(int i) {
            return new TrackGroupArray[i];
        }
    }

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.p0 = trackGroupArr;
        this.o0 = trackGroupArr.length;
    }

    public TrackGroup a(int i) {
        return this.p0[i];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroupArray.class != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        return this.o0 == trackGroupArray.o0 && Arrays.equals(this.p0, trackGroupArray.p0);
    }

    public int hashCode() {
        if (this.q0 == 0) {
            this.q0 = Arrays.hashCode(this.p0);
        }
        return this.q0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0);
        for (int i2 = 0; i2 < this.o0; i2++) {
            parcel.writeParcelable(this.p0[i2], 0);
        }
    }

    public int a(TrackGroup trackGroup) {
        for (int i = 0; i < this.o0; i++) {
            if (this.p0[i] == trackGroup) {
                return i;
            }
        }
        return -1;
    }

    TrackGroupArray(Parcel parcel) {
        this.o0 = parcel.readInt();
        this.p0 = new TrackGroup[this.o0];
        for (int i = 0; i < this.o0; i++) {
            this.p0[i] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }

    public boolean a() {
        return this.o0 == 0;
    }
}
