package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroupArray implements Parcelable {

    /* renamed from: b  reason: collision with root package name */
    public final int f2522b;

    /* renamed from: c  reason: collision with root package name */
    public final TrackGroup[] f2523c;

    /* renamed from: d  reason: collision with root package name */
    public int f2524d;

    /* renamed from: e  reason: collision with root package name */
    public static final TrackGroupArray f2521e = new TrackGroupArray(new TrackGroup[0]);
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = new a();

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<TrackGroupArray> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroupArray createFromParcel(Parcel parcel) {
            return new TrackGroupArray(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroupArray[] newArray(int i2) {
            return new TrackGroupArray[i2];
        }
    }

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.f2523c = trackGroupArr;
        this.f2522b = trackGroupArr.length;
    }

    public TrackGroup a(int i2) {
        return this.f2523c[i2];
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
        return this.f2522b == trackGroupArray.f2522b && Arrays.equals(this.f2523c, trackGroupArray.f2523c);
    }

    public int hashCode() {
        if (this.f2524d == 0) {
            this.f2524d = Arrays.hashCode(this.f2523c);
        }
        return this.f2524d;
    }

    public boolean n() {
        return this.f2522b == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2522b);
        for (int i3 = 0; i3 < this.f2522b; i3++) {
            parcel.writeParcelable(this.f2523c[i3], 0);
        }
    }

    public int a(TrackGroup trackGroup) {
        for (int i2 = 0; i2 < this.f2522b; i2++) {
            if (this.f2523c[i2] == trackGroup) {
                return i2;
            }
        }
        return -1;
    }

    public TrackGroupArray(Parcel parcel) {
        this.f2522b = parcel.readInt();
        this.f2523c = new TrackGroup[this.f2522b];
        for (int i2 = 0; i2 < this.f2522b; i2++) {
            this.f2523c[i2] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }
}
