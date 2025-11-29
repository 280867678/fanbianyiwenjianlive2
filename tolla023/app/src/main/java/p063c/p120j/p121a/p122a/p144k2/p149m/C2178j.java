package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.j */
/* loaded from: classes.dex */
public final class C2178j extends AbstractC2177i {
    public static final Parcelable.Creator<C2178j> CREATOR = new C2179a();

    /* renamed from: b */
    public final String f9314b;

    /* renamed from: c */
    public final String f9315c;

    /* renamed from: d */
    public final String f9316d;

    /* renamed from: c.j.a.a.k2.m.j$a */
    /* loaded from: classes.dex */
    class C2179a implements Parcelable.Creator<C2178j> {
        C2179a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2178j createFromParcel(Parcel parcel) {
            return new C2178j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2178j[] newArray(int i) {
            return new C2178j[i];
        }
    }

    C2178j(Parcel parcel) {
        super("----");
        this.f9314b = (String) C2500p0.m18394i(parcel.readString());
        this.f9315c = (String) C2500p0.m18394i(parcel.readString());
        this.f9316d = (String) C2500p0.m18394i(parcel.readString());
    }

    public C2178j(String str, String str2, String str3) {
        super("----");
        this.f9314b = str;
        this.f9315c = str2;
        this.f9316d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2178j.class != obj.getClass()) {
            return false;
        }
        C2178j c2178j = (C2178j) obj;
        return C2500p0.m18408b(this.f9315c, c2178j.f9315c) && C2500p0.m18408b(this.f9314b, c2178j.f9314b) && C2500p0.m18408b(this.f9316d, c2178j.f9316d);
    }

    public int hashCode() {
        String str = this.f9314b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9315c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9316d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i
    public String toString() {
        String str = this.f9313a;
        String str2 = this.f9314b;
        String str3 = this.f9315c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": domain=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9313a);
        parcel.writeString(this.f9314b);
        parcel.writeString(this.f9316d);
    }
}
