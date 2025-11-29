package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new Parcelable.Creator<ApicFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ApicFrame.1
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
    };

    /* renamed from: b */
    public final String f16244b;
    @Nullable

    /* renamed from: c */
    public final String f16245c;

    /* renamed from: d */
    public final int f16246d;

    /* renamed from: e */
    public final byte[] f16247e;

    public ApicFrame(String str, @Nullable String str2, int i, byte[] bArr) {
        super("APIC");
        this.f16244b = str;
        this.f16245c = str2;
        this.f16246d = i;
        this.f16247e = bArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: a */
    public void mo27481a(MediaMetadata.Builder builder) {
        builder.m30428a(this.f16247e);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f16246d == apicFrame.f16246d && Util.m25334a((Object) this.f16244b, (Object) apicFrame.f16244b) && Util.m25334a((Object) this.f16245c, (Object) apicFrame.f16245c) && Arrays.equals(this.f16247e, apicFrame.f16247e);
    }

    public int hashCode() {
        int i = (527 + this.f16246d) * 31;
        String str = this.f16244b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16245c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((hashCode + i2) * 31) + Arrays.hashCode(this.f16247e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f16272a;
        String str2 = this.f16244b;
        String str3 = this.f16245c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16244b);
        parcel.writeString(this.f16245c);
        parcel.writeInt(this.f16246d);
        parcel.writeByteArray(this.f16247e);
    }

    public ApicFrame(Parcel parcel) {
        super("APIC");
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16244b = readString;
        this.f16245c = parcel.readString();
        this.f16246d = parcel.readInt();
        byte[] createByteArray = parcel.createByteArray();
        Util.m25335a(createByteArray);
        this.f16247e = createByteArray;
    }
}
