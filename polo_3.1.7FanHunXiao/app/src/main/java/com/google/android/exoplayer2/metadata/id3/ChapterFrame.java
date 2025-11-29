package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new C1455a();

    /* renamed from: c */
    public final String f3434c;

    /* renamed from: d */
    public final int f3435d;

    /* renamed from: e */
    public final int f3436e;

    /* renamed from: f */
    public final long f3437f;

    /* renamed from: g */
    public final long f3438g;

    /* renamed from: h */
    public final Id3Frame[] f3439h;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.ChapterFrame$a */
    /* loaded from: classes.dex */
    public static class C1455a implements Parcelable.Creator<ChapterFrame> {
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
    }

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f3434c = str;
        this.f3435d = i;
        this.f3436e = i2;
        this.f3437f = j;
        this.f3438g = j2;
        this.f3439h = id3FrameArr;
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
        return this.f3435d == chapterFrame.f3435d && this.f3436e == chapterFrame.f3436e && this.f3437f == chapterFrame.f3437f && this.f3438g == chapterFrame.f3438g && C4643i0.m6264a((Object) this.f3434c, (Object) chapterFrame.f3434c) && Arrays.equals(this.f3439h, chapterFrame.f3439h);
    }

    public int hashCode() {
        int i = (((((((527 + this.f3435d) * 31) + this.f3436e) * 31) + ((int) this.f3437f)) * 31) + ((int) this.f3438g)) * 31;
        String str = this.f3434c;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3434c);
        parcel.writeInt(this.f3435d);
        parcel.writeInt(this.f3436e);
        parcel.writeLong(this.f3437f);
        parcel.writeLong(this.f3438g);
        parcel.writeInt(this.f3439h.length);
        for (Id3Frame id3Frame : this.f3439h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3434c = readString;
        this.f3435d = parcel.readInt();
        this.f3436e = parcel.readInt();
        this.f3437f = parcel.readLong();
        this.f3438g = parcel.readLong();
        int readInt = parcel.readInt();
        this.f3439h = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f3439h[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
