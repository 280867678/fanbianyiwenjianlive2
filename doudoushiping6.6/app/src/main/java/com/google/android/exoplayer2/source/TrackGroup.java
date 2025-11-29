package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.C6808a;
import java.util.Arrays;

/* loaded from: classes4.dex */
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
    public final int f19900a;

    /* renamed from: b */
    private final Format[] f19901b;

    /* renamed from: c */
    private int f19902c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TrackGroup(Format... formatArr) {
        C6808a.m47822b(formatArr.length > 0);
        this.f19901b = formatArr;
        this.f19900a = formatArr.length;
    }

    TrackGroup(Parcel parcel) {
        this.f19900a = parcel.readInt();
        this.f19901b = new Format[this.f19900a];
        for (int i = 0; i < this.f19900a; i++) {
            this.f19901b[i] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public Format m49639a(int i) {
        return this.f19901b[i];
    }

    /* renamed from: a */
    public int m49638a(Format format) {
        int i = 0;
        while (true) {
            Format[] formatArr = this.f19901b;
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
        if (this.f19902c == 0) {
            this.f19902c = 527 + Arrays.hashCode(this.f19901b);
        }
        return this.f19902c;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.f19900a == trackGroup.f19900a && Arrays.equals(this.f19901b, trackGroup.f19901b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f19900a);
        for (int i2 = 0; i2 < this.f19900a; i2++) {
            parcel.writeParcelable(this.f19901b[i2], 0);
        }
    }
}
