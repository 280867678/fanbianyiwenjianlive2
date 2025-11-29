package tencent.p805z6;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.z6.m */
/* loaded from: classes.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = new C7181a();

    /* renamed from: a */
    public final int f27277a;

    /* renamed from: b */
    public final int f27278b;

    /* renamed from: c */
    public final int f27279c;

    /* renamed from: d */
    public final byte[] f27280d;

    /* renamed from: e */
    public int f27281e;

    /* compiled from: ColorInfo.java */
    /* renamed from: tencent.z6.m$a */
    /* loaded from: classes.dex */
    public class C7181a implements Parcelable.Creator<ColorInfo> {
        @Override // android.os.Parcelable.Creator
        public ColorInfo createFromParcel(Parcel parcel) {
            return new ColorInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ColorInfo[] newArray(int i) {
            return new ColorInfo[i];
        }
    }

    public ColorInfo(int i, int i2, int i3, byte[] bArr) {
        this.f27277a = i;
        this.f27278b = i2;
        this.f27279c = i3;
        this.f27280d = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ColorInfo.class != obj.getClass()) {
            return false;
        }
        ColorInfo mVar = (ColorInfo) obj;
        return this.f27277a == mVar.f27277a && this.f27278b == mVar.f27278b && this.f27279c == mVar.f27279c && Arrays.equals(this.f27280d, mVar.f27280d);
    }

    public int hashCode() {
        if (this.f27281e == 0) {
            this.f27281e = Arrays.hashCode(this.f27280d) + ((((((527 + this.f27277a) * 31) + this.f27278b) * 31) + this.f27279c) * 31);
        }
        return this.f27281e;
    }

    public String toString() {
        int i = this.f27277a;
        int i2 = this.f27278b;
        int i3 = this.f27279c;
        boolean z = this.f27280d != null;
        StringBuilder sb = new StringBuilder(55);
        sb.append("ColorInfo(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f27277a);
        parcel.writeInt(this.f27278b);
        parcel.writeInt(this.f27279c);
        int i2 = this.f27280d != null ? 1 : 0;
        int i3 = C6958m0.f26345a;
        parcel.writeInt(i2);
        byte[] bArr = this.f27280d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    public ColorInfo(Parcel parcel) {
        this.f27277a = parcel.readInt();
        this.f27278b = parcel.readInt();
        this.f27279c = parcel.readInt();
        int i = C6958m0.f26345a;
        this.f27280d = parcel.readInt() != 0 ? parcel.createByteArray() : null;
    }
}
