package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e.j.a.a.w0.e;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final int f2518b;

    /* renamed from: c  reason: collision with root package name */
    public final Format[] f2519c;

    /* renamed from: d  reason: collision with root package name */
    public int f2520d;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<TrackGroup> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroup createFromParcel(Parcel parcel) {
            return new TrackGroup(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroup[] newArray(int i2) {
            return new TrackGroup[i2];
        }
    }

    public TrackGroup(Format... formatArr) {
        e.b(formatArr.length > 0);
        this.f2519c = formatArr;
        this.f2518b = formatArr.length;
    }

    public Format a(int i2) {
        return this.f2519c[i2];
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
        return this.f2518b == trackGroup.f2518b && Arrays.equals(this.f2519c, trackGroup.f2519c);
    }

    public int hashCode() {
        if (this.f2520d == 0) {
            this.f2520d = 527 + Arrays.hashCode(this.f2519c);
        }
        return this.f2520d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2518b);
        for (int i3 = 0; i3 < this.f2518b; i3++) {
            parcel.writeParcelable(this.f2519c[i3], 0);
        }
    }

    public int a(Format format) {
        int i2 = 0;
        while (true) {
            Format[] formatArr = this.f2519c;
            if (i2 >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i2]) {
                return i2;
            }
            i2++;
        }
    }

    public TrackGroup(Parcel parcel) {
        this.f2518b = parcel.readInt();
        this.f2519c = new Format[this.f2518b];
        for (int i2 = 0; i2 < this.f2518b; i2++) {
            this.f2519c[i2] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }
}
