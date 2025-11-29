package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.b */
/* loaded from: classes.dex */
public final class C2138b extends AbstractC2153i {
    public static final Parcelable.Creator<C2138b> CREATOR = new C2139a();

    /* renamed from: b */
    public final String f9257b;

    /* renamed from: c */
    public final String f9258c;

    /* renamed from: d */
    public final int f9259d;

    /* renamed from: e */
    public final byte[] f9260e;

    /* renamed from: c.i.a.a.k2.m.b$a */
    /* loaded from: classes.dex */
    class C2139a implements Parcelable.Creator<C2138b> {
        C2139a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2138b createFromParcel(Parcel parcel) {
            return new C2138b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2138b[] newArray(int i) {
            return new C2138b[i];
        }
    }

    C2138b(Parcel parcel) {
        super("APIC");
        this.f9257b = (String) C2476p0.m17387i(parcel.readString());
        this.f9258c = parcel.readString();
        this.f9259d = parcel.readInt();
        this.f9260e = (byte[]) C2476p0.m17387i(parcel.createByteArray());
    }

    public C2138b(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.f9257b = str;
        this.f9258c = str2;
        this.f9259d = i;
        this.f9260e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2138b.class != obj.getClass()) {
            return false;
        }
        C2138b c2138b = (C2138b) obj;
        return this.f9259d == c2138b.f9259d && C2476p0.m17401b(this.f9257b, c2138b.f9257b) && C2476p0.m17401b(this.f9258c, c2138b.f9258c) && Arrays.equals(this.f9260e, c2138b.f9260e);
    }

    public int hashCode() {
        int i = (527 + this.f9259d) * 31;
        String str = this.f9257b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9258c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((hashCode + i2) * 31) + Arrays.hashCode(this.f9260e);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i
    public String toString() {
        String str = this.f9285a;
        String str2 = this.f9257b;
        String str3 = this.f9258c;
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
        parcel.writeString(this.f9257b);
        parcel.writeString(this.f9258c);
        parcel.writeInt(this.f9259d);
        parcel.writeByteArray(this.f9260e);
    }
}
