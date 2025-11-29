package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.j */
/* loaded from: classes.dex */
public final class C2154j extends AbstractC2153i {
    public static final Parcelable.Creator<C2154j> CREATOR = new C2155a();

    /* renamed from: b */
    public final String f9286b;

    /* renamed from: c */
    public final String f9287c;

    /* renamed from: d */
    public final String f9288d;

    /* renamed from: c.i.a.a.k2.m.j$a */
    /* loaded from: classes.dex */
    class C2155a implements Parcelable.Creator<C2154j> {
        C2155a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2154j createFromParcel(Parcel parcel) {
            return new C2154j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2154j[] newArray(int i) {
            return new C2154j[i];
        }
    }

    C2154j(Parcel parcel) {
        super("----");
        this.f9286b = (String) C2476p0.m17387i(parcel.readString());
        this.f9287c = (String) C2476p0.m17387i(parcel.readString());
        this.f9288d = (String) C2476p0.m17387i(parcel.readString());
    }

    public C2154j(String str, String str2, String str3) {
        super("----");
        this.f9286b = str;
        this.f9287c = str2;
        this.f9288d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2154j.class != obj.getClass()) {
            return false;
        }
        C2154j c2154j = (C2154j) obj;
        return C2476p0.m17401b(this.f9287c, c2154j.f9287c) && C2476p0.m17401b(this.f9286b, c2154j.f9286b) && C2476p0.m17401b(this.f9288d, c2154j.f9288d);
    }

    public int hashCode() {
        String str = this.f9286b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9287c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9288d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i
    public String toString() {
        String str = this.f9285a;
        String str2 = this.f9286b;
        String str3 = this.f9287c;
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
        parcel.writeString(this.f9285a);
        parcel.writeString(this.f9286b);
        parcel.writeString(this.f9288d);
    }
}
