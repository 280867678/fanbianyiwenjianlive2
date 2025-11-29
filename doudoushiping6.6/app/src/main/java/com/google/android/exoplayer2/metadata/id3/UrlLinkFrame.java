package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;

/* loaded from: classes4.dex */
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
    public final String f19610a;

    /* renamed from: b */
    public final String f19611b;

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f19610a = str2;
        this.f19611b = str3;
    }

    UrlLinkFrame(Parcel parcel) {
        super(parcel.readString());
        this.f19610a = parcel.readString();
        this.f19611b = parcel.readString();
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f19600g.equals(urlLinkFrame.f19600g) && C6812ad.m47778a((Object) this.f19610a, (Object) urlLinkFrame.f19610a) && C6812ad.m47778a((Object) this.f19611b, (Object) urlLinkFrame.f19611b);
    }

    public int hashCode() {
        int hashCode = (527 + this.f19600g.hashCode()) * 31;
        String str = this.f19610a;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19611b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f19600g + ": url=" + this.f19611b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19600g);
        parcel.writeString(this.f19610a);
        parcel.writeString(this.f19611b);
    }
}
