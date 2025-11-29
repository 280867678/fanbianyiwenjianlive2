package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroupArray implements Parcelable {

    /* renamed from: b */
    public final int f3518b;

    /* renamed from: c */
    public final TrackGroup[] f3519c;

    /* renamed from: d */
    public int f3520d;

    /* renamed from: e */
    public static final TrackGroupArray f3517e = new TrackGroupArray(new TrackGroup[0]);
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = new C1477a();

    /* renamed from: com.google.android.exoplayer2.source.TrackGroupArray$a */
    /* loaded from: classes.dex */
    public static class C1477a implements Parcelable.Creator<TrackGroupArray> {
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
        this.f3519c = trackGroupArr;
        this.f3518b = trackGroupArr.length;
    }

    /* renamed from: a */
    public TrackGroup m19093a(int i) {
        return this.f3519c[i];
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
        return this.f3518b == trackGroupArray.f3518b && Arrays.equals(this.f3519c, trackGroupArray.f3519c);
    }

    public int hashCode() {
        if (this.f3520d == 0) {
            this.f3520d = Arrays.hashCode(this.f3519c);
        }
        return this.f3520d;
    }

    /* renamed from: n */
    public boolean m19091n() {
        return this.f3518b == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3518b);
        for (int i2 = 0; i2 < this.f3518b; i2++) {
            parcel.writeParcelable(this.f3519c[i2], 0);
        }
    }

    /* renamed from: a */
    public int m19092a(TrackGroup trackGroup) {
        for (int i = 0; i < this.f3518b; i++) {
            if (this.f3519c[i] == trackGroup) {
                return i;
            }
        }
        return -1;
    }

    public TrackGroupArray(Parcel parcel) {
        this.f3518b = parcel.readInt();
        this.f3519c = new TrackGroup[this.f3518b];
        for (int i = 0; i < this.f3518b; i++) {
            this.f3519c[i] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }
}
