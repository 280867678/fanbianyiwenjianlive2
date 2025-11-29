package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new Parcelable.Creator<MdtaMetadataEntry>() { // from class: com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MdtaMetadataEntry[] newArray(int i) {
            return new MdtaMetadataEntry[i];
        }
    };

    /* renamed from: a */
    public final String f16287a;

    /* renamed from: b */
    public final byte[] f16288b;

    /* renamed from: c */
    public final int f16289c;

    /* renamed from: d */
    public final int f16290d;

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
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.f16287a.equals(mdtaMetadataEntry.f16287a) && Arrays.equals(this.f16288b, mdtaMetadataEntry.f16288b) && this.f16289c == mdtaMetadataEntry.f16289c && this.f16290d == mdtaMetadataEntry.f16290d;
    }

    public int hashCode() {
        return ((((((527 + this.f16287a.hashCode()) * 31) + Arrays.hashCode(this.f16288b)) * 31) + this.f16289c) * 31) + this.f16290d;
    }

    public String toString() {
        String valueOf = String.valueOf(this.f16287a);
        return valueOf.length() != 0 ? "mdta: key=".concat(valueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16287a);
        parcel.writeByteArray(this.f16288b);
        parcel.writeInt(this.f16289c);
        parcel.writeInt(this.f16290d);
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i, int i2) {
        this.f16287a = str;
        this.f16288b = bArr;
        this.f16289c = i;
        this.f16290d = i2;
    }

    public MdtaMetadataEntry(Parcel parcel) {
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16287a = readString;
        byte[] createByteArray = parcel.createByteArray();
        Util.m25335a(createByteArray);
        this.f16288b = createByteArray;
        this.f16289c = parcel.readInt();
        this.f16290d = parcel.readInt();
    }
}
