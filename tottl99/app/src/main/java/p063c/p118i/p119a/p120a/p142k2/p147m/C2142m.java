package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.m */
/* loaded from: classes.dex */
public final class C2142m extends AbstractC2135i {
    public static final Parcelable.Creator<C2142m> CREATOR = new C2143a();

    /* renamed from: b */
    public final String f9290b;

    /* renamed from: c */
    public final String f9291c;

    /* renamed from: c.i.a.a.k2.m.m$a */
    /* loaded from: classes.dex */
    class C2143a implements Parcelable.Creator<C2142m> {
        C2143a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2142m createFromParcel(Parcel parcel) {
            return new C2142m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2142m[] newArray(int i) {
            return new C2142m[i];
        }
    }

    C2142m(Parcel parcel) {
        super((String) C2458p0.m11962i(parcel.readString()));
        this.f9290b = parcel.readString();
        this.f9291c = (String) C2458p0.m11962i(parcel.readString());
    }

    public C2142m(String str, String str2, String str3) {
        super(str);
        this.f9290b = str2;
        this.f9291c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2142m.class != obj.getClass()) {
            return false;
        }
        C2142m c2142m = (C2142m) obj;
        return this.f9279a.equals(c2142m.f9279a) && C2458p0.m11948b(this.f9290b, c2142m.f9290b) && C2458p0.m11948b(this.f9291c, c2142m.f9291c);
    }

    public int hashCode() {
        int hashCode = (527 + this.f9279a.hashCode()) * 31;
        String str = this.f9290b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9291c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i
    public String toString() {
        String str = this.f9279a;
        String str2 = this.f9290b;
        String str3 = this.f9291c;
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
        parcel.writeString(this.f9279a);
        parcel.writeString(this.f9290b);
        parcel.writeString(this.f9291c);
    }
}
