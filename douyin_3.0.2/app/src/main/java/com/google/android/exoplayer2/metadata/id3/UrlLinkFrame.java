package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;

/* loaded from: classes.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new Parcelable.Creator<UrlLinkFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.UrlLinkFrame.1
        /* renamed from: a */
        public UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        /* renamed from: a */
        public UrlLinkFrame[] newArray(int i) {
            return new UrlLinkFrame[i];
        }
    };

    /* renamed from: a */
    public final String f15457a;

    /* renamed from: b */
    public final String f15458b;

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f15457a = str2;
        this.f15458b = str3;
    }

    UrlLinkFrame(Parcel parcel) {
        super(parcel.readString());
        this.f15457a = parcel.readString();
        this.f15458b = parcel.readString();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f15447g.equals(urlLinkFrame.f15447g) && C2493ab.m20370a((Object) this.f15457a, (Object) urlLinkFrame.f15457a) && C2493ab.m20370a((Object) this.f15458b, (Object) urlLinkFrame.f15458b);
    }

    public int hashCode() {
        int hashCode = (527 + this.f15447g.hashCode()) * 31;
        String str = this.f15457a;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15458b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f15447g + ": url=" + this.f15458b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15447g);
        parcel.writeString(this.f15457a);
        parcel.writeString(this.f15458b);
    }
}
