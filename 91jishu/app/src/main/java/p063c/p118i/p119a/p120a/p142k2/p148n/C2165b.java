package p063c.p118i.p119a.p120a.p142k2.p148n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2113b;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.n.b */
/* loaded from: classes.dex */
public final class C2165b implements C2110a.AbstractC2112b {
    public static final Parcelable.Creator<C2165b> CREATOR = new C2166a();

    /* renamed from: a */
    public final String f9301a;

    /* renamed from: b */
    public final byte[] f9302b;

    /* renamed from: c */
    public final int f9303c;

    /* renamed from: d */
    public final int f9304d;

    /* renamed from: c.i.a.a.k2.n.b$a */
    /* loaded from: classes.dex */
    class C2166a implements Parcelable.Creator<C2165b> {
        C2166a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2165b createFromParcel(Parcel parcel) {
            return new C2165b(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2165b[] newArray(int i) {
            return new C2165b[i];
        }
    }

    private C2165b(Parcel parcel) {
        this.f9301a = (String) C2476p0.m17387i(parcel.readString());
        this.f9302b = (byte[]) C2476p0.m17387i(parcel.createByteArray());
        this.f9303c = parcel.readInt();
        this.f9304d = parcel.readInt();
    }

    /* synthetic */ C2165b(Parcel parcel, C2166a c2166a) {
        this(parcel);
    }

    public C2165b(String str, byte[] bArr, int i, int i2) {
        this.f9301a = str;
        this.f9302b = bArr;
        this.f9303c = i;
        this.f9304d = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2165b.class != obj.getClass()) {
            return false;
        }
        C2165b c2165b = (C2165b) obj;
        return this.f9301a.equals(c2165b.f9301a) && Arrays.equals(this.f9302b, c2165b.f9302b) && this.f9303c == c2165b.f9303c && this.f9304d == c2165b.f9304d;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public /* synthetic */ C2521v0 mo11870f() {
        return C2113b.m18633b(this);
    }

    public int hashCode() {
        return ((((((527 + this.f9301a.hashCode()) * 31) + Arrays.hashCode(this.f9302b)) * 31) + this.f9303c) * 31) + this.f9304d;
    }

    public String toString() {
        String valueOf = String.valueOf(this.f9301a);
        return valueOf.length() != 0 ? "mdta: key=".concat(valueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9301a);
        parcel.writeByteArray(this.f9302b);
        parcel.writeInt(this.f9303c);
        parcel.writeInt(this.f9304d);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public /* synthetic */ byte[] mo11869z() {
        return C2113b.m18634a(this);
    }
}
