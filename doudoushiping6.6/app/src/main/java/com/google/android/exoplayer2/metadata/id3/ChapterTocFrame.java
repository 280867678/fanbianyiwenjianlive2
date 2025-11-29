package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* loaded from: classes4.dex */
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
    public static final String f19585a = "CTOC";

    /* renamed from: b */
    public final String f19586b;

    /* renamed from: c */
    public final boolean f19587c;

    /* renamed from: d */
    public final boolean f19588d;

    /* renamed from: e */
    public final String[] f19589e;

    /* renamed from: f */
    private final Id3Frame[] f19590f;

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super(f19585a);
        this.f19586b = str;
        this.f19587c = z;
        this.f19588d = z2;
        this.f19589e = strArr;
        this.f19590f = id3FrameArr;
    }

    ChapterTocFrame(Parcel parcel) {
        super(f19585a);
        this.f19586b = parcel.readString();
        boolean z = true;
        this.f19587c = parcel.readByte() != 0;
        this.f19588d = parcel.readByte() == 0 ? false : z;
        this.f19589e = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f19590f = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f19590f[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public int m49921a() {
        return this.f19590f.length;
    }

    /* renamed from: a */
    public Id3Frame m49920a(int i) {
        return this.f19590f[i];
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f19587c == chapterTocFrame.f19587c && this.f19588d == chapterTocFrame.f19588d && C6812ad.m47778a((Object) this.f19586b, (Object) chapterTocFrame.f19586b) && Arrays.equals(this.f19589e, chapterTocFrame.f19589e) && Arrays.equals(this.f19590f, chapterTocFrame.f19590f);
    }

    public int hashCode() {
        int i = (((527 + (this.f19587c ? 1 : 0)) * 31) + (this.f19588d ? 1 : 0)) * 31;
        String str = this.f19586b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19586b);
        parcel.writeByte(this.f19587c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f19588d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f19589e);
        parcel.writeInt(this.f19590f.length);
        for (Id3Frame id3Frame : this.f19590f) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
