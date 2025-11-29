package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;

/* loaded from: classes4.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new Parcelable.Creator<TextInformationFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.TextInformationFrame.1
        /* renamed from: a */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel);
        }

        /* renamed from: a */
        public TextInformationFrame[] newArray(int i) {
            return new TextInformationFrame[i];
        }
    };

    /* renamed from: a */
    public final String f19608a;

    /* renamed from: b */
    public final String f19609b;

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.f19608a = str2;
        this.f19609b = str3;
    }

    TextInformationFrame(Parcel parcel) {
        super(parcel.readString());
        this.f19608a = parcel.readString();
        this.f19609b = parcel.readString();
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return this.f19600g.equals(textInformationFrame.f19600g) && C6812ad.m47778a((Object) this.f19608a, (Object) textInformationFrame.f19608a) && C6812ad.m47778a((Object) this.f19609b, (Object) textInformationFrame.f19609b);
    }

    public int hashCode() {
        int hashCode = (527 + this.f19600g.hashCode()) * 31;
        String str = this.f19608a;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19609b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f19600g + ": value=" + this.f19609b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19600g);
        parcel.writeString(this.f19608a);
        parcel.writeString(this.f19609b);
    }
}
