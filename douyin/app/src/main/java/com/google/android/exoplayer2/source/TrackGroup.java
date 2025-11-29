package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new a();
    public final int o0;
    private final Format[] p0;
    private int q0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<TrackGroup> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroup createFromParcel(Parcel parcel) {
            return new TrackGroup(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroup[] newArray(int i) {
            return new TrackGroup[i];
        }
    }

    public TrackGroup(Format... formatArr) {
        com.google.android.exoplayer2.util.a.b(formatArr.length > 0);
        this.p0 = formatArr;
        this.o0 = formatArr.length;
    }

    public Format a(int i) {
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
        if (obj == null || TrackGroup.class != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.o0 == trackGroup.o0 && Arrays.equals(this.p0, trackGroup.p0);
    }

    public int hashCode() {
        if (this.q0 == 0) {
            this.q0 = 527 + Arrays.hashCode(this.p0);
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

    public int a(Format format) {
        int i = 0;
        while (true) {
            Format[] formatArr = this.p0;
            if (i >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i]) {
                return i;
            }
            i++;
        }
    }

    TrackGroup(Parcel parcel) {
        this.o0 = parcel.readInt();
        this.p0 = new Format[this.o0];
        for (int i = 0; i < this.o0; i++) {
            this.p0[i] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }
}
