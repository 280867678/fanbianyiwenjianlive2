package tencent.p711w5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w5.a */
/* loaded from: classes.dex */
public final class MdtaMetadataEntry implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new C6112a();

    /* renamed from: a */
    public final String f23404a;

    /* renamed from: b */
    public final byte[] f23405b;

    /* renamed from: c */
    public final int f23406c;

    /* renamed from: d */
    public final int f23407d;

    /* compiled from: MdtaMetadataEntry.java */
    /* renamed from: tencent.w5.a$a */
    /* loaded from: classes.dex */
    public class C6112a implements Parcelable.Creator<MdtaMetadataEntry> {
        @Override // android.os.Parcelable.Creator
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public MdtaMetadataEntry[] newArray(int i) {
            return new MdtaMetadataEntry[i];
        }
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i, int i2) {
        this.f23404a = str;
        this.f23405b = bArr;
        this.f23406c = i;
        this.f23407d = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry aVar = (MdtaMetadataEntry) obj;
        return this.f23404a.equals(aVar.f23404a) && Arrays.equals(this.f23405b, aVar.f23405b) && this.f23406c == aVar.f23406c && this.f23407d == aVar.f23407d;
    }

    public int hashCode() {
        return ((((Arrays.hashCode(this.f23405b) + outline.m3647S(this.f23404a, 527, 31)) * 31) + this.f23406c) * 31) + this.f23407d;
    }

    public String toString() {
        String valueOf = String.valueOf(this.f23404a);
        return valueOf.length() != 0 ? "mdta: key=".concat(valueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f23404a);
        parcel.writeByteArray(this.f23405b);
        parcel.writeInt(this.f23406c);
        parcel.writeInt(this.f23407d);
    }

    public MdtaMetadataEntry(Parcel parcel, C6112a aVar) {
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f23404a = readString;
        this.f23405b = parcel.createByteArray();
        this.f23406c = parcel.readInt();
        this.f23407d = parcel.readInt();
    }
}
