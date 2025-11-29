package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.n */
/* loaded from: classes.dex */
public final class C2162n extends AbstractC2153i {
    public static final Parcelable.Creator<C2162n> CREATOR = new C2163a();

    /* renamed from: b */
    public final String f9298b;

    /* renamed from: c */
    public final String f9299c;

    /* renamed from: c.i.a.a.k2.m.n$a */
    /* loaded from: classes.dex */
    class C2163a implements Parcelable.Creator<C2162n> {
        C2163a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2162n createFromParcel(Parcel parcel) {
            return new C2162n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2162n[] newArray(int i) {
            return new C2162n[i];
        }
    }

    C2162n(Parcel parcel) {
        super((String) C2476p0.m17387i(parcel.readString()));
        this.f9298b = parcel.readString();
        this.f9299c = (String) C2476p0.m17387i(parcel.readString());
    }

    public C2162n(String str, String str2, String str3) {
        super(str);
        this.f9298b = str2;
        this.f9299c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2162n.class != obj.getClass()) {
            return false;
        }
        C2162n c2162n = (C2162n) obj;
        return this.f9285a.equals(c2162n.f9285a) && C2476p0.m17401b(this.f9298b, c2162n.f9298b) && C2476p0.m17401b(this.f9299c, c2162n.f9299c);
    }

    public int hashCode() {
        int hashCode = (527 + this.f9285a.hashCode()) * 31;
        String str = this.f9298b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9299c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i
    public String toString() {
        String str = this.f9285a;
        String str2 = this.f9299c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(": url=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9285a);
        parcel.writeString(this.f9298b);
        parcel.writeString(this.f9299c);
    }
}
