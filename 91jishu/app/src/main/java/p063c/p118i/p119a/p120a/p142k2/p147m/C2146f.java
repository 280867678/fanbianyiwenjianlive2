package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.f */
/* loaded from: classes.dex */
public final class C2146f extends AbstractC2153i {
    public static final Parcelable.Creator<C2146f> CREATOR = new C2147a();

    /* renamed from: b */
    public final String f9273b;

    /* renamed from: c */
    public final String f9274c;

    /* renamed from: d */
    public final String f9275d;

    /* renamed from: c.i.a.a.k2.m.f$a */
    /* loaded from: classes.dex */
    class C2147a implements Parcelable.Creator<C2146f> {
        C2147a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2146f createFromParcel(Parcel parcel) {
            return new C2146f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2146f[] newArray(int i) {
            return new C2146f[i];
        }
    }

    C2146f(Parcel parcel) {
        super("COMM");
        this.f9273b = (String) C2476p0.m17387i(parcel.readString());
        this.f9274c = (String) C2476p0.m17387i(parcel.readString());
        this.f9275d = (String) C2476p0.m17387i(parcel.readString());
    }

    public C2146f(String str, String str2, String str3) {
        super("COMM");
        this.f9273b = str;
        this.f9274c = str2;
        this.f9275d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2146f.class != obj.getClass()) {
            return false;
        }
        C2146f c2146f = (C2146f) obj;
        return C2476p0.m17401b(this.f9274c, c2146f.f9274c) && C2476p0.m17401b(this.f9273b, c2146f.f9273b) && C2476p0.m17401b(this.f9275d, c2146f.f9275d);
    }

    public int hashCode() {
        String str = this.f9273b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9274c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9275d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i
    public String toString() {
        String str = this.f9285a;
        String str2 = this.f9273b;
        String str3 = this.f9274c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": language=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9285a);
        parcel.writeString(this.f9273b);
        parcel.writeString(this.f9275d);
    }
}
