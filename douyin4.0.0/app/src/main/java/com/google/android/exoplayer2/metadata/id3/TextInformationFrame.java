package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;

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
    public final String f17481a;

    /* renamed from: b */
    public final String f17482b;

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.f17481a = str2;
        this.f17482b = str3;
    }

    TextInformationFrame(Parcel parcel) {
        super(parcel.readString());
        this.f17481a = parcel.readString();
        this.f17482b = parcel.readString();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return this.f17473g.equals(textInformationFrame.f17473g) && C2855ab.m22955a((Object) this.f17481a, (Object) textInformationFrame.f17481a) && C2855ab.m22955a((Object) this.f17482b, (Object) textInformationFrame.f17482b);
    }

    public int hashCode() {
        int hashCode = (527 + this.f17473g.hashCode()) * 31;
        String str = this.f17481a;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17482b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f17473g + ": value=" + this.f17482b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17473g);
        parcel.writeString(this.f17481a);
        parcel.writeString(this.f17482b);
    }
}
