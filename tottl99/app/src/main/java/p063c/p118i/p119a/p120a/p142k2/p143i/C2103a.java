package p063c.p118i.p119a.p120a.p142k2.p143i;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.k2.i.a */
/* loaded from: classes.dex */
public final class C2103a implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C2103a> CREATOR = new C2104a();

    /* renamed from: a */
    public final int f9216a;

    /* renamed from: b */
    public final String f9217b;

    /* renamed from: c.i.a.a.k2.i.a$a */
    /* loaded from: classes.dex */
    class C2104a implements Parcelable.Creator<C2103a> {
        C2104a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2103a createFromParcel(Parcel parcel) {
            return new C2103a(parcel.readInt(), (String) C2427f.m11766e(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2103a[] newArray(int i) {
            return new C2103a[i];
        }
    }

    public C2103a(int i, String str) {
        this.f9216a = i;
        this.f9217b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public String toString() {
        int i = this.f9216a;
        String str = this.f9217b;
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
        parcel.writeString(this.f9217b);
        parcel.writeInt(this.f9216a);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
