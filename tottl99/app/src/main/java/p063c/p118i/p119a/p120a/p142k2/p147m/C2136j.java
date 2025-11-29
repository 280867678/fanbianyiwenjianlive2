package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.j */
/* loaded from: classes.dex */
public final class C2136j extends AbstractC2135i {
    public static final Parcelable.Creator<C2136j> CREATOR = new C2137a();

    /* renamed from: b */
    public final String f9280b;

    /* renamed from: c */
    public final String f9281c;

    /* renamed from: d */
    public final String f9282d;

    /* renamed from: c.i.a.a.k2.m.j$a */
    /* loaded from: classes.dex */
    class C2137a implements Parcelable.Creator<C2136j> {
        C2137a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2136j createFromParcel(Parcel parcel) {
            return new C2136j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2136j[] newArray(int i) {
            return new C2136j[i];
        }
    }

    C2136j(Parcel parcel) {
        super("----");
        this.f9280b = (String) C2458p0.m11962i(parcel.readString());
        this.f9281c = (String) C2458p0.m11962i(parcel.readString());
        this.f9282d = (String) C2458p0.m11962i(parcel.readString());
    }

    public C2136j(String str, String str2, String str3) {
        super("----");
        this.f9280b = str;
        this.f9281c = str2;
        this.f9282d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2136j.class != obj.getClass()) {
            return false;
        }
        C2136j c2136j = (C2136j) obj;
        return C2458p0.m11948b(this.f9281c, c2136j.f9281c) && C2458p0.m11948b(this.f9280b, c2136j.f9280b) && C2458p0.m11948b(this.f9282d, c2136j.f9282d);
    }

    public int hashCode() {
        String str = this.f9280b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9281c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9282d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i
    public String toString() {
        String str = this.f9279a;
        String str2 = this.f9280b;
        String str3 = this.f9281c;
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
        parcel.writeString(this.f9279a);
        parcel.writeString(this.f9280b);
        parcel.writeString(this.f9282d);
    }
}
