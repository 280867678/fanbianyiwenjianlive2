package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.l */
/* loaded from: classes.dex */
public final class C2158l extends AbstractC2153i {
    public static final Parcelable.Creator<C2158l> CREATOR = new C2159a();

    /* renamed from: b */
    public final String f9294b;

    /* renamed from: c */
    public final byte[] f9295c;

    /* renamed from: c.i.a.a.k2.m.l$a */
    /* loaded from: classes.dex */
    class C2159a implements Parcelable.Creator<C2158l> {
        C2159a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2158l createFromParcel(Parcel parcel) {
            return new C2158l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2158l[] newArray(int i) {
            return new C2158l[i];
        }
    }

    C2158l(Parcel parcel) {
        super("PRIV");
        this.f9294b = (String) C2476p0.m17387i(parcel.readString());
        this.f9295c = (byte[]) C2476p0.m17387i(parcel.createByteArray());
    }

    public C2158l(String str, byte[] bArr) {
        super("PRIV");
        this.f9294b = str;
        this.f9295c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2158l.class != obj.getClass()) {
            return false;
        }
        C2158l c2158l = (C2158l) obj;
        return C2476p0.m17401b(this.f9294b, c2158l.f9294b) && Arrays.equals(this.f9295c, c2158l.f9295c);
    }

    public int hashCode() {
        String str = this.f9294b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f9295c);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i
    public String toString() {
        String str = this.f9285a;
        String str2 = this.f9294b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(": owner=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9294b);
        parcel.writeByteArray(this.f9295c);
    }
}
