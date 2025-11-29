package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new Parcelable.Creator<CommentFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.CommentFrame.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommentFrame createFromParcel(Parcel parcel) {
            return new CommentFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommentFrame[] newArray(int i) {
            return new CommentFrame[i];
        }
    };

    /* renamed from: b */
    public final String f16260b;

    /* renamed from: c */
    public final String f16261c;

    /* renamed from: d */
    public final String f16262d;

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.f16260b = str;
        this.f16261c = str2;
        this.f16262d = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return Util.m25334a((Object) this.f16261c, (Object) commentFrame.f16261c) && Util.m25334a((Object) this.f16260b, (Object) commentFrame.f16260b) && Util.m25334a((Object) this.f16262d, (Object) commentFrame.f16262d);
    }

    public int hashCode() {
        String str = this.f16260b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16261c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f16262d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f16272a;
        String str2 = this.f16260b;
        String str3 = this.f16261c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": language=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16272a);
        parcel.writeString(this.f16260b);
        parcel.writeString(this.f16262d);
    }

    public CommentFrame(Parcel parcel) {
        super("COMM");
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16260b = readString;
        String readString2 = parcel.readString();
        Util.m25335a(readString2);
        this.f16261c = readString2;
        String readString3 = parcel.readString();
        Util.m25335a(readString3);
        this.f16262d = readString3;
    }
}
