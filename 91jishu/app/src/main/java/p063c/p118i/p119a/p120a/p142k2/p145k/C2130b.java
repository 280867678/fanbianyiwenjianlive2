package p063c.p118i.p119a.p120a.p142k2.p145k;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2113b;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.k.b */
/* loaded from: classes.dex */
public final class C2130b implements C2110a.AbstractC2112b {
    public static final Parcelable.Creator<C2130b> CREATOR = new C2131a();

    /* renamed from: a */
    public final String f9242a;

    /* renamed from: b */
    public final String f9243b;

    /* renamed from: c.i.a.a.k2.k.b$a */
    /* loaded from: classes.dex */
    class C2131a implements Parcelable.Creator<C2130b> {
        C2131a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2130b createFromParcel(Parcel parcel) {
            return new C2130b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2130b[] newArray(int i) {
            return new C2130b[i];
        }
    }

    C2130b(Parcel parcel) {
        this.f9242a = (String) C2476p0.m17387i(parcel.readString());
        this.f9243b = (String) C2476p0.m17387i(parcel.readString());
    }

    public C2130b(String str, String str2) {
        this.f9242a = str;
        this.f9243b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2130b.class != obj.getClass()) {
            return false;
        }
        C2130b c2130b = (C2130b) obj;
        return this.f9242a.equals(c2130b.f9242a) && this.f9243b.equals(c2130b.f9243b);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public /* synthetic */ C2521v0 mo11870f() {
        return C2113b.m18633b(this);
    }

    public int hashCode() {
        return ((527 + this.f9242a.hashCode()) * 31) + this.f9243b.hashCode();
    }

    public String toString() {
        String str = this.f9242a;
        String str2 = this.f9243b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str2).length());
        sb.append("VC: ");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9242a);
        parcel.writeString(this.f9243b);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public /* synthetic */ byte[] mo11869z() {
        return C2113b.m18634a(this);
    }
}
