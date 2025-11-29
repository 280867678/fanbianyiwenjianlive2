package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new C1459a();

    /* renamed from: c */
    public final String f3453c;

    /* renamed from: d */
    public final String f3454d;

    /* renamed from: e */
    public final String f3455e;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.InternalFrame$a */
    /* loaded from: classes.dex */
    public static class C1459a implements Parcelable.Creator<InternalFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InternalFrame[] newArray(int i) {
            return new InternalFrame[i];
        }
    }

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.f3453c = str;
        this.f3454d = str2;
        this.f3455e = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return C4643i0.m6264a((Object) this.f3454d, (Object) internalFrame.f3454d) && C4643i0.m6264a((Object) this.f3453c, (Object) internalFrame.f3453c) && C4643i0.m6264a((Object) this.f3455e, (Object) internalFrame.f3455e);
    }

    public int hashCode() {
        String str = this.f3453c;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3454d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3455e;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f3452b + ": domain=" + this.f3453c + ", description=" + this.f3454d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3452b);
        parcel.writeString(this.f3453c);
        parcel.writeString(this.f3455e);
    }

    public InternalFrame(Parcel parcel) {
        super("----");
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3453c = readString;
        String readString2 = parcel.readString();
        C4643i0.m6265a(readString2);
        this.f3454d = readString2;
        String readString3 = parcel.readString();
        C4643i0.m6265a(readString3);
        this.f3455e = readString3;
    }
}
