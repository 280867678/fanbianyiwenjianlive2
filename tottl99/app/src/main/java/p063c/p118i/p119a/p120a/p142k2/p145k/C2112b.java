package p063c.p118i.p119a.p120a.p142k2.p145k;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.k.b */
/* loaded from: classes.dex */
public final class C2112b implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C2112b> CREATOR = new C2113a();

    /* renamed from: a */
    public final String f9236a;

    /* renamed from: b */
    public final String f9237b;

    /* renamed from: c.i.a.a.k2.k.b$a */
    /* loaded from: classes.dex */
    class C2113a implements Parcelable.Creator<C2112b> {
        C2113a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2112b createFromParcel(Parcel parcel) {
            return new C2112b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2112b[] newArray(int i) {
            return new C2112b[i];
        }
    }

    C2112b(Parcel parcel) {
        this.f9236a = (String) C2458p0.m11962i(parcel.readString());
        this.f9237b = (String) C2458p0.m11962i(parcel.readString());
    }

    public C2112b(String str, String str2) {
        this.f9236a = str;
        this.f9237b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2112b.class != obj.getClass()) {
            return false;
        }
        C2112b c2112b = (C2112b) obj;
        return this.f9236a.equals(c2112b.f9236a) && this.f9237b.equals(c2112b.f9237b);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public int hashCode() {
        return ((527 + this.f9236a.hashCode()) * 31) + this.f9237b.hashCode();
    }

    public String toString() {
        String str = this.f9236a;
        String str2 = this.f9237b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str2).length());
        sb.append("VC: ");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9236a);
        parcel.writeString(this.f9237b);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
