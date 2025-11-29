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
    public final int f17777a;

    /* renamed from: b */
    private final Format[] f17778b;

    /* renamed from: c */
    private int f17779c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TrackGroup(Format... formatArr) {
        Assertions.m22985b(formatArr.length > 0);
        this.f17778b = formatArr;
        this.f17777a = formatArr.length;
    }

    TrackGroup(Parcel parcel) {
        this.f17777a = parcel.readInt();
        this.f17778b = new Format[this.f17777a];
        for (int i = 0; i < this.f17777a; i++) {
            this.f17778b[i] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public Format m24800a(int i) {
        return this.f17778b[i];
    }

    /* renamed from: a */
    public int m24799a(Format format) {
        int i = 0;
        while (true) {
            Format[] formatArr = this.f17778b;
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
        if (this.f17779c == 0) {
            this.f17779c = 527 + Arrays.hashCode(this.f17778b);
        }
        return this.f17779c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.f17777a == trackGroup.f17777a && Arrays.equals(this.f17778b, trackGroup.f17778b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f17777a);
        for (int i2 = 0; i2 < this.f17777a; i2++) {
            parcel.writeParcelable(this.f17778b[i2], 0);
        }
    }
}
