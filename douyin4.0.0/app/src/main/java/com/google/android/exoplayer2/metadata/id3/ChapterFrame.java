package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new Parcelable.Creator<ChapterFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ChapterFrame.1
        /* renamed from: a */
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        /* renamed from: a */
        public ChapterFrame[] newArray(int i) {
            return new ChapterFrame[i];
        }
    };

    /* renamed from: a */
    public static final String f17451a = "CHAP";

    /* renamed from: b */
    public final String f17452b;

    /* renamed from: c */
    public final int f17453c;

    /* renamed from: d */
    public final int f17454d;

    /* renamed from: e */
    public final long f17455e;

    /* renamed from: f */
    public final long f17456f;

    /* renamed from: h */
    private final Id3Frame[] f17457h;

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] id3FrameArr) {
        super(f17451a);
        this.f17452b = str;
        this.f17453c = i;
        this.f17454d = i2;
        this.f17455e = j;
        this.f17456f = j2;
        this.f17457h = id3FrameArr;
    }

    ChapterFrame(Parcel parcel) {
        super(f17451a);
        this.f17452b = parcel.readString();
        this.f17453c = parcel.readInt();
        this.f17454d = parcel.readInt();
        this.f17455e = parcel.readLong();
        this.f17456f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f17457h = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f17457h[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public int m25109a() {
        return this.f17457h.length;
    }

    /* renamed from: a */
    public Id3Frame m25108a(int i) {
        return this.f17457h[i];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f17453c == chapterFrame.f17453c && this.f17454d == chapterFrame.f17454d && this.f17455e == chapterFrame.f17455e && this.f17456f == chapterFrame.f17456f && C2855ab.m22955a((Object) this.f17452b, (Object) chapterFrame.f17452b) && Arrays.equals(this.f17457h, chapterFrame.f17457h);
    }

    public int hashCode() {
        int i = (((((((527 + this.f17453c) * 31) + this.f17454d) * 31) + ((int) this.f17455e)) * 31) + ((int) this.f17456f)) * 31;
        String str = this.f17452b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17452b);
        parcel.writeInt(this.f17453c);
        parcel.writeInt(this.f17454d);
        parcel.writeLong(this.f17455e);
        parcel.writeLong(this.f17456f);
        parcel.writeInt(this.f17457h.length);
        for (Id3Frame id3Frame : this.f17457h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
