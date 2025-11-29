package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new Parcelable.Creator<IcyInfo>() { // from class: com.google.android.exoplayer2.metadata.icy.IcyInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IcyInfo[] newArray(int i) {
            return new IcyInfo[i];
        }
    };

    /* renamed from: a */
    public final byte[] f16241a;
    @Nullable

    /* renamed from: b */
    public final String f16242b;
    @Nullable

    /* renamed from: c */
    public final String f16243c;

    public IcyInfo(byte[] bArr, @Nullable String str, @Nullable String str2) {
        this.f16241a = bArr;
        this.f16242b = str;
        this.f16243c = str2;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: a */
    public void mo27481a(MediaMetadata.Builder builder) {
        String str = this.f16242b;
        if (str != null) {
            builder.m30420d(str);
        }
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
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f16241a, ((IcyInfo) obj).f16241a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f16241a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f16242b, this.f16243c, Integer.valueOf(this.f16241a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.f16241a);
        parcel.writeString(this.f16242b);
        parcel.writeString(this.f16243c);
    }

    public IcyInfo(Parcel parcel) {
        byte[] createByteArray = parcel.createByteArray();
        Assertions.m25717a(createByteArray);
        this.f16241a = createByteArray;
        this.f16242b = parcel.readString();
        this.f16243c = parcel.readString();
    }
}
