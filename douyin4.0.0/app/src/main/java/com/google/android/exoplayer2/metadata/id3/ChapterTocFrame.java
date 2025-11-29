package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;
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
    public static final String f17458a = "CTOC";

    /* renamed from: b */
    public final String f17459b;

    /* renamed from: c */
    public final boolean f17460c;

    /* renamed from: d */
    public final boolean f17461d;

    /* renamed from: e */
    public final String[] f17462e;

    /* renamed from: f */
    private final Id3Frame[] f17463f;

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super(f17458a);
        this.f17459b = str;
        this.f17460c = z;
        this.f17461d = z2;
        this.f17462e = strArr;
        this.f17463f = id3FrameArr;
    }

    ChapterTocFrame(Parcel parcel) {
        super(f17458a);
        this.f17459b = parcel.readString();
        boolean z = true;
        this.f17460c = parcel.readByte() != 0;
        this.f17461d = parcel.readByte() == 0 ? false : z;
        this.f17462e = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f17463f = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f17463f[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public int m25105a() {
        return this.f17463f.length;
    }

    /* renamed from: a */
    public Id3Frame m25104a(int i) {
        return this.f17463f[i];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f17460c == chapterTocFrame.f17460c && this.f17461d == chapterTocFrame.f17461d && C2855ab.m22955a((Object) this.f17459b, (Object) chapterTocFrame.f17459b) && Arrays.equals(this.f17462e, chapterTocFrame.f17462e) && Arrays.equals(this.f17463f, chapterTocFrame.f17463f);
    }

    public int hashCode() {
        int i = (((527 + (this.f17460c ? 1 : 0)) * 31) + (this.f17461d ? 1 : 0)) * 31;
        String str = this.f17459b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17459b);
        parcel.writeByte(this.f17460c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17461d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f17462e);
        parcel.writeInt(this.f17463f.length);
        for (Id3Frame id3Frame : this.f17463f) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
