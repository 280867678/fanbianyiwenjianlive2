package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.m */
/* loaded from: classes.dex */
public final class C2160m extends AbstractC2153i {
    public static final Parcelable.Creator<C2160m> CREATOR = new C2161a();

    /* renamed from: b */
    public final String f9296b;

    /* renamed from: c */
    public final String f9297c;

    /* renamed from: c.i.a.a.k2.m.m$a */
    /* loaded from: classes.dex */
    class C2161a implements Parcelable.Creator<C2160m> {
        C2161a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2160m createFromParcel(Parcel parcel) {
            return new C2160m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2160m[] newArray(int i) {
            return new C2160m[i];
        }
    }

    C2160m(Parcel parcel) {
        super((String) C2476p0.m17387i(parcel.readString()));
        this.f9296b = parcel.readString();
        this.f9297c = (String) C2476p0.m17387i(parcel.readString());
    }

    public C2160m(String str, String str2, String str3) {
        super(str);
        this.f9296b = str2;
        this.f9297c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2160m.class != obj.getClass()) {
            return false;
        }
        C2160m c2160m = (C2160m) obj;
        return this.f9285a.equals(c2160m.f9285a) && C2476p0.m17401b(this.f9296b, c2160m.f9296b) && C2476p0.m17401b(this.f9297c, c2160m.f9297c);
    }

    public int hashCode() {
        int hashCode = (527 + this.f9285a.hashCode()) * 31;
        String str = this.f9296b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9297c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i
    public String toString() {
        String str = this.f9285a;
        String str2 = this.f9296b;
        String str3 = this.f9297c;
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
        parcel.writeString(this.f9285a);
        parcel.writeString(this.f9296b);
        parcel.writeString(this.f9297c);
    }
}
