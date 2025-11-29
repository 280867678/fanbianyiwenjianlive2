package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public final String f2461c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2462d;

    /* renamed from: e  reason: collision with root package name */
    public final String f2463e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f2464f;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<GeobFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GeobFrame[] newArray(int i2) {
            return new GeobFrame[i2];
        }
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f2461c = str;
        this.f2462d = str2;
        this.f2463e = str3;
        this.f2464f = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return i0.a((Object) this.f2461c, (Object) geobFrame.f2461c) && i0.a((Object) this.f2462d, (Object) geobFrame.f2462d) && i0.a((Object) this.f2463e, (Object) geobFrame.f2463e) && Arrays.equals(this.f2464f, geobFrame.f2464f);
    }

    public int hashCode() {
        String str = this.f2461c;
        int i2 = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2462d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f2463e;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return ((hashCode2 + i2) * 31) + Arrays.hashCode(this.f2464f);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f2465b + ": mimeType=" + this.f2461c + ", filename=" + this.f2462d + ", description=" + this.f2463e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2461c);
        parcel.writeString(this.f2462d);
        parcel.writeString(this.f2463e);
        parcel.writeByteArray(this.f2464f);
    }

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        String readString = parcel.readString();
        i0.a(readString);
        this.f2461c = readString;
        String readString2 = parcel.readString();
        i0.a(readString2);
        this.f2462d = readString2;
        String readString3 = parcel.readString();
        i0.a(readString3);
        this.f2463e = readString3;
        byte[] createByteArray = parcel.createByteArray();
        i0.a(createByteArray);
        this.f2464f = createByteArray;
    }
}
