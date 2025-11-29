package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;

/* loaded from: classes.dex */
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
    public final String f15455a;

    /* renamed from: b */
    public final String f15456b;

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.f15455a = str2;
        this.f15456b = str3;
    }

    TextInformationFrame(Parcel parcel) {
        super(parcel.readString());
        this.f15455a = parcel.readString();
        this.f15456b = parcel.readString();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return this.f15447g.equals(textInformationFrame.f15447g) && C2493ab.m20370a((Object) this.f15455a, (Object) textInformationFrame.f15455a) && C2493ab.m20370a((Object) this.f15456b, (Object) textInformationFrame.f15456b);
    }

    public int hashCode() {
        int hashCode = (527 + this.f15447g.hashCode()) * 31;
        String str = this.f15455a;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15456b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f15447g + ": value=" + this.f15456b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15447g);
        parcel.writeString(this.f15455a);
        parcel.writeString(this.f15456b);
    }
}
