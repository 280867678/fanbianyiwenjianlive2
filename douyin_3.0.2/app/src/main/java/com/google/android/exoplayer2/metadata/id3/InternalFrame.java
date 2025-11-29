package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;

/* loaded from: classes.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new Parcelable.Creator<InternalFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.InternalFrame.1
        /* renamed from: a */
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        /* renamed from: a */
        public InternalFrame[] newArray(int i) {
            return new InternalFrame[i];
        }
    };

    /* renamed from: a */
    public static final String f15448a = "----";

    /* renamed from: b */
    public final String f15449b;

    /* renamed from: c */
    public final String f15450c;

    /* renamed from: d */
    public final String f15451d;

    public InternalFrame(String str, String str2, String str3) {
        super(f15448a);
        this.f15449b = str;
        this.f15450c = str2;
        this.f15451d = str3;
    }

    InternalFrame(Parcel parcel) {
        super(f15448a);
        this.f15449b = (String) Assertions.m20406a(parcel.readString());
        this.f15450c = (String) Assertions.m20406a(parcel.readString());
        this.f15451d = (String) Assertions.m20406a(parcel.readString());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return C2493ab.m20370a((Object) this.f15450c, (Object) internalFrame.f15450c) && C2493ab.m20370a((Object) this.f15449b, (Object) internalFrame.f15449b) && C2493ab.m20370a((Object) this.f15451d, (Object) internalFrame.f15451d);
    }

    public int hashCode() {
        String str = this.f15449b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15450c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f15451d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f15447g + ": domain=" + this.f15449b + ", description=" + this.f15450c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15447g);
        parcel.writeString(this.f15449b);
        parcel.writeString(this.f15451d);
    }
}
