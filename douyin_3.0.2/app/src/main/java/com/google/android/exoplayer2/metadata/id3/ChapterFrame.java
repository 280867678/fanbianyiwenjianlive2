package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;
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
    public static final String f15425a = "CHAP";

    /* renamed from: b */
    public final String f15426b;

    /* renamed from: c */
    public final int f15427c;

    /* renamed from: d */
    public final int f15428d;

    /* renamed from: e */
    public final long f15429e;

    /* renamed from: f */
    public final long f15430f;

    /* renamed from: h */
    private final Id3Frame[] f15431h;

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] id3FrameArr) {
        super(f15425a);
        this.f15426b = str;
        this.f15427c = i;
        this.f15428d = i2;
        this.f15429e = j;
        this.f15430f = j2;
        this.f15431h = id3FrameArr;
    }

    ChapterFrame(Parcel parcel) {
        super(f15425a);
        this.f15426b = parcel.readString();
        this.f15427c = parcel.readInt();
        this.f15428d = parcel.readInt();
        this.f15429e = parcel.readLong();
        this.f15430f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f15431h = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f15431h[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public int m22524a() {
        return this.f15431h.length;
    }

    /* renamed from: a */
    public Id3Frame m22523a(int i) {
        return this.f15431h[i];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f15427c == chapterFrame.f15427c && this.f15428d == chapterFrame.f15428d && this.f15429e == chapterFrame.f15429e && this.f15430f == chapterFrame.f15430f && C2493ab.m20370a((Object) this.f15426b, (Object) chapterFrame.f15426b) && Arrays.equals(this.f15431h, chapterFrame.f15431h);
    }

    public int hashCode() {
        int i = (((((((527 + this.f15427c) * 31) + this.f15428d) * 31) + ((int) this.f15429e)) * 31) + ((int) this.f15430f)) * 31;
        String str = this.f15426b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15426b);
        parcel.writeInt(this.f15427c);
        parcel.writeInt(this.f15428d);
        parcel.writeLong(this.f15429e);
        parcel.writeLong(this.f15430f);
        parcel.writeInt(this.f15431h.length);
        for (Id3Frame id3Frame : this.f15431h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
