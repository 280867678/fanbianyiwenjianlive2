package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;

/* loaded from: classes.dex */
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
    public static final String f17464a = "COMM";

    /* renamed from: b */
    public final String f17465b;

    /* renamed from: c */
    public final String f17466c;

    /* renamed from: d */
    public final String f17467d;

    public CommentFrame(String str, String str2, String str3) {
        super(f17464a);
        this.f17465b = str;
        this.f17466c = str2;
        this.f17467d = str3;
    }

    CommentFrame(Parcel parcel) {
        super(f17464a);
        this.f17465b = parcel.readString();
        this.f17466c = parcel.readString();
        this.f17467d = parcel.readString();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return C2855ab.m22955a((Object) this.f17466c, (Object) commentFrame.f17466c) && C2855ab.m22955a((Object) this.f17465b, (Object) commentFrame.f17465b) && C2855ab.m22955a((Object) this.f17467d, (Object) commentFrame.f17467d);
    }

    public int hashCode() {
        String str = this.f17465b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17466c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17467d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f17473g + ": language=" + this.f17465b + ", description=" + this.f17466c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17473g);
        parcel.writeString(this.f17465b);
        parcel.writeString(this.f17467d);
    }
}
