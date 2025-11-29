package tencent.p618t5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.t5.a */
/* loaded from: classes.dex */
public final class PictureFrame implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new C5394a();

    /* renamed from: a */
    public final int f20454a;

    /* renamed from: b */
    public final String f20455b;

    /* renamed from: c */
    public final String f20456c;

    /* renamed from: d */
    public final int f20457d;

    /* renamed from: e */
    public final int f20458e;

    /* renamed from: f */
    public final int f20459f;

    /* renamed from: g */
    public final int f20460g;

    /* renamed from: h */
    public final byte[] f20461h;

    /* compiled from: PictureFrame.java */
    /* renamed from: tencent.t5.a$a */
    /* loaded from: classes.dex */
    public class C5394a implements Parcelable.Creator<PictureFrame> {
        @Override // android.os.Parcelable.Creator
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PictureFrame[] newArray(int i) {
            return new PictureFrame[i];
        }
    }

    public PictureFrame(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f20454a = i;
        this.f20455b = str;
        this.f20456c = str2;
        this.f20457d = i2;
        this.f20458e = i3;
        this.f20459f = i4;
        this.f20460g = i5;
        this.f20461h = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame aVar = (PictureFrame) obj;
        return this.f20454a == aVar.f20454a && this.f20455b.equals(aVar.f20455b) && this.f20456c.equals(aVar.f20456c) && this.f20457d == aVar.f20457d && this.f20458e == aVar.f20458e && this.f20459f == aVar.f20459f && this.f20460g == aVar.f20460g && Arrays.equals(this.f20461h, aVar.f20461h);
    }

    public int hashCode() {
        int S = outline.m3647S(this.f20455b, (this.f20454a + 527) * 31, 31);
        return Arrays.hashCode(this.f20461h) + ((((((((outline.m3647S(this.f20456c, S, 31) + this.f20457d) * 31) + this.f20458e) * 31) + this.f20459f) * 31) + this.f20460g) * 31);
    }

    public String toString() {
        String str = this.f20455b;
        String str2 = this.f20456c;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + String.valueOf(str).length() + 32);
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f20454a);
        parcel.writeString(this.f20455b);
        parcel.writeString(this.f20456c);
        parcel.writeInt(this.f20457d);
        parcel.writeInt(this.f20458e);
        parcel.writeInt(this.f20459f);
        parcel.writeInt(this.f20460g);
        parcel.writeByteArray(this.f20461h);
    }

    public PictureFrame(Parcel parcel) {
        this.f20454a = parcel.readInt();
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f20455b = readString;
        this.f20456c = parcel.readString();
        this.f20457d = parcel.readInt();
        this.f20458e = parcel.readInt();
        this.f20459f = parcel.readInt();
        this.f20460g = parcel.readInt();
        this.f20461h = parcel.createByteArray();
    }
}
