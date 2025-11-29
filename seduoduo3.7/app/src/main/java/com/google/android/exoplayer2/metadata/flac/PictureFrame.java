package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new Parcelable.Creator<PictureFrame>() { // from class: com.google.android.exoplayer2.metadata.flac.PictureFrame.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PictureFrame[] newArray(int i) {
            return new PictureFrame[i];
        }
    };

    /* renamed from: a */
    public final int f16222a;

    /* renamed from: b */
    public final String f16223b;

    /* renamed from: c */
    public final String f16224c;

    /* renamed from: d */
    public final int f16225d;

    /* renamed from: e */
    public final int f16226e;

    /* renamed from: f */
    public final int f16227f;

    /* renamed from: g */
    public final int f16228g;

    /* renamed from: h */
    public final byte[] f16229h;

    public PictureFrame(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f16222a = i;
        this.f16223b = str;
        this.f16224c = str2;
        this.f16225d = i2;
        this.f16226e = i3;
        this.f16227f = i4;
        this.f16228g = i5;
        this.f16229h = bArr;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: a */
    public /* synthetic */ void mo27481a(MediaMetadata.Builder builder) {
        p013c.p017b.p018a.p019a.p035g.Metadata.m35955a(this, builder);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    /* renamed from: c */
    public /* synthetic */ Format mo27480c() {
        return p013c.p017b.p018a.p019a.p035g.Metadata.m35954b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    /* renamed from: d */
    public /* synthetic */ byte[] mo27479d() {
        return p013c.p017b.p018a.p019a.p035g.Metadata.m35956a(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f16222a == pictureFrame.f16222a && this.f16223b.equals(pictureFrame.f16223b) && this.f16224c.equals(pictureFrame.f16224c) && this.f16225d == pictureFrame.f16225d && this.f16226e == pictureFrame.f16226e && this.f16227f == pictureFrame.f16227f && this.f16228g == pictureFrame.f16228g && Arrays.equals(this.f16229h, pictureFrame.f16229h);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f16222a) * 31) + this.f16223b.hashCode()) * 31) + this.f16224c.hashCode()) * 31) + this.f16225d) * 31) + this.f16226e) * 31) + this.f16227f) * 31) + this.f16228g) * 31) + Arrays.hashCode(this.f16229h);
    }

    public String toString() {
        String str = this.f16223b;
        String str2 = this.f16224c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(str2).length());
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16222a);
        parcel.writeString(this.f16223b);
        parcel.writeString(this.f16224c);
        parcel.writeInt(this.f16225d);
        parcel.writeInt(this.f16226e);
        parcel.writeInt(this.f16227f);
        parcel.writeInt(this.f16228g);
        parcel.writeByteArray(this.f16229h);
    }

    public PictureFrame(Parcel parcel) {
        this.f16222a = parcel.readInt();
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16223b = readString;
        String readString2 = parcel.readString();
        Util.m25335a(readString2);
        this.f16224c = readString2;
        this.f16225d = parcel.readInt();
        this.f16226e = parcel.readInt();
        this.f16227f = parcel.readInt();
        this.f16228g = parcel.readInt();
        byte[] createByteArray = parcel.createByteArray();
        Util.m25335a(createByteArray);
        this.f16229h = createByteArray;
    }
}
