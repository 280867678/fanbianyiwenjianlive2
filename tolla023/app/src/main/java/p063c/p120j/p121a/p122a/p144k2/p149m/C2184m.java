package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.m */
/* loaded from: classes.dex */
public final class C2184m extends AbstractC2177i {
    public static final Parcelable.Creator<C2184m> CREATOR = new C2185a();

    /* renamed from: b */
    public final String f9324b;

    /* renamed from: c */
    public final String f9325c;

    /* renamed from: c.j.a.a.k2.m.m$a */
    /* loaded from: classes.dex */
    class C2185a implements Parcelable.Creator<C2184m> {
        C2185a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2184m createFromParcel(Parcel parcel) {
            return new C2184m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2184m[] newArray(int i) {
            return new C2184m[i];
        }
    }

    C2184m(Parcel parcel) {
        super((String) C2500p0.m18394i(parcel.readString()));
        this.f9324b = parcel.readString();
        this.f9325c = (String) C2500p0.m18394i(parcel.readString());
    }

    public C2184m(String str, String str2, String str3) {
        super(str);
        this.f9324b = str2;
        this.f9325c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2184m.class != obj.getClass()) {
            return false;
        }
        C2184m c2184m = (C2184m) obj;
        return this.f9313a.equals(c2184m.f9313a) && C2500p0.m18408b(this.f9324b, c2184m.f9324b) && C2500p0.m18408b(this.f9325c, c2184m.f9325c);
    }

    public int hashCode() {
        int hashCode = (527 + this.f9313a.hashCode()) * 31;
        String str = this.f9324b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9325c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i
    public String toString() {
        String str = this.f9313a;
        String str2 = this.f9324b;
        String str3 = this.f9325c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": description=");
        sb.append(str2);
        sb.append(": value=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9313a);
        parcel.writeString(this.f9324b);
        parcel.writeString(this.f9325c);
    }
}
