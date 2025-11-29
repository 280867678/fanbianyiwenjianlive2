package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new C1458a();

    /* renamed from: c */
    public final String f3448c;

    /* renamed from: d */
    public final String f3449d;

    /* renamed from: e */
    public final String f3450e;

    /* renamed from: f */
    public final byte[] f3451f;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.GeobFrame$a */
    /* loaded from: classes.dex */
    public static class C1458a implements Parcelable.Creator<GeobFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GeobFrame[] newArray(int i) {
            return new GeobFrame[i];
        }
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f3448c = str;
        this.f3449d = str2;
        this.f3450e = str3;
        this.f3451f = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return C4643i0.m6264a((Object) this.f3448c, (Object) geobFrame.f3448c) && C4643i0.m6264a((Object) this.f3449d, (Object) geobFrame.f3449d) && C4643i0.m6264a((Object) this.f3450e, (Object) geobFrame.f3450e) && Arrays.equals(this.f3451f, geobFrame.f3451f);
    }

    public int hashCode() {
        String str = this.f3448c;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3449d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3450e;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f3451f);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f3452b + ": mimeType=" + this.f3448c + ", filename=" + this.f3449d + ", description=" + this.f3450e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3448c);
        parcel.writeString(this.f3449d);
        parcel.writeString(this.f3450e);
        parcel.writeByteArray(this.f3451f);
    }

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3448c = readString;
        String readString2 = parcel.readString();
        C4643i0.m6265a(readString2);
        this.f3449d = readString2;
        String readString3 = parcel.readString();
        C4643i0.m6265a(readString3);
        this.f3450e = readString3;
        byte[] createByteArray = parcel.createByteArray();
        C4643i0.m6265a(createByteArray);
        this.f3451f = createByteArray;
    }
}
