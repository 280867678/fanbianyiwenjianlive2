package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new C1461a();

    /* renamed from: c */
    public final String f3461c;

    /* renamed from: d */
    public final byte[] f3462d;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.PrivFrame$a */
    /* loaded from: classes.dex */
    public static class C1461a implements Parcelable.Creator<PrivFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivFrame createFromParcel(Parcel parcel) {
            return new PrivFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivFrame[] newArray(int i) {
            return new PrivFrame[i];
        }
    }

    public PrivFrame(String str, byte[] bArr) {
        super("PRIV");
        this.f3461c = str;
        this.f3462d = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PrivFrame.class != obj.getClass()) {
            return false;
        }
        PrivFrame privFrame = (PrivFrame) obj;
        return C4643i0.m6264a((Object) this.f3461c, (Object) privFrame.f3461c) && Arrays.equals(this.f3462d, privFrame.f3462d);
    }

    public int hashCode() {
        String str = this.f3461c;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f3462d);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f3452b + ": owner=" + this.f3461c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3461c);
        parcel.writeByteArray(this.f3462d);
    }

    public PrivFrame(Parcel parcel) {
        super("PRIV");
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3461c = readString;
        byte[] createByteArray = parcel.createByteArray();
        C4643i0.m6265a(createByteArray);
        this.f3462d = createByteArray;
    }
}
