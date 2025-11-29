package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;

/* loaded from: classes4.dex */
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
    public static final String f19601a = "----";

    /* renamed from: b */
    public final String f19602b;

    /* renamed from: c */
    public final String f19603c;

    /* renamed from: d */
    public final String f19604d;

    public InternalFrame(String str, String str2, String str3) {
        super(f19601a);
        this.f19602b = str;
        this.f19603c = str2;
        this.f19604d = str3;
    }

    InternalFrame(Parcel parcel) {
        super(f19601a);
        this.f19602b = (String) C6808a.m47828a(parcel.readString());
        this.f19603c = (String) C6808a.m47828a(parcel.readString());
        this.f19604d = (String) C6808a.m47828a(parcel.readString());
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return C6812ad.m47778a((Object) this.f19603c, (Object) internalFrame.f19603c) && C6812ad.m47778a((Object) this.f19602b, (Object) internalFrame.f19602b) && C6812ad.m47778a((Object) this.f19604d, (Object) internalFrame.f19604d);
    }

    public int hashCode() {
        String str = this.f19602b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19603c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19604d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f19600g + ": domain=" + this.f19602b + ", description=" + this.f19603c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19600g);
        parcel.writeString(this.f19602b);
        parcel.writeString(this.f19604d);
    }
}
