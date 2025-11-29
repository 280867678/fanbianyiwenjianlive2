package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new C1456a();

    /* renamed from: c */
    public final String f3440c;

    /* renamed from: d */
    public final boolean f3441d;

    /* renamed from: e */
    public final boolean f3442e;

    /* renamed from: f */
    public final String[] f3443f;

    /* renamed from: g */
    public final Id3Frame[] f3444g;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.ChapterTocFrame$a */
    /* loaded from: classes.dex */
    public static class C1456a implements Parcelable.Creator<ChapterTocFrame> {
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
        super("CTOC");
        this.f3440c = str;
        this.f3441d = z;
        this.f3442e = z2;
        this.f3443f = strArr;
        this.f3444g = id3FrameArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f3441d == chapterTocFrame.f3441d && this.f3442e == chapterTocFrame.f3442e && C4643i0.m6264a((Object) this.f3440c, (Object) chapterTocFrame.f3440c) && Arrays.equals(this.f3443f, chapterTocFrame.f3443f) && Arrays.equals(this.f3444g, chapterTocFrame.f3444g);
    }

    public int hashCode() {
        int i = (((527 + (this.f3441d ? 1 : 0)) * 31) + (this.f3442e ? 1 : 0)) * 31;
        String str = this.f3440c;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3440c);
        parcel.writeByte(this.f3441d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3442e ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f3443f);
        parcel.writeInt(this.f3444g.length);
        for (Id3Frame id3Frame : this.f3444g) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3440c = readString;
        boolean z = true;
        this.f3441d = parcel.readByte() != 0;
        this.f3442e = parcel.readByte() == 0 ? false : z;
        this.f3443f = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f3444g = new Id3Frame[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f3444g[i] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
