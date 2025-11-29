package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.f */
/* loaded from: classes.dex */
public final class C2170f extends AbstractC2177i {
    public static final Parcelable.Creator<C2170f> CREATOR = new C2171a();

    /* renamed from: b */
    public final String f9301b;

    /* renamed from: c */
    public final String f9302c;

    /* renamed from: d */
    public final String f9303d;

    /* renamed from: c.j.a.a.k2.m.f$a */
    /* loaded from: classes.dex */
    class C2171a implements Parcelable.Creator<C2170f> {
        C2171a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2170f createFromParcel(Parcel parcel) {
            return new C2170f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2170f[] newArray(int i) {
            return new C2170f[i];
        }
    }

    C2170f(Parcel parcel) {
        super("COMM");
        this.f9301b = (String) C2500p0.m18394i(parcel.readString());
        this.f9302c = (String) C2500p0.m18394i(parcel.readString());
        this.f9303d = (String) C2500p0.m18394i(parcel.readString());
    }

    public C2170f(String str, String str2, String str3) {
        super("COMM");
        this.f9301b = str;
        this.f9302c = str2;
        this.f9303d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2170f.class != obj.getClass()) {
            return false;
        }
        C2170f c2170f = (C2170f) obj;
        return C2500p0.m18408b(this.f9302c, c2170f.f9302c) && C2500p0.m18408b(this.f9301b, c2170f.f9301b) && C2500p0.m18408b(this.f9303d, c2170f.f9303d);
    }

    public int hashCode() {
        String str = this.f9301b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9302c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9303d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i
    public String toString() {
        String str = this.f9313a;
        String str2 = this.f9301b;
        String str3 = this.f9302c;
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
        parcel.writeString(this.f9313a);
        parcel.writeString(this.f9301b);
        parcel.writeString(this.f9303d);
    }
}
