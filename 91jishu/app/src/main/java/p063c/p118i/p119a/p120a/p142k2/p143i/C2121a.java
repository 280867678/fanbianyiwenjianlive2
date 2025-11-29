package p063c.p118i.p119a.p120a.p142k2.p143i;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2113b;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.k2.i.a */
/* loaded from: classes.dex */
public final class C2121a implements C2110a.AbstractC2112b {
    public static final Parcelable.Creator<C2121a> CREATOR = new C2122a();

    /* renamed from: a */
    public final int f9222a;

    /* renamed from: b */
    public final String f9223b;

    /* renamed from: c.i.a.a.k2.i.a$a */
    /* loaded from: classes.dex */
    class C2122a implements Parcelable.Creator<C2121a> {
        C2122a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2121a createFromParcel(Parcel parcel) {
            return new C2121a(parcel.readInt(), (String) C2445f.m17560e(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2121a[] newArray(int i) {
            return new C2121a[i];
        }
    }

    public C2121a(int i, String str) {
        this.f9222a = i;
        this.f9223b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public /* synthetic */ C2521v0 mo11870f() {
        return C2113b.m18633b(this);
    }

    public String toString() {
        int i = this.f9222a;
        String str = this.f9223b;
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
        parcel.writeString(this.f9223b);
        parcel.writeInt(this.f9222a);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public /* synthetic */ byte[] mo11869z() {
        return C2113b.m18634a(this);
    }
}
