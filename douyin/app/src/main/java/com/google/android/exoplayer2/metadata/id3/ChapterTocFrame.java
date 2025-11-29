package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.b0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new a();
    public static final String u0 = "CTOC";
    public final String p0;
    public final boolean q0;
    public final boolean r0;
    public final String[] s0;
    private final Id3Frame[] t0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<ChapterTocFrame> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChapterTocFrame[] newArray(int i) {
            return new ChapterTocFrame[i];
        }
    }

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super(u0);
        this.p0 = str;
        this.q0 = z;
        this.r0 = z2;
        this.s0 = strArr;
        this.t0 = id3FrameArr;
    }

    public int a() {
        return this.t0.length;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.q0 == chapterTocFrame.q0 && this.r0 == chapterTocFrame.r0 && b0.a((Object) this.p0, (Object) chapterTocFrame.p0) && Arrays.equals(this.s0, chapterTocFrame.s0) && Arrays.equals(this.t0, chapterTocFrame.t0);
    }

    public int hashCode() {
        int i = (((527 + (this.q0 ? 1 : 0)) * 31) + (this.r0 ? 1 : 0)) * 31;
        String str = this.p0;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.p0);
        parcel.writeByte(this.q0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.r0 ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.s0);
        parcel.writeInt(this.t0.length);
        for (Id3Frame id3Frame : this.t0) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public Id3Frame a(int i) {
        return this.t0[i];
    }

    ChapterTocFrame(Parcel parcel) {
        super(u0);
        this.p0 = parcel.readString();
        boolean z = true;
        this.q0 = parcel.readByte() != 0;
        this.r0 = parcel.readByte() == 0 ? false : z;
        this.s0 = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.t0 = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.t0[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
