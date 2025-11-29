package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new C1453a();

    /* renamed from: c */
    public final String f3429c;
    @Nullable

    /* renamed from: d */
    public final String f3430d;

    /* renamed from: e */
    public final int f3431e;

    /* renamed from: f */
    public final byte[] f3432f;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.ApicFrame$a */
    /* loaded from: classes.dex */
    public static class C1453a implements Parcelable.Creator<ApicFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApicFrame[] newArray(int i) {
            return new ApicFrame[i];
        }
    }

    public ApicFrame(String str, @Nullable String str2, int i, byte[] bArr) {
        super("APIC");
        this.f3429c = str;
        this.f3430d = str2;
        this.f3431e = i;
        this.f3432f = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f3431e == apicFrame.f3431e && C4643i0.m6264a((Object) this.f3429c, (Object) apicFrame.f3429c) && C4643i0.m6264a((Object) this.f3430d, (Object) apicFrame.f3430d) && Arrays.equals(this.f3432f, apicFrame.f3432f);
    }

    public int hashCode() {
        int i = (527 + this.f3431e) * 31;
        String str = this.f3429c;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3430d;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((hashCode + i2) * 31) + Arrays.hashCode(this.f3432f);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f3452b + ": mimeType=" + this.f3429c + ", description=" + this.f3430d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3429c);
        parcel.writeString(this.f3430d);
        parcel.writeInt(this.f3431e);
        parcel.writeByteArray(this.f3432f);
    }

    public ApicFrame(Parcel parcel) {
        super("APIC");
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3429c = readString;
        String readString2 = parcel.readString();
        C4643i0.m6265a(readString2);
        this.f3430d = readString2;
        this.f3431e = parcel.readInt();
        byte[] createByteArray = parcel.createByteArray();
        C4643i0.m6265a(createByteArray);
        this.f3432f = createByteArray;
    }
}
