package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroupArray implements Parcelable {

    /* renamed from: b */
    public final int f16881b;

    /* renamed from: c */
    public final TrackGroup[] f16882c;

    /* renamed from: d */
    public int f16883d;

    /* renamed from: a */
    public static final TrackGroupArray f16880a = new TrackGroupArray(new TrackGroup[0]);
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = new Parcelable.Creator<TrackGroupArray>() { // from class: com.google.android.exoplayer2.source.TrackGroupArray.1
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
    };

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.f16882c = trackGroupArr;
        this.f16881b = trackGroupArr.length;
    }

    /* renamed from: a */
    public TrackGroup m27960a(int i) {
        return this.f16882c[i];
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
        return this.f16881b == trackGroupArray.f16881b && Arrays.equals(this.f16882c, trackGroupArray.f16882c);
    }

    public int hashCode() {
        if (this.f16883d == 0) {
            this.f16883d = Arrays.hashCode(this.f16882c);
        }
        return this.f16883d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16881b);
        for (int i2 = 0; i2 < this.f16881b; i2++) {
            parcel.writeParcelable(this.f16882c[i2], 0);
        }
    }

    /* renamed from: a */
    public int m27959a(TrackGroup trackGroup) {
        for (int i = 0; i < this.f16881b; i++) {
            if (this.f16882c[i] == trackGroup) {
                return i;
            }
        }
        return -1;
    }

    public TrackGroupArray(Parcel parcel) {
        this.f16881b = parcel.readInt();
        this.f16882c = new TrackGroup[this.f16881b];
        for (int i = 0; i < this.f16881b; i++) {
            this.f16882c[i] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public boolean m27961a() {
        return this.f16881b == 0;
    }
}
