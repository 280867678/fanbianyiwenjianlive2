package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new Parcelable.Creator<ChapterTocFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ChapterTocFrame.1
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
    };

    /* renamed from: b */
    public final String f16255b;

    /* renamed from: c */
    public final boolean f16256c;

    /* renamed from: d */
    public final boolean f16257d;

    /* renamed from: e */
    public final String[] f16258e;

    /* renamed from: f */
    public final Id3Frame[] f16259f;

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f16255b = str;
        this.f16256c = z;
        this.f16257d = z2;
        this.f16258e = strArr;
        this.f16259f = id3FrameArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f16256c == chapterTocFrame.f16256c && this.f16257d == chapterTocFrame.f16257d && Util.m25334a((Object) this.f16255b, (Object) chapterTocFrame.f16255b) && Arrays.equals(this.f16258e, chapterTocFrame.f16258e) && Arrays.equals(this.f16259f, chapterTocFrame.f16259f);
    }

    public int hashCode() {
        int i = (((527 + (this.f16256c ? 1 : 0)) * 31) + (this.f16257d ? 1 : 0)) * 31;
        String str = this.f16255b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16255b);
        parcel.writeByte(this.f16256c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f16257d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f16258e);
        parcel.writeInt(this.f16259f.length);
        for (Id3Frame id3Frame : this.f16259f) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16255b = readString;
        boolean z = true;
        this.f16256c = parcel.readByte() != 0;
        this.f16257d = parcel.readByte() == 0 ? false : z;
        String[] createStringArray = parcel.createStringArray();
        Util.m25335a(createStringArray);
        this.f16258e = createStringArray;
        int readInt = parcel.readInt();
        this.f16259f = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f16259f[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
