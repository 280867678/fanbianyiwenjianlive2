package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;

/* loaded from: classes.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public final String f2458c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2459d;

    /* renamed from: e  reason: collision with root package name */
    public final String f2460e;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<CommentFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommentFrame createFromParcel(Parcel parcel) {
            return new CommentFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommentFrame[] newArray(int i2) {
            return new CommentFrame[i2];
        }
    }

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.f2458c = str;
        this.f2459d = str2;
        this.f2460e = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return i0.a((Object) this.f2459d, (Object) commentFrame.f2459d) && i0.a((Object) this.f2458c, (Object) commentFrame.f2458c) && i0.a((Object) this.f2460e, (Object) commentFrame.f2460e);
    }

    public int hashCode() {
        String str = this.f2458c;
        int i2 = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2459d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f2460e;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return hashCode2 + i2;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f2465b + ": language=" + this.f2458c + ", description=" + this.f2459d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2465b);
        parcel.writeString(this.f2458c);
        parcel.writeString(this.f2460e);
    }

    public CommentFrame(Parcel parcel) {
        super("COMM");
        String readString = parcel.readString();
        i0.a(readString);
        this.f2458c = readString;
        String readString2 = parcel.readString();
        i0.a(readString2);
        this.f2459d = readString2;
        String readString3 = parcel.readString();
        i0.a(readString3);
        this.f2460e = readString3;
    }
}
