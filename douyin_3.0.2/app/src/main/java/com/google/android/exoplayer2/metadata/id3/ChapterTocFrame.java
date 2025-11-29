package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new Parcelable.Creator<ChapterTocFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ChapterTocFrame.1
        /* renamed from: a */
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        /* renamed from: a */
        public ChapterTocFrame[] newArray(int i) {
            return new ChapterTocFrame[i];
        }
    };

    /* renamed from: a */
    public static final String f15432a = "CTOC";

    /* renamed from: b */
    public final String f15433b;

    /* renamed from: c */
    public final boolean f15434c;

    /* renamed from: d */
    public final boolean f15435d;

    /* renamed from: e */
    public final String[] f15436e;

    /* renamed from: f */
    private final Id3Frame[] f15437f;

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super(f15432a);
        this.f15433b = str;
        this.f15434c = z;
        this.f15435d = z2;
        this.f15436e = strArr;
        this.f15437f = id3FrameArr;
    }

    ChapterTocFrame(Parcel parcel) {
        super(f15432a);
        this.f15433b = parcel.readString();
        boolean z = true;
        this.f15434c = parcel.readByte() != 0;
        this.f15435d = parcel.readByte() == 0 ? false : z;
        this.f15436e = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f15437f = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f15437f[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public int m22520a() {
        return this.f15437f.length;
    }

    /* renamed from: a */
    public Id3Frame m22519a(int i) {
        return this.f15437f[i];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f15434c == chapterTocFrame.f15434c && this.f15435d == chapterTocFrame.f15435d && C2493ab.m20370a((Object) this.f15433b, (Object) chapterTocFrame.f15433b) && Arrays.equals(this.f15436e, chapterTocFrame.f15436e) && Arrays.equals(this.f15437f, chapterTocFrame.f15437f);
    }

    public int hashCode() {
        int i = (((527 + (this.f15434c ? 1 : 0)) * 31) + (this.f15435d ? 1 : 0)) * 31;
        String str = this.f15433b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15433b);
        parcel.writeByte(this.f15434c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f15435d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f15436e);
        parcel.writeInt(this.f15437f.length);
        for (Id3Frame id3Frame : this.f15437f) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
