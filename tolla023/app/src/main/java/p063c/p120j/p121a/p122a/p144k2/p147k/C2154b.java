package p063c.p120j.p121a.p122a.p144k2.p147k;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.k.b */
/* loaded from: classes.dex */
public final class C2154b implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2154b> CREATOR = new C2155a();

    /* renamed from: a */
    public final String f9270a;

    /* renamed from: b */
    public final String f9271b;

    /* renamed from: c.j.a.a.k2.k.b$a */
    /* loaded from: classes.dex */
    class C2155a implements Parcelable.Creator<C2154b> {
        C2155a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2154b createFromParcel(Parcel parcel) {
            return new C2154b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2154b[] newArray(int i) {
            return new C2154b[i];
        }
    }

    C2154b(Parcel parcel) {
        this.f9270a = (String) C2500p0.m18394i(parcel.readString());
        this.f9271b = (String) C2500p0.m18394i(parcel.readString());
    }

    public C2154b(String str, String str2) {
        this.f9270a = str;
        this.f9271b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2154b.class != obj.getClass()) {
            return false;
        }
        C2154b c2154b = (C2154b) obj;
        return this.f9270a.equals(c2154b.f9270a) && this.f9271b.equals(c2154b.f9271b);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        return ((527 + this.f9270a.hashCode()) * 31) + this.f9271b.hashCode();
    }

    public String toString() {
        String str = this.f9270a;
        String str2 = this.f9271b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str2).length());
        sb.append("VC: ");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9270a);
        parcel.writeString(this.f9271b);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
