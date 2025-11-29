package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;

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
    public final String f17483a;

    /* renamed from: b */
    public final String f17484b;

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f17483a = str2;
        this.f17484b = str3;
    }

    UrlLinkFrame(Parcel parcel) {
        super(parcel.readString());
        this.f17483a = parcel.readString();
        this.f17484b = parcel.readString();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f17473g.equals(urlLinkFrame.f17473g) && C2855ab.m22955a((Object) this.f17483a, (Object) urlLinkFrame.f17483a) && C2855ab.m22955a((Object) this.f17484b, (Object) urlLinkFrame.f17484b);
    }

    public int hashCode() {
        int hashCode = (527 + this.f17473g.hashCode()) * 31;
        String str = this.f17483a;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17484b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f17473g + ": url=" + this.f17484b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17473g);
        parcel.writeString(this.f17483a);
        parcel.writeString(this.f17484b);
    }
}
