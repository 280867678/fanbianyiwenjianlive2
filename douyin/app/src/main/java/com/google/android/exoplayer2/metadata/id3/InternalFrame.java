package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.b0;

/* loaded from: classes.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new a();
    public static final String s0 = "----";
    public final String p0;
    public final String q0;
    public final String r0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<InternalFrame> {
        a() {
        }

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
    }

    public InternalFrame(String str, String str2, String str3) {
        super(s0);
        this.p0 = str;
        this.q0 = str2;
        this.r0 = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return b0.a((Object) this.q0, (Object) internalFrame.q0) && b0.a((Object) this.p0, (Object) internalFrame.p0) && b0.a((Object) this.r0, (Object) internalFrame.r0);
    }

    public int hashCode() {
        String str = this.p0;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.q0;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.r0;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.o0 + ": domain=" + this.p0 + ", description=" + this.q0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0);
        parcel.writeString(this.p0);
        parcel.writeString(this.r0);
    }

    InternalFrame(Parcel parcel) {
        super(s0);
        this.p0 = (String) com.google.android.exoplayer2.util.a.a(parcel.readString());
        this.q0 = (String) com.google.android.exoplayer2.util.a.a(parcel.readString());
        this.r0 = (String) com.google.android.exoplayer2.util.a.a(parcel.readString());
    }
}
