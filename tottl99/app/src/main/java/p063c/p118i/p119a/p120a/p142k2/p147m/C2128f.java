package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.f */
/* loaded from: classes.dex */
public final class C2128f extends AbstractC2135i {
    public static final Parcelable.Creator<C2128f> CREATOR = new C2129a();

    /* renamed from: b */
    public final String f9267b;

    /* renamed from: c */
    public final String f9268c;

    /* renamed from: d */
    public final String f9269d;

    /* renamed from: c.i.a.a.k2.m.f$a */
    /* loaded from: classes.dex */
    class C2129a implements Parcelable.Creator<C2128f> {
        C2129a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2128f createFromParcel(Parcel parcel) {
            return new C2128f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2128f[] newArray(int i) {
            return new C2128f[i];
        }
    }

    C2128f(Parcel parcel) {
        super("COMM");
        this.f9267b = (String) C2458p0.m11962i(parcel.readString());
        this.f9268c = (String) C2458p0.m11962i(parcel.readString());
        this.f9269d = (String) C2458p0.m11962i(parcel.readString());
    }

    public C2128f(String str, String str2, String str3) {
        super("COMM");
        this.f9267b = str;
        this.f9268c = str2;
        this.f9269d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2128f.class != obj.getClass()) {
            return false;
        }
        C2128f c2128f = (C2128f) obj;
        return C2458p0.m11948b(this.f9268c, c2128f.f9268c) && C2458p0.m11948b(this.f9267b, c2128f.f9267b) && C2458p0.m11948b(this.f9269d, c2128f.f9269d);
    }

    public int hashCode() {
        String str = this.f9267b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9268c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9269d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i
    public String toString() {
        String str = this.f9279a;
        String str2 = this.f9267b;
        String str3 = this.f9268c;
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
        parcel.writeString(this.f9279a);
        parcel.writeString(this.f9267b);
        parcel.writeString(this.f9269d);
    }
}
