package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.g */
/* loaded from: classes.dex */
public final class C2172g extends AbstractC2177i {
    public static final Parcelable.Creator<C2172g> CREATOR = new C2173a();

    /* renamed from: b */
    public final String f9304b;

    /* renamed from: c */
    public final String f9305c;

    /* renamed from: d */
    public final String f9306d;

    /* renamed from: e */
    public final byte[] f9307e;

    /* renamed from: c.j.a.a.k2.m.g$a */
    /* loaded from: classes.dex */
    class C2173a implements Parcelable.Creator<C2172g> {
        C2173a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2172g createFromParcel(Parcel parcel) {
            return new C2172g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2172g[] newArray(int i) {
            return new C2172g[i];
        }
    }

    C2172g(Parcel parcel) {
        super("GEOB");
        this.f9304b = (String) C2500p0.m18394i(parcel.readString());
        this.f9305c = (String) C2500p0.m18394i(parcel.readString());
        this.f9306d = (String) C2500p0.m18394i(parcel.readString());
        this.f9307e = (byte[]) C2500p0.m18394i(parcel.createByteArray());
    }

    public C2172g(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f9304b = str;
        this.f9305c = str2;
        this.f9306d = str3;
        this.f9307e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2172g.class != obj.getClass()) {
            return false;
        }
        C2172g c2172g = (C2172g) obj;
        return C2500p0.m18408b(this.f9304b, c2172g.f9304b) && C2500p0.m18408b(this.f9305c, c2172g.f9305c) && C2500p0.m18408b(this.f9306d, c2172g.f9306d) && Arrays.equals(this.f9307e, c2172g.f9307e);
    }

    public int hashCode() {
        String str = this.f9304b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9305c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9306d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f9307e);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i
    public String toString() {
        String str = this.f9313a;
        String str2 = this.f9304b;
        String str3 = this.f9305c;
        String str4 = this.f9306d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", filename=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9304b);
        parcel.writeString(this.f9305c);
        parcel.writeString(this.f9306d);
        parcel.writeByteArray(this.f9307e);
    }
}
