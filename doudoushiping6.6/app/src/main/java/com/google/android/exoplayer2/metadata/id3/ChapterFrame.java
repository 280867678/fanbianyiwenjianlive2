package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* loaded from: classes4.dex */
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
    public static final String f19578a = "CHAP";

    /* renamed from: b */
    public final String f19579b;

    /* renamed from: c */
    public final int f19580c;

    /* renamed from: d */
    public final int f19581d;

    /* renamed from: e */
    public final long f19582e;

    /* renamed from: f */
    public final long f19583f;

    /* renamed from: h */
    private final Id3Frame[] f19584h;

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] id3FrameArr) {
        super(f19578a);
        this.f19579b = str;
        this.f19580c = i;
        this.f19581d = i2;
        this.f19582e = j;
        this.f19583f = j2;
        this.f19584h = id3FrameArr;
    }

    ChapterFrame(Parcel parcel) {
        super(f19578a);
        this.f19579b = parcel.readString();
        this.f19580c = parcel.readInt();
        this.f19581d = parcel.readInt();
        this.f19582e = parcel.readLong();
        this.f19583f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f19584h = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f19584h[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public int m49925a() {
        return this.f19584h.length;
    }

    /* renamed from: a */
    public Id3Frame m49924a(int i) {
        return this.f19584h[i];
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f19580c == chapterFrame.f19580c && this.f19581d == chapterFrame.f19581d && this.f19582e == chapterFrame.f19582e && this.f19583f == chapterFrame.f19583f && C6812ad.m47778a((Object) this.f19579b, (Object) chapterFrame.f19579b) && Arrays.equals(this.f19584h, chapterFrame.f19584h);
    }

    public int hashCode() {
        int i = (((((((527 + this.f19580c) * 31) + this.f19581d) * 31) + ((int) this.f19582e)) * 31) + ((int) this.f19583f)) * 31;
        String str = this.f19579b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19579b);
        parcel.writeInt(this.f19580c);
        parcel.writeInt(this.f19581d);
        parcel.writeLong(this.f19582e);
        parcel.writeLong(this.f19583f);
        parcel.writeInt(this.f19584h.length);
        for (Id3Frame id3Frame : this.f19584h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
