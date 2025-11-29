package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.n */
/* loaded from: classes.dex */
public final class C2186n extends AbstractC2177i {
    public static final Parcelable.Creator<C2186n> CREATOR = new C2187a();

    /* renamed from: b */
    public final String f9326b;

    /* renamed from: c */
    public final String f9327c;

    /* renamed from: c.j.a.a.k2.m.n$a */
    /* loaded from: classes.dex */
    class C2187a implements Parcelable.Creator<C2186n> {
        C2187a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2186n createFromParcel(Parcel parcel) {
            return new C2186n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2186n[] newArray(int i) {
            return new C2186n[i];
        }
    }

    C2186n(Parcel parcel) {
        super((String) C2500p0.m18394i(parcel.readString()));
        this.f9326b = parcel.readString();
        this.f9327c = (String) C2500p0.m18394i(parcel.readString());
    }

    public C2186n(String str, String str2, String str3) {
        super(str);
        this.f9326b = str2;
        this.f9327c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2186n.class != obj.getClass()) {
            return false;
        }
        C2186n c2186n = (C2186n) obj;
        return this.f9313a.equals(c2186n.f9313a) && C2500p0.m18408b(this.f9326b, c2186n.f9326b) && C2500p0.m18408b(this.f9327c, c2186n.f9327c);
    }

    public int hashCode() {
        int hashCode = (527 + this.f9313a.hashCode()) * 31;
        String str = this.f9326b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9327c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i
    public String toString() {
        String str = this.f9313a;
        String str2 = this.f9327c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(": url=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9313a);
        parcel.writeString(this.f9326b);
        parcel.writeString(this.f9327c);
    }
}
