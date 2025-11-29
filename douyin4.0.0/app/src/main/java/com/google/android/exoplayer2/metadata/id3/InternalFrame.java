package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;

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
    public static final String f17474a = "----";

    /* renamed from: b */
    public final String f17475b;

    /* renamed from: c */
    public final String f17476c;

    /* renamed from: d */
    public final String f17477d;

    public InternalFrame(String str, String str2, String str3) {
        super(f17474a);
        this.f17475b = str;
        this.f17476c = str2;
        this.f17477d = str3;
    }

    InternalFrame(Parcel parcel) {
        super(f17474a);
        this.f17475b = (String) Assertions.m22991a(parcel.readString());
        this.f17476c = (String) Assertions.m22991a(parcel.readString());
        this.f17477d = (String) Assertions.m22991a(parcel.readString());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return C2855ab.m22955a((Object) this.f17476c, (Object) internalFrame.f17476c) && C2855ab.m22955a((Object) this.f17475b, (Object) internalFrame.f17475b) && C2855ab.m22955a((Object) this.f17477d, (Object) internalFrame.f17477d);
    }

    public int hashCode() {
        String str = this.f17475b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17476c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17477d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f17473g + ": domain=" + this.f17475b + ", description=" + this.f17476c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17473g);
        parcel.writeString(this.f17475b);
        parcel.writeString(this.f17477d);
    }
}
