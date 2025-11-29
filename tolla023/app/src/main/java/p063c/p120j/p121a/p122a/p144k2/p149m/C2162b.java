package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.b */
/* loaded from: classes.dex */
public final class C2162b extends AbstractC2177i {
    public static final Parcelable.Creator<C2162b> CREATOR = new C2163a();

    /* renamed from: b */
    public final String f9285b;

    /* renamed from: c */
    public final String f9286c;

    /* renamed from: d */
    public final int f9287d;

    /* renamed from: e */
    public final byte[] f9288e;

    /* renamed from: c.j.a.a.k2.m.b$a */
    /* loaded from: classes.dex */
    class C2163a implements Parcelable.Creator<C2162b> {
        C2163a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2162b createFromParcel(Parcel parcel) {
            return new C2162b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2162b[] newArray(int i) {
            return new C2162b[i];
        }
    }

    C2162b(Parcel parcel) {
        super("APIC");
        this.f9285b = (String) C2500p0.m18394i(parcel.readString());
        this.f9286c = parcel.readString();
        this.f9287d = parcel.readInt();
        this.f9288e = (byte[]) C2500p0.m18394i(parcel.createByteArray());
    }

    public C2162b(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.f9285b = str;
        this.f9286c = str2;
        this.f9287d = i;
        this.f9288e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2162b.class != obj.getClass()) {
            return false;
        }
        C2162b c2162b = (C2162b) obj;
        return this.f9287d == c2162b.f9287d && C2500p0.m18408b(this.f9285b, c2162b.f9285b) && C2500p0.m18408b(this.f9286c, c2162b.f9286c) && Arrays.equals(this.f9288e, c2162b.f9288e);
    }

    public int hashCode() {
        int i = (527 + this.f9287d) * 31;
        String str = this.f9285b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9286c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((hashCode + i2) * 31) + Arrays.hashCode(this.f9288e);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i
    public String toString() {
        String str = this.f9313a;
        String str2 = this.f9285b;
        String str3 = this.f9286c;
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
        parcel.writeString(this.f9285b);
        parcel.writeString(this.f9286c);
        parcel.writeInt(this.f9287d);
        parcel.writeByteArray(this.f9288e);
    }
}
