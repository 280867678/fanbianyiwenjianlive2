package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new Parcelable.Creator<TrackGroup>() { // from class: com.google.android.exoplayer2.source.TrackGroup.1
        /* renamed from: a */
        public TrackGroup createFromParcel(Parcel parcel) {
            return new TrackGroup(parcel);
        }

        /* renamed from: a */
        public TrackGroup[] newArray(int i) {
            return new TrackGroup[i];
        }
    };

    /* renamed from: a */
    public final int f15751a;

    /* renamed from: b */
    private final Format[] f15752b;

    /* renamed from: c */
    private int f15753c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TrackGroup(Format... formatArr) {
        Assertions.m20400b(formatArr.length > 0);
        this.f15752b = formatArr;
        this.f15751a = formatArr.length;
    }

    TrackGroup(Parcel parcel) {
        this.f15751a = parcel.readInt();
        this.f15752b = new Format[this.f15751a];
        for (int i = 0; i < this.f15751a; i++) {
            this.f15752b[i] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public Format m22215a(int i) {
        return this.f15752b[i];
    }

    /* renamed from: a */
    public int m22214a(Format format) {
        int i = 0;
        while (true) {
            Format[] formatArr = this.f15752b;
            if (i >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i]) {
                return i;
            }
            i++;
        }
    }

    public int hashCode() {
        if (this.f15753c == 0) {
            this.f15753c = 527 + Arrays.hashCode(this.f15752b);
        }
        return this.f15753c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.f15751a == trackGroup.f15751a && Arrays.equals(this.f15752b, trackGroup.f15752b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f15751a);
        for (int i2 = 0; i2 < this.f15751a; i2++) {
            parcel.writeParcelable(this.f15752b[i2], 0);
        }
    }
}
