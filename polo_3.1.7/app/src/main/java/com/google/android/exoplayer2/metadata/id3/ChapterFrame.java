package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public final String f2447c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2448d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2449e;

    /* renamed from: f  reason: collision with root package name */
    public final long f2450f;

    /* renamed from: g  reason: collision with root package name */
    public final long f2451g;

    /* renamed from: h  reason: collision with root package name */
    public final Id3Frame[] f2452h;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<ChapterFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChapterFrame[] newArray(int i2) {
            return new ChapterFrame[i2];
        }
    }

    public ChapterFrame(String str, int i2, int i3, long j, long j2, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f2447c = str;
        this.f2448d = i2;
        this.f2449e = i3;
        this.f2450f = j;
        this.f2451g = j2;
        this.f2452h = id3FrameArr;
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
        return this.f2448d == chapterFrame.f2448d && this.f2449e == chapterFrame.f2449e && this.f2450f == chapterFrame.f2450f && this.f2451g == chapterFrame.f2451g && i0.a((Object) this.f2447c, (Object) chapterFrame.f2447c) && Arrays.equals(this.f2452h, chapterFrame.f2452h);
    }

    public int hashCode() {
        int i2 = (((((((527 + this.f2448d) * 31) + this.f2449e) * 31) + ((int) this.f2450f)) * 31) + ((int) this.f2451g)) * 31;
        String str = this.f2447c;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2447c);
        parcel.writeInt(this.f2448d);
        parcel.writeInt(this.f2449e);
        parcel.writeLong(this.f2450f);
        parcel.writeLong(this.f2451g);
        parcel.writeInt(this.f2452h.length);
        for (Id3Frame id3Frame : this.f2452h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        String readString = parcel.readString();
        i0.a(readString);
        this.f2447c = readString;
        this.f2448d = parcel.readInt();
        this.f2449e = parcel.readInt();
        this.f2450f = parcel.readLong();
        this.f2451g = parcel.readLong();
        int readInt = parcel.readInt();
        this.f2452h = new Id3Frame[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.f2452h[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
