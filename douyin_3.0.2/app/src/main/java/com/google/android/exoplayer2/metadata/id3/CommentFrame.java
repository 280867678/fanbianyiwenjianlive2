package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;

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
    public static final String f15438a = "COMM";

    /* renamed from: b */
    public final String f15439b;

    /* renamed from: c */
    public final String f15440c;

    /* renamed from: d */
    public final String f15441d;

    public CommentFrame(String str, String str2, String str3) {
        super(f15438a);
        this.f15439b = str;
        this.f15440c = str2;
        this.f15441d = str3;
    }

    CommentFrame(Parcel parcel) {
        super(f15438a);
        this.f15439b = parcel.readString();
        this.f15440c = parcel.readString();
        this.f15441d = parcel.readString();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return C2493ab.m20370a((Object) this.f15440c, (Object) commentFrame.f15440c) && C2493ab.m20370a((Object) this.f15439b, (Object) commentFrame.f15439b) && C2493ab.m20370a((Object) this.f15441d, (Object) commentFrame.f15441d);
    }

    public int hashCode() {
        String str = this.f15439b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15440c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f15441d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f15447g + ": language=" + this.f15439b + ", description=" + this.f15440c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15447g);
        parcel.writeString(this.f15439b);
        parcel.writeString(this.f15441d);
    }
}
