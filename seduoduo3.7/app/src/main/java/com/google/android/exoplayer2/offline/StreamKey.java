package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new Parcelable.Creator<StreamKey>() { // from class: com.google.android.exoplayer2.offline.StreamKey.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreamKey[] newArray(int i) {
            return new StreamKey[i];
        }
    };

    /* renamed from: a */
    public final int f16481a;

    /* renamed from: b */
    public final int f16482b;

    /* renamed from: c */
    public final int f16483c;

    public StreamKey(int i, int i2, int i3) {
        this.f16481a = i;
        this.f16482b = i2;
        this.f16483c = i3;
    }

    /* renamed from: a */
    public int compareTo(StreamKey streamKey) {
        int i = this.f16481a - streamKey.f16481a;
        if (i != 0) {
            return i;
        }
        int i2 = this.f16482b - streamKey.f16482b;
        return i2 == 0 ? this.f16483c - streamKey.f16483c : i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.f16481a == streamKey.f16481a && this.f16482b == streamKey.f16482b && this.f16483c == streamKey.f16483c;
    }

    public int hashCode() {
        return (((this.f16481a * 31) + this.f16482b) * 31) + this.f16483c;
    }

    public String toString() {
        int i = this.f16481a;
        int i2 = this.f16482b;
        int i3 = this.f16483c;
        StringBuilder sb = new StringBuilder(35);
        sb.append(i);
        sb.append(".");
        sb.append(i2);
        sb.append(".");
        sb.append(i3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16481a);
        parcel.writeInt(this.f16482b);
        parcel.writeInt(this.f16483c);
    }

    public StreamKey(Parcel parcel) {
        this.f16481a = parcel.readInt();
        this.f16482b = parcel.readInt();
        this.f16483c = parcel.readInt();
    }
}
