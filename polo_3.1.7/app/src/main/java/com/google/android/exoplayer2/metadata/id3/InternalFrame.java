package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;

/* loaded from: classes.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public final String f2466c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2467d;

    /* renamed from: e  reason: collision with root package name */
    public final String f2468e;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<InternalFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InternalFrame[] newArray(int i2) {
            return new InternalFrame[i2];
        }
    }

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.f2466c = str;
        this.f2467d = str2;
        this.f2468e = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return i0.a((Object) this.f2467d, (Object) internalFrame.f2467d) && i0.a((Object) this.f2466c, (Object) internalFrame.f2466c) && i0.a((Object) this.f2468e, (Object) internalFrame.f2468e);
    }

    public int hashCode() {
        String str = this.f2466c;
        int i2 = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2467d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f2468e;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return hashCode2 + i2;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f2465b + ": domain=" + this.f2466c + ", description=" + this.f2467d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2465b);
        parcel.writeString(this.f2466c);
        parcel.writeString(this.f2468e);
    }

    public InternalFrame(Parcel parcel) {
        super("----");
        String readString = parcel.readString();
        i0.a(readString);
        this.f2466c = readString;
        String readString2 = parcel.readString();
        i0.a(readString2);
        this.f2467d = readString2;
        String readString3 = parcel.readString();
        i0.a(readString3);
        this.f2468e = readString3;
    }
}
