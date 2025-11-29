package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public final String f2453c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2454d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2455e;

    /* renamed from: f  reason: collision with root package name */
    public final String[] f2456f;

    /* renamed from: g  reason: collision with root package name */
    public final Id3Frame[] f2457g;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<ChapterTocFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChapterTocFrame[] newArray(int i2) {
            return new ChapterTocFrame[i2];
        }
    }

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f2453c = str;
        this.f2454d = z;
        this.f2455e = z2;
        this.f2456f = strArr;
        this.f2457g = id3FrameArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f2454d == chapterTocFrame.f2454d && this.f2455e == chapterTocFrame.f2455e && i0.a((Object) this.f2453c, (Object) chapterTocFrame.f2453c) && Arrays.equals(this.f2456f, chapterTocFrame.f2456f) && Arrays.equals(this.f2457g, chapterTocFrame.f2457g);
    }

    public int hashCode() {
        int i2 = (((527 + (this.f2454d ? 1 : 0)) * 31) + (this.f2455e ? 1 : 0)) * 31;
        String str = this.f2453c;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2453c);
        parcel.writeByte(this.f2454d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f2455e ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f2456f);
        parcel.writeInt(this.f2457g.length);
        for (Id3Frame id3Frame : this.f2457g) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        String readString = parcel.readString();
        i0.a(readString);
        this.f2453c = readString;
        boolean z = true;
        this.f2454d = parcel.readByte() != 0;
        this.f2455e = parcel.readByte() == 0 ? false : z;
        this.f2456f = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f2457g = new Id3Frame[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.f2457g[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
