package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new Parcelable.Creator<ChapterFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ChapterFrame.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChapterFrame[] newArray(int i) {
            return new ChapterFrame[i];
        }
    };

    /* renamed from: b */
    public final String f16249b;

    /* renamed from: c */
    public final int f16250c;

    /* renamed from: d */
    public final int f16251d;

    /* renamed from: e */
    public final long f16252e;

    /* renamed from: f */
    public final long f16253f;

    /* renamed from: g */
    public final Id3Frame[] f16254g;

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f16249b = str;
        this.f16250c = i;
        this.f16251d = i2;
        this.f16252e = j;
        this.f16253f = j2;
        this.f16254g = id3FrameArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f16250c == chapterFrame.f16250c && this.f16251d == chapterFrame.f16251d && this.f16252e == chapterFrame.f16252e && this.f16253f == chapterFrame.f16253f && Util.m25334a((Object) this.f16249b, (Object) chapterFrame.f16249b) && Arrays.equals(this.f16254g, chapterFrame.f16254g);
    }

    public int hashCode() {
        int i = (((((((527 + this.f16250c) * 31) + this.f16251d) * 31) + ((int) this.f16252e)) * 31) + ((int) this.f16253f)) * 31;
        String str = this.f16249b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16249b);
        parcel.writeInt(this.f16250c);
        parcel.writeInt(this.f16251d);
        parcel.writeLong(this.f16252e);
        parcel.writeLong(this.f16253f);
        parcel.writeInt(this.f16254g.length);
        for (Id3Frame id3Frame : this.f16254g) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16249b = readString;
        this.f16250c = parcel.readInt();
        this.f16251d = parcel.readInt();
        this.f16252e = parcel.readLong();
        this.f16253f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f16254g = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f16254g[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
