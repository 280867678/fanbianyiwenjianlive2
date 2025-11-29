package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new C1462a();
    @Nullable

    /* renamed from: c */
    public final String f3463c;

    /* renamed from: d */
    public final String f3464d;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.TextInformationFrame$a */
    /* loaded from: classes.dex */
    public static class C1462a implements Parcelable.Creator<TextInformationFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TextInformationFrame[] newArray(int i) {
            return new TextInformationFrame[i];
        }
    }

    public TextInformationFrame(String str, @Nullable String str2, String str3) {
        super(str);
        this.f3463c = str2;
        this.f3464d = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return this.f3452b.equals(textInformationFrame.f3452b) && C4643i0.m6264a((Object) this.f3463c, (Object) textInformationFrame.f3463c) && C4643i0.m6264a((Object) this.f3464d, (Object) textInformationFrame.f3464d);
    }

    public int hashCode() {
        int hashCode = (527 + this.f3452b.hashCode()) * 31;
        String str = this.f3463c;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3464d;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f3452b + ": value=" + this.f3464d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3452b);
        parcel.writeString(this.f3463c);
        parcel.writeString(this.f3464d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInformationFrame(Parcel parcel) {
        super(r0);
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3463c = parcel.readString();
        String readString2 = parcel.readString();
        C4643i0.m6265a(readString2);
        this.f3464d = readString2;
    }
}
