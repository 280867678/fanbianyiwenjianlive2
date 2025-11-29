package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new C1457a();

    /* renamed from: c */
    public final String f3445c;

    /* renamed from: d */
    public final String f3446d;

    /* renamed from: e */
    public final String f3447e;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.CommentFrame$a */
    /* loaded from: classes.dex */
    public static class C1457a implements Parcelable.Creator<CommentFrame> {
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
    }

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.f3445c = str;
        this.f3446d = str2;
        this.f3447e = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return C4643i0.m6264a((Object) this.f3446d, (Object) commentFrame.f3446d) && C4643i0.m6264a((Object) this.f3445c, (Object) commentFrame.f3445c) && C4643i0.m6264a((Object) this.f3447e, (Object) commentFrame.f3447e);
    }

    public int hashCode() {
        String str = this.f3445c;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3446d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3447e;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f3452b + ": language=" + this.f3445c + ", description=" + this.f3446d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3452b);
        parcel.writeString(this.f3445c);
        parcel.writeString(this.f3447e);
    }

    public CommentFrame(Parcel parcel) {
        super("COMM");
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3445c = readString;
        String readString2 = parcel.readString();
        C4643i0.m6265a(readString2);
        this.f3446d = readString2;
        String readString3 = parcel.readString();
        C4643i0.m6265a(readString3);
        this.f3447e = readString3;
    }
}
