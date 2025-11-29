package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new Parcelable.Creator<InternalFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.InternalFrame.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InternalFrame[] newArray(int i) {
            return new InternalFrame[i];
        }
    };

    /* renamed from: b */
    public final String f16273b;

    /* renamed from: c */
    public final String f16274c;

    /* renamed from: d */
    public final String f16275d;

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.f16273b = str;
        this.f16274c = str2;
        this.f16275d = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return Util.m25334a((Object) this.f16274c, (Object) internalFrame.f16274c) && Util.m25334a((Object) this.f16273b, (Object) internalFrame.f16273b) && Util.m25334a((Object) this.f16275d, (Object) internalFrame.f16275d);
    }

    public int hashCode() {
        String str = this.f16273b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16274c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f16275d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f16272a;
        String str2 = this.f16273b;
        String str3 = this.f16274c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": domain=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16272a);
        parcel.writeString(this.f16273b);
        parcel.writeString(this.f16275d);
    }

    public InternalFrame(Parcel parcel) {
        super("----");
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16273b = readString;
        String readString2 = parcel.readString();
        Util.m25335a(readString2);
        this.f16274c = readString2;
        String readString3 = parcel.readString();
        Util.m25335a(readString3);
        this.f16275d = readString3;
    }
}
