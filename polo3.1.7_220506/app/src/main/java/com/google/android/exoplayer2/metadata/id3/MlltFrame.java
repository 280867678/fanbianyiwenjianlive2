package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new C1460a();

    /* renamed from: c */
    public final int f3456c;

    /* renamed from: d */
    public final int f3457d;

    /* renamed from: e */
    public final int f3458e;

    /* renamed from: f */
    public final int[] f3459f;

    /* renamed from: g */
    public final int[] f3460g;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.MlltFrame$a */
    /* loaded from: classes.dex */
    public static class C1460a implements Parcelable.Creator<MlltFrame> {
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
    }

    public MlltFrame(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f3456c = i;
        this.f3457d = i2;
        this.f3458e = i3;
        this.f3459f = iArr;
        this.f3460g = iArr2;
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
        return this.f3456c == mlltFrame.f3456c && this.f3457d == mlltFrame.f3457d && this.f3458e == mlltFrame.f3458e && Arrays.equals(this.f3459f, mlltFrame.f3459f) && Arrays.equals(this.f3460g, mlltFrame.f3460g);
    }

    public int hashCode() {
        return ((((((((527 + this.f3456c) * 31) + this.f3457d) * 31) + this.f3458e) * 31) + Arrays.hashCode(this.f3459f)) * 31) + Arrays.hashCode(this.f3460g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3456c);
        parcel.writeInt(this.f3457d);
        parcel.writeInt(this.f3458e);
        parcel.writeIntArray(this.f3459f);
        parcel.writeIntArray(this.f3460g);
    }

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f3456c = parcel.readInt();
        this.f3457d = parcel.readInt();
        this.f3458e = parcel.readInt();
        this.f3459f = parcel.createIntArray();
        this.f3460g = parcel.createIntArray();
    }
}
