package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.n */
/* loaded from: classes.dex */
public final class C2144n extends AbstractC2135i {
    public static final Parcelable.Creator<C2144n> CREATOR = new C2145a();

    /* renamed from: b */
    public final String f9292b;

    /* renamed from: c */
    public final String f9293c;

    /* renamed from: c.i.a.a.k2.m.n$a */
    /* loaded from: classes.dex */
    class C2145a implements Parcelable.Creator<C2144n> {
        C2145a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2144n createFromParcel(Parcel parcel) {
            return new C2144n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2144n[] newArray(int i) {
            return new C2144n[i];
        }
    }

    C2144n(Parcel parcel) {
        super((String) C2458p0.m11962i(parcel.readString()));
        this.f9292b = parcel.readString();
        this.f9293c = (String) C2458p0.m11962i(parcel.readString());
    }

    public C2144n(String str, String str2, String str3) {
        super(str);
        this.f9292b = str2;
        this.f9293c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2144n.class != obj.getClass()) {
            return false;
        }
        C2144n c2144n = (C2144n) obj;
        return this.f9279a.equals(c2144n.f9279a) && C2458p0.m11948b(this.f9292b, c2144n.f9292b) && C2458p0.m11948b(this.f9293c, c2144n.f9293c);
    }

    public int hashCode() {
        int hashCode = (527 + this.f9279a.hashCode()) * 31;
        String str = this.f9292b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9293c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i
    public String toString() {
        String str = this.f9279a;
        String str2 = this.f9293c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(": url=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9279a);
        parcel.writeString(this.f9292b);
        parcel.writeString(this.f9293c);
    }
}
