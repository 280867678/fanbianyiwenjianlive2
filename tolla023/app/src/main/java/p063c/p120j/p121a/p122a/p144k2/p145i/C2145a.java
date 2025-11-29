package p063c.p120j.p121a.p122a.p144k2.p145i;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.k2.i.a */
/* loaded from: classes.dex */
public final class C2145a implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2145a> CREATOR = new C2146a();

    /* renamed from: a */
    public final int f9250a;

    /* renamed from: b */
    public final String f9251b;

    /* renamed from: c.j.a.a.k2.i.a$a */
    /* loaded from: classes.dex */
    class C2146a implements Parcelable.Creator<C2145a> {
        C2146a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2145a createFromParcel(Parcel parcel) {
            return new C2145a(parcel.readInt(), (String) C2469f.m18567e(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2145a[] newArray(int i) {
            return new C2145a[i];
        }
    }

    public C2145a(int i, String str) {
        this.f9250a = i;
        this.f9251b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public String toString() {
        int i = this.f9250a;
        String str = this.f9251b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
        sb.append("Ait(controlCode=");
        sb.append(i);
        sb.append(",url=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9251b);
        parcel.writeInt(this.f9250a);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
