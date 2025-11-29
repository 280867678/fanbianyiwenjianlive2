package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* loaded from: classes.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new C1476a();

    /* renamed from: b */
    public final int f3514b;

    /* renamed from: c */
    public final Format[] f3515c;

    /* renamed from: d */
    public int f3516d;

    /* renamed from: com.google.android.exoplayer2.source.TrackGroup$a */
    /* loaded from: classes.dex */
    public static class C1476a implements Parcelable.Creator<TrackGroup> {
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
        Assertions.m6341b(formatArr.length > 0);
        this.f3515c = formatArr;
        this.f3514b = formatArr.length;
    }

    /* renamed from: a */
    public Format m19095a(int i) {
        return this.f3515c[i];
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
        return this.f3514b == trackGroup.f3514b && Arrays.equals(this.f3515c, trackGroup.f3515c);
    }

    public int hashCode() {
        if (this.f3516d == 0) {
            this.f3516d = 527 + Arrays.hashCode(this.f3515c);
        }
        return this.f3516d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3514b);
        for (int i2 = 0; i2 < this.f3514b; i2++) {
            parcel.writeParcelable(this.f3515c[i2], 0);
        }
    }

    /* renamed from: a */
    public int m19094a(Format format) {
        int i = 0;
        while (true) {
            Format[] formatArr = this.f3515c;
            if (i >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i]) {
                return i;
            }
            i++;
        }
    }

    public TrackGroup(Parcel parcel) {
        this.f3514b = parcel.readInt();
        this.f3515c = new Format[this.f3514b];
        for (int i = 0; i < this.f3514b; i++) {
            this.f3515c[i] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }
}
