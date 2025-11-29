package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public final int f2469c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2470d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2471e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f2472f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f2473g;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<MlltFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MlltFrame[] newArray(int i2) {
            return new MlltFrame[i2];
        }
    }

    public MlltFrame(int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f2469c = i2;
        this.f2470d = i3;
        this.f2471e = i4;
        this.f2472f = iArr;
        this.f2473g = iArr2;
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
        return this.f2469c == mlltFrame.f2469c && this.f2470d == mlltFrame.f2470d && this.f2471e == mlltFrame.f2471e && Arrays.equals(this.f2472f, mlltFrame.f2472f) && Arrays.equals(this.f2473g, mlltFrame.f2473g);
    }

    public int hashCode() {
        return ((((((((527 + this.f2469c) * 31) + this.f2470d) * 31) + this.f2471e) * 31) + Arrays.hashCode(this.f2472f)) * 31) + Arrays.hashCode(this.f2473g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2469c);
        parcel.writeInt(this.f2470d);
        parcel.writeInt(this.f2471e);
        parcel.writeIntArray(this.f2472f);
        parcel.writeIntArray(this.f2473g);
    }

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f2469c = parcel.readInt();
        this.f2470d = parcel.readInt();
        this.f2471e = parcel.readInt();
        this.f2472f = parcel.createIntArray();
        this.f2473g = parcel.createIntArray();
    }
}
