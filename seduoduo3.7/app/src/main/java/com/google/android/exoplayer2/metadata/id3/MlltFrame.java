package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new Parcelable.Creator<MlltFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.MlltFrame.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MlltFrame[] newArray(int i) {
            return new MlltFrame[i];
        }
    };

    /* renamed from: b */
    public final int f16276b;

    /* renamed from: c */
    public final int f16277c;

    /* renamed from: d */
    public final int f16278d;

    /* renamed from: e */
    public final int[] f16279e;

    /* renamed from: f */
    public final int[] f16280f;

    public MlltFrame(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f16276b = i;
        this.f16277c = i2;
        this.f16278d = i3;
        this.f16279e = iArr;
        this.f16280f = iArr2;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame mlltFrame = (MlltFrame) obj;
        return this.f16276b == mlltFrame.f16276b && this.f16277c == mlltFrame.f16277c && this.f16278d == mlltFrame.f16278d && Arrays.equals(this.f16279e, mlltFrame.f16279e) && Arrays.equals(this.f16280f, mlltFrame.f16280f);
    }

    public int hashCode() {
        return ((((((((527 + this.f16276b) * 31) + this.f16277c) * 31) + this.f16278d) * 31) + Arrays.hashCode(this.f16279e)) * 31) + Arrays.hashCode(this.f16280f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16276b);
        parcel.writeInt(this.f16277c);
        parcel.writeInt(this.f16278d);
        parcel.writeIntArray(this.f16279e);
        parcel.writeIntArray(this.f16280f);
    }

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f16276b = parcel.readInt();
        this.f16277c = parcel.readInt();
        this.f16278d = parcel.readInt();
        int[] createIntArray = parcel.createIntArray();
        Util.m25335a(createIntArray);
        this.f16279e = createIntArray;
        int[] createIntArray2 = parcel.createIntArray();
        Util.m25335a(createIntArray2);
        this.f16280f = createIntArray2;
    }
}
