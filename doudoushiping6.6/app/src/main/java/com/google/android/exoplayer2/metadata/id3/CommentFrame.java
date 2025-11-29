package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;

/* loaded from: classes4.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new Parcelable.Creator<CommentFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.CommentFrame.1
        /* renamed from: a */
        public CommentFrame createFromParcel(Parcel parcel) {
            return new CommentFrame(parcel);
        }

        /* renamed from: a */
        public CommentFrame[] newArray(int i) {
            return new CommentFrame[i];
        }
    };

    /* renamed from: a */
    public static final String f19591a = "COMM";

    /* renamed from: b */
    public final String f19592b;

    /* renamed from: c */
    public final String f19593c;

    /* renamed from: d */
    public final String f19594d;

    public CommentFrame(String str, String str2, String str3) {
        super(f19591a);
        this.f19592b = str;
        this.f19593c = str2;
        this.f19594d = str3;
    }

    CommentFrame(Parcel parcel) {
        super(f19591a);
        this.f19592b = parcel.readString();
        this.f19593c = parcel.readString();
        this.f19594d = parcel.readString();
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return C6812ad.m47778a((Object) this.f19593c, (Object) commentFrame.f19593c) && C6812ad.m47778a((Object) this.f19592b, (Object) commentFrame.f19592b) && C6812ad.m47778a((Object) this.f19594d, (Object) commentFrame.f19594d);
    }

    public int hashCode() {
        String str = this.f19592b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19593c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19594d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f19600g + ": language=" + this.f19592b + ", description=" + this.f19593c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19600g);
        parcel.writeString(this.f19592b);
        parcel.writeString(this.f19594d);
    }
}
