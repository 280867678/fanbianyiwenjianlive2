package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public final String f2442c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final String f2443d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2444e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f2445f;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<ApicFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApicFrame[] newArray(int i2) {
            return new ApicFrame[i2];
        }
    }

    public ApicFrame(String str, @Nullable String str2, int i2, byte[] bArr) {
        super("APIC");
        this.f2442c = str;
        this.f2443d = str2;
        this.f2444e = i2;
        this.f2445f = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f2444e == apicFrame.f2444e && i0.a((Object) this.f2442c, (Object) apicFrame.f2442c) && i0.a((Object) this.f2443d, (Object) apicFrame.f2443d) && Arrays.equals(this.f2445f, apicFrame.f2445f);
    }

    public int hashCode() {
        int i2 = (527 + this.f2444e) * 31;
        String str = this.f2442c;
        int i3 = 0;
        int hashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2443d;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return ((hashCode + i3) * 31) + Arrays.hashCode(this.f2445f);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f2465b + ": mimeType=" + this.f2442c + ", description=" + this.f2443d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2442c);
        parcel.writeString(this.f2443d);
        parcel.writeInt(this.f2444e);
        parcel.writeByteArray(this.f2445f);
    }

    public ApicFrame(Parcel parcel) {
        super("APIC");
        String readString = parcel.readString();
        i0.a(readString);
        this.f2442c = readString;
        String readString2 = parcel.readString();
        i0.a(readString2);
        this.f2443d = readString2;
        this.f2444e = parcel.readInt();
        byte[] createByteArray = parcel.createByteArray();
        i0.a(createByteArray);
        this.f2445f = createByteArray;
    }
}
