package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.l */
/* loaded from: classes.dex */
public final class C2182l extends AbstractC2177i {
    public static final Parcelable.Creator<C2182l> CREATOR = new C2183a();

    /* renamed from: b */
    public final String f9322b;

    /* renamed from: c */
    public final byte[] f9323c;

    /* renamed from: c.j.a.a.k2.m.l$a */
    /* loaded from: classes.dex */
    class C2183a implements Parcelable.Creator<C2182l> {
        C2183a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2182l createFromParcel(Parcel parcel) {
            return new C2182l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2182l[] newArray(int i) {
            return new C2182l[i];
        }
    }

    C2182l(Parcel parcel) {
        super("PRIV");
        this.f9322b = (String) C2500p0.m18394i(parcel.readString());
        this.f9323c = (byte[]) C2500p0.m18394i(parcel.createByteArray());
    }

    public C2182l(String str, byte[] bArr) {
        super("PRIV");
        this.f9322b = str;
        this.f9323c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2182l.class != obj.getClass()) {
            return false;
        }
        C2182l c2182l = (C2182l) obj;
        return C2500p0.m18408b(this.f9322b, c2182l.f9322b) && Arrays.equals(this.f9323c, c2182l.f9323c);
    }

    public int hashCode() {
        String str = this.f9322b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f9323c);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i
    public String toString() {
        String str = this.f9313a;
        String str2 = this.f9322b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(": owner=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9322b);
        parcel.writeByteArray(this.f9323c);
    }
}
