package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.b0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new a();
    public static final String v0 = "CHAP";
    public final String p0;
    public final int q0;
    public final int r0;
    public final long s0;
    public final long t0;
    private final Id3Frame[] u0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<ChapterFrame> {
        a() {
        }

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
        super(v0);
        this.p0 = str;
        this.q0 = i;
        this.r0 = i2;
        this.s0 = j;
        this.t0 = j2;
        this.u0 = id3FrameArr;
    }

    public int a() {
        return this.u0.length;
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
        return this.q0 == chapterFrame.q0 && this.r0 == chapterFrame.r0 && this.s0 == chapterFrame.s0 && this.t0 == chapterFrame.t0 && b0.a((Object) this.p0, (Object) chapterFrame.p0) && Arrays.equals(this.u0, chapterFrame.u0);
    }

    public int hashCode() {
        int i = (((((((527 + this.q0) * 31) + this.r0) * 31) + ((int) this.s0)) * 31) + ((int) this.t0)) * 31;
        String str = this.p0;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.p0);
        parcel.writeInt(this.q0);
        parcel.writeInt(this.r0);
        parcel.writeLong(this.s0);
        parcel.writeLong(this.t0);
        parcel.writeInt(this.u0.length);
        for (Id3Frame id3Frame : this.u0) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public Id3Frame a(int i) {
        return this.u0[i];
    }

    ChapterFrame(Parcel parcel) {
        super(v0);
        this.p0 = parcel.readString();
        this.q0 = parcel.readInt();
        this.r0 = parcel.readInt();
        this.s0 = parcel.readLong();
        this.t0 = parcel.readLong();
        int readInt = parcel.readInt();
        this.u0 = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.u0[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
